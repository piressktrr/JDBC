package org.crud.domain;

import lombok.Builder;
import lombok.Value;

@Value
@Builder

public class Produtor {
    Integer id;
    String nome;
}
