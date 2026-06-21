package com.example.demo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class MediaService {
    private final List<Media> mediaList = new ArrayList<>();
    private Long sequence = 1L; 

    public MediaService() {
    }

    public List<Media> getSortedMedia(String sortBy) {
        if ("dateAsc".equals(sortBy)) {
            return mediaList.stream().sorted(Comparator.comparing(Media::getRecordDate)).collect(Collectors.toList());
        } else if ("type".equals(sortBy)) {
            return mediaList.stream().sorted(Comparator.comparing(Media::getType)).collect(Collectors.toList());
        } else {
            return mediaList.stream().sorted(Comparator.comparing(Media::getRecordDate).reversed()).collect(Collectors.toList());
        }
    }

    public void addMedia(Media media) { 
        media.setId(sequence++);
        mediaList.add(media); 
    }

    public Media findById(Long id) {
        return mediaList.stream().filter(m -> m.getId().equals(id)).findFirst().orElse(null);
    }

    public void deleteMedia(Long id) {
        mediaList.removeIf(media -> media.getId().equals(id));
    }
}