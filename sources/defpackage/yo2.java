package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class yo2 implements TextWatcher {
    public final byte a;
    public final fp2 b;

    public yo2(fp2 fp2Var, byte b) {
        this.a = b;
        this.b = fp2Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        fp2 fp2Var = this.b;
        switch (b) {
            case 0:
                String obj = editable.toString();
                boolean isEmpty = TextUtils.isEmpty(fp2Var.K1);
                fp2Var.K1 = obj;
                fp2Var.y1.h(0L, fp2Var.n1, 0L, 0L, null, false, obj, isEmpty);
                return;
            default:
                fp2Var.L1 = editable.toString();
                fp2Var.z1.j3.O(true);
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
