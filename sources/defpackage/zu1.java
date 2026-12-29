package defpackage;
public final class zu1 implements Runnable {
    public final byte a;
    public final kv1 b;
    public final bxb c;

    public zu1(kv1 kv1Var, bxb bxbVar, byte b) {
        this.a = b;
        this.b = kv1Var;
        this.c = bxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bxb bxbVar = this.c;
        kv1 kv1Var = this.b;
        switch (b) {
            case 0:
                v41.b0(kv1Var.a).Q(2131623990, 36, fj6.a0(null, null, 2131742147, bxbVar.title)).k(true);
                return;
            case 1:
                kv1Var.i(bxbVar);
                return;
            case 2:
                kv1Var.a(bxbVar);
                return;
            default:
                kv1Var.a.La(bxbVar);
                return;
        }
    }
}
