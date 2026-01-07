package com.ismaelss.devdojo.service;

import com.ismaelss.devdojo.domain.Anime;
import com.ismaelss.devdojo.exceptions.BadRequestException;
import com.ismaelss.devdojo.mapper.AnimeMapper;
import com.ismaelss.devdojo.repository.AnimeRepository;
import com.ismaelss.devdojo.requests.AnimePostRequestBody;
import com.ismaelss.devdojo.requests.AnimePutRequestBody;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AnimeService {

    private final AnimeRepository animeRepository;

    public Page<Anime> listAll(Pageable pageable) {
        Pageable paginationParams = Pageable.ofSize(3);
        return animeRepository.findAll(paginationParams);
    }

    public List<Anime> findByName(String name){
        return animeRepository.findAnimeByNameContaining(name);
    }

    public Anime findByIdOrThrowBadRequestException(long id) {
        return animeRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Anime not found."));
    }

    @Transactional
    public Anime save(AnimePostRequestBody animePostRequestBody) {
        return animeRepository.save(AnimeMapper.INSTANCE.toAnime(animePostRequestBody));
    }

    public void delete(long id) {
        animeRepository.delete(findByIdOrThrowBadRequestException(id));
    }

    public void replace(AnimePutRequestBody animePutRequestBody) {
        Anime savedAnime = findByIdOrThrowBadRequestException(animePutRequestBody.getId());
        Anime anime = AnimeMapper.INSTANCE.toAnime(animePutRequestBody);
        anime.setId(savedAnime.getId());
        animeRepository.save(anime);
    }
}
