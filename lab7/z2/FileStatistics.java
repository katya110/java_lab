public class FileStatistics {
    private final int lines;
    private final int characters;

    public FileStatistics(int lines, int characters) {
        this.lines = lines;
        this.characters = characters;
    }

    public int getLines() {
        return lines;
    }

    public int getCharacters() {
        return characters;
    }
}
