package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class xr extends zc9 {
    public final byte a;
    public final Object b;

    public xr(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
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
                bs bsVar = (bs) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = pl.M(18.0f);
                }
                if (b2 == bsVar.getAdapter().b() - 1) {
                    rect.right = pl.M(18.0f);
                    return;
                }
                int b3 = bsVar.getAdapter().b();
                if (b3 == 4) {
                    rect.right = ((bsVar.getWidth() - pl.M(36.0f)) - (pl.M(58.0f) * b3)) / (b3 - 1);
                    return;
                } else {
                    rect.right = pl.M(24.0f);
                    return;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = pl.M(4.0f);
                    return;
                }
                return;
            case 2:
                dp3 dp3Var = (dp3) obj;
                if (dp3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) dp3Var.G0;
                    return;
                }
                return;
            case 3:
                if (!((my3) obj).e.C1(RecyclerView.S(view))) {
                    i4 = pl.M(4.0f);
                }
                rect.right = i4;
                rect.bottom = pl.M(4.0f);
                return;
            case 4:
                boolean z5 = view instanceof o04;
                uw uwVar = ((p04) obj).m1;
                if (z5) {
                    rect.left = -uwVar.getPaddingLeft();
                    rect.right = -uwVar.getPaddingRight();
                    return;
                }
                uwVar.getClass();
                if (RecyclerView.S(view) == 1) {
                    rect.top = pl.M(14.0f);
                    return;
                }
                return;
            case 5:
                s44 s44Var = (s44) obj;
                f34 f34Var = s44Var.Q;
                if (view instanceof o9b) {
                    rect.left = pl.M(5.0f);
                    rect.right = pl.M(5.0f);
                    if (RecyclerView.S(view) + 1 > s44Var.S.F && !ygc.h(s44Var.d1).p() && !s44Var.V0) {
                        rect.top = pl.M(10.0f);
                        return;
                    }
                    return;
                } else if (!(view instanceof mc9) && !(view instanceof k34)) {
                    if (view instanceof bf0) {
                        rect.bottom = pl.M(12.0f);
                        return;
                    }
                    return;
                } else {
                    rect.left = -f34Var.getPaddingLeft();
                    rect.right = -f34Var.getPaddingRight();
                    if (view instanceof k34) {
                        rect.top = pl.M(8.0f);
                        return;
                    }
                    return;
                }
            case 6:
                if (RecyclerView.S(view) == ((ea7) obj).c.size() - 1) {
                    rect.bottom = pl.M(4.0f);
                    return;
                }
                return;
            case 7:
                super.d(rect, view, recyclerView, md9Var);
                rm7 rm7Var = (rm7) obj;
                if (RecyclerView.S(view) == rm7Var.T1.size()) {
                    rect.bottom = rm7Var.c2;
                    return;
                }
                return;
            case 8:
                int S = RecyclerView.S(view);
                a98 a98Var = (a98) obj;
                int i5 = a98Var.c0;
                if (S >= i5) {
                    int i6 = a98Var.g0;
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
                            i = pl.M(8.0f);
                        } else {
                            i = 0;
                        }
                        rect.top = i;
                        if (z2) {
                            i2 = pl.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        rect.bottom = i2;
                        if (z3) {
                            i3 = pl.M(10.0f);
                        } else {
                            i3 = 0;
                        }
                        rect.left = i3;
                        if (z4) {
                            i4 = pl.M(10.0f);
                        }
                        rect.right = i4;
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.d(rect, view, recyclerView, md9Var);
                e8a e8aVar = (e8a) obj;
                if (RecyclerView.S(view) == e8aVar.U1.size()) {
                    rect.bottom = e8aVar.g2;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, md9Var);
                thc thcVar = (thc) obj;
                if (RecyclerView.S(view) == thcVar.W1.size()) {
                    rect.bottom = thcVar.g2;
                    return;
                }
                return;
        }
    }
}
