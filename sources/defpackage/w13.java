package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class w13 implements TextWatcher {
    public final hw2 a;
    public final u13 b;

    public w13(hw2 hw2Var, u13 u13Var) {
        this.a = hw2Var;
        this.b = u13Var;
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
