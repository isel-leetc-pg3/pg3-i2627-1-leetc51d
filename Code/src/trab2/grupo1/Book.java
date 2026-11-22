package trab2.grupo1;

public record Book(String title, String author, int year, String editor, String isbn, BookGenre genre) {
    /**
     * Verifica a igualdade entre este Book e o objeto recebido no parâmetro obj.
     * @param obj   referência do objeto a comparar.
     * @return true se os dois objetos tiverem o mesmo ISBN; false, caso contrário
     */
    public boolean equals(Object obj) {
        // ToDo
    }
    // Implementar pelos alunos
    public int hashCode() {
        // ToDo
    }

    /**
     * Retorna uma ‘string’ com o formato: "Book:{title: <title>, author: <author>, year: <year>, editor: <editor>,
     * isbn: <isbn>, genre: <genre>}", onde os 'tokens' envolvidos entre os caracteres '<' e '>', incluídos, correspondem
     * aos atributos do livro.
     * Versão base: considere que os atributos de book não incluem o caractere separador (ou seja, não incluem o caractere vírgula).
     * Versão valorizada: se os atributos title, author ou editor incluírem caracteres vírgula, os mesmos devem ficar envolvidos entre
     * caracteres aspas na 'string' retornada.
     * @return Uma 'string' com a representação do estado deste objeto.
     */
    public String toString() {
        // Grupo2: ToDo by students
        return null;
    }

    /**
     * Recebe no parâmetro line uma 'string' com o formato: "Book:{title: <title>, author: <author>, year: <year>,
     * editor: <editor>, isbn: <isbn>, genre: <genre>}", e retorna um novo Book iniciado com os valores definidos
     * pelos 'tokens' envolvidos entre os caracteres '<' e '>', inclusíve. Produz a exceção IllegalArgumentException
     * com a mensagem "Invalid book format" se a 'string' recebida no parâmetro line não cumprir, escrupulosamente,
     * o formato definido.
     * Versão base: considere que os atributos de book não incluem o caractere separador (ou seja, não incluem o caractere vírgula).
     * Versão valorizada: suporta que o valor esteja envolvido entre aspas. Um valor está envolvido entre aspas quando
     * @param line String com os valores que definem os atributos de um Book.
     * @return Um Book iniciado com os valores definidos em line.
     */
    public static Book parse(String line) {
        // Grupo2: ToDo by students
        return null;
    }
}
