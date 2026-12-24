package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_iv;
public final class yq9 implements View.OnClickListener {
    public final byte a;
    public final sr9 b;

    public yq9(sr9 sr9Var, byte b) {
        this.a = b;
        this.b = sr9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        qw9 V2;
        tw9 q;
        String str;
        byte b = this.a;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final sr9 sr9Var = this.b;
        switch (b) {
            case 0:
                sr9Var.p0();
                return;
            case 1:
                sr9Var.w0();
                return;
            case 2:
                if (!sr9Var.Q.J2()) {
                    sr9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                wr9 wr9Var = sr9Var.Q.R3;
                if (wr9Var != null) {
                    wr9Var.k();
                    return;
                }
                return;
            case 4:
                wr9 wr9Var2 = sr9Var.Q.R3;
                if (wr9Var2 != null) {
                    wr9Var2.i();
                    return;
                }
                return;
            case 5:
                sr9Var.l0();
                return;
            case 6:
                sr9 sr9Var2 = this.b;
                if (sr9Var2.C0) {
                    sr9Var2.h0(true);
                    wq9 T2 = sr9Var2.Q.T2();
                    if (T2 != null) {
                        T2.P();
                        bm.I3(T2);
                        return;
                    }
                    return;
                }
                if (sr9Var2.B0 == null) {
                    n54 n54Var = new n54(sr9Var2, true, false, false, sr9Var2.getParentActivity(), true, null, sr9Var2.P, true, sr9Var2.getResourceProvider(), false, false);
                    sr9Var2.B0 = n54Var;
                    n54Var.setVisibility(8);
                    n54 n54Var2 = sr9Var2.B0;
                    n54Var2.w2 = false;
                    n54Var2.setDelegate(new lr9(sr9Var2));
                    int indexOfChild = sr9Var2.P.indexOfChild(sr9Var2.b0);
                    if (indexOfChild < 0) {
                        indexOfChild = sr9Var2.P.getChildCount();
                    }
                    FrameLayout.LayoutParams e = n6f.e(-1, sr9Var2.g0(), 87);
                    e.bottomMargin = sr9Var2.U0;
                    sr9Var2.P.addView(sr9Var2.B0, indexOfChild, e);
                }
                int g0 = sr9Var2.g0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sr9Var2.B0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = n6f.e(-1, g0, 87);
                } else {
                    layoutParams.height = g0;
                }
                layoutParams.bottomMargin = sr9Var2.U0;
                sr9Var2.B0.setLayoutParams(layoutParams);
                sr9Var2.B0.setVisibility(0);
                sr9Var2.C0 = true;
                sr9Var2.E0 = g0 + sr9Var2.U0;
                wq9 T22 = sr9Var2.Q.T2();
                if (T22 != null) {
                    bm.x1(T22);
                }
                sr9Var2.e0();
                sr9Var2.c0.j(g02.d, true);
                return;
            case 7:
                g16 g16Var = sr9Var.y0;
                if (g16Var != null) {
                    g16Var.v();
                    sr9Var.y0 = null;
                }
                final g16 K = g16.K(sr9Var, view);
                K.h0 = true;
                vl0 U2 = sr9Var.Q.U2();
                if (U2 != null && U2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231074, null, wi6.M0(2131753984, null), new xq9(sr9Var, U2, (byte) 6));
                if (U2 != null && U2.b() && !U2.a() && !U2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231573, null, wi6.M0(2131753990, null), new xq9(sr9Var, U2, (byte) 7));
                if (U2 != null && U2.b() && !U2.a() && U2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231585, null, wi6.M0(2131753987, null), new xq9(sr9Var, U2, (byte) 8));
                if (U2 != null && U2.b() && U2.a() && !U2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231606, null, wi6.M0(2131753989, null), new xq9(sr9Var, U2, (byte) 9));
                if (U2 != null && (U2.b instanceof TL_iv.pageBlockDetails)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = wi6.M0(2131753972, null);
                ht9 ht9Var = sr9Var.Q;
                Objects.requireNonNull(ht9Var);
                K.i(z5, 2131231561, null, M0, new d92(ht9Var, (byte) 1));
                boolean p2 = sr9Var.Q.p2();
                boolean s2 = sr9Var.Q.s2();
                if (p2 || s2) {
                    K.k();
                    if (p2) {
                        K.b(2131231574, wi6.M0(2131753998, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                g16 g16Var2 = K;
                                sr9 sr9Var3 = sr9Var;
                                switch (b2) {
                                    case 0:
                                        sr9Var3.Q.v3(false);
                                        g16Var2.v();
                                        return;
                                    default:
                                        sr9Var3.Q.v3(true);
                                        g16Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (s2) {
                        K.b(2131231575, wi6.M0(2131753983, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                g16 g16Var2 = K;
                                sr9 sr9Var3 = sr9Var;
                                switch (b2) {
                                    case 0:
                                        sr9Var3.Q.v3(false);
                                        g16Var2.v();
                                        return;
                                    default:
                                        sr9Var3.Q.v3(true);
                                        g16Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                sr9Var.y0 = K;
                return;
            case 8:
                g16 g16Var2 = sr9Var.y0;
                if (g16Var2 != null) {
                    g16Var2.v();
                    sr9Var.y0 = null;
                }
                ht9 ht9Var2 = sr9Var.Q;
                qw9 qw9Var = ht9Var2.q4;
                if (qw9Var == null && (V2 = ht9Var2.V2()) != null && V2.getModel() != null) {
                    View findFocus = sr9Var.Q.findFocus();
                    if ((findFocus instanceof wq9) && (q = V2.q((wq9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        sr9Var.Q.j2(V2);
                        if (V2.I.add(pagetablecell)) {
                            V2.w.invalidate();
                            V2.v();
                        }
                        qw9Var = V2;
                    }
                }
                if (qw9Var != null && qw9Var.getModel() != null && !qw9Var.I.isEmpty()) {
                    sr9Var.Q.P4(qw9Var);
                    return;
                } else {
                    sr9Var.Q.V1(dx9.t(2, 2));
                    return;
                }
            case 9:
                g16 g16Var3 = sr9Var.y0;
                if (g16Var3 != null) {
                    g16Var3.v();
                    sr9Var.y0 = null;
                }
                vl0 U22 = sr9Var.Q.U2();
                if (U22 != null) {
                    TL_iv.PageBlock pageBlock = U22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                Activity parentActivity = sr9Var.getParentActivity();
                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                    str = pageblockmath.source;
                } else {
                    str = "";
                }
                l92.p0(parentActivity, str, new co9(sr9Var, pageblockmath, (byte) 3), sr9Var.getResourceProvider());
                return;
            case 10:
                sr9Var.w0();
                fe7 fe7Var = sr9Var.P0;
                if (fe7Var != null) {
                    fe7Var.f(true);
                    sr9Var.P0 = null;
                    return;
                }
                return;
            case 11:
                sr9Var.Q.j4 = null;
                sr9Var.r0(90, 0);
                return;
            case 12:
                sr9Var.Q.b5();
                sr9Var.E0();
                return;
            case 13:
                sr9Var.Q.h4(view);
                return;
            case 14:
                sr9Var.Q.i4();
                return;
            case 15:
                sr9Var.Q.f4();
                return;
            default:
                sr9Var.Q.j4();
                return;
        }
    }
}
