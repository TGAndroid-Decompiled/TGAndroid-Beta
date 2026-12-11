package defpackage;
public final class wp1 implements Runnable {
    public final byte a;
    public final zz b;

    public wp1(zz zzVar, byte b) {
        this.a = b;
        this.b = zzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zz zzVar = this.b;
        switch (b) {
            case 0:
                am.H3(zzVar);
                return;
            default:
                oo8 oo8Var = (oo8) zzVar.g2;
                td2 td2Var = oo8Var.n;
                if (td2Var != null && td2Var.getDelegate() != null) {
                    oo8Var.n.getDelegate().p1(oo8Var.n, false);
                    return;
                }
                return;
        }
    }
}
