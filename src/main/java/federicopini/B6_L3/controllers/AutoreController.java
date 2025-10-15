package federicopini.B6_L3.controllers;

import federicopini.B6_L3.entities.Autore;
import federicopini.B6_L3.payloads.NewAutorePayload;
import federicopini.B6_L3.services.AutoreService;
import org.springframework.data.domain.Page;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/authors")
public class AutoreController {

    @Autowired
    private AutoreService autoreService;

    @GetMapping
    public Page<Autore> findALl(@RequestParam(defaultValue = "0")int page,
                                @RequestParam(defaultValue = "10")int size,
                                @RequestParam(defaultValue = "id")String sortBy){
        return this.autoreService.findAll(page,size,sortBy);
    }

    @GetMapping("/{autoreId}")
    public Autore getAutoreById(@PathVariable UUID autoreId){
        return this.autoreService.findById(autoreId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Autore createAutore(@RequestBody NewAutorePayload body){
        return this.autoreService.saveAutore(body);
    }
    @PutMapping("/{autoreId}")
    public Autore getAutoreByIdAndUpdate(@PathVariable UUID autoreId, @RequestBody NewAutorePayload body){
        return this.autoreService.findByIdAndUpdate(autoreId, body);
    }

    @DeleteMapping("/{autoreId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAutoreById(@PathVariable UUID autoreId){
        this.autoreService.findByIdAndDelete(autoreId);
    }


}