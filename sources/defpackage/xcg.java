package defpackage;
public final class xcg extends ddg {
    public final transient int r;
    public final transient int s;
    public final ddg w;

    public xcg(ddg ddgVar, int i, int i2) {
        super((byte) 3);
        this.w = ddgVar;
        this.r = i;
        this.s = i2;
    }

    @Override
    public final Object get(int i) {
        uci.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override
    public final Object[] r() {
        return this.w.r();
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
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override
    public final ddg subList(int i, int i2) {
        uci.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
