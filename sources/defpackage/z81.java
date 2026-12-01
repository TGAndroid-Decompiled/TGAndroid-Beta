package defpackage;
public final class z81 implements Runnable {
    public final byte a;
    public final w91 b;

    public z81(w91 w91Var, byte b) {
        this.a = b;
        this.b = w91Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w91 w91Var = this.b;
        switch (b) {
            case 0:
                w91Var.k0(false);
                return;
            default:
                w91Var.b0();
                return;
        }
    }
}
