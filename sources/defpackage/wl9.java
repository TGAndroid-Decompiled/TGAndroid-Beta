package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class wl9 implements TextWatcher {
    public final xl9 a;

    public wl9(xl9 xl9Var) {
        this.a = xl9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        xl9 xl9Var = this.a;
        if (xl9Var.Z1 != null) {
            xl9Var.Z1 = null;
            xl9Var.W1.i(fg6.M0(2131754044, null), true, true);
            hhc hhcVar = xl9Var.Q1;
            if (hhcVar != null) {
                hhcVar.O(true);
            }
        }
        xl9Var.T0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
