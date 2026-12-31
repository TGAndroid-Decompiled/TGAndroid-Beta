package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class x0b implements Runnable {
    public final byte a;
    public final sy0[] b;
    public final Context c;

    public x0b(Context context, sy0[] sy0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = sy0VarArr;
    }

    @Override
    public final void run() {
        sy0 sy0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        sy0[] sy0VarArr = this.b;
        switch (b) {
            case 0:
                zta ztaVar = new zta(context);
                if (!pm.S1() && !pm.w1(sy0VarArr[0].i1) && (sy0Var = sy0VarArr[0]) != null && (eVar = sy0Var.i1) != null) {
                    ztaVar.U(eVar);
                }
                ztaVar.show();
                return;
            case 1:
                sy0VarArr[0].dismiss();
                j4h.u(context, rf6.M0(2131751958, null));
                return;
            case 2:
                sy0VarArr[0].dismiss();
                j4h.w(context, rf6.M0(2131751953, null), false);
                return;
            default:
                sy0VarArr[0].dismiss();
                j4h.u(context, rf6.M0(2131751950, null));
                return;
        }
    }

    public x0b(sy0[] sy0VarArr, Context context, byte b) {
        this.a = b;
        this.b = sy0VarArr;
        this.c = context;
    }
}
