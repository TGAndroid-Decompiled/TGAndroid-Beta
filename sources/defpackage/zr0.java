package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class zr0 extends ga9 {
    public final byte a;
    public final gs0 b;

    public zr0(gs0 gs0Var, byte b) {
        this.a = b;
        this.b = gs0Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        byte b = this.a;
        boolean z5 = true;
        gs0 gs0Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof dma) {
                    dma dmaVar = (dma) view;
                    gs0Var.f.getClass();
                    int S = RecyclerView.S(dmaVar);
                    int i = gs0Var.h.J;
                    if (S < i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dmaVar.b0 = z;
                    int i2 = S % i;
                    if (i2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    dmaVar.W = z2;
                    if (i2 != i - 1) {
                        z5 = false;
                    }
                    dmaVar.a0 = z5;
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
                if (view instanceof dma) {
                    dma dmaVar2 = (dma) view;
                    gs0Var.r.getClass();
                    int S2 = RecyclerView.S(dmaVar2);
                    int i3 = gs0Var.s.J;
                    if (S2 < i3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    dmaVar2.b0 = z3;
                    int i4 = S2 % i3;
                    if (i4 == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    dmaVar2.W = z4;
                    if (i4 != i3 - 1) {
                        z5 = false;
                    }
                    dmaVar2.a0 = z5;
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
