package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class yf1 extends px3 {
    public final byte I = 1;
    public final Object J;

    public yf1(tj9 tj9Var, Context context, wie wieVar) {
        super(context, "", true, false, 1024, wieVar);
        this.J = tj9Var;
    }

    @Override
    public final void b(Editable editable) {
        yf1 yf1Var;
        byte b = this.I;
        boolean z = true;
        Object obj = this.J;
        switch (b) {
            case 0:
                zf1 zf1Var = (zf1) obj;
                pta ptaVar = zf1Var.c;
                if (ptaVar != null && (yf1Var = zf1Var.a) != null) {
                    ptaVar.a(!TextUtils.isEmpty(yf1Var.getText()), true);
                    return;
                }
                return;
            default:
                tj9 tj9Var = (tj9) obj;
                v61 v61Var = tj9Var.s;
                if (v61Var != null) {
                    if (!tj9Var.d.optional && TextUtils.isEmpty(tj9Var.n.getText())) {
                        z = false;
                    }
                    v61Var.setEnabled(z);
                    return;
                }
                return;
        }
    }

    public yf1(zf1 zf1Var, Context context, String str, wie wieVar) {
        super(context, str, false, false, -1, wieVar);
        this.J = zf1Var;
    }
}
