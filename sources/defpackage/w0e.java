package defpackage;
public final class w0e extends d1e {
    public final transient int r;
    public final transient int s;
    public final d1e w;

    public w0e(d1e d1eVar, int i, int i2) {
        super((byte) 4);
        this.w = d1eVar;
        this.r = i;
        this.s = i2;
    }

    @Override
    public final Object get(int i) {
        vjf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override
    public final int size() {
        return this.s;
    }

    @Override
    public final Object[] v() {
        return this.w.v();
    }

    @Override
    public final d1e subList(int i, int i2) {
        vjf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
