package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class zf1 extends qx3 {
    public final byte I = 0;
    public final Object J;

    public zf1(ll9 ll9Var, Context context, ule uleVar) {
        super(context, "", true, false, 1024, uleVar);
        this.J = ll9Var;
    }

    @Override
    public final void b(Editable editable) {
        zf1 zf1Var;
        byte b = this.I;
        boolean z = true;
        Object obj = this.J;
        switch (b) {
            case 0:
                ag1 ag1Var = (ag1) obj;
                jva jvaVar = ag1Var.c;
                if (jvaVar != null && (zf1Var = ag1Var.a) != null) {
                    jvaVar.a(!TextUtils.isEmpty(zf1Var.getText()), true);
                    return;
                }
                return;
            default:
                ll9 ll9Var = (ll9) obj;
                w61 w61Var = ll9Var.s;
                if (w61Var != null) {
                    if (!ll9Var.d.optional && TextUtils.isEmpty(ll9Var.n.getText())) {
                        z = false;
                    }
                    w61Var.setEnabled(z);
                    return;
                }
                return;
        }
    }

    public zf1(ag1 ag1Var, Context context, String str, ule uleVar) {
        super(context, str, false, false, -1, uleVar);
        this.J = ag1Var;
    }
}
