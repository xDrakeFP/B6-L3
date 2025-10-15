package federicopini.B6_L3.services;


import federicopini.B6_L3.entities.Autore;
import federicopini.B6_L3.entities.Blog;
import federicopini.B6_L3.exceptions.NotFoundException;
import federicopini.B6_L3.payloads.NewBlogPayload;
import federicopini.B6_L3.repos.AutoreRepo;
import federicopini.B6_L3.repos.BlogRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.UUID;

@Service
@Slf4j
public class BlogService {
    @Autowired
    private BlogRepo blogRepo;

    @Autowired
    private AutoreRepo autoreRepo;

    public Page<Blog> findAll(int pageNumber, int pageSize, String sortBy){
        if (pageSize > 50) pageSize = 50;
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(sortBy).ascending());
        return this.blogRepo.findAll(pageable);
    }

    public Blog saveBlog(NewBlogPayload body){

        log.info("Verifico che l'autore esista");
        Autore foundAutore = this.autoreRepo.findById(body.getIdAutore()).orElseThrow(()->new NotFoundException(body.getIdAutore()));

        Blog newBlog = new Blog(body.getCategoria(), body.getTitolo(), body.getContenuto(), body.getTempoDiLettura(),foundAutore);
        Blog savedBlog = this.blogRepo.save(newBlog);
        log.info("Blog salvato correttamente :"+newBlog.getTitolo());
        return savedBlog;
    }

    public Blog findById(UUID blogId){
        return this.blogRepo.findById(blogId).orElseThrow(()-> new NotFoundException(blogId));
    }
    public Blog findByIdAndUpdate (UUID blogId, NewBlogPayload body) {
        Blog found = this.findById(blogId);

        Autore foundAutore = this.autoreRepo.findById(body.getIdAutore()).orElseThrow(()->new NotFoundException(body.getIdAutore()));

        found.setAutore(foundAutore);
        found.setContenuto(body.getContenuto());
        found.setCategoria(body.getCategoria());
        found.setTitolo(body.getTitolo());
        found.setTempoDiLettura(body.getTempoDiLettura());

        Blog modifiedBlog = this.blogRepo.save(found);

        log.info("Il blog con id "+ found.getId()+" è stato modificato correttamente");
        return modifiedBlog;
    }
    public void findByIdAndDelete(UUID blogId) {
        Blog found = this.findById(blogId);
        this.blogRepo.delete(found);
    }
}
