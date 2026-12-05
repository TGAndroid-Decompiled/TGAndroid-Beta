package defpackage;
public final class zmd extends bnd {
    public final transient int h;
    public final transient int n;
    public final bnd r;

    public zmd(bnd bndVar, int i, int i2) {
        super((byte) 0);
        this.r = bndVar;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final Object get(int i) {
        xff.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override
    public final Object[] k() {
        return this.r.k();
    }

    @Override
    public final bnd subList(int i, int i2) {
        xff.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
