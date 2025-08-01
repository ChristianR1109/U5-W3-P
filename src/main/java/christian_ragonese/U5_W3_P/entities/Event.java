package christian_ragonese.U5_W3_P.entities;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
@ToString

public class Event {

    @Id
    @GeneratedValue
    private UUID id;
    private String title;
    private String description;
    private String date;
    private String location;
    private int n_max;

    @ManyToOne
    private User organizer;
}
