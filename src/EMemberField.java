public enum EMemberField {
    CONVERSAO("conversion_rate");

    // Atributo para armazenar o valor da string
    private final String value;

    // Construtor (deve ser privado ou pacote-privado)
    EMemberField(String value) {
        this.value = value;
    }

    // Método Getter para recuperar o valor
    public String getValue() {
        return value;
    }
}
