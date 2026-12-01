package defpackage;
public final class zo3 implements Runnable {
    public final byte a;
    public final ip3 b;

    public zo3(ip3 ip3Var, byte b) {
        this.a = b;
        this.b = ip3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ip3 ip3Var = this.b;
        switch (b) {
            case 0:
                ip3Var.d(null);
                return;
            case 1:
                ip3Var.g = true;
                ip3Var.d(null);
                return;
            case 2:
                ip3Var.d(null);
                return;
            default:
                ip3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
