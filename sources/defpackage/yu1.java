package defpackage;
public final class yu1 implements Runnable {
    public final byte a;
    public final kv1 b;
    public final tub c;

    public yu1(kv1 kv1Var, tub tubVar, byte b) {
        this.a = b;
        this.b = kv1Var;
        this.c = tubVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tub tubVar = this.c;
        kv1 kv1Var = this.b;
        switch (b) {
            case 0:
                u41.b0(kv1Var.a).Q(2131623990, 36, ki6.a0(null, null, 2131742182, tubVar.title)).k(true);
                return;
            case 1:
                kv1Var.i(tubVar);
                return;
            case 2:
                kv1Var.a(tubVar);
                return;
            default:
                kv1Var.a.La(tubVar);
                return;
        }
    }
}
