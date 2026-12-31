package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class z04 extends xvh {
    public final y04 a;

    public z04(TextView textView) {
        this.a = new y04(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (mz3.j != null) {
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
        if (mz3.j != null) {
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
        if (mz3.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        y04 y04Var = this.a;
        if (!z2) {
            y04Var.c = z;
        } else {
            y04Var.c(z);
        }
    }
}
