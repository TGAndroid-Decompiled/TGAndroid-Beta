package defpackage;
public final class w1g extends x1g {
    public final transient int r;
    public final transient int s;
    public final x1g w;

    public w1g(x1g x1gVar, int i, int i2) {
        super((byte) 0);
        this.w = x1gVar;
        this.r = i;
        this.s = i2;
    }

    @Override
    public final int g() {
        return this.w.h() + this.r + this.s;
    }

    @Override
    public final Object get(int i) {
        x2i.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override
    public final int h() {
        return this.w.h() + this.r;
    }

    @Override
    public final Object[] k() {
        return this.w.k();
    }

    @Override
    public final int size() {
        return this.s;
    }

    @Override
    public final x1g subList(int i, int i2) {
        x2i.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
