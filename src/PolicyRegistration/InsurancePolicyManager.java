package PolicyRegistration;
import java.util.ArrayList;

public class InsurancePolicyManager {
    private ArrayList<Policy> policies;

    public InsurancePolicyManager() {
        policies = new ArrayList<>();
    }

    public void addPolicy(String number, String holder, double premium) {
        for (Policy p : policies) if (p.policyNumber.equalsIgnoreCase(number)) {
            System.out.println("Policy already exists");
            return;
        }
        policies.add(new Policy(number, holder, premium));
        System.out.println("Policy added: " + number);
    }

    public void cancelPolicy(String number) {
        for (int i = 0; i < policies.size(); i++) {
            if (policies.get(i).policyNumber.equalsIgnoreCase(number)) {
                policies.remove(i);
                System.out.println("Policy cancelled: " + number);
                return;
            }
        }
        System.out.println("Policy not found");
    }

    public void findByHolder(String holder) {
        ArrayList<Policy> results = new ArrayList<>();
        for (Policy p : policies) if (p.holderName.equalsIgnoreCase(holder)) results.add(p);
        System.out.println("Policies for " + holder + ": " + results);
    }

    public void listPolicies() {
        System.out.println("All Policies: " + policies);
    }

    public static void main(String[] args) {
        InsurancePolicyManager m = new InsurancePolicyManager();
        m.addPolicy("POL1001", "Arjun", 4500.0);
        m.addPolicy("POL1002", "Meera", 5200.0);
        m.addPolicy("POL1001", "Kiran", 3900.0);
        m.findByHolder("Meera");
        m.cancelPolicy("POL1002");
        m.listPolicies();
    }
}
