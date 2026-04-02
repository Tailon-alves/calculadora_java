void main() {
    IO.println("Digite um numero inteiro");
    int numero1 = Integer.parseInt(IO.readln());

    IO.println("Digite outro numero inteiro");
    int numero2 = Integer.parseInt(IO.readln());

    IO.println("Digite o numero da operação que deseja realizar.\n1=soma\n2=subtração\n3=divisao\n4=multiplicação");
    int operacao = Integer.parseInt(IO.readln());

    float resultado = 0;
    switch (operacao) {
        case 1:
            resultado = numero1 + numero2;
            break;

        case 2:
            resultado = numero1 - numero2;
            break;

        case 3:
            if (numero2 == 0) {
                System.out.println("Não e possivel dividir por zero");
            } else {
                try {
                    resultado = numero1 / numero2;
                } catch (Exception t) {
                    IO.println("Erro detectado: " + t.getMessage());
                }
            }
            break;

        case 4:
            resultado = numero1 * numero2;
            break;

            default:
            System.out.println("operação invalida");

    }
    System.out.println("O resultado é: " + resultado);
}
