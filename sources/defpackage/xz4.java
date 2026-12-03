package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class xz4 implements TextWatcher {
    public final yz4 a;

    public xz4(yz4 yz4Var) {
        this.a = yz4Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        wj j;
        String obj;
        int indexOf;
        if (editable != null && !editable.toString().isEmpty() && !".".equals(editable.toString())) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
            editable.delete(indexOf + 3, obj.length());
        }
        yz4 yz4Var = this.a;
        if (!z) {
            j = wj.i(editable.toString(), yz4Var.w1.a);
        } else {
            j = wj.j(0L, yz4Var.w1.a);
        }
        yz4Var.z0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
