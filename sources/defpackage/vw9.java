package defpackage;
public final class vw9 implements Runnable {
    public final byte a;
    public final yw9 b;

    public vw9(yw9 yw9Var, byte b) {
        this.a = b;
        this.b = yw9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yw9 yw9Var = this.b;
        switch (b) {
            case 0:
                if (yw9Var.W != 0) {
                    yw9Var.V = true;
                    return;
                }
                return;
            default:
                yw9Var.c();
                return;
        }
    }
}
