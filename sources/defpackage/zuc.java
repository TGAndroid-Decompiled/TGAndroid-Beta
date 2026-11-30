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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class zuc extends ldc implements hq7 {
    public static Typeface d1;
    public LinearLayout A0;
    public in B0;
    public in C0;
    public jvc D0;
    public View E;
    public quc E0;
    public qtb F;
    public float F0;
    public boolean G;
    public float G0;
    public lsb H0;
    public float I0;
    public d51 J0;
    public d51 K0;
    public b L0;
    public p45 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public wtc S;
    public ValueAnimator S0;
    public kuc T;
    public FrameLayout U;
    public kpa U0;
    public TextView V;
    public x29 V0;
    public FrameLayout W;
    public int W0;
    public TextView X;
    public FrameLayout Y;
    public TextView Z;
    public SpannableString Z0;
    public FrameLayout a0;
    public boolean a1;
    public TextView b0;
    public boolean b1;
    public bzc c0;
    public tl3 c1;
    public boolean d0;
    public nuc e;
    public luc f;
    public v86 f0;
    public luc g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public tmc m0;
    public ouc n;
    public FrameLayout n0;
    public sxc o0;
    public dxc p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public wtc t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public kr1 x0;
    public FrameLayout y;
    public vuc y0;
    public final mqa w = new mqa(this, (byte) 15);
    public final ut3 x = new ut3(this, (byte) 3);
    public final Rect H = new Rect();
    public final Matrix I = new Matrix();
    public final Matrix J = new Matrix();
    public final Matrix K = new Matrix();
    public final float[] L = new float[8];
    public final float[] M = new float[8];
    public final float[] N = new float[8];
    public final int[] O = new int[2];
    public final int[] P = new int[2];
    public final int[] Q = new int[2];
    public final int[] R = new int[2];
    public final gtc e0 = new gtc(this, (byte) 5);
    public int k0 = 0;
    public String q0 = "";
    public final odc[] z0 = new odc[2];
    public final gtc O0 = new gtc(this, (byte) 6);
    public final gtc T0 = new gtc(this, (byte) 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    public static void K0(Context context, int i, TL_wallet.walletTransaction wallettransaction, igc igcVar, ggc ggcVar, byte[] bArr, yk1 yk1Var, trb trbVar) {
        TL_wallet.nftItem nftitem;
        String str;
        wn7[] wn7VarArr;
        View[] viewArr;
        ggc ggcVar2;
        LinearLayout j0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                sya syaVar = new sya(context, i, 0L, trbVar, null);
                syaVar.d3 = wallettransaction;
                mw7 c = mw7.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                syaVar.a2.setStatusPill(str);
                syaVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                syaVar.show();
                return;
            }
        }
        boolean z = true;
        wn7[] wn7VarArr2 = new wn7[1];
        View[] viewArr2 = new View[1];
        b H = c.D(i).H();
        ArrayList arrayList = new ArrayList(H.c);
        int i2 = 0;
        while (true) {
            if (i2 < arrayList.size()) {
                if (arrayList.get(i2) == wallettransaction || c.z0(wallettransaction, (TL_wallet.walletTransaction) arrayList.get(i2))) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (igcVar == null && yk1Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232747).getPadding(rect);
            viewArr = viewArr2;
            ?? ztcVar = new ztc(context, trbVar, arrayList, H, i, rect, viewArr);
            ztcVar.setPosition(i2);
            wn7VarArr = wn7VarArr2;
            ztcVar.setAdapter(new auc(arrayList, context, trbVar, rect, i, wn7VarArr2));
            ggcVar2 = ggcVar;
            j0 = ztcVar;
        } else {
            wn7VarArr = wn7VarArr2;
            viewArr = viewArr2;
            ggcVar2 = ggcVar;
            j0 = j0(context, i, wallettransaction, igcVar, ggcVar, bArr, yk1Var, trbVar, wn7VarArr, false);
        }
        wn7[] wn7VarArr3 = wn7VarArr;
        buc bucVar = new buc(context, j0, trbVar, j0, viewArr, context);
        wn7VarArr3[0] = bucVar;
        if ((j0 instanceof umc) && ggcVar2 != null) {
            bucVar.n(new nnc(ggcVar2, wallettransaction, (byte) 15));
        }
        wn7 wn7Var = wn7VarArr3[0];
        if (igcVar == null) {
            z = false;
        }
        wn7Var.w0(z);
        wn7 wn7Var2 = wn7VarArr3[0];
        wn7Var2.T0 = false;
        wn7Var2.show();
    }

    public static void M0(Context context, trb trbVar) {
        nx0 h = jl9.h(1, trbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = hl.M(16.0f);
        int i = xrb.h5;
        Drawable b0 = xrb.b0(M, xrb.v0(i, trbVar));
        rsb M2 = vsb.M(i);
        frameLayout.setBackground(b0);
        vsb.j(frameLayout, b0, M2, null, trbVar);
        frameLayout.setPadding(hl.M(36.0f), 0, hl.M(36.0f), hl.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, rwe.c(-2.0f, -1));
        linearLayout.addView(new ewc(160, context, false), rwe.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131742739, null));
        vsb.X(textView, xrb.j5, trbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(hl.o1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = tn8.m(linearLayout, textView, rwe.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(xd6.M0(2131742738, null));
        int i2 = xrb.z6;
        vsb.X(m, i2, trbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(hl.M(1.0f), 1.0f);
        linearLayout.addView(m, rwe.t(-1, -2, 1, 0, 0, 0, 24));
        suc sucVar = new suc(context, trbVar);
        sucVar.setPadding(hl.M(0.0f), hl.M(8.0f), hl.M(0.0f), hl.M(8.0f));
        sucVar.a(2131232857, xd6.M0(2131742642, null), xd6.M0(2131742641, null));
        linearLayout.addView(sucVar, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        suc sucVar2 = new suc(context, trbVar);
        sucVar2.setPadding(hl.M(0.0f), hl.M(8.0f), hl.M(0.0f), hl.M(8.0f));
        sucVar2.a(2131232855, xd6.M0(2131742710, null), xd6.M0(2131742709, null));
        linearLayout.addView(sucVar2, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        suc sucVar3 = new suc(context, trbVar);
        sucVar3.setPadding(hl.M(0.0f), hl.M(8.0f), hl.M(0.0f), hl.M(8.0f));
        sucVar3.a(2131232859, xd6.M0(2131742825, null), xd6.M0(2131742824, null));
        linearLayout.addView(sucVar3, rwe.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        d51 i3 = irb.i(24, trbVar, context, true);
        i3.setText(xd6.M0(2131742743, null));
        linearLayout.addView(i3, rwe.t(-1, 48, 1, 0, 0, 0, 0));
        c3f.b(i3, 0.02f, 1.1f);
        v86 v86Var = new v86(context, null);
        vsb.X(v86Var, i2, trbVar);
        v86Var.setTextSize(1, 13.0f);
        v86Var.setGravity(17);
        v86Var.setText(X0(xd6.M0(2131742570, null), xrb.Xc, trbVar, new zf1(context, (byte) 26)));
        linearLayout.addView(v86Var, rwe.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.O = frameLayout;
        nx0[] nx0VarArr = {h};
        nx0VarArr[0].s0(true);
        nx0VarArr[0].J();
        i3.setOnClickListener(new g5(nx0VarArr, (byte) 9));
        nx0VarArr[0].show();
    }

    public static void N0(int i, trb trbVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            O0(context, i, y, true, null, trbVar);
        }
    }

    public static void O0(Context context, final int i, String str, final boolean z, final h98 h98Var, final trb trbVar) {
        int i2;
        final nx0 nx0Var = new nx0(1, trbVar, context, false);
        nx0Var.t0(-12207881);
        nx0Var.K(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new yuc());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, rwe.f(-2.0f, -1, 55, hl.M(12.0f), hl.M(30.0f), hl.M(12.0f), hl.M(12.0f) + hl.n));
        xuc xucVar = new xuc(context, str);
        if (!z) {
            xucVar.b.setText(xd6.M0(2131746219, null));
        }
        linearLayout.addView(xucVar, rwe.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131742664, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(hl.M(1.0f), 1.0f);
        linearLayout.addView(textView, rwe.t(-1, -2, 1, 24, 0, 24, 20));
        final d51 d51Var = new d51(null, context, true);
        d51Var.setRoundRadius(24);
        d51Var.setColor(-1);
        d51Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new gn2(2131232835, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xd6.M0(2131742823, null));
        } else {
            gn2 gn2Var = new gn2(2131231963, 0);
            gn2Var.c(hl.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(gn2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) xd6.M0(2131742640, null));
        }
        d51Var.setText(spannableStringBuilder);
        linearLayout.addView(d51Var, rwe.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            if (h98Var != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            d51Var.setVisibility(i2);
        }
        View k = se4.k(context, 2131231275);
        k.setPadding(hl.M(12.0f), hl.M(12.0f), hl.M(12.0f), hl.M(12.0f));
        k.setContentDescription(xd6.M0(2131751998, null));
        c3f.a(k);
        frameLayout.addView(k, rwe.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        nx0Var.O = frameLayout;
        nx0Var.x = true;
        nx0Var.v0 = false;
        nx0Var.w0 = false;
        nx0Var.K(-12207881);
        k.setOnClickListener(new rg(nx0Var, (byte) 7));
        xucVar.f = new bv2(str, (byte) 8);
        nx0Var.show();
        nx0Var.y0(-12207881);
        hl.p3(nx0Var, -12207881, false, null);
        hl.j3(nx0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && nx0Var.getWindow() != null) {
            nx0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        d51Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z2 = z;
                nx0 nx0Var2 = nx0Var;
                if (!z2) {
                    nx0Var2.dismiss();
                    h98Var.run();
                    return;
                }
                d51 d51Var2 = d51Var;
                if (d51Var2.R) {
                    return;
                }
                d51Var2.setLoading(true);
                otc otcVar = new otc(d51Var2, nx0Var2, trbVar, (byte) 0);
                int i3 = i;
                c D = c.D(i3);
                D.D0(new rtc(i3, otcVar, D, (byte) 0));
            }
        });
    }

    public static SpannableStringBuilder X0(String str, int i, trb trbVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new jg1(i, trbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void f1(odc odcVar, boolean z) {
        boolean canScrollVertically = odcVar.canScrollVertically(-1);
        odcVar.g3.O(z);
        odcVar.c0();
        if (!canScrollVertically) {
            odcVar.f3.g1(0, 0);
        }
    }

    public static android.widget.LinearLayout j0(final android.content.Context r41, int r42, org.telegram.tgnet.tl.TL_wallet.walletTransaction r43, defpackage.igc r44, defpackage.ggc r45, byte[] r46, defpackage.yk1 r47, defpackage.trb r48, defpackage.wn7[] r49, boolean r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zuc.j0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, igc, ggc, byte[], yk1, trb, wn7[], boolean):android.widget.LinearLayout");
    }

    public static String m0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static Uri m1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (v0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static CharSequence n0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return xd6.M0(2131742537, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        while (true) {
            char c = '\n';
            if (i < str.length()) {
                if (i > 0 && i % 4 == 0) {
                    if (i % 16 != 0) {
                        c = ' ';
                    }
                    spannableStringBuilder.append(c);
                    spannableStringBuilder.length();
                }
                spannableStringBuilder.append(str.charAt(i));
                if (i % 4 == 3) {
                    spannableStringBuilder.length();
                }
                i++;
            } else {
                spannableStringBuilder.setSpan(new r1((Object) str, runnable, (byte) 10), 0, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
        }
    }

    public static String n1(Uri uri) {
        if (v0(uri.getHost())) {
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

    public static SpannableStringBuilder o0(int i, long j, trb trbVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        gn2 gn2Var = new gn2(2131232846, 2);
        gn2Var.d = false;
        gn2Var.c(hl.M(16.0f));
        spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        if (movePointLeft.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = movePointLeft.stripTrailingZeros();
        }
        spannableStringBuilder.append((CharSequence) stripTrailingZeros.toPlainString());
        CharSequence q = c.D(i).q(j, true);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(q);
            spannableStringBuilder.setSpan(new kp4(xrb.z6, trbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface r0(Context context) {
        Typeface typeface = d1;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                gk.e();
                Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                d1 = build;
                return build;
            }
            Typeface o1 = hl.o1("fonts/rmono.ttf");
            d1 = o1;
            return o1;
        }
        return typeface;
    }

    public static boolean v0(String str) {
        if (str != null) {
            if ("t.me".equalsIgnoreCase(str) || "telegram.me".equalsIgnoreCase(str) || "telegram.dog".equalsIgnoreCase(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean w0(Uri uri) {
        String scheme = uri.getScheme();
        if (!"ton".equalsIgnoreCase(scheme) && !"tc".equalsIgnoreCase(scheme)) {
            if (("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && v0(uri.getHost())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && n1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    public final void A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zuc.A0():void");
    }

    public final void B0() {
        N0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void C0() {
        N0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void D0() {
        c D = c.D(this.currentAccount);
        d51 d51Var = this.K0;
        if (d51Var.R) {
            return;
        }
        d51Var.setLoading(true);
        D.D0(new da1((Object) D, (Object) new wu9(this, D, (byte) 21), false, false, (byte) 3));
    }

    public final void E0(String str, c cVar, jw5 jw5Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        String str2;
        float f;
        if (currencyrate == null) {
            return;
        }
        a8 a8Var = new a8(2, this.resourceProvider, getParentActivity(), false, false);
        a8Var.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        a8Var.setText(currencyrate.currency);
        if (!TextUtils.isEmpty(currencyrate.translatedTitle)) {
            str2 = currencyrate.translatedTitle;
        } else {
            str2 = currencyrate.title;
        }
        a8Var.setSubtext(str2);
        boolean equals = TextUtils.equals(str, currencyrate.currency);
        TextView textView = a8Var.b;
        if (equals) {
            f = 42.0f;
        } else {
            f = 0.0f;
        }
        textView.setPadding(0, 0, hl.M(f), 0);
        a8Var.setChecked(equals);
        a8Var.setOnClickListener(new dy4(cVar, currencyrate, jw5Var, (byte) 27));
        linearLayout.addView(a8Var, rwe.o(200, -2));
    }

    public final void F0(LinearLayout linearLayout, c cVar, jw5 jw5Var) {
        TL_wallet.currencyRate currencyrate;
        zuc zucVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                ul4 ul4Var = new ul4(getParentActivity(), getResourceProvider());
                ul4Var.setIsSingleCell(true);
                ul4Var.setViewType(31);
                linearLayout2.addView(ul4Var, rwe.o(200, -2));
            }
            return;
        }
        d53 d53Var = cVar2.h;
        d53Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = d53Var.f();
        TL_wallet.currencyRate currencyrate2 = null;
        if (f2 != null && (arrayList = f2.rates) != null) {
            int size = arrayList.size();
            currencyrate = null;
            int i2 = 0;
            while (i2 < size) {
                TL_wallet.currencyRate currencyrate3 = arrayList.get(i2);
                i2++;
                TL_wallet.currencyRate currencyrate4 = currencyrate3;
                if (currencyrate4 != null) {
                    if (TextUtils.equals(currencyrate4.currency, "USD")) {
                        currencyrate2 = currencyrate4;
                    } else if (TextUtils.equals(currencyrate4.currency, "EUR")) {
                        currencyrate = currencyrate4;
                    }
                }
            }
        } else {
            currencyrate = null;
        }
        if (currencyrate2 == null) {
            currencyrate2 = d53.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(d53Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    d53.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            d53.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
            d53.a(linkedHashSet, ef7.s1(d53Var.a).l4.Z.f);
            d53.c(linkedHashSet, xd6.D0().y);
            d53.c(linkedHashSet, xd6.D0().z);
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!TextUtils.equals(str, "USD") && !TextUtils.equals(str, "EUR")) {
                    ArrayList<TL_wallet.currencyRate> arrayList3 = f2.rates;
                    int size2 = arrayList3.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            TL_wallet.currencyRate currencyrate5 = arrayList3.get(i3);
                            i3++;
                            TL_wallet.currencyRate currencyrate6 = currencyrate5;
                            if (currencyrate6 != null && TextUtils.equals(currencyrate6.currency, str)) {
                                arrayList2.add(currencyrate6);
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
            TL_wallet.currencyRate currencyrate7 = (TL_wallet.currencyRate) arrayList2.get(i4);
            if (currencyrate7 != null && hashSet.add(currencyrate7.currency)) {
                E0(g, cVar2, jw5Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            zucVar = this;
            linearLayout2.addView(new j8(getParentActivity(), zucVar.resourceProvider), rwe.o(-1, 8));
        } else {
            zucVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                zucVar.E0(g, cVar, jw5Var, linearLayout2, currencyrate8);
            }
            i5++;
            zucVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void G0(String str) {
        Uri m1 = m1(str);
        String n1 = n1(m1);
        if (n1 != null) {
            int i = this.currentAccount;
            ef7.s1(i).a2().a(n1, null, new jq0(i, new ktc(this, (byte) 4), (byte) 6));
        } else if ((getParentActivity() instanceof LaunchActivity) && new k86((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(m1)) {
        } else {
            hl.d3(new gtc(this, (byte) 17));
        }
    }

    public final void H0() {
        b bVar;
        odc odcVar = this.z0[0];
        if (odcVar != null && odcVar.H && (bVar = this.L0) != null && !bVar.l && !bVar.i && odcVar.f3.M0() >= odcVar.g3.E.size() - 3) {
            this.L0.i();
        }
    }

    public final CharSequence I0(int i) {
        in inVar;
        float f;
        CharSequence[] charSequenceArr = this.X0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                inVar = this.B0;
                f = 100.0f;
            } else {
                inVar = this.C0;
                f = 50.0f;
            }
            gd6 gd6Var = new gd6(hl.M(f), inVar);
            gd6Var.a(xrb.p1(0.45f, -1), xrb.p1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(gd6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void J0(boolean z) {
        if (h55.c(this.currentAccount).f()) {
            ls2.u(null, 2131742577, e31.b0(this), 2131624012, 36);
        } else {
            presentFragment(new azc(z));
        }
    }

    public final void L0(TL_wallet.nftItem nftitem) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        TL_stars.StarGift starGift = nftitem.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            sya syaVar = new sya(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            syaVar.a3 = nftitem;
            if (this.p0 != null) {
                syaVar.b3 = new iuc(this, tL_starGiftUnique, nftitem);
                syaVar.c3 = new juc(this, nftitem);
            }
            syaVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(syaVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        trb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i6 = xrb.a7;
            int v0 = xrb.v0(i6, resourceProvider);
            int i7 = xrb.G6;
            xrb.v0(i7, resourceProvider);
            nx0 nx0Var = new nx0(1, resourceProvider, (Context) parentActivity, false);
            nx0Var.b0 = i6;
            nx0Var.t0(v0);
            nx0Var.K(v0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(hl.M(12.0f), hl.M(28.0f), hl.M(12.0f), hl.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            de0 de0Var = new de0(parentActivity);
            de0Var.setRoundRadius(hl.M(12.0f));
            de0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232863).mutate();
            int i8 = xrb.z6;
            vsb.x(de0Var, mutate, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
            mp5 c = zl2.c(nftitem, false);
            if (c != null) {
                de0Var.n(c, "120_120", mutate, nftitem);
            } else {
                de0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(de0Var, rwe.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = xd6.M0(2131742819, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            se4.x(textView, i7, resourceProvider, 1, 17.0f);
            int i9 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, rwe.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            vsb.X(textView2, i8, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, rwe.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, rwe.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i10 = 0;
            while (i10 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i9);
                int M = hl.M(16.0f);
                int i11 = xrb.d6;
                int v02 = xrb.v0(i11, resourceProvider);
                int i12 = xrb.i6;
                int v03 = xrb.v0(i12, resourceProvider);
                hf0 i0 = xrb.i0(M, M, M, M, v02, v03, v03);
                rsb M2 = vsb.M(i11);
                rsb M3 = vsb.M(i12);
                linearLayout3.setBackground(i0);
                vsb.j(linearLayout3, i0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i10 == 0) {
                    i2 = 2131742545;
                } else {
                    i2 = 2131742646;
                }
                String M0 = xd6.M0(i2, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i10 == 0) {
                    i3 = 2131232876;
                } else {
                    i3 = 2131232867;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i13 = xrb.G6;
                vsb.s(imageView, i13, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, rwe.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                se4.x(textView3, i13, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, rwe.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                if (i10 == 0) {
                    i4 = 0;
                } else {
                    i4 = 4;
                }
                if (i10 == 0) {
                    i5 = 4;
                } else {
                    i5 = 0;
                }
                linearLayout2.addView(linearLayout3, rwe.m(1.0f, 0, -1, i4, i5, 0));
                i10++;
                i9 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                fnb fnbVar = new fnb(parentActivity, resourceProvider);
                int M4 = hl.M(10.0f);
                int i14 = xrb.d6;
                ShapeDrawable b0 = xrb.b0(M4, xrb.v0(i14, resourceProvider));
                rsb M5 = vsb.M(i14);
                fnbVar.setBackground(b0);
                vsb.j(fnbVar, b0, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i15 = 0;
                while (i15 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i15);
                    i15++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    fnbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(fnbVar, rwe.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            d51 d51Var = new d51(resourceProvider, parentActivity, true);
            d51Var.setRoundRadius(24);
            d51Var.setText(xd6.M0(2131742705, null));
            linearLayout.addView(d51Var, rwe.o(-1, 48));
            nx0Var.O = scrollView;
            nx0Var.T0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new anb(nx0Var, nftitem, (byte) 17));
            linearLayout2.getChildAt(1).setOnClickListener(new iwa(parentActivity, (byte) 24));
            d51Var.setOnClickListener(new iwa(nx0Var, (byte) 25));
            nx0Var.show();
            nx0Var.K(v0);
            hl.p3(nx0Var, v0, false, null);
        }
    }

    public final void P0() {
        if (getParentActivity() != null && this.V0 == null && this.U0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.V0 = x29.k(this, this.U0, new sb((byte) 14), new ktc(this, (byte) 3), new gtc(this, (byte) 14));
            }
        }
    }

    public final void Q0(boolean z) {
        float f;
        boolean z2;
        this.l0 = z;
        if (!z) {
            this.k0 = 0;
        }
        if (this.x0 != null && this.n0 != null) {
            if (!z) {
                this.o0.b(false);
                this.x0.setPosition(0);
            }
            i1();
            ValueAnimator valueAnimator = this.s0;
            if (valueAnimator != null) {
                this.s0 = null;
                valueAnimator.cancel();
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.t0.isAttachedToWindow() && this.t0.isLaidOut()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                this.x0.m(false);
            }
            if (z2 && this.r0 != f) {
                this.n0.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r0, f);
                this.s0 = ofFloat;
                ofFloat.setDuration(250L);
                this.s0.setInterpolator(v43.h);
                this.s0.addUpdateListener(new jtc(this, (byte) 0));
                this.s0.addListener(new t7(this, f, (byte) 8));
                this.s0.start();
            } else {
                R0(f);
                this.x0.m(false);
            }
            if (this.a != null && this.w0 != S0()) {
                e1(false);
            }
        }
    }

    public final void R0(float f) {
        this.r0 = f;
        this.n0.setAlpha(f);
        h1();
        int round = Math.round(hl.M(46.0f) * f);
        if (this.u0 != round) {
            this.u0 = round;
            g1(0);
            g1(1);
        }
    }

    public final boolean S0() {
        b bVar;
        if (!this.l0 && (bVar = this.L0) != null && bVar.c.isEmpty()) {
            b bVar2 = this.L0;
            if (!bVar2.l && bVar2.i) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean T0() {
        TL_wallet.walletStakingInfo b = h55.c(this.currentAccount).b();
        if (b != null) {
            if (b.staked <= 0) {
                if (!b.halted && !b.deposits_closed) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void U0(long j) {
        if (this.a != null) {
            sxc sxcVar = this.o0;
            if (sxcVar != null) {
                sxcVar.a();
            }
            if (this.R0 <= 0.0f && t0()) {
                int top = this.a.f3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.F0();
                if (top < 0) {
                    this.a.z0(0, top, v43.h);
                    return;
                }
                return;
            }
            this.a.F0();
            h0(true);
            gtc gtcVar = this.T0;
            hl.r(gtcVar);
            if (j > 0) {
                hl.e3(gtcVar, j + 260);
            }
        }
    }

    public final void V0() {
        this.N0 = false;
        sxc sxcVar = this.o0;
        if (sxcVar != null) {
            sxcVar.b(false);
        }
        this.k0 = 0;
        kr1 kr1Var = this.x0;
        if (kr1Var != null) {
            kr1Var.setPosition(0);
        }
    }

    public final void W0() {
        this.s = false;
        wa waVar = this.a;
        if (waVar != null) {
            waVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        nuc nucVar = this.e;
        if (nucVar != null) {
            nucVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final void Y(ArrayList arrayList, jdc jdcVar) {
        boolean z;
        c D = c.D(this.currentAccount);
        l1();
        arrayList.add(acc.m(this.S));
        this.h = arrayList.size();
        luc lucVar = this.f;
        acc accVar = new acc(-4);
        accVar.c = lucVar;
        accVar.A = -1;
        accVar.e = true;
        arrayList.add(accVar);
        arrayList.add(acc.m(this.H0));
        if (this.c0 != null && T0()) {
            z = true;
        } else {
            z = false;
        }
        this.d0 = z;
        if (z) {
            h55 c = h55.c(this.currentAccount);
            this.c0.a(c.b(), D.A(), c.f());
            arrayList.add(acc.m(this.c0));
        }
        boolean S0 = S0();
        this.w0 = S0;
        if (S0) {
            String M0 = xd6.M0(2131742642, null);
            String M02 = xd6.M0(2131742641, null);
            int i = ruc.b;
            acc K = acc.K(ruc.class);
            K.k = 2131232857;
            K.m = M0;
            K.n = M02;
            arrayList.add(K);
            String M03 = xd6.M0(2131742710, null);
            String M04 = xd6.M0(2131742709, null);
            acc K2 = acc.K(ruc.class);
            K2.k = 2131232855;
            K2.m = M03;
            K2.n = M04;
            arrayList.add(K2);
            String M05 = xd6.M0(2131742825, null);
            String M06 = xd6.M0(2131742824, null);
            acc K3 = acc.K(ruc.class);
            K3.k = 2131232859;
            K3.m = M05;
            K3.n = M06;
            arrayList.add(K3);
            arrayList.add(acc.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && D.A() > 500000000) {
                arrayList.add(acc.k(this.i0));
            }
            wtc wtcVar = this.t0;
            acc accVar2 = new acc(-3);
            accVar2.c = wtcVar;
            accVar2.A = 0;
            accVar2.z = 1;
            arrayList.add(accVar2);
        }
        v86 v86Var = this.f0;
        if (v86Var != null) {
            this.h0 = false;
            v86Var.animate().cancel();
            this.f0.setAlpha(0.0f);
            this.f0.setVisibility(4);
        }
    }

    public final void Y0() {
        boolean z;
        c D = c.D(this.currentAccount);
        l1();
        d51 d51Var = this.K0;
        if (D.P() && D.e()) {
            z = true;
        } else {
            z = false;
        }
        d51Var.setEnabled(z);
        if (!D.P()) {
            this.B0.setText(I0(0));
            this.C0.setText(I0(1));
            return;
        }
        long A = D.A();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.Z0 == null) {
            this.Z0 = new SpannableString("G");
            nuc nucVar = this.e;
            nucVar.getClass();
            jvc jvcVar = new jvc(nucVar);
            this.D0 = jvcVar;
            SpannableString spannableString = this.Z0;
            spannableString.setSpan(jvcVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.Z0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) lvc.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) xd6.M0(2131749279, null));
        quc qucVar = this.E0;
        quc qucVar2 = qucVar;
        if (qucVar == null) {
            ?? characterStyle = new CharacterStyle();
            characterStyle.a = -9577217;
            this.E0 = characterStyle;
            qucVar2 = characterStyle;
        }
        spannableStringBuilder.setSpan(qucVar2, length, spannableStringBuilder.length(), 33);
        this.B0.setText(spannableStringBuilder);
        CharSequence q = c.D(this.currentAccount).q(A, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        in inVar = this.C0;
        if (isEmpty) {
            inVar.setText(I0(1));
        } else {
            inVar.setText(q);
        }
        b1(this.F0);
        h55.c(this.currentAccount).g(false);
        j1();
        p45 p45Var = this.M0;
        if (p45Var != null && !p45Var.h && !p45Var.i && p45Var.m == null) {
            p45Var.e();
        }
        String y = D.y();
        if (!TextUtils.isEmpty(y)) {
            this.e.setCardNumber(m0(y.toUpperCase()));
        }
    }

    @Override
    public final CharSequence Z() {
        return xd6.M0(2131742567, null);
    }

    public final void Z0() {
        float[] fArr;
        float[] fArr2;
        float f;
        Rect rect = this.H;
        if (!rect.isEmpty() && this.E.isAttachedToWindow()) {
            nuc nucVar = this.e;
            qtb qtbVar = this.F;
            Matrix matrix = this.I;
            if (nucVar.g(qtbVar, matrix)) {
                float width = rect.width();
                float height = rect.height();
                int i = 0;
                while (true) {
                    fArr = this.L;
                    fArr2 = this.M;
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
                qtb qtbVar2 = this.F;
                int[] iArr = this.P;
                qtbVar2.getLocationInWindow(iArr);
                View view = this.E;
                int[] iArr2 = this.O;
                view.getLocationInWindow(iArr2);
                this.e.i(this.F0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float v = dp1.v(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = i4 << 1;
                    float S1 = hl.S1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.F0);
                    float[] fArr3 = this.N;
                    fArr3[i5] = S1;
                    int i6 = i5 + 1;
                    fArr3[i6] = hl.S1(fArr2[i6], (fArr[i6] * 0.7826087f) + v, this.F0);
                }
                Matrix matrix2 = this.K;
                boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
                Matrix matrix3 = this.J;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.F.invalidate();
                }
                nuc nucVar2 = this.e;
                Matrix matrix4 = nucVar2.c;
                Matrix matrix5 = nucVar2.e;
                Matrix matrix6 = nucVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!nucVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        nucVar2.n = true;
                        nucVar2.O.invalidate();
                    }
                }
                float S12 = hl.S1(1.0f, 1.0952381f, this.F0);
                this.C0.setPivotX(0.0f);
                this.C0.setPivotY(0.0f);
                this.C0.setScaleX(S12);
                this.C0.setScaleY(S12);
            }
        }
    }

    @Override
    public final void a0(acc accVar, View view) {
        p45 p45Var;
        Object obj = accVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            L0((TL_wallet.nftItem) obj);
        } else if (accVar.d == -10001 && (p45Var = this.M0) != null) {
            p45Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            K0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) accVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void a1() {
        qtb qtbVar;
        float i;
        boolean z;
        float f;
        nuc nucVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f2;
        float height;
        nuc nucVar2;
        if (this.a != null && this.e != null && this.A0 != null && this.E != null && (qtbVar = this.F) != null && this.simpleActionBar != null) {
            qtbVar.bringToFront();
            View m = this.a.f3.m(this.h);
            wa waVar = this.a;
            if (m == null) {
                if (waVar.f3.K0() > this.h) {
                    i = 1.0f;
                } else {
                    i = 0.0f;
                }
            } else {
                i = Utilities.i((waVar.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
            }
            this.G0 = i;
            int i3 = (this.R0 > 0.0f ? 1 : (this.R0 == 0.0f ? 0 : -1));
            if (i3 <= 0 && this.Q0 <= 0.0f) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (i3 > 0) {
                    i = 0.0f;
                } else {
                    i = (1.0f - this.Q0) * i;
                }
            }
            this.F0 = i;
            d1();
            if (m != null) {
                f = Math.max(0.0f, (m.getHeight() / 2.0f) + hl.M(24.0f)) * this.F0;
            } else {
                f = 0.0f;
            }
            float S1 = hl.S1(1.0f, 0.8f, this.F0);
            this.e.setPivotX(nucVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(S1);
            this.e.setScaleY(S1);
            this.e.setAlpha(1.0f - Utilities.l(hl.y1(i, 0.75f, 1.0f)));
            nuc nucVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            nucVar3.setVisibility(i2);
            int[] iArr = this.R;
            int[] iArr2 = this.Q;
            if (m != null) {
                this.a.getLocationInWindow(iArr2);
                this.n.getLocationInWindow(iArr);
                r16 = 1;
                this.e.setTranslationX(((this.f.getWidth() - this.e.getWidth()) / 2.0f) + this.f.getX() + m.getX() + (iArr2[0] - iArr[0]));
                this.e.setTranslationY(this.f.getY() + m.getY() + (iArr2[1] - iArr[1]) + f);
            } else {
                r16 = 1;
            }
            if (z) {
                if (this.R0 == 0.0f) {
                    z3 = r16;
                } else {
                    z3 = false;
                }
                float f3 = this.Q0;
                if (z3) {
                    min = 0.3f * f3;
                    f2 = 0.6f;
                } else {
                    min = Math.min(1.0f, 1.8f * f3) * 0.06f;
                    f2 = 0.84f;
                }
                float f4 = min + f2;
                this.simpleActionBar.getLocationInWindow(iArr2);
                this.n.getLocationInWindow(iArr);
                float M = hl.M(4.0f) + this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]);
                float f5 = 1.0f - f3;
                if (z3) {
                    height = 0.0f;
                } else {
                    height = this.e.getHeight() * 0.35f;
                }
                float f6 = M - (f5 * height);
                if (z3) {
                    f6 = uv6.d(0.9f - f4, this.e.getHeight(), 2.0f, f6);
                }
                float width = (this.n.getWidth() - this.e.getWidth()) / 2.0f;
                if (!z3) {
                    f3 = Math.min(1.0f, f3 * 2.0f);
                }
                if (m != null) {
                    this.a.getLocationInWindow(iArr2);
                    float width2 = ((this.f.getWidth() - this.e.getWidth()) / 2.0f) + this.f.getX() + m.getX() + (iArr2[0] - iArr[0]);
                    float y = this.f.getY() + m.getY() + (iArr2[r16] - iArr[r16]);
                    float l = Utilities.l(1.0f - ((f6 - y) / (this.e.getHeight() * 0.5f)));
                    if (l >= 1.0f) {
                        hl.r(this.T0);
                        ValueAnimator valueAnimator = this.S0;
                        if (valueAnimator != null) {
                            this.S0 = null;
                            valueAnimator.cancel();
                        }
                        this.Q0 = 0.0f;
                        this.R0 = 0.0f;
                        a1();
                        return;
                    }
                    width = hl.S1(width, width2, l);
                    f6 = hl.S1(f6, y, l);
                    f4 = hl.S1(f4, 1.0f, l);
                    f3 = hl.S1(f3, 1.0f, l);
                }
                this.e.setPivotX(nucVar2.getWidth() * 0.5f);
                this.e.setPivotY(0.0f);
                this.e.setScaleX(f4);
                this.e.setScaleY(f4);
                this.e.setTranslationX(width);
                this.e.setTranslationY(f6);
                this.e.setAlpha(f3);
            }
            if (i > 0.0f) {
                z2 = r16;
            } else {
                z2 = false;
            }
            if (this.G != z2 && (linearLayout = this.A0) != null) {
                Rect rect = this.H;
                if (z2) {
                    if (linearLayout.getWidth() != 0 && this.A0.getHeight() != 0) {
                        rect.set(this.A0.getLeft(), this.A0.getTop(), this.A0.getRight(), this.A0.getBottom());
                    }
                }
                this.e.setOnFrontContentPresented(null);
                hl.C2(this.A0);
                this.G = z2;
                if (z2) {
                    this.F.addView(this.A0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                    this.A0.layout(0, 0, rect.width(), rect.height());
                    Z0();
                } else {
                    nuc nucVar4 = this.e;
                    nucVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = nucVar4.N;
                    hl.C2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    ivc ivcVar = nucVar4.P;
                    ivcVar.setScaleX(1.0f);
                    ivcVar.setScaleY(1.0f);
                    nucVar4.F.addView(linearLayout2, nucVar4.Q);
                    this.A0.layout(rect.left, rect.top, rect.right, rect.bottom);
                    this.e.getClass();
                    Z0();
                }
                this.F.invalidate();
            }
            b1(i);
            if (this.G) {
                Z0();
            }
            float f7 = 1.0f - i;
            this.simpleActionBar.setTitlesAlpha(f7);
            if (this.simpleActionBar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f7) * (-hl.M(8.0f)));
            }
        }
    }

    @Override
    public final boolean b0(acc accVar, View view) {
        dxc dxcVar;
        if ((view instanceof rwc) && (dxcVar = this.p0) != null) {
            dxcVar.T((rwc) view);
            return true;
        }
        return false;
    }

    public final void b1(float f) {
        int themedColor = getThemedColor(xrb.G6);
        this.B0.setTextColor(hl.c2(f, -1, themedColor));
        in inVar = this.C0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = fn2.f(fArr[8], swc.p(-7868417, 0, fArr), swc.p(-7868417, 3, fArr));
        }
        inVar.setTextColor(hl.c2(f, i, fn2.o(themedColor, 143)));
        jvc jvcVar = this.D0;
        if (jvcVar != null) {
            jvcVar.y = hl.c2(f, -1, getThemedColor(xrb.Fi));
        }
        quc qucVar = this.E0;
        if (qucVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = fn2.f(fArr2[8], swc.p(-9577217, 0, fArr2), swc.p(-9577217, 3, fArr2));
            }
            qucVar.a = fn2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    public final void c1(float[] fArr) {
        boolean z;
        float f;
        int n;
        if (this.J0 != null && this.K0 != null) {
            float f2 = swc.j(getThemedColor(xrb.a7))[0];
            if (f2 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int themedColor = getThemedColor(xrb.Fi);
            float f3 = 0.0f;
            if (fArr != null && fArr.length >= 18) {
                int[] iArr = new int[2];
                for (int i = 0; i < 2; i++) {
                    int i2 = i << 2;
                    float f4 = fArr[i2 + 10];
                    if (f4 < 0.0f) {
                        n = themedColor;
                    } else {
                        n = swc.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
                    }
                    iArr[i] = n;
                }
                themedColor = fn2.f(fArr[8], iArr[0], iArr[1]);
            }
            if (z) {
                f3 = f2 + 0.25f;
                f = 1.0f;
            } else {
                f = f2 - 0.2f;
            }
            float[] j = swc.j(themedColor);
            float f5 = j[0];
            int i3 = -16777216;
            if (f5 < f3 || f5 > f) {
                themedColor = (themedColor & (-16777216)) | (swc.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
            }
            if (themedColor != this.W0) {
                this.W0 = themedColor;
                if (fn2.h(themedColor) <= 0.550000011920929d) {
                    i3 = getThemedColor(xrb.Ji);
                }
                d51[] d51VarArr = {this.J0, this.K0};
                for (int i4 = 0; i4 < 2; i4++) {
                    d51 d51Var = d51VarArr[i4];
                    d51Var.setColor(themedColor);
                    d51Var.setTextColor(i3);
                }
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        dxc dxcVar = this.p0;
        if ((dxcVar == null || !dxcVar.q0) && super.canBeginSlide()) {
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int childCount;
        ValueAnimator valueAnimator = this.s0;
        if (valueAnimator != null) {
            this.s0 = null;
            valueAnimator.cancel();
        }
        W0();
        vuc vucVar = this.y0;
        if (vucVar != null) {
            vucVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        odc[] odcVarArr = this.z0;
        odcVarArr[0] = null;
        odcVarArr[1] = null;
        p45 p45Var = this.M0;
        if (p45Var != null && !p45Var.a.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.l0 = z;
        if (!z) {
            this.k0 = 0;
        } else if (this.N0) {
            this.k0 = 1;
        }
        dxc dxcVar = this.p0;
        if (dxcVar != null) {
            dxcVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        bf6 bf6Var = new bf6(this, context);
        bf6Var.addView(createView, rwe.c(-1.0f, -1));
        this.fragmentView = bf6Var;
        vsb.h(xrb.a7, getResourceProvider(), bf6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        jpa u = this.simpleActionBar.u();
        kpa a = u.a(2, 2131232697);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final zuc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zuc zucVar = this.b;
                switch (b) {
                    case 0:
                        zucVar.P0();
                        return;
                    case 1:
                        zucVar.presentFragment(new nbc(6, null));
                        return;
                    case 2:
                        zucVar.B0();
                        return;
                    case 3:
                        zucVar.C0();
                        return;
                    default:
                        zucVar.D0();
                        return;
                }
            }
        });
        kpa a2 = u.a(1, 2131231250);
        a2.setOnClickListener(new dy4(this, context, a2, (byte) 26));
        wtc wtcVar = new wtc(this, context, (byte) 1);
        this.S = wtcVar;
        wtcVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(4.0f));
        kuc kucVar = new kuc(this, context);
        this.T = kucVar;
        kucVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new gtc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(xd6.M0(2131742512, null));
        this.U = k0(this.V, new gtc(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = k0(textView2, new gtc(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = k0(textView3, new gtc(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = k0(textView4, new gtc(this, (byte) 2));
        this.c0 = new bzc(context, getResourceProvider(), new gtc(this, (byte) 3), new gtc(this, (byte) 4));
        this.S.addView(this.T, rwe.c(-2.0f, -1));
        v86 v86Var = new v86(context, null);
        this.f0 = v86Var;
        this.h0 = false;
        v86Var.setAlpha(0.0f);
        v86 v86Var2 = this.f0;
        int i = xrb.z6;
        vsb.X(v86Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(X0(xd6.M0(2131742570, null), xrb.Xc, this.resourceProvider, new zf1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, rwe.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        luc lucVar = new luc(this, context, (byte) 0);
        this.g0 = lucVar;
        lucVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = xrb.d6;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = xrb.i6;
        hf0 Z = xrb.Z(themedColor, xrb.v(themedColor2, getThemedColor(i3)), 16, 16);
        rsb M = vsb.M(i2);
        rsb p = vsb.p(i2, i3);
        trb resourceProvider = getResourceProvider();
        frameLayout.setBackground(Z);
        vsb.j(frameLayout, Z, M, p, resourceProvider);
        this.i0.addView(this.j0, rwe.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = hl.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232864);
        this.j0.addView(imageView, rwe.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        vsb.X(textView5, xrb.q7, this.resourceProvider);
        ls2.q(16.0f, 1, 2131742667, textView5, null);
        this.j0.addView(textView5, rwe.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.j0.setOnClickListener(new View.OnClickListener(this) {
            public final zuc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zuc zucVar = this.b;
                switch (b) {
                    case 0:
                        zucVar.P0();
                        return;
                    case 1:
                        zucVar.presentFragment(new nbc(6, null));
                        return;
                    case 2:
                        zucVar.B0();
                        return;
                    case 3:
                        zucVar.C0();
                        return;
                    default:
                        zucVar.D0();
                        return;
                }
            }
        });
        c3f.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, rwe.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, rwe.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        qtb qtbVar = new qtb(this, context);
        this.F = qtbVar;
        qtbVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        nuc nucVar = new nuc(this, context);
        this.e = nucVar;
        nucVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final zuc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                zuc zucVar = this.b;
                switch (b) {
                    case 0:
                        zucVar.P0();
                        return;
                    case 1:
                        zucVar.presentFragment(new nbc(6, null));
                        return;
                    case 2:
                        zucVar.B0();
                        return;
                    case 3:
                        zucVar.C0();
                        return;
                    default:
                        zucVar.D0();
                        return;
                }
            }
        });
        this.a.E2.b.add(this.x);
        luc lucVar2 = new luc(this, context, (byte) 1);
        this.f = lucVar2;
        lucVar2.setImportantForAccessibility(2);
        ouc oucVar = new ouc(this, context);
        this.n = oucVar;
        oucVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, rwe.c(-2.0f, -1));
        bf6Var.addView(this.n, rwe.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(jfc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        lsb lsbVar = new lsb((byte) 24, context, this);
        this.H0 = lsbVar;
        lsbVar.setOrientation(0);
        this.H0.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(12.0f));
        d51 d51Var = new d51(this.resourceProvider, context, true);
        d51Var.setRoundRadius(24);
        this.J0 = d51Var;
        d51Var.setText(xd6.M0(2131742847, null));
        this.H0.addView(this.J0, rwe.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) {
            public final zuc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                zuc zucVar = this.b;
                switch (b) {
                    case 0:
                        zucVar.P0();
                        return;
                    case 1:
                        zucVar.presentFragment(new nbc(6, null));
                        return;
                    case 2:
                        zucVar.B0();
                        return;
                    case 3:
                        zucVar.C0();
                        return;
                    default:
                        zucVar.D0();
                        return;
                }
            }
        });
        d51 d51Var2 = new d51(this.resourceProvider, context, true);
        d51Var2.setRoundRadius(24);
        this.K0 = d51Var2;
        d51Var2.setText(xd6.M0(2131742645, null));
        this.K0.setEnabled(c.D(this.currentAccount).e());
        this.K0.setOnClickListener(new View.OnClickListener(this) {
            public final zuc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                zuc zucVar = this.b;
                switch (b) {
                    case 0:
                        zucVar.P0();
                        return;
                    case 1:
                        zucVar.presentFragment(new nbc(6, null));
                        return;
                    case 2:
                        zucVar.B0();
                        return;
                    case 3:
                        zucVar.C0();
                        return;
                    default:
                        zucVar.D0();
                        return;
                }
            }
        });
        this.H0.addView(this.K0, rwe.m(1.0f, 0, 48, 4, 0, 0));
        c1(this.e.getStickerStyle());
        this.L0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        dxc dxcVar2 = new dxc(this, this.e, new gbb(this, bf6Var, false, (byte) 7), null);
        this.p0 = dxcVar2;
        bf6Var.addView(dxcVar2, rwe.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new wtc(this, context, (byte) 0);
        kr1 kr1Var = new kr1(this, context, this.resourceProvider, (byte) 10);
        this.x0 = kr1Var;
        kr1Var.setAllowDisallowInterceptTouch(false);
        this.x0.setAdapter(new bn0((byte) 11, context, this));
        this.glassEngine.c(this.x0);
        tmc l = this.x0.l(-2, true);
        this.m0 = l;
        l.h(i, xrb.G6, i, i3, i2);
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        ol0 l2 = cyd.l(this.resourceProvider);
        tmc tmcVar = this.m0;
        jl0 c = baseSimpleGlass.c.c(tmcVar, null, false);
        c.q(l2);
        c.s(hl.M(20.0f));
        tmcVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(hl.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        sxc sxcVar = new sxc(context, this.m0, this.resourceProvider, new ktc(this, (byte) 0), new ktc(this, (byte) 1), new ktc(this, (byte) 2));
        this.o0 = sxcVar;
        sxcVar.setClipChildren(false);
        sxc sxcVar2 = this.o0;
        jl0 c2 = baseSimpleGlass.c.c(sxcVar2, null, false);
        c2.q(l2);
        c2.s(hl.M(20.0f));
        sxcVar2.y = c2;
        sxcVar2.invalidate();
        this.n0.addView(this.o0, rwe.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        i1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        dxc dxcVar3 = this.p0;
        if (dxcVar3 != null) {
            childCount = viewGroup.indexOfChild(dxcVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, rwe.e(-1, 40, 48));
        Q0(this.l0);
        p45 p45Var2 = this.M0;
        if (p45Var2 != null) {
            this.p0.a0(p45Var2);
        }
        this.a.j(new c8b(this, (byte) 10));
        jdc jdcVar = this.a.g3;
        jdcVar.r = false;
        jdcVar.O(false);
        vuc vucVar2 = new vuc(this);
        this.y0 = vucVar2;
        vucVar2.b(this.a);
        Y0();
        this.L0.i();
        this.simpleActionBar.post(new gtc(this, (byte) 15));
        this.a.post(new gtc(this, (byte) 16));
        return this.fragmentView;
    }

    public final void d1() {
        wa waVar = this.a;
        if (waVar != null && this.e != null) {
            float b = waVar.E2.b(1);
            float min = Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f));
            this.e.setAdditionalTilt(Math.max(0.0f, (this.F0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.F0))) * 90.0f) - 10.0f)) + min);
            this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.F0, 0.33000001311302185d)));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        jdc jdcVar;
        if (i2 == this.currentAccount) {
            if (i == lq7.c4 && this.B0 != null) {
                Y0();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == lq7.z3) {
                l1();
            } else if (i == lq7.e4) {
                j1();
            } else if (i == lq7.q0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        wa waVar2 = this.a;
                        if (waVar2 != null && (jdcVar = waVar2.g3) != null) {
                            jdcVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new ic((byte) 0), new b8b(this, (byte) 11));
            } else if (i == lq7.d4 && objArr.length > 0) {
                Object obj2 = objArr[0];
                b bVar = this.L0;
                if (obj2 == bVar && (waVar = this.a) != null && waVar.g3 != null) {
                    if (bVar.b.isEmpty()) {
                        b bVar2 = this.L0;
                        if (!bVar2.i) {
                            bVar2.i();
                        }
                    }
                    e1(true);
                }
            }
        }
    }

    public final void e1(boolean z) {
        boolean S0 = S0();
        wa waVar = this.a;
        odc[] odcVarArr = this.z0;
        if (waVar != null && this.w0 != S0) {
            this.w0 = S0;
            waVar.F0();
            for (odc odcVar : odcVarArr) {
                if (odcVar != null) {
                    odcVar.F0();
                }
            }
            this.a.g3.O(false);
            this.a.f3.g1(0, 0);
            this.a.post(new gtc(this, (byte) 16));
        }
        if (!S0) {
            for (odc odcVar2 : odcVarArr) {
                if (odcVar2 != null) {
                    f1(odcVar2, z);
                }
            }
            wtc wtcVar = this.t0;
            if (wtcVar != null) {
                wtcVar.post(new gtc(this, (byte) 8));
                this.t0.post(new gtc(this, (byte) 9));
            }
        }
    }

    public final void g1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        odc odcVar = this.z0[i];
        if (odcVar != null) {
            wa waVar = this.a;
            if (waVar != null) {
                i2 = waVar.getPaddingTop();
            } else {
                i2 = 0;
            }
            int i6 = i2 + this.u0;
            if (i == 1) {
                i3 = hl.M(4.0f);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            wa waVar2 = this.a;
            if (waVar2 != null) {
                i4 = waVar2.getPaddingBottom();
            } else {
                i4 = 0;
            }
            if (i == 1) {
                i5 = hl.M(12.0f);
            } else {
                i5 = 0;
            }
            int i8 = i4 + i5;
            if (odcVar.getPaddingTop() != i7 || odcVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = odcVar.canScrollVertically(-1);
                if (i == 1) {
                    odcVar.setPadding(hl.M(9.0f), i7, hl.M(9.0f), i8);
                } else {
                    odcVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    odcVar.f3.g1(0, 0);
                }
            }
        }
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        float f;
        long j;
        v43 v43Var;
        hl.r(this.T0);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (this.R0 == f) {
            return;
        }
        this.R0 = f;
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        a1();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q0, f);
        this.S0 = ofFloat;
        if (z) {
            j = 260;
        } else {
            j = 120;
        }
        ofFloat.setDuration(j);
        ValueAnimator valueAnimator2 = this.S0;
        if (z) {
            v43Var = new v43(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            v43Var = new v43(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(v43Var);
        this.S0.addUpdateListener(new jtc(this, (byte) 1));
        this.S0.addListener(new mqb(this, (byte) 25));
        this.S0.start();
    }

    public final void h1() {
        View view;
        boolean z;
        int i;
        wtc wtcVar;
        if (this.n0 != null) {
            boolean u0 = u0();
            if (this.v0 != u0 && (wtcVar = this.t0) != null) {
                this.v0 = u0;
                wtcVar.invalidate();
            }
            if (s0()) {
                view = (View) this.t0.getParent();
            } else {
                view = null;
            }
            int i2 = 0;
            if (view != null && (this.r0 > 0.0f || this.s0 != null)) {
                z = true;
            } else {
                z = false;
            }
            FrameLayout frameLayout = this.n0;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout.setVisibility(i);
            View view2 = (View) this.a.getParent();
            cpa cpaVar = this.simpleActionBar;
            if (cpaVar != null) {
                i2 = cpaVar.getHeight();
            }
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + hl.M(2.0f);
                this.n0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + hl.M(2.0f);
                float M = (hl.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.r0;
                i2 = Math.max(i2, Math.round(((1.0f - f) * i2) + (M * f)));
            }
            l0(this.S);
            l0(this.H0);
            l0(this.i0);
            View view3 = this.P0;
            if (view3 != null && view3.getLayoutParams().height != i2) {
                this.P0.getLayoutParams().height = i2;
                this.P0.requestLayout();
            }
        }
    }

    public final void i0() {
        cpa cpaVar;
        if (this.F != null && (cpaVar = this.simpleActionBar) != null && (cpaVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.F.getParent() != this.simpleActionBar) {
                hl.C2(this.F);
                this.simpleActionBar.addView(this.F, rwe.c(56.0f, -1));
            }
            this.F.bringToFront();
            this.F.post(new gtc(this, (byte) 16));
        }
    }

    public final void i1() {
        sxc sxcVar = this.o0;
        if (sxcVar != null && this.x0 != null && sxcVar.x != 0.0f) {
            sxcVar.x = 0.0f;
            sxcVar.c.setVisibility(8);
            sxcVar.invalidate();
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j1() {
        wa waVar;
        jdc jdcVar;
        bzc bzcVar;
        h55 c = h55.c(this.currentAccount);
        boolean T0 = T0();
        if (T0 && (bzcVar = this.c0) != null) {
            bzcVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        l1();
        if (T0 != this.d0 && (waVar = this.a) != null && (jdcVar = waVar.g3) != null) {
            jdcVar.O(true);
        }
    }

    public final FrameLayout k0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(hl.M(16.0f), hl.M(14.0f), hl.M(16.0f), hl.M(14.0f));
        int i = xrb.i6;
        hf0 f0 = xrb.f0(getThemedColor(i), 2, -1);
        rsb M = vsb.M(i);
        trb resourceProvider = getResourceProvider();
        frameLayout.setBackground(f0);
        vsb.j(frameLayout, f0, null, M, resourceProvider);
        vsb.X(textView, xrb.G6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(19);
        frameLayout.addView(textView, rwe.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        vsb.s(imageView, xrb.z6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, rwe.e(-2, -2, 21));
        frameLayout.setOnClickListener(new ql3(runnable, (byte) 9));
        textView.setDuplicateParentStateEnabled(true);
        c3f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, rwe.o(-1, -2));
        return frameLayout;
    }

    public final void k1() {
        h55 c;
        TL_wallet.walletStakingInfo b;
        CharSequence V;
        gtc gtcVar = this.e0;
        hl.r(gtcVar);
        if (this.b0 != null && (b = (c = h55.c(this.currentAccount)).b()) != null && b.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            gn2 gn2Var = new gn2(2131231962, 0);
            gn2Var.d = false;
            spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
            spannableStringBuilder.setSpan(new kp4(xrb.Fi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int k = c.k();
            TextView textView = this.b0;
            if (k > 0) {
                V = xd6.V(null, null, 2131742580, spannableStringBuilder, h55.a(k));
            } else {
                V = xd6.V(null, null, 2131742579, spannableStringBuilder);
            }
            textView.setText(V);
            if (k > 0) {
                hl.e3(gtcVar, 1000L);
            }
        }
    }

    public final void l0(ViewGroup viewGroup) {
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

    public final void l1() {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        boolean z4;
        if (this.T == null) {
            return;
        }
        c D = c.D(this.currentAccount);
        boolean z5 = false;
        if (this.T.isAttachedToWindow() && this.T.isLaidOut()) {
            z = true;
        } else {
            z = false;
        }
        kuc kucVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = D.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(D.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        kucVar.j(frameLayout, z2, z);
        if (TextUtils.isEmpty(D.y())) {
            j = 0;
        } else {
            ArrayList arrayList = D.J;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t45 t45Var = (t45) obj;
                if (!t45Var.e) {
                    long j2 = t45Var.c;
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
            this.X.setText(p0(2131742704, j));
        }
        this.T.j(this.W, z3, z);
        long j3 = e1b.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.Z.setText(p0(2131742742, j3));
        }
        this.T.j(this.Y, z4, z);
        TL_wallet.walletStakingInfo b = h55.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            z5 = true;
        }
        k1();
        this.T.j(this.a0, z5, z);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        x29 x29Var = this.V0;
        if (x29Var != null) {
            if (z) {
                x29Var.e();
            }
            return false;
        }
        sxc sxcVar = this.o0;
        if (sxcVar != null && sxcVar.E) {
            if (z) {
                sxcVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        vuc vucVar = this.y0;
        if (vucVar != null) {
            vucVar.c();
        }
        wa waVar = this.a;
        if (waVar != null) {
            waVar.F0();
        }
        odc q0 = q0();
        if (q0 != null) {
            q0.F0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (bvc.k0.compareAndSet(false, true)) {
            bvc.l0.postRunnable(new zf1(context, (byte) 27));
        }
        getNotificationCenter().b(this, lq7.c4);
        getNotificationCenter().b(this, lq7.z3);
        getNotificationCenter().b(this, lq7.d4);
        getNotificationCenter().b(this, lq7.e4);
        getNotificationCenter().b(this, lq7.q0);
        c D = c.D(this.currentAccount);
        p45 B = D.B();
        this.M0 = B;
        gtc gtcVar = this.O0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(gtcVar)) {
            arrayList.add(gtcVar);
        }
        tl3 tl3Var = this.c1;
        if (tl3Var != null) {
            tl3Var.run();
        }
        int i = D.F;
        D.F = i + 1;
        HashSet hashSet = D.G;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            D.d0();
        }
        this.c1 = new tl3(D, i, (byte) 12);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new ic((byte) 0), new b8b(this, (byte) 11));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        x29 x29Var = this.V0;
        if (x29Var != null) {
            x29Var.g();
            hl.C2(this.V0);
            this.V0 = null;
        }
        hl.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        dxc dxcVar = this.p0;
        if (dxcVar != null) {
            dxcVar.p();
        }
        nuc nucVar = this.e;
        if (nucVar != null) {
            nucVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        p45 p45Var = this.M0;
        if (p45Var != null) {
            p45Var.d.remove(this.O0);
        }
        W0();
        vuc vucVar = this.y0;
        if (vucVar != null) {
            vucVar.b(null);
        }
        getNotificationCenter().n(this, lq7.c4);
        getNotificationCenter().n(this, lq7.z3);
        getNotificationCenter().n(this, lq7.d4);
        getNotificationCenter().n(this, lq7.e4);
        getNotificationCenter().n(this, lq7.q0);
        hl.r(this.e0);
        hl.C2(this.F);
        b bVar = this.L0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        tl3 tl3Var = this.c1;
        if (tl3Var != null) {
            tl3Var.run();
            this.c1 = null;
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.t0 != null) {
            g1(0);
            g1(1);
            this.t0.requestLayout();
        }
        v86 v86Var = this.f0;
        if (v86Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) v86Var.getLayoutParams();
            layoutParams.bottomMargin = hl.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        x29 x29Var = this.V0;
        if (x29Var != null) {
            x29Var.g();
            hl.C2(this.V0);
            this.V0 = null;
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                P0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = hl.T2(xd6.M0(2131746222, null));
            alertDialog$Builder.j(xd6.M0(2131747019, null), new htc(this));
            alertDialog$Builder.g(xd6.M0(2131751729, null), null);
            int i2 = xrb.L5;
            alertDialog$Builder.l(2131624119, 72, xrb.w0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null) {
            cpaVar.post(new gtc(this, (byte) 15));
        }
        c.D(this.currentAccount).M();
        if (this.M0 != null && c.D(this.currentAccount).P()) {
            this.M0.d();
        }
        Y0();
        if (this.a != null) {
            e1(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            if (this.B0 != null && this.C0 != null && this.e != null) {
                b1(this.F0);
            }
            nuc nucVar = this.e;
            if (nucVar != null && this.J0 != null && this.K0 != null) {
                c1(nucVar.getStickerStyle());
            }
            v86 v86Var = this.f0;
            if (v86Var != null) {
                v86Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            kuc kucVar = this.T;
            if (kucVar != null) {
                kucVar.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null && cpaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.P0 = view2;
            view2.setOutlineProvider(null);
            this.P0.setTranslationZ(hl.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.n0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.n0));
            }
            frameLayout.addView(this.P0, indexOfChild, rwe.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().a(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        cpa cpaVar2 = this.simpleActionBar;
        if (cpaVar2 != null) {
            cpaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(hl.M(20.0f));
        }
        getBaseSimpleGlass().o = new mr0(this, (byte) 12);
    }

    public final CharSequence p0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        gn2 gn2Var = new gn2(2131231962, 0);
        gn2Var.d = false;
        spannableStringBuilder.setSpan(gn2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new kp4(xrb.Fi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return xd6.V(null, null, i, spannableStringBuilder);
    }

    public final odc q0() {
        View currentView;
        if (s0()) {
            kr1 kr1Var = this.x0;
            if (kr1Var == null) {
                currentView = null;
            } else {
                currentView = kr1Var.getCurrentView();
            }
            if (currentView instanceof odc) {
                return (odc) currentView;
            }
        }
        return null;
    }

    public final boolean s0() {
        wtc wtcVar;
        if (!this.w0 && (wtcVar = this.t0) != null && wtcVar.isAttachedToWindow()) {
            ViewParent parent = this.t0.getParent();
            wa waVar = this.a;
            if (parent == waVar.f3.m(waVar.g3.E.size() - 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean t0() {
        View m;
        wa waVar = this.a;
        if (waVar != null && (m = waVar.f3.m(this.h)) != null && this.G0 < 0.5f && m.getBottom() > this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final boolean u0() {
        wtc wtcVar = this.t0;
        if (wtcVar != null && this.a != null && (wtcVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void x0(Context context, kpa kpaVar, View view) {
        boolean z;
        c D = c.D(this.currentAccount);
        final jw5 L = jw5.L(this, view);
        L.d0(0.0f, -hl.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        jw5 M = L.M();
        M.b(2131231246, xd6.M0(2131742835, null), new xn1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        mtc mtcVar = new mtc(this, linearLayout, D, L, (byte) 0);
        M.r(scrollView, rwe.o(-1, 350));
        L.b(2131232843, xd6.M0(2131742791, null), new twb(mtcVar, L, M, (byte) 23), false);
        a8 B = L.B();
        d53 d53Var = D.h;
        String i = d53Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131748525, null));
            spannableStringBuilder.setSpan(new gd6(hl.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (d53Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final mtc mtcVar2 = new mtc(D, new boolean[]{z}, B, mtcVar);
        this.Y0.add(mtcVar2);
        mtcVar.run();
        L.b(2131232861, xd6.M0(2131747376, null), new Runnable(this) {
            public final zuc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                jw5 jw5Var = L;
                zuc zucVar = this.b;
                zucVar.getClass();
                switch (b) {
                    case 0:
                        jw5Var.v();
                        zucVar.presentFragment(PasscodeActivity.m0());
                        return;
                    case 1:
                        jw5Var.v();
                        zucVar.presentFragment(new nxc());
                        return;
                    case 2:
                        jw5Var.v();
                        zucVar.presentFragment(new ldc());
                        return;
                    default:
                        jw5Var.v();
                        zuc.M0(zucVar.getParentActivity(), zucVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232854, xd6.M0(2131742722, null), new Runnable(this) {
            public final zuc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                jw5 jw5Var = L;
                zuc zucVar = this.b;
                zucVar.getClass();
                switch (b) {
                    case 0:
                        jw5Var.v();
                        zucVar.presentFragment(PasscodeActivity.m0());
                        return;
                    case 1:
                        jw5Var.v();
                        zucVar.presentFragment(new nxc());
                        return;
                    case 2:
                        jw5Var.v();
                        zucVar.presentFragment(new ldc());
                        return;
                    default:
                        jw5Var.v();
                        zuc.M0(zucVar.getParentActivity(), zucVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232834, xd6.M0(2131742799, null), new Runnable(this) {
            public final zuc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                jw5 jw5Var = L;
                zuc zucVar = this.b;
                zucVar.getClass();
                switch (b) {
                    case 0:
                        jw5Var.v();
                        zucVar.presentFragment(PasscodeActivity.m0());
                        return;
                    case 1:
                        jw5Var.v();
                        zucVar.presentFragment(new nxc());
                        return;
                    case 2:
                        jw5Var.v();
                        zucVar.presentFragment(new ldc());
                        return;
                    default:
                        jw5Var.v();
                        zuc.M0(zucVar.getParentActivity(), zucVar.getResourceProvider());
                        return;
                }
            }
        }, !D.g.d.isEmpty());
        L.k();
        L.b(2131232847, xd6.M0(2131742510, null), new Runnable(this) {
            public final zuc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                jw5 jw5Var = L;
                zuc zucVar = this.b;
                zucVar.getClass();
                switch (b) {
                    case 0:
                        jw5Var.v();
                        zucVar.presentFragment(PasscodeActivity.m0());
                        return;
                    case 1:
                        jw5Var.v();
                        zucVar.presentFragment(new nxc());
                        return;
                    case 2:
                        jw5Var.v();
                        zucVar.presentFragment(new ldc());
                        return;
                    default:
                        jw5Var.v();
                        zuc.M0(zucVar.getParentActivity(), zucVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        mpa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(hl.M(20.0f));
            ViewGroup viewGroup = L.F;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                cpa cpaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                mpa menuOverlay = cpaVar.getMenuOverlay();
                if (menuOverlay != null && kpaVar.getParent() == cpaVar.d) {
                    menuOverlay.e(cpaVar, kpaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new cx0(simpleMenuOverlay, (byte) 3);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final zuc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            mtc mtcVar3 = mtcVar2;
                            zuc zucVar = this.b;
                            switch (b) {
                                case 0:
                                    zucVar.Y0.remove(mtcVar3);
                                    return;
                                default:
                                    zucVar.Y0.remove(mtcVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final zuc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                mtc mtcVar3 = mtcVar2;
                zuc zucVar = this.b;
                switch (b) {
                    case 0:
                        zucVar.Y0.remove(mtcVar3);
                        return;
                    default:
                        zucVar.Y0.remove(mtcVar3);
                        return;
                }
            }
        };
        L.c0();
    }

    public final void y0() {
        n01.u(getParentActivity(), c.D(this.currentAccount).j);
    }

    public final void z0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo b = h55.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            wallettransaction = new TL_wallet.walletTransaction();
            TL_wallet.walletTransactionPeerStaking wallettransactionpeerstaking = new TL_wallet.walletTransactionPeerStaking();
            wallettransactionpeerstaking.action = new TL_wallet.walletStakingActionWithdraw();
            wallettransaction.peer = wallettransactionpeerstaking;
            wallettransaction.incoming = true;
            wallettransaction.amount = b.pending_ton;
        } else {
            wallettransaction = null;
        }
        TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
        if (wallettransaction2 != null) {
            K0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }
}
