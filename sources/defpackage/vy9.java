package defpackage;
public final class vy9 extends nle {
    public final zy9 a;

    public vy9(zy9 zy9Var) {
        this.a = zy9Var;
    }

    @Override
    public final boolean a(int i, int i2) {
        zy9 zy9Var = this.a;
        return ((wy9) zy9Var.n.get(i)).equals(zy9Var.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        zy9 zy9Var = this.a;
        if (((wy9) zy9Var.n.get(i)).a.h == ((wy9) zy9Var.r.get(i2)).a.h) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        return this.a.r.size();
    }

    @Override
    public final int d() {
        return this.a.n.size();
    }
}
