package defpackage;

import android.content.Context;
public final class zd9 implements Runnable {
    public final byte a;
    public final vo1 b;
    public final d41 c;
    public final Context d;
    public final e73 e;

    public zd9(vo1 vo1Var, d41 d41Var, Context context, e73 e73Var, byte b) {
        this.a = b;
        this.b = vo1Var;
        this.c = d41Var;
        this.d = context;
        this.e = e73Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e73 e73Var = this.e;
        Context context = this.d;
        d41 d41Var = this.c;
        vo1 vo1Var = this.b;
        switch (b) {
            case 0:
                vo1Var.run();
                d41Var.c(hm.N2(nd6.M0(2131754480, null), -1, 2, new xg1(context, (byte) 10), e73Var)).j();
                return;
            case 1:
                vo1Var.run();
                d41Var.c(hm.N2(nd6.M0(2131754480, null), -1, 2, new xg1(context, (byte) 12), e73Var)).j();
                return;
            default:
                vo1Var.run();
                d41Var.c(hm.N2(nd6.M0(2131754480, null), -1, 2, new xg1(context, (byte) 13), e73Var)).j();
                return;
        }
    }
}
