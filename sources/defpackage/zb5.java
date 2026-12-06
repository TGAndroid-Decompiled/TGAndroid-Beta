package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class zb5 implements TextWatcher {
    public final td5 a;

    public zb5(td5 td5Var) {
        this.a = td5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        td5 td5Var = this.a;
        ao aoVar = td5Var.B1;
        td5Var.l5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i2 = td5Var.S1;
        if (codePointCount + 25 > i2) {
            str = String.valueOf(i2 - codePointCount);
        } else {
            str = null;
        }
        aoVar.a();
        aoVar.setText(str);
        if (codePointCount >= i2) {
            i = -1280137;
        } else {
            i = -1;
        }
        aoVar.setTextColor(i);
        if (codePointCount > i2) {
            by0.APP_ERROR.a();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
