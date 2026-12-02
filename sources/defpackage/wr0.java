package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class wr0 extends zc9 {
    public final byte a;
    public final ds0 b;

    public wr0(ds0 ds0Var, byte b) {
        this.a = b;
        this.b = ds0Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        byte b = this.a;
        boolean z5 = true;
        ds0 ds0Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof yoa) {
                    yoa yoaVar = (yoa) view;
                    ds0Var.f.getClass();
                    int S = RecyclerView.S(yoaVar);
                    int i = ds0Var.h.J;
                    if (S < i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yoaVar.b0 = z;
                    int i2 = S % i;
                    if (i2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    yoaVar.W = z2;
                    if (i2 != i - 1) {
                        z5 = false;
                    }
                    yoaVar.a0 = z5;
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
                if (view instanceof yoa) {
                    yoa yoaVar2 = (yoa) view;
                    ds0Var.r.getClass();
                    int S2 = RecyclerView.S(yoaVar2);
                    int i3 = ds0Var.s.J;
                    if (S2 < i3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    yoaVar2.b0 = z3;
                    int i4 = S2 % i3;
                    if (i4 == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    yoaVar2.W = z4;
                    if (i4 != i3 - 1) {
                        z5 = false;
                    }
                    yoaVar2.a0 = z5;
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
