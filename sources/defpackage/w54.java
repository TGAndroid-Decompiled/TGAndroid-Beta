package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class w54 extends csg {
    public final v54 a;

    public w54(TextView textView) {
        this.a = new v54(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (f44.j != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return inputFilterArr;
        }
        return this.a.a(inputFilterArr);
    }

    @Override
    public final void b(boolean z) {
        boolean z2;
        if (f44.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return;
        }
        this.a.b(z);
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        if (f44.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        v54 v54Var = this.a;
        if (!z2) {
            v54Var.c = z;
        } else {
            v54Var.c(z);
        }
    }
}
