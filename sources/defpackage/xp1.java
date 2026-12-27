package defpackage;
public final class xp1 implements ts7 {
    public final byte a;
    public final rx1 b;

    public xp1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                if (rx1Var.getParentActivity() != null && rx1Var.fragmentView != null && i > 0) {
                    x51.b0(rx1Var).m(w51.r, i, 0, 0, rx1Var.Na).j();
                    return;
                }
                return;
            case 1:
                rx1 rx1Var2 = this.b;
                if (i == 0) {
                    rx1Var2.J6 = false;
                    rx1Var2.ha();
                    return;
                }
                rx1Var2.l(i, 0, false, 0, true, 0);
                return;
            default:
                if (i == 0) {
                    rx1Var.Sd(true);
                    return;
                } else {
                    rx1Var.finishFragment();
                    return;
                }
        }
    }
}
