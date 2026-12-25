package defpackage;

import android.app.Activity;
public final class wr9 implements Runnable {
    public final byte a;
    public final wx1 b;
    public final Activity c;
    public final z6c d;
    public final qh7 e;

    public wr9(wx1 wx1Var, Activity activity, z6c z6cVar, qh7 qh7Var, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = activity;
        this.d = z6cVar;
        this.e = qh7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qh7 qh7Var = this.e;
        z6c z6cVar = this.d;
        Activity activity = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                b61.b0(wx1Var).c(cn.R2(uo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), z6cVar)).j();
                wx1Var.ib(qh7Var);
                wx1Var.kb(qh7Var);
                return;
            case 1:
                b61.b0(wx1Var).c(cn.R2(uo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 2), z6cVar)).j();
                wx1Var.ib(qh7Var);
                wx1Var.kb(qh7Var);
                return;
            default:
                b61.b0(wx1Var).c(cn.R2(uo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), z6cVar)).j();
                wx1Var.ib(qh7Var);
                wx1Var.kb(qh7Var);
                return;
        }
    }
}
