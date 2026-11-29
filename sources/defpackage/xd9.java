package defpackage;

import android.app.Activity;
public final class xd9 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final Activity c;
    public final wqb d;
    public final s67 e;

    public xd9(zv1 zv1Var, Activity activity, wqb wqbVar, s67 s67Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = activity;
        this.d = wqbVar;
        this.e = s67Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s67 s67Var = this.e;
        wqb wqbVar = this.d;
        Activity activity = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                d41.b0(zv1Var).c(hm.N2(nd6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 3), wqbVar)).j();
                zv1Var.ab(s67Var);
                zv1Var.cb(s67Var);
                return;
            case 1:
                d41.b0(zv1Var).c(hm.N2(nd6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 2), wqbVar)).j();
                zv1Var.ab(s67Var);
                zv1Var.cb(s67Var);
                return;
            default:
                d41.b0(zv1Var).c(hm.N2(nd6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 4), wqbVar)).j();
                zv1Var.ab(s67Var);
                zv1Var.cb(s67Var);
                return;
        }
    }
}
