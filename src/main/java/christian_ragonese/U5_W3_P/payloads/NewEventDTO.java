package christian_ragonese.U5_W3_P.payloads;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record
NewEventDTO(
        @NotEmpty(message = "Il titolo è obbligatorio!")
        @Size(min = 2, max = 40, message = "Il titolo deve essere di lunghezza compresa tra 2 e 40")
        String title,
        @NotEmpty(message = "La descrizione è obbligatoria!")
        @Size(min = 2, max = 200, message = "La descrizione deve essere di lunghezza compresa tra 2 e 200")
        String description,
        @NotEmpty(message = "La data è obbligatoria!")
        String date,
        @NotEmpty(message = "L'indirizzo è obbligatorio")
        @Size(message = "L'indirizzo deve essere di lunghezza compresa tra 2 e 40")
        String location,
        @NotEmpty(message = "Il numero massimo di partecipanti è obbligatorio!")
        @Size(min = 10, max = 1000)
        int n_max) {
}
