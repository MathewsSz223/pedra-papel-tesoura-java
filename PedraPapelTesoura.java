public class PedraPapelTesoura {
    public static void main(String[] args){
        int jogador = (int) (Math.random() * 3) +1;
        int computador = (int) (Math.random() *3) +1;
        String opcaojogador = "";
        String opcaocomputador="";
        switch (jogador){
            case 1:
                opcaojogador = "tesoura";
                break;
                case 2:
                    opcaojogador = "pedra";
                    break;
                    case 3:
                        opcaojogador = "papel";
                        break;
        }
         switch(computador){
        case 1:
            opcaocomputador = "tesoura";
            break;
            case 2:
                opcaocomputador = "pedra";
                break;
                case 3:
                    opcaocomputador = "papel";
                    break;
    }

    System.out.println("Jogador escolheu:" + opcaojogador);
    System.out.println("Computador escolheu:" + opcaocomputador);

    if (opcaojogador.equals (opcaocomputador)){
        System.out.println("Empate!");
    }else if(
        (opcaojogador.equals ("tesoura") && opcaocomputador.equals ("papel")) ||
        (opcaojogador.equals ("pedra") && opcaocomputador.equals ("tesoura")) ||
        (opcaojogador.equals ("papel") && opcaocomputador.equals ("pedra"))
    ){
        System.out.println("Jogador venceu!");
}else{
    System.out.println("Computador venceu!");
    }
}
}
