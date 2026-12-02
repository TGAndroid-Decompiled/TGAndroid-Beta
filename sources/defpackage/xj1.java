package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class xj1 implements TextWatcher {
    public final jk1 a;

    public xj1(jk1 jk1Var) {
        this.a = jk1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        long parseLong;
        jk1 jk1Var = this.a;
        pj1 pj1Var = jk1Var.f1;
        vt0 vt0Var = jk1Var.O0;
        if (jk1Var.L0) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            parseLong = 0;
        } else {
            parseLong = Long.parseLong(editable.toString());
        }
        jk1Var.N0 = parseLong;
        long j = jk1Var.D0.amount;
        int i = (parseLong > j ? 1 : (parseLong == j ? 0 : -1));
        boolean z = true;
        if (i > 0) {
            jk1Var.N0 = j;
            jk1Var.L0 = true;
            vt0Var.setText(Long.toString(j));
            vt0Var.setSelection(vt0Var.getText().length());
            jk1Var.L0 = false;
        }
        if (jk1Var.N0 != jk1Var.D0.amount) {
            z = false;
        }
        jk1Var.M0 = z;
        ol.r(pj1Var);
        pj1Var.run();
        jk1Var.M0 = false;
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
