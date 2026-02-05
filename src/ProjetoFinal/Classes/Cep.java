package ProjetoFinal.Classes;

public class Cep {
    String cep;
    String logradouro;
    String rua;
    String complemento;
    int unidade;
    String bairro;
    String localidade;
    String uf;
    String estado;
    String regiao;
    int ibge;
    int gia;
    int ddd;
    int siafi;

    public Cep(String cep, String rua) {
        this.cep = cep;
        this.rua = rua;
    }

    public Cep(CepRecord meuceprecord){
        this.cep = meuceprecord.cep();
        this.rua = meuceprecord.logradouro();
        this.bairro = meuceprecord.bairro();
    }



    @Override
    public String toString() {
        return """
                Cep: %s
                Logradouro: %s
                Rua: %s
                Complemento: %s
                Unidade: %d
                Bairro: %s
                Localidade: %s
                UF: %s
                Estado: %s
                Região: %s
                IBGE: %d
                GIA: %d
                DDD: %d
                Siafi: %d
                """.formatted(cep,
                logradouro,
                rua,
                complemento,
                unidade,
                bairro,
                localidade,
                uf,
                estado,
                regiao,
                ibge,
                gia,
                ddd,
                siafi);
    }
}
