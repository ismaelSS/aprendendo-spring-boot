package com.ismaelss.devdojo.mapper;


import com.ismaelss.devdojo.domain.Anime;
import com.ismaelss.devdojo.requests.AnimePostRequestBody;
import com.ismaelss.devdojo.requests.AnimePutRequestBody;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public abstract class AnimeMapper {
    public static final AnimeMapper INSTANCE = Mappers.getMapper(AnimeMapper.class);

    public abstract Anime toAnime(AnimePostRequestBody animePostRequestBody);

    public abstract Anime toAnime(AnimePutRequestBody animePostRequestBody);
}
