package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class yv3 implements TextWatcher {
    public final int a;
    public final jw3 b;
    public final boolean c;
    public final aw3 d;

    public yv3(aw3 aw3Var, int i, jw3 jw3Var, boolean z) {
        this.d = aw3Var;
        this.a = i;
        this.b = jw3Var;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        aw3 aw3Var = this.d;
        boolean z = aw3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                aw3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                jw3 jw3Var = this.b;
                jw3Var.setText(subSequence);
                jw3Var.setSelection(jw3Var.length());
                aw3Var.a = false;
            }
            aw3Var.b(editable);
        }
        if (this.c) {
            while (true) {
                int indexOf = editable.toString().indexOf("\n");
                if (indexOf < 0) {
                    break;
                }
                editable.delete(indexOf, indexOf + 1);
            }
        }
        ho hoVar = aw3Var.y;
        if (hoVar != null && i > 0) {
            hoVar.a();
            aw3Var.c();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
