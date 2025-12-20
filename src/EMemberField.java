public enum EMemberField {
    CONVERSAO("conversion_rate");

    // 2. Atributo para armazenar o valor da string
    private final String value;

    // 3. Construtor (deve ser privado ou pacote-privado)
    EMemberField(String value) {
        this.value = value;
    }

    // 4. Método Getter para recuperar o valor
    public String getValue() {
        return value;
    }
}
