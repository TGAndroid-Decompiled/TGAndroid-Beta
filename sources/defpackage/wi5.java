package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class wi5 implements TextWatcher {
    public final xi5 a;

    public wi5(xi5 xi5Var) {
        this.a = xi5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        xi5 xi5Var = this.a;
        aj5 aj5Var = xi5Var.h;
        if (xi5Var.c != 0) {
            aj5Var.getConnectionsManager().cancelRequest(xi5Var.c, true);
            xi5Var.c = 0;
        }
        ui5 ui5Var = xi5Var.d;
        if (ui5Var != null) {
            bm.r(ui5Var);
        }
        xi5Var.e = null;
        if (trim.isEmpty()) {
            aj5Var.i0(null);
            return;
        }
        ui5 ui5Var2 = new ui5(this, trim, (byte) 2);
        xi5Var.d = ui5Var2;
        bm.g3(ui5Var2, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
