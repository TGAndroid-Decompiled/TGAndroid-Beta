package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class vz4 implements TextWatcher {
    public final wz4 a;

    public vz4(wz4 wz4Var) {
        this.a = wz4Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        vj j;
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
        wz4 wz4Var = this.a;
        if (!z) {
            j = vj.i(editable.toString(), wz4Var.w1.a);
        } else {
            j = vj.j(0L, wz4Var.w1.a);
        }
        wz4Var.z0(j, false, false, true);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
