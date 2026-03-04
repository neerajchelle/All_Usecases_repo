package PolicyRegistration;

class Policy {
    String policyNumber;
    String holderName;
    double premium;

    Policy(String policyNumber, String holderName, double premium) {
        this.policyNumber = policyNumber;
        this.holderName = holderName;
        this.premium = premium;
    }

    public String toString() {
        return policyNumber + " - " + holderName + " ($" + premium + ")";
    }
}
