package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class xi5 implements TextWatcher {
    public final rk5 a;

    public xi5(rk5 rk5Var) {
        this.a = rk5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        rk5 rk5Var = this.a;
        ko koVar = rk5Var.E1;
        rk5Var.o5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i2 = rk5Var.V1;
        if (codePointCount + 25 > i2) {
            str = String.valueOf(i2 - codePointCount);
        } else {
            str = null;
        }
        koVar.a();
        koVar.setText(str);
        if (codePointCount >= i2) {
            i = -1280137;
        } else {
            i = -1;
        }
        koVar.setTextColor(i);
        if (codePointCount > i2) {
            uy0.APP_ERROR.a();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
