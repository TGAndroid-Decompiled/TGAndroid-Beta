package defpackage;
public final class zd7 implements Runnable {
    public final byte a;
    public final ie7 b;

    public zd7(ie7 ie7Var, byte b) {
        this.a = b;
        this.b = ie7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ie7 ie7Var = this.b;
        switch (b) {
            case 0:
                ie7Var.e();
                return;
            case 1:
                ie7.k(ie7Var.q, true, true);
                return;
            default:
                ie7Var.e();
                return;
        }
    }
}
