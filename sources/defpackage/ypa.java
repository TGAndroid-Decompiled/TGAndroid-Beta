package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ypa implements Runnable {
    public final byte a = 0;
    public final nsa b;
    public final ule c;
    public final dc7 d;
    public final int e;

    public ypa(nsa nsaVar, ule uleVar, int i, dc7 dc7Var) {
        this.b = nsaVar;
        this.c = uleVar;
        this.e = i;
        this.d = dc7Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ze[] zeVarArr = {new ze(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = oha.B(i).v0(this.d, null, new wj0(zeVarArr, (byte) 10));
                if (v0 != 0) {
                    nm.i3(new cqa(zeVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                nsa nsaVar = this.b;
                Context context = nsaVar.getContext();
                ule uleVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
                ze zeVar = alertDialog$Builder.a;
                zeVar.Q0 = false;
                dc7 dc7Var = this.d;
                if (dc7Var.p4()) {
                    zeVar.V = fj6.M0(2131744244, null);
                    zeVar.X = fj6.M0(2131744245, null);
                } else {
                    zeVar.V = fj6.M0(2131744249, null);
                    zeVar.X = fj6.M0(2131744250, null);
                }
                alertDialog$Builder.j(fj6.M0(2131744261, null), new no(nsaVar, uleVar, dc7Var, this.e, (byte) 10));
                nu8.z(null, 2131752532, alertDialog$Builder, null);
                return;
        }
    }

    public ypa(nsa nsaVar, ule uleVar, dc7 dc7Var, int i) {
        this.b = nsaVar;
        this.c = uleVar;
        this.d = dc7Var;
        this.e = i;
    }
}
