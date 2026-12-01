package defpackage;
public final class wy0 extends ec9 {
    public final ec9 a;
    public final xy0 b;

    public wy0(xy0 xy0Var, ec9 ec9Var) {
        this.b = xy0Var;
        this.a = ec9Var;
    }

    @Override
    public final void a() {
        this.a.a();
    }

    @Override
    public final void b(int i, int i2) {
        this.a.b(i + (!((zy0) this.b.f).F1 ? 1 : 0), i2);
    }

    @Override
    public final void c(int i, int i2, Object obj) {
        this.a.c(i + (!((zy0) this.b.f).F1 ? 1 : 0), i2, obj);
    }

    @Override
    public final void d(int i, int i2) {
        this.a.d(i + (!((zy0) this.b.f).F1 ? 1 : 0), i2);
    }

    @Override
    public final void e(int i, int i2) {
        int i3 = !((zy0) this.b.f).F1 ? 1 : 0;
        this.a.e(i + i3, i2 + i3);
    }

    @Override
    public final void f(int i, int i2) {
        this.a.f(i + (!((zy0) this.b.f).F1 ? 1 : 0), i2);
    }
}
