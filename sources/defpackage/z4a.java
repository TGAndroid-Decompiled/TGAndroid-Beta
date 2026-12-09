package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class z4a extends yf9 {
    public final byte a;
    public final bm3 b;
    public final il3 c;

    public z4a(il3 il3Var, bm3 bm3Var, byte b) {
        this.a = b;
        this.c = il3Var;
        this.b = bm3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(bm3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    bm.w1(bm3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                if (i == 1) {
                    bm.w1(bm3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    bm.w1(bm3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        kl3 kl3Var;
        int i3;
        hf9 hf9Var;
        byte b = this.a;
        il3 il3Var = this.c;
        switch (b) {
            case 0:
                il3Var.r0.W();
                il3Var.T();
                return;
            case 1:
                il3Var.y0.X();
                il3Var.T();
                return;
            case 2:
                d5a d5aVar = il3Var.e0;
                ra6 ra6Var = il3Var.f0;
                int K0 = ra6Var.K0();
                int M0 = ra6Var.M0();
                int abs = Math.abs(ra6Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((d5aVar.V.a() != 0 && !d5aVar.Y) || !d5aVar.X) && (M0 == b2 - 1 || ((kl3Var = d5aVar.V) != null && kl3Var.a() != 0 && (i3 = d5aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    d5aVar.P();
                }
                il3Var.T();
                return;
            default:
                f5a f5aVar = il3Var.m0;
                if (f5aVar.b0 && !f5aVar.Z && !TextUtils.isEmpty(f5aVar.e0) && (hf9Var = f5aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < hf9Var.getChildCount()) {
                            if (hf9Var.getChildAt(i4) instanceof bo4) {
                                if (f5aVar.b0 && !f5aVar.Z && !TextUtils.isEmpty(f5aVar.e0)) {
                                    f5aVar.W(true);
                                }
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                il3Var.T();
                return;
        }
    }
}
