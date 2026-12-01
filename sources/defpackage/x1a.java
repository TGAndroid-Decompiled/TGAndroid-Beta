package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class x1a extends oc9 {
    public final byte a;
    public final yk3 b;
    public final fk3 c;

    public x1a(fk3 fk3Var, yk3 yk3Var, byte b) {
        this.a = b;
        this.c = fk3Var;
        this.b = yk3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    gl.u1(yk3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    gl.u1(yk3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                if (i == 1) {
                    gl.u1(yk3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    gl.u1(yk3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        hk3 hk3Var;
        int i3;
        tb9 tb9Var;
        byte b = this.a;
        fk3 fk3Var = this.c;
        switch (b) {
            case 0:
                fk3Var.r0.W();
                fk3Var.T();
                return;
            case 1:
                fk3Var.y0.X();
                fk3Var.T();
                return;
            case 2:
                b2a b2aVar = fk3Var.e0;
                b86 b86Var = fk3Var.f0;
                int K0 = b86Var.K0();
                int M0 = b86Var.M0();
                int abs = Math.abs(b86Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((b2aVar.V.a() != 0 && !b2aVar.Y) || !b2aVar.X) && (M0 == b2 - 1 || ((hk3Var = b2aVar.V) != null && hk3Var.a() != 0 && (i3 = b2aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    b2aVar.P();
                }
                fk3Var.T();
                return;
            default:
                d2a d2aVar = fk3Var.m0;
                if (d2aVar.b0 && !d2aVar.Z && !TextUtils.isEmpty(d2aVar.e0) && (tb9Var = d2aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < tb9Var.getChildCount()) {
                            if (tb9Var.getChildAt(i4) instanceof sm4) {
                                if (d2aVar.b0 && !d2aVar.Z && !TextUtils.isEmpty(d2aVar.e0)) {
                                    d2aVar.W(true);
                                }
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                fk3Var.T();
                return;
        }
    }
}
