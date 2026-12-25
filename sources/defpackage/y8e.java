package defpackage;
public final class y8e extends f9e {
    public final transient int r;
    public final transient int s;
    public final f9e w;

    public y8e(f9e f9eVar, int i, int i2) {
        super((byte) 4);
        this.w = f9eVar;
        this.r = i;
        this.s = i2;
    }

    @Override
    public final Object get(int i) {
        nsf.a(i, this.s);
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
    public final f9e subList(int i, int i2) {
        nsf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
