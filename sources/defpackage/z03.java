package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class z03 implements TextWatcher {
    public final kv2 a;
    public final x03 b;

    public z03(kv2 kv2Var, x03 x03Var) {
        this.a = kv2Var;
        this.b = x03Var;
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
