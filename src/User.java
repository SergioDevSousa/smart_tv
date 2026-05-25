public class User {
    public static void main(String[] args) throws Exception {

        SmartTv smartTv = new SmartTv();

        smartTv.diminuirVolume();
        smartTv.diminuirVolume();
        smartTv.diminuirVolume();
        smartTv.aumentarVolume();

        System.err.println("Canal atual: " + smartTv.canal);

        smartTv.mudarCanal(13);
        System.err.println("Canal atual: " + smartTv.canal);


        System.err.println("Volume em: " + smartTv.volume);

        System.err.println("TV Ligada ? " + smartTv.ligada);
        System.err.println("Canal atual: " + smartTv.canal);
        System.err.println("Volume em: " + smartTv.volume);

        smartTv.ligar();
        System.err.println("Novo Status -> TV Ligada ? " + smartTv.ligada);

        smartTv.desligar();
        System.err.println("Novo Status -> TV Ligada ? " + smartTv.ligada);


    }
}
