package NivelIntermediario.Desafios;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Desafio3 {

    public static void main(String[] args) {

        List<Ninja> ninjas = new ArrayList<>();
        List<NinjaKekkeiGenkai> ninjasKG = new ArrayList<>();

        boolean onOff = true;
        boolean onOff2 = true;

        Scanner scanner = new Scanner(System.in);

        String texto = "Você foi redirecionado ao menu anterior! \n. \n. \n.)";

        String[] textoNome = new String[5];
        textoNome[0] = "Nome: ";
        textoNome[1] = "Idade: ";
        textoNome[2] = "Missão: ";
        textoNome[3] = "Nivel de Dificuldade: ";
        textoNome[4] = "Status da Missão: ";

        //System.out.println(ninjas.length);

        while (onOff) {

            System.out.println("Seja bem-vindo ao sistema de gerenciamento de " +
                    "cadastro de ninjas de Konoha, escolhe as opções abaixo: " +
                    "\nO sistema atual trabalha apenas com 10 cadastros simultâneos, agradecemos pela compreessão!" +
                    "\n \n 1 - Cadastre um novo ninja! \n 2 - Liste os ninjas existentes!  \n 3 - Atualizar Habilidade Especial! \n 4 - Apague um ninja!");

            int n1 = Integer.parseInt(scanner.nextLine());
            switch (n1) {
                case 1:
                    while (onOff2) {

                        System.out.println("Deseja criar um novo ninja ? Caso sim, digite 1, caso não digite 0 (Zero): ");
                        /*Não estou usando o scanner.nextInt pois ele deixa um espaço sobrando e buga o sistema,
                         * logo, minha preferencia é usar o metodo que evita erros ou problemas*/
                        int n2 = Integer.parseInt(scanner.nextLine());
                        if (n2 == 0) {
                            break;
                        } else {
                            System.out.println("Escolha entre: \n1 - Ninja\n2 - Ninja Clã KekkeiGenkai");
                            int n3 = Integer.parseInt(scanner.nextLine());

                            if(n3 == 1){
                                Ninja novoNinja = new Ninja();
                                System.out.println(textoNome[0]);
                                novoNinja.nome = scanner.nextLine();
                                System.out.println(textoNome[1]);
                                novoNinja.idade = Integer.parseInt(scanner.nextLine());
                                System.out.println(textoNome[2]);
                                novoNinja.missao = scanner.nextLine();
                                System.out.println(textoNome[3]);
                                novoNinja.nivelDeDificuldade = scanner.nextLine();
                                System.out.println(textoNome[4]);
                                novoNinja.statusMissao = scanner.nextLine();
                                ninjas.add(novoNinja);
                            } else {
                                NinjaKekkeiGenkai novoNinja = new NinjaKekkeiGenkai();
                                System.out.println(textoNome[0]);
                                novoNinja.nome = scanner.nextLine();
                                System.out.println(textoNome[1]);
                                novoNinja.idade = Integer.parseInt(scanner.nextLine());
                                System.out.println(textoNome[2]);
                                novoNinja.missao = scanner.nextLine();
                                System.out.println(textoNome[3]);
                                novoNinja.nivelDeDificuldade = scanner.nextLine();
                                System.out.println(textoNome[4]);
                                novoNinja.statusMissao = scanner.nextLine();
                                System.out.println("Habilidade Especial: ");
                                novoNinja.habilidadeEspecial = scanner.nextLine();
                                ninjasKG.add(novoNinja);
                            }
                        }
                    }
                    System.out.println(texto);
                    break;

                    case 2:
                    for (int i = 0; i < ninjas.size(); i++) {
                        ninjas.get(i).mostrarInformacoes();
                    }
                    for (int i = 0; i < ninjasKG.size(); i++) {
                        ninjasKG.get(i).mostrarInformacoes();
                    }

                    System.out.println(texto);
                    break;

                    case 3:
                        System.out.println("Escolha um ninja para alterar a habilidade especial: ");
                        for (int i = 0; i < ninjasKG.size(); i++) {
                            System.out.println("Ninja " + i + ": ");
                            System.out.println("Nome: " + ninjasKG.get(i).nome);
                            System.out.println("Habilidade especial: ");
                            ninjasKG.get(i).mostrarHabilidadeEspecial();
                            System.out.println("\n");
                        }
                        System.out.println("Digite o número do ninja escolhido: ");
                        int n = Integer.parseInt(scanner.nextLine());

                        System.out.println("Digite a nova habilidade especial: ");
                        ninjasKG.get(n).habilidadeEspecial = scanner.nextLine();

                        System.out.println(texto);
                        break;

                case 4:
                    System.out.println("Escolha 1 para deletar Ninja, escolha 2 para um Ninja com kekkengekai: ");
                    int n2 = Integer.parseInt(scanner.nextLine());

                    if(n2 == 1){
                        for (int i = 0; i < ninjas.size(); i++) {
                            System.out.println("Ninja " + i + ": ");
                            ninjas.get(i).mostrarInformacoes();
                        }

                        System.out.println("Escolha o número do ninja para remover: ");
                        int n3 = Integer.parseInt(scanner.nextLine());

                        ninjas.remove(n3);
                        System.out.println("O ninja da posição " + n3 + " foi removido com sucesso!");

                    } else {
                        for (int i = 0; i < ninjasKG.size(); i++) {
                            System.out.println("Ninja " + i + ": ");
                            ninjasKG.get(i).mostrarInformacoes();
                        }

                        System.out.println("Escolha o número do ninja para remover: ");
                        int n3 = Integer.parseInt(scanner.nextLine());

                        ninjasKG.remove(n3);
                        System.out.println("O ninja da posição " + n3 + " foi removido com sucesso!");
                    }

                    System.out.println(texto);
                    break;

                default:
                    System.out.println("Você digitou uma opção invalida!");
                    break;
            }
        }
    }
}



class Ninja {

        String nome;
        int idade;
        String missao;
        String nivelDeDificuldade;
        String statusMissao;

        void mostrarInformacoes(){
            System.out.println("Nome: " + nome + "\n" + "Idade: " + idade + "\n" + "Missão: " + missao + "\n" + "Nível de Dificuldade: " + nivelDeDificuldade + "\n" + "Status Da Missão: " +statusMissao + "\n");
        }
}

class NinjaKekkeiGenkai extends Ninja {

    String habilidadeEspecial;

    void mostrarHabilidadeEspecial() {
        System.out.println(habilidadeEspecial);
    }

    @Override
    void mostrarInformacoes() {
        System.out.println("Nome: " + nome + "\n" + "Idade: " + idade + "\n" + "Missão: " + missao + "\n" + "Nível de Dificuldade: " + nivelDeDificuldade + "\n" + "Status Da Missão: " +statusMissao + "\n" + "Habilidade Especial: " + habilidadeEspecial + "\n");
    }
}