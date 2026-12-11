package defpackage;
public final class wc6 extends y1 {
    public final uc6 a;
    public boolean b;
    public int c;

    public wc6(uc6 uc6Var) {
        this.a = uc6Var;
    }

    @Override
    public final boolean b(rl0 rl0Var) {
        if (!(rl0Var instanceof bd6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final rl0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final qm2 h(vr3 vr3Var) {
        if (vr3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return qm2.a(vr3Var.b);
    }
}
