package defpackage;
public final class yf1 implements Runnable {
    public final byte a;
    public final ag1 b;

    public yf1(ag1 ag1Var, byte b) {
        this.a = b;
        this.b = ag1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ag1 ag1Var = this.b;
        switch (b) {
            case 0:
                zf1 zf1Var = ag1Var.a;
                if (zf1Var != null) {
                    zf1Var.d.requestFocus();
                    nm.J3(ag1Var.a.d);
                    return;
                }
                return;
            default:
                ag1Var.h0();
                return;
        }
    }
}
