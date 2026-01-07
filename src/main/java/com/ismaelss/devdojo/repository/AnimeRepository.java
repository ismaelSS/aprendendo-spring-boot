package com.ismaelss.devdojo.repository;

import com.ismaelss.devdojo.domain.Anime;
import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;
import java.util.List;

@Repository
public interface AnimeRepository extends JpaRepository<Anime, Long> {
    List<Anime> findAnimeByNameContaining(String name);
}