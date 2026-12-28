package defpackage;
public final class zd7 implements Runnable {
    public final byte a;
    public final gj7 b;
    public final qzc c;

    public zd7(gj7 gj7Var, qzc qzcVar, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = qzcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qzc qzcVar = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                gj7Var.m1.remove(Long.valueOf(qzcVar.id));
                return;
            case 1:
                gj7Var.k3(qzcVar, gj7Var.p1, true, null);
                return;
            default:
                gj7Var.getContactsController().a(qzcVar);
                return;
        }
    }
}
