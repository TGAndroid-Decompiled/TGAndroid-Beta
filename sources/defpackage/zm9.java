package defpackage;
public final class zm9 implements Runnable {
    public final byte a;
    public final en9 b;

    public zm9(en9 en9Var, byte b) {
        this.a = b;
        this.b = en9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        en9 en9Var = this.b;
        switch (b) {
            case 0:
                cq9 cq9Var = en9Var.M2;
                if (cq9Var != null && en9Var.g2 != null) {
                    en9Var.N2 = true;
                    cq9Var.b().a.m(false);
                    try {
                        en9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((oo9) en9Var.g2).a(en9Var, en9Var.M2, true);
                    return;
                }
                return;
            case 1:
                en9Var.L();
                return;
            default:
                en9Var.Q();
                return;
        }
    }
}
