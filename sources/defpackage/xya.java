package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xya implements Runnable {
    public final byte a = 0;
    public final a2b b;
    public final h8c c;
    public final fi7 d;
    public final int e;

    public xya(a2b a2bVar, h8c h8cVar, int i, fi7 fi7Var) {
        this.b = a2bVar;
        this.c = h8cVar;
        this.e = i;
        this.d = fi7Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ef[] efVarArr = {new ef(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = eqa.B(i).v0(this.d, null, new sk0(efVarArr, (byte) 10));
                if (v0 != 0) {
                    cn.h3(new bza(efVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                a2b a2bVar = this.b;
                Context context = a2bVar.getContext();
                h8c h8cVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
                ef efVar = alertDialog$Builder.a;
                efVar.Q0 = false;
                fi7 fi7Var = this.d;
                if (fi7Var.n4()) {
                    efVar.V = xo6.M0(2131744274, null);
                    efVar.X = xo6.M0(2131744275, null);
                } else {
                    efVar.V = xo6.M0(2131744279, null);
                    efVar.X = xo6.M0(2131744280, null);
                }
                alertDialog$Builder.j(xo6.M0(2131744291, null), new cp(a2bVar, h8cVar, fi7Var, this.e, (byte) 10));
                j19.z(null, 2131752532, alertDialog$Builder, null);
                return;
        }
    }

    public xya(a2b a2bVar, h8c h8cVar, fi7 fi7Var, int i) {
        this.b = a2bVar;
        this.c = h8cVar;
        this.d = fi7Var;
        this.e = i;
    }
}
