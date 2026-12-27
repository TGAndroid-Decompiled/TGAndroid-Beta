package defpackage;
public final class xs9 implements Runnable {
    public final byte a;
    public final ys9 b;

    public xs9(ys9 ys9Var, byte b) {
        this.a = b;
        this.b = ys9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ys9 ys9Var = this.b;
        switch (b) {
            case 0:
                int i = ys9Var.a;
                zs9 zs9Var = ys9Var.w;
                if (i == 0) {
                    zs9Var.dismiss();
                    return;
                } else {
                    zs9Var.onBackPressed();
                    return;
                }
            default:
                an.J3(ys9Var.n.d);
                return;
        }
    }
}
