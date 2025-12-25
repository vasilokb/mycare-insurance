package utils;

import lombok.Data;

@Data
public class DmsProgram {
    private String dmsProgramId;
    private String dmsType;
    private boolean clinicService;
    private boolean hospitalization;
    private boolean stomatology;
    private boolean ambulance;
    private boolean callingDoctor;
}
