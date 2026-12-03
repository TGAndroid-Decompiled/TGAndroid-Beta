package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class wr extends yc9 {
    public final byte a;
    public final Object b;

    public wr(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        byte b = this.a;
        int i4 = 0;
        boolean z4 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                as asVar = (as) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = ol.M(18.0f);
                }
                if (b2 == asVar.getAdapter().b() - 1) {
                    rect.right = ol.M(18.0f);
                    return;
                }
                int b3 = asVar.getAdapter().b();
                if (b3 == 4) {
                    rect.right = ((asVar.getWidth() - ol.M(36.0f)) - (ol.M(58.0f) * b3)) / (b3 - 1);
                    return;
                } else {
                    rect.right = ol.M(24.0f);
                    return;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = ol.M(4.0f);
                    return;
                }
                return;
            case 2:
                cp3 cp3Var = (cp3) obj;
                if (cp3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) cp3Var.G0;
                    return;
                }
                return;
            case 3:
                if (!((ly3) obj).e.C1(RecyclerView.S(view))) {
                    i4 = ol.M(4.0f);
                }
                rect.right = i4;
                rect.bottom = ol.M(4.0f);
                return;
            case 4:
                boolean z5 = view instanceof n04;
                tw twVar = ((o04) obj).m1;
                if (z5) {
                    rect.left = -twVar.getPaddingLeft();
                    rect.right = -twVar.getPaddingRight();
                    return;
                }
                twVar.getClass();
                if (RecyclerView.S(view) == 1) {
                    rect.top = ol.M(14.0f);
                    return;
                }
                return;
            case 5:
                r44 r44Var = (r44) obj;
                e34 e34Var = r44Var.Q;
                if (view instanceof n9b) {
                    rect.left = ol.M(5.0f);
                    rect.right = ol.M(5.0f);
                    if (RecyclerView.S(view) + 1 > r44Var.S.F && !xgc.h(r44Var.d1).p() && !r44Var.V0) {
                        rect.top = ol.M(10.0f);
                        return;
                    }
                    return;
                } else if (!(view instanceof lc9) && !(view instanceof j34)) {
                    if (view instanceof af0) {
                        rect.bottom = ol.M(12.0f);
                        return;
                    }
                    return;
                } else {
                    rect.left = -e34Var.getPaddingLeft();
                    rect.right = -e34Var.getPaddingRight();
                    if (view instanceof j34) {
                        rect.top = ol.M(8.0f);
                        return;
                    }
                    return;
                }
            case 6:
                if (RecyclerView.S(view) == ((ca7) obj).c.size() - 1) {
                    rect.bottom = ol.M(4.0f);
                    return;
                }
                return;
            case 7:
                super.d(rect, view, recyclerView, ld9Var);
                qm7 qm7Var = (qm7) obj;
                if (RecyclerView.S(view) == qm7Var.T1.size()) {
                    rect.bottom = qm7Var.c2;
                    return;
                }
                return;
            case 8:
                int S = RecyclerView.S(view);
                z88 z88Var = (z88) obj;
                int i5 = z88Var.c0;
                if (S >= i5) {
                    int i6 = z88Var.g0;
                    if (S < i5 + i6) {
                        int i7 = S - i5;
                        int i8 = i7 / 3;
                        if (i8 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i8 == (i6 - 1) / 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int i9 = i7 % 3;
                        if (i9 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i9 != 2) {
                            z4 = false;
                        }
                        if (z) {
                            i = ol.M(8.0f);
                        } else {
                            i = 0;
                        }
                        rect.top = i;
                        if (z2) {
                            i2 = ol.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        rect.bottom = i2;
                        if (z3) {
                            i3 = ol.M(10.0f);
                        } else {
                            i3 = 0;
                        }
                        rect.left = i3;
                        if (z4) {
                            i4 = ol.M(10.0f);
                        }
                        rect.right = i4;
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.d(rect, view, recyclerView, ld9Var);
                d8a d8aVar = (d8a) obj;
                if (RecyclerView.S(view) == d8aVar.U1.size()) {
                    rect.bottom = d8aVar.g2;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, ld9Var);
                shc shcVar = (shc) obj;
                if (RecyclerView.S(view) == shcVar.W1.size()) {
                    rect.bottom = shcVar.g2;
                    return;
                }
                return;
        }
    }
}
