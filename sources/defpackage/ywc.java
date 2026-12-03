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
public final class ywc extends nfc implements as7 {
    public static Typeface d1;
    public LinearLayout A0;
    public vn B0;
    public vn C0;
    public jxc D0;
    public View E;
    public pwc E0;
    public pvb F;
    public float F0;
    public boolean G;
    public float G0;
    public kub H0;
    public float I0;
    public b61 J0;
    public b61 K0;
    public b L0;
    public i65 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public vvc S;
    public ValueAnimator S0;
    public jwc T;
    public FrameLayout U;
    public ira U0;
    public TextView V;
    public u49 V0;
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
    public a1d c0;
    public fn3 c1;
    public boolean d0;
    public mwc e;
    public kwc f;
    public oa6 f0;
    public kwc g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public voc m0;
    public nwc n;
    public FrameLayout n0;
    public tzc o0;
    public ezc p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public vvc t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public js1 x0;
    public FrameLayout y;
    public uwc y0;
    public final ppa w = new ppa(this, (byte) 17);
    public final jv3 x = new jv3(this, (byte) 3);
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
    public final gvc e0 = new gvc(this, (byte) 5);
    public int k0 = 0;
    public String q0 = "";
    public final qfc[] z0 = new qfc[2];
    public final gvc O0 = new gvc(this, (byte) 6);
    public final gvc T0 = new gvc(this, (byte) 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    public static void L0(Context context, int i, TL_wallet.walletTransaction wallettransaction, lic licVar, jic jicVar, byte[] bArr, yl1 yl1Var, stb stbVar) {
        TL_wallet.nftItem nftitem;
        String str;
        mp7[] mp7VarArr;
        View[] viewArr;
        jic jicVar2;
        LinearLayout k0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                q0b q0bVar = new q0b(context, i, 0L, stbVar, null);
                q0bVar.Z2 = wallettransaction;
                hy7 c = hy7.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                q0bVar.W1.setStatusPill(str);
                q0bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                q0bVar.show();
                return;
            }
        }
        boolean z = true;
        mp7[] mp7VarArr2 = new mp7[1];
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
        if (licVar == null && yl1Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232748).getPadding(rect);
            viewArr = viewArr2;
            ?? yvcVar = new yvc(context, stbVar, arrayList, H, i, rect, viewArr);
            yvcVar.setPosition(i2);
            mp7VarArr = mp7VarArr2;
            yvcVar.setAdapter(new zvc(arrayList, context, stbVar, rect, i, mp7VarArr2));
            jicVar2 = jicVar;
            k0 = yvcVar;
        } else {
            mp7VarArr = mp7VarArr2;
            viewArr = viewArr2;
            jicVar2 = jicVar;
            k0 = k0(context, i, wallettransaction, licVar, jicVar, bArr, yl1Var, stbVar, mp7VarArr, false);
        }
        mp7[] mp7VarArr3 = mp7VarArr;
        awc awcVar = new awc(context, k0, stbVar, k0, viewArr, context);
        mp7VarArr3[0] = awcVar;
        if ((k0 instanceof woc) && jicVar2 != null) {
            awcVar.n(new jmc(jicVar2, wallettransaction, (byte) 16));
        }
        mp7 mp7Var = mp7VarArr3[0];
        if (licVar == null) {
            z = false;
        }
        mp7Var.r0(z);
        mp7 mp7Var2 = mp7VarArr3[0];
        mp7Var2.R0 = false;
        mp7Var2.show();
    }

    public static void N0(Context context, stb stbVar) {
        ly0 g = ep9.g(1, stbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pl.M(16.0f);
        int i = wtb.h5;
        Drawable b0 = wtb.b0(M, wtb.v0(i, stbVar));
        qub M2 = uub.M(i);
        frameLayout.setBackground(b0);
        uub.j(frameLayout, b0, M2, null, stbVar);
        frameLayout.setPadding(pl.M(36.0f), 0, pl.M(36.0f), pl.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, sye.c(-2.0f, -1));
        linearLayout.addView(new fyc(160, context, false), sye.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(qf6.M0(2131742731, null));
        uub.X(textView, wtb.j5, stbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(pl.p1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = op8.m(linearLayout, textView, sye.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(qf6.M0(2131742730, null));
        int i2 = wtb.z6;
        uub.X(m, i2, stbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(pl.M(1.0f), 1.0f);
        linearLayout.addView(m, sye.t(-1, -2, 1, 0, 0, 0, 24));
        rwc rwcVar = new rwc(context, stbVar);
        rwcVar.setPadding(pl.M(0.0f), pl.M(8.0f), pl.M(0.0f), pl.M(8.0f));
        rwcVar.a(2131232858, qf6.M0(2131742634, null), qf6.M0(2131742633, null));
        linearLayout.addView(rwcVar, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        rwc rwcVar2 = new rwc(context, stbVar);
        rwcVar2.setPadding(pl.M(0.0f), pl.M(8.0f), pl.M(0.0f), pl.M(8.0f));
        rwcVar2.a(2131232856, qf6.M0(2131742702, null), qf6.M0(2131742701, null));
        linearLayout.addView(rwcVar2, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        rwc rwcVar3 = new rwc(context, stbVar);
        rwcVar3.setPadding(pl.M(0.0f), pl.M(8.0f), pl.M(0.0f), pl.M(8.0f));
        rwcVar3.a(2131232860, qf6.M0(2131742817, null), qf6.M0(2131742816, null));
        linearLayout.addView(rwcVar3, sye.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        b61 i3 = zzb.i(24, stbVar, context, true);
        i3.setText(qf6.M0(2131742735, null));
        linearLayout.addView(i3, sye.t(-1, 48, 1, 0, 0, 0, 0));
        d5f.b(i3, 0.02f, 1.1f);
        oa6 oa6Var = new oa6(context, null);
        uub.X(oa6Var, i2, stbVar);
        oa6Var.setTextSize(1, 13.0f);
        oa6Var.setGravity(17);
        oa6Var.setText(Y0(qf6.M0(2131742562, null), wtb.Xc, stbVar, new zg1(context, (byte) 26)));
        linearLayout.addView(oa6Var, sye.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        g.N = frameLayout;
        ly0[] ly0VarArr = {g};
        ly0VarArr[0].n0(true);
        ly0VarArr[0].F();
        i3.setOnClickListener(new g5(ly0VarArr, (byte) 9));
        ly0VarArr[0].show();
    }

    public static void O0(int i, stb stbVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            P0(context, i, y, true, null, stbVar);
        }
    }

    public static void P0(Context context, final int i, String str, final boolean z, final bb8 bb8Var, final stb stbVar) {
        int i2;
        final ly0 ly0Var = new ly0(1, stbVar, context, false);
        ly0Var.o0(-12207881);
        ly0Var.H(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new xwc());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, sye.f(-2.0f, -1, 55, pl.M(12.0f), pl.M(30.0f), pl.M(12.0f), pl.M(12.0f) + pl.n));
        wwc wwcVar = new wwc(context, str);
        if (!z) {
            wwcVar.b.setText(qf6.M0(2131746214, null));
        }
        linearLayout.addView(wwcVar, sye.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(qf6.M0(2131742656, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(pl.M(1.0f), 1.0f);
        linearLayout.addView(textView, sye.t(-1, -2, 1, 24, 0, 24, 20));
        final b61 b61Var = new b61(null, context, true);
        b61Var.setRoundRadius(24);
        b61Var.setColor(-1);
        b61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new no2(2131232836, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qf6.M0(2131742815, null));
        } else {
            no2 no2Var = new no2(2131231963, 0);
            no2Var.c(pl.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(no2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) qf6.M0(2131742632, null));
        }
        b61Var.setText(spannableStringBuilder);
        linearLayout.addView(b61Var, sye.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            if (bb8Var != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            b61Var.setVisibility(i2);
        }
        View k = en4.k(context, 2131231275);
        k.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
        k.setContentDescription(qf6.M0(2131751998, null));
        d5f.a(k);
        frameLayout.addView(k, sye.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        ly0Var.N = frameLayout;
        ly0Var.w = true;
        ly0Var.t0 = false;
        ly0Var.u0 = false;
        ly0Var.H(-12207881);
        k.setOnClickListener(new zg(ly0Var, (byte) 7));
        wwcVar.f = new ow2(str, (byte) 8);
        ly0Var.show();
        ly0Var.t0(-12207881);
        pl.q3(ly0Var, -12207881, false, null);
        pl.k3(ly0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && ly0Var.getWindow() != null) {
            ly0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        b61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z2 = z;
                ly0 ly0Var2 = ly0Var;
                if (!z2) {
                    ly0Var2.dismiss();
                    bb8Var.run();
                    return;
                }
                b61 b61Var2 = b61Var;
                if (b61Var2.R) {
                    return;
                }
                b61Var2.setLoading(true);
                ovc ovcVar = new ovc(b61Var2, ly0Var2, stbVar, (byte) 0);
                int i3 = i;
                c D = c.D(i3);
                D.D0(new jhc(i3, ovcVar, D));
            }
        });
    }

    public static SpannableStringBuilder Y0(String str, int i, stb stbVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new jh1(i, stbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void g1(qfc qfcVar, boolean z) {
        boolean canScrollVertically = qfcVar.canScrollVertically(-1);
        qfcVar.g3.O(z);
        qfcVar.c0();
        if (!canScrollVertically) {
            qfcVar.f3.g1(0, 0);
        }
    }

    public static android.widget.LinearLayout k0(final android.content.Context r36, int r37, org.telegram.tgnet.tl.TL_wallet.walletTransaction r38, defpackage.lic r39, defpackage.jic r40, byte[] r41, defpackage.yl1 r42, defpackage.stb r43, defpackage.mp7[] r44, boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ywc.k0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, lic, jic, byte[], yl1, stb, mp7[], boolean):android.widget.LinearLayout");
    }

    public static String n0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static Uri n1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (w0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static CharSequence o0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return qf6.M0(2131742529, null);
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

    public static String o1(Uri uri) {
        if (w0(uri.getHost())) {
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

    public static SpannableStringBuilder p0(int i, long j, stb stbVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        no2 no2Var = new no2(2131232847, 2);
        no2Var.d = false;
        no2Var.c(pl.M(16.0f));
        spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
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
            spannableStringBuilder.setSpan(new br4(wtb.z6, stbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface s0(Context context) {
        Typeface typeface = d1;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                ok.e();
                Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                d1 = build;
                return build;
            }
            Typeface p1 = pl.p1("fonts/rmono.ttf");
            d1 = p1;
            return p1;
        }
        return typeface;
    }

    public static boolean w0(String str) {
        if (str != null) {
            if ("t.me".equalsIgnoreCase(str) || "telegram.me".equalsIgnoreCase(str) || "telegram.dog".equalsIgnoreCase(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean x0(Uri uri) {
        String scheme = uri.getScheme();
        if (!"ton".equalsIgnoreCase(scheme) && !"tc".equalsIgnoreCase(scheme)) {
            if (("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && w0(uri.getHost())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && o1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    public final void A0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo b = a75.c(this.currentAccount).b();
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
            L0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ywc.B0():void");
    }

    public final void C0() {
        O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void D0() {
        O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void E0() {
        c D = c.D(this.currentAccount);
        b61 b61Var = this.K0;
        if (b61Var.R) {
            return;
        }
        b61Var.setLoading(true);
        D.D0(new cb1((Object) D, (Object) new pw9(this, D, (byte) 21), false, false, (byte) 3));
    }

    public final void F0(String str, c cVar, dy5 dy5Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        String str2;
        float f;
        if (currencyrate == null) {
            return;
        }
        a8 a8Var = new a8(2, this.resourceProvider, getParentActivity(), false, false);
        a8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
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
        textView.setPadding(0, 0, pl.M(f), 0);
        a8Var.setChecked(equals);
        a8Var.setOnClickListener(new vz4(cVar, currencyrate, dy5Var, (byte) 27));
        linearLayout.addView(a8Var, sye.o(200, -2));
    }

    public final void G0(LinearLayout linearLayout, c cVar, dy5 dy5Var) {
        TL_wallet.currencyRate currencyrate;
        ywc ywcVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                mn4 mn4Var = new mn4(getParentActivity(), getResourceProvider());
                mn4Var.setIsSingleCell(true);
                mn4Var.setViewType(31);
                linearLayout2.addView(mn4Var, sye.o(200, -2));
            }
            return;
        }
        s63 s63Var = cVar2.h;
        s63Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = s63Var.f();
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
            currencyrate2 = s63.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(s63Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    s63.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            s63.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
            s63.a(linkedHashSet, ah7.s1(s63Var.a).n4.a0.f);
            s63.c(linkedHashSet, qf6.D0().y);
            s63.c(linkedHashSet, qf6.D0().z);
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
                F0(g, cVar2, dy5Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            ywcVar = this;
            linearLayout2.addView(new j8(getParentActivity(), ywcVar.resourceProvider), sye.o(-1, 8));
        } else {
            ywcVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                ywcVar.F0(g, cVar, dy5Var, linearLayout2, currencyrate8);
            }
            i5++;
            ywcVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void H0(String str) {
        Uri n1 = n1(str);
        String o1 = o1(n1);
        if (o1 != null) {
            int i = this.currentAccount;
            ah7.s1(i).a2().a(o1, null, new hr0(i, new kvc(this, (byte) 4), (byte) 6));
        } else if ((getParentActivity() instanceof LaunchActivity) && new da6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(n1)) {
        } else {
            pl.e3(new gvc(this, (byte) 17));
        }
    }

    public final void I0() {
        b bVar;
        qfc qfcVar = this.z0[0];
        if (qfcVar != null && qfcVar.H && (bVar = this.L0) != null && !bVar.l && !bVar.i && qfcVar.f3.M0() >= qfcVar.g3.E.size() - 3) {
            this.L0.i();
        }
    }

    public final CharSequence J0(int i) {
        vn vnVar;
        float f;
        CharSequence[] charSequenceArr = this.X0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                vnVar = this.B0;
                f = 100.0f;
            } else {
                vnVar = this.C0;
                f = 50.0f;
            }
            ze6 ze6Var = new ze6(pl.M(f), vnVar);
            ze6Var.a(wtb.p1(0.45f, -1), wtb.p1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(ze6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void K0(boolean z) {
        if (a75.c(this.currentAccount).f()) {
            zt2.v(null, 2131742569, c41.b0(this), 2131624012, 36);
        } else {
            presentFragment(new z0d(z));
        }
    }

    public final void M0(TL_wallet.nftItem nftitem) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        TL_stars.StarGift starGift = nftitem.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            q0b q0bVar = new q0b(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            q0bVar.W2 = nftitem;
            if (this.p0 != null) {
                q0bVar.X2 = new hwc(this, tL_starGiftUnique, nftitem);
                q0bVar.Y2 = new iwc(this, nftitem);
            }
            q0bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(q0bVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        stb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i6 = wtb.a7;
            int v0 = wtb.v0(i6, resourceProvider);
            int i7 = wtb.G6;
            wtb.v0(i7, resourceProvider);
            ly0 ly0Var = new ly0(1, resourceProvider, (Context) parentActivity, false);
            ly0Var.a0 = i6;
            ly0Var.o0(v0);
            ly0Var.H(v0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(pl.M(12.0f), pl.M(28.0f), pl.M(12.0f), pl.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            bf0 bf0Var = new bf0(parentActivity);
            bf0Var.setRoundRadius(pl.M(12.0f));
            bf0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232864).mutate();
            int i8 = wtb.z6;
            uub.x(bf0Var, mutate, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
            er5 c = hn2.c(nftitem, false);
            if (c != null) {
                bf0Var.n(c, "120_120", mutate, nftitem);
            } else {
                bf0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(bf0Var, sye.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = qf6.M0(2131742811, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            zt2.t(textView, i7, resourceProvider, 1, 17.0f);
            int i9 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, sye.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            uub.X(textView2, i8, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, sye.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, sye.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i10 = 0;
            while (i10 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i9);
                int M = pl.M(16.0f);
                int i11 = wtb.d6;
                int v02 = wtb.v0(i11, resourceProvider);
                int i12 = wtb.i6;
                int v03 = wtb.v0(i12, resourceProvider);
                fg0 i0 = wtb.i0(M, M, M, M, v02, v03, v03);
                qub M2 = uub.M(i11);
                qub M3 = uub.M(i12);
                linearLayout3.setBackground(i0);
                uub.j(linearLayout3, i0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i10 == 0) {
                    i2 = 2131742537;
                } else {
                    i2 = 2131742638;
                }
                String M0 = qf6.M0(i2, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i10 == 0) {
                    i3 = 2131232877;
                } else {
                    i3 = 2131232868;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i13 = wtb.G6;
                uub.s(imageView, i13, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, sye.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                zt2.t(textView3, i13, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, sye.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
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
                linearLayout2.addView(linearLayout3, sye.m(1.0f, 0, -1, i4, i5, 0));
                i10++;
                i9 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                epb epbVar = new epb(parentActivity, resourceProvider);
                int M4 = pl.M(10.0f);
                int i14 = wtb.d6;
                ShapeDrawable b0 = wtb.b0(M4, wtb.v0(i14, resourceProvider));
                qub M5 = uub.M(i14);
                epbVar.setBackground(b0);
                uub.j(epbVar, b0, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i15 = 0;
                while (i15 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i15);
                    i15++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    epbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(epbVar, sye.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            b61 b61Var = new b61(resourceProvider, parentActivity, true);
            b61Var.setRoundRadius(24);
            b61Var.setText(qf6.M0(2131742697, null));
            linearLayout.addView(b61Var, sye.o(-1, 48));
            ly0Var.N = scrollView;
            ly0Var.R0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new aob(ly0Var, nftitem, (byte) 18));
            linearLayout2.getChildAt(1).setOnClickListener(new gya(parentActivity, (byte) 24));
            b61Var.setOnClickListener(new gya(ly0Var, (byte) 25));
            ly0Var.show();
            ly0Var.H(v0);
            pl.q3(ly0Var, v0, false, null);
        }
    }

    public final void Q0() {
        if (getParentActivity() != null && this.V0 == null && this.U0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.V0 = u49.k(this, this.U0, new sb((byte) 14), new kvc(this, (byte) 3), new gvc(this, (byte) 14));
            }
        }
    }

    public final void R0(boolean z) {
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
            j1();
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
                this.s0.setInterpolator(k63.h);
                this.s0.addUpdateListener(new jvc(this, (byte) 0));
                this.s0.addListener(new t7(this, f, (byte) 8));
                this.s0.start();
            } else {
                S0(f);
                this.x0.l(false);
            }
            if (this.a != null && this.w0 != T0()) {
                f1(false);
            }
        }
    }

    public final void S0(float f) {
        this.r0 = f;
        this.n0.setAlpha(f);
        i1();
        int round = Math.round(pl.M(46.0f) * f);
        if (this.u0 != round) {
            this.u0 = round;
            h1(0);
            h1(1);
        }
    }

    public final boolean T0() {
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

    public final boolean U0() {
        TL_wallet.walletStakingInfo b = a75.c(this.currentAccount).b();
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

    public final void V0(long j) {
        if (this.a != null) {
            tzc tzcVar = this.o0;
            if (tzcVar != null) {
                tzcVar.a();
            }
            if (this.R0 <= 0.0f && u0()) {
                int top = this.a.f3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.G0();
                if (top < 0) {
                    this.a.A0(0, top, k63.h);
                    return;
                }
                return;
            }
            this.a.G0();
            i0(true);
            gvc gvcVar = this.T0;
            pl.r(gvcVar);
            if (j > 0) {
                pl.f3(gvcVar, j + 260);
            }
        }
    }

    public final void W0() {
        this.N0 = false;
        tzc tzcVar = this.o0;
        if (tzcVar != null) {
            tzcVar.b(false);
        }
        this.k0 = 0;
        js1 js1Var = this.x0;
        if (js1Var != null) {
            js1Var.setPosition(0);
        }
    }

    public final void X0() {
        this.s = false;
        wa waVar = this.a;
        if (waVar != null) {
            waVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        mwc mwcVar = this.e;
        if (mwcVar != null) {
            mwcVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        boolean z;
        c D = c.D(this.currentAccount);
        m1();
        arrayList.add(cec.m(this.S));
        this.h = arrayList.size();
        kwc kwcVar = this.f;
        cec cecVar = new cec(-4);
        cecVar.c = kwcVar;
        cecVar.A = -1;
        cecVar.e = true;
        arrayList.add(cecVar);
        arrayList.add(cec.m(this.H0));
        if (this.c0 != null && U0()) {
            z = true;
        } else {
            z = false;
        }
        this.d0 = z;
        if (z) {
            a75 c = a75.c(this.currentAccount);
            this.c0.a(c.b(), D.A(), c.f());
            arrayList.add(cec.m(this.c0));
        }
        boolean T0 = T0();
        this.w0 = T0;
        if (T0) {
            String M0 = qf6.M0(2131742634, null);
            String M02 = qf6.M0(2131742633, null);
            int i = qwc.b;
            cec L = cec.L(qwc.class);
            L.k = 2131232858;
            L.m = M0;
            L.n = M02;
            arrayList.add(L);
            String M03 = qf6.M0(2131742702, null);
            String M04 = qf6.M0(2131742701, null);
            cec L2 = cec.L(qwc.class);
            L2.k = 2131232856;
            L2.m = M03;
            L2.n = M04;
            arrayList.add(L2);
            String M05 = qf6.M0(2131742817, null);
            String M06 = qf6.M0(2131742816, null);
            cec L3 = cec.L(qwc.class);
            L3.k = 2131232860;
            L3.m = M05;
            L3.n = M06;
            arrayList.add(L3);
            arrayList.add(cec.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && D.A() > 500000000) {
                arrayList.add(cec.k(this.i0));
            }
            arrayList.add(cec.r(this.t0, true));
        }
        oa6 oa6Var = this.f0;
        if (oa6Var != null) {
            this.h0 = false;
            oa6Var.animate().cancel();
            this.f0.setAlpha(0.0f);
            this.f0.setVisibility(4);
        }
    }

    public final void Z0() {
        boolean z;
        c D = c.D(this.currentAccount);
        m1();
        b61 b61Var = this.K0;
        if (D.P() && D.e()) {
            z = true;
        } else {
            z = false;
        }
        b61Var.setEnabled(z);
        if (!D.P()) {
            this.B0.setText(J0(0));
            this.C0.setText(J0(1));
            return;
        }
        long A = D.A();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.Z0 == null) {
            this.Z0 = new SpannableString("G");
            mwc mwcVar = this.e;
            mwcVar.getClass();
            jxc jxcVar = new jxc(mwcVar);
            this.D0 = jxcVar;
            SpannableString spannableString = this.Z0;
            spannableString.setSpan(jxcVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.Z0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) lxc.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) qf6.M0(2131749279, null));
        pwc pwcVar = this.E0;
        pwc pwcVar2 = pwcVar;
        if (pwcVar == null) {
            ?? characterStyle = new CharacterStyle();
            characterStyle.a = -9577217;
            this.E0 = characterStyle;
            pwcVar2 = characterStyle;
        }
        spannableStringBuilder.setSpan(pwcVar2, length, spannableStringBuilder.length(), 33);
        this.B0.setText(spannableStringBuilder);
        CharSequence q = c.D(this.currentAccount).q(A, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        vn vnVar = this.C0;
        if (isEmpty) {
            vnVar.setText(J0(1));
        } else {
            vnVar.setText(q);
        }
        c1(this.F0);
        a75.c(this.currentAccount).g(false);
        k1();
        i65 i65Var = this.M0;
        if (i65Var != null && !i65Var.h && !i65Var.i && i65Var.m == null) {
            i65Var.e();
        }
        String y = D.y();
        if (!TextUtils.isEmpty(y)) {
            this.e.setCardNumber(n0(y.toUpperCase()));
        }
    }

    @Override
    public final CharSequence a0() {
        return qf6.M0(2131742559, null);
    }

    public final void a1() {
        float[] fArr;
        float[] fArr2;
        float f;
        Rect rect = this.H;
        if (!rect.isEmpty() && this.E.isAttachedToWindow()) {
            mwc mwcVar = this.e;
            pvb pvbVar = this.F;
            Matrix matrix = this.I;
            if (mwcVar.g(pvbVar, matrix)) {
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
                pvb pvbVar2 = this.F;
                int[] iArr = this.P;
                pvbVar2.getLocationInWindow(iArr);
                View view = this.E;
                int[] iArr2 = this.O;
                view.getLocationInWindow(iArr2);
                this.e.i(this.F0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float v = dq1.v(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = i4 << 1;
                    float T1 = pl.T1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.F0);
                    float[] fArr3 = this.N;
                    fArr3[i5] = T1;
                    int i6 = i5 + 1;
                    fArr3[i6] = pl.T1(fArr2[i6], (fArr[i6] * 0.7826087f) + v, this.F0);
                }
                Matrix matrix2 = this.K;
                boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
                Matrix matrix3 = this.J;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.F.invalidate();
                }
                mwc mwcVar2 = this.e;
                Matrix matrix4 = mwcVar2.c;
                Matrix matrix5 = mwcVar2.e;
                Matrix matrix6 = mwcVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!mwcVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        mwcVar2.n = true;
                        mwcVar2.O.invalidate();
                    }
                }
                float T12 = pl.T1(1.0f, 1.0952381f, this.F0);
                this.C0.setPivotX(0.0f);
                this.C0.setPivotY(0.0f);
                this.C0.setScaleX(T12);
                this.C0.setScaleY(T12);
            }
        }
    }

    @Override
    public final void b0(cec cecVar, View view) {
        i65 i65Var;
        Object obj = cecVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            M0((TL_wallet.nftItem) obj);
        } else if (cecVar.d == -10001 && (i65Var = this.M0) != null) {
            i65Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            L0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) cecVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void b1() {
        pvb pvbVar;
        float i;
        boolean z;
        float f;
        mwc mwcVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f2;
        float height;
        mwc mwcVar2;
        if (this.a != null && this.e != null && this.A0 != null && this.E != null && (pvbVar = this.F) != null && this.simpleActionBar != null) {
            pvbVar.bringToFront();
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
            e1();
            if (m != null) {
                f = Math.max(0.0f, (m.getHeight() / 2.0f) + pl.M(24.0f)) * this.F0;
            } else {
                f = 0.0f;
            }
            float T1 = pl.T1(1.0f, 0.8f, this.F0);
            this.e.setPivotX(mwcVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(T1);
            this.e.setScaleY(T1);
            this.e.setAlpha(1.0f - Utilities.l(pl.z1(i, 0.75f, 1.0f)));
            mwc mwcVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            mwcVar3.setVisibility(i2);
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
                float M = pl.M(4.0f) + this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]);
                float f5 = 1.0f - f3;
                if (z3) {
                    height = 0.0f;
                } else {
                    height = this.e.getHeight() * 0.35f;
                }
                float f6 = M - (f5 * height);
                if (z3) {
                    f6 = en4.A(0.9f - f4, this.e.getHeight(), 2.0f, f6);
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
                        pl.r(this.T0);
                        ValueAnimator valueAnimator = this.S0;
                        if (valueAnimator != null) {
                            this.S0 = null;
                            valueAnimator.cancel();
                        }
                        this.Q0 = 0.0f;
                        this.R0 = 0.0f;
                        b1();
                        return;
                    }
                    width = pl.T1(width, width2, l);
                    f6 = pl.T1(f6, y, l);
                    f4 = pl.T1(f4, 1.0f, l);
                    f3 = pl.T1(f3, 1.0f, l);
                }
                this.e.setPivotX(mwcVar2.getWidth() * 0.5f);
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
                pl.D2(this.A0);
                this.G = z2;
                if (z2) {
                    this.F.addView(this.A0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                    this.A0.layout(0, 0, rect.width(), rect.height());
                    a1();
                } else {
                    mwc mwcVar4 = this.e;
                    mwcVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = mwcVar4.N;
                    pl.D2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    ixc ixcVar = mwcVar4.P;
                    ixcVar.setScaleX(1.0f);
                    ixcVar.setScaleY(1.0f);
                    mwcVar4.F.addView(linearLayout2, mwcVar4.Q);
                    this.A0.layout(rect.left, rect.top, rect.right, rect.bottom);
                    this.e.getClass();
                    a1();
                }
                this.F.invalidate();
            }
            c1(i);
            if (this.G) {
                a1();
            }
            float f7 = 1.0f - i;
            this.simpleActionBar.setTitlesAlpha(f7);
            if (this.simpleActionBar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f7) * (-pl.M(8.0f)));
            }
        }
    }

    @Override
    public final boolean c0(cec cecVar, View view) {
        ezc ezcVar;
        if ((view instanceof syc) && (ezcVar = this.p0) != null) {
            ezcVar.T((syc) view);
            return true;
        }
        return false;
    }

    public final void c1(float f) {
        int themedColor = getThemedColor(wtb.G6);
        this.B0.setTextColor(pl.d2(f, -1, themedColor));
        vn vnVar = this.C0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = mo2.f(fArr[8], tyc.p(-7868417, 0, fArr), tyc.p(-7868417, 3, fArr));
        }
        vnVar.setTextColor(pl.d2(f, i, mo2.o(themedColor, 143)));
        jxc jxcVar = this.D0;
        if (jxcVar != null) {
            jxcVar.y = pl.d2(f, -1, getThemedColor(wtb.Fi));
        }
        pwc pwcVar = this.E0;
        if (pwcVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = mo2.f(fArr2[8], tyc.p(-9577217, 0, fArr2), tyc.p(-9577217, 3, fArr2));
            }
            pwcVar.a = mo2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    @Override
    public final boolean canBeginSlide() {
        ezc ezcVar = this.p0;
        if ((ezcVar == null || !ezcVar.q0) && super.canBeginSlide()) {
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
        X0();
        uwc uwcVar = this.y0;
        if (uwcVar != null) {
            uwcVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        qfc[] qfcVarArr = this.z0;
        qfcVarArr[0] = null;
        qfcVarArr[1] = null;
        i65 i65Var = this.M0;
        if (i65Var != null && !i65Var.a.isEmpty()) {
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
        ezc ezcVar = this.p0;
        if (ezcVar != null) {
            ezcVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        ug6 ug6Var = new ug6(this, context);
        ug6Var.addView(createView, sye.c(-1.0f, -1));
        this.fragmentView = ug6Var;
        uub.h(wtb.a7, getResourceProvider(), ug6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        hra C = this.simpleActionBar.C();
        ira a = C.a(2, 2131232698);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final ywc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ywc ywcVar = this.b;
                switch (b) {
                    case 0:
                        ywcVar.Q0();
                        return;
                    case 1:
                        ywcVar.presentFragment(new pdc(6, null));
                        return;
                    case 2:
                        ywcVar.C0();
                        return;
                    case 3:
                        ywcVar.D0();
                        return;
                    default:
                        ywcVar.E0();
                        return;
                }
            }
        });
        ira a2 = C.a(1, 2131231250);
        a2.setOnClickListener(new vz4(this, context, a2, (byte) 26));
        vvc vvcVar = new vvc(this, context, (byte) 1);
        this.S = vvcVar;
        vvcVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(4.0f));
        jwc jwcVar = new jwc(this, context);
        this.T = jwcVar;
        jwcVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new gvc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(qf6.M0(2131742504, null));
        this.U = l0(this.V, new gvc(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = l0(textView2, new gvc(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = l0(textView3, new gvc(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = l0(textView4, new gvc(this, (byte) 2));
        this.c0 = new a1d(context, getResourceProvider(), new gvc(this, (byte) 3), new gvc(this, (byte) 4));
        this.S.addView(this.T, sye.c(-2.0f, -1));
        oa6 oa6Var = new oa6(context, null);
        this.f0 = oa6Var;
        this.h0 = false;
        oa6Var.setAlpha(0.0f);
        oa6 oa6Var2 = this.f0;
        int i = wtb.z6;
        uub.X(oa6Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(Y0(qf6.M0(2131742562, null), wtb.Xc, this.resourceProvider, new zg1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, sye.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        kwc kwcVar = new kwc(this, context, (byte) 0);
        this.g0 = kwcVar;
        kwcVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = wtb.d6;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = wtb.i6;
        fg0 Z = wtb.Z(themedColor, wtb.v(themedColor2, getThemedColor(i3)), 16, 16);
        qub M = uub.M(i2);
        qub p = uub.p(i2, i3);
        stb resourceProvider = getResourceProvider();
        frameLayout.setBackground(Z);
        uub.j(frameLayout, Z, M, p, resourceProvider);
        this.i0.addView(this.j0, sye.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = pl.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232865);
        this.j0.addView(imageView, sye.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        uub.X(textView5, wtb.q7, this.resourceProvider);
        zt2.q(16.0f, 1, 2131742659, textView5, null);
        this.j0.addView(textView5, sye.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.j0.setOnClickListener(new View.OnClickListener(this) {
            public final ywc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ywc ywcVar = this.b;
                switch (b) {
                    case 0:
                        ywcVar.Q0();
                        return;
                    case 1:
                        ywcVar.presentFragment(new pdc(6, null));
                        return;
                    case 2:
                        ywcVar.C0();
                        return;
                    case 3:
                        ywcVar.D0();
                        return;
                    default:
                        ywcVar.E0();
                        return;
                }
            }
        });
        d5f.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, sye.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, sye.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        pvb pvbVar = new pvb(this, context);
        this.F = pvbVar;
        pvbVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        mwc mwcVar = new mwc(this, context);
        this.e = mwcVar;
        mwcVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final ywc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ywc ywcVar = this.b;
                switch (b) {
                    case 0:
                        ywcVar.Q0();
                        return;
                    case 1:
                        ywcVar.presentFragment(new pdc(6, null));
                        return;
                    case 2:
                        ywcVar.C0();
                        return;
                    case 3:
                        ywcVar.D0();
                        return;
                    default:
                        ywcVar.E0();
                        return;
                }
            }
        });
        this.a.E2.b.add(this.x);
        kwc kwcVar2 = new kwc(this, context, (byte) 1);
        this.f = kwcVar2;
        kwcVar2.setImportantForAccessibility(2);
        nwc nwcVar = new nwc(this, context);
        this.n = nwcVar;
        nwcVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, sye.c(-2.0f, -1));
        ug6Var.addView(this.n, sye.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(mhc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        kub kubVar = new kub((byte) 24, context, this);
        this.H0 = kubVar;
        kubVar.setOrientation(0);
        this.H0.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(12.0f));
        b61 b61Var = new b61(this.resourceProvider, context, true);
        b61Var.setRoundRadius(24);
        this.J0 = b61Var;
        b61Var.setText(qf6.M0(2131742839, null));
        this.H0.addView(this.J0, sye.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) {
            public final ywc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ywc ywcVar = this.b;
                switch (b) {
                    case 0:
                        ywcVar.Q0();
                        return;
                    case 1:
                        ywcVar.presentFragment(new pdc(6, null));
                        return;
                    case 2:
                        ywcVar.C0();
                        return;
                    case 3:
                        ywcVar.D0();
                        return;
                    default:
                        ywcVar.E0();
                        return;
                }
            }
        });
        b61 b61Var2 = new b61(this.resourceProvider, context, true);
        b61Var2.setRoundRadius(24);
        this.K0 = b61Var2;
        b61Var2.setText(qf6.M0(2131742637, null));
        this.K0.setEnabled(c.D(this.currentAccount).e());
        this.K0.setOnClickListener(new View.OnClickListener(this) {
            public final ywc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ywc ywcVar = this.b;
                switch (b) {
                    case 0:
                        ywcVar.Q0();
                        return;
                    case 1:
                        ywcVar.presentFragment(new pdc(6, null));
                        return;
                    case 2:
                        ywcVar.C0();
                        return;
                    case 3:
                        ywcVar.D0();
                        return;
                    default:
                        ywcVar.E0();
                        return;
                }
            }
        });
        this.H0.addView(this.K0, sye.m(1.0f, 0, 48, 4, 0, 0));
        d1(this.e.getStickerStyle());
        this.L0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        ezc ezcVar2 = new ezc(this, this.e, new qib(this, ug6Var, (byte) 6), null);
        this.p0 = ezcVar2;
        ug6Var.addView(ezcVar2, sye.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new vvc(this, context, (byte) 0);
        js1 js1Var = new js1(this, context, this.resourceProvider, (byte) 10);
        this.x0 = js1Var;
        js1Var.setAllowDisallowInterceptTouch(false);
        this.x0.setAdapter(new zn0((byte) 11, context, this));
        this.glassEngine.c(this.x0);
        voc k = this.x0.k(-2, true);
        this.m0 = k;
        k.h(i, wtb.G6, i, i3, i2);
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        mm0 l = h0e.l(this.resourceProvider);
        voc vocVar = this.m0;
        hm0 c = baseSimpleGlass.c.c(vocVar, null, false);
        c.q(l);
        c.s(pl.M(20.0f));
        vocVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(pl.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        tzc tzcVar = new tzc(context, this.m0, this.resourceProvider, new kvc(this, (byte) 0), new kvc(this, (byte) 1), new kvc(this, (byte) 2));
        this.o0 = tzcVar;
        tzcVar.setClipChildren(false);
        tzc tzcVar2 = this.o0;
        hm0 c2 = baseSimpleGlass.c.c(tzcVar2, null, false);
        c2.q(l);
        c2.s(pl.M(20.0f));
        tzcVar2.y = c2;
        tzcVar2.invalidate();
        this.n0.addView(this.o0, sye.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        j1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        ezc ezcVar3 = this.p0;
        if (ezcVar3 != null) {
            childCount = viewGroup.indexOfChild(ezcVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, sye.e(-1, 40, 48));
        R0(this.l0);
        i65 i65Var2 = this.M0;
        if (i65Var2 != null) {
            this.p0.a0(i65Var2);
        }
        this.a.j(new q6b(this, (byte) 11));
        lfc lfcVar = this.a.g3;
        lfcVar.r = false;
        lfcVar.O(false);
        uwc uwcVar2 = new uwc(this);
        this.y0 = uwcVar2;
        uwcVar2.b(this.a);
        Z0();
        this.L0.i();
        this.simpleActionBar.post(new gvc(this, (byte) 15));
        this.a.post(new gvc(this, (byte) 16));
        return this.fragmentView;
    }

    public final void d1(float[] fArr) {
        boolean z;
        float f;
        int n;
        if (this.J0 != null && this.K0 != null) {
            float f2 = tyc.j(getThemedColor(wtb.a7))[0];
            if (f2 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int themedColor = getThemedColor(wtb.Fi);
            float f3 = 0.0f;
            if (fArr != null && fArr.length >= 18) {
                int[] iArr = new int[2];
                for (int i = 0; i < 2; i++) {
                    int i2 = i << 2;
                    float f4 = fArr[i2 + 10];
                    if (f4 < 0.0f) {
                        n = themedColor;
                    } else {
                        n = tyc.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
                    }
                    iArr[i] = n;
                }
                themedColor = mo2.f(fArr[8], iArr[0], iArr[1]);
            }
            if (z) {
                f3 = f2 + 0.25f;
                f = 1.0f;
            } else {
                f = f2 - 0.2f;
            }
            float[] j = tyc.j(themedColor);
            float f5 = j[0];
            int i3 = -16777216;
            if (f5 < f3 || f5 > f) {
                themedColor = (themedColor & (-16777216)) | (tyc.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
            }
            if (themedColor != this.W0) {
                this.W0 = themedColor;
                if (mo2.h(themedColor) <= 0.550000011920929d) {
                    i3 = getThemedColor(wtb.Ji);
                }
                b61[] b61VarArr = {this.J0, this.K0};
                for (int i4 = 0; i4 < 2; i4++) {
                    b61 b61Var = b61VarArr[i4];
                    b61Var.setColor(themedColor);
                    b61Var.setTextColor(i3);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        lfc lfcVar;
        if (i2 == this.currentAccount) {
            if (i == es7.c4 && this.B0 != null) {
                Z0();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == es7.z3) {
                m1();
            } else if (i == es7.e4) {
                k1();
            } else if (i == es7.q0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        wa waVar2 = this.a;
                        if (waVar2 != null && (lfcVar = waVar2.g3) != null) {
                            lfcVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new qc((byte) 0), new aab(this, (byte) 11));
            } else if (i == es7.d4 && objArr.length > 0) {
                Object obj2 = objArr[0];
                b bVar = this.L0;
                if (obj2 == bVar && (waVar = this.a) != null && waVar.g3 != null) {
                    if (bVar.b.isEmpty()) {
                        b bVar2 = this.L0;
                        if (!bVar2.i) {
                            bVar2.i();
                        }
                    }
                    f1(true);
                }
            }
        }
    }

    public final void e1() {
        wa waVar = this.a;
        if (waVar != null && this.e != null) {
            float b = waVar.E2.b(1);
            float min = Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f));
            this.e.setAdditionalTilt(Math.max(0.0f, (this.F0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.F0))) * 90.0f) - 10.0f)) + min);
            this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.F0, 0.33000001311302185d)));
        }
    }

    public final void f1(boolean z) {
        boolean T0 = T0();
        wa waVar = this.a;
        qfc[] qfcVarArr = this.z0;
        if (waVar != null && this.w0 != T0) {
            this.w0 = T0;
            waVar.G0();
            for (qfc qfcVar : qfcVarArr) {
                if (qfcVar != null) {
                    qfcVar.G0();
                }
            }
            this.a.g3.O(false);
            this.a.f3.g1(0, 0);
            this.a.post(new gvc(this, (byte) 16));
        }
        if (!T0) {
            for (qfc qfcVar2 : qfcVarArr) {
                if (qfcVar2 != null) {
                    g1(qfcVar2, z);
                }
            }
            vvc vvcVar = this.t0;
            if (vvcVar != null) {
                vvcVar.post(new gvc(this, (byte) 8));
                this.t0.post(new gvc(this, (byte) 9));
            }
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        qfc qfcVar = this.z0[i];
        if (qfcVar != null) {
            wa waVar = this.a;
            if (waVar != null) {
                i2 = waVar.getPaddingTop();
            } else {
                i2 = 0;
            }
            int i6 = i2 + this.u0;
            if (i == 1) {
                i3 = pl.M(4.0f);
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
                i5 = pl.M(12.0f);
            } else {
                i5 = 0;
            }
            int i8 = i4 + i5;
            if (qfcVar.getPaddingTop() != i7 || qfcVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = qfcVar.canScrollVertically(-1);
                if (i == 1) {
                    qfcVar.setPadding(pl.M(9.0f), i7, pl.M(9.0f), i8);
                } else {
                    qfcVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    qfcVar.f3.g1(0, 0);
                }
            }
        }
    }

    public final void i0(boolean z) {
        float f;
        long j;
        k63 k63Var;
        pl.r(this.T0);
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
        b1();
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
            k63Var = new k63(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            k63Var = new k63(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(k63Var);
        this.S0.addUpdateListener(new jvc(this, (byte) 1));
        this.S0.addListener(new kfb(this, (byte) 27));
        this.S0.start();
    }

    public final void i1() {
        View view;
        boolean z;
        int i;
        vvc vvcVar;
        if (this.n0 != null) {
            boolean v0 = v0();
            if (this.v0 != v0 && (vvcVar = this.t0) != null) {
                this.v0 = v0;
                vvcVar.invalidate();
            }
            if (t0()) {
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
            bra braVar = this.simpleActionBar;
            if (braVar != null) {
                i2 = braVar.getHeight();
            }
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + pl.M(2.0f);
                this.n0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + pl.M(2.0f);
                float M = (pl.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.r0;
                i2 = Math.max(i2, Math.round(((1.0f - f) * i2) + (M * f)));
            }
            m0(this.S);
            m0(this.H0);
            m0(this.i0);
            View view3 = this.P0;
            if (view3 != null && view3.getLayoutParams().height != i2) {
                this.P0.getLayoutParams().height = i2;
                this.P0.requestLayout();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        bra braVar;
        if (this.F != null && (braVar = this.simpleActionBar) != null && (braVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.F.getParent() != this.simpleActionBar) {
                pl.D2(this.F);
                this.simpleActionBar.addView(this.F, sye.c(56.0f, -1));
            }
            this.F.bringToFront();
            this.F.post(new gvc(this, (byte) 16));
        }
    }

    public final void j1() {
        tzc tzcVar = this.o0;
        if (tzcVar != null && this.x0 != null && tzcVar.x != 0.0f) {
            tzcVar.x = 0.0f;
            tzcVar.c.setVisibility(8);
            tzcVar.invalidate();
        }
    }

    public final void k1() {
        wa waVar;
        lfc lfcVar;
        a1d a1dVar;
        a75 c = a75.c(this.currentAccount);
        boolean U0 = U0();
        if (U0 && (a1dVar = this.c0) != null) {
            a1dVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        m1();
        if (U0 != this.d0 && (waVar = this.a) != null && (lfcVar = waVar.g3) != null) {
            lfcVar.O(true);
        }
    }

    public final FrameLayout l0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(pl.M(16.0f), pl.M(14.0f), pl.M(16.0f), pl.M(14.0f));
        int i = wtb.i6;
        fg0 f0 = wtb.f0(getThemedColor(i), 2, -1);
        qub M = uub.M(i);
        stb resourceProvider = getResourceProvider();
        frameLayout.setBackground(f0);
        uub.j(frameLayout, f0, null, M, resourceProvider);
        uub.X(textView, wtb.G6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(19);
        frameLayout.addView(textView, sye.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        uub.s(imageView, wtb.z6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, sye.e(-2, -2, 21));
        frameLayout.setOnClickListener(new cn3(runnable, (byte) 9));
        textView.setDuplicateParentStateEnabled(true);
        d5f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, sye.o(-1, -2));
        return frameLayout;
    }

    public final void l1() {
        a75 c;
        TL_wallet.walletStakingInfo b;
        CharSequence V;
        gvc gvcVar = this.e0;
        pl.r(gvcVar);
        if (this.b0 != null && (b = (c = a75.c(this.currentAccount)).b()) != null && b.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            no2 no2Var = new no2(2131231962, 0);
            no2Var.d = false;
            spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
            spannableStringBuilder.setSpan(new br4(wtb.Fi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int k = c.k();
            TextView textView = this.b0;
            if (k > 0) {
                V = qf6.V(null, null, 2131742572, spannableStringBuilder, a75.a(k));
            } else {
                V = qf6.V(null, null, 2131742571, spannableStringBuilder);
            }
            textView.setText(V);
            if (k > 0) {
                pl.f3(gvcVar, 1000L);
            }
        }
    }

    public final void m0(ViewGroup viewGroup) {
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

    public final void m1() {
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
        jwc jwcVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = D.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(D.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        jwcVar.j(frameLayout, z2, z);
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
                m65 m65Var = (m65) obj;
                if (!m65Var.e) {
                    long j2 = m65Var.c;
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
            this.X.setText(q0(2131742696, j));
        }
        this.T.j(this.W, z3, z);
        long j3 = c3b.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.Z.setText(q0(2131742734, j3));
        }
        this.T.j(this.Y, z4, z);
        TL_wallet.walletStakingInfo b = a75.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            z5 = true;
        }
        l1();
        this.T.j(this.a0, z5, z);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        u49 u49Var = this.V0;
        if (u49Var != null) {
            if (z) {
                u49Var.e();
            }
            return false;
        }
        tzc tzcVar = this.o0;
        if (tzcVar != null && tzcVar.E) {
            if (z) {
                tzcVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        uwc uwcVar = this.y0;
        if (uwcVar != null) {
            uwcVar.c();
        }
        wa waVar = this.a;
        if (waVar != null) {
            waVar.G0();
        }
        qfc r0 = r0();
        if (r0 != null) {
            r0.G0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (bxc.k0.compareAndSet(false, true)) {
            bxc.l0.postRunnable(new zg1(context, (byte) 27));
        }
        getNotificationCenter().b(this, es7.c4);
        getNotificationCenter().b(this, es7.z3);
        getNotificationCenter().b(this, es7.d4);
        getNotificationCenter().b(this, es7.e4);
        getNotificationCenter().b(this, es7.q0);
        c D = c.D(this.currentAccount);
        i65 B = D.B();
        this.M0 = B;
        gvc gvcVar = this.O0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(gvcVar)) {
            arrayList.add(gvcVar);
        }
        fn3 fn3Var = this.c1;
        if (fn3Var != null) {
            fn3Var.run();
        }
        int i = D.F;
        D.F = i + 1;
        HashSet hashSet = D.G;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            D.d0();
        }
        this.c1 = new fn3(D, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new qc((byte) 0), new aab(this, (byte) 11));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        u49 u49Var = this.V0;
        if (u49Var != null) {
            u49Var.g();
            pl.D2(this.V0);
            this.V0 = null;
        }
        pl.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ezc ezcVar = this.p0;
        if (ezcVar != null) {
            ezcVar.p();
        }
        mwc mwcVar = this.e;
        if (mwcVar != null) {
            mwcVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        i65 i65Var = this.M0;
        if (i65Var != null) {
            i65Var.d.remove(this.O0);
        }
        X0();
        uwc uwcVar = this.y0;
        if (uwcVar != null) {
            uwcVar.b(null);
        }
        getNotificationCenter().n(this, es7.c4);
        getNotificationCenter().n(this, es7.z3);
        getNotificationCenter().n(this, es7.d4);
        getNotificationCenter().n(this, es7.e4);
        getNotificationCenter().n(this, es7.q0);
        pl.r(this.e0);
        pl.D2(this.F);
        b bVar = this.L0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        fn3 fn3Var = this.c1;
        if (fn3Var != null) {
            fn3Var.run();
            this.c1 = null;
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.t0 != null) {
            h1(0);
            h1(1);
            this.t0.requestLayout();
        }
        oa6 oa6Var = this.f0;
        if (oa6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) oa6Var.getLayoutParams();
            layoutParams.bottomMargin = pl.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        u49 u49Var = this.V0;
        if (u49Var != null) {
            u49Var.g();
            pl.D2(this.V0);
            this.V0 = null;
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                Q0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = pl.U2(qf6.M0(2131746217, null));
            alertDialog$Builder.j(qf6.M0(2131747014, null), new hvc(this));
            alertDialog$Builder.g(qf6.M0(2131751729, null), null);
            int i2 = wtb.L5;
            alertDialog$Builder.l(2131624119, 72, wtb.w0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            braVar.post(new gvc(this, (byte) 15));
        }
        c.D(this.currentAccount).M();
        if (this.M0 != null && c.D(this.currentAccount).P()) {
            this.M0.d();
        }
        Z0();
        if (this.a != null) {
            f1(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            if (this.B0 != null && this.C0 != null && this.e != null) {
                c1(this.F0);
            }
            mwc mwcVar = this.e;
            if (mwcVar != null && this.J0 != null && this.K0 != null) {
                d1(mwcVar.getStickerStyle());
            }
            oa6 oa6Var = this.f0;
            if (oa6Var != null) {
                oa6Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            jwc jwcVar = this.T;
            if (jwcVar != null) {
                jwcVar.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        bra braVar = this.simpleActionBar;
        if (braVar != null && braVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.P0 = view2;
            view2.setOutlineProvider(null);
            this.P0.setTranslationZ(pl.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.n0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.n0));
            }
            frameLayout.addView(this.P0, indexOfChild, sye.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().b(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        bra braVar2 = this.simpleActionBar;
        if (braVar2 != null) {
            braVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(pl.M(20.0f));
        }
        getBaseSimpleGlass().o = new ks0(this, (byte) 12);
    }

    public final CharSequence q0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        no2 no2Var = new no2(2131231962, 0);
        no2Var.d = false;
        spannableStringBuilder.setSpan(no2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new br4(wtb.Fi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return qf6.V(null, null, i, spannableStringBuilder);
    }

    public final qfc r0() {
        View currentView;
        if (t0()) {
            js1 js1Var = this.x0;
            if (js1Var == null) {
                currentView = null;
            } else {
                currentView = js1Var.getCurrentView();
            }
            if (currentView instanceof qfc) {
                return (qfc) currentView;
            }
        }
        return null;
    }

    public final boolean t0() {
        vvc vvcVar;
        if (!this.w0 && (vvcVar = this.t0) != null && vvcVar.isAttachedToWindow()) {
            ViewParent parent = this.t0.getParent();
            wa waVar = this.a;
            if (parent == waVar.f3.m(waVar.g3.E.size() - 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean u0() {
        View m;
        wa waVar = this.a;
        if (waVar != null && (m = waVar.f3.m(this.h)) != null && this.G0 < 0.5f && m.getBottom() > this.a.getPaddingTop()) {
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

    public final boolean v0() {
        vvc vvcVar = this.t0;
        if (vvcVar != null && this.a != null && (vvcVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final void y0(Context context, ira iraVar, View view) {
        boolean z;
        c D = c.D(this.currentAccount);
        final dy5 L = dy5.L(this, view);
        L.d0(0.0f, -pl.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        dy5 M = L.M();
        M.b(2131231246, qf6.M0(2131742827, null), new jo1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        mvc mvcVar = new mvc(this, linearLayout, D, L, (byte) 0);
        M.r(scrollView, sye.o(-1, 350));
        L.b(2131232844, qf6.M0(2131742783, null), new tyb(mvcVar, L, M, (byte) 23), false);
        a8 B = L.B();
        s63 s63Var = D.h;
        String i = s63Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131748522, null));
            spannableStringBuilder.setSpan(new ze6(pl.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (s63Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final mvc mvcVar2 = new mvc(D, new boolean[]{z}, B, mvcVar);
        this.Y0.add(mvcVar2);
        mvcVar.run();
        L.b(2131232862, qf6.M0(2131747371, null), new Runnable(this) {
            public final ywc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                dy5 dy5Var = L;
                ywc ywcVar = this.b;
                ywcVar.getClass();
                switch (b) {
                    case 0:
                        dy5Var.v();
                        ywcVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        dy5Var.v();
                        ywcVar.presentFragment(new nzc());
                        return;
                    case 2:
                        dy5Var.v();
                        ywcVar.presentFragment(new nfc());
                        return;
                    default:
                        dy5Var.v();
                        ywc.N0(ywcVar.getParentActivity(), ywcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232855, qf6.M0(2131742714, null), new Runnable(this) {
            public final ywc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                dy5 dy5Var = L;
                ywc ywcVar = this.b;
                ywcVar.getClass();
                switch (b) {
                    case 0:
                        dy5Var.v();
                        ywcVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        dy5Var.v();
                        ywcVar.presentFragment(new nzc());
                        return;
                    case 2:
                        dy5Var.v();
                        ywcVar.presentFragment(new nfc());
                        return;
                    default:
                        dy5Var.v();
                        ywc.N0(ywcVar.getParentActivity(), ywcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232835, qf6.M0(2131742791, null), new Runnable(this) {
            public final ywc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                dy5 dy5Var = L;
                ywc ywcVar = this.b;
                ywcVar.getClass();
                switch (b) {
                    case 0:
                        dy5Var.v();
                        ywcVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        dy5Var.v();
                        ywcVar.presentFragment(new nzc());
                        return;
                    case 2:
                        dy5Var.v();
                        ywcVar.presentFragment(new nfc());
                        return;
                    default:
                        dy5Var.v();
                        ywc.N0(ywcVar.getParentActivity(), ywcVar.getResourceProvider());
                        return;
                }
            }
        }, !D.g.d.isEmpty());
        L.k();
        L.b(2131232848, qf6.M0(2131742502, null), new Runnable(this) {
            public final ywc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                dy5 dy5Var = L;
                ywc ywcVar = this.b;
                ywcVar.getClass();
                switch (b) {
                    case 0:
                        dy5Var.v();
                        ywcVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        dy5Var.v();
                        ywcVar.presentFragment(new nzc());
                        return;
                    case 2:
                        dy5Var.v();
                        ywcVar.presentFragment(new nfc());
                        return;
                    default:
                        dy5Var.v();
                        ywc.N0(ywcVar.getParentActivity(), ywcVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        kra simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(pl.M(20.0f));
            ViewGroup viewGroup = L.F;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                bra braVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                kra menuOverlay = braVar.getMenuOverlay();
                if (menuOverlay != null && iraVar.getParent() == braVar.d) {
                    menuOverlay.f(braVar, iraVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new ay0(simpleMenuOverlay, (byte) 3);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final ywc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            mvc mvcVar3 = mvcVar2;
                            ywc ywcVar = this.b;
                            switch (b) {
                                case 0:
                                    ywcVar.Y0.remove(mvcVar3);
                                    return;
                                default:
                                    ywcVar.Y0.remove(mvcVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final ywc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                mvc mvcVar3 = mvcVar2;
                ywc ywcVar = this.b;
                switch (b) {
                    case 0:
                        ywcVar.Y0.remove(mvcVar3);
                        return;
                    default:
                        ywcVar.Y0.remove(mvcVar3);
                        return;
                }
            }
        };
        L.c0();
    }

    public final void z0() {
        l11.u(getParentActivity(), c.D(this.currentAccount).j);
    }
}
