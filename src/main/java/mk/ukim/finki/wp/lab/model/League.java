package mk.ukim.finki.wp.lab.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class League
{
    private Long id;
    private String name;
    private String country;
    private String description;

    public League( String name, String country, String description )
    {
        this.id = (long) (Math.random() * 100);

        this.name = name;
        this.country = country;
        this.description = description;
    }
}
