package domaine;

import java.util.List;

public enum ECommandeREPL {
    ALL("ALL"),
    ASSIGN("ASSIGN"),
    COVER("COVER"),
    CREATE("CREATE"),
    DEGREE("DEGREE"),
    DISPLAY("DISPLAY"),
    EDIT("EDIT"),
    EXIT("EXIT"),
    GET("GET"),
    GRAPH("GRAPH"),
    SELECT("SELECT"),
    TEACHER("TEACHER"),
    TOTAL("TOTAL"),
    TRACE("TRACE"),
    UE("UE"),
    YEAR("YEAR"),
    COST("COST");

    private final String name;

    ECommandeREPL(String name){
        this.name=name;
    }

    public List<String> getAllCommande(){
        return List.of(name());
    }
}
