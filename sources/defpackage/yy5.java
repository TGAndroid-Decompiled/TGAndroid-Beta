package defpackage;
public final class yy5 extends khc {
    public final Object b;
    public boolean c;

    public yy5(Object obj) {
        super((byte) 0);
        this.b = obj;
    }

    @Override
    public final boolean hasNext() {
        return !this.c;
    }

    @Override
    public final Object next() {
        if (!this.c) {
            this.c = true;
            return this.b;
        }
        ea5.o();
        return null;
    }
}
