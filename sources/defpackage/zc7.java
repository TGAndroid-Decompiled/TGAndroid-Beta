package defpackage;
public final class zc7 implements fy2 {
    public final byte a;
    public final jr b;
    public final kn6 c;
    public final p67 d;

    public zc7(jr jrVar, kn6 kn6Var, p67 p67Var, byte b) {
        this.a = b;
        this.b = jrVar;
        this.c = kn6Var;
        this.d = p67Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        p67 p67Var = this.d;
        kn6 kn6Var = this.c;
        jr jrVar = this.b;
        bd7 bd7Var = (bd7) obj;
        switch (b) {
            case 0:
                bd7Var.v(jrVar.b, (xc7) jrVar.c, kn6Var, p67Var);
                return;
            default:
                bd7Var.t(jrVar.b, (xc7) jrVar.c, kn6Var, p67Var);
                return;
        }
    }
}
