package federicopini.B6_L3.controllers;

import federicopini.B6_L3.entities.Blog;
import federicopini.B6_L3.payloads.NewBlogPayload;
import federicopini.B6_L3.services.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


import java.util.UUID;

@RestController
@RequestMapping("/blogPosts")
public class BlogController {

    @Autowired
    private BlogService blogService;

    @GetMapping
    public Page<Blog> findAll(@RequestParam(defaultValue = "0")int page,
                              @RequestParam(defaultValue = "10")int size,
                              @RequestParam(defaultValue = "id")String sortBy){
        return this.blogService.findAll(page,size,sortBy);
    }
    @GetMapping("/{blogId}")
    public Blog getBlogById(@PathVariable UUID blogId){
        return this.blogService.findById(blogId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Blog createBlog(@RequestBody NewBlogPayload body){
        return this.blogService.saveBlog(body);
    }
    @PutMapping("/{blogId}")
    public Blog getBlogByIdAndUpdate(@PathVariable UUID blogId, @RequestBody NewBlogPayload body){
        return this.blogService.findByIdAndUpdate(blogId, body);
    }

    @DeleteMapping("/{blogId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBlogById(@PathVariable UUID blogId){
        this.blogService.findByIdAndDelete(blogId);
    }
}
