public class SalaryCalculation {
    public int calculateSalary(int baseSalary, int sellValue) {
        int commission = 0;

        if(sellValue > 3000) {
            if (baseSalary < 1500) {
                commission = 300;
            } else {
                commission = 200;
            }
        } else {
            if (sellValue >= 1000) {
                commission = 100;
            }
        }

        return (baseSalary + commission);
    }
}
