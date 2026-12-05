package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class xy5 implements Iterator {
    public static final xy5 a;
    public static final xy5[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new xy5[]{r0};
    }

    public static xy5 valueOf(String str) {
        return (xy5) Enum.valueOf(xy5.class, str);
    }

    public static xy5[] values() {
        return (xy5[]) b.clone();
    }

    @Override
    public final boolean hasNext() {
        return false;
    }

    @Override
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override
    public final void remove() {
        q4f.o("no calls to next() since the last call to remove()", false);
    }
}
