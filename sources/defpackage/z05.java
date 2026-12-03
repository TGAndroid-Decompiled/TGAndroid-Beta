package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class z05 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    public static bec i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        bec L = bec.L(z05.class);
        L.v = 1;
        L.A = i;
        L.H = starGift;
        L.e = z;
        L.I = Boolean.valueOf(z2);
        L.s = z4;
        L.r = z3;
        L.u = z5;
        return L;
    }

    @Override
    public final void a(lc9 lc9Var, View view, bec becVar) {
        ((a15) view).e(becVar.h, false);
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        boolean z2;
        float f;
        int i;
        a15 a15Var = (a15) view;
        Object obj = becVar.H;
        boolean z3 = false;
        if (obj instanceof xz4) {
            xz4 xz4Var = (xz4) obj;
            gd gdVar = a15Var.K;
            TextView textView = a15Var.J;
            TextView textView2 = a15Var.I;
            TextView textView3 = a15Var.N;
            x05 x05Var = a15Var.e;
            af0 af0Var = a15Var.E;
            TextView textView4 = a15Var.M;
            int d = xz4Var.d();
            if (a15Var.k0 != xz4Var) {
                x3b g1 = e5b.g1(af0Var, af0Var.getImageReceiver(), d);
                a15Var.O = g1;
                g1.run();
                a15Var.O = null;
            }
            x05Var.d(null);
            x05Var.e(null);
            x05Var.g(null);
            textView2.setText(of6.G(d, "Gift2Months", new Object[0]));
            textView.setText(of6.M0(2131743869, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            af0Var.setTranslationY(-ol.M(8.0f));
            a15Var.n.setVisibility(8);
            a15Var.G.setVisibility(8);
            if (xz4Var.c == null && xz4Var.d == null) {
                textView3.setVisibility(8);
            } else {
                if (wtb.I.o()) {
                    i = -1333971;
                } else {
                    i = -2722014;
                }
                textView3.setTextColor(i);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.E(xz4Var.g(), ','));
                spannableStringBuilder.setSpan(new ydc(ol.o()), 0, spannableStringBuilder.length(), 33);
                mo2[] mo2VarArr = new mo2[1];
                textView3.setText(e5b.b1(false, of6.V(null, null, 2131746744, spannableStringBuilder), 0.48f, mo2VarArr));
                mo2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = a15Var.F;
            layoutParams.gravity = 49;
            af0Var.setLayoutParams(layoutParams);
            textView4.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(xz4Var.c());
            a15Var.t0 = (byte) 0;
            a15Var.L.setBackground(wtb.b0(ol.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) gdVar.getLayoutParams()).topMargin = ol.M(130.0f);
            ((FrameLayout.LayoutParams) gdVar.getLayoutParams()).gravity = 49;
            a15Var.k0 = xz4Var;
            a15Var.l0 = null;
            a15Var.b0 = xz4Var;
            a15Var.c0 = null;
            a15Var.e0 = false;
            a15Var.f0 = null;
            a15Var.g0 = false;
            a15Var.h0 = false;
            a15Var.i0 = false;
            a15Var.R = null;
            a15Var.S = null;
            a15Var.d(false, false);
            a15Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z4 = becVar.e;
            Object obj2 = becVar.I;
            if (obj2 instanceof Boolean) {
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            a15Var.h(starGift, z4, z2, becVar.r, becVar.s, becVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z3 = a15Var.i((TL_stars.SavedStarGift) obj, becVar.r, becVar.s);
        }
        if (becVar.f) {
            a15Var.c(becVar.e, z3);
        }
        a15Var.e(becVar.h, z3);
        FrameLayout frameLayout = a15Var.d;
        float f2 = 1.0f;
        if (becVar.g) {
            f = 1.0f;
        } else {
            f = 0.65f;
        }
        frameLayout.setAlpha(f);
        b15 b15Var = a15Var.f;
        if (!becVar.g) {
            f2 = 0.5f;
        }
        b15Var.setAlpha(f2);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new a15(i, rtbVar, context);
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        if (becVar.r == becVar2.r) {
            Object obj = becVar.H;
            if (obj != null || becVar2.H != null) {
                if (obj instanceof xz4) {
                    if (obj == becVar2.H) {
                        return true;
                    }
                    return false;
                }
                if (obj instanceof TL_stars.StarGift) {
                    Object obj2 = becVar2.H;
                    if (obj2 instanceof TL_stars.StarGift) {
                        if (((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    Object obj3 = becVar2.H;
                    if (obj3 instanceof TL_stars.SavedStarGift) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                        TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj3;
                        if (savedStarGift.gift.id == savedStarGift2.gift.id && savedStarGift.date == savedStarGift2.date && savedStarGift.saved_id == savedStarGift2.saved_id) {
                            return true;
                        }
                        return false;
                    }
                }
            }
            if (becVar.A == becVar2.A && becVar.e == becVar2.e && becVar.C == becVar2.C && TextUtils.equals(becVar.m, becVar2.m)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
