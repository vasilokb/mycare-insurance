package http.models.DMSService;

import enums.DmsType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DmsProgram {
    private String dmsProgramId;
    private DmsType dmsType;
    private boolean clinicService;
    private boolean hospitalization;
    private boolean stomatology;
    private boolean ambulance;
    private boolean callingDoctor;
}
