import java.text.Normalizer;
import java.util.Scanner;
import java.util.Random;


class Main{
    public static void main(String[] arg){
        ex1();
    }
    public static void ex1(){
        Scanner leitura = new Scanner(System.in);
        double n1 = leitura.nextDouble();
        double n2 = leitura.nextDouble();
        double n3 = leitura.nextDouble();

        double soma = n1+n2+n3;
        double media = (n1+n2+n3)/3;
        double maior = 0;
        double menor = 0;

        if(n1>n2 && n1>n3){
            maior = n1;
        } else if(n2>n1 && n2>n3){
            maior = n2;
        } else {
            maior = n3;
        }

        if(n1<n2 && n1<n3){
            menor = n1;
        } else if(n2<n1 && n2<n3){
            menor = n2;
        } else {
            menor = n3;
        }

        System.out.println("Soma: "+soma);
        System.out.println("Média: "+media);
        System.out.println("Maior: "+ maior+" Menor: "+ menor );



    }
    public static void ex2(){
        Scanner leitura = new Scanner(System.in);


        System.out.println("\nCelsius -> Fahrenheit\nFahrenheit -> Celsius\n\nEscolha: ");

        int escolha = leitura.nextInt();
        double temperatura = 0;

        double resultado = 0.00;

        if(escolha==1){
            System.out.println("Digite a temperatura: ");
            temperatura = leitura.nextDouble();
            resultado = (temperatura*1.8)+32;
            System.out.printf("%.2f", resultado,"°F");

        } else if(escolha==2){
            System.out.println("Digite a temperatura: ");
            temperatura = leitura.nextDouble();
            resultado = (temperatura-32)/1.8;
            System.out.printf("%.2f", resultado,"°C");
        }else {
            System.out.println("Opção inválida");
        }
    }
    public static void ex3(){
        Scanner leitura = new Scanner(System.in);

        int n1 = leitura.nextInt();

        if(n1%2==0){
            System.out.println("Par");
        } else{
            System.out.println("Ímpar");
        }

        if(n1%3==0){
            System.out.println("Múltiplo de 3");
        } else{
            System.out.println("Não múltiplo de 3");
        }

        if(n1%5==0){
            System.out.println("Múltiplo de 5");
        } else{
            System.out.println("Não múltiplo de 5");
        }
    }
    public static void ex4(){
        Scanner leitura = new Scanner(System.in);

        int n1 = leitura.nextInt();
        int n2 = leitura.nextInt();
        int n3 = leitura.nextInt();
        int maior = 0;

        if(n1>n2 && n1>n3){
            maior = n1;
        } else if(n2>n1 && n2>n3){
            maior = n2;
        } else {
            maior = n3;
        }

        if(n1==n2 || n1==n3 || n2==n3){
            System.out.println("Empate");
        }

        System.out.println("Maior: "+maior);
    }
    public static void ex5(){
        Scanner leitura = new Scanner(System.in);

        int escolha = 1;
        double n1 = 0;
        double n2 = 0;
        double resultado = 0;

        while(escolha!=0){
            System.out.println("\n1 - Somar\n2 - Subtrair\n3 - Multiplicar\n4 - Dividir\n5 - Sair\n\nEscolha: ");
            escolha = leitura.nextInt();
            switch(escolha){
                case 1:{
                    System.out.println("Digite 2 números:");
                    n1 = leitura.nextDouble();
                    n2 = leitura.nextDouble();

                    resultado = n1+n2;
                    System.out.println(resultado);
                    break;
                }
                case 2:{
                    System.out.println("Digite 2 números:");
                    n1 = leitura.nextDouble();
                    n2 = leitura.nextDouble();

                    resultado = n1-n2;
                    System.out.println(resultado);
                    break;
                }
                case 3:{
                    System.out.println("Digite 2 números:");
                    n1 = leitura.nextDouble();
                    n2 = leitura.nextDouble();

                    resultado = n1*n2;
                    System.out.println(resultado);
                    break;
                }
                case 4:{
                    System.out.println("Digite o números que será dividido e o número que irá dividir:");
                    n1 = leitura.nextDouble();
                    n2 = leitura.nextDouble();

                    if(n2!=0) {
                        resultado = n1 / n2;
                        System.out.println(resultado);
                        break;
                    } else {
                        System.out.println("ERROR");
                        break;
                    }
                }
                case 5:{
                    System.out.println("Código encerrado");
                    escolha = 0;
                    break;
                }
            }
        }
    }
    public  static void ex6(){
        Scanner leitura = new Scanner(System.in);

        int N = leitura.nextInt();
        int soma = 0;
        int par = 0;
        int i = 0;

        for(i=1; N>=i; i++){
            System.out.println(i);
            soma += i;
            if(i%2==0){
                par++;
            }
        }
        System.out.println("Soma: "+soma);
        System.out.println("Quantidade de números pares: "+ par);
    }
    public static void ex7(){
        Scanner leitura = new Scanner(System.in);

        int X = leitura.nextInt();

        for(int i =1; i<=10; i++){
            int resultado = X*i;
            System.out.println(X+" x "+i+" = "+ resultado);
        }
    }
    public static void ex8(){
        Scanner leitura = new Scanner(System.in);
        Random gerador = new Random();

        int aleatorio = gerador.nextInt(100)+1;
        System.out.println("Digite um número de 1 a 100:");

        int chute = leitura.nextInt();
        int tentativas = 1;

        while (chute!=aleatorio){
            if(chute>aleatorio){
                System.out.println("Digite um número menor:");
                chute = leitura.nextInt();
                tentativas++;
            } else{
                System.out.println("Digite um número maior:");
                chute = leitura.nextInt();
                tentativas++;
            }


        }

        System.out.println("Parabéns, o número era: "+aleatorio);
        System.out.println("Total de tentativas: "+ tentativas);

    }
    public static void ex9(){
        Scanner leitura = new Scanner(System.in);

        int maiusculo = 0;
        int minusculo = 0;
        int numero = 0;
        int regras = 0;
        int posicao = 0;

        String[] regra = new String[] {"Mínimo 8 caracteres","Pelo menos 1 letra maiúscula","Pelo menos 1 letra minúscula","Pelo menos 1 número"};
        char[] charsenha = new char[30];
        int[] falha = new int[4];

        System.out.println("Digite uma senha: ");
        String senha = leitura.next();
        charsenha = senha.toCharArray();
        for(int i =0; i<charsenha.length; i++){
            if(Character.isUpperCase(charsenha[i])){
                maiusculo++;
            } else if(Character.isLowerCase(charsenha[i])) {
                minusculo++;
            }else if(Character.isDigit(charsenha[i])){
                numero++;
            }
        }

        if(charsenha.length>=8){
            regras++;
        } else{
            falha[posicao]=0;
            posicao++;
        }

        if(maiusculo>=1){
            regras++;
        } else{
            falha[posicao]=1;
            posicao++;
        }

        if(minusculo>=1){
            regras++;
        } else{
            falha[posicao]=2;
            posicao++;
        }

        if(numero>=1){
            regras++;
        } else{
            falha[posicao]=3;
            posicao++;
        }

        if(regras==4){
            System.out.println("Senha Forte");
        } else{
            System.out.println("Senha Fraca\n");
            System.out.println("Regras descumpridas:");

            for(int a = 0; a < posicao; a++){
                System.out.println(regra[falha[a]]);

            }
        }
    }
    public static void ex10(){
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite a quantidade de alunos: ");
        int n = leitura.nextInt();

        if(n>=1){
        double[] notas = new double[n];
        double soma = 0;
        double media = 0;
        int passou = 0;

        System.out.println("\nDidgite as notas: ");
        for (int i = 0; i < n; i++) {
            notas[i]=leitura.nextDouble();
        }

        double maior = notas[0];
        double menor = notas[0];

        for (int i = 0; i < notas.length; i++) {
            soma+=notas[i];
        }

        media = soma/n;


        maior=notas[0];
        menor=notas[0];

        for (int i = 0; i < notas.length; i++) {
            if(notas[i]>maior){
                maior=notas[i];
            }
        }

        for (int i = 0; i < notas.length; i++) {
            if(notas[i]<menor){
                menor=notas[i];
            }
        }


        for (int i = 0; i < notas.length; i++) {
            if(notas[i]>=6){
                passou++;
            }
        }

        System.out.println("Média da turma: "+media);
        System.out.println("Maior nota: "+ maior+"\nMenor nota: "+ menor );
        System.out.println("Aprovados: "+passou);
    } else{
            System.out.println("Inválido!");
        }
    }
    public  static void ex11(){
        Scanner leitura = new Scanner(System.in);

        char[] charfrase = new char[100];
        int a = 0;
        int e = 0;
        int i = 0;
        int o = 0;
        int u = 0;

        String frase = leitura.nextLine();
        frase = Normalizer.normalize(frase, Normalizer.Form.NFD);
        charfrase = frase.toCharArray();


        for (int c = 0; c < charfrase.length; c++) {
            charfrase[c] = Character.toLowerCase(charfrase[c]);
            if(charfrase[c]=='a'){
                a++;
            } else if (charfrase[c]=='e') {
                e++;
            } else if (charfrase[c]=='i') {
                i++;
            } else if (charfrase[c]=='o') {
                o++;
            } else if (charfrase[c]=='u') {
                u++;
            }

        }

        System.out.println("Vogais na frase: ");
        System.out.println("A: "+a);
        System.out.println("E: "+e);
        System.out.println("I: "+i);
        System.out.println("O: "+o);
        System.out.println("U: "+u);
    }
    public static void ex12(){
        Scanner leitura = new Scanner(System.in);
        Random gerador = new Random();

        String[] opcao = new String[]{"Pedra","Papel","Tesoura"};
        int escolha = 0;
        int aleatorio = 0;
        int escolhaUsusario = 0;
        int vitoria= 0;
        int derrota = 0;
        int empate = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("\n1. Pedra\n2. Papel\n3. Tesoura\n\nDigite um número de 1 a 3: ");
            escolha = leitura.nextInt();
            escolhaUsusario=escolha-1;
            aleatorio = gerador.nextInt(3);

            System.out.println("Sua escolha: "+opcao[escolhaUsusario]);
            System.out.println("Escolha do oponente: "+opcao[aleatorio]);

            int[][] resultado = {
                    {0,-1,1},
                    {1,0,-1},
                    {-1,1,0}
            };
            int result = resultado[escolhaUsusario][aleatorio];

            if (result==1){
                System.out.println("Resultado: Vitória");
                vitoria++;
            } else if (result == -1) {
                System.out.println("Resultado: Derrota");
                derrota++;
            } else{
                System.out.println("Resultado: Empate");
                empate++;
            }
        }
        System.out.println("\nResultado:");
        System.out.println("Vitória(s): "+vitoria);
        System.out.println("Derrota(s): "+derrota);
        System.out.println("Empate(s): "+empate);

    }
    public static void ex13(){
        Scanner leitura = new Scanner(System.in);

        int C = 0;
        int L = 0;
        int XX = 0;
        int X = 0;
        int V = 0;
        int II = 0;
        int I = 0;

        System.out.println("Digite um valor inteiro: ");
        int valor = leitura.nextInt();

        C = valor/100;
        L = (valor-(C*100))/50;
        XX = (valor-(C*100)-(L*50))/20;
        X = (valor-(C*100)-(L*50)-(XX*20))/10;
        V = (valor-(C*100)-(L*50)-(XX*20)-(X*10))/5;
        II = (valor-(C*100)-(L*50)-(XX*20)-(X*10)-(V*5))/2;
        I = (valor-(C*100)-(L*50)-(XX*20)-(X*10)-(V*5)-(II*2));

        System.out.println("Notas de 100: "+ C);
        System.out.println("Notas de 50: "+ L);
        System.out.println("Notas de 20: "+ XX);
        System.out.println("Notas de 10: "+ X);
        System.out.println("Notas de 5: "+ V);
        System.out.println("Notas de 2: "+ II);
        System.out.println("Notas de 1: "+ I);

    }
    public static void ex14(){
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite um número inteiro: ");
        int n = leitura.nextInt();

        int[] numeros = new int[n];
        int[] posicao = new int[n];
        int quantidade = 0;

        System.out.println("Digite "+n+" número(s) inteiro(s):");
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = leitura.nextInt();
        }

        System.out.println("Digite um número inteiro:");
        int x = leitura.nextInt();

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i]==x){
                posicao[quantidade] = i+1;
                quantidade++;
            }
        }

        if (quantidade!=0){
            System.out.println("O número "+x+" existe na sequência.");
        } else {
            System.out.println("O número "+x+" não existe na sequência.");
        }

        for (int i = 0; i < quantidade; i++) {
            System.out.println("Posição: "+(posicao[i]));
        }
        System.out.println("O número aparece "+quantidade+" vezes");
    }
    public static void ex15(){
        Scanner leitura = new Scanner(System.in);

        String[] nomes = new String[10];
        double[] precos = new double[10];
        int[] qtds = new int[10];
        int escolha = 6;
        int quantidade = 0;
        String nome= "";
        boolean encontrado = false;

        while (escolha !=0){
            System.out.println("\nMenu\n\n1. Cadastrar produto (nome, preço, quantidade)\n2. Listar produtos\n3. Atualizar quantidade de um produto pelo nomez\n4. Remover produto pelo nome\n5. Sair\n\nEscolha: ");
            escolha = leitura.nextInt();

            switch (escolha){
                case 1:{
                    System.out.println("Digite o nome do produto: ");
                    nome = leitura.next();
                    for (int i = 0; i < nomes.length; i++) {
                        if (nome.equals(nomes[i])){
                            System.out.println("Produto já cadastrado");
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado){
                        nomes[quantidade]=nome;

                        System.out.println("Digite o preço do produto: ");
                        precos[quantidade] = leitura.nextDouble();

                        System.out.println("Digite a quantidade de produtos: ");
                        qtds[quantidade] = leitura.nextInt();

                        quantidade++;

                        System.out.println("Adicionado com sucesso");
                    }
                    break;
                }

                case 2:{
                    if(quantidade>0){
                        for (int i = 0; i < quantidade; i++) {
                            System.out.println("\nProduto "+(i+1)+":");
                            System.out.println("Nome: "+nomes[i]+"\nPreço: R$ "+precos[i]+"\nQuantidade: "+qtds[i]+"\n");
                        }
                    } else{
                        System.out.println("Nenhum produto cadastrado");
                    }
                    break;
                }

                case 3:{
                    System.out.println("Digite o nome do produdo que deseja alterar a quantidade: ");
                    nome = leitura.next();
                    for (int i = 0; i < nomes.length; i++) {
                        if(nome.equals(nomes[i])){
                            System.out.println("Digite a quantidade: ");
                            qtds[i]= leitura.nextInt();
                            System.out.println("Atualizado com sucesso");
                            encontrado=true;
                            break;
                        }
                    }
                    if (!encontrado){
                        System.out.println("Produto inesxistente");
                    }
                    break;
                }

                case 4:{
                    int remocao = -1;
                    System.out.println("\nDigite o nome do item que deseja excluir");
                    nome = leitura.next();

                    for (int i = 0; i < quantidade; i++) {
                        if (nome.equals(nomes[i])){
                            remocao = i;
                            break;
                        }
                    }
                    if(remocao!=-1){
                        for (int i = remocao; i < quantidade-1; i++) {
                            nomes[i]=nomes[i+1];
                            precos[i]=precos[i+1];
                            qtds[i]=qtds[i+1];
                        }
                        nomes[quantidade-1]=null;
                        precos[quantidade-1]=0;
                        qtds[quantidade-1]=0;

                        quantidade--;

                        System.out.println("Produto removido com sucesso");
                    }
                    break;
                }

                case 5:{
                    System.out.println("Encerrado com sucesso");
                    escolha=0;
                    break;
                }
            }
        }
    }
}