package federicopini.B6_L3.controllers;

import federicopini.B6_L3.entities.Autore;
import federicopini.B6_L3.exceptions.ValidationException;
import federicopini.B6_L3.payloads.NewAutorePayload;
import federicopini.B6_L3.services.AutoreService;
import org.springframework.data.domain.Page;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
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
    public Autore createAutore(@RequestBody @Validated NewAutorePayload body, BindingResult validationResult){

        if(validationResult.hasErrors()){
            throw new ValidationException(validationResult.getFieldErrors().stream().map(fieldError -> fieldError.getDefaultMessage()).toList());
        }


        return this.autoreService.saveAutore(body);
    }
    @PutMapping("/{autoreId}")
    public Autore getAutoreByIdAndUpdate(@PathVariable UUID autoreId, @RequestBody @Validated NewAutorePayload body){
        return this.autoreService.findByIdAndUpdate(autoreId, body);
    }

    @DeleteMapping("/{autoreId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAutoreById(@PathVariable UUID autoreId){
        this.autoreService.findByIdAndDelete(autoreId);
    }

    @PatchMapping("/{autoreId}/avatar")
    public Autore changeAvatarById(@RequestParam("avatar") MultipartFile file, @PathVariable UUID autoreId) throws IOException {
        System.out.println(file.getSize());
        System.out.println(file.getOriginalFilename());
        return this.autoreService.findByIdAndChangeAvatar(file, autoreId);
    }


}