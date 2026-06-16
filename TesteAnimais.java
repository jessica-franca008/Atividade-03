public class TesteAnimais {

    public static void main(String[] args) {

        Animal[] animais = new Animal[10];

        animais[0] = new Cachorro("Lula", 3);
        animais[1] = new Cavalo("Pé de Pano", 5);
        animais[2] = new Preguica("Bolsonaro", 2);
        animais[3] = new Cachorro("Caramelo", 4);
        animais[4] = new Cavalo("Pica-Pau", 6);
        animais[5] = new Preguica("Bruxa", 1);
        animais[6] = new Cachorro("Jacob", 2);
        animais[7] = new Cavalo("Edward", 7);
        animais[8] = new Preguica("Bella", 3);
        animais[9] = new Cachorro("Caramelo 2", 5);

        for (Animal animal : animais) {
            System.out.print(animal.nome + " - ");
            animal.emitirSom();
        }

    }

}