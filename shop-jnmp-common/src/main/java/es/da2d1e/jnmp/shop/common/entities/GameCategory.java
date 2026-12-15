package es.da2d1e.jnmp.shop.common.entities;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GameCategory {
    private Long id;
    private String name;
    private String description;
    private String imageFileName;

}
