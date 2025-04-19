package volunteer.model;

public class Beneficiary {
    private String beneficiaryName;
    private String type;

    public Beneficiary(String beneficiaryName, String type) {
        this.beneficiaryName = beneficiaryName;
        this.type = type;
    }

    public String getBeneficiaryName() { return beneficiaryName; }
    public String getType() { return type; }
}
