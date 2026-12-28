package defpackage;
public final class z6h extends b5f {
    public boolean b;
    public final Object c;

    public z6h(Object obj) {
        super((byte) 12);
        this.c = obj;
    }

    @Override
    public final boolean hasNext() {
        if (!this.b) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        if (!this.b) {
            this.b = true;
            return this.c;
        }
        ua5.n();
        return null;
    }
}
