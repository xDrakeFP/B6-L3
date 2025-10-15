package federicopini.B6_L3.services;


import federicopini.B6_L3.entities.Autore;
import federicopini.B6_L3.exceptions.BadRequestException;
import federicopini.B6_L3.exceptions.NotFoundException;
import federicopini.B6_L3.payloads.NewAutorePayload;
import federicopini.B6_L3.repos.AutoreRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
@Slf4j
public class AutoreService {

    @Autowired
    private AutoreRepo autoreRepo;


    public Page<Autore> findAll(int pageNumber, int pageSize, String sortBy){
        if (pageSize > 50) pageSize = 50;
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(sortBy).ascending());
        return this.autoreRepo.findAll(pageable);
    }

    public Autore saveAutore(NewAutorePayload body){

        this.autoreRepo.findByEmail(body.getEmail()).ifPresent(a -> {
            throw new BadRequestException("Email "+a.getEmail()+" già in uso");
        });

        Autore newAutore = new Autore(LocalDate.now(), body.getEmail(), body.getCognome(), body.getNome());

        Autore savedAutore = this.autoreRepo.save(newAutore);

        log.info("Autore salvato correttamente :"+newAutore.getNome()+" "+body.getCognome());
        return savedAutore;
    }

    public Autore findById(UUID autoreId){
        return this.autoreRepo.findById(autoreId).orElseThrow(()-> new NotFoundException(autoreId));
    }
    public Autore findByIdAndUpdate (UUID autoreId, NewAutorePayload body) {
        Autore found = this.findById(autoreId);
        if(!found.getEmail().equals(body.getEmail())) {
            this.autoreRepo.findByEmail(body.getEmail()).ifPresent(autore -> {
                throw new BadRequestException("L'email "+autore.getEmail()+" è gia in uso");
            });
        }

        found.setNome(body.getNome());
        found.setEmail(body.getEmail());
        found.setCognome(body.getCognome());
        Autore modifiedAutore = this.autoreRepo.save(found);

        log.info("Autore con id "+modifiedAutore.getId()+" è stato modificato correttamente");

        return modifiedAutore;
    }
    public void findByIdAndDelete(UUID autoreId) {
        Autore found = this.findById(autoreId);
        this.autoreRepo.delete(found);
    }
}
