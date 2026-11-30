package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class yi1 implements TextWatcher {
    public final kj1 a;

    public yi1(kj1 kj1Var) {
        this.a = kj1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        long parseLong;
        kj1 kj1Var = this.a;
        qi1 qi1Var = kj1Var.f1;
        xs0 xs0Var = kj1Var.O0;
        if (kj1Var.L0) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            parseLong = 0;
        } else {
            parseLong = Long.parseLong(editable.toString());
        }
        kj1Var.N0 = parseLong;
        long j = kj1Var.D0.amount;
        int i = (parseLong > j ? 1 : (parseLong == j ? 0 : -1));
        boolean z = true;
        if (i > 0) {
            kj1Var.N0 = j;
            kj1Var.L0 = true;
            xs0Var.setText(Long.toString(j));
            xs0Var.setSelection(xs0Var.getText().length());
            kj1Var.L0 = false;
        }
        if (kj1Var.N0 != kj1Var.D0.amount) {
            z = false;
        }
        kj1Var.M0 = z;
        gl.r(qi1Var);
        qi1Var.run();
        kj1Var.M0 = false;
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
