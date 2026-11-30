package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class wt3 implements TextWatcher {
    public final int a;
    public final hu3 b;
    public final boolean c;
    public final yt3 d;

    public wt3(yt3 yt3Var, int i, hu3 hu3Var, boolean z) {
        this.d = yt3Var;
        this.a = i;
        this.b = hu3Var;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        yt3 yt3Var = this.d;
        boolean z = yt3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                yt3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                hu3 hu3Var = this.b;
                hu3Var.setText(subSequence);
                hu3Var.setSelection(hu3Var.length());
                yt3Var.a = false;
            }
            yt3Var.b(editable);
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
        gn gnVar = yt3Var.y;
        if (gnVar != null && i > 0) {
            gnVar.a();
            yt3Var.c();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
