package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class xr0 extends ee9 {
    public final byte a;
    public final es0 b;

    public xr0(es0 es0Var, byte b) {
        this.a = b;
        this.b = es0Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, re9 re9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        byte b = this.a;
        boolean z5 = true;
        es0 es0Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof fqa) {
                    fqa fqaVar = (fqa) view;
                    es0Var.f.getClass();
                    int S = RecyclerView.S(fqaVar);
                    int i = es0Var.h.J;
                    if (S < i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    fqaVar.b0 = z;
                    int i2 = S % i;
                    if (i2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    fqaVar.W = z2;
                    if (i2 != i - 1) {
                        z5 = false;
                    }
                    fqaVar.a0 = z5;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    return;
                }
                rect.left = 0;
                rect.top = 0;
                rect.bottom = 0;
                rect.right = 0;
                return;
            default:
                if (view instanceof fqa) {
                    fqa fqaVar2 = (fqa) view;
                    es0Var.r.getClass();
                    int S2 = RecyclerView.S(fqaVar2);
                    int i3 = es0Var.s.J;
                    if (S2 < i3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    fqaVar2.b0 = z3;
                    int i4 = S2 % i3;
                    if (i4 == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    fqaVar2.W = z4;
                    if (i4 != i3 - 1) {
                        z5 = false;
                    }
                    fqaVar2.a0 = z5;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    return;
                }
                rect.left = 0;
                rect.top = 0;
                rect.bottom = 0;
                rect.right = 0;
                return;
        }
    }
}
