package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class yj1 implements TextWatcher {
    public final kk1 a;

    public yj1(kk1 kk1Var) {
        this.a = kk1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        long parseLong;
        kk1 kk1Var = this.a;
        qj1 qj1Var = kk1Var.f1;
        wt0 wt0Var = kk1Var.O0;
        if (kk1Var.L0) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            parseLong = 0;
        } else {
            parseLong = Long.parseLong(editable.toString());
        }
        kk1Var.N0 = parseLong;
        long j = kk1Var.D0.amount;
        int i = (parseLong > j ? 1 : (parseLong == j ? 0 : -1));
        boolean z = true;
        if (i > 0) {
            kk1Var.N0 = j;
            kk1Var.L0 = true;
            wt0Var.setText(Long.toString(j));
            wt0Var.setSelection(wt0Var.getText().length());
            kk1Var.L0 = false;
        }
        if (kk1Var.N0 != kk1Var.D0.amount) {
            z = false;
        }
        kk1Var.M0 = z;
        pl.r(qj1Var);
        qj1Var.run();
        kk1Var.M0 = false;
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
