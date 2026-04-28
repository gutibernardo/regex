import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class App {
    public static void main(String[] args) throws Exception {
        
        String regex = "\\d+";
        System.out.println("123".matches(regex)); // true
        System.out.println("abc".matches(regex)); // false

        regex = "\\w*";
        System.out.println("123".matches(regex)); // true
        System.out.println("abc".matches(regex)); // true

        regex = "\\d{3}";
        System.out.println("12".matches(regex)); // false

        // Padrão de CPF

        Pattern p = Pattern.compile("\\d{11}");
        String texto = "um cpf 12345678911.";
        texto += "Outro cpf 98765432111";
        Matcher m = p.matcher(texto);

        while(m.find()){
            System.out.println("CPF encontrado: ");
            System.out.println(m.group());
        }

        texto = "123.123.123-09";
        String somenteNumeros = texto.replaceAll("\\D",""); // D maiúsculo substitui tudo que é não-dígito por vazio ""
        System.out.println(somenteNumeros);

        // EXERCICIO 1

        String regexTelefone = "\\d{9}";
        String telefone = "988524632";
        System.out.println(telefone.matches(regexTelefone));

        // EXERCICIO 2

        String regexSenha = "^[A-Z]+[\\w{7}]+[\\w*]$"; // ou "^[A-Z]+[\\w{7, }]$"
        String senha = "Fandangos123";
        System.out.println(senha.matches(regexSenha));

        // EXERCICIO 3

        String regexCEP = "^(\\d{5})-(\\d{3})$";
        String CEP = "12345-789";
        System.out.println(CEP.matches(regexCEP));
    }
}
