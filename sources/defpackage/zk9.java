package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_iv;
public final class zk9 implements View.OnClickListener {
    public final byte a;
    public final rl9 b;

    public zk9(rl9 rl9Var, byte b) {
        this.a = b;
        this.b = rl9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        rq9 T2;
        uq9 q;
        String str;
        byte b = this.a;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final rl9 rl9Var = this.b;
        switch (b) {
            case 0:
                rl9Var.o0();
                return;
            case 1:
                rl9Var.v0();
                return;
            case 2:
                if (!rl9Var.Q.H2()) {
                    rl9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                vl9 vl9Var = rl9Var.Q.R3;
                if (vl9Var != null) {
                    vl9Var.k();
                    return;
                }
                return;
            case 4:
                vl9 vl9Var2 = rl9Var.Q.R3;
                if (vl9Var2 != null) {
                    vl9Var2.i();
                    return;
                }
                return;
            case 5:
                rl9Var.l0();
                return;
            case 6:
                rl9 rl9Var2 = this.b;
                if (rl9Var2.C0) {
                    rl9Var2.h0(true);
                    xk9 R2 = rl9Var2.Q.R2();
                    if (R2 != null) {
                        R2.O();
                        gl.F3(R2);
                        return;
                    }
                    return;
                }
                if (rl9Var2.B0 == null) {
                    w34 w34Var = new w34(rl9Var2, true, false, false, rl9Var2.getParentActivity(), true, null, rl9Var2.P, true, rl9Var2.getResourceProvider(), false, false);
                    rl9Var2.B0 = w34Var;
                    w34Var.setVisibility(8);
                    w34 w34Var2 = rl9Var2.B0;
                    w34Var2.x2 = false;
                    w34Var2.setDelegate(new kl9(rl9Var2));
                    int indexOfChild = rl9Var2.P.indexOfChild(rl9Var2.b0);
                    if (indexOfChild < 0) {
                        indexOfChild = rl9Var2.P.getChildCount();
                    }
                    FrameLayout.LayoutParams e = vxe.e(-1, rl9Var2.g0(), 87);
                    e.bottomMargin = rl9Var2.U0;
                    rl9Var2.P.addView(rl9Var2.B0, indexOfChild, e);
                }
                int g0 = rl9Var2.g0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rl9Var2.B0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = vxe.e(-1, g0, 87);
                } else {
                    layoutParams.height = g0;
                }
                layoutParams.bottomMargin = rl9Var2.U0;
                rl9Var2.B0.setLayoutParams(layoutParams);
                rl9Var2.B0.setVisibility(0);
                rl9Var2.C0 = true;
                rl9Var2.E0 = g0 + rl9Var2.U0;
                xk9 R22 = rl9Var2.Q.R2();
                if (R22 != null) {
                    gl.u1(R22);
                }
                rl9Var2.e0();
                rl9Var2.c0.j(uz1.d, true);
                return;
            case 7:
                hx5 hx5Var = rl9Var.y0;
                if (hx5Var != null) {
                    hx5Var.v();
                    rl9Var.y0 = null;
                }
                final hx5 K = hx5.K(rl9Var, view);
                K.b0 = true;
                xk0 S2 = rl9Var.Q.S2();
                if (S2 != null && S2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231074, null, ue6.M0(2131753984, null), new yk9(rl9Var, S2, (byte) 6));
                if (S2 != null && S2.b() && !S2.a() && !S2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231571, null, ue6.M0(2131753990, null), new yk9(rl9Var, S2, (byte) 7));
                if (S2 != null && S2.b() && !S2.a() && S2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231583, null, ue6.M0(2131753987, null), new yk9(rl9Var, S2, (byte) 8));
                if (S2 != null && S2.b() && S2.a() && !S2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231604, null, ue6.M0(2131753989, null), new yk9(rl9Var, S2, (byte) 9));
                if (S2 != null && (S2.b instanceof TL_iv.pageBlockDetails)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = ue6.M0(2131753972, null);
                in9 in9Var = rl9Var.Q;
                Objects.requireNonNull(in9Var);
                K.i(z5, 2131231559, null, M0, new o82(in9Var, (byte) 1));
                boolean n2 = rl9Var.Q.n2();
                boolean q2 = rl9Var.Q.q2();
                if (n2 || q2) {
                    K.k();
                    if (n2) {
                        K.b(2131231572, ue6.M0(2131753998, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                hx5 hx5Var2 = K;
                                rl9 rl9Var3 = rl9Var;
                                switch (b2) {
                                    case 0:
                                        rl9Var3.Q.t3(false);
                                        hx5Var2.v();
                                        return;
                                    default:
                                        rl9Var3.Q.t3(true);
                                        hx5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (q2) {
                        K.b(2131231573, ue6.M0(2131753983, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                hx5 hx5Var2 = K;
                                rl9 rl9Var3 = rl9Var;
                                switch (b2) {
                                    case 0:
                                        rl9Var3.Q.t3(false);
                                        hx5Var2.v();
                                        return;
                                    default:
                                        rl9Var3.Q.t3(true);
                                        hx5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.f0 = true;
                K.c0();
                rl9Var.y0 = K;
                return;
            case 8:
                hx5 hx5Var2 = rl9Var.y0;
                if (hx5Var2 != null) {
                    hx5Var2.v();
                    rl9Var.y0 = null;
                }
                in9 in9Var2 = rl9Var.Q;
                rq9 rq9Var = in9Var2.q4;
                if (rq9Var == null && (T2 = in9Var2.T2()) != null && T2.getModel() != null) {
                    View findFocus = rl9Var.Q.findFocus();
                    if ((findFocus instanceof xk9) && (q = T2.q((xk9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        rl9Var.Q.h2(T2);
                        if (T2.I.add(pagetablecell)) {
                            T2.w.invalidate();
                            T2.v();
                        }
                        rq9Var = T2;
                    }
                }
                if (rq9Var != null && rq9Var.getModel() != null && !rq9Var.I.isEmpty()) {
                    rl9Var.Q.N4(rq9Var);
                    return;
                } else {
                    rl9Var.Q.T1(er9.t(2, 2));
                    return;
                }
            case 9:
                hx5 hx5Var3 = rl9Var.y0;
                if (hx5Var3 != null) {
                    hx5Var3.v();
                    rl9Var.y0 = null;
                }
                xk0 S22 = rl9Var.Q.S2();
                if (S22 != null) {
                    TL_iv.PageBlock pageBlock = S22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                Activity parentActivity = rl9Var.getParentActivity();
                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                    str = pageblockmath.source;
                } else {
                    str = "";
                }
                w82.o0(parentActivity, str, new z55(rl9Var, pageblockmath, (byte) 28), rl9Var.getResourceProvider());
                return;
            case 10:
                rl9Var.v0();
                z97 z97Var = rl9Var.P0;
                if (z97Var != null) {
                    z97Var.f(true);
                    rl9Var.P0 = null;
                    return;
                }
                return;
            case 11:
                rl9Var.Q.j4 = null;
                rl9Var.q0(90, 0);
                return;
            case 12:
                rl9Var.Q.Z4();
                rl9Var.D0();
                return;
            case 13:
                rl9Var.Q.f4(view);
                return;
            case 14:
                rl9Var.Q.g4();
                return;
            case 15:
                rl9Var.Q.d4();
                return;
            default:
                rl9Var.Q.h4();
                return;
        }
    }
}
