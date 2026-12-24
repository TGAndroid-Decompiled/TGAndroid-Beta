package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class yq2 implements TextWatcher {
    public final byte a;
    public final gr2 b;

    public yq2(gr2 gr2Var, byte b) {
        this.a = b;
        this.b = gr2Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                String obj = editable.toString();
                boolean isEmpty = TextUtils.isEmpty(gr2Var.H1);
                gr2Var.H1 = obj;
                gr2Var.v1.h(0L, gr2Var.k1, 0L, 0L, null, false, obj, isEmpty);
                return;
            default:
                gr2Var.I1 = editable.toString();
                gr2Var.w1.g3.O(true);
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
