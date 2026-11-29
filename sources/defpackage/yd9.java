package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class yd9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final wqb d;
    public final op9 e;

    public yd9(e eVar, Context context, wqb wqbVar, op9 op9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = wqbVar;
        this.e = op9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        op9 op9Var = this.e;
        wqb wqbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                d41.b0(eVar).c(hm.N2(nd6.M0(2131754480, null), -1, 2, new xg1(context, (byte) 11), wqbVar)).j();
                hm.c3(op9Var);
                return;
            case 1:
                d41.b0(eVar).c(hm.N2(nd6.M0(2131754480, null), -1, 2, new xg1(context, (byte) 9), wqbVar)).j();
                hm.c3(op9Var);
                return;
            default:
                d41.b0(eVar).c(hm.N2(nd6.M0(2131754480, null), -1, 2, new xg1(context, (byte) 14), wqbVar)).j();
                hm.c3(op9Var);
                return;
        }
    }
}
