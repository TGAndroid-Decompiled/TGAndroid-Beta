package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_iv;
public final class yp9 implements View.OnClickListener {
    public final byte a;
    public final qq9 b;

    public yp9(qq9 qq9Var, byte b) {
        this.a = b;
        this.b = qq9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ov9 W2;
        rv9 q;
        String str;
        byte b = this.a;
        ikc ikcVar = null;
        r7 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        ikcVar = null;
        final qq9 qq9Var = this.b;
        switch (b) {
            case 0:
                qq9Var.w0();
                return;
            case 1:
                qq9Var.D0();
                return;
            case 2:
                if (!qq9Var.T.K2()) {
                    qq9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                uq9 uq9Var = qq9Var.T.U3;
                if (uq9Var != null) {
                    uq9Var.k();
                    return;
                }
                return;
            case 4:
                uq9 uq9Var2 = qq9Var.T.U3;
                if (uq9Var2 != null) {
                    uq9Var2.i();
                    return;
                }
                return;
            case 5:
                qq9Var.t0();
                return;
            case 6:
                qq9 qq9Var2 = this.b;
                if (qq9Var2.F0) {
                    qq9Var2.p0(true);
                    wp9 U2 = qq9Var2.T.U2();
                    if (U2 != null) {
                        U2.P();
                        nm.J3(U2);
                        return;
                    }
                    return;
                }
                if (qq9Var2.E0 == null) {
                    u54 u54Var = new u54(qq9Var2, true, false, false, qq9Var2.getParentActivity(), true, null, qq9Var2.S, true, qq9Var2.getResourceProvider(), false, false);
                    qq9Var2.E0 = u54Var;
                    u54Var.setVisibility(8);
                    u54 u54Var2 = qq9Var2.E0;
                    u54Var2.z2 = false;
                    u54Var2.setDelegate(new jq9(qq9Var2));
                    int indexOfChild = qq9Var2.S.indexOfChild(qq9Var2.e0);
                    if (indexOfChild < 0) {
                        indexOfChild = qq9Var2.S.getChildCount();
                    }
                    FrameLayout.LayoutParams e = euh.e(-1, qq9Var2.o0(), 87);
                    e.bottomMargin = qq9Var2.X0;
                    qq9Var2.S.addView(qq9Var2.E0, indexOfChild, e);
                }
                int o0 = qq9Var2.o0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qq9Var2.E0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = euh.e(-1, o0, 87);
                } else {
                    layoutParams.height = o0;
                }
                layoutParams.bottomMargin = qq9Var2.X0;
                qq9Var2.E0.setLayoutParams(layoutParams);
                qq9Var2.E0.setVisibility(0);
                qq9Var2.F0 = true;
                qq9Var2.H0 = o0 + qq9Var2.X0;
                wp9 U22 = qq9Var2.T.U2();
                if (U22 != null) {
                    nm.x1(U22);
                }
                qq9Var2.m0();
                qq9Var2.f0.j(l02.d, true);
                return;
            case 7:
                h16 h16Var = qq9Var.B0;
                if (h16Var != null) {
                    h16Var.v();
                    qq9Var.B0 = null;
                }
                final h16 K = h16.K(qq9Var, view);
                K.h0 = true;
                nm0 V2 = qq9Var.T.V2();
                if (V2 != null && V2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231075, null, fj6.M0(2131753952, null), new xp9(qq9Var, V2, (byte) 6));
                if (V2 != null && V2.b() && !V2.a() && !V2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231574, null, fj6.M0(2131753958, null), new xp9(qq9Var, V2, (byte) 7));
                if (V2 != null && V2.b() && !V2.a() && V2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231586, null, fj6.M0(2131753955, null), new xp9(qq9Var, V2, (byte) 8));
                if (V2 != null && V2.b() && V2.a() && !V2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231607, null, fj6.M0(2131753957, null), new xp9(qq9Var, V2, (byte) 9));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockDetails)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = fj6.M0(2131753940, null);
                fs9 fs9Var = qq9Var.T;
                Objects.requireNonNull(fs9Var);
                K.i(z5, 2131231562, null, M0, new c92(fs9Var, (byte) 1));
                boolean q2 = qq9Var.T.q2();
                boolean t2 = qq9Var.T.t2();
                if (q2 || t2) {
                    K.k();
                    if (q2) {
                        K.b(2131231575, fj6.M0(2131753966, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                h16 h16Var2 = K;
                                qq9 qq9Var3 = qq9Var;
                                switch (b2) {
                                    case 0:
                                        qq9Var3.T.w3(false);
                                        h16Var2.v();
                                        return;
                                    default:
                                        qq9Var3.T.w3(true);
                                        h16Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (t2) {
                        K.b(2131231576, fj6.M0(2131753951, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                h16 h16Var2 = K;
                                qq9 qq9Var3 = qq9Var;
                                switch (b2) {
                                    case 0:
                                        qq9Var3.T.w3(false);
                                        h16Var2.v();
                                        return;
                                    default:
                                        qq9Var3.T.w3(true);
                                        h16Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                qq9Var.B0 = K;
                return;
            case 8:
                h16 h16Var2 = qq9Var.B0;
                if (h16Var2 != null) {
                    h16Var2.v();
                    qq9Var.B0 = null;
                }
                fs9 fs9Var2 = qq9Var.T;
                ov9 ov9Var = fs9Var2.t4;
                if (ov9Var == null && (W2 = fs9Var2.W2()) != null && W2.getModel() != null) {
                    View findFocus = qq9Var.T.findFocus();
                    if ((findFocus instanceof wp9) && (q = W2.q((wp9) findFocus)) != null) {
                        ikcVar = q.b;
                    }
                    if (ikcVar != null) {
                        qq9Var.T.k2(W2);
                        if (W2.L.add(ikcVar)) {
                            W2.w.invalidate();
                            W2.v();
                        }
                        ov9Var = W2;
                    }
                }
                if (ov9Var != null && ov9Var.getModel() != null && !ov9Var.L.isEmpty()) {
                    qq9Var.T.Q4(ov9Var);
                    return;
                } else {
                    qq9Var.T.W1(bw9.t(2, 2));
                    return;
                }
            case 9:
                h16 h16Var3 = qq9Var.B0;
                if (h16Var3 != null) {
                    h16Var3.v();
                    qq9Var.B0 = null;
                }
                nm0 V22 = qq9Var.T.V2();
                if (V22 != null) {
                    TL_iv.PageBlock pageBlock = V22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                Activity parentActivity = qq9Var.getParentActivity();
                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                    str = pageblockmath.source;
                } else {
                    str = "";
                }
                i92.p0(parentActivity, str, new yn9(qq9Var, pageblockmath, (byte) 2), qq9Var.getResourceProvider());
                return;
            case 10:
                qq9Var.D0();
                be7 be7Var = qq9Var.S0;
                if (be7Var != null) {
                    be7Var.f(true);
                    qq9Var.S0 = null;
                    return;
                }
                return;
            case 11:
                qq9Var.T.m4 = null;
                qq9Var.y0(90, 0);
                return;
            case 12:
                qq9Var.T.c5();
                qq9Var.L0();
                return;
            case 13:
                qq9Var.T.i4(view);
                return;
            case 14:
                qq9Var.T.j4();
                return;
            case 15:
                qq9Var.T.g4();
                return;
            default:
                qq9Var.T.k4();
                return;
        }
    }
}
