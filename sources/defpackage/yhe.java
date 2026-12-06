package defpackage;
public final class yhe extends rhc {
    public boolean b;
    public final Object c;

    public yhe(Object obj) {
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
        ka5.n();
        return null;
    }
}
