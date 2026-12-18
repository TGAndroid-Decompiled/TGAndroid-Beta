package defpackage;
public final class xue extends xsc {
    public boolean b;
    public final Object c;

    public xue(Object obj) {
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
        wd5.o();
        return null;
    }
}
