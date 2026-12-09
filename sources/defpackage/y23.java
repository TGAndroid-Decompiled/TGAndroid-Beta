package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class y23 implements TextWatcher {
    public final ix2 a;
    public final w23 b;

    public y23(ix2 ix2Var, w23 w23Var) {
        this.a = ix2Var;
        this.b = w23Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        this.a.run();
        this.b.run();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
