package com.ismaelss.devdojo.repository;

import com.ismaelss.devdojo.domain.Anime;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;
import java.util.Optional;

@DataJpaTest
@DisplayName("Test for anime repository.")
class AnimeRepositoryTest {
    @Autowired
    private AnimeRepository animeRepository;

    @Test
    @DisplayName("Save persists anime when successful.")
    void save_PersistAnime_WhenSuccessful(){
        Anime animeToBeSaved = createAnime();
        Anime animeSaved = this.animeRepository.save(animeToBeSaved);

        Assertions.assertThat(animeSaved).isNotNull();

        Assertions.assertThat(animeSaved.getId()).isNotNull();

        Assertions.assertThat(animeSaved.getName()).isEqualTo(animeToBeSaved.getName());

    }
    @Test
    @DisplayName("Save updates anime when successful.")
    void save_UpdateAnime_WhenSuccessful(){
        Anime animeToBeSaved = createAnime();
        Anime animeSaved = this.animeRepository.save(animeToBeSaved);

        animeSaved.setName("Overlord");

        Anime animeUpdated = this.animeRepository.save(animeSaved);

        Assertions.assertThat(animeUpdated).isNotNull();

        Assertions.assertThat(animeUpdated.getId()).isNotNull();

        Assertions.assertThat(animeUpdated.getName()).isEqualTo(animeSaved.getName());

    }
    @Test
    @DisplayName("Delete removes anime when successful.")
    void Delete_RemoveAnime_WhenSuccessful(){
        Anime animeToBeSaved = createAnime();
        Anime animeSaved = this.animeRepository.save(animeToBeSaved);

        this.animeRepository.delete(animeSaved);

        Optional<Anime> animeSearch = animeRepository.findById(animeSaved.getId());

        Assertions.assertThat(animeSearch).isEmpty();

    }

    @Test
    @DisplayName("Find by name returns list anime when successful.")
    void FindByName_ReturnListOfAnime_WhenSuccessful(){
        Anime animeToBeSaved = createAnime();
        Anime animeSaved = this.animeRepository.save(animeToBeSaved);

        String animeName = animeSaved.getName();

        List<Anime> animeList = this.animeRepository.findAnimeByNameContaining(animeName);

        Assertions.assertThat(animeList).isNotEmpty();

        Assertions.assertThat(animeList).contains(animeSaved);

    }
    @Test
    @DisplayName("Find by name returns empty list anime when no anime is found.")
    void FindByName_ReturnEmptyList_WhenAnimeNotFound(){
        Anime animeToBeSaved = createAnime();
        Anime animeSaved = this.animeRepository.save(animeToBeSaved);

        String animeName = animeSaved.getName();

        List<Anime> animeList = this.animeRepository.findAnimeByNameContaining("This name cannot be found.");

        Assertions.assertThat(animeList).isEmpty();
    }

    private Anime createAnime() {
        return Anime.builder().name("Boku no hero").build();
    }

}