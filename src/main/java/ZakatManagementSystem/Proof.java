package ZakatManagementSystem;

import javax.swing.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Proof {
    int proof_id;
    int needy_id;
    String proof_url;

    public Proof(int proof_id, int needy_id, String proof_url) {
        this.needy_id=needy_id;
        this.proof_id=proof_id;
        this.proof_url=proof_url;
    }

}