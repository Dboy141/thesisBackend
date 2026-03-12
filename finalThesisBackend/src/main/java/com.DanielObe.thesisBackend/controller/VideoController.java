package com.DanielObe.thesisBackend.controller;

import com.DanielObe.thesisBackend.entity.Video;
import com.DanielObe.thesisBackend.repository.VideoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    private final VideoRepository videoRepository;

    public VideoController(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    @GetMapping
    public List<Video> getAllVideos() {
        return videoRepository.findAll();
    }

    @GetMapping("/player/{playerId}")
    public List<Video> getVideosByPlayer(@PathVariable Integer playerId) {
        return videoRepository.findByPlayerId(playerId);
    }

    @GetMapping("/match/{matchId}")
    public List<Video> getVideosByMatch(@PathVariable Integer matchId) {
        return videoRepository.findByMatchId(matchId);
    }
}