package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class xs9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final h8c d;
    public final hw9 e;

    public xs9(e eVar, Context context, h8c h8cVar, hw9 hw9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = h8cVar;
        this.e = hw9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hw9 hw9Var = this.e;
        h8c h8cVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                d61.b0(eVar).c(cn.R2(xo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 11), h8cVar)).j();
                cn.g3(hw9Var);
                return;
            case 1:
                d61.b0(eVar).c(cn.R2(xo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 9), h8cVar)).j();
                cn.g3(hw9Var);
                return;
            default:
                d61.b0(eVar).c(cn.R2(xo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 14), h8cVar)).j();
                cn.g3(hw9Var);
                return;
        }
    }
}
