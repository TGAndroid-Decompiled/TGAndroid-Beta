package defpackage;
public final class yn9 implements Runnable {
    public final byte a;
    public final do9 b;

    public yn9(do9 do9Var, byte b) {
        this.a = b;
        this.b = do9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        do9 do9Var = this.b;
        switch (b) {
            case 0:
                ar9 ar9Var = do9Var.P2;
                if (ar9Var != null && do9Var.j2 != null) {
                    do9Var.Q2 = true;
                    ar9Var.b().a.m(false);
                    try {
                        do9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((np9) do9Var.j2).a(do9Var, do9Var.P2, true);
                    return;
                }
                return;
            case 1:
                do9Var.L();
                return;
            default:
                do9Var.Q();
                return;
        }
    }
}
