public class App {
    public static void main(String[] args) throws Exception {
        boolean correcto = false;
        long numero = 0;
        while (!correcto){
            try{
                numero = Long.parseLong(System.console().readLine("Por favor, introduzca un número: "));
                correcto = (numero >= 0)?true:false;
                if (!correcto)
                    System.out.println("Introduzca un número entero mayor que 0.");
            } catch (NumberFormatException ex){
                System.out.println("Introduzca un número valido.");
            } catch (Exception e){
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        long aux1 = numero * 10 + 1;
        long volteado = 0;
        int contador = 0;
        while (contador < 2){
            if (aux1 % 10 != 0)
                volteado = (volteado * 10)+(aux1 % 10);
            aux1 /=10;
            contador++;
        }
        if (volteado != 1)
            volteado -=10;
        else
            volteado -= 1;
        // Caso: normal
        if (numero >= 10 && volteado != 0)
            System.out.println("El número resultado es "+volteado+""+numero/10);
        // Caso: un solo digito
        else if (numero >= 10 && numero < 100)
            if (volteado == 0)
                System.out.println("El número resultado es "+numero/10);
            else
                System.out.println("El número resultado es "+numero);
        // Caso: acaba en 0
        else
            System.out.println("El número resultado es "+numero/10);
    }
}