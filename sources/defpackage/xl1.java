package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class xl1 implements TextWatcher {
    public final jm1 a;

    public xl1(jm1 jm1Var) {
        this.a = jm1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        long parseLong;
        jm1 jm1Var = this.a;
        pl1 pl1Var = jm1Var.i1;
        ad adVar = jm1Var.R0;
        if (jm1Var.O0) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            parseLong = 0;
        } else {
            parseLong = Long.parseLong(editable.toString());
        }
        jm1Var.Q0 = parseLong;
        long j = jm1Var.G0.amount;
        int i = (parseLong > j ? 1 : (parseLong == j ? 0 : -1));
        boolean z = true;
        if (i > 0) {
            jm1Var.Q0 = j;
            jm1Var.O0 = true;
            adVar.setText(Long.toString(j));
            adVar.setSelection(adVar.getText().length());
            jm1Var.O0 = false;
        }
        if (jm1Var.Q0 != jm1Var.G0.amount) {
            z = false;
        }
        jm1Var.P0 = z;
        an.r(pl1Var);
        pl1Var.run();
        jm1Var.P0 = false;
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
