package defpackage;
public final class y58 implements Runnable {
    public final byte a;
    public final b68 b;

    public y58(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                b68Var.c = null;
                iv8 iv8Var = b68Var.a;
                if (iv8Var != null) {
                    iv8Var.o2();
                    return;
                }
                return;
            default:
                b68Var.b();
                return;
        }
    }
}
