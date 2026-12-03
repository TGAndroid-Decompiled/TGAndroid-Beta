package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Comparator$CC;
import j$.util.List;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class ywa extends mz0 {
    public final int O1;
    public final LinearLayout P1;
    public final b91[] Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final ef0 V1;
    public final ef0 W1;
    public final ef0 X1;
    public final s94 Y1;
    public final rwa Z1;
    public final xwa a2;
    public twa b2;
    public final FrameLayout c2;
    public final ImageView d2;
    public final ImageView e2;
    public final swa f2;
    public final TextView g2;
    public final View h2;
    public final vs3 i2;
    public final jm0 j2;
    public uwa k2;
    public final boolean l2;
    public boolean m2;
    public final nnc n2;
    public int o2;
    public int p2;
    public int q2;

    public ywa(Context context, stb stbVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, null, false, false, stbVar);
        jm0 jm0Var;
        int i2;
        int M;
        this.q2 = 1;
        this.O1 = i;
        this.l2 = z;
        ArrayList c = yyb.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.R1 = c;
        ef0 ef0Var = new ef0(c);
        this.V1 = ef0Var;
        ef0Var.b = false;
        ArrayList c2 = yyb.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.S1 = c2;
        ef0 ef0Var2 = new ef0(c2);
        this.W1 = ef0Var2;
        ef0Var2.b = false;
        this.T1 = yyb.c(TL_stars.starGiftAttributeModel.class, arrayList);
        ArrayList arrayList2 = new ArrayList();
        this.U1 = arrayList2;
        if (z) {
            int i3 = 0;
            while (i3 < this.T1.size()) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.T1.get(i3);
                if (stargiftattributemodel.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                    this.U1.add(stargiftattributemodel);
                    this.T1.remove(i3);
                    i3--;
                }
                i3++;
            }
        } else {
            arrayList2.clear();
        }
        List.EL.sort(this.R1, Comparator$CC.comparingDouble(new ju7((byte) 3)));
        List.EL.sort(this.S1, Comparator$CC.comparingDouble(new ju7((byte) 4)));
        List.EL.sort(this.T1, Comparator$CC.comparingDouble(new ju7((byte) 5)));
        List.EL.sort(this.U1, Comparator$CC.comparingDouble(new ju7((byte) 5)));
        ef0 ef0Var3 = new ef0(this.T1);
        this.X1 = ef0Var3;
        ef0Var3.b = false;
        ViewParent parent = this.k1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.k1);
        }
        this.B1 = false;
        this.A1 = pl.M(6.0f);
        this.w = true;
        int T0 = T0();
        this.p2 = T0;
        o0(T0);
        F();
        z25 d = this.V0.d(new qwa(this));
        if (Build.VERSION.SDK_INT >= 31 && mka.f()) {
            vs3 vs3Var = new vs3(false);
            this.i2 = vs3Var;
            this.V0.a(vs3Var);
            c35 c35Var = new c35(d);
            c35Var.f = d;
            c35Var.d = vs3Var;
            c35Var.e = -2;
            jm0Var = new jm0(c35Var, c35Var, c35Var);
            this.j2 = jm0Var;
            jm0Var.k = true;
            if (hc6.e(262144)) {
                M = pl.M(8.0f);
            } else {
                M = pl.M(48.0f);
            }
            jm0Var.d = M;
            jm0Var.e = M;
        } else {
            this.i2 = null;
            jm0 jm0Var2 = new jm0(d, d, d);
            this.j2 = jm0Var2;
            jm0Var = jm0Var2;
        }
        jm0Var.j = this.V0;
        s94 s94Var = new s94(3, false);
        this.Y1 = s94Var;
        s94Var.O = new bs1(this, (byte) 17);
        this.j1.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(74.0f));
        this.j1.setClipToPadding(false);
        this.j1.setLayoutManager(s94Var);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.j(new mu7(this, (byte) 26));
        this.V0.b(this.j1);
        ?? zd3Var = new zd3();
        this.Z1 = zd3Var;
        zd3Var.C = false;
        zd3Var.m = false;
        zd3Var.n(280L);
        zd3Var.o(k63.h);
        zd3Var.D = (byte) 30;
        this.j1.setItemAnimator(zd3Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c2 = frameLayout;
        frameLayout.setClipChildren(false);
        swa swaVar = new swa(this, context, stbVar, new doa(this, (byte) 6), new w10((byte) 1), new w10((byte) 1), new w10((byte) 1), new w10((byte) 1), new w10((byte) 1), new w10((byte) 1));
        this.f2 = swaVar;
        swaVar.d(new sza(1, 1));
        swaVar.setPreviewingAttributes(arrayList);
        swaVar.removeView(swaVar.Q);
        int i4 = -1;
        frameLayout.addView(swaVar, sye.c(-1.0f, -1));
        int i5 = this.s0;
        frameLayout.setPadding(i5, 0, i5, 0);
        ImageView imageView = new ImageView(context);
        this.d2 = imageView;
        imageView.setBackground(wtb.Z(0, 285212671, 16, 16));
        imageView.setImageResource(2131231246);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new xs8(this, (byte) 29));
        d5f.a(imageView);
        frameLayout.addView(imageView, sye.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.e2 = imageView2;
        imageView2.setBackground(wtb.Z(0, 285212671, 16, 16));
        imageView2.setImageResource(2131231119);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new w29(this, arrayList, (byte) 16));
        d5f.a(imageView2);
        frameLayout.addView(imageView2, sye.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i6 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView l = op8.l(frameLayout, textView, sye.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.g2 = l;
        float f = 13.0f;
        zt2.q(13.0f, 1, 2131750011, l, null);
        l.setGravity(17);
        int i7 = -1879048193;
        l.setTextColor(-1879048193);
        frameLayout.addView(l, sye.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.Q1 = new b91[3];
        this.a2 = new xwa(context, stbVar, new bn9(this, (byte) 7));
        int i8 = 0;
        while (true) {
            b91[] b91VarArr = this.Q1;
            if (i8 < b91VarArr.length) {
                b91 b91Var = new b91(context);
                float f2 = f;
                b91Var.setClipChildren(false);
                vn vnVar = new vn(context, true, false, false);
                b91Var.c = vnVar;
                vnVar.setTypeface(pl.o());
                vnVar.setTextSize(pl.M(f2));
                vnVar.setTextColor(i4);
                vnVar.setGravity(i6);
                b91Var.addView(vnVar, sye.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
                TextView textView2 = new TextView(context);
                b91Var.b = textView2;
                textView2.setTextSize(1, 12.0f);
                textView2.setTextColor(i7);
                textView2.setGravity(i6);
                b91Var.addView(textView2, sye.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
                vn vnVar2 = new vn(context, false, false, false);
                b91Var.d = vnVar2;
                vnVar2.setTypeface(pl.o());
                vnVar2.setTextColor(i4);
                vnVar2.setGravity(5);
                vnVar2.getDrawable().U = true;
                vnVar2.setTextSize(pl.M(11.0f));
                vnVar2.setPadding(pl.M(4.0f), pl.M(1.0f), pl.M(4.0f), pl.M(1.0f));
                vnVar2.setSizeableBackground(new d0b(pl.M(10.0f), 285212671));
                b91Var.addView(vnVar2, sye.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
                b91VarArr[i8] = b91Var;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            ((TextView) this.Q1[i8].b).setText(qf6.M0(2131749405, null));
                        }
                    } else {
                        ((TextView) this.Q1[i8].b).setText(qf6.M0(2131749424, null));
                    }
                } else {
                    ((TextView) this.Q1[i8].b).setText(qf6.M0(2131749407, null));
                }
                d5f.a(this.Q1[i8]);
                this.Q1[i8].setOnClickListener(new w0(this, i8, (byte) 25));
                this.Q1[i8].setBackground(wtb.Z(0, 285212671, 10, 10));
                LinearLayout linearLayout2 = this.P1;
                b91[] b91VarArr2 = this.Q1;
                b91 b91Var2 = b91VarArr2[i8];
                if (i8 != b91VarArr2.length - 1) {
                    i2 = 11;
                } else {
                    i2 = 0;
                }
                linearLayout2.addView(b91Var2, sye.q(0, 42, 1.0f, 7, 0, 0, i2, 0));
                i8++;
                f = f2;
                i4 = -1;
                i7 = -1879048193;
                i6 = 17;
            } else {
                this.c2.addView(this.P1, sye.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.c2, sye.e(-1, 315, 55));
                int T02 = T0();
                View view = new View(context);
                this.h2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{mo2.o(T02, 160), T02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = sye.e(-1, 0, 48);
                e.height = pl.m;
                this.b.addView(view, e);
                this.a2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
                hm0 c3 = this.j2.c(this.a2, null, false);
                c3.r(pl.M(4.0f));
                c3.s(pl.M(28.0f));
                c3.q(new am0(wtb.d6, stbVar));
                this.a2.setBackground(c3);
                this.b.addView(this.a2, sye.d(268, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.k2 = new uwa((TL_stars.starGiftAttributeBackdrop) yyb.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) yyb.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) yyb.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.b2.O(false);
                X0(false);
                mc9 mc9Var = this.j1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(mc9Var);
                this.n2 = new nnc(mc9Var, viewGroup, new dg5(mc9Var, (byte) 0));
                this.V0.i(this.b);
                this.V0.a = new qwa(this);
                return;
            }
        }
    }

    public static double U0(TL_stars.StarGiftAttribute starGiftAttribute) {
        TL_stars.StarGiftAttributeRarity starGiftAttributeRarity = starGiftAttribute.rarity;
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity) {
            return ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            return 0.01d;
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            return 0.02d;
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            return 0.03d;
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            return 0.04d;
        }
        return 0.0d;
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        twa twaVar = new twa(this, this.j1, getContext(), this.O1, new rn8(this, (byte) 24), this.H0);
        this.b2 = twaVar;
        twaVar.r = false;
        return twaVar;
    }

    @Override
    public final mc9 C0(Context context) {
        return new s1a(this, context, this.H0, (byte) 4);
    }

    @Override
    public final CharSequence E0() {
        return null;
    }

    @Override
    public final boolean R(float f, float f2) {
        FrameLayout frameLayout = this.c2;
        if (frameLayout.getVisibility() == 0 && frameLayout.getY() > f2) {
            return true;
        }
        return false;
    }

    public final int T0() {
        return mo2.f(0.1f, wtb.v0(wtb.i5, this.H0), wtb.v0(wtb.h5, this.H0));
    }

    public final boolean V0(uwa uwaVar) {
        if (this.q2 != 1) {
            int i = this.a2.s;
            uwa uwaVar2 = this.k2;
            if (uwaVar2 != null) {
                if (i == 1) {
                    if (uwaVar.a != uwaVar2.a) {
                        return false;
                    }
                } else if (i == 2) {
                    if (uwaVar.b != uwaVar2.b) {
                        return false;
                    }
                } else if (i != 0 || uwaVar.c != uwaVar2.c) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void W0(int i) {
        int i2;
        int i3;
        if (this.q2 == i) {
            return;
        }
        this.q2 = i;
        if (i == 2) {
            i2 = 2131231120;
        } else {
            i2 = 2131231119;
        }
        this.e2.setImageResource(i2);
        if (i == 2) {
            i3 = 2131750010;
        } else {
            i3 = 2131750011;
        }
        this.g2.setText(qf6.M0(i3, null));
        Y0();
    }

    public final void X0(boolean z) {
        swa swaVar = this.f2;
        if (swaVar.getUpgradeImageViewAttribute() != null && swaVar.getUpgradeBackdropAttribute() != null && swaVar.getUpgradePatternAttribute() != null) {
            b91[] b91VarArr = this.Q1;
            ((vn) b91VarArr[0].c).c(swaVar.getUpgradeImageViewAttribute().name, z, true);
            ((vn) b91VarArr[0].d).setText(q0b.u1(swaVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
            ((vn) b91VarArr[1].c).c(swaVar.getUpgradeBackdropAttribute().name, z, true);
            ((vn) b91VarArr[1].d).c(cc.J0(swaVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
            ((vn) b91VarArr[2].c).c(swaVar.getUpgradePatternAttribute().name, z, true);
            ((vn) b91VarArr[2].d).c(cc.J0(swaVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
        }
    }

    public final void Y0() {
        wwa wwaVar;
        uwa uwaVar;
        mc9 mc9Var = this.j1;
        int childCount = mc9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = mc9Var.getChildAt(i);
            if ((childAt instanceof wwa) && (uwaVar = (wwaVar = (wwa) childAt).w) != null) {
                boolean V0 = V0(uwaVar);
                wwaVar.c.f(V0, true);
                wwaVar.r.a(V0, true);
            }
        }
    }

    @Override
    public final void h0() {
        int i;
        WindowInsets windowInsets = this.f;
        if (windowInsets != null) {
            i = windowInsets.getSystemWindowInsetBottom();
        } else {
            i = 0;
        }
        if (this.o2 != i) {
            this.o2 = i;
            this.j1.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(74.0f) + i);
            xwa xwaVar = this.a2;
            ((ViewGroup.MarginLayoutParams) xwaVar.getLayoutParams()).bottomMargin = pl.M(5.0f) + this.o2;
            xwaVar.requestLayout();
        }
    }

    @Override
    public final void i0() {
        this.V0.g();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int T0 = T0();
            if (T0 != this.p2) {
                this.p2 = T0;
                o0(T0);
                View view = this.h2;
                if (view != null && (view.getBackground() instanceof GradientDrawable)) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{mo2.o(T0, 160), T0 & 16777215});
                }
            }
            xwa xwaVar = this.a2;
            if (xwaVar != null) {
                int i = wtb.Nl;
                stb stbVar = xwaVar.r;
                int p1 = wtb.p1(0.09411765f, wtb.v0(i, stbVar));
                wtb.p1(0.1254902f, wtb.v0(i, stbVar));
                xwaVar.e.setColor(p1);
                xwaVar.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
