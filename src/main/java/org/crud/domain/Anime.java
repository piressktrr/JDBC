package org.crud.domain;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Anime {
    Integer id;
    String nome;
    Integer episodes;
    Produtor produtor;
}
