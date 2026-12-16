package it.unibo.es1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Implementation of the Logics interface.
 */
public class LogicsImpl implements Logics {

    private static final String ERROR_MESSAGE = "Unimplemented method";
    private static final Boolean OUT = false;
    private static final Boolean IN = true;
    private final int size;
    private final List<Integer> values;
    /**
     * Constructor.
     *
     * @param size the size of the logics
     */
    public LogicsImpl(final int size) {
        this.size = size;
        this.values = new ArrayList<>(size);
        for (int i = 0;i < size;i++) {
            this.values.add(0);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int size() {
        return this.size;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Integer> values() {
        return this.values;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Boolean> enabledStates() {
        List<Boolean> states = new ArrayList<>();
        for (int elem : this.values) {
            states.add(elem >= this.size ? OUT : IN);
        }
        return states;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int hit(final int elem) {
        int value = this.values.get(elem);
        value++;
        this.values.set(elem, value);
        return this.values.get(elem);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String result() {
        String result = "<<";
        Iterator<Integer> it = this.values.iterator();
        while (it.hasNext()){
            int elem = it.next();
            String stringElem = Integer.toString(elem);
            result = result.concat(stringElem);
            if (it.hasNext()) {
                result = result.concat("|");
            }
        }
        result = result.concat(">>");
        return result;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean toQuit() {
        Iterator<Integer> it = this.values.iterator();
        int prev = it.next();
        while (it.hasNext()) {
            int curr = it.next();
            if (prev != curr) {
                return false;
            }
        }
        return true;
    }
}
