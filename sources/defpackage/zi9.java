package defpackage;

import android.app.Activity;
public final class zi9 implements Runnable {
    public final byte a;
    public final hw1 b;
    public final Activity c;
    public final ewb d;
    public final ca7 e;

    public zi9(hw1 hw1Var, Activity activity, ewb ewbVar, ca7 ca7Var, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = activity;
        this.d = ewbVar;
        this.e = ca7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ca7 ca7Var = this.e;
        ewb ewbVar = this.d;
        Activity activity = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                m41.b0(hw1Var).c(am.Q2(jh6.M0(2131754480, null), -1, 2, new o9(activity, (byte) 3), ewbVar)).j();
                hw1Var.bb(ca7Var);
                hw1Var.db(ca7Var);
                return;
            case 1:
                m41.b0(hw1Var).c(am.Q2(jh6.M0(2131754480, null), -1, 2, new o9(activity, (byte) 2), ewbVar)).j();
                hw1Var.bb(ca7Var);
                hw1Var.db(ca7Var);
                return;
            default:
                m41.b0(hw1Var).c(am.Q2(jh6.M0(2131754480, null), -1, 2, new o9(activity, (byte) 4), ewbVar)).j();
                hw1Var.bb(ca7Var);
                hw1Var.db(ca7Var);
                return;
        }
    }
}
