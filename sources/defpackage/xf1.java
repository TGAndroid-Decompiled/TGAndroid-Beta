package defpackage;
public final class xf1 implements Runnable {
    public final byte a;
    public final zf1 b;

    public xf1(zf1 zf1Var, byte b) {
        this.a = b;
        this.b = zf1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zf1 zf1Var = this.b;
        switch (b) {
            case 0:
                yf1 yf1Var = zf1Var.a;
                if (yf1Var != null) {
                    yf1Var.d.requestFocus();
                    nm.J3(zf1Var.a.d);
                    return;
                }
                return;
            default:
                zf1Var.h0();
                return;
        }
    }
}
