package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
public final class wg9 extends cw3 {
    public final xg9 F;

    public wg9(xg9 xg9Var, Context context, stb stbVar) {
        super(context, "", true, false, 1024, stbVar);
        this.F = xg9Var;
    }

    @Override
    public final void b(Editable editable) {
        boolean z;
        xg9 xg9Var = this.F;
        b61 b61Var = xg9Var.s;
        if (b61Var != null) {
            if (!xg9Var.d.optional && TextUtils.isEmpty(xg9Var.n.getText())) {
                z = false;
            } else {
                z = true;
            }
            b61Var.setEnabled(z);
        }
    }
}
