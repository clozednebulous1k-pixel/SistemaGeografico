import java.util.Map;

public class Main {
    public static void main(String[] args) {
        int idCidade = 1;
        int idEstado = 1;
        int idPais = 1;

        Cidade saoPaulo = new Cidade(idCidade++, "São Paulo", 11_904_961, 1521.20);
        Cidade campinas = new Cidade(idCidade++, "Campinas", 1_185_977, 794.57);
        Cidade santos = new Cidade(idCidade++, "Santos", 429_567, 281.03);
        saoPaulo.preencherCarrinhoBonecaMalcriadas();
        campinas.preencherCarrinhoBonecaMalcriadas();
        santos.preencherCarrinhoBonecaMalcriadas();

        Estado sp = new Estado(idEstado++, "São Paulo");
        sp.adicionarCidade(saoPaulo);
        sp.adicionarCidade(campinas);
        sp.adicionarCidade(santos);
        sp.setCapital(saoPaulo);

        Pais brasil = new Pais(idPais++, "Brasil", "Brasília", 8_510_417.77, 213_421_037);
        brasil.adicionarEstado(sp);

        Cidade buenosAires = new Cidade(idCidade++, "Buenos Aires", 3_120_612, 203.30);
        Cidade cordoba = new Cidade(idCidade++, "Córdoba", 1_452_704, 576.00);
        buenosAires.preencherCarrinhoBonecaMalcriadas();
        cordoba.preencherCarrinhoBonecaMalcriadas();
        Estado provinciaBsAs = new Estado(idEstado++, "Buenos Aires");
        provinciaBsAs.adicionarCidade(buenosAires);
        provinciaBsAs.adicionarCidade(cordoba);
        provinciaBsAs.setCapital(buenosAires);
        Pais argentina = new Pais(idPais++, "Argentina", "Buenos Aires", 2_780_400, 45_538_000);
        argentina.adicionarEstado(provinciaBsAs);

        Continente americaSul = new Continente(1, "América do Sul");
        americaSul.adicionarPais(brasil);
        americaSul.adicionarPais(argentina);

        Cidade paris = new Cidade(idCidade++, "Paris", 2_161_732, 105.40);
        Cidade lyon = new Cidade(idCidade++, "Lyon", 516_092, 47.87);
        paris.preencherCarrinhoBonecaMalcriadas();
        lyon.preencherCarrinhoBonecaMalcriadas();
        Estado ileDeFrance = new Estado(idEstado++, "Île-de-France");
        ileDeFrance.adicionarCidade(paris);
        ileDeFrance.adicionarCidade(lyon);
        ileDeFrance.setCapital(paris);
        Pais franca = new Pais(idPais++, "França", "Paris", 643_801, 67_749_632);
        franca.adicionarEstado(ileDeFrance);

        Cidade berlim = new Cidade(idCidade++, "Berlim", 3_755_251, 891.70);
        Cidade munique = new Cidade(idCidade++, "Munique", 1_512_491, 310.70);
        berlim.preencherCarrinhoBonecaMalcriadas();
        munique.preencherCarrinhoBonecaMalcriadas();
        Estado alemanhaEstado = new Estado(idEstado++, "Berlim/Baviera");
        alemanhaEstado.adicionarCidade(berlim);
        alemanhaEstado.adicionarCidade(munique);
        alemanhaEstado.setCapital(berlim);
        Pais alemanha = new Pais(idPais++, "Alemanha", "Berlim", 357_588, 83_262_861);
        alemanha.adicionarEstado(alemanhaEstado);

        Continente europa = new Continente(2, "Europa");
        europa.adicionarPais(franca);
        europa.adicionarPais(alemanha);

        Cidade joanesburgo = new Cidade(idCidade++, "Joanesburgo", 5_635_127, 1_644.96);
        Cidade cidadeDoCabo = new Cidade(idCidade++, "Cidade do Cabo", 4_710_000, 2_446.00);
        joanesburgo.preencherCarrinhoBonecaMalcriadas();
        cidadeDoCabo.preencherCarrinhoBonecaMalcriadas();
        Estado gauteng = new Estado(idEstado++, "Gauteng");
        gauteng.adicionarCidade(joanesburgo);
        gauteng.adicionarCidade(cidadeDoCabo);
        gauteng.setCapital(joanesburgo);
        Pais africaDoSul = new Pais(idPais++, "África do Sul", "Pretória", 1_219_090, 60_414_495);
        africaDoSul.adicionarEstado(gauteng);

        Cidade cairo = new Cidade(idCidade++, "Cairo", 10_025_657, 3_085.00);
        Cidade alexandria = new Cidade(idCidade++, "Alexandria", 5_200_000, 2_679.00);
        cairo.preencherCarrinhoBonecaMalcriadas();
        alexandria.preencherCarrinhoBonecaMalcriadas();
        Estado cairoGov = new Estado(idEstado++, "Cairo");
        cairoGov.adicionarCidade(cairo);
        cairoGov.adicionarCidade(alexandria);
        cairoGov.setCapital(cairo);
        Pais egito = new Pais(idPais++, "Egito", "Cairo", 1_002_450, 109_262_178);
        egito.adicionarEstado(cairoGov);

        Continente africa = new Continente(3, "África");
        africa.adicionarPais(africaDoSul);
        africa.adicionarPais(egito);

        Cidade pequim = new Cidade(idCidade++, "Pequim", 21_893_095, 16_410.54);
        Cidade xangai = new Cidade(idCidade++, "Xangai", 24_870_895, 6_340.50);
        pequim.preencherCarrinhoBonecaMalcriadas();
        xangai.preencherCarrinhoBonecaMalcriadas();
        Estado pequimProv = new Estado(idEstado++, "Pequim");
        pequimProv.adicionarCidade(pequim);
        pequimProv.adicionarCidade(xangai);
        pequimProv.setCapital(pequim);
        Pais china = new Pais(idPais++, "China", "Pequim", 9_596_961, 1_411_750_000);
        china.adicionarEstado(pequimProv);

        Cidade toquio = new Cidade(idCidade++, "Tóquio", 13_988_129, 2_194.07);
        Cidade osaka = new Cidade(idCidade++, "Osaka", 2_725_006, 223.00);
        toquio.preencherCarrinhoBonecaMalcriadas();
        osaka.preencherCarrinhoBonecaMalcriadas();
        Estado toquioPref = new Estado(idEstado++, "Tóquio");
        toquioPref.adicionarCidade(toquio);
        toquioPref.adicionarCidade(osaka);
        toquioPref.setCapital(toquio);
        Pais japao = new Pais(idPais++, "Japão", "Tóquio", 377_975, 124_214_766);
        japao.adicionarEstado(toquioPref);

        Continente asia = new Continente(4, "Ásia");
        asia.adicionarPais(china);
        asia.adicionarPais(japao);

        Cidade mcmurdo = new Cidade(idCidade++, "Base McMurdo", 1_258, 0.00);
        Cidade amundsen = new Cidade(idCidade++, "Base Amundsen-Scott", 150, 0.00);
        mcmurdo.preencherCarrinhoBonecaMalcriadas();
        amundsen.preencherCarrinhoBonecaMalcriadas();
        Estado territorioUsa = new Estado(idEstado++, "Território Antártico (EUA)");
        territorioUsa.adicionarCidade(mcmurdo);
        territorioUsa.adicionarCidade(amundsen);
        territorioUsa.setCapital(mcmurdo);
        Pais antartidaUsa = new Pais(idPais++, "Antártida (estações EUA)", "McMurdo", 14_200_000, 1_500);
        antartidaUsa.adicionarEstado(territorioUsa);

        Cidade palmer = new Cidade(idCidade++, "Estação Palmer", 40, 0.00);
        Cidade rothera = new Cidade(idCidade++, "Base Rothera", 100, 0.00);
        palmer.preencherCarrinhoBonecaMalcriadas();
        rothera.preencherCarrinhoBonecaMalcriadas();
        Estado territorioUK = new Estado(idEstado++, "Território Antártico (Reino Unido)");
        territorioUK.adicionarCidade(palmer);
        territorioUK.adicionarCidade(rothera);
        territorioUK.setCapital(rothera);
        Pais antartidaUK = new Pais(idPais++, "Antártida (estações UK)", "Rothera", 4_500_000, 500);
        antartidaUK.adicionarEstado(territorioUK);

        Continente antartico = new Continente(5, "Antártico");
        antartico.adicionarPais(antartidaUsa);
        antartico.adicionarPais(antartidaUK);

        System.out.println("========== MOSTRAR DADOS DA CIDADE ==========");
        saoPaulo.mostrarDados();

        System.out.println("\n========== BRASIL ==========");
        brasil.mostrarDados();
        brasil.mostrarEstadosECapitais();
        System.out.println("\n--- Estado: capital e cidades ---");
        sp.mostrarCapitalECidades();

        System.out.println("\n========== ARGENTINA ==========");
        argentina.mostrarDados();
        argentina.mostrarEstadosECapitais();
        provinciaBsAs.mostrarCapitalECidades();

        System.out.println("\n========== AMÉRICA DO SUL ==========");
        americaSul.mostrarResumo();

        System.out.println("\n========== EUROPA ==========");
        europa.mostrarResumo();
        franca.mostrarEstadosECapitais();
        alemanha.mostrarEstadosECapitais();

        System.out.println("\n========== ÁFRICA ==========");
        africa.mostrarResumo();
        africaDoSul.mostrarEstadosECapitais();
        egito.mostrarEstadosECapitais();

        System.out.println("\n========== ÁSIA ==========");
        asia.mostrarResumo();
        china.mostrarEstadosECapitais();
        japao.mostrarEstadosECapitais();

        System.out.println("\n========== ANTÁRTICO ==========");
        antartico.mostrarResumo();
        antartidaUsa.mostrarEstadosECapitais();
        antartidaUK.mostrarEstadosECapitais();

        System.out.println("\n--- Verificar se país faz parte do continente ---");
        Pais chile = new Pais(idPais++, "Chile", "Santiago", 756_102, 19_493_184);
        System.out.println("Brasil na América do Sul? " + (americaSul.contemPais(brasil) ? "sim" : "não"));
        System.out.println("Chile na América do Sul (não adicionado)? " + (americaSul.contemPais(chile) ? "sim" : "não"));

        Map<String, Object> resultado = americaSul.verificarPaisNoContinente(brasil);
        System.out.println("\nMap (verificarPaisNoContinente - Brasil):");
        System.out.println("  Nome continente: " + resultado.get("nomeContinente"));
        System.out.println("  ID: " + resultado.get("id"));
        System.out.println("  Lista de países: " + resultado.get("listaPaises"));
        System.out.println("  Faz parte? " + ((Boolean) resultado.get("fazParte") ? "sim" : "não"));
    }
}
