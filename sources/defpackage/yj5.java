package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class yj5 implements TextWatcher {
    public final zj5 a;

    public yj5(zj5 zj5Var) {
        this.a = zj5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        zj5 zj5Var = this.a;
        ck5 ck5Var = zj5Var.h;
        if (zj5Var.c != 0) {
            ck5Var.getConnectionsManager().cancelRequest(zj5Var.c, true);
            zj5Var.c = 0;
        }
        va5 va5Var = zj5Var.d;
        if (va5Var != null) {
            nm.r(va5Var);
        }
        zj5Var.e = null;
        if (trim.isEmpty()) {
            ck5Var.q0(null);
            return;
        }
        va5 va5Var2 = new va5(this, trim, (byte) 10);
        zj5Var.d = va5Var2;
        nm.i3(va5Var2, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
