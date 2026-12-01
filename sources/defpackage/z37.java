package defpackage;
public final class z37 implements Runnable {
    public final byte a;
    public final i47 b;

    public z37(i47 i47Var, byte b) {
        this.a = b;
        this.b = i47Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i47 i47Var = this.b;
        switch (b) {
            case 0:
                i47Var.e();
                return;
            case 1:
                i47.k(i47Var.q, true, true);
                return;
            default:
                i47Var.e();
                return;
        }
    }
}
