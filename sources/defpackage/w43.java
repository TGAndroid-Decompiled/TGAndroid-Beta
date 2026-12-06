package defpackage;
public final class w43 implements Runnable {
    public final byte a;
    public final x43 b;
    public final x23 c;

    public w43(x43 x43Var, x23 x23Var, byte b) {
        this.a = b;
        this.b = x43Var;
        this.c = x23Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x23 x23Var = this.c;
        x43 x43Var = this.b;
        switch (b) {
            case 0:
                j43 j43Var = x43Var.f;
                if (j43Var != null) {
                    j43Var.F(x23Var);
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
            case 1:
                j43 j43Var2 = x43Var.f;
                if (j43Var2 != null) {
                    j43Var2.F(x23Var);
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
            default:
                j43 j43Var3 = x43Var.f;
                if (j43Var3 != null) {
                    j43Var3.F(x23Var);
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
        }
    }
}
