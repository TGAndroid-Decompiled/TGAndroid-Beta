package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class wzf extends mgf implements ss7 {
    public static Typeface h1;
    public tr1 A0;
    public rzf B0;
    public LinearLayout D0;
    public xo E0;
    public xo F0;
    public g0g G0;
    public View H;
    public mzf H0;
    public c4a I;
    public float I0;
    public boolean J;
    public float J0;
    public nve K0;
    public float L0;
    public k61 M0;
    public k61 N0;
    public b O0;
    public q75 P0;
    public boolean Q0;
    public View S0;
    public float T0;
    public float U0;
    public vyf V;
    public ValueAnimator V0;
    public gzf W;
    public FrameLayout X;
    public woa X0;
    public TextView Y;
    public l49 Y0;
    public FrameLayout Z;
    public int Z0;
    public TextView a0;
    public FrameLayout b0;
    public TextView c0;
    public SpannableString c1;
    public FrameLayout d0;
    public boolean d1;
    public jzf e;
    public TextView e0;
    public boolean e1;
    public hzf f;
    public vbb f0;
    public w03 f1;
    public boolean g0;
    public cpa g1;
    public int h;
    public aa6 i0;
    public hzf j0;
    public boolean k0;
    public FrameLayout l0;
    public FrameLayout m0;
    public kzf n;
    public boolean o0;
    public trf p0;
    public FrameLayout q0;
    public int r;
    public o2g r0;
    public boolean s;
    public y1g s0;
    public float u0;
    public ValueAnimator v0;
    public vyf w0;
    public int x0;
    public FrameLayout y;
    public boolean y0;
    public boolean z0;
    public final o6a w = new o6a(this, (byte) 22);
    public final gv3 x = new gv3(this, (byte) 3);
    public final Rect K = new Rect();
    public final Matrix L = new Matrix();
    public final Matrix M = new Matrix();
    public final Matrix N = new Matrix();
    public final float[] O = new float[8];
    public final float[] P = new float[8];
    public final float[] Q = new float[8];
    public final int[] R = new int[2];
    public final int[] S = new int[2];
    public final int[] T = new int[2];
    public final int[] U = new int[2];
    public final hyf h0 = new hyf(this, (byte) 5);
    public int n0 = 0;
    public String t0 = "";
    public final pgf[] C0 = new pgf[2];
    public final hyf R0 = new hyf(this, (byte) 6);
    public final hyf W0 = new hyf(this, (byte) 7);
    public final CharSequence[] a1 = new CharSequence[2];
    public final HashSet b1 = new HashSet();

    public static boolean D0(String str) {
        if (str != null) {
            if ("t.me".equalsIgnoreCase(str) || "telegram.me".equalsIgnoreCase(str) || "telegram.dog".equalsIgnoreCase(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean E0(Uri uri) {
        String scheme = uri.getScheme();
        if (!"ton".equalsIgnoreCase(scheme) && !"tc".equalsIgnoreCase(scheme)) {
            if (("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && D0(uri.getHost())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && z1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    public static void V0(Context context, int i, TL_wallet.walletTransaction wallettransaction, tjf tjfVar, rjf rjfVar, byte[] bArr, jg2 jg2Var, wue wueVar) {
        wud wudVar;
        String str;
        ep7[] ep7VarArr;
        View[] viewArr;
        rjf rjfVar2;
        LinearLayout r0;
        if (context == null) {
            return;
        }
        dcd dcdVar = wallettransaction.peer;
        if (((dcdVar instanceof jcd) || (dcdVar instanceof gcd)) && (wudVar = wallettransaction.nft) != null) {
            fwc fwcVar = wudVar.gift;
            if (fwcVar instanceof nxc) {
                nxc nxcVar = (nxc) fwcVar;
                zxa zxaVar = new zxa(context, i, 0L, wueVar, null);
                zxaVar.j3 = wallettransaction;
                nz7 c = nz7.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                zxaVar.Z1.setStatusPill(str);
                zxaVar.p2(nxcVar.slug, nxcVar, null);
                zxaVar.show();
                return;
            }
        }
        boolean z = true;
        ep7[] ep7VarArr2 = new ep7[1];
        View[] viewArr2 = new View[1];
        b J = c.F(i).J();
        ArrayList arrayList = new ArrayList(J.c);
        int i2 = 0;
        while (true) {
            if (i2 < arrayList.size()) {
                if (arrayList.get(i2) == wallettransaction || c.D0(wallettransaction, (TL_wallet.walletTransaction) arrayList.get(i2))) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (tjfVar == null && jg2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232760).getPadding(rect);
            viewArr = viewArr2;
            ?? xyfVar = new xyf(context, wueVar, arrayList, J, i, rect, viewArr);
            xyfVar.setPosition(i2);
            ep7VarArr = ep7VarArr2;
            xyfVar.setAdapter(new yyf(arrayList, context, wueVar, rect, i, ep7VarArr2));
            rjfVar2 = rjfVar;
            r0 = xyfVar;
        } else {
            ep7VarArr = ep7VarArr2;
            viewArr = viewArr2;
            rjfVar2 = rjfVar;
            r0 = r0(context, i, wallettransaction, tjfVar, rjfVar, bArr, jg2Var, wueVar, ep7VarArr, false);
        }
        ep7[] ep7VarArr3 = ep7VarArr;
        zyf zyfVar = new zyf(context, r0, wueVar, r0, viewArr, context);
        ep7VarArr3[0] = zyfVar;
        if ((r0 instanceof urf) && rjfVar2 != null) {
            zyfVar.n(new psf(rjfVar2, wallettransaction, (byte) 13));
        }
        ep7 ep7Var = ep7VarArr3[0];
        if (tjfVar == null) {
            z = false;
        }
        ep7Var.r0(z);
        ep7 ep7Var2 = ep7VarArr3[0];
        ep7Var2.U0 = false;
        ep7Var2.show();
    }

    public static void X0(Context context, wue wueVar) {
        sy0 g = dd8.g(1, wueVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pm.M(16.0f);
        int i = ave.b5;
        Drawable Z = ave.Z(M, ave.u0(i, wueVar));
        xve M2 = bwe.M(i);
        frameLayout.setBackground(Z);
        bwe.j(frameLayout, Z, M2, null, wueVar);
        frameLayout.setPadding(pm.M(36.0f), 0, pm.M(36.0f), pm.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, g2i.c(-2.0f, -1));
        linearLayout.addView(new b1g(160, context, false), g2i.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131742502, null));
        bwe.X(textView, ave.d5, wueVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(pm.r1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView l = dd8.l(linearLayout, textView, g2i.t(-1, -2, 1, 0, 0, 0, 6), context);
        l.setText(rf6.M0(2131742501, null));
        int i2 = ave.t6;
        bwe.X(l, i2, wueVar);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        l.setLineSpacing(pm.M(1.0f), 1.0f);
        linearLayout.addView(l, g2i.t(-1, -2, 1, 0, 0, 0, 24));
        ozf ozfVar = new ozf(context, wueVar);
        ozfVar.setPadding(pm.M(0.0f), pm.M(8.0f), pm.M(0.0f), pm.M(8.0f));
        ozfVar.a(2131232870, rf6.M0(2131742404, null), rf6.M0(2131742403, null));
        linearLayout.addView(ozfVar, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ozf ozfVar2 = new ozf(context, wueVar);
        ozfVar2.setPadding(pm.M(0.0f), pm.M(8.0f), pm.M(0.0f), pm.M(8.0f));
        ozfVar2.a(2131232868, rf6.M0(2131742473, null), rf6.M0(2131742472, null));
        linearLayout.addView(ozfVar2, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ozf ozfVar3 = new ozf(context, wueVar);
        ozfVar3.setPadding(pm.M(0.0f), pm.M(8.0f), pm.M(0.0f), pm.M(8.0f));
        ozfVar3.a(2131232872, rf6.M0(2131742589, null), rf6.M0(2131742588, null));
        linearLayout.addView(ozfVar3, g2i.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        k61 i3 = loa.i(24, wueVar, context, true);
        i3.setText(rf6.M0(2131742506, null));
        linearLayout.addView(i3, g2i.t(-1, 48, 1, 0, 0, 0, 0));
        u8i.b(i3, 0.02f, 1.1f);
        aa6 aa6Var = new aa6(context, null);
        bwe.X(aa6Var, i2, wueVar);
        aa6Var.setTextSize(1, 13.0f);
        aa6Var.setGravity(17);
        aa6Var.setText(j1(rf6.M0(2131742329, null), ave.Rc, wueVar, new ch1(context, (byte) 26)));
        linearLayout.addView(aa6Var, g2i.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        g.Q = frameLayout;
        sy0[] sy0VarArr = {g};
        sy0VarArr[0].n0(true);
        sy0VarArr[0].D();
        i3.setOnClickListener(new i5(sy0VarArr, (byte) 8));
        sy0VarArr[0].show();
    }

    public static void Y0(int i, wue wueVar, Context context) {
        c F = c.F(i);
        if (F.R()) {
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                return;
            }
            Z0(context, i, A, true, null, wueVar);
        }
    }

    public static void Z0(Context context, final int i, String str, final boolean z, final yy8 yy8Var, final wue wueVar) {
        final sy0 sy0Var = new sy0(1, wueVar, context, false);
        sy0Var.o0(-12207881);
        sy0Var.E(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new vzf());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, g2i.f(-2.0f, -1, 55, pm.M(12.0f), pm.M(30.0f), pm.M(12.0f), pm.M(12.0f) + pm.n));
        uzf uzfVar = new uzf(context, str);
        if (!z) {
            uzfVar.b.setText(rf6.M0(2131746031, null));
        }
        linearLayout.addView(uzfVar, g2i.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131742426, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(pm.M(1.0f), 1.0f);
        linearLayout.addView(textView, g2i.t(-1, -2, 1, 24, 0, 24, 20));
        final k61 k61Var = new k61(null, context, true);
        k61Var.setRoundRadius(24);
        k61Var.setColor(-1);
        k61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new fn2(2131232848, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) rf6.M0(2131742587, null));
        } else {
            fn2 fn2Var = new fn2(2131231970, 0);
            fn2Var.c(pm.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(fn2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) rf6.M0(2131742402, null));
        }
        k61Var.setText(spannableStringBuilder);
        linearLayout.addView(k61Var, g2i.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            int i2 = 8;
            textView.setVisibility(8);
            if (yy8Var != null) {
                i2 = 0;
            }
            k61Var.setVisibility(i2);
        }
        View m = of4.m(context, 2131231278);
        m.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
        m.setContentDescription(rf6.M0(2131751964, null));
        u8i.a(m);
        frameLayout.addView(m, g2i.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        sy0Var.Q = frameLayout;
        sy0Var.w = true;
        sy0Var.w0 = false;
        sy0Var.x0 = false;
        sy0Var.E(-12207881);
        m.setOnClickListener(new mi(sy0Var, (byte) 6));
        uzfVar.f = new av2(str, (byte) 10);
        sy0Var.show();
        sy0Var.t0(-12207881);
        pm.t3(sy0Var, -12207881, false, null);
        pm.n3(sy0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && sy0Var.getWindow() != null) {
            sy0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        k61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z2 = z;
                sy0 sy0Var2 = sy0Var;
                if (!z2) {
                    sy0Var2.dismiss();
                    yy8Var.run();
                    return;
                }
                k61 k61Var2 = k61Var;
                if (k61Var2.U) {
                    return;
                }
                k61Var2.setLoading(true);
                oyf oyfVar = new oyf(k61Var2, sy0Var2, wueVar, (byte) 0);
                int i3 = i;
                c F = c.F(i3);
                F.H0(new i0f(i3, oyfVar, F, (byte) 6));
            }
        });
    }

    public static SpannableStringBuilder j1(String str, int i, wue wueVar, Runnable runnable) {
        int i2;
        int i3;
        int indexOf = str.indexOf("**");
        int indexOf2 = str.indexOf("**", indexOf + 1);
        String replace = str.replace("**", "");
        if (indexOf >= 0 && indexOf2 >= 0 && (i3 = indexOf2 - indexOf) > 2) {
            i2 = i3 - 2;
        } else {
            indexOf = -1;
            i2 = 0;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(replace);
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new gh1(i, wueVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static android.widget.LinearLayout r0(final android.content.Context r37, int r38, org.telegram.tgnet.tl.TL_wallet.walletTransaction r39, defpackage.tjf r40, defpackage.rjf r41, byte[] r42, defpackage.jg2 r43, defpackage.wue r44, defpackage.ep7[] r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wzf.r0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, tjf, rjf, byte[], jg2, wue, ep7[], boolean):android.widget.LinearLayout");
    }

    public static void r1(pgf pgfVar, boolean z) {
        boolean canScrollVertically = pgfVar.canScrollVertically(-1);
        pgfVar.j3.O(z);
        pgfVar.e0();
        if (!canScrollVertically) {
            pgfVar.i3.g1(0, 0);
        }
    }

    public static String u0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static CharSequence v0(String str, Runnable runnable) {
        char c;
        if (TextUtils.isEmpty(str)) {
            return rf6.M0(2131742296, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                if (i % 16 == 0) {
                    c = '\n';
                } else {
                    c = ' ';
                }
                spannableStringBuilder.append(c);
                spannableStringBuilder.length();
            }
            spannableStringBuilder.append(str.charAt(i));
            if (i % 4 == 3) {
                spannableStringBuilder.length();
            }
        }
        spannableStringBuilder.setSpan(new q1((Object) str, runnable, (byte) 9), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder w0(int i, long j, wue wueVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        fn2 fn2Var = new fn2(2131232859, 2);
        fn2Var.d = false;
        fn2Var.c(pm.M(16.0f));
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        if (movePointLeft.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = movePointLeft.stripTrailingZeros();
        }
        spannableStringBuilder.append((CharSequence) stripTrailingZeros.toPlainString());
        CharSequence s = c.F(i).s(j, true);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(s);
            spannableStringBuilder.setSpan(new nq4(ave.t6, wueVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Uri y1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (D0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static Typeface z0(Context context) {
        Typeface typeface = h1;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                ol.e();
                Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                h1 = build;
                return build;
            }
            Typeface r1 = pm.r1("fonts/rmono.ttf");
            h1 = r1;
            return r1;
        }
        return typeface;
    }

    public static String z1(Uri uri) {
        if (D0(uri.getHost())) {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() == 1) {
                String str = pathSegments.get(0);
                if (!"sendgrams".equalsIgnoreCase(str) && str.matches("[a-zA-Z][a-zA-Z0-9_]{3,31}")) {
                    return str;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final boolean A0() {
        vyf vyfVar;
        if (!this.z0 && (vyfVar = this.w0) != null && vyfVar.isAttachedToWindow()) {
            ViewParent parent = this.w0.getParent();
            za zaVar = this.a;
            if (parent == zaVar.i3.m(zaVar.j3.H.size() - 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean B0() {
        View m;
        za zaVar = this.a;
        if (zaVar != null && (m = zaVar.i3.m(this.h)) != null && this.J0 < 0.5f && m.getBottom() > this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final boolean C0() {
        vyf vyfVar = this.w0;
        if (vyfVar != null && this.a != null && (vyfVar.getParent() instanceof View) && ((View) this.w0.getParent()).getTop() <= this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final void F0(Context context, woa woaVar, View view) {
        boolean z;
        c F = c.F(this.currentAccount);
        final wx5 L = wx5.L(this, view);
        L.d0(0.0f, -pm.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        wx5 M = L.M();
        M.b(2131231249, rf6.M0(2131742599, null), new po1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        ouf oufVar = new ouf(this, linearLayout, F, L, (byte) 4);
        M.r(scrollView, g2i.o(-1, 350));
        L.b(2131232856, rf6.M0(2131742554, null), new gmf(oufVar, L, M, (byte) 10), false);
        c8 B = L.B();
        b53 b53Var = F.h;
        String i = b53Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131748415, null));
            spannableStringBuilder.setSpan(new je6(pm.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (b53Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final ouf oufVar2 = new ouf(F, new boolean[]{z}, B, oufVar, (byte) 5);
        this.b1.add(oufVar2);
        oufVar.run();
        L.b(2131232874, rf6.M0(2131747189, null), new Runnable(this) {
            public final wzf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                wx5 wx5Var = L;
                wzf wzfVar = this.b;
                wzfVar.getClass();
                switch (b) {
                    case 0:
                        wx5Var.v();
                        wzfVar.presentFragment(PasscodeActivity.u0());
                        return;
                    case 1:
                        wx5Var.v();
                        wzfVar.presentFragment(new j2g());
                        return;
                    case 2:
                        wx5Var.v();
                        wzfVar.presentFragment(new t51((byte) 1));
                        return;
                    default:
                        wx5Var.v();
                        wzf.X0(wzfVar.getParentActivity(), wzfVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232867, rf6.M0(2131742485, null), new Runnable(this) {
            public final wzf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                wx5 wx5Var = L;
                wzf wzfVar = this.b;
                wzfVar.getClass();
                switch (b) {
                    case 0:
                        wx5Var.v();
                        wzfVar.presentFragment(PasscodeActivity.u0());
                        return;
                    case 1:
                        wx5Var.v();
                        wzfVar.presentFragment(new j2g());
                        return;
                    case 2:
                        wx5Var.v();
                        wzfVar.presentFragment(new t51((byte) 1));
                        return;
                    default:
                        wx5Var.v();
                        wzf.X0(wzfVar.getParentActivity(), wzfVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232847, rf6.M0(2131742562, null), new Runnable(this) {
            public final wzf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                wx5 wx5Var = L;
                wzf wzfVar = this.b;
                wzfVar.getClass();
                switch (b) {
                    case 0:
                        wx5Var.v();
                        wzfVar.presentFragment(PasscodeActivity.u0());
                        return;
                    case 1:
                        wx5Var.v();
                        wzfVar.presentFragment(new j2g());
                        return;
                    case 2:
                        wx5Var.v();
                        wzfVar.presentFragment(new t51((byte) 1));
                        return;
                    default:
                        wx5Var.v();
                        wzf.X0(wzfVar.getParentActivity(), wzfVar.getResourceProvider());
                        return;
                }
            }
        }, !F.g.d.isEmpty());
        L.k();
        L.b(2131232860, rf6.M0(2131742269, null), new Runnable(this) {
            public final wzf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                wx5 wx5Var = L;
                wzf wzfVar = this.b;
                wzfVar.getClass();
                switch (b) {
                    case 0:
                        wx5Var.v();
                        wzfVar.presentFragment(PasscodeActivity.u0());
                        return;
                    case 1:
                        wx5Var.v();
                        wzfVar.presentFragment(new j2g());
                        return;
                    case 2:
                        wx5Var.v();
                        wzfVar.presentFragment(new t51((byte) 1));
                        return;
                    default:
                        wx5Var.v();
                        wzf.X0(wzfVar.getParentActivity(), wzfVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        yoa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(pm.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                poa poaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                yoa menuOverlay = poaVar.getMenuOverlay();
                if (menuOverlay != null && woaVar.getParent() == poaVar.d) {
                    menuOverlay.h(poaVar, woaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new hy0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final wzf b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            ouf oufVar3 = oufVar2;
                            wzf wzfVar = this.b;
                            switch (b) {
                                case 0:
                                    wzfVar.b1.remove(oufVar3);
                                    return;
                                default:
                                    wzfVar.b1.remove(oufVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final wzf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                ouf oufVar3 = oufVar2;
                wzf wzfVar = this.b;
                switch (b) {
                    case 0:
                        wzfVar.b1.remove(oufVar3);
                        return;
                    default:
                        wzfVar.b1.remove(oufVar3);
                        return;
                }
            }
        };
        L.c0();
    }

    public final void H0() {
        j4h.u(getParentActivity(), c.F(this.currentAccount).j);
    }

    public final void I0() {
        TL_wallet.walletTransaction wallettransaction;
        avd d = h85.e(this.currentAccount).d();
        if (d != null && d.pending_ton > 0) {
            wallettransaction = new TL_wallet.walletTransaction();
            ?? tLObject = new TLObject();
            tLObject.action = zbd.walletStakingActionWithdraw;
            wallettransaction.peer = tLObject;
            wallettransaction.incoming = true;
            wallettransaction.amount = d.pending_ton;
        } else {
            wallettransaction = null;
        }
        TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
        if (wallettransaction2 != null) {
            V0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wzf.J0():void");
    }

    public final void K0() {
        Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void L0() {
        Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void M0() {
        c F = c.F(this.currentAccount);
        k61 k61Var = this.N0;
        if (k61Var.U) {
            return;
        }
        k61Var.setLoading(true);
        F.H0(new db1((Object) F, (Object) new li9(this, F, (byte) 29), false, false, (byte) 3));
    }

    public final void N0(String str, c cVar, wx5 wx5Var, LinearLayout linearLayout, mub mubVar) {
        String str2;
        float f;
        if (mubVar == null) {
            return;
        }
        c8 c8Var = new c8(2, this.resourceProvider, getParentActivity(), false, false);
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        c8Var.setText(mubVar.currency);
        if (!TextUtils.isEmpty(mubVar.translatedTitle)) {
            str2 = mubVar.translatedTitle;
        } else {
            str2 = mubVar.title;
        }
        c8Var.setSubtext(str2);
        boolean equals = TextUtils.equals(str, mubVar.currency);
        TextView textView = c8Var.b;
        if (equals) {
            f = 42.0f;
        } else {
            f = 0.0f;
        }
        textView.setPadding(0, 0, pm.M(f), 0);
        c8Var.setChecked(equals);
        c8Var.setOnClickListener(new v05(cVar, mubVar, wx5Var, (byte) 25));
        linearLayout.addView(c8Var, g2i.o(200, -2));
    }

    public final void O0(LinearLayout linearLayout, c cVar, wx5 wx5Var) {
        mub mubVar;
        wzf wzfVar;
        ArrayList<mub> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        dqd f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                zm4 zm4Var = new zm4(getParentActivity(), getResourceProvider());
                zm4Var.setIsSingleCell(true);
                zm4Var.setViewType(31);
                linearLayout2.addView(zm4Var, g2i.o(200, -2));
            }
            return;
        }
        b53 b53Var = cVar2.h;
        b53Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        dqd f2 = b53Var.f();
        mub mubVar2 = null;
        if (f2 != null && (arrayList = f2.rates) != null) {
            int size = arrayList.size();
            mubVar = null;
            int i2 = 0;
            while (i2 < size) {
                mub mubVar3 = arrayList.get(i2);
                i2++;
                mub mubVar4 = mubVar3;
                if (mubVar4 != null) {
                    if (TextUtils.equals(mubVar4.currency, "USD")) {
                        mubVar2 = mubVar4;
                    } else if (TextUtils.equals(mubVar4.currency, "EUR")) {
                        mubVar = mubVar4;
                    }
                }
            }
        } else {
            mubVar = null;
        }
        if (mubVar2 == null) {
            mubVar2 = b53.e();
        }
        arrayList2.add(mubVar2);
        if (mubVar != null) {
            arrayList2.add(mubVar);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(b53Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    b53.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            b53.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            b53.a(linkedHashSet, (String) gg7.w1(b53Var.a).r4.g0.g);
            b53.c(linkedHashSet, rf6.D0().y);
            b53.c(linkedHashSet, rf6.D0().z);
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!TextUtils.equals(str, "USD") && !TextUtils.equals(str, "EUR")) {
                    ArrayList<mub> arrayList3 = f2.rates;
                    int size2 = arrayList3.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            mub mubVar5 = arrayList3.get(i3);
                            i3++;
                            mub mubVar6 = mubVar5;
                            if (mubVar6 != null && TextUtils.equals(mubVar6.currency, str)) {
                                arrayList2.add(mubVar6);
                                break;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < arrayList2.size()) {
            mub mubVar7 = (mub) arrayList2.get(i4);
            if (mubVar7 != null && hashSet.add(mubVar7.currency)) {
                N0(g, cVar2, wx5Var, linearLayout2, mubVar7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            wzfVar = this;
            linearLayout2.addView(new l8(getParentActivity(), wzfVar.resourceProvider), g2i.o(-1, 8));
        } else {
            wzfVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            mub mubVar8 = f.rates.get(i5);
            if (mubVar8 != null && !hashSet.contains(mubVar8.currency)) {
                wzfVar.N0(g, cVar, wx5Var, linearLayout2, mubVar8);
            }
            i5++;
            wzfVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void P0(String str) {
        Uri y1 = y1(str);
        String z1 = z1(y1);
        if (z1 != null) {
            int i = this.currentAccount;
            gg7.w1(i).e2().A(z1, null, new xr0(i, new lyf(this, (byte) 4), (byte) 6));
        } else if ((getParentActivity() instanceof LaunchActivity) && new p96((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(y1)) {
        } else {
            pm.h3(new hyf(this, (byte) 18));
        }
    }

    public final Integer Q0() {
        int bottom = this.simpleActionBar.getBottom();
        FrameLayout frameLayout = this.q0;
        if (frameLayout != null) {
            bottom = Math.max(bottom, (int) (frameLayout.getY() + this.q0.getHeight()));
        }
        return Integer.valueOf(bottom);
    }

    public final void R0(String str) {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        wue resourceProvider = getResourceProvider();
        Pattern pattern = bjf.a;
        wif wifVar = new wif(parentActivity, str, resourceProvider, true, i);
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.username = str;
        tLMethod.collectible = tLObject;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new h65(wifVar, (byte) 2));
    }

    public final void S0() {
        b bVar;
        pgf pgfVar = this.C0[0];
        if (pgfVar != null && pgfVar.K && (bVar = this.O0) != null && !bVar.l && !bVar.i && pgfVar.i3.M0() >= pgfVar.j3.H.size() - 3) {
            this.O0.i();
        }
    }

    public final CharSequence T0(int i) {
        xo xoVar;
        float f;
        CharSequence[] charSequenceArr = this.a1;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                xoVar = this.E0;
                f = 100.0f;
            } else {
                xoVar = this.F0;
                f = 50.0f;
            }
            je6 je6Var = new je6(pm.M(f), xoVar);
            je6Var.a(ave.q1(0.45f, -1), ave.q1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(je6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void U0(boolean z) {
        if (h85.e(this.currentAccount).j()) {
            os2.v(null, 2131742336, j41.b0(this), 2131624012, 36);
        } else {
            presentFragment(new t3g(z));
        }
    }

    public final void W0(wud wudVar) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        fwc fwcVar = wudVar.gift;
        String str2 = null;
        if (fwcVar instanceof nxc) {
            nxc nxcVar = (nxc) fwcVar;
            zxa zxaVar = new zxa(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            zxaVar.g3 = wudVar;
            if (this.s0 != null) {
                zxaVar.h3 = new qqf(this, nxcVar, wudVar);
                zxaVar.i3 = new k49(this, wudVar, false, (byte) 20);
            }
            zxaVar.p2(nxcVar.slug, nxcVar, null);
            showDialog(zxaVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        wue resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            String l = bjf.l(zhf.w0, wudVar);
            if (l != null) {
                int i6 = zhf.w0;
                wif wifVar = new wif(parentActivity, l, resourceProvider, false, i6);
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLObject.username = l;
                tLMethod.collectible = tLObject;
                ConnectionsManager.getInstance(i6).sendRequest(tLMethod, new h65(wifVar, (byte) 2));
                return;
            }
            int i7 = ave.U6;
            int u0 = ave.u0(i7, resourceProvider);
            int i8 = ave.A6;
            ave.u0(i8, resourceProvider);
            x71 x71Var = new x71(parentActivity, false, 1, resourceProvider, (byte) 3);
            x71Var.d0 = i7;
            x71Var.o0(u0);
            x71Var.E(u0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            float f = 12.0f;
            linearLayout.setPadding(pm.M(12.0f), pm.M(28.0f), pm.M(12.0f), pm.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            wf0 wf0Var = new wf0(parentActivity);
            wf0Var.setRoundRadius(pm.M(12.0f));
            wf0Var.setContentDescription(wudVar.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232876).mutate();
            int i9 = ave.t6;
            bwe.x(wf0Var, mutate, i9, resourceProvider, PorterDuff.Mode.SRC_IN);
            tq5 c = wl2.c(wudVar, false);
            if (c != null) {
                wf0Var.n(c, "120_120", mutate, wudVar);
            } else {
                wf0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(wf0Var, g2i.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(wudVar.name)) {
                str = rf6.M0(2131742582, null);
            } else {
                str = wudVar.name;
            }
            textView.setText(str);
            of4.x(textView, i8, resourceProvider, 1, 17.0f);
            int i10 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, g2i.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(wudVar.description);
            bwe.X(textView2, i9, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(wudVar.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, g2i.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, g2i.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i11 = 0;
            while (i11 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i10);
                int M = pm.M(16.0f);
                int i12 = ave.X5;
                int u02 = ave.u0(i12, resourceProvider);
                int i13 = ave.c6;
                int u03 = ave.u0(i13, resourceProvider);
                rq9 h0 = ave.h0(M, M, M, M, u02, u03, u03);
                xve M2 = bwe.M(i12);
                xve M3 = bwe.M(i13);
                linearLayout3.setBackground(h0);
                bwe.j(linearLayout3, h0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i11 == 0) {
                    i2 = 2131742304;
                } else {
                    i2 = 2131742408;
                }
                String M0 = rf6.M0(i2, str2);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i11 == 0) {
                    i3 = 2131232889;
                } else {
                    i3 = 2131232880;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i14 = ave.A6;
                bwe.s(imageView, i14, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, g2i.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                float f2 = f;
                of4.x(textView3, i14, resourceProvider, 1, f2);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, g2i.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                if (i11 == 0) {
                    i4 = 0;
                } else {
                    i4 = 4;
                }
                if (i11 == 0) {
                    i5 = 4;
                } else {
                    i5 = 0;
                }
                linearLayout2.addView(linearLayout3, g2i.m(1.0f, 0, -1, i4, i5, 0));
                i11++;
                f = f2;
                i10 = 17;
                str2 = null;
            }
            ArrayList<vud> arrayList = wudVar.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                mqe mqeVar = new mqe(parentActivity, resourceProvider);
                int M4 = pm.M(10.0f);
                int i15 = ave.X5;
                ShapeDrawable Z = ave.Z(M4, ave.u0(i15, resourceProvider));
                xve M5 = bwe.M(i15);
                mqeVar.setBackground(Z);
                bwe.j(mqeVar, Z, M5, null, resourceProvider);
                ArrayList<vud> arrayList2 = wudVar.attributes;
                int size = arrayList2.size();
                int i16 = 0;
                while (i16 < size) {
                    vud vudVar = arrayList2.get(i16);
                    i16++;
                    vud vudVar2 = vudVar;
                    mqeVar.g(vudVar2.trait_type, vudVar2.value, null, null);
                }
                linearLayout.addView(mqeVar, g2i.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            k61 k61Var = new k61(resourceProvider, parentActivity, true);
            k61Var.setRoundRadius(24);
            k61Var.setText(rf6.M0(2131742468, null));
            linearLayout.addView(k61Var, g2i.o(-1, 48));
            x71Var.Q = scrollView;
            x71Var.U0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new kpe(x71Var, wudVar, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new p4f(parentActivity, (byte) 5));
            k61Var.setOnClickListener(new p4f(x71Var, (byte) 6));
            x71Var.show();
            x71Var.E(u0);
            pm.t3(x71Var, u0, false, null);
        }
    }

    public final void a1() {
        if (getParentActivity() != null && this.Y0 == null && this.X0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.Y0 = l49.k(this, this.X0, new vb((byte) 14), new lyf(this, (byte) 3), new hyf(this, (byte) 14));
            }
        }
    }

    public final void b1(boolean z) {
        float f;
        boolean z2;
        this.o0 = z;
        if (!z) {
            this.n0 = 0;
        }
        if (this.A0 != null && this.q0 != null) {
            if (!z) {
                this.r0.b(false);
                this.A0.setPosition(0);
            }
            u1();
            ValueAnimator valueAnimator = this.v0;
            if (valueAnimator != null) {
                this.v0 = null;
                valueAnimator.cancel();
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.w0.isAttachedToWindow() && this.w0.isLaidOut()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                this.A0.l(false);
            }
            if (z2 && this.u0 != f) {
                this.q0.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.u0, f);
                this.v0 = ofFloat;
                ofFloat.setDuration(250L);
                this.v0.setInterpolator(t43.h);
                this.v0.addUpdateListener(new kyf(this, (byte) 0));
                this.v0.addListener(new v7(this, f, (byte) 8));
                this.v0.start();
            } else {
                c1(f);
                this.A0.l(false);
            }
            if (this.a != null && this.z0 != d1()) {
                q1(false);
            }
        }
    }

    public final void c1(float f) {
        this.u0 = f;
        this.q0.setAlpha(f);
        t1();
        int round = Math.round(pm.M(46.0f) * f);
        if (this.x0 != round) {
            this.x0 = round;
            s1(0);
            s1(1);
        }
    }

    @Override
    public final boolean canBeginSlide() {
        y1g y1gVar = this.s0;
        if ((y1gVar == null || !y1gVar.t0) && super.canBeginSlide()) {
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int childCount;
        ValueAnimator valueAnimator = this.v0;
        if (valueAnimator != null) {
            this.v0 = null;
            valueAnimator.cancel();
        }
        i1();
        rzf rzfVar = this.B0;
        if (rzfVar != null) {
            rzfVar.b(null);
        }
        this.f = null;
        this.W = null;
        this.V = null;
        this.w0 = null;
        this.A0 = null;
        pgf[] pgfVarArr = this.C0;
        pgfVarArr[0] = null;
        pgfVarArr[1] = null;
        q75 q75Var = this.P0;
        if (q75Var != null && !q75Var.a.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.o0 = z;
        if (!z) {
            this.n0 = 0;
        } else if (this.Q0) {
            this.n0 = 1;
        }
        y1g y1gVar = this.s0;
        if (y1gVar != null) {
            y1gVar.p();
        }
        this.s0 = null;
        View createView = super.createView(context);
        szf szfVar = new szf(this, context);
        szfVar.addView(createView, g2i.c(-1.0f, -1));
        this.fragmentView = szfVar;
        bwe.h(ave.U6, getResourceProvider(), szfVar);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        voa E = this.simpleActionBar.E();
        woa a = E.a(2, 2131232709);
        this.X0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final wzf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wzf wzfVar = this.b;
                switch (b) {
                    case 0:
                        wzfVar.a1();
                        return;
                    case 1:
                        wzfVar.presentFragment(new nef(6, null));
                        return;
                    case 2:
                        wzfVar.K0();
                        return;
                    case 3:
                        wzfVar.L0();
                        return;
                    default:
                        wzfVar.M0();
                        return;
                }
            }
        });
        woa a2 = E.a(1, 2131231253);
        a2.setOnClickListener(new v05(this, context, a2, (byte) 26));
        vyf vyfVar = new vyf(this, context, (byte) 1);
        this.V = vyfVar;
        vyfVar.setClipToPadding(false);
        this.V.setClipChildren(false);
        this.V.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(4.0f));
        gzf gzfVar = new gzf(this, context);
        this.W = gzfVar;
        gzfVar.setDefaultRadiusDp(22);
        this.W.setOnAnimatedHeightChangedListener(new hyf(this, (byte) 17));
        TextView textView = new TextView(context);
        this.Y = textView;
        textView.setText(rf6.M0(2131742271, null));
        this.X = s0(this.Y, new hyf(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.a0 = textView2;
        this.Z = s0(textView2, new hyf(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.c0 = textView3;
        this.b0 = s0(textView3, new hyf(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.e0 = textView4;
        this.d0 = s0(textView4, new hyf(this, (byte) 2));
        this.f0 = new vbb(context, getResourceProvider(), new hyf(this, (byte) 3), new hyf(this, (byte) 4));
        this.V.addView(this.W, g2i.c(-2.0f, -1));
        aa6 aa6Var = new aa6(context, null);
        this.i0 = aa6Var;
        this.k0 = false;
        aa6Var.setAlpha(0.0f);
        aa6 aa6Var2 = this.i0;
        int i = ave.t6;
        bwe.X(aa6Var2, i, this.resourceProvider);
        this.i0.setTextSize(1, 13.0f);
        this.i0.setGravity(17);
        this.i0.setText(j1(rf6.M0(2131742329, null), ave.Rc, this.resourceProvider, new ch1(context, (byte) 25)));
        this.i0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.i0, g2i.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        hzf hzfVar = new hzf(this, context, (byte) 0);
        this.j0 = hzfVar;
        hzfVar.setImportantForAccessibility(2);
        this.l0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m0 = frameLayout;
        int i2 = ave.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = ave.c6;
        rq9 X = ave.X(themedColor, ave.s(themedColor2, getThemedColor(i3)), 16, 16);
        xve M = bwe.M(i2);
        xve p = bwe.p(i2, i3);
        wue resourceProvider = getResourceProvider();
        frameLayout.setBackground(X);
        bwe.j(frameLayout, X, M, p, resourceProvider);
        this.l0.addView(this.m0, g2i.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = pm.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232877);
        this.m0.addView(imageView, g2i.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        bwe.X(textView5, ave.k7, this.resourceProvider);
        os2.q(16.0f, 1, 2131742429, textView5, null);
        this.m0.addView(textView5, g2i.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.m0.setOnClickListener(new View.OnClickListener(this) {
            public final wzf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wzf wzfVar = this.b;
                switch (b) {
                    case 0:
                        wzfVar.a1();
                        return;
                    case 1:
                        wzfVar.presentFragment(new nef(6, null));
                        return;
                    case 2:
                        wzfVar.K0();
                        return;
                    case 3:
                        wzfVar.L0();
                        return;
                    default:
                        wzfVar.M0();
                        return;
                }
            }
        });
        u8i.b(this.m0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, g2i.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.H = view;
        this.y.addView(view, g2i.e(1, 1, 19));
        this.J = false;
        this.K.setEmpty();
        this.M.reset();
        c4a c4aVar = new c4a(this, context);
        this.I = c4aVar;
        c4aVar.setClipChildren(false);
        this.I.setClipToPadding(false);
        jzf jzfVar = new jzf(this, context);
        this.e = jzfVar;
        jzfVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final wzf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wzf wzfVar = this.b;
                switch (b) {
                    case 0:
                        wzfVar.a1();
                        return;
                    case 1:
                        wzfVar.presentFragment(new nef(6, null));
                        return;
                    case 2:
                        wzfVar.K0();
                        return;
                    case 3:
                        wzfVar.L0();
                        return;
                    default:
                        wzfVar.M0();
                        return;
                }
            }
        });
        this.a.H2.b.add(this.x);
        hzf hzfVar2 = new hzf(this, context, (byte) 1);
        this.f = hzfVar2;
        hzfVar2.setImportantForAccessibility(2);
        kzf kzfVar = new kzf(this, context);
        this.n = kzfVar;
        kzfVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, g2i.c(-2.0f, -1));
        szfVar.addView(this.n, g2i.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.D0 = this.e.getBalanceLayout();
        this.E0 = this.e.getBalanceView();
        this.F0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(iif.r(getUserConfig().f()).toUpperCase());
        this.L0 = 0.0f;
        nve nveVar = new nve((byte) 23, context, this);
        this.K0 = nveVar;
        nveVar.setOrientation(0);
        this.K0.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(12.0f));
        k61 k61Var = new k61(this.resourceProvider, context, true);
        k61Var.setRoundRadius(24);
        this.M0 = k61Var;
        k61Var.setText(rf6.M0(2131742611, null));
        this.K0.addView(this.M0, g2i.m(1.0f, 0, 48, 0, 4, 0));
        this.M0.setOnClickListener(new View.OnClickListener(this) {
            public final wzf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wzf wzfVar = this.b;
                switch (b) {
                    case 0:
                        wzfVar.a1();
                        return;
                    case 1:
                        wzfVar.presentFragment(new nef(6, null));
                        return;
                    case 2:
                        wzfVar.K0();
                        return;
                    case 3:
                        wzfVar.L0();
                        return;
                    default:
                        wzfVar.M0();
                        return;
                }
            }
        });
        k61 k61Var2 = new k61(this.resourceProvider, context, true);
        k61Var2.setRoundRadius(24);
        this.N0 = k61Var2;
        k61Var2.setText(rf6.M0(2131742407, null));
        this.N0.setEnabled(c.F(this.currentAccount).e());
        this.N0.setOnClickListener(new View.OnClickListener(this) {
            public final wzf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wzf wzfVar = this.b;
                switch (b) {
                    case 0:
                        wzfVar.a1();
                        return;
                    case 1:
                        wzfVar.presentFragment(new nef(6, null));
                        return;
                    case 2:
                        wzfVar.K0();
                        return;
                    case 3:
                        wzfVar.L0();
                        return;
                    default:
                        wzfVar.M0();
                        return;
                }
            }
        });
        this.K0.addView(this.N0, g2i.m(1.0f, 0, 48, 4, 0, 0));
        o1(this.e.getStickerStyle());
        this.O0 = c.F(this.currentAccount).J();
        this.a.setDescendantFocusability(131072);
        y1g y1gVar2 = new y1g(this, this.e, new xc9(this, szfVar, false, (byte) 20), null);
        this.s0 = y1gVar2;
        szfVar.addView(y1gVar2, g2i.c(-1.0f, -1));
        this.t0 = "";
        this.w0 = new vyf(this, context, (byte) 0);
        tr1 tr1Var = new tr1(this, context, this.resourceProvider, (byte) 12);
        this.A0 = tr1Var;
        tr1Var.setAllowDisallowInterceptTouch(false);
        this.A0.setAdapter(new to0((byte) 12, context, this));
        this.glassEngine.c(this.A0);
        trf k = this.A0.k(-2, true);
        this.p0 = k;
        k.i(i, ave.A6, i, i3, i2);
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        hn0 m = u3h.m(this.resourceProvider);
        trf trfVar = this.p0;
        cn0 c = baseSimpleGlass.c.c(trfVar, null, false);
        c.q(m);
        c.s(pm.M(20.0f));
        trfVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.q0 = frameLayout3;
        frameLayout3.setTranslationZ(pm.M(20.0f));
        this.q0.setClipChildren(false);
        this.q0.setClipToPadding(false);
        o2g o2gVar = new o2g(context, this.p0, this.resourceProvider, new lyf(this, (byte) 0), new lyf(this, (byte) 1), new lyf(this, (byte) 2));
        this.r0 = o2gVar;
        o2gVar.setClipChildren(false);
        o2g o2gVar2 = this.r0;
        cn0 c2 = baseSimpleGlass.c.c(o2gVar2, null, false);
        c2.q(m);
        c2.s(pm.M(20.0f));
        o2gVar2.y = c2;
        o2gVar2.invalidate();
        this.q0.addView(this.r0, g2i.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.A0.setPosition(this.n0);
        u1();
        this.w0.addView(this.A0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.q0;
        y1g y1gVar3 = this.s0;
        if (y1gVar3 != null) {
            childCount = viewGroup.indexOfChild(y1gVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, g2i.e(-1, 40, 48));
        b1(this.o0);
        q75 q75Var2 = this.P0;
        if (q75Var2 != null) {
            this.s0.a0(q75Var2);
        }
        this.a.l(new pma(this, (byte) 23));
        kgf kgfVar = this.a.j3;
        kgfVar.r = false;
        kgfVar.O(false);
        rzf rzfVar2 = new rzf(this);
        this.B0 = rzfVar2;
        rzfVar2.b(this.a);
        k1();
        this.O0.i();
        this.simpleActionBar.post(new hyf(this, (byte) 15));
        this.a.post(new hyf(this, (byte) 16));
        return this.fragmentView;
    }

    public final boolean d1() {
        b bVar;
        if (!this.o0 && (bVar = this.O0) != null && bVar.c.isEmpty()) {
            b bVar2 = this.O0;
            if (!bVar2.l && bVar2.i) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        kgf kgfVar;
        if (i2 == this.currentAccount) {
            if (i == ws7.i4 && this.E0 != null) {
                k1();
                Iterator it = this.b1.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == ws7.E3) {
                x1();
            } else if (i == ws7.k4) {
                v1();
            } else if (i == ws7.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof led) {
                        this.d1 = true;
                        this.e1 = ((led) obj).has_password;
                        za zaVar2 = this.a;
                        if (zaVar2 != null && (kgfVar = zaVar2.j3) != null) {
                            kgfVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TLMethod(), new mc((byte) 0), new j2b(this, (byte) 15));
            } else if (i == ws7.j4 && objArr.length > 0) {
                Object obj2 = objArr[0];
                b bVar = this.O0;
                if (obj2 == bVar && (zaVar = this.a) != null && zaVar.j3 != null) {
                    if (bVar.b.isEmpty()) {
                        b bVar2 = this.O0;
                        if (!bVar2.i) {
                            bVar2.i();
                        }
                    }
                    q1(true);
                }
            }
        }
    }

    @Override
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        boolean z;
        c F = c.F(this.currentAccount);
        x1();
        arrayList.add(aff.m(this.V));
        this.h = arrayList.size();
        hzf hzfVar = this.f;
        aff affVar = new aff(-4);
        affVar.c = hzfVar;
        affVar.A = -1;
        affVar.e = true;
        arrayList.add(affVar);
        arrayList.add(aff.m(this.K0));
        if (this.f0 != null && e1()) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (z) {
            h85 e = h85.e(this.currentAccount);
            this.f0.a(e.d(), F.C(), e.j());
            arrayList.add(aff.m(this.f0));
        }
        boolean d1 = d1();
        this.z0 = d1;
        if (d1) {
            String M0 = rf6.M0(2131742404, null);
            String M02 = rf6.M0(2131742403, null);
            int i = nzf.b;
            aff M = aff.M(nzf.class);
            M.k = 2131232870;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = rf6.M0(2131742473, null);
            String M04 = rf6.M0(2131742472, null);
            aff M2 = aff.M(nzf.class);
            M2.k = 2131232868;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = rf6.M0(2131742589, null);
            String M06 = rf6.M0(2131742588, null);
            aff M3 = aff.M(nzf.class);
            M3.k = 2131232872;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(aff.m(this.j0));
        } else if (this.w0 != null) {
            if (this.d1 && !this.e1 && F.C() > 500000000) {
                arrayList.add(aff.k(this.l0));
            }
            arrayList.add(aff.r(this.w0, true));
        }
        aa6 aa6Var = this.i0;
        if (aa6Var != null) {
            this.k0 = false;
            aa6Var.animate().cancel();
            this.i0.setAlpha(0.0f);
            this.i0.setVisibility(4);
        }
    }

    public final boolean e1() {
        avd d = h85.e(this.currentAccount).d();
        if (d != null) {
            if (d.staked <= 0) {
                if (!d.halted && !d.deposits_closed) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final CharSequence f0() {
        return rf6.M0(2131742326, null);
    }

    public final void f1(long j) {
        if (this.a != null) {
            o2g o2gVar = this.r0;
            if (o2gVar != null) {
                o2gVar.a();
            }
            if (this.U0 <= 0.0f && B0()) {
                int top = this.a.i3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.I0();
                if (top < 0) {
                    this.a.C0(0, top, t43.h);
                    return;
                }
                return;
            }
            this.a.I0();
            p0(true);
            hyf hyfVar = this.W0;
            pm.r(hyfVar);
            if (j > 0) {
                pm.i3(hyfVar, j + 260);
            }
        }
    }

    public final void g1(wx5 wx5Var, View view) {
        yoa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(pm.M(20.0f));
            cpa cpaVar = this.g1;
            if (cpaVar == null || cpaVar.H != simpleMenuOverlay) {
                cpaVar = new cpa(simpleMenuOverlay, getBaseSimpleGlass(), getResourceProvider(), new qh0(this, (byte) 7));
                cpaVar.J = pm.O(3.33f);
                cpaVar.K = pm.M(4.0f);
                cpaVar.L = pm.M(11.0f);
                this.g1 = cpaVar;
            }
            yoa yoaVar = cpaVar.H;
            if (!yoaVar.L) {
                if (yoaVar.g(cpaVar)) {
                    yoaVar.a(false);
                }
                cpaVar.M = view;
                if (!cpaVar.f) {
                    cpaVar.e = view;
                }
                ViewGroup viewGroup = wx5Var.H;
                viewGroup.measure(View.MeasureSpec.makeMeasureSpec(view.getRootView().getWidth(), Integer.MIN_VALUE), 0);
                int M = pm.M(6.0f) + viewGroup.getMeasuredHeight();
                yoaVar.c(((View) yoaVar.getParent()).getHeight());
                yoaVar.b(view);
                float[] fArr = yoaVar.t0;
                boolean z = true;
                float height = yoaVar.r0 - (fArr[1] + view.getHeight());
                float f = fArr[1] - yoaVar.q0;
                if (height >= M || f <= height) {
                    z = false;
                }
                cpaVar.N = z;
                wx5Var.G0 = yoaVar;
                wx5Var.H0 = cpaVar;
                wx5Var.c0();
            }
            View view2 = this.fragmentView;
            if (view2 instanceof szf) {
                szf szfVar = (szf) view2;
                szfVar.R();
                szfVar.c0 = wx5Var;
                szfVar.d0 = false;
                return;
            }
            return;
        }
        wx5Var.c0();
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h1() {
        this.Q0 = false;
        o2g o2gVar = this.r0;
        if (o2gVar != null) {
            o2gVar.b(false);
        }
        this.n0 = 0;
        tr1 tr1Var = this.A0;
        if (tr1Var != null) {
            tr1Var.setPosition(0);
        }
    }

    @Override
    public final void i0(aff affVar, View view) {
        q75 q75Var;
        Object obj = affVar.H;
        if (obj instanceof wud) {
            W0((wud) obj);
        } else if (affVar.d == -10001 && (q75Var = this.P0) != null) {
            q75Var.f();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            V0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) affVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void i1() {
        this.s = false;
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.H2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        jzf jzfVar = this.e;
        if (jzfVar != null) {
            jzfVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(aff affVar, View view) {
        wud wudVar;
        final String l;
        y1g y1gVar;
        if ((view instanceof o1g) && (y1gVar = this.s0) != null) {
            y1gVar.T((o1g) view);
            return true;
        }
        if (view instanceof wl2) {
            Object obj = affVar.H;
            if ((obj instanceof wud) && (l = bjf.l(this.currentAccount, (wudVar = (wud) obj))) != null) {
                final String q = zo6.q(gg7.w1(this.currentAccount).S2, "/", l, new StringBuilder("https://"));
                wx5 K = wx5.K(this, view);
                K.b(2131232237, rf6.M0(2131750432, null), new Runnable(this) {
                    public final wzf b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        String str = l;
                        wzf wzfVar = this.b;
                        switch (b) {
                            case 0:
                                wzfVar.R0(str);
                                return;
                            case 1:
                                pm.g(str);
                                j41.b0(wzfVar).k(false).j();
                                return;
                            default:
                                Activity parentActivity = wzfVar.getParentActivity();
                                wue resourceProvider = wzfVar.getResourceProvider();
                                String str2 = l;
                                wzfVar.showDialog(new bia(parentActivity, null, str2, false, str2, false, resourceProvider));
                                return;
                        }
                    }
                }, false);
                K.b(2131232218, rf6.M0(2131751685, null), new Runnable(this) {
                    public final wzf b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        String str = q;
                        wzf wzfVar = this.b;
                        switch (b) {
                            case 0:
                                wzfVar.R0(str);
                                return;
                            case 1:
                                pm.g(str);
                                j41.b0(wzfVar).k(false).j();
                                return;
                            default:
                                Activity parentActivity = wzfVar.getParentActivity();
                                wue resourceProvider = wzfVar.getResourceProvider();
                                String str2 = q;
                                wzfVar.showDialog(new bia(parentActivity, null, str2, false, str2, false, resourceProvider));
                                return;
                        }
                    }
                }, false);
                K.b(2131232378, rf6.M0(2131744982, null), new Runnable(this) {
                    public final wzf b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        String str = q;
                        wzf wzfVar = this.b;
                        switch (b) {
                            case 0:
                                wzfVar.R0(str);
                                return;
                            case 1:
                                pm.g(str);
                                j41.b0(wzfVar).k(false).j();
                                return;
                            default:
                                Activity parentActivity = wzfVar.getParentActivity();
                                wue resourceProvider = wzfVar.getResourceProvider();
                                String str2 = q;
                                wzfVar.showDialog(new bia(parentActivity, null, str2, false, str2, false, resourceProvider));
                                return;
                        }
                    }
                }, false);
                K.b(2131231919, rf6.M0(2131742304, null), new psf(this, wudVar, (byte) 16), false);
                g1(K, view);
                return true;
            }
        }
        return false;
    }

    public final void k1() {
        boolean z;
        c F = c.F(this.currentAccount);
        x1();
        k61 k61Var = this.N0;
        if (F.R() && F.e()) {
            z = true;
        } else {
            z = false;
        }
        k61Var.setEnabled(z);
        if (!F.R()) {
            this.E0.setText(T0(0));
            this.F0.setText(T0(1));
            this.e.k(0L, 0L);
            return;
        }
        h85.e(this.currentAccount).k(false);
        v1();
        q75 q75Var = this.P0;
        if (q75Var != null && !q75Var.h && !q75Var.i && q75Var.m == null) {
            q75Var.f();
        }
        String A = F.A();
        if (!TextUtils.isEmpty(A)) {
            this.e.setCardNumber(u0(A.toUpperCase()));
        }
    }

    public final void l1() {
        float[] fArr;
        float[] fArr2;
        float f;
        Rect rect = this.K;
        if (!rect.isEmpty() && this.H.isAttachedToWindow()) {
            jzf jzfVar = this.e;
            c4a c4aVar = this.I;
            Matrix matrix = this.L;
            if (jzfVar.g(c4aVar, matrix)) {
                float width = rect.width();
                float height = rect.height();
                int i = 0;
                while (true) {
                    fArr = this.O;
                    fArr2 = this.P;
                    float f2 = 0.0f;
                    if (i >= 4) {
                        break;
                    }
                    if (i != 1 && i != 2) {
                        f = 0.0f;
                    } else {
                        f = width;
                    }
                    if (i >= 2) {
                        f2 = height;
                    }
                    int i2 = i << 1;
                    fArr[i2] = f;
                    int i3 = i2 + 1;
                    fArr[i3] = f2;
                    fArr2[i2] = rect.left + f;
                    fArr2[i3] = rect.top + f2;
                    i++;
                }
                matrix.mapPoints(fArr2);
                c4a c4aVar2 = this.I;
                int[] iArr = this.S;
                c4aVar2.getLocationInWindow(iArr);
                View view = this.H;
                int[] iArr2 = this.R;
                view.getLocationInWindow(iArr2);
                this.e.i(this.I0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float f4 = vp1.f(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = i4 << 1;
                    float V1 = pm.V1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.I0);
                    float[] fArr3 = this.Q;
                    fArr3[i5] = V1;
                    int i6 = i5 + 1;
                    fArr3[i6] = pm.V1(fArr2[i6], (fArr[i6] * 0.7826087f) + f4, this.I0);
                }
                Matrix matrix2 = this.N;
                boolean polyToPoly = matrix2.setPolyToPoly(this.O, 0, this.Q, 0, 4);
                Matrix matrix3 = this.M;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.I.invalidate();
                }
                jzf jzfVar2 = this.e;
                Matrix matrix4 = jzfVar2.c;
                Matrix matrix5 = jzfVar2.e;
                Matrix matrix6 = jzfVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!jzfVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        jzfVar2.n = true;
                        jzfVar2.R.invalidate();
                    }
                }
                float V12 = pm.V1(1.0f, 1.0952381f, this.I0);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
                this.F0.setScaleX(V12);
                this.F0.setScaleY(V12);
            }
        }
    }

    public final void m1() {
        c4a c4aVar;
        float i;
        boolean z;
        float f;
        float f2;
        jzf jzfVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f3;
        float height;
        jzf jzfVar2;
        if (this.a != null && this.e != null && this.D0 != null && this.H != null && (c4aVar = this.I) != null && this.simpleActionBar != null) {
            c4aVar.bringToFront();
            View m = this.a.i3.m(this.h);
            za zaVar = this.a;
            if (m == null) {
                if (zaVar.i3.K0() > this.h) {
                    i = 1.0f;
                } else {
                    i = 0.0f;
                }
            } else {
                i = Utilities.i((zaVar.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
            }
            this.J0 = i;
            int i3 = (this.U0 > 0.0f ? 1 : (this.U0 == 0.0f ? 0 : -1));
            if (i3 <= 0 && this.T0 <= 0.0f) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (i3 > 0) {
                    i = 0.0f;
                } else {
                    i = (1.0f - this.T0) * i;
                }
            }
            if (z) {
                f = 15.0f;
            } else {
                f = 20.0f;
            }
            float M = pm.M(f);
            FrameLayout frameLayout = this.q0;
            if (frameLayout != null) {
                frameLayout.setTranslationZ(M);
            }
            View view = this.S0;
            if (view != null) {
                view.setTranslationZ(M);
            }
            this.I0 = i;
            p1();
            if (m != null) {
                f2 = Math.max(0.0f, (m.getHeight() / 2.0f) + pm.M(24.0f)) * this.I0;
            } else {
                f2 = 0.0f;
            }
            float V1 = pm.V1(1.0f, 0.8f, this.I0);
            this.e.setPivotX(jzfVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(V1);
            this.e.setScaleY(V1);
            this.e.setAlpha(1.0f - Utilities.l(pm.B1(i, 0.75f, 1.0f)));
            jzf jzfVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            jzfVar3.setVisibility(i2);
            int[] iArr = this.U;
            int[] iArr2 = this.T;
            if (m != null) {
                this.a.getLocationInWindow(iArr2);
                this.n.getLocationInWindow(iArr);
                r16 = 1;
                this.e.setTranslationX(((this.f.getWidth() - this.e.getWidth()) / 2.0f) + this.f.getX() + m.getX() + (iArr2[0] - iArr[0]));
                this.e.setTranslationY(this.f.getY() + m.getY() + (iArr2[1] - iArr[1]) + f2);
            } else {
                r16 = 1;
            }
            if (z) {
                if (this.U0 == 0.0f) {
                    z3 = r16;
                } else {
                    z3 = false;
                }
                float f4 = this.T0;
                if (z3) {
                    min = 0.3f * f4;
                    f3 = 0.6f;
                } else {
                    min = Math.min(1.0f, 1.8f * f4) * 0.06f;
                    f3 = 0.84f;
                }
                float f5 = min + f3;
                this.simpleActionBar.getLocationInWindow(iArr2);
                this.n.getLocationInWindow(iArr);
                float M2 = pm.M(4.0f) + this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]);
                float f6 = 1.0f - f4;
                if (z3) {
                    height = 0.0f;
                } else {
                    height = this.e.getHeight() * 0.35f;
                }
                float f7 = M2 - (f6 * height);
                if (z3) {
                    f7 = zo6.e(0.9f - f5, this.e.getHeight(), 2.0f, f7);
                }
                float width = (this.n.getWidth() - this.e.getWidth()) / 2.0f;
                if (!z3) {
                    f4 = Math.min(1.0f, f4 * 2.0f);
                }
                if (m != null) {
                    this.a.getLocationInWindow(iArr2);
                    float width2 = ((this.f.getWidth() - this.e.getWidth()) / 2.0f) + this.f.getX() + m.getX() + (iArr2[0] - iArr[0]);
                    float y = this.f.getY() + m.getY() + (iArr2[r16] - iArr[r16]);
                    float l = Utilities.l(1.0f - ((f7 - y) / (this.e.getHeight() * 0.5f)));
                    if (l >= 1.0f) {
                        pm.r(this.W0);
                        ValueAnimator valueAnimator = this.V0;
                        if (valueAnimator != null) {
                            this.V0 = null;
                            valueAnimator.cancel();
                        }
                        this.T0 = 0.0f;
                        this.U0 = 0.0f;
                        m1();
                        return;
                    }
                    width = pm.V1(width, width2, l);
                    f7 = pm.V1(f7, y, l);
                    f5 = pm.V1(f5, 1.0f, l);
                    f4 = pm.V1(f4, 1.0f, l);
                }
                this.e.setPivotX(jzfVar2.getWidth() * 0.5f);
                this.e.setPivotY(0.0f);
                this.e.setScaleX(f5);
                this.e.setScaleY(f5);
                this.e.setTranslationX(width);
                this.e.setTranslationY(f7);
                this.e.setAlpha(f4);
            }
            if (i > 0.0f) {
                z2 = r16;
            } else {
                z2 = false;
            }
            if (this.J != z2 && (linearLayout = this.D0) != null) {
                Rect rect = this.K;
                if (z2) {
                    if (linearLayout.getWidth() != 0 && this.D0.getHeight() != 0) {
                        rect.set(this.D0.getLeft(), this.D0.getTop(), this.D0.getRight(), this.D0.getBottom());
                    }
                }
                this.e.setOnFrontContentPresented(null);
                pm.F2(this.D0);
                this.J = z2;
                if (z2) {
                    this.I.addView(this.D0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                    this.D0.layout(0, 0, rect.width(), rect.height());
                    l1();
                } else {
                    jzf jzfVar4 = this.e;
                    jzfVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = jzfVar4.Q;
                    pm.F2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    f0g f0gVar = jzfVar4.S;
                    f0gVar.setScaleX(1.0f);
                    f0gVar.setScaleY(1.0f);
                    jzfVar4.I.addView(linearLayout2, jzfVar4.U);
                    this.D0.layout(rect.left, rect.top, rect.right, rect.bottom);
                    this.e.getClass();
                    l1();
                }
                this.I.invalidate();
            }
            n1(i);
            if (this.J) {
                l1();
            }
            float f8 = 1.0f - i;
            this.simpleActionBar.setTitlesAlpha(f8);
            if (this.simpleActionBar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f8) * (-pm.M(8.0f)));
            }
        }
    }

    public final void n1(float f) {
        int themedColor = getThemedColor(ave.A6);
        this.E0.setTextColor(pm.f2(f, -1, themedColor));
        xo xoVar = this.F0;
        float[] fArr = this.e.f0;
        int i = -7868417;
        if (fArr != null) {
            i = en2.f(fArr[8], p1g.q(-7868417, 0, fArr), p1g.q(-7868417, 3, fArr));
        }
        xoVar.setTextColor(pm.f2(f, i, en2.p(themedColor, 143)));
        g0g g0gVar = this.G0;
        if (g0gVar != null) {
            g0gVar.y = pm.f2(f, -1, getThemedColor(ave.xi));
        }
        mzf mzfVar = this.H0;
        if (mzfVar != null) {
            float[] fArr2 = this.e.f0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = en2.f(fArr2[8], p1g.q(-9577217, 0, fArr2), p1g.q(-9577217, 3, fArr2));
            }
            mzfVar.a = en2.p(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.E0.invalidate();
    }

    public final void o1(float[] fArr) {
        boolean z;
        float f;
        float f2;
        if (this.M0 != null && this.N0 != null) {
            float f3 = p1g.k(getThemedColor(ave.U6))[0];
            if (f3 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int c = p1g.c(getThemedColor(ave.xi), fArr);
            if (z) {
                f2 = f3 + 0.25f;
                f = 1.0f;
            } else {
                f = f3 - 0.2f;
                f2 = 0.0f;
            }
            float[] k = p1g.k(c);
            float f4 = k[0];
            int i = -16777216;
            if (f4 < f2 || f4 > f) {
                c = (c & (-16777216)) | (p1g.m(Math.max(f2, Math.min(f, f4)), k[1], k[2]) & 16777215);
            }
            if (c != this.Z0) {
                this.Z0 = c;
                if (en2.h(c) <= 0.550000011920929d) {
                    i = getThemedColor(ave.Bi);
                }
                k61[] k61VarArr = {this.M0, this.N0};
                for (int i2 = 0; i2 < 2; i2++) {
                    k61 k61Var = k61VarArr[i2];
                    k61Var.setColor(c);
                    k61Var.setTextColor(i);
                }
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        l49 l49Var = this.Y0;
        if (l49Var != null) {
            if (z) {
                l49Var.e();
            }
            return false;
        }
        o2g o2gVar = this.r0;
        if (o2gVar != null && o2gVar.H) {
            if (z) {
                o2gVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        rzf rzfVar = this.B0;
        if (rzfVar != null) {
            rzfVar.c();
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.I0();
        }
        pgf y0 = y0();
        if (y0 != null) {
            y0.I0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (yzf.k0.compareAndSet(false, true)) {
            yzf.l0.postRunnable(new ch1(context, (byte) 27));
        }
        getNotificationCenter().b(this, ws7.i4);
        getNotificationCenter().b(this, ws7.E3);
        getNotificationCenter().b(this, ws7.j4);
        getNotificationCenter().b(this, ws7.k4);
        getNotificationCenter().b(this, ws7.s0);
        c F = c.F(this.currentAccount);
        q75 D = F.D();
        this.P0 = D;
        hyf hyfVar = this.R0;
        ArrayList arrayList = D.d;
        if (!arrayList.contains(hyfVar)) {
            arrayList.add(hyfVar);
        }
        w03 w03Var = this.f1;
        if (w03Var != null) {
            w03Var.run();
        }
        int i = F.G;
        F.G = i + 1;
        HashSet hashSet = F.H;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            F.g0();
        }
        this.f1 = new w03(F, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new TLMethod(), new mc((byte) 0), new j2b(this, (byte) 15));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        l49 l49Var = this.Y0;
        if (l49Var != null) {
            l49Var.g();
            pm.F2(this.Y0);
            this.Y0 = null;
        }
        pm.r(this.W0);
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        y1g y1gVar = this.s0;
        if (y1gVar != null) {
            y1gVar.p();
        }
        jzf jzfVar = this.e;
        if (jzfVar != null) {
            jzfVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.v0;
        if (valueAnimator2 != null) {
            this.v0 = null;
            valueAnimator2.cancel();
        }
        q75 q75Var = this.P0;
        if (q75Var != null) {
            q75Var.d.remove(this.R0);
        }
        i1();
        rzf rzfVar = this.B0;
        if (rzfVar != null) {
            rzfVar.b(null);
        }
        getNotificationCenter().n(this, ws7.i4);
        getNotificationCenter().n(this, ws7.E3);
        getNotificationCenter().n(this, ws7.j4);
        getNotificationCenter().n(this, ws7.k4);
        getNotificationCenter().n(this, ws7.s0);
        pm.r(this.h0);
        pm.F2(this.I);
        b bVar = this.O0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        w03 w03Var = this.f1;
        if (w03Var != null) {
            w03Var.run();
            this.f1 = null;
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.w0 != null) {
            s1(0);
            s1(1);
            this.w0.requestLayout();
        }
        aa6 aa6Var = this.i0;
        if (aa6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aa6Var.getLayoutParams();
            layoutParams.bottomMargin = pm.M(24.0f) + i4;
            this.i0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        l49 l49Var = this.Y0;
        if (l49Var != null) {
            l49Var.g();
            pm.F2(this.Y0);
            this.Y0 = null;
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                a1();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.X = pm.X2(rf6.M0(2131746034, null));
            alertDialog$Builder.j(rf6.M0(2131746832, null), new iyf(this));
            alertDialog$Builder.g(rf6.M0(2131751695, null), null);
            int i2 = ave.F5;
            alertDialog$Builder.l(2131624137, 72, ave.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            poaVar.post(new hyf(this, (byte) 15));
        }
        c.F(this.currentAccount).O();
        if (this.P0 != null && c.F(this.currentAccount).R()) {
            this.P0.d();
        }
        k1();
        if (this.a != null) {
            q1(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            if (this.E0 != null && this.F0 != null && this.e != null) {
                n1(this.I0);
            }
            jzf jzfVar = this.e;
            if (jzfVar != null && this.M0 != null && this.N0 != null) {
                o1(jzfVar.getStickerStyle());
            }
            aa6 aa6Var = this.i0;
            if (aa6Var != null) {
                aa6Var.invalidate();
            }
            TextView textView = this.a0;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.c0;
            if (textView2 != null) {
                textView2.invalidate();
            }
            gzf gzfVar = this.W;
            if (gzfVar != null) {
                gzfVar.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        poa poaVar = this.simpleActionBar;
        if (poaVar != null && poaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.S0 = view2;
            view2.setOutlineProvider(null);
            this.S0.setTranslationZ(pm.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.q0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.q0));
            }
            frameLayout.addView(this.S0, indexOfChild, g2i.e(-1, 0, 48));
            this.S0.setBackground(getBaseSimpleGlass().b(this.S0));
            this.simpleActionBar.setBackground(null);
        }
        poa poaVar2 = this.simpleActionBar;
        if (poaVar2 != null) {
            poaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(pm.M(20.0f));
        }
        getBaseSimpleGlass().p = new xc0(this, (byte) 13);
    }

    public final void p0(boolean z) {
        float f;
        long j;
        t43 t43Var;
        pm.r(this.W0);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (this.U0 == f) {
            return;
        }
        this.U0 = f;
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        m1();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.T0, f);
        this.V0 = ofFloat;
        if (z) {
            j = 260;
        } else {
            j = 120;
        }
        ofFloat.setDuration(j);
        ValueAnimator valueAnimator2 = this.V0;
        if (z) {
            t43Var = new t43(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            t43Var = new t43(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(t43Var);
        this.V0.addUpdateListener(new kyf(this, (byte) 1));
        this.V0.addListener(new jsf(this, (byte) 9));
        this.V0.start();
    }

    public final void p1() {
        za zaVar = this.a;
        if (zaVar != null && this.e != null) {
            float b = zaVar.H2.b(1);
            float min = Math.min(10.0f, this.a.H2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f));
            this.e.setAdditionalTilt(Math.max(0.0f, (this.I0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.I0))) * 90.0f) - 10.0f)) + min);
            this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.I0, 0.33000001311302185d)));
        }
    }

    public final void q0() {
        poa poaVar;
        if (this.I != null && (poaVar = this.simpleActionBar) != null && (poaVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.I.getParent() != this.simpleActionBar) {
                pm.F2(this.I);
                this.simpleActionBar.addView(this.I, g2i.c(56.0f, -1));
            }
            this.I.bringToFront();
            this.I.post(new hyf(this, (byte) 16));
        }
    }

    public final void q1(boolean z) {
        boolean d1 = d1();
        za zaVar = this.a;
        pgf[] pgfVarArr = this.C0;
        if (zaVar != null && this.z0 != d1) {
            this.z0 = d1;
            zaVar.I0();
            for (pgf pgfVar : pgfVarArr) {
                if (pgfVar != null) {
                    pgfVar.I0();
                }
            }
            this.a.j3.O(false);
            this.a.i3.g1(0, 0);
            this.a.post(new hyf(this, (byte) 16));
        }
        if (!d1) {
            for (pgf pgfVar2 : pgfVarArr) {
                if (pgfVar2 != null) {
                    r1(pgfVar2, z);
                }
            }
            vyf vyfVar = this.w0;
            if (vyfVar != null) {
                vyfVar.post(new hyf(this, (byte) 8));
                this.w0.post(new hyf(this, (byte) 9));
            }
        }
    }

    public final FrameLayout s0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(pm.M(16.0f), pm.M(14.0f), pm.M(16.0f), pm.M(14.0f));
        int i = ave.c6;
        rq9 d0 = ave.d0(getThemedColor(i), 2, -1);
        xve M = bwe.M(i);
        wue resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        bwe.j(frameLayout, d0, null, M, resourceProvider);
        bwe.X(textView, ave.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(19);
        frameLayout.addView(textView, g2i.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230879);
        bwe.s(imageView, ave.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, g2i.e(-2, -2, 21));
        frameLayout.setOnClickListener(new sm3(runnable, (byte) 13));
        textView.setDuplicateParentStateEnabled(true);
        u8i.b(textView, 0.02f, 1.2f);
        this.W.addView(frameLayout, g2i.o(-1, -2));
        return frameLayout;
    }

    public final void s1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        pgf pgfVar = this.C0[i];
        if (pgfVar != null) {
            za zaVar = this.a;
            if (zaVar != null) {
                i2 = zaVar.getPaddingTop();
            } else {
                i2 = 0;
            }
            int i6 = i2 + this.x0;
            if (i == 1) {
                i3 = pm.M(4.0f);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            za zaVar2 = this.a;
            if (zaVar2 != null) {
                i4 = zaVar2.getPaddingBottom();
            } else {
                i4 = 0;
            }
            if (i == 1) {
                i5 = pm.M(12.0f);
            } else {
                i5 = 0;
            }
            int i8 = i4 + i5;
            if (pgfVar.getPaddingTop() != i7 || pgfVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = pgfVar.canScrollVertically(-1);
                if (i == 1) {
                    pgfVar.setPadding(pm.M(9.0f), i7, pm.M(9.0f), i8);
                } else {
                    pgfVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    pgfVar.i3.g1(0, 0);
                }
            }
        }
    }

    public final void t0(ViewGroup viewGroup) {
        float f;
        if (viewGroup != null) {
            float f2 = 0.0f;
            ViewGroup viewGroup2 = viewGroup;
            while (true) {
                if (viewGroup2 == 0) {
                    break;
                } else if (viewGroup2 != this.a) {
                    f2 += viewGroup2.getY();
                    if (viewGroup2.getParent() instanceof View) {
                        viewGroup2 = (View) viewGroup2.getParent();
                    } else {
                        viewGroup2 = 0;
                    }
                } else if (viewGroup.getHeight() > 0) {
                    f = Utilities.l(((f2 + viewGroup.getHeight()) - this.a.getPaddingTop()) / viewGroup.getHeight());
                }
            }
            f = 1.0f;
            if (viewGroup.getAlpha() != f) {
                viewGroup.setAlpha(f);
            }
        }
    }

    public final void t1() {
        View view;
        boolean z;
        int i;
        vyf vyfVar;
        if (this.q0 != null) {
            boolean C0 = C0();
            if (this.y0 != C0 && (vyfVar = this.w0) != null) {
                this.y0 = C0;
                vyfVar.invalidate();
            }
            if (A0()) {
                view = (View) this.w0.getParent();
            } else {
                view = null;
            }
            int i2 = 0;
            if (view != null && (this.u0 > 0.0f || this.v0 != null)) {
                z = true;
            } else {
                z = false;
            }
            FrameLayout frameLayout = this.q0;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout.setVisibility(i);
            View view2 = (View) this.a.getParent();
            poa poaVar = this.simpleActionBar;
            if (poaVar != null) {
                i2 = poaVar.getHeight();
            }
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + pm.M(2.0f);
                this.q0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + pm.M(2.0f);
                float M = (pm.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.u0;
                i2 = Math.max(i2, Math.round(((1.0f - f) * i2) + (M * f)));
            }
            t0(this.V);
            t0(this.K0);
            t0(this.l0);
            View view3 = this.S0;
            if (view3 != null && view3.getLayoutParams().height != i2) {
                this.S0.getLayoutParams().height = i2;
                this.S0.requestLayout();
            }
        }
    }

    public final void u1() {
        o2g o2gVar = this.r0;
        if (o2gVar != null && this.A0 != null && o2gVar.x != 0.0f) {
            o2gVar.x = 0.0f;
            o2gVar.c.setVisibility(8);
            o2gVar.invalidate();
        }
    }

    @Override
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v1() {
        za zaVar;
        kgf kgfVar;
        long max;
        avd d;
        vbb vbbVar;
        h85 e = h85.e(this.currentAccount);
        boolean e1 = e1();
        if (e1 && (vbbVar = this.f0) != null) {
            vbbVar.a(e.d(), c.F(this.currentAccount).C(), e.j());
        }
        if (c.F(this.currentAccount).R() && this.E0 != null && this.e != null) {
            h85 e2 = h85.e(this.currentAccount);
            avd d2 = e2.d();
            long j = 0;
            if (d2 == null) {
                max = 0;
            } else {
                max = Math.max(0L, d2.staked);
            }
            long f = e2.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.c1 == null) {
                this.c1 = new SpannableString("G");
                jzf jzfVar = this.e;
                jzfVar.getClass();
                g0g g0gVar = new g0g(jzfVar);
                this.G0 = g0gVar;
                SpannableString spannableString = this.c1;
                spannableString.setSpan(g0gVar, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.c1);
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) i0g.e(f));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) rf6.M0(2131749175, null));
            mzf mzfVar = this.H0;
            mzf mzfVar2 = mzfVar;
            if (mzfVar == null) {
                ?? characterStyle = new CharacterStyle();
                characterStyle.a = -9577217;
                this.H0 = characterStyle;
                mzfVar2 = characterStyle;
            }
            spannableStringBuilder.setSpan(mzfVar2, length, spannableStringBuilder.length(), 33);
            this.E0.setText(spannableStringBuilder);
            CharSequence s = c.F(this.currentAccount).s(f, false);
            boolean isEmpty = TextUtils.isEmpty(s);
            xo xoVar = this.F0;
            if (isEmpty) {
                xoVar.setText(T0(1));
            } else {
                xoVar.setText(s);
            }
            n1(this.I0);
            jzf jzfVar2 = this.e;
            if (max > 0 && (d = e2.d()) != null && TLObject.hasFlag(d.flags, 8)) {
                j = Math.max(0L, d.monthly_profit);
            }
            jzfVar2.k(max, j);
        }
        x1();
        if (e1 != this.g0 && (zaVar = this.a) != null && (kgfVar = zaVar.j3) != null) {
            kgfVar.O(true);
        }
    }

    public final void w1() {
        h85 e;
        avd d;
        CharSequence V;
        hyf hyfVar = this.h0;
        pm.r(hyfVar);
        if (this.e0 != null && (d = (e = h85.e(this.currentAccount)).d()) != null && d.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            fn2 fn2Var = new fn2(2131231969, 0);
            fn2Var.d = false;
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.u(d.pending_ton, false));
            spannableStringBuilder.setSpan(new nq4(ave.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int o = e.o();
            TextView textView = this.e0;
            if (o > 0) {
                V = rf6.V(null, null, 2131742339, spannableStringBuilder, h85.c(o));
            } else {
                V = rf6.V(null, null, 2131742338, spannableStringBuilder);
            }
            textView.setText(V);
            if (o > 0) {
                pm.i3(hyfVar, 1000L);
            }
        }
    }

    public final CharSequence x0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        fn2 fn2Var = new fn2(2131231969, 0);
        fn2Var.d = false;
        spannableStringBuilder.setSpan(fn2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(j, false));
        spannableStringBuilder.setSpan(new nq4(ave.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return rf6.V(null, null, i, spannableStringBuilder);
    }

    public final void x1() {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        boolean z4;
        if (this.W == null) {
            return;
        }
        c F = c.F(this.currentAccount);
        boolean z5 = false;
        if (this.W.isAttachedToWindow() && this.W.isLaidOut()) {
            z = true;
        } else {
            z = false;
        }
        gzf gzfVar = this.W;
        FrameLayout frameLayout = this.X;
        Boolean bool = F.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(F.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        gzfVar.j(frameLayout, z2, z);
        if (TextUtils.isEmpty(F.A())) {
            j = 0;
        } else {
            ArrayList arrayList = F.K;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u75 u75Var = (u75) obj;
                if (!u75Var.e) {
                    long j2 = u75Var.c;
                    if (j2 >= 0) {
                        j += j2;
                    }
                }
            }
        }
        if (j > 500000000) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            this.a0.setText(x0(2131742467, j));
        }
        this.W.j(this.Z, z3, z);
        long j3 = l0b.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.c0.setText(x0(2131742505, j3));
        }
        this.W.j(this.b0, z4, z);
        avd d = h85.e(this.currentAccount).d();
        if (d != null && d.pending_ton > 0) {
            z5 = true;
        }
        w1();
        this.W.j(this.d0, z5, z);
    }

    public final pgf y0() {
        View currentView;
        if (A0()) {
            tr1 tr1Var = this.A0;
            if (tr1Var == null) {
                currentView = null;
            } else {
                currentView = tr1Var.getCurrentView();
            }
            if (currentView instanceof pgf) {
                return (pgf) currentView;
            }
        }
        return null;
    }
}
