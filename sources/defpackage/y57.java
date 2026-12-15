package defpackage;
public final class y57 implements ew2 {
    public final byte a;
    public final kq b;
    public final zg6 c;
    public final lz6 d;

    public y57(kq kqVar, zg6 zg6Var, lz6 lz6Var, byte b) {
        this.a = b;
        this.b = kqVar;
        this.c = zg6Var;
        this.d = lz6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        lz6 lz6Var = this.d;
        zg6 zg6Var = this.c;
        kq kqVar = this.b;
        a67 a67Var = (a67) obj;
        switch (b) {
            case 0:
                a67Var.u(kqVar.b, (w57) kqVar.c, zg6Var, lz6Var);
                return;
            default:
                a67Var.s(kqVar.b, (w57) kqVar.c, zg6Var, lz6Var);
                return;
        }
    }
}
