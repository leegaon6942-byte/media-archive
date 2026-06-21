package com.example.demo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class MediaService {
    private final List<Media> mediaList = new ArrayList<>();
    private Long sequence = 1L; // 번호표 발급기

    public MediaService() {
        // 샘플 데이터에 번호 매기기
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

    // 등록 시 고유 ID 부여
    public void addMedia(Media media) { 
        media.setId(sequence++);
        mediaList.add(media); 
    }

    // 💡 [추가] 고유 번호로 데이터 딱 하나만 찾기
    public Media findById(Long id) {
        return mediaList.stream().filter(m -> m.getId().equals(id)).findFirst().orElse(null);
    }

    // 💡 [추가] 삭제 기능
    public void deleteMedia(Long id) {
        mediaList.removeIf(media -> media.getId().equals(id));
    }
}