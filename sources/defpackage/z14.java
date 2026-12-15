package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class z14 extends jve {
    public final y14 a;

    public z14(TextView textView) {
        this.a = new y14(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (h04.j != null) {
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
        if (h04.j != null) {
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
        if (h04.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        y14 y14Var = this.a;
        if (!z2) {
            y14Var.c = z;
        } else {
            y14Var.c(z);
        }
    }
}
