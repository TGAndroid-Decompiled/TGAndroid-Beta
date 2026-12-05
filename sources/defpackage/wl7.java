package defpackage;
public final class wl7 implements Runnable {
    public final byte a;
    public final yl7 b;

    public wl7(yl7 yl7Var, byte b) {
        this.a = b;
        this.b = yl7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yl7 yl7Var = this.b;
        switch (b) {
            case 0:
                yl7Var.z();
                return;
            case 1:
                yl7Var.a();
                return;
            default:
                yl7Var.o(true);
                return;
        }
    }
}
