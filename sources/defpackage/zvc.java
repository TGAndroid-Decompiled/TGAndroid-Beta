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
public final class zvc extends nec implements gr7 {
    public static Typeface d1;
    public LinearLayout A0;
    public hn B0;
    public hn C0;
    public jwc D0;
    public View E;
    public qvc E0;
    public sub F;
    public float F0;
    public boolean G;
    public float G0;
    public ntb H0;
    public float I0;
    public o51 J0;
    public o51 K0;
    public b L0;
    public m55 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public wuc S;
    public ValueAnimator S0;
    public kvc T;
    public FrameLayout U;
    public oqa U0;
    public TextView V;
    public x39 V0;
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
    public b0d c0;
    public lm3 c1;
    public boolean d0;
    public nvc e;
    public lvc f;
    public t96 f0;
    public lvc g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public tnc m0;
    public ovc n;
    public FrameLayout n0;
    public tyc o0;
    public eyc p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public wuc t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public vr1 x0;
    public FrameLayout y;
    public vvc y0;
    public final woa w = new woa(this, (byte) 17);
    public final ou3 x = new ou3(this, (byte) 3);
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
    public final guc e0 = new guc(this, (byte) 5);
    public int k0 = 0;
    public String q0 = "";
    public final qec[] z0 = new qec[2];
    public final guc O0 = new guc(this, (byte) 6);
    public final guc T0 = new guc(this, (byte) 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    public static void K0(Context context, int i, TL_wallet.walletTransaction wallettransaction, khc khcVar, ihc ihcVar, byte[] bArr, kl1 kl1Var, vsb vsbVar) {
        TL_wallet.nftItem nftitem;
        String str;
        vo7[] vo7VarArr;
        View[] viewArr;
        ihc ihcVar2;
        LinearLayout j0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                tza tzaVar = new tza(context, i, 0L, vsbVar, null);
                tzaVar.Z2 = wallettransaction;
                nx7 c = nx7.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                tzaVar.W1.setStatusPill(str);
                tzaVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                tzaVar.show();
                return;
            }
        }
        boolean z = true;
        vo7[] vo7VarArr2 = new vo7[1];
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
        if (khcVar == null && kl1Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232747).getPadding(rect);
            viewArr = viewArr2;
            ?? zucVar = new zuc(context, vsbVar, arrayList, H, i, rect, viewArr);
            zucVar.setPosition(i2);
            vo7VarArr = vo7VarArr2;
            zucVar.setAdapter(new avc(arrayList, context, vsbVar, rect, i, vo7VarArr2));
            ihcVar2 = ihcVar;
            j0 = zucVar;
        } else {
            vo7VarArr = vo7VarArr2;
            viewArr = viewArr2;
            ihcVar2 = ihcVar;
            j0 = j0(context, i, wallettransaction, khcVar, ihcVar, bArr, kl1Var, vsbVar, vo7VarArr, false);
        }
        vo7[] vo7VarArr3 = vo7VarArr;
        bvc bvcVar = new bvc(context, j0, vsbVar, j0, viewArr, context);
        vo7VarArr3[0] = bvcVar;
        if ((j0 instanceof unc) && ihcVar2 != null) {
            bvcVar.n(new ooc(ihcVar2, wallettransaction, (byte) 15));
        }
        vo7 vo7Var = vo7VarArr3[0];
        if (khcVar == null) {
            z = false;
        }
        vo7Var.r0(z);
        vo7 vo7Var2 = vo7VarArr3[0];
        vo7Var2.R0 = false;
        vo7Var2.show();
    }

    public static void M0(Context context, vsb vsbVar) {
        yx0 h = jm9.h(1, vsbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = gl.M(16.0f);
        int i = zsb.h5;
        Drawable b0 = zsb.b0(M, zsb.v0(i, vsbVar));
        ttb M2 = xtb.M(i);
        frameLayout.setBackground(b0);
        xtb.j(frameLayout, b0, M2, null, vsbVar);
        frameLayout.setPadding(gl.M(36.0f), 0, gl.M(36.0f), gl.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, rxe.c(-2.0f, -1));
        linearLayout.addView(new fxc(160, context, false), rxe.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131742739, null));
        xtb.X(textView, zsb.j5, vsbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(gl.o1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = vo8.m(linearLayout, textView, rxe.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(ue6.M0(2131742738, null));
        int i2 = zsb.z6;
        xtb.X(m, i2, vsbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(gl.M(1.0f), 1.0f);
        linearLayout.addView(m, rxe.t(-1, -2, 1, 0, 0, 0, 24));
        svc svcVar = new svc(context, vsbVar);
        svcVar.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
        svcVar.a(2131232857, ue6.M0(2131742642, null), ue6.M0(2131742641, null));
        linearLayout.addView(svcVar, rxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        svc svcVar2 = new svc(context, vsbVar);
        svcVar2.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
        svcVar2.a(2131232855, ue6.M0(2131742710, null), ue6.M0(2131742709, null));
        linearLayout.addView(svcVar2, rxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        svc svcVar3 = new svc(context, vsbVar);
        svcVar3.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
        svcVar3.a(2131232859, ue6.M0(2131742825, null), ue6.M0(2131742824, null));
        linearLayout.addView(svcVar3, rxe.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        o51 i3 = ksb.i(24, vsbVar, context, true);
        i3.setText(ue6.M0(2131742743, null));
        linearLayout.addView(i3, rxe.t(-1, 48, 1, 0, 0, 0, 0));
        c4f.b(i3, 0.02f, 1.1f);
        t96 t96Var = new t96(context, null);
        xtb.X(t96Var, i2, vsbVar);
        t96Var.setTextSize(1, 13.0f);
        t96Var.setGravity(17);
        t96Var.setText(X0(ue6.M0(2131742570, null), zsb.Xc, vsbVar, new lg1(context, (byte) 26)));
        linearLayout.addView(t96Var, rxe.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.N = frameLayout;
        yx0[] yx0VarArr = {h};
        yx0VarArr[0].n0(true);
        yx0VarArr[0].G();
        i3.setOnClickListener(new g5(yx0VarArr, (byte) 9));
        yx0VarArr[0].show();
    }

    public static void N0(int i, vsb vsbVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            O0(context, i, y, true, null, vsbVar);
        }
    }

    public static void O0(Context context, final int i, String str, final boolean z, final ma8 ma8Var, final vsb vsbVar) {
        int i2;
        final yx0 yx0Var = new yx0(1, vsbVar, context, false);
        yx0Var.o0(-12207881);
        yx0Var.H(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new yvc());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, rxe.f(-2.0f, -1, 55, gl.M(12.0f), gl.M(30.0f), gl.M(12.0f), gl.M(12.0f) + gl.n));
        xvc xvcVar = new xvc(context, str);
        if (!z) {
            xvcVar.b.setText(ue6.M0(2131746219, null));
        }
        linearLayout.addView(xvcVar, rxe.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131742664, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(gl.M(1.0f), 1.0f);
        linearLayout.addView(textView, rxe.t(-1, -2, 1, 24, 0, 24, 20));
        final o51 o51Var = new o51(null, context, true);
        o51Var.setRoundRadius(24);
        o51Var.setColor(-1);
        o51Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new zn2(2131232835, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ue6.M0(2131742823, null));
        } else {
            zn2 zn2Var = new zn2(2131231963, 0);
            zn2Var.c(gl.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(zn2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ue6.M0(2131742640, null));
        }
        o51Var.setText(spannableStringBuilder);
        linearLayout.addView(o51Var, rxe.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            if (ma8Var != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            o51Var.setVisibility(i2);
        }
        View k = nf4.k(context, 2131231275);
        k.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        k.setContentDescription(ue6.M0(2131751998, null));
        c4f.a(k);
        frameLayout.addView(k, rxe.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        yx0Var.N = frameLayout;
        yx0Var.w = true;
        yx0Var.t0 = false;
        yx0Var.u0 = false;
        yx0Var.H(-12207881);
        k.setOnClickListener(new qg(yx0Var, (byte) 7));
        xvcVar.f = new uv2(str, (byte) 8);
        yx0Var.show();
        yx0Var.t0(-12207881);
        gl.p3(yx0Var, -12207881, false, null);
        gl.j3(yx0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && yx0Var.getWindow() != null) {
            yx0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        o51Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z2 = z;
                yx0 yx0Var2 = yx0Var;
                if (!z2) {
                    yx0Var2.dismiss();
                    ma8Var.run();
                    return;
                }
                o51 o51Var2 = o51Var;
                if (o51Var2.R) {
                    return;
                }
                o51Var2.setLoading(true);
                ouc oucVar = new ouc(o51Var2, yx0Var2, vsbVar, (byte) 0);
                int i3 = i;
                c D = c.D(i3);
                D.D0(new ruc(i3, oucVar, D, (byte) 0));
            }
        });
    }

    public static SpannableStringBuilder X0(String str, int i, vsb vsbVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new vg1(i, vsbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void f1(qec qecVar, boolean z) {
        boolean canScrollVertically = qecVar.canScrollVertically(-1);
        qecVar.g3.O(z);
        qecVar.c0();
        if (!canScrollVertically) {
            qecVar.f3.g1(0, 0);
        }
    }

    public static android.widget.LinearLayout j0(final android.content.Context r41, int r42, org.telegram.tgnet.tl.TL_wallet.walletTransaction r43, defpackage.khc r44, defpackage.ihc r45, byte[] r46, defpackage.kl1 r47, defpackage.vsb r48, defpackage.vo7[] r49, boolean r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zvc.j0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, khc, ihc, byte[], kl1, vsb, vo7[], boolean):android.widget.LinearLayout");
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
            return ue6.M0(2131742537, null);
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

    public static SpannableStringBuilder o0(int i, long j, vsb vsbVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        zn2 zn2Var = new zn2(2131232846, 2);
        zn2Var.d = false;
        zn2Var.c(gl.M(16.0f));
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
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
            spannableStringBuilder.setSpan(new gq4(zsb.z6, vsbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface r0(Context context) {
        Typeface typeface = d1;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                fk.e();
                Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                d1 = build;
                return build;
            }
            Typeface o1 = gl.o1("fonts/rmono.ttf");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zvc.A0():void");
    }

    public final void B0() {
        N0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void C0() {
        N0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void D0() {
        c D = c.D(this.currentAccount);
        o51 o51Var = this.K0;
        if (o51Var.R) {
            return;
        }
        o51Var.setLoading(true);
        D.D0(new pa1((Object) D, (Object) new vv9(this, D, (byte) 21), false, false, (byte) 3));
    }

    public final void E0(String str, c cVar, hx5 hx5Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        String str2;
        float f;
        if (currencyrate == null) {
            return;
        }
        a8 a8Var = new a8(2, this.resourceProvider, getParentActivity(), false, false);
        a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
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
        textView.setPadding(0, 0, gl.M(f), 0);
        a8Var.setChecked(equals);
        a8Var.setOnClickListener(new zy4(cVar, currencyrate, hx5Var, (byte) 27));
        linearLayout.addView(a8Var, rxe.o(200, -2));
    }

    public final void F0(LinearLayout linearLayout, c cVar, hx5 hx5Var) {
        TL_wallet.currencyRate currencyrate;
        zvc zvcVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                rm4 rm4Var = new rm4(getParentActivity(), getResourceProvider());
                rm4Var.setIsSingleCell(true);
                rm4Var.setViewType(31);
                linearLayout2.addView(rm4Var, rxe.o(200, -2));
            }
            return;
        }
        y53 y53Var = cVar2.h;
        y53Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = y53Var.f();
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
            currencyrate2 = y53.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(y53Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    y53.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            y53.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
            y53.a(linkedHashSet, fg7.s1(y53Var.a).l4.Z.f);
            y53.c(linkedHashSet, ue6.D0().y);
            y53.c(linkedHashSet, ue6.D0().z);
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
                E0(g, cVar2, hx5Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            zvcVar = this;
            linearLayout2.addView(new j8(getParentActivity(), zvcVar.resourceProvider), rxe.o(-1, 8));
        } else {
            zvcVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                zvcVar.E0(g, cVar, hx5Var, linearLayout2, currencyrate8);
            }
            i5++;
            zvcVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void G0(String str) {
        Uri m1 = m1(str);
        String n1 = n1(m1);
        if (n1 != null) {
            int i = this.currentAccount;
            fg7.s1(i).a2().a(n1, null, new uq0(i, new kuc(this, (byte) 4), (byte) 6));
        } else if ((getParentActivity() instanceof LaunchActivity) && new i96((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(m1)) {
        } else {
            gl.d3(new guc(this, (byte) 17));
        }
    }

    public final void H0() {
        b bVar;
        qec qecVar = this.z0[0];
        if (qecVar != null && qecVar.H && (bVar = this.L0) != null && !bVar.l && !bVar.i && qecVar.f3.M0() >= qecVar.g3.E.size() - 3) {
            this.L0.i();
        }
    }

    public final CharSequence I0(int i) {
        hn hnVar;
        float f;
        CharSequence[] charSequenceArr = this.X0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                hnVar = this.B0;
                f = 100.0f;
            } else {
                hnVar = this.C0;
                f = 50.0f;
            }
            de6 de6Var = new de6(gl.M(f), hnVar);
            de6Var.a(zsb.p1(0.45f, -1), zsb.p1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(de6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void J0(boolean z) {
        if (e65.c(this.currentAccount).f()) {
            et2.u(null, 2131742577, p31.b0(this), 2131624012, 36);
        } else {
            presentFragment(new a0d(z));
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
            tza tzaVar = new tza(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            tzaVar.W2 = nftitem;
            if (this.p0 != null) {
                tzaVar.X2 = new ivc(this, tL_starGiftUnique, nftitem);
                tzaVar.Y2 = new jvc(this, nftitem);
            }
            tzaVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(tzaVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        vsb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i6 = zsb.a7;
            int v0 = zsb.v0(i6, resourceProvider);
            int i7 = zsb.G6;
            zsb.v0(i7, resourceProvider);
            yx0 yx0Var = new yx0(1, resourceProvider, (Context) parentActivity, false);
            yx0Var.a0 = i6;
            yx0Var.o0(v0);
            yx0Var.H(v0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(gl.M(12.0f), gl.M(28.0f), gl.M(12.0f), gl.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            ne0 ne0Var = new ne0(parentActivity);
            ne0Var.setRoundRadius(gl.M(12.0f));
            ne0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232863).mutate();
            int i8 = zsb.z6;
            xtb.x(ne0Var, mutate, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
            iq5 c = sm2.c(nftitem, false);
            if (c != null) {
                ne0Var.n(c, "120_120", mutate, nftitem);
            } else {
                ne0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(ne0Var, rxe.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = ue6.M0(2131742819, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            nf4.x(textView, i7, resourceProvider, 1, 17.0f);
            int i9 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, rxe.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            xtb.X(textView2, i8, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, rxe.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, rxe.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i10 = 0;
            while (i10 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i9);
                int M = gl.M(16.0f);
                int i11 = zsb.d6;
                int v02 = zsb.v0(i11, resourceProvider);
                int i12 = zsb.i6;
                int v03 = zsb.v0(i12, resourceProvider);
                rf0 i0 = zsb.i0(M, M, M, M, v02, v03, v03);
                ttb M2 = xtb.M(i11);
                ttb M3 = xtb.M(i12);
                linearLayout3.setBackground(i0);
                xtb.j(linearLayout3, i0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i10 == 0) {
                    i2 = 2131742545;
                } else {
                    i2 = 2131742646;
                }
                String M0 = ue6.M0(i2, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i10 == 0) {
                    i3 = 2131232876;
                } else {
                    i3 = 2131232867;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i13 = zsb.G6;
                xtb.s(imageView, i13, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, rxe.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                nf4.x(textView3, i13, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, rxe.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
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
                linearLayout2.addView(linearLayout3, rxe.m(1.0f, 0, -1, i4, i5, 0));
                i10++;
                i9 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                hob hobVar = new hob(parentActivity, resourceProvider);
                int M4 = gl.M(10.0f);
                int i14 = zsb.d6;
                ShapeDrawable b0 = zsb.b0(M4, zsb.v0(i14, resourceProvider));
                ttb M5 = xtb.M(i14);
                hobVar.setBackground(b0);
                xtb.j(hobVar, b0, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i15 = 0;
                while (i15 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i15);
                    i15++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    hobVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(hobVar, rxe.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            o51 o51Var = new o51(resourceProvider, parentActivity, true);
            o51Var.setRoundRadius(24);
            o51Var.setText(ue6.M0(2131742705, null));
            linearLayout.addView(o51Var, rxe.o(-1, 48));
            yx0Var.N = scrollView;
            yx0Var.R0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new dnb(yx0Var, nftitem, (byte) 18));
            linearLayout2.getChildAt(1).setOnClickListener(new jxa(parentActivity, (byte) 24));
            o51Var.setOnClickListener(new jxa(yx0Var, (byte) 25));
            yx0Var.show();
            yx0Var.H(v0);
            gl.p3(yx0Var, v0, false, null);
        }
    }

    public final void P0() {
        if (getParentActivity() != null && this.V0 == null && this.U0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.V0 = x39.k(this, this.U0, new rb((byte) 14), new kuc(this, (byte) 3), new guc(this, (byte) 14));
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
                this.x0.l(false);
            }
            if (z2 && this.r0 != f) {
                this.n0.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r0, f);
                this.s0 = ofFloat;
                ofFloat.setDuration(250L);
                this.s0.setInterpolator(q53.h);
                this.s0.addUpdateListener(new juc(this, (byte) 0));
                this.s0.addListener(new t7(this, f, (byte) 8));
                this.s0.start();
            } else {
                R0(f);
                this.x0.l(false);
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
        int round = Math.round(gl.M(46.0f) * f);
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
        TL_wallet.walletStakingInfo b = e65.c(this.currentAccount).b();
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
            tyc tycVar = this.o0;
            if (tycVar != null) {
                tycVar.a();
            }
            if (this.R0 <= 0.0f && t0()) {
                int top = this.a.f3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.G0();
                if (top < 0) {
                    this.a.A0(0, top, q53.h);
                    return;
                }
                return;
            }
            this.a.G0();
            h0(true);
            guc gucVar = this.T0;
            gl.r(gucVar);
            if (j > 0) {
                gl.e3(gucVar, j + 260);
            }
        }
    }

    public final void V0() {
        this.N0 = false;
        tyc tycVar = this.o0;
        if (tycVar != null) {
            tycVar.b(false);
        }
        this.k0 = 0;
        vr1 vr1Var = this.x0;
        if (vr1Var != null) {
            vr1Var.setPosition(0);
        }
    }

    public final void W0() {
        this.s = false;
        va vaVar = this.a;
        if (vaVar != null) {
            vaVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        nvc nvcVar = this.e;
        if (nvcVar != null) {
            nvcVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final void Y(ArrayList arrayList, lec lecVar) {
        boolean z;
        c D = c.D(this.currentAccount);
        l1();
        arrayList.add(cdc.m(this.S));
        this.h = arrayList.size();
        lvc lvcVar = this.f;
        cdc cdcVar = new cdc(-4);
        cdcVar.c = lvcVar;
        cdcVar.A = -1;
        cdcVar.e = true;
        arrayList.add(cdcVar);
        arrayList.add(cdc.m(this.H0));
        if (this.c0 != null && T0()) {
            z = true;
        } else {
            z = false;
        }
        this.d0 = z;
        if (z) {
            e65 c = e65.c(this.currentAccount);
            this.c0.a(c.b(), D.A(), c.f());
            arrayList.add(cdc.m(this.c0));
        }
        boolean S0 = S0();
        this.w0 = S0;
        if (S0) {
            String M0 = ue6.M0(2131742642, null);
            String M02 = ue6.M0(2131742641, null);
            int i = rvc.b;
            cdc K = cdc.K(rvc.class);
            K.k = 2131232857;
            K.m = M0;
            K.n = M02;
            arrayList.add(K);
            String M03 = ue6.M0(2131742710, null);
            String M04 = ue6.M0(2131742709, null);
            cdc K2 = cdc.K(rvc.class);
            K2.k = 2131232855;
            K2.m = M03;
            K2.n = M04;
            arrayList.add(K2);
            String M05 = ue6.M0(2131742825, null);
            String M06 = ue6.M0(2131742824, null);
            cdc K3 = cdc.K(rvc.class);
            K3.k = 2131232859;
            K3.m = M05;
            K3.n = M06;
            arrayList.add(K3);
            arrayList.add(cdc.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && D.A() > 500000000) {
                arrayList.add(cdc.k(this.i0));
            }
            wuc wucVar = this.t0;
            cdc cdcVar2 = new cdc(-3);
            cdcVar2.c = wucVar;
            cdcVar2.A = 0;
            cdcVar2.z = 1;
            arrayList.add(cdcVar2);
        }
        t96 t96Var = this.f0;
        if (t96Var != null) {
            this.h0 = false;
            t96Var.animate().cancel();
            this.f0.setAlpha(0.0f);
            this.f0.setVisibility(4);
        }
    }

    public final void Y0() {
        boolean z;
        c D = c.D(this.currentAccount);
        l1();
        o51 o51Var = this.K0;
        if (D.P() && D.e()) {
            z = true;
        } else {
            z = false;
        }
        o51Var.setEnabled(z);
        if (!D.P()) {
            this.B0.setText(I0(0));
            this.C0.setText(I0(1));
            return;
        }
        long A = D.A();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.Z0 == null) {
            this.Z0 = new SpannableString("G");
            nvc nvcVar = this.e;
            nvcVar.getClass();
            jwc jwcVar = new jwc(nvcVar);
            this.D0 = jwcVar;
            SpannableString spannableString = this.Z0;
            spannableString.setSpan(jwcVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.Z0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) lwc.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ue6.M0(2131749279, null));
        qvc qvcVar = this.E0;
        qvc qvcVar2 = qvcVar;
        if (qvcVar == null) {
            ?? characterStyle = new CharacterStyle();
            characterStyle.a = -9577217;
            this.E0 = characterStyle;
            qvcVar2 = characterStyle;
        }
        spannableStringBuilder.setSpan(qvcVar2, length, spannableStringBuilder.length(), 33);
        this.B0.setText(spannableStringBuilder);
        CharSequence q = c.D(this.currentAccount).q(A, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        hn hnVar = this.C0;
        if (isEmpty) {
            hnVar.setText(I0(1));
        } else {
            hnVar.setText(q);
        }
        b1(this.F0);
        e65.c(this.currentAccount).g(false);
        j1();
        m55 m55Var = this.M0;
        if (m55Var != null && !m55Var.h && !m55Var.i && m55Var.m == null) {
            m55Var.e();
        }
        String y = D.y();
        if (!TextUtils.isEmpty(y)) {
            this.e.setCardNumber(m0(y.toUpperCase()));
        }
    }

    @Override
    public final CharSequence Z() {
        return ue6.M0(2131742567, null);
    }

    public final void Z0() {
        float[] fArr;
        float[] fArr2;
        float f;
        Rect rect = this.H;
        if (!rect.isEmpty() && this.E.isAttachedToWindow()) {
            nvc nvcVar = this.e;
            sub subVar = this.F;
            Matrix matrix = this.I;
            if (nvcVar.g(subVar, matrix)) {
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
                sub subVar2 = this.F;
                int[] iArr = this.P;
                subVar2.getLocationInWindow(iArr);
                View view = this.E;
                int[] iArr2 = this.O;
                view.getLocationInWindow(iArr2);
                this.e.i(this.F0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float v = pp1.v(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = i4 << 1;
                    float S1 = gl.S1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.F0);
                    float[] fArr3 = this.N;
                    fArr3[i5] = S1;
                    int i6 = i5 + 1;
                    fArr3[i6] = gl.S1(fArr2[i6], (fArr[i6] * 0.7826087f) + v, this.F0);
                }
                Matrix matrix2 = this.K;
                boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
                Matrix matrix3 = this.J;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.F.invalidate();
                }
                nvc nvcVar2 = this.e;
                Matrix matrix4 = nvcVar2.c;
                Matrix matrix5 = nvcVar2.e;
                Matrix matrix6 = nvcVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!nvcVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        nvcVar2.n = true;
                        nvcVar2.O.invalidate();
                    }
                }
                float S12 = gl.S1(1.0f, 1.0952381f, this.F0);
                this.C0.setPivotX(0.0f);
                this.C0.setPivotY(0.0f);
                this.C0.setScaleX(S12);
                this.C0.setScaleY(S12);
            }
        }
    }

    @Override
    public final void a0(cdc cdcVar, View view) {
        m55 m55Var;
        Object obj = cdcVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            L0((TL_wallet.nftItem) obj);
        } else if (cdcVar.d == -10001 && (m55Var = this.M0) != null) {
            m55Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            K0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) cdcVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void a1() {
        sub subVar;
        float i;
        boolean z;
        float f;
        nvc nvcVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f2;
        float height;
        nvc nvcVar2;
        if (this.a != null && this.e != null && this.A0 != null && this.E != null && (subVar = this.F) != null && this.simpleActionBar != null) {
            subVar.bringToFront();
            View m = this.a.f3.m(this.h);
            va vaVar = this.a;
            if (m == null) {
                if (vaVar.f3.K0() > this.h) {
                    i = 1.0f;
                } else {
                    i = 0.0f;
                }
            } else {
                i = Utilities.i((vaVar.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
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
                f = Math.max(0.0f, (m.getHeight() / 2.0f) + gl.M(24.0f)) * this.F0;
            } else {
                f = 0.0f;
            }
            float S1 = gl.S1(1.0f, 0.8f, this.F0);
            this.e.setPivotX(nvcVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(S1);
            this.e.setScaleY(S1);
            this.e.setAlpha(1.0f - Utilities.l(gl.y1(i, 0.75f, 1.0f)));
            nvc nvcVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            nvcVar3.setVisibility(i2);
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
                float M = gl.M(4.0f) + this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]);
                float f5 = 1.0f - f3;
                if (z3) {
                    height = 0.0f;
                } else {
                    height = this.e.getHeight() * 0.35f;
                }
                float f6 = M - (f5 * height);
                if (z3) {
                    f6 = rw6.d(0.9f - f4, this.e.getHeight(), 2.0f, f6);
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
                        gl.r(this.T0);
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
                    width = gl.S1(width, width2, l);
                    f6 = gl.S1(f6, y, l);
                    f4 = gl.S1(f4, 1.0f, l);
                    f3 = gl.S1(f3, 1.0f, l);
                }
                this.e.setPivotX(nvcVar2.getWidth() * 0.5f);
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
                gl.C2(this.A0);
                this.G = z2;
                if (z2) {
                    this.F.addView(this.A0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                    this.A0.layout(0, 0, rect.width(), rect.height());
                    Z0();
                } else {
                    nvc nvcVar4 = this.e;
                    nvcVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = nvcVar4.N;
                    gl.C2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    iwc iwcVar = nvcVar4.P;
                    iwcVar.setScaleX(1.0f);
                    iwcVar.setScaleY(1.0f);
                    nvcVar4.F.addView(linearLayout2, nvcVar4.Q);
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
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f7) * (-gl.M(8.0f)));
            }
        }
    }

    @Override
    public final boolean b0(cdc cdcVar, View view) {
        eyc eycVar;
        if ((view instanceof sxc) && (eycVar = this.p0) != null) {
            eycVar.T((sxc) view);
            return true;
        }
        return false;
    }

    public final void b1(float f) {
        int themedColor = getThemedColor(zsb.G6);
        this.B0.setTextColor(gl.c2(f, -1, themedColor));
        hn hnVar = this.C0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = yn2.f(fArr[8], txc.p(-7868417, 0, fArr), txc.p(-7868417, 3, fArr));
        }
        hnVar.setTextColor(gl.c2(f, i, yn2.o(themedColor, 143)));
        jwc jwcVar = this.D0;
        if (jwcVar != null) {
            jwcVar.y = gl.c2(f, -1, getThemedColor(zsb.Fi));
        }
        qvc qvcVar = this.E0;
        if (qvcVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = yn2.f(fArr2[8], txc.p(-9577217, 0, fArr2), txc.p(-9577217, 3, fArr2));
            }
            qvcVar.a = yn2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    public final void c1(float[] fArr) {
        boolean z;
        float f;
        int n;
        if (this.J0 != null && this.K0 != null) {
            float f2 = txc.j(getThemedColor(zsb.a7))[0];
            if (f2 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int themedColor = getThemedColor(zsb.Fi);
            float f3 = 0.0f;
            if (fArr != null && fArr.length >= 18) {
                int[] iArr = new int[2];
                for (int i = 0; i < 2; i++) {
                    int i2 = i << 2;
                    float f4 = fArr[i2 + 10];
                    if (f4 < 0.0f) {
                        n = themedColor;
                    } else {
                        n = txc.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
                    }
                    iArr[i] = n;
                }
                themedColor = yn2.f(fArr[8], iArr[0], iArr[1]);
            }
            if (z) {
                f3 = f2 + 0.25f;
                f = 1.0f;
            } else {
                f = f2 - 0.2f;
            }
            float[] j = txc.j(themedColor);
            float f5 = j[0];
            int i3 = -16777216;
            if (f5 < f3 || f5 > f) {
                themedColor = (themedColor & (-16777216)) | (txc.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
            }
            if (themedColor != this.W0) {
                this.W0 = themedColor;
                if (yn2.h(themedColor) <= 0.550000011920929d) {
                    i3 = getThemedColor(zsb.Ji);
                }
                o51[] o51VarArr = {this.J0, this.K0};
                for (int i4 = 0; i4 < 2; i4++) {
                    o51 o51Var = o51VarArr[i4];
                    o51Var.setColor(themedColor);
                    o51Var.setTextColor(i3);
                }
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        eyc eycVar = this.p0;
        if ((eycVar == null || !eycVar.q0) && super.canBeginSlide()) {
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
        vvc vvcVar = this.y0;
        if (vvcVar != null) {
            vvcVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        qec[] qecVarArr = this.z0;
        qecVarArr[0] = null;
        qecVarArr[1] = null;
        m55 m55Var = this.M0;
        if (m55Var != null && !m55Var.a.isEmpty()) {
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
        eyc eycVar = this.p0;
        if (eycVar != null) {
            eycVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        yf6 yf6Var = new yf6(this, context);
        yf6Var.addView(createView, rxe.c(-1.0f, -1));
        this.fragmentView = yf6Var;
        xtb.h(zsb.a7, getResourceProvider(), yf6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        nqa F = this.simpleActionBar.F();
        oqa a = F.a(2, 2131232697);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final zvc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zvc zvcVar = this.b;
                switch (b) {
                    case 0:
                        zvcVar.P0();
                        return;
                    case 1:
                        zvcVar.presentFragment(new pcc(6, null));
                        return;
                    case 2:
                        zvcVar.B0();
                        return;
                    case 3:
                        zvcVar.C0();
                        return;
                    default:
                        zvcVar.D0();
                        return;
                }
            }
        });
        oqa a2 = F.a(1, 2131231250);
        a2.setOnClickListener(new zy4(this, context, a2, (byte) 26));
        wuc wucVar = new wuc(this, context, (byte) 1);
        this.S = wucVar;
        wucVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(4.0f));
        kvc kvcVar = new kvc(this, context);
        this.T = kvcVar;
        kvcVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new guc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(ue6.M0(2131742512, null));
        this.U = k0(this.V, new guc(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = k0(textView2, new guc(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = k0(textView3, new guc(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = k0(textView4, new guc(this, (byte) 2));
        this.c0 = new b0d(context, getResourceProvider(), new guc(this, (byte) 3), new guc(this, (byte) 4));
        this.S.addView(this.T, rxe.c(-2.0f, -1));
        t96 t96Var = new t96(context, null);
        this.f0 = t96Var;
        this.h0 = false;
        t96Var.setAlpha(0.0f);
        t96 t96Var2 = this.f0;
        int i = zsb.z6;
        xtb.X(t96Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(X0(ue6.M0(2131742570, null), zsb.Xc, this.resourceProvider, new lg1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, rxe.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        lvc lvcVar = new lvc(this, context, (byte) 0);
        this.g0 = lvcVar;
        lvcVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = zsb.d6;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = zsb.i6;
        rf0 Z = zsb.Z(themedColor, zsb.v(themedColor2, getThemedColor(i3)), 16, 16);
        ttb M = xtb.M(i2);
        ttb p = xtb.p(i2, i3);
        vsb resourceProvider = getResourceProvider();
        frameLayout.setBackground(Z);
        xtb.j(frameLayout, Z, M, p, resourceProvider);
        this.i0.addView(this.j0, rxe.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = gl.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232864);
        this.j0.addView(imageView, rxe.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        xtb.X(textView5, zsb.q7, this.resourceProvider);
        et2.q(16.0f, 1, 2131742667, textView5, null);
        this.j0.addView(textView5, rxe.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.j0.setOnClickListener(new View.OnClickListener(this) {
            public final zvc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zvc zvcVar = this.b;
                switch (b) {
                    case 0:
                        zvcVar.P0();
                        return;
                    case 1:
                        zvcVar.presentFragment(new pcc(6, null));
                        return;
                    case 2:
                        zvcVar.B0();
                        return;
                    case 3:
                        zvcVar.C0();
                        return;
                    default:
                        zvcVar.D0();
                        return;
                }
            }
        });
        c4f.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, rxe.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, rxe.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        sub subVar = new sub(this, context);
        this.F = subVar;
        subVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        nvc nvcVar = new nvc(this, context);
        this.e = nvcVar;
        nvcVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final zvc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                zvc zvcVar = this.b;
                switch (b) {
                    case 0:
                        zvcVar.P0();
                        return;
                    case 1:
                        zvcVar.presentFragment(new pcc(6, null));
                        return;
                    case 2:
                        zvcVar.B0();
                        return;
                    case 3:
                        zvcVar.C0();
                        return;
                    default:
                        zvcVar.D0();
                        return;
                }
            }
        });
        this.a.E2.b.add(this.x);
        lvc lvcVar2 = new lvc(this, context, (byte) 1);
        this.f = lvcVar2;
        lvcVar2.setImportantForAccessibility(2);
        ovc ovcVar = new ovc(this, context);
        this.n = ovcVar;
        ovcVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, rxe.c(-2.0f, -1));
        yf6Var.addView(this.n, rxe.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(lgc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        ntb ntbVar = new ntb((byte) 24, context, this);
        this.H0 = ntbVar;
        ntbVar.setOrientation(0);
        this.H0.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(12.0f));
        o51 o51Var = new o51(this.resourceProvider, context, true);
        o51Var.setRoundRadius(24);
        this.J0 = o51Var;
        o51Var.setText(ue6.M0(2131742847, null));
        this.H0.addView(this.J0, rxe.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) {
            public final zvc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                zvc zvcVar = this.b;
                switch (b) {
                    case 0:
                        zvcVar.P0();
                        return;
                    case 1:
                        zvcVar.presentFragment(new pcc(6, null));
                        return;
                    case 2:
                        zvcVar.B0();
                        return;
                    case 3:
                        zvcVar.C0();
                        return;
                    default:
                        zvcVar.D0();
                        return;
                }
            }
        });
        o51 o51Var2 = new o51(this.resourceProvider, context, true);
        o51Var2.setRoundRadius(24);
        this.K0 = o51Var2;
        o51Var2.setText(ue6.M0(2131742645, null));
        this.K0.setEnabled(c.D(this.currentAccount).e());
        this.K0.setOnClickListener(new View.OnClickListener(this) {
            public final zvc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                zvc zvcVar = this.b;
                switch (b) {
                    case 0:
                        zvcVar.P0();
                        return;
                    case 1:
                        zvcVar.presentFragment(new pcc(6, null));
                        return;
                    case 2:
                        zvcVar.B0();
                        return;
                    case 3:
                        zvcVar.C0();
                        return;
                    default:
                        zvcVar.D0();
                        return;
                }
            }
        });
        this.H0.addView(this.K0, rxe.m(1.0f, 0, 48, 4, 0, 0));
        c1(this.e.getStickerStyle());
        this.L0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        eyc eycVar2 = new eyc(this, this.e, new thb(this, yf6Var, (byte) 6), null);
        this.p0 = eycVar2;
        yf6Var.addView(eycVar2, rxe.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new wuc(this, context, (byte) 0);
        vr1 vr1Var = new vr1(this, context, this.resourceProvider, (byte) 10);
        this.x0 = vr1Var;
        vr1Var.setAllowDisallowInterceptTouch(false);
        this.x0.setAdapter(new mn0((byte) 11, context, this));
        this.glassEngine.c(this.x0);
        tnc k = this.x0.k(-2, true);
        this.m0 = k;
        k.h(i, zsb.G6, i, i3, i2);
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        zl0 l = ezd.l(this.resourceProvider);
        tnc tncVar = this.m0;
        ul0 c = baseSimpleGlass.c.c(tncVar, null, false);
        c.q(l);
        c.s(gl.M(20.0f));
        tncVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(gl.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        tyc tycVar = new tyc(context, this.m0, this.resourceProvider, new kuc(this, (byte) 0), new kuc(this, (byte) 1), new kuc(this, (byte) 2));
        this.o0 = tycVar;
        tycVar.setClipChildren(false);
        tyc tycVar2 = this.o0;
        ul0 c2 = baseSimpleGlass.c.c(tycVar2, null, false);
        c2.q(l);
        c2.s(gl.M(20.0f));
        tycVar2.y = c2;
        tycVar2.invalidate();
        this.n0.addView(this.o0, rxe.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        i1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        eyc eycVar3 = this.p0;
        if (eycVar3 != null) {
            childCount = viewGroup.indexOfChild(eycVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, rxe.e(-1, 40, 48));
        Q0(this.l0);
        m55 m55Var2 = this.M0;
        if (m55Var2 != null) {
            this.p0.a0(m55Var2);
        }
        this.a.j(new t5b(this, (byte) 11));
        lec lecVar = this.a.g3;
        lecVar.r = false;
        lecVar.O(false);
        vvc vvcVar2 = new vvc(this);
        this.y0 = vvcVar2;
        vvcVar2.b(this.a);
        Y0();
        this.L0.i();
        this.simpleActionBar.post(new guc(this, (byte) 15));
        this.a.post(new guc(this, (byte) 16));
        return this.fragmentView;
    }

    public final void d1() {
        va vaVar = this.a;
        if (vaVar != null && this.e != null) {
            float b = vaVar.E2.b(1);
            float min = Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f));
            this.e.setAdditionalTilt(Math.max(0.0f, (this.F0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.F0))) * 90.0f) - 10.0f)) + min);
            this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.F0, 0.33000001311302185d)));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        va vaVar;
        lec lecVar;
        if (i2 == this.currentAccount) {
            if (i == kr7.c4 && this.B0 != null) {
                Y0();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == kr7.z3) {
                l1();
            } else if (i == kr7.e4) {
                j1();
            } else if (i == kr7.q0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        va vaVar2 = this.a;
                        if (vaVar2 != null && (lecVar = vaVar2.g3) != null) {
                            lecVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new hc((byte) 0), new d9b(this, (byte) 11));
            } else if (i == kr7.d4 && objArr.length > 0) {
                Object obj2 = objArr[0];
                b bVar = this.L0;
                if (obj2 == bVar && (vaVar = this.a) != null && vaVar.g3 != null) {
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
        va vaVar = this.a;
        qec[] qecVarArr = this.z0;
        if (vaVar != null && this.w0 != S0) {
            this.w0 = S0;
            vaVar.G0();
            for (qec qecVar : qecVarArr) {
                if (qecVar != null) {
                    qecVar.G0();
                }
            }
            this.a.g3.O(false);
            this.a.f3.g1(0, 0);
            this.a.post(new guc(this, (byte) 16));
        }
        if (!S0) {
            for (qec qecVar2 : qecVarArr) {
                if (qecVar2 != null) {
                    f1(qecVar2, z);
                }
            }
            wuc wucVar = this.t0;
            if (wucVar != null) {
                wucVar.post(new guc(this, (byte) 8));
                this.t0.post(new guc(this, (byte) 9));
            }
        }
    }

    public final void g1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        qec qecVar = this.z0[i];
        if (qecVar != null) {
            va vaVar = this.a;
            if (vaVar != null) {
                i2 = vaVar.getPaddingTop();
            } else {
                i2 = 0;
            }
            int i6 = i2 + this.u0;
            if (i == 1) {
                i3 = gl.M(4.0f);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            va vaVar2 = this.a;
            if (vaVar2 != null) {
                i4 = vaVar2.getPaddingBottom();
            } else {
                i4 = 0;
            }
            if (i == 1) {
                i5 = gl.M(12.0f);
            } else {
                i5 = 0;
            }
            int i8 = i4 + i5;
            if (qecVar.getPaddingTop() != i7 || qecVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = qecVar.canScrollVertically(-1);
                if (i == 1) {
                    qecVar.setPadding(gl.M(9.0f), i7, gl.M(9.0f), i8);
                } else {
                    qecVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    qecVar.f3.g1(0, 0);
                }
            }
        }
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        float f;
        long j;
        q53 q53Var;
        gl.r(this.T0);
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
            q53Var = new q53(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            q53Var = new q53(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(q53Var);
        this.S0.addUpdateListener(new juc(this, (byte) 1));
        this.S0.addListener(new neb(this, (byte) 27));
        this.S0.start();
    }

    public final void h1() {
        View view;
        boolean z;
        int i;
        wuc wucVar;
        if (this.n0 != null) {
            boolean u0 = u0();
            if (this.v0 != u0 && (wucVar = this.t0) != null) {
                this.v0 = u0;
                wucVar.invalidate();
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
            hqa hqaVar = this.simpleActionBar;
            if (hqaVar != null) {
                i2 = hqaVar.getHeight();
            }
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + gl.M(2.0f);
                this.n0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + gl.M(2.0f);
                float M = (gl.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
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
        hqa hqaVar;
        if (this.F != null && (hqaVar = this.simpleActionBar) != null && (hqaVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.F.getParent() != this.simpleActionBar) {
                gl.C2(this.F);
                this.simpleActionBar.addView(this.F, rxe.c(56.0f, -1));
            }
            this.F.bringToFront();
            this.F.post(new guc(this, (byte) 16));
        }
    }

    public final void i1() {
        tyc tycVar = this.o0;
        if (tycVar != null && this.x0 != null && tycVar.x != 0.0f) {
            tycVar.x = 0.0f;
            tycVar.c.setVisibility(8);
            tycVar.invalidate();
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j1() {
        va vaVar;
        lec lecVar;
        b0d b0dVar;
        e65 c = e65.c(this.currentAccount);
        boolean T0 = T0();
        if (T0 && (b0dVar = this.c0) != null) {
            b0dVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        l1();
        if (T0 != this.d0 && (vaVar = this.a) != null && (lecVar = vaVar.g3) != null) {
            lecVar.O(true);
        }
    }

    public final FrameLayout k0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(gl.M(16.0f), gl.M(14.0f), gl.M(16.0f), gl.M(14.0f));
        int i = zsb.i6;
        rf0 f0 = zsb.f0(getThemedColor(i), 2, -1);
        ttb M = xtb.M(i);
        vsb resourceProvider = getResourceProvider();
        frameLayout.setBackground(f0);
        xtb.j(frameLayout, f0, null, M, resourceProvider);
        xtb.X(textView, zsb.G6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(19);
        frameLayout.addView(textView, rxe.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        xtb.s(imageView, zsb.z6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, rxe.e(-2, -2, 21));
        frameLayout.setOnClickListener(new im3(runnable, (byte) 9));
        textView.setDuplicateParentStateEnabled(true);
        c4f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, rxe.o(-1, -2));
        return frameLayout;
    }

    public final void k1() {
        e65 c;
        TL_wallet.walletStakingInfo b;
        CharSequence V;
        guc gucVar = this.e0;
        gl.r(gucVar);
        if (this.b0 != null && (b = (c = e65.c(this.currentAccount)).b()) != null && b.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            zn2 zn2Var = new zn2(2131231962, 0);
            zn2Var.d = false;
            spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
            spannableStringBuilder.setSpan(new gq4(zsb.Fi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int k = c.k();
            TextView textView = this.b0;
            if (k > 0) {
                V = ue6.V(null, null, 2131742580, spannableStringBuilder, e65.a(k));
            } else {
                V = ue6.V(null, null, 2131742579, spannableStringBuilder);
            }
            textView.setText(V);
            if (k > 0) {
                gl.e3(gucVar, 1000L);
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
        kvc kvcVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = D.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(D.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        kvcVar.j(frameLayout, z2, z);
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
                q55 q55Var = (q55) obj;
                if (!q55Var.e) {
                    long j2 = q55Var.c;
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
        long j3 = f2b.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.Z.setText(p0(2131742742, j3));
        }
        this.T.j(this.Y, z4, z);
        TL_wallet.walletStakingInfo b = e65.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            z5 = true;
        }
        k1();
        this.T.j(this.a0, z5, z);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        x39 x39Var = this.V0;
        if (x39Var != null) {
            if (z) {
                x39Var.e();
            }
            return false;
        }
        tyc tycVar = this.o0;
        if (tycVar != null && tycVar.E) {
            if (z) {
                tycVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        vvc vvcVar = this.y0;
        if (vvcVar != null) {
            vvcVar.c();
        }
        va vaVar = this.a;
        if (vaVar != null) {
            vaVar.G0();
        }
        qec q0 = q0();
        if (q0 != null) {
            q0.G0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (bwc.k0.compareAndSet(false, true)) {
            bwc.l0.postRunnable(new lg1(context, (byte) 27));
        }
        getNotificationCenter().b(this, kr7.c4);
        getNotificationCenter().b(this, kr7.z3);
        getNotificationCenter().b(this, kr7.d4);
        getNotificationCenter().b(this, kr7.e4);
        getNotificationCenter().b(this, kr7.q0);
        c D = c.D(this.currentAccount);
        m55 B = D.B();
        this.M0 = B;
        guc gucVar = this.O0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(gucVar)) {
            arrayList.add(gucVar);
        }
        lm3 lm3Var = this.c1;
        if (lm3Var != null) {
            lm3Var.run();
        }
        int i = D.F;
        D.F = i + 1;
        HashSet hashSet = D.G;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            D.d0();
        }
        this.c1 = new lm3(D, i, (byte) 12);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new hc((byte) 0), new d9b(this, (byte) 11));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        x39 x39Var = this.V0;
        if (x39Var != null) {
            x39Var.g();
            gl.C2(this.V0);
            this.V0 = null;
        }
        gl.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        eyc eycVar = this.p0;
        if (eycVar != null) {
            eycVar.p();
        }
        nvc nvcVar = this.e;
        if (nvcVar != null) {
            nvcVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        m55 m55Var = this.M0;
        if (m55Var != null) {
            m55Var.d.remove(this.O0);
        }
        W0();
        vvc vvcVar = this.y0;
        if (vvcVar != null) {
            vvcVar.b(null);
        }
        getNotificationCenter().n(this, kr7.c4);
        getNotificationCenter().n(this, kr7.z3);
        getNotificationCenter().n(this, kr7.d4);
        getNotificationCenter().n(this, kr7.e4);
        getNotificationCenter().n(this, kr7.q0);
        gl.r(this.e0);
        gl.C2(this.F);
        b bVar = this.L0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        lm3 lm3Var = this.c1;
        if (lm3Var != null) {
            lm3Var.run();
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
        t96 t96Var = this.f0;
        if (t96Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t96Var.getLayoutParams();
            layoutParams.bottomMargin = gl.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        x39 x39Var = this.V0;
        if (x39Var != null) {
            x39Var.g();
            gl.C2(this.V0);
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
            alertDialog$Builder.a.U = gl.T2(ue6.M0(2131746222, null));
            alertDialog$Builder.j(ue6.M0(2131747019, null), new huc(this));
            alertDialog$Builder.g(ue6.M0(2131751729, null), null);
            int i2 = zsb.L5;
            alertDialog$Builder.l(2131624119, 72, zsb.w0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        hqa hqaVar = this.simpleActionBar;
        if (hqaVar != null) {
            hqaVar.post(new guc(this, (byte) 15));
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
            nvc nvcVar = this.e;
            if (nvcVar != null && this.J0 != null && this.K0 != null) {
                c1(nvcVar.getStickerStyle());
            }
            t96 t96Var = this.f0;
            if (t96Var != null) {
                t96Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            kvc kvcVar = this.T;
            if (kvcVar != null) {
                kvcVar.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        hqa hqaVar = this.simpleActionBar;
        if (hqaVar != null && hqaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.P0 = view2;
            view2.setOutlineProvider(null);
            this.P0.setTranslationZ(gl.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.n0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.n0));
            }
            frameLayout.addView(this.P0, indexOfChild, rxe.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().b(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        hqa hqaVar2 = this.simpleActionBar;
        if (hqaVar2 != null) {
            hqaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(gl.M(20.0f));
        }
        getBaseSimpleGlass().o = new xr0(this, (byte) 12);
    }

    public final CharSequence p0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        zn2 zn2Var = new zn2(2131231962, 0);
        zn2Var.d = false;
        spannableStringBuilder.setSpan(zn2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new gq4(zsb.Fi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return ue6.V(null, null, i, spannableStringBuilder);
    }

    public final qec q0() {
        View currentView;
        if (s0()) {
            vr1 vr1Var = this.x0;
            if (vr1Var == null) {
                currentView = null;
            } else {
                currentView = vr1Var.getCurrentView();
            }
            if (currentView instanceof qec) {
                return (qec) currentView;
            }
        }
        return null;
    }

    public final boolean s0() {
        wuc wucVar;
        if (!this.w0 && (wucVar = this.t0) != null && wucVar.isAttachedToWindow()) {
            ViewParent parent = this.t0.getParent();
            va vaVar = this.a;
            if (parent == vaVar.f3.m(vaVar.g3.E.size() - 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean t0() {
        View m;
        va vaVar = this.a;
        if (vaVar != null && (m = vaVar.f3.m(this.h)) != null && this.G0 < 0.5f && m.getBottom() > this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final boolean u0() {
        wuc wucVar = this.t0;
        if (wucVar != null && this.a != null && (wucVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop()) {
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

    public final void x0(Context context, oqa oqaVar, View view) {
        boolean z;
        c D = c.D(this.currentAccount);
        final hx5 L = hx5.L(this, view);
        L.d0(0.0f, -gl.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        hx5 M = L.M();
        M.b(2131231246, ue6.M0(2131742835, null), new jo1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        muc mucVar = new muc(this, linearLayout, D, L, (byte) 0);
        M.r(scrollView, rxe.o(-1, 350));
        L.b(2131232843, ue6.M0(2131742791, null), new gyb(mucVar, L, M, (byte) 22), false);
        a8 B = L.B();
        y53 y53Var = D.h;
        String i = y53Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131748525, null));
            spannableStringBuilder.setSpan(new de6(gl.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (y53Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final muc mucVar2 = new muc(D, new boolean[]{z}, B, mucVar);
        this.Y0.add(mucVar2);
        mucVar.run();
        L.b(2131232861, ue6.M0(2131747376, null), new Runnable(this) {
            public final zvc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                hx5 hx5Var = L;
                zvc zvcVar = this.b;
                zvcVar.getClass();
                switch (b) {
                    case 0:
                        hx5Var.v();
                        zvcVar.presentFragment(PasscodeActivity.m0());
                        return;
                    case 1:
                        hx5Var.v();
                        zvcVar.presentFragment(new oyc());
                        return;
                    case 2:
                        hx5Var.v();
                        zvcVar.presentFragment(new nec());
                        return;
                    default:
                        hx5Var.v();
                        zvc.M0(zvcVar.getParentActivity(), zvcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232854, ue6.M0(2131742722, null), new Runnable(this) {
            public final zvc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                hx5 hx5Var = L;
                zvc zvcVar = this.b;
                zvcVar.getClass();
                switch (b) {
                    case 0:
                        hx5Var.v();
                        zvcVar.presentFragment(PasscodeActivity.m0());
                        return;
                    case 1:
                        hx5Var.v();
                        zvcVar.presentFragment(new oyc());
                        return;
                    case 2:
                        hx5Var.v();
                        zvcVar.presentFragment(new nec());
                        return;
                    default:
                        hx5Var.v();
                        zvc.M0(zvcVar.getParentActivity(), zvcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232834, ue6.M0(2131742799, null), new Runnable(this) {
            public final zvc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                hx5 hx5Var = L;
                zvc zvcVar = this.b;
                zvcVar.getClass();
                switch (b) {
                    case 0:
                        hx5Var.v();
                        zvcVar.presentFragment(PasscodeActivity.m0());
                        return;
                    case 1:
                        hx5Var.v();
                        zvcVar.presentFragment(new oyc());
                        return;
                    case 2:
                        hx5Var.v();
                        zvcVar.presentFragment(new nec());
                        return;
                    default:
                        hx5Var.v();
                        zvc.M0(zvcVar.getParentActivity(), zvcVar.getResourceProvider());
                        return;
                }
            }
        }, !D.g.d.isEmpty());
        L.k();
        L.b(2131232847, ue6.M0(2131742510, null), new Runnable(this) {
            public final zvc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                hx5 hx5Var = L;
                zvc zvcVar = this.b;
                zvcVar.getClass();
                switch (b) {
                    case 0:
                        hx5Var.v();
                        zvcVar.presentFragment(PasscodeActivity.m0());
                        return;
                    case 1:
                        hx5Var.v();
                        zvcVar.presentFragment(new oyc());
                        return;
                    case 2:
                        hx5Var.v();
                        zvcVar.presentFragment(new nec());
                        return;
                    default:
                        hx5Var.v();
                        zvc.M0(zvcVar.getParentActivity(), zvcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        qqa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(gl.M(20.0f));
            ViewGroup viewGroup = L.F;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                hqa hqaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                qqa menuOverlay = hqaVar.getMenuOverlay();
                if (menuOverlay != null && oqaVar.getParent() == hqaVar.d) {
                    menuOverlay.f(hqaVar, oqaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new nx0(simpleMenuOverlay, (byte) 3);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final zvc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            muc mucVar3 = mucVar2;
                            zvc zvcVar = this.b;
                            switch (b) {
                                case 0:
                                    zvcVar.Y0.remove(mucVar3);
                                    return;
                                default:
                                    zvcVar.Y0.remove(mucVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final zvc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                muc mucVar3 = mucVar2;
                zvc zvcVar = this.b;
                switch (b) {
                    case 0:
                        zvcVar.Y0.remove(mucVar3);
                        return;
                    default:
                        zvcVar.Y0.remove(mucVar3);
                        return;
                }
            }
        };
        L.c0();
    }

    public final void y0() {
        y01.u(getParentActivity(), c.D(this.currentAccount).j);
    }

    public final void z0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo b = e65.c(this.currentAccount).b();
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
