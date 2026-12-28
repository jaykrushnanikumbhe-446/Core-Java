package Exception_Handling;

// Custom exceptions
class
BusinessRuleException extends Exception {
    public BusinessRuleException(String message) {
        super(message);
    }
}
class ApplicationException extends Exception {
    public ApplicationException(String message) {
        super(message);
    }
}
class Exception_Types {
    public static void main(String[] args) {
        double balance = 100;
        double amount = 150;
        try {
            // Check business rule
            if (balance < amount) {
                throw new BusinessRuleException("Not enough money!");
            }
        } catch (BusinessRuleException error) {
            System.out.println("Error: " + error.getMessage());
        } catch (Exception error) {
            System.out.println("Other error: " + error.getMessage());
        }
    }
}