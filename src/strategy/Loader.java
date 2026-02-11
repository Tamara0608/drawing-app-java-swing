package strategy;

import java.io.File;

public class Loader<T> {

    private LoadStrategy<T> strategy;

    public Loader(LoadStrategy<T> strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(LoadStrategy<T> strategy) {
        this.strategy = strategy;
    }

    public T load(File file) throws Exception {
        return strategy.load(file);
    }
}
