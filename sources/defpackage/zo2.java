package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class zo2 implements TextWatcher {
    public final byte a;
    public final hp2 b;

    public zo2(hp2 hp2Var, byte b) {
        this.a = b;
        this.b = hp2Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        hp2 hp2Var = this.b;
        switch (b) {
            case 0:
                String obj = editable.toString();
                boolean isEmpty = TextUtils.isEmpty(hp2Var.L1);
                hp2Var.L1 = obj;
                hp2Var.z1.h(0L, hp2Var.o1, 0L, 0L, null, false, obj, isEmpty);
                return;
            default:
                hp2Var.M1 = editable.toString();
                hp2Var.A1.g3.O(true);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
