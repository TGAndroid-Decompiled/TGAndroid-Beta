package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class zea extends fp9 {
    public final byte a;
    public final zp3 b;
    public final gp3 c;

    public zea(gp3 gp3Var, zp3 zp3Var, byte b) {
        this.a = b;
        this.c = gp3Var;
        this.b = zp3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    an.x1(zp3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    an.x1(zp3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                if (i == 1) {
                    an.x1(zp3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    an.x1(zp3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ip3 ip3Var;
        int i3;
        oo9 oo9Var;
        byte b = this.a;
        gp3 gp3Var = this.c;
        switch (b) {
            case 0:
                gp3Var.u0.W();
                gp3Var.T();
                return;
            case 1:
                gp3Var.B0.X();
                gp3Var.T();
                return;
            case 2:
                dfa dfaVar = gp3Var.h0;
                xh6 xh6Var = gp3Var.i0;
                int K0 = xh6Var.K0();
                int M0 = xh6Var.M0();
                int abs = Math.abs(xh6Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((dfaVar.Y.a() != 0 && !dfaVar.b0) || !dfaVar.a0) && (M0 == b2 - 1 || ((ip3Var = dfaVar.Y) != null && ip3Var.a() != 0 && (i3 = dfaVar.c0) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    dfaVar.P();
                }
                gp3Var.T();
                return;
            default:
                ffa ffaVar = gp3Var.p0;
                if (ffaVar.e0 && !ffaVar.c0 && !TextUtils.isEmpty(ffaVar.h0) && (oo9Var = ffaVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < oo9Var.getChildCount()) {
                            if (oo9Var.getChildAt(i4) instanceof it4) {
                                if (ffaVar.e0 && !ffaVar.c0 && !TextUtils.isEmpty(ffaVar.h0)) {
                                    ffaVar.W(true);
                                }
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                gp3Var.T();
                return;
        }
    }
}
