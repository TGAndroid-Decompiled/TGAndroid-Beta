package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class wv3 implements TextWatcher {
    public final int a;
    public final hw3 b;
    public final boolean c;
    public final yv3 d;

    public wv3(yv3 yv3Var, int i, hw3 hw3Var, boolean z) {
        this.d = yv3Var;
        this.a = i;
        this.b = hw3Var;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        yv3 yv3Var = this.d;
        boolean z = yv3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                yv3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                hw3 hw3Var = this.b;
                hw3Var.setText(subSequence);
                hw3Var.setSelection(hw3Var.length());
                yv3Var.a = false;
            }
            yv3Var.b(editable);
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
        ho hoVar = yv3Var.y;
        if (hoVar != null && i > 0) {
            hoVar.a();
            yv3Var.c();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
