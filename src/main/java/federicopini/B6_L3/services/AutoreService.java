package federicopini.B6_L3.services;


import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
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
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.*;

@Service
@Slf4j
public class AutoreService {

    private static final long MAX_SIZE = 5 * 1024 * 1024; // 5 MB
    private static final List<String> ALLOWED_TYPES = List.of("image/png", "image/jpeg");

    @Autowired
    private AutoreRepo autoreRepo;
    @Autowired
    private Cloudinary cloudinary;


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

    public Autore findByIdAndChangeAvatar(MultipartFile file, UUID id) {
        if(file.isEmpty()) throw new BadRequestException("File vuoto!");
        if(file.getSize() > MAX_SIZE) throw new BadRequestException("File troppo grande (inserisci un file sotto i 5 MB)");
        if(!ALLOWED_TYPES.contains(file.getContentType())) throw new BadRequestException("I formati permessi sono jpeg e png!");

        Autore found = autoreRepo.findById(id).orElseThrow(()-> new NotFoundException(id));

        try {
            Map result = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
            String imageURL = (String) result.get("url");
            found.setAvatar(imageURL);
            return found;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
