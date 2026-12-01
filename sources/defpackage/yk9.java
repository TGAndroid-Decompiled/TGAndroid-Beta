package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_iv;
public final class yk9 implements View.OnClickListener {
    public final byte a;
    public final ql9 b;

    public yk9(ql9 ql9Var, byte b) {
        this.a = b;
        this.b = ql9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        qq9 T2;
        tq9 q;
        String str;
        byte b = this.a;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final ql9 ql9Var = this.b;
        switch (b) {
            case 0:
                ql9Var.n0();
                return;
            case 1:
                ql9Var.u0();
                return;
            case 2:
                if (!ql9Var.Q.H2()) {
                    ql9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                ul9 ul9Var = ql9Var.Q.R3;
                if (ul9Var != null) {
                    ul9Var.k();
                    return;
                }
                return;
            case 4:
                ul9 ul9Var2 = ql9Var.Q.R3;
                if (ul9Var2 != null) {
                    ul9Var2.i();
                    return;
                }
                return;
            case 5:
                ql9Var.k0();
                return;
            case 6:
                ql9 ql9Var2 = this.b;
                if (ql9Var2.C0) {
                    ql9Var2.g0(true);
                    wk9 R2 = ql9Var2.Q.R2();
                    if (R2 != null) {
                        R2.O();
                        gl.F3(R2);
                        return;
                    }
                    return;
                }
                if (ql9Var2.B0 == null) {
                    x34 x34Var = new x34(ql9Var2, true, false, false, ql9Var2.getParentActivity(), true, null, ql9Var2.P, true, ql9Var2.getResourceProvider(), false, false);
                    ql9Var2.B0 = x34Var;
                    x34Var.setVisibility(8);
                    x34 x34Var2 = ql9Var2.B0;
                    x34Var2.x2 = false;
                    x34Var2.setDelegate(new jl9(ql9Var2));
                    int indexOfChild = ql9Var2.P.indexOfChild(ql9Var2.b0);
                    if (indexOfChild < 0) {
                        indexOfChild = ql9Var2.P.getChildCount();
                    }
                    FrameLayout.LayoutParams e = uxe.e(-1, ql9Var2.f0(), 87);
                    e.bottomMargin = ql9Var2.U0;
                    ql9Var2.P.addView(ql9Var2.B0, indexOfChild, e);
                }
                int f0 = ql9Var2.f0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ql9Var2.B0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = uxe.e(-1, f0, 87);
                } else {
                    layoutParams.height = f0;
                }
                layoutParams.bottomMargin = ql9Var2.U0;
                ql9Var2.B0.setLayoutParams(layoutParams);
                ql9Var2.B0.setVisibility(0);
                ql9Var2.C0 = true;
                ql9Var2.E0 = f0 + ql9Var2.U0;
                wk9 R22 = ql9Var2.Q.R2();
                if (R22 != null) {
                    gl.u1(R22);
                }
                ql9Var2.d0();
                ql9Var2.c0.j(uz1.d, true);
                return;
            case 7:
                ix5 ix5Var = ql9Var.y0;
                if (ix5Var != null) {
                    ix5Var.v();
                    ql9Var.y0 = null;
                }
                final ix5 K = ix5.K(ql9Var, view);
                K.b0 = true;
                xk0 S2 = ql9Var.Q.S2();
                if (S2 != null && S2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231074, null, ve6.M0(2131753984, null), new xk9(ql9Var, S2, (byte) 6));
                if (S2 != null && S2.b() && !S2.a() && !S2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231571, null, ve6.M0(2131753990, null), new xk9(ql9Var, S2, (byte) 7));
                if (S2 != null && S2.b() && !S2.a() && S2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231583, null, ve6.M0(2131753987, null), new xk9(ql9Var, S2, (byte) 8));
                if (S2 != null && S2.b() && S2.a() && !S2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231604, null, ve6.M0(2131753989, null), new xk9(ql9Var, S2, (byte) 9));
                if (S2 != null && (S2.b instanceof TL_iv.pageBlockDetails)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = ve6.M0(2131753972, null);
                hn9 hn9Var = ql9Var.Q;
                Objects.requireNonNull(hn9Var);
                K.i(z5, 2131231559, null, M0, new o82(hn9Var, (byte) 1));
                boolean n2 = ql9Var.Q.n2();
                boolean q2 = ql9Var.Q.q2();
                if (n2 || q2) {
                    K.k();
                    if (n2) {
                        K.b(2131231572, ve6.M0(2131753998, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                ix5 ix5Var2 = K;
                                ql9 ql9Var3 = ql9Var;
                                switch (b2) {
                                    case 0:
                                        ql9Var3.Q.t3(false);
                                        ix5Var2.v();
                                        return;
                                    default:
                                        ql9Var3.Q.t3(true);
                                        ix5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (q2) {
                        K.b(2131231573, ve6.M0(2131753983, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                ix5 ix5Var2 = K;
                                ql9 ql9Var3 = ql9Var;
                                switch (b2) {
                                    case 0:
                                        ql9Var3.Q.t3(false);
                                        ix5Var2.v();
                                        return;
                                    default:
                                        ql9Var3.Q.t3(true);
                                        ix5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.f0 = true;
                K.c0();
                ql9Var.y0 = K;
                return;
            case 8:
                ix5 ix5Var2 = ql9Var.y0;
                if (ix5Var2 != null) {
                    ix5Var2.v();
                    ql9Var.y0 = null;
                }
                hn9 hn9Var2 = ql9Var.Q;
                qq9 qq9Var = hn9Var2.q4;
                if (qq9Var == null && (T2 = hn9Var2.T2()) != null && T2.getModel() != null) {
                    View findFocus = ql9Var.Q.findFocus();
                    if ((findFocus instanceof wk9) && (q = T2.q((wk9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        ql9Var.Q.h2(T2);
                        if (T2.I.add(pagetablecell)) {
                            T2.w.invalidate();
                            T2.v();
                        }
                        qq9Var = T2;
                    }
                }
                if (qq9Var != null && qq9Var.getModel() != null && !qq9Var.I.isEmpty()) {
                    ql9Var.Q.N4(qq9Var);
                    return;
                } else {
                    ql9Var.Q.T1(dr9.t(2, 2));
                    return;
                }
            case 9:
                ix5 ix5Var3 = ql9Var.y0;
                if (ix5Var3 != null) {
                    ix5Var3.v();
                    ql9Var.y0 = null;
                }
                xk0 S22 = ql9Var.Q.S2();
                if (S22 != null) {
                    TL_iv.PageBlock pageBlock = S22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                Activity parentActivity = ql9Var.getParentActivity();
                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                    str = pageblockmath.source;
                } else {
                    str = "";
                }
                w82.o0(parentActivity, str, new a65(ql9Var, pageblockmath, (byte) 28), ql9Var.getResourceProvider());
                return;
            case 10:
                ql9Var.u0();
                aa7 aa7Var = ql9Var.P0;
                if (aa7Var != null) {
                    aa7Var.f(true);
                    ql9Var.P0 = null;
                    return;
                }
                return;
            case 11:
                ql9Var.Q.j4 = null;
                ql9Var.p0(90, 0);
                return;
            case 12:
                ql9Var.Q.Z4();
                ql9Var.C0();
                return;
            case 13:
                ql9Var.Q.f4(view);
                return;
            case 14:
                ql9Var.Q.g4();
                return;
            case 15:
                ql9Var.Q.d4();
                return;
            default:
                ql9Var.Q.h4();
                return;
        }
    }
}
