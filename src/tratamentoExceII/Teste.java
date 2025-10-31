package tratamentoExceII;

public class Teste {
    public static void main(String[] args) {

        // --- Teste 1: criar conta com saldo negativo ---
        System.out.println("--- Teste 1: criar conta com saldo inicial negativo ---");
        try {
            ContaPoupanca cp1 = new ContaPoupanca(123, 1, -100, "1234", 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        // --- Teste 2: depositar valor negativo ---
        System.out.println("\n--- Teste 2: depositar valor negativo ---");
        ContaPoupanca cp2 = new ContaPoupanca(123, 2, 1000, "1234", 5);
        try {
            cp2.depositar(-50);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
        System.out.println("Saldo Poupança após tentativa de depósito negativo: " + cp2.getSaldo());

        // --- Teste 3: saque com senha incorreta ---
        System.out.println("\n--- Teste 3: saque com senha incorreta ---");
        ContaPoupanca cp3 = new ContaPoupanca(123, 3, 1000, "1234", 5);
        try {
            cp3.sacar(100, "0000"); // senha errada
        } catch (AutenticacaoException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro de saldo: " + e.getMessage());
        }
        System.out.println("Saldo Poupança após tentativa de saque com senha incorreta: " + cp3.getSaldo());

        // --- Teste 4: saque maior que saldo na ContaPoupanca ---
        System.out.println("\n--- Teste 4: saque maior que saldo ---");
        ContaPoupanca cp4 = new ContaPoupanca(123, 4, 1000, "1234", 5);
        try {
            cp4.sacar(2000, "1234"); // saque maior que saldo
        } catch (AutenticacaoException e) {
            System.out.println("Erro de autenticação: " + e.getMessage());
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
        System.out.println("Saldo Poupança após tentativa de saque maior que saldo: " + cp4.getSaldo());

        // --- Teste 5: saque em ContaEspecial usando parte do limite ---
        System.out.println("\n--- Teste 5: saque usando limite ---");
        ContaEspecial ce5 = new ContaEspecial(456, 5, 500, "4321", 300, 10); // saldo 500, limite 300, juros 10%
        try {
            ce5.sacar(700, "4321"); // saldo + limite = 800 -> permitido
            System.out.println("Saque realizado. Saldo ContaEspecial: " + ce5.getSaldo());
        } catch (AutenticacaoException | SaldoInsuficienteException e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }

        // --- Teste 6: saque maior que saldo + limite na ContaEspecial ---
        System.out.println("\n--- Teste 6: saque maior que saldo + limite ---");
        ContaEspecial ce6 = new ContaEspecial(456, 6, 500, "4321", 300, 10);
        try {
            ce6.sacar(900, "4321"); // saldo + limite = 500 + 300 = 800 -> saque 900 falha
        } catch (AutenticacaoException e) {
            System.out.println("Erro de autenticação: " + e.getMessage());
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
        System.out.println("Saldo ContaEspecial após tentativa de saque maior que saldo + limite: " + ce6.getSaldo());

        // --- Teste 7: cálculo de rendimento e cobrança de juros ---
        System.out.println("\n--- Teste 7: rendimento e cobrança de juros ---");
        ContaPoupanca cp7 = new ContaPoupanca(123, 7, 1000, "1234", 5);
        cp7.calcularRendimento();
        System.out.println("Saldo Poupança após rendimento: " + cp7.getSaldo());

        ContaEspecial ce7 = new ContaEspecial(456, 7, -200, "4321", 300, 10);
        ce7.debitarJuros();
        System.out.println("Saldo ContaEspecial após cobrança de juros: " + ce7.getSaldo());
    }
}
