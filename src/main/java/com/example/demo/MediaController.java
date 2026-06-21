package com.example.demo;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MediaController {
    private final MediaService mediaService;

    public MediaController(MediaService mediaService) {
        this.mediaService = mediaService;
    }

    @GetMapping("/")
    public String index(@RequestParam(required = false, defaultValue = "dateDesc") String sortBy, Model model) {
        model.addAttribute("list", mediaService.getSortedMedia(sortBy));
        model.addAttribute("currentSort", sortBy);
        return "index";
    }

    @PostMapping("/add")
    public String addMedia(
            @RequestParam String type, @RequestParam String title, @RequestParam String genre,
            @RequestParam double rating, @RequestParam String comment, @RequestParam String recordDate,
            @RequestParam(required = false) String author, @RequestParam(required = false) String publisher,
            @RequestParam(required = false, defaultValue = "false") boolean isCompleted,
            @RequestParam(required = false) String directorAndCast, @RequestParam(required = false) String platform,
            @RequestParam(required = false) String famousLine,
            @RequestParam(required = false) String artist, @RequestParam(required = false) String album
    ) {
        LocalDate date = LocalDate.parse(recordDate);
        if (type.equals("BOOK")) {
            mediaService.addMedia(new Book(title, genre, rating, comment, date, author, publisher, isCompleted));
        } else if (type.equals("MOVIE")) {
            mediaService.addMedia(new Movie(title, genre, rating, comment, date, directorAndCast, platform, famousLine));
        } else if (type.equals("MUSIC")) {
            mediaService.addMedia(new Music(title, genre, rating, comment, date, artist, album));
        }
        return "redirect:/?sortBy=dateDesc";
    }

    // 💡 [추가] 삭제 매핑
    @GetMapping("/delete/{id}")
    public String deleteMedia(@PathVariable Long id) {
        mediaService.deleteMedia(id);
        return "redirect:/";
    }

    // 💡 [추가] 수정 처리 매핑
    @PostMapping("/edit")
    public String editMedia(
            @RequestParam Long id, @RequestParam String title, @RequestParam String genre,
            @RequestParam double rating, @RequestParam String comment, @RequestParam String recordDate,
            @RequestParam(required = false) String author, @RequestParam(required = false) String publisher,
            @RequestParam(required = false, defaultValue = "false") boolean isCompleted,
            @RequestParam(required = false) String directorAndCast, @RequestParam(required = false) String platform,
            @RequestParam(required = false) String famousLine,
            @RequestParam(required = false) String artist, @RequestParam(required = false) String album
    ) {
        Media media = mediaService.findById(id);
        if (media != null) {
            media.setTitle(title);
            media.setGenre(genre);
            media.setRating(rating);
            media.setComment(comment);
            media.setRecordDate(LocalDate.parse(recordDate));

            if (media instanceof Book) {
                Book b = (Book) media;
                b.setAuthor(author);
                b.setPublisher(publisher);
                b.setCompleted(isCompleted);
            } else if (media instanceof Movie) {
                Movie m = (Movie) media;
                m.setDirectorAndCast(directorAndCast);
                m.setPlatform(platform);
                m.setFamousLine(famousLine);
            } else if (media instanceof Music) {
                Music mu = (Music) media;
                mu.setArtist(artist);
                mu.setAlbum(album);
            }
        }
        return "redirect:/";
    }

    // 💡 [추가] 특정 데이터 1개만 JSON 형태로 자바스크립트에 던져주는 간이 API 주소
    @GetMapping("/api/media/{id}")
    @ResponseBody
    public Media getMediaJson(@PathVariable Long id) {
        return mediaService.findById(id);
    }
}