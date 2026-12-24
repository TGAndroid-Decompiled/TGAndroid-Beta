package defpackage;
public final class wje extends dke {
    public final transient int c;
    public final transient int d;
    public final dke e;

    public wje(dke dkeVar, int i, int i2) {
        this.e = dkeVar;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override
    public final Object get(int i) {
        ouf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override
    public final Object[] l() {
        return this.e.l();
    }

    @Override
    public final dke subList(int i, int i2) {
        ouf.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.d;
    }
}
