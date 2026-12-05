package defpackage;

import android.text.Editable;
public final class wv3 implements fkc {
    public final bw3 a;
    public final int b;
    public final int c;

    public wv3(bw3 bw3Var, int i, int i2) {
        this.a = bw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        bw3 bw3Var = this.a;
        Editable text = bw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        bw3Var.setSelection(i, charSequence.length() + i);
    }
}
