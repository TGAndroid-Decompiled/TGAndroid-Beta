package defpackage;
public final class zd6 extends x1 {
    public final xd6 a;
    public boolean b;
    public int c;

    public zd6(xd6 xd6Var) {
        this.a = xd6Var;
    }

    @Override
    public final boolean b(im0 im0Var) {
        if (!(im0Var instanceof ee6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final im0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final km2 h(bt3 bt3Var) {
        if (bt3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return km2.a(bt3Var.b);
    }
}
