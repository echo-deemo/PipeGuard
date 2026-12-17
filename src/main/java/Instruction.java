public class Instruction {
    private final String keyword;
    private final String argument;
    private final int rowNumber;

    public Instruction(String keyword, String argument, int rowNumber) {
        this.keyword = keyword;
        this.argument = argument;
        this.rowNumber = rowNumber;
    }

    public String getKeyword() {
        return keyword;
    }

    public String getArgument() {
        return argument;
    }

    public int getRowNumber() {
        return rowNumber;
    }

    public String toString(){
        return rowNumber + " " + keyword + " " + argument;
    }
}