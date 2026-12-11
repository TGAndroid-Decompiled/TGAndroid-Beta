package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class w23 implements TextWatcher {
    public final gx2 a;
    public final u23 b;

    public w23(gx2 gx2Var, u23 u23Var) {
        this.a = gx2Var;
        this.b = u23Var;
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
