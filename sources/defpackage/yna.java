package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class yna implements Runnable {
    public final byte a = 0;
    public final kra b;
    public final iwb c;
    public final pa7 d;
    public final int e;

    public yna(kra kraVar, iwb iwbVar, int i, pa7 pa7Var) {
        this.b = kraVar;
        this.c = iwbVar;
        this.e = i;
        this.d = pa7Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                de[] deVarArr = {new de(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = qfa.B(i).v0(this.d, null, new fj0(deVarArr, (byte) 10));
                if (v0 != 0) {
                    bm.g3(new doa(deVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                kra kraVar = this.b;
                Context context = kraVar.getContext();
                iwb iwbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
                de deVar = alertDialog$Builder.a;
                deVar.N0 = false;
                pa7 pa7Var = this.d;
                if (pa7Var.c4()) {
                    deVar.S = kh6.M0(2131744414, null);
                    deVar.U = kh6.M0(2131744415, null);
                } else {
                    deVar.S = kh6.M0(2131744419, null);
                    deVar.U = kh6.M0(2131744420, null);
                }
                alertDialog$Builder.j(kh6.M0(2131744431, null), new zn(kraVar, iwbVar, pa7Var, this.e, (byte) 10));
                js8.y(null, 2131752563, alertDialog$Builder, null);
                return;
        }
    }

    public yna(kra kraVar, iwb iwbVar, pa7 pa7Var, int i) {
        this.b = kraVar;
        this.c = iwbVar;
        this.d = pa7Var;
        this.e = i;
    }
}
