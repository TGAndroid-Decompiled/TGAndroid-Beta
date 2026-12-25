package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class xr9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final z6c d;
    public final qy9 e;

    public xr9(e eVar, Context context, z6c z6cVar, qy9 qy9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = z6cVar;
        this.e = qy9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qy9 qy9Var = this.e;
        z6c z6cVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                b61.b0(eVar).c(cn.R2(uo6.M0(2131754480, null), -1, 2, new zi1(context, (byte) 11), z6cVar)).j();
                cn.g3(qy9Var);
                return;
            case 1:
                b61.b0(eVar).c(cn.R2(uo6.M0(2131754480, null), -1, 2, new zi1(context, (byte) 9), z6cVar)).j();
                cn.g3(qy9Var);
                return;
            default:
                b61.b0(eVar).c(cn.R2(uo6.M0(2131754480, null), -1, 2, new zi1(context, (byte) 14), z6cVar)).j();
                cn.g3(qy9Var);
                return;
        }
    }
}
