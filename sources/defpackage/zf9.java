package defpackage;
public final class zf9 implements Runnable {
    public final byte a;
    public final ag9 b;

    public zf9(ag9 ag9Var, byte b) {
        this.a = b;
        this.b = ag9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ag9 ag9Var = this.b;
        switch (b) {
            case 0:
                int i = ag9Var.a;
                bg9 bg9Var = ag9Var.w;
                if (i == 0) {
                    bg9Var.dismiss();
                    return;
                } else {
                    bg9Var.onBackPressed();
                    return;
                }
            default:
                pm.J3(ag9Var.n.d);
                return;
        }
    }
}
