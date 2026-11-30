package defpackage;
public final class xq5 implements Runnable {
    public final byte a;
    public final ar5 b;

    public xq5(ar5 ar5Var, byte b) {
        this.a = b;
        this.b = ar5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ar5 ar5Var = this.b;
        switch (b) {
            case 0:
                w01 w01Var = ar5Var.A;
                if (w01Var != null) {
                    ar5Var.a.g(w01Var);
                    ar5Var.A = null;
                    return;
                }
                return;
            default:
                ar5Var.a(null, true, null);
                return;
        }
    }
}
