package defpackage;
public final class xn7 implements Runnable {
    public final byte a;
    public final eo7 b;

    public xn7(eo7 eo7Var, byte b) {
        this.a = b;
        this.b = eo7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eo7 eo7Var = this.b;
        switch (b) {
            case 0:
                hl.u1(eo7Var.l1);
                return;
            default:
                hl.F3(eo7Var.m1.getEditText());
                return;
        }
    }
}
