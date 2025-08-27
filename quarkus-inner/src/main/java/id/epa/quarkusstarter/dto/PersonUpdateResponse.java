package id.epa.quarkusstarter.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonUpdateResponse {
    private Long id;
    private String status;
    private Long timeMillis;
}
