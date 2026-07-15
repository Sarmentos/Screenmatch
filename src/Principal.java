public class Principal {
    void main(){
        Filme meuFilme = new Filme();
        meuFilme.nome = "O poderos chefão";
        meuFilme.anoDeLamcamento = 1970;
        meuFilme.duracaoEmMinutos = 180;

        System.out.println(meuFilme.nome);
        System.out.println(meuFilme.anoDeLamcamento);
        System.out.println(meuFilme.duracaoEmMinutos);
    }
}
