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
public final class wyc extends jhc implements ut7 {
    public static Typeface d1;
    public LinearLayout A0;
    public ao B0;
    public ao C0;
    public hzc D0;
    public View E;
    public nyc E0;
    public mxb F;
    public float F0;
    public boolean G;
    public float G0;
    public gwb H0;
    public float I0;
    public g61 J0;
    public g61 K0;
    public b L0;
    public w65 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public txc S;
    public ValueAnimator S0;
    public hyc T;
    public FrameLayout U;
    public hta U0;
    public TextView V;
    public m69 V0;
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
    public w2d c0;
    public kn3 c1;
    public boolean d0;
    public kyc e;
    public iyc f;
    public db6 f0;
    public iyc g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public sqc m0;
    public lyc n;
    public FrameLayout n0;
    public o1d o0;
    public a1d p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public txc t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public os1 x0;
    public FrameLayout y;
    public syc y0;
    public final jra w = new jra(this, (byte) 16);
    public final ov3 x = new ov3(this, (byte) 3);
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
    public final dxc e0 = new dxc(this, (byte) 5);
    public int k0 = 0;
    public String q0 = "";
    public final mhc[] z0 = new mhc[2];
    public final dxc O0 = new dxc(this, (byte) 6);
    public final dxc T0 = new dxc(this, (byte) 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    public static void L0(Context context, int i, TL_wallet.walletTransaction wallettransaction, hkc hkcVar, fkc fkcVar, byte[] bArr, dm1 dm1Var, nvb nvbVar) {
        TL_wallet.nftItem nftitem;
        String str;
        dq7[] dq7VarArr;
        View[] viewArr;
        fkc fkcVar2;
        LinearLayout k0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                m2b m2bVar = new m2b(context, i, 0L, nvbVar, null);
                m2bVar.Z2 = wallettransaction;
                xz7 c = xz7.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                m2bVar.W1.setStatusPill(str);
                m2bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                m2bVar.show();
                return;
            }
        }
        boolean z = true;
        dq7[] dq7VarArr2 = new dq7[1];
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
        if (hkcVar == null && dm1Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232752).getPadding(rect);
            viewArr = viewArr2;
            ?? wxcVar = new wxc(context, nvbVar, arrayList, H, i, rect, viewArr);
            wxcVar.setPosition(i2);
            dq7VarArr = dq7VarArr2;
            wxcVar.setAdapter(new xxc(arrayList, context, nvbVar, rect, i, dq7VarArr2));
            fkcVar2 = fkcVar;
            k0 = wxcVar;
        } else {
            dq7VarArr = dq7VarArr2;
            viewArr = viewArr2;
            fkcVar2 = fkcVar;
            k0 = k0(context, i, wallettransaction, hkcVar, fkcVar, bArr, dm1Var, nvbVar, dq7VarArr, false);
        }
        dq7[] dq7VarArr3 = dq7VarArr;
        yxc yxcVar = new yxc(context, k0, nvbVar, k0, viewArr, context);
        dq7VarArr3[0] = yxcVar;
        if ((k0 instanceof tqc) && fkcVar2 != null) {
            yxcVar.n(new bnc(fkcVar2, wallettransaction, (byte) 27));
        }
        dq7 dq7Var = dq7VarArr3[0];
        if (hkcVar == null) {
            z = false;
        }
        dq7Var.r0(z);
        dq7 dq7Var2 = dq7VarArr3[0];
        dq7Var2.R0 = false;
        dq7Var2.show();
    }

    public static void N0(Context context, nvb nvbVar) {
        qy0 h = to9.h(1, nvbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = ul.M(16.0f);
        int i = svb.h5;
        Drawable b0 = svb.b0(M, svb.w0(i, nvbVar));
        mwb M2 = qwb.M(i);
        frameLayout.setBackground(b0);
        qwb.j(frameLayout, b0, M2, null, nvbVar);
        frameLayout.setPadding(ul.M(36.0f), 0, ul.M(36.0f), ul.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, n0f.c(-2.0f, -1));
        linearLayout.addView(new c0d(160, context, false), n0f.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131742689, null));
        qwb.X(textView, svb.j5, nvbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(ul.p1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = er8.m(linearLayout, textView, n0f.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(fg6.M0(2131742688, null));
        int i2 = svb.z6;
        qwb.X(m, i2, nvbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(ul.M(1.0f), 1.0f);
        linearLayout.addView(m, n0f.t(-1, -2, 1, 0, 0, 0, 24));
        pyc pycVar = new pyc(context, nvbVar);
        pycVar.setPadding(ul.M(0.0f), ul.M(8.0f), ul.M(0.0f), ul.M(8.0f));
        pycVar.a(2131232862, fg6.M0(2131742592, null), fg6.M0(2131742591, null));
        linearLayout.addView(pycVar, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        pyc pycVar2 = new pyc(context, nvbVar);
        pycVar2.setPadding(ul.M(0.0f), ul.M(8.0f), ul.M(0.0f), ul.M(8.0f));
        pycVar2.a(2131232860, fg6.M0(2131742660, null), fg6.M0(2131742659, null));
        linearLayout.addView(pycVar2, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        pyc pycVar3 = new pyc(context, nvbVar);
        pycVar3.setPadding(ul.M(0.0f), ul.M(8.0f), ul.M(0.0f), ul.M(8.0f));
        pycVar3.a(2131232864, fg6.M0(2131742775, null), fg6.M0(2131742774, null));
        linearLayout.addView(pycVar3, n0f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        g61 i3 = pvb.i(24, nvbVar, context, true);
        i3.setText(fg6.M0(2131742693, null));
        linearLayout.addView(i3, n0f.t(-1, 48, 1, 0, 0, 0, 0));
        b7f.b(i3, 0.02f, 1.1f);
        db6 db6Var = new db6(context, null);
        qwb.X(db6Var, i2, nvbVar);
        db6Var.setTextSize(1, 13.0f);
        db6Var.setGravity(17);
        db6Var.setText(Y0(fg6.M0(2131742520, null), svb.Xc, nvbVar, new eh1(context, (byte) 26)));
        linearLayout.addView(db6Var, n0f.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.N = frameLayout;
        qy0[] qy0VarArr = {h};
        qy0VarArr[0].n0(true);
        qy0VarArr[0].F();
        i3.setOnClickListener(new g5(qy0VarArr, (byte) 9));
        qy0VarArr[0].show();
    }

    public static void O0(int i, nvb nvbVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            P0(context, i, y, true, null, nvbVar);
        }
    }

    public static void P0(Context context, final int i, String str, final boolean z, final ic8 ic8Var, final nvb nvbVar) {
        int i2;
        final qy0 qy0Var = new qy0(1, nvbVar, context, false);
        qy0Var.o0(-12207881);
        qy0Var.G(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new vyc());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, n0f.f(-2.0f, -1, 55, ul.M(12.0f), ul.M(30.0f), ul.M(12.0f), ul.M(12.0f) + ul.n));
        uyc uycVar = new uyc(context, str);
        if (!z) {
            uycVar.b.setText(fg6.M0(2131746175, null));
        }
        linearLayout.addView(uycVar, n0f.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131742614, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(ul.M(1.0f), 1.0f);
        linearLayout.addView(textView, n0f.t(-1, -2, 1, 24, 0, 24, 20));
        final g61 g61Var = new g61(null, context, true);
        g61Var.setRoundRadius(24);
        g61Var.setColor(-1);
        g61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new ro2(2131232840, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fg6.M0(2131742773, null));
        } else {
            ro2 ro2Var = new ro2(2131231963, 0);
            ro2Var.c(ul.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(ro2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) fg6.M0(2131742590, null));
        }
        g61Var.setText(spannableStringBuilder);
        linearLayout.addView(g61Var, n0f.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            if (ic8Var != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            g61Var.setVisibility(i2);
        }
        View k = xg4.k(context, 2131231275);
        k.setPadding(ul.M(12.0f), ul.M(12.0f), ul.M(12.0f), ul.M(12.0f));
        k.setContentDescription(fg6.M0(2131751999, null));
        b7f.a(k);
        frameLayout.addView(k, n0f.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        qy0Var.N = frameLayout;
        qy0Var.w = true;
        qy0Var.t0 = false;
        qy0Var.u0 = false;
        qy0Var.G(-12207881);
        k.setOnClickListener(new fh(qy0Var, (byte) 7));
        uycVar.f = new sw2(str, (byte) 8);
        qy0Var.show();
        qy0Var.t0(-12207881);
        ul.q3(qy0Var, -12207881, false, null);
        ul.k3(qy0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && qy0Var.getWindow() != null) {
            qy0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        g61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z2 = z;
                qy0 qy0Var2 = qy0Var;
                if (!z2) {
                    qy0Var2.dismiss();
                    ic8Var.run();
                    return;
                }
                g61 g61Var2 = g61Var;
                if (g61Var2.R) {
                    return;
                }
                g61Var2.setLoading(true);
                lxc lxcVar = new lxc(g61Var2, qy0Var2, nvbVar, (byte) 0);
                int i3 = i;
                c D = c.D(i3);
                D.D0(new fjc(i3, lxcVar, D));
            }
        });
    }

    public static SpannableStringBuilder Y0(String str, int i, nvb nvbVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new oh1(i, nvbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void g1(mhc mhcVar, boolean z) {
        boolean canScrollVertically = mhcVar.canScrollVertically(-1);
        mhcVar.h3.O(z);
        mhcVar.c0();
        if (!canScrollVertically) {
            mhcVar.g3.g1(0, 0);
        }
    }

    public static android.widget.LinearLayout k0(final android.content.Context r37, int r38, org.telegram.tgnet.tl.TL_wallet.walletTransaction r39, defpackage.hkc r40, defpackage.fkc r41, byte[] r42, defpackage.dm1 r43, defpackage.nvb r44, defpackage.dq7[] r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wyc.k0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, hkc, fkc, byte[], dm1, nvb, dq7[], boolean):android.widget.LinearLayout");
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
            return fg6.M0(2131742487, null);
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

    public static SpannableStringBuilder p0(int i, long j, nvb nvbVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        ro2 ro2Var = new ro2(2131232851, 2);
        ro2Var.d = false;
        ro2Var.c(ul.M(16.0f));
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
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
            spannableStringBuilder.setSpan(new lr4(svb.z6, nvbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface s0(Context context) {
        Typeface typeface = d1;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                uk.e();
                Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                d1 = build;
                return build;
            }
            Typeface p1 = ul.p1("fonts/rmono.ttf");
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
        TL_wallet.walletStakingInfo b = o75.c(this.currentAccount).b();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wyc.B0():void");
    }

    public final void C0() {
        O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void D0() {
        O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void E0() {
        c D = c.D(this.currentAccount);
        g61 g61Var = this.K0;
        if (g61Var.R) {
            return;
        }
        g61Var.setLoading(true);
        D.D0(new hb1((Object) D, (Object) new iy9(this, D, (byte) 21), false, false, (byte) 3));
    }

    public final void F0(String str, c cVar, sy5 sy5Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        String str2;
        float f;
        if (currencyrate == null) {
            return;
        }
        c8 c8Var = new c8(2, this.resourceProvider, getParentActivity(), false, false);
        c8Var.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        c8Var.setText(currencyrate.currency);
        if (!TextUtils.isEmpty(currencyrate.translatedTitle)) {
            str2 = currencyrate.translatedTitle;
        } else {
            str2 = currencyrate.title;
        }
        c8Var.setSubtext(str2);
        boolean equals = TextUtils.equals(str, currencyrate.currency);
        TextView textView = c8Var.b;
        if (equals) {
            f = 42.0f;
        } else {
            f = 0.0f;
        }
        textView.setPadding(0, 0, ul.M(f), 0);
        c8Var.setChecked(equals);
        c8Var.setOnClickListener(new j05(cVar, currencyrate, sy5Var, (byte) 27));
        linearLayout.addView(c8Var, n0f.o(200, -2));
    }

    public final void G0(LinearLayout linearLayout, c cVar, sy5 sy5Var) {
        TL_wallet.currencyRate currencyrate;
        wyc wycVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                wn4 wn4Var = new wn4(getParentActivity(), getResourceProvider());
                wn4Var.setIsSingleCell(true);
                wn4Var.setViewType(31);
                linearLayout2.addView(wn4Var, n0f.o(200, -2));
            }
            return;
        }
        v63 v63Var = cVar2.h;
        v63Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = v63Var.f();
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
            currencyrate2 = v63.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(v63Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    v63.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            v63.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
            v63.a(linkedHashSet, qh7.s1(v63Var.a).n4.b0.f);
            v63.c(linkedHashSet, fg6.D0().y);
            v63.c(linkedHashSet, fg6.D0().z);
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
                F0(g, cVar2, sy5Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            wycVar = this;
            linearLayout2.addView(new l8(getParentActivity(), wycVar.resourceProvider), n0f.o(-1, 8));
        } else {
            wycVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                wycVar.F0(g, cVar, sy5Var, linearLayout2, currencyrate8);
            }
            i5++;
            wycVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void H0(String str) {
        Uri n1 = n1(str);
        String o1 = o1(n1);
        if (o1 != null) {
            int i = this.currentAccount;
            qh7.s1(i).a2().a(o1, null, new mr0(i, new hxc(this, (byte) 4), (byte) 6));
        } else if ((getParentActivity() instanceof LaunchActivity) && new sa6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(n1)) {
        } else {
            ul.e3(new dxc(this, (byte) 17));
        }
    }

    public final void I0() {
        b bVar;
        mhc mhcVar = this.z0[0];
        if (mhcVar != null && mhcVar.H && (bVar = this.L0) != null && !bVar.l && !bVar.i && mhcVar.g3.M0() >= mhcVar.h3.E.size() - 3) {
            this.L0.i();
        }
    }

    public final CharSequence J0(int i) {
        ao aoVar;
        float f;
        CharSequence[] charSequenceArr = this.X0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                aoVar = this.B0;
                f = 100.0f;
            } else {
                aoVar = this.C0;
                f = 50.0f;
            }
            of6 of6Var = new of6(ul.M(f), aoVar);
            of6Var.a(svb.r1(0.45f, -1), svb.r1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(of6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void K0(boolean z) {
        if (o75.c(this.currentAccount).f()) {
            gu2.u(null, 2131742527, h41.b0(this), 2131624012, 36);
        } else {
            presentFragment(new u2d(z));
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
            m2b m2bVar = new m2b(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            m2bVar.W2 = nftitem;
            if (this.p0 != null) {
                m2bVar.X2 = new fyc(this, tL_starGiftUnique, nftitem);
                m2bVar.Y2 = new gyc(this, nftitem);
            }
            m2bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(m2bVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        nvb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i6 = svb.a7;
            int w0 = svb.w0(i6, resourceProvider);
            int i7 = svb.G6;
            svb.w0(i7, resourceProvider);
            qy0 qy0Var = new qy0(1, resourceProvider, (Context) parentActivity, false);
            qy0Var.a0 = i6;
            qy0Var.o0(w0);
            qy0Var.G(w0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(ul.M(12.0f), ul.M(28.0f), ul.M(12.0f), ul.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            gf0 gf0Var = new gf0(parentActivity);
            gf0Var.setRoundRadius(ul.M(12.0f));
            gf0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232868).mutate();
            int i8 = svb.z6;
            qwb.x(gf0Var, mutate, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
            sr5 c = kn2.c(nftitem, false);
            if (c != null) {
                gf0Var.n(c, "120_120", mutate, nftitem);
            } else {
                gf0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(gf0Var, n0f.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = fg6.M0(2131742769, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            xg4.w(textView, i7, resourceProvider, 1, 17.0f);
            int i9 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, n0f.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            qwb.X(textView2, i8, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, n0f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, n0f.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i10 = 0;
            while (i10 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i9);
                int M = ul.M(16.0f);
                int i11 = svb.d6;
                int w02 = svb.w0(i11, resourceProvider);
                int i12 = svb.i6;
                int w03 = svb.w0(i12, resourceProvider);
                kg0 i0 = svb.i0(M, M, M, M, w02, w03, w03);
                mwb M2 = qwb.M(i11);
                mwb M3 = qwb.M(i12);
                linearLayout3.setBackground(i0);
                qwb.j(linearLayout3, i0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i10 == 0) {
                    i2 = 2131742495;
                } else {
                    i2 = 2131742596;
                }
                String M0 = fg6.M0(i2, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i10 == 0) {
                    i3 = 2131232881;
                } else {
                    i3 = 2131232872;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i13 = svb.G6;
                qwb.s(imageView, i13, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, n0f.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                xg4.w(textView3, i13, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, n0f.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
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
                linearLayout2.addView(linearLayout3, n0f.m(1.0f, 0, -1, i4, i5, 0));
                i10++;
                i9 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                zqb zqbVar = new zqb(parentActivity, resourceProvider);
                int M4 = ul.M(10.0f);
                int i14 = svb.d6;
                ShapeDrawable b0 = svb.b0(M4, svb.w0(i14, resourceProvider));
                mwb M5 = qwb.M(i14);
                zqbVar.setBackground(b0);
                qwb.j(zqbVar, b0, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i15 = 0;
                while (i15 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i15);
                    i15++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    zqbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(zqbVar, n0f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            g61 g61Var = new g61(resourceProvider, parentActivity, true);
            g61Var.setRoundRadius(24);
            g61Var.setText(fg6.M0(2131742655, null));
            linearLayout.addView(g61Var, n0f.o(-1, 48));
            qy0Var.N = scrollView;
            qy0Var.R0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new vpb(qy0Var, nftitem, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new mya(parentActivity, (byte) 25));
            g61Var.setOnClickListener(new mya(qy0Var, (byte) 26));
            qy0Var.show();
            qy0Var.G(w0);
            ul.q3(qy0Var, w0, false, null);
        }
    }

    public final void Q0() {
        if (getParentActivity() != null && this.V0 == null && this.U0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.V0 = m69.k(this, this.U0, new ub((byte) 14), new hxc(this, (byte) 3), new dxc(this, (byte) 14));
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
                this.s0.setInterpolator(n63.h);
                this.s0.addUpdateListener(new gxc(this, (byte) 0));
                this.s0.addListener(new v7(this, f, (byte) 8));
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
        int round = Math.round(ul.M(46.0f) * f);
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
        TL_wallet.walletStakingInfo b = o75.c(this.currentAccount).b();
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
            o1d o1dVar = this.o0;
            if (o1dVar != null) {
                o1dVar.a();
            }
            if (this.R0 <= 0.0f && u0()) {
                int top = this.a.g3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.G0();
                if (top < 0) {
                    this.a.A0(0, top, n63.h);
                    return;
                }
                return;
            }
            this.a.G0();
            i0(true);
            dxc dxcVar = this.T0;
            ul.r(dxcVar);
            if (j > 0) {
                ul.f3(dxcVar, j + 260);
            }
        }
    }

    public final void W0() {
        this.N0 = false;
        o1d o1dVar = this.o0;
        if (o1dVar != null) {
            o1dVar.b(false);
        }
        this.k0 = 0;
        os1 os1Var = this.x0;
        if (os1Var != null) {
            os1Var.setPosition(0);
        }
    }

    public final void X0() {
        this.s = false;
        ya yaVar = this.a;
        if (yaVar != null) {
            yaVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        kyc kycVar = this.e;
        if (kycVar != null) {
            kycVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        boolean z;
        c D = c.D(this.currentAccount);
        m1();
        arrayList.add(yfc.m(this.S));
        this.h = arrayList.size();
        iyc iycVar = this.f;
        yfc yfcVar = new yfc(-4);
        yfcVar.c = iycVar;
        yfcVar.A = -1;
        yfcVar.e = true;
        arrayList.add(yfcVar);
        arrayList.add(yfc.m(this.H0));
        if (this.c0 != null && U0()) {
            z = true;
        } else {
            z = false;
        }
        this.d0 = z;
        if (z) {
            o75 c = o75.c(this.currentAccount);
            this.c0.a(c.b(), D.A(), c.f());
            arrayList.add(yfc.m(this.c0));
        }
        boolean T0 = T0();
        this.w0 = T0;
        if (T0) {
            String M0 = fg6.M0(2131742592, null);
            String M02 = fg6.M0(2131742591, null);
            int i = oyc.b;
            yfc L = yfc.L(oyc.class);
            L.k = 2131232862;
            L.m = M0;
            L.n = M02;
            arrayList.add(L);
            String M03 = fg6.M0(2131742660, null);
            String M04 = fg6.M0(2131742659, null);
            yfc L2 = yfc.L(oyc.class);
            L2.k = 2131232860;
            L2.m = M03;
            L2.n = M04;
            arrayList.add(L2);
            String M05 = fg6.M0(2131742775, null);
            String M06 = fg6.M0(2131742774, null);
            yfc L3 = yfc.L(oyc.class);
            L3.k = 2131232864;
            L3.m = M05;
            L3.n = M06;
            arrayList.add(L3);
            arrayList.add(yfc.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && D.A() > 500000000) {
                arrayList.add(yfc.k(this.i0));
            }
            arrayList.add(yfc.r(this.t0, true));
        }
        db6 db6Var = this.f0;
        if (db6Var != null) {
            this.h0 = false;
            db6Var.animate().cancel();
            this.f0.setAlpha(0.0f);
            this.f0.setVisibility(4);
        }
    }

    public final void Z0() {
        boolean z;
        c D = c.D(this.currentAccount);
        m1();
        g61 g61Var = this.K0;
        if (D.P() && D.e()) {
            z = true;
        } else {
            z = false;
        }
        g61Var.setEnabled(z);
        if (!D.P()) {
            this.B0.setText(J0(0));
            this.C0.setText(J0(1));
            return;
        }
        long A = D.A();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.Z0 == null) {
            this.Z0 = new SpannableString("G");
            kyc kycVar = this.e;
            kycVar.getClass();
            hzc hzcVar = new hzc(kycVar);
            this.D0 = hzcVar;
            SpannableString spannableString = this.Z0;
            spannableString.setSpan(hzcVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.Z0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) jzc.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) fg6.M0(2131749280, null));
        nyc nycVar = this.E0;
        nyc nycVar2 = nycVar;
        if (nycVar == null) {
            ?? characterStyle = new CharacterStyle();
            characterStyle.a = -9577217;
            this.E0 = characterStyle;
            nycVar2 = characterStyle;
        }
        spannableStringBuilder.setSpan(nycVar2, length, spannableStringBuilder.length(), 33);
        this.B0.setText(spannableStringBuilder);
        CharSequence q = c.D(this.currentAccount).q(A, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        ao aoVar = this.C0;
        if (isEmpty) {
            aoVar.setText(J0(1));
        } else {
            aoVar.setText(q);
        }
        c1(this.F0);
        o75.c(this.currentAccount).g(false);
        k1();
        w65 w65Var = this.M0;
        if (w65Var != null && !w65Var.h && !w65Var.i && w65Var.m == null) {
            w65Var.e();
        }
        String y = D.y();
        if (!TextUtils.isEmpty(y)) {
            this.e.setCardNumber(n0(y.toUpperCase()));
        }
    }

    @Override
    public final CharSequence a0() {
        return fg6.M0(2131742517, null);
    }

    public final void a1() {
        float[] fArr;
        float[] fArr2;
        float f;
        Rect rect = this.H;
        if (!rect.isEmpty() && this.E.isAttachedToWindow()) {
            kyc kycVar = this.e;
            mxb mxbVar = this.F;
            Matrix matrix = this.I;
            if (kycVar.g(mxbVar, matrix)) {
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
                mxb mxbVar2 = this.F;
                int[] iArr = this.P;
                mxbVar2.getLocationInWindow(iArr);
                View view = this.E;
                int[] iArr2 = this.O;
                view.getLocationInWindow(iArr2);
                this.e.i(this.F0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float h = iq1.h(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = i4 << 1;
                    float T1 = ul.T1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.F0);
                    float[] fArr3 = this.N;
                    fArr3[i5] = T1;
                    int i6 = i5 + 1;
                    fArr3[i6] = ul.T1(fArr2[i6], (fArr[i6] * 0.7826087f) + h, this.F0);
                }
                Matrix matrix2 = this.K;
                boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
                Matrix matrix3 = this.J;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.F.invalidate();
                }
                kyc kycVar2 = this.e;
                Matrix matrix4 = kycVar2.c;
                Matrix matrix5 = kycVar2.e;
                Matrix matrix6 = kycVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!kycVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        kycVar2.n = true;
                        kycVar2.O.invalidate();
                    }
                }
                float T12 = ul.T1(1.0f, 1.0952381f, this.F0);
                this.C0.setPivotX(0.0f);
                this.C0.setPivotY(0.0f);
                this.C0.setScaleX(T12);
                this.C0.setScaleY(T12);
            }
        }
    }

    @Override
    public final void b0(yfc yfcVar, View view) {
        w65 w65Var;
        Object obj = yfcVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            M0((TL_wallet.nftItem) obj);
        } else if (yfcVar.d == -10001 && (w65Var = this.M0) != null) {
            w65Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            L0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) yfcVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void b1() {
        mxb mxbVar;
        float i;
        boolean z;
        float f;
        kyc kycVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f2;
        float height;
        kyc kycVar2;
        if (this.a != null && this.e != null && this.A0 != null && this.E != null && (mxbVar = this.F) != null && this.simpleActionBar != null) {
            mxbVar.bringToFront();
            View m = this.a.g3.m(this.h);
            ya yaVar = this.a;
            if (m == null) {
                if (yaVar.g3.K0() > this.h) {
                    i = 1.0f;
                } else {
                    i = 0.0f;
                }
            } else {
                i = Utilities.i((yaVar.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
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
                f = Math.max(0.0f, (m.getHeight() / 2.0f) + ul.M(24.0f)) * this.F0;
            } else {
                f = 0.0f;
            }
            float T1 = ul.T1(1.0f, 0.8f, this.F0);
            this.e.setPivotX(kycVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(T1);
            this.e.setScaleY(T1);
            this.e.setAlpha(1.0f - Utilities.l(ul.z1(i, 0.75f, 1.0f)));
            kyc kycVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            kycVar3.setVisibility(i2);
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
                float M = ul.M(4.0f) + this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]);
                float f5 = 1.0f - f3;
                if (z3) {
                    height = 0.0f;
                } else {
                    height = this.e.getHeight() * 0.35f;
                }
                float f6 = M - (f5 * height);
                if (z3) {
                    f6 = ez6.d(0.9f - f4, this.e.getHeight(), 2.0f, f6);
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
                        ul.r(this.T0);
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
                    width = ul.T1(width, width2, l);
                    f6 = ul.T1(f6, y, l);
                    f4 = ul.T1(f4, 1.0f, l);
                    f3 = ul.T1(f3, 1.0f, l);
                }
                this.e.setPivotX(kycVar2.getWidth() * 0.5f);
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
                ul.D2(this.A0);
                this.G = z2;
                if (z2) {
                    this.F.addView(this.A0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                    this.A0.layout(0, 0, rect.width(), rect.height());
                    a1();
                } else {
                    kyc kycVar4 = this.e;
                    kycVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = kycVar4.N;
                    ul.D2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    gzc gzcVar = kycVar4.P;
                    gzcVar.setScaleX(1.0f);
                    gzcVar.setScaleY(1.0f);
                    kycVar4.F.addView(linearLayout2, kycVar4.Q);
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
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f7) * (-ul.M(8.0f)));
            }
        }
    }

    @Override
    public final boolean c0(yfc yfcVar, View view) {
        a1d a1dVar;
        if ((view instanceof o0d) && (a1dVar = this.p0) != null) {
            a1dVar.T((o0d) view);
            return true;
        }
        return false;
    }

    public final void c1(float f) {
        int themedColor = getThemedColor(svb.G6);
        this.B0.setTextColor(ul.d2(f, -1, themedColor));
        ao aoVar = this.C0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = qo2.f(fArr[8], p0d.p(-7868417, 0, fArr), p0d.p(-7868417, 3, fArr));
        }
        aoVar.setTextColor(ul.d2(f, i, qo2.o(themedColor, 143)));
        hzc hzcVar = this.D0;
        if (hzcVar != null) {
            hzcVar.y = ul.d2(f, -1, getThemedColor(svb.Di));
        }
        nyc nycVar = this.E0;
        if (nycVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = qo2.f(fArr2[8], p0d.p(-9577217, 0, fArr2), p0d.p(-9577217, 3, fArr2));
            }
            nycVar.a = qo2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    @Override
    public final boolean canBeginSlide() {
        a1d a1dVar = this.p0;
        if ((a1dVar == null || !a1dVar.q0) && super.canBeginSlide()) {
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
        syc sycVar = this.y0;
        if (sycVar != null) {
            sycVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        mhc[] mhcVarArr = this.z0;
        mhcVarArr[0] = null;
        mhcVarArr[1] = null;
        w65 w65Var = this.M0;
        if (w65Var != null && !w65Var.a.isEmpty()) {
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
        a1d a1dVar = this.p0;
        if (a1dVar != null) {
            a1dVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        jh6 jh6Var = new jh6(this, context);
        jh6Var.addView(createView, n0f.c(-1.0f, -1));
        this.fragmentView = jh6Var;
        qwb.h(svb.a7, getResourceProvider(), jh6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        gta D = this.simpleActionBar.D();
        hta a = D.a(2, 2131232702);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final wyc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wyc wycVar = this.b;
                switch (b) {
                    case 0:
                        wycVar.Q0();
                        return;
                    case 1:
                        wycVar.presentFragment(new lfc(6, null));
                        return;
                    case 2:
                        wycVar.C0();
                        return;
                    case 3:
                        wycVar.D0();
                        return;
                    default:
                        wycVar.E0();
                        return;
                }
            }
        });
        hta a2 = D.a(1, 2131231250);
        a2.setOnClickListener(new j05(this, context, a2, (byte) 26));
        txc txcVar = new txc(this, context, (byte) 1);
        this.S = txcVar;
        txcVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(4.0f));
        hyc hycVar = new hyc(this, context);
        this.T = hycVar;
        hycVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new dxc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(fg6.M0(2131742462, null));
        this.U = l0(this.V, new dxc(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = l0(textView2, new dxc(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = l0(textView3, new dxc(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = l0(textView4, new dxc(this, (byte) 2));
        this.c0 = new w2d(context, getResourceProvider(), new dxc(this, (byte) 3), new dxc(this, (byte) 4));
        this.S.addView(this.T, n0f.c(-2.0f, -1));
        db6 db6Var = new db6(context, null);
        this.f0 = db6Var;
        this.h0 = false;
        db6Var.setAlpha(0.0f);
        db6 db6Var2 = this.f0;
        int i = svb.z6;
        qwb.X(db6Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(Y0(fg6.M0(2131742520, null), svb.Xc, this.resourceProvider, new eh1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, n0f.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        iyc iycVar = new iyc(this, context, (byte) 0);
        this.g0 = iycVar;
        iycVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = svb.d6;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = svb.i6;
        kg0 Z = svb.Z(themedColor, svb.v(themedColor2, getThemedColor(i3)), 16, 16);
        mwb M = qwb.M(i2);
        mwb p = qwb.p(i2, i3);
        nvb resourceProvider = getResourceProvider();
        frameLayout.setBackground(Z);
        qwb.j(frameLayout, Z, M, p, resourceProvider);
        this.i0.addView(this.j0, n0f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = ul.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232869);
        this.j0.addView(imageView, n0f.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        qwb.X(textView5, svb.q7, this.resourceProvider);
        gu2.q(16.0f, 1, 2131742617, textView5, null);
        this.j0.addView(textView5, n0f.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.j0.setOnClickListener(new View.OnClickListener(this) {
            public final wyc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wyc wycVar = this.b;
                switch (b) {
                    case 0:
                        wycVar.Q0();
                        return;
                    case 1:
                        wycVar.presentFragment(new lfc(6, null));
                        return;
                    case 2:
                        wycVar.C0();
                        return;
                    case 3:
                        wycVar.D0();
                        return;
                    default:
                        wycVar.E0();
                        return;
                }
            }
        });
        b7f.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, n0f.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, n0f.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        mxb mxbVar = new mxb(this, context);
        this.F = mxbVar;
        mxbVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        kyc kycVar = new kyc(this, context);
        this.e = kycVar;
        kycVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final wyc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wyc wycVar = this.b;
                switch (b) {
                    case 0:
                        wycVar.Q0();
                        return;
                    case 1:
                        wycVar.presentFragment(new lfc(6, null));
                        return;
                    case 2:
                        wycVar.C0();
                        return;
                    case 3:
                        wycVar.D0();
                        return;
                    default:
                        wycVar.E0();
                        return;
                }
            }
        });
        this.a.E2.b.add(this.x);
        iyc iycVar2 = new iyc(this, context, (byte) 1);
        this.f = iycVar2;
        iycVar2.setImportantForAccessibility(2);
        lyc lycVar = new lyc(this, context);
        this.n = lycVar;
        lycVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, n0f.c(-2.0f, -1));
        jh6Var.addView(this.n, n0f.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(ijc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        gwb gwbVar = new gwb((byte) 24, context, this);
        this.H0 = gwbVar;
        gwbVar.setOrientation(0);
        this.H0.setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(12.0f));
        g61 g61Var = new g61(this.resourceProvider, context, true);
        g61Var.setRoundRadius(24);
        this.J0 = g61Var;
        g61Var.setText(fg6.M0(2131742797, null));
        this.H0.addView(this.J0, n0f.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) {
            public final wyc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wyc wycVar = this.b;
                switch (b) {
                    case 0:
                        wycVar.Q0();
                        return;
                    case 1:
                        wycVar.presentFragment(new lfc(6, null));
                        return;
                    case 2:
                        wycVar.C0();
                        return;
                    case 3:
                        wycVar.D0();
                        return;
                    default:
                        wycVar.E0();
                        return;
                }
            }
        });
        g61 g61Var2 = new g61(this.resourceProvider, context, true);
        g61Var2.setRoundRadius(24);
        this.K0 = g61Var2;
        g61Var2.setText(fg6.M0(2131742595, null));
        this.K0.setEnabled(c.D(this.currentAccount).e());
        this.K0.setOnClickListener(new View.OnClickListener(this) {
            public final wyc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wyc wycVar = this.b;
                switch (b) {
                    case 0:
                        wycVar.Q0();
                        return;
                    case 1:
                        wycVar.presentFragment(new lfc(6, null));
                        return;
                    case 2:
                        wycVar.C0();
                        return;
                    case 3:
                        wycVar.D0();
                        return;
                    default:
                        wycVar.E0();
                        return;
                }
            }
        });
        this.H0.addView(this.K0, n0f.m(1.0f, 0, 48, 4, 0, 0));
        d1(this.e.getStickerStyle());
        this.L0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        a1d a1dVar2 = new a1d(this, this.e, new bec(this, jh6Var, (byte) 4), null);
        this.p0 = a1dVar2;
        jh6Var.addView(a1dVar2, n0f.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new txc(this, context, (byte) 0);
        os1 os1Var = new os1(this, context, this.resourceProvider, (byte) 10);
        this.x0 = os1Var;
        os1Var.setAllowDisallowInterceptTouch(false);
        this.x0.setAdapter(new eo0((byte) 11, context, this));
        this.glassEngine.c(this.x0);
        sqc k = this.x0.k(-2, true);
        this.m0 = k;
        k.h(i, svb.G6, i, i3, i2);
        hh0 baseSimpleGlass = getBaseSimpleGlass();
        rm0 l = c2e.l(this.resourceProvider);
        sqc sqcVar = this.m0;
        lm0 c = baseSimpleGlass.c.c(sqcVar, null, false);
        c.q(l);
        c.s(ul.M(20.0f));
        sqcVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(ul.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        o1d o1dVar = new o1d(context, this.m0, this.resourceProvider, new hxc(this, (byte) 0), new hxc(this, (byte) 1), new hxc(this, (byte) 2));
        this.o0 = o1dVar;
        o1dVar.setClipChildren(false);
        o1d o1dVar2 = this.o0;
        lm0 c2 = baseSimpleGlass.c.c(o1dVar2, null, false);
        c2.q(l);
        c2.s(ul.M(20.0f));
        o1dVar2.y = c2;
        o1dVar2.invalidate();
        this.n0.addView(this.o0, n0f.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        j1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        a1d a1dVar3 = this.p0;
        if (a1dVar3 != null) {
            childCount = viewGroup.indexOfChild(a1dVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, n0f.e(-1, 40, 48));
        R0(this.l0);
        w65 w65Var2 = this.M0;
        if (w65Var2 != null) {
            this.p0.a0(w65Var2);
        }
        this.a.j(new y6b(this, (byte) 12));
        hhc hhcVar = this.a.h3;
        hhcVar.r = false;
        hhcVar.O(false);
        syc sycVar2 = new syc(this);
        this.y0 = sycVar2;
        sycVar2.b(this.a);
        Z0();
        this.L0.i();
        this.simpleActionBar.post(new dxc(this, (byte) 15));
        this.a.post(new dxc(this, (byte) 16));
        return this.fragmentView;
    }

    public final void d1(float[] fArr) {
        boolean z;
        float f;
        int n;
        if (this.J0 != null && this.K0 != null) {
            float f2 = p0d.j(getThemedColor(svb.a7))[0];
            if (f2 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int themedColor = getThemedColor(svb.Di);
            float f3 = 0.0f;
            if (fArr != null && fArr.length >= 18) {
                int[] iArr = new int[2];
                for (int i = 0; i < 2; i++) {
                    int i2 = i << 2;
                    float f4 = fArr[i2 + 10];
                    if (f4 < 0.0f) {
                        n = themedColor;
                    } else {
                        n = p0d.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
                    }
                    iArr[i] = n;
                }
                themedColor = qo2.f(fArr[8], iArr[0], iArr[1]);
            }
            if (z) {
                f3 = f2 + 0.25f;
                f = 1.0f;
            } else {
                f = f2 - 0.2f;
            }
            float[] j = p0d.j(themedColor);
            float f5 = j[0];
            int i3 = -16777216;
            if (f5 < f3 || f5 > f) {
                themedColor = (themedColor & (-16777216)) | (p0d.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
            }
            if (themedColor != this.W0) {
                this.W0 = themedColor;
                if (qo2.h(themedColor) <= 0.550000011920929d) {
                    i3 = getThemedColor(svb.Hi);
                }
                g61[] g61VarArr = {this.J0, this.K0};
                for (int i4 = 0; i4 < 2; i4++) {
                    g61 g61Var = g61VarArr[i4];
                    g61Var.setColor(themedColor);
                    g61Var.setTextColor(i3);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ya yaVar;
        hhc hhcVar;
        if (i2 == this.currentAccount) {
            if (i == yt7.e4 && this.B0 != null) {
                Z0();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == yt7.B3) {
                m1();
            } else if (i == yt7.g4) {
                k1();
            } else if (i == yt7.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        ya yaVar2 = this.a;
                        if (yaVar2 != null && (hhcVar = yaVar2.h3) != null) {
                            hhcVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new sc((byte) 0), new x6b(this, (byte) 12));
            } else if (i == yt7.f4 && objArr.length > 0) {
                Object obj2 = objArr[0];
                b bVar = this.L0;
                if (obj2 == bVar && (yaVar = this.a) != null && yaVar.h3 != null) {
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
        ya yaVar = this.a;
        if (yaVar != null && this.e != null) {
            float b = yaVar.E2.b(1);
            float min = Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f));
            this.e.setAdditionalTilt(Math.max(0.0f, (this.F0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.F0))) * 90.0f) - 10.0f)) + min);
            this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.F0, 0.33000001311302185d)));
        }
    }

    public final void f1(boolean z) {
        boolean T0 = T0();
        ya yaVar = this.a;
        mhc[] mhcVarArr = this.z0;
        if (yaVar != null && this.w0 != T0) {
            this.w0 = T0;
            yaVar.G0();
            for (mhc mhcVar : mhcVarArr) {
                if (mhcVar != null) {
                    mhcVar.G0();
                }
            }
            this.a.h3.O(false);
            this.a.g3.g1(0, 0);
            this.a.post(new dxc(this, (byte) 16));
        }
        if (!T0) {
            for (mhc mhcVar2 : mhcVarArr) {
                if (mhcVar2 != null) {
                    g1(mhcVar2, z);
                }
            }
            txc txcVar = this.t0;
            if (txcVar != null) {
                txcVar.post(new dxc(this, (byte) 8));
                this.t0.post(new dxc(this, (byte) 9));
            }
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        mhc mhcVar = this.z0[i];
        if (mhcVar != null) {
            ya yaVar = this.a;
            if (yaVar != null) {
                i2 = yaVar.getPaddingTop();
            } else {
                i2 = 0;
            }
            int i6 = i2 + this.u0;
            if (i == 1) {
                i3 = ul.M(4.0f);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            ya yaVar2 = this.a;
            if (yaVar2 != null) {
                i4 = yaVar2.getPaddingBottom();
            } else {
                i4 = 0;
            }
            if (i == 1) {
                i5 = ul.M(12.0f);
            } else {
                i5 = 0;
            }
            int i8 = i4 + i5;
            if (mhcVar.getPaddingTop() != i7 || mhcVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = mhcVar.canScrollVertically(-1);
                if (i == 1) {
                    mhcVar.setPadding(ul.M(9.0f), i7, ul.M(9.0f), i8);
                } else {
                    mhcVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    mhcVar.g3.g1(0, 0);
                }
            }
        }
    }

    public final void i0(boolean z) {
        float f;
        long j;
        n63 n63Var;
        ul.r(this.T0);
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
            n63Var = new n63(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            n63Var = new n63(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(n63Var);
        this.S0.addUpdateListener(new gxc(this, (byte) 1));
        this.S0.addListener(new xwc(this, (byte) 1));
        this.S0.start();
    }

    public final void i1() {
        View view;
        boolean z;
        int i;
        txc txcVar;
        if (this.n0 != null) {
            boolean v0 = v0();
            if (this.v0 != v0 && (txcVar = this.t0) != null) {
                this.v0 = v0;
                txcVar.invalidate();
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
            ata ataVar = this.simpleActionBar;
            if (ataVar != null) {
                i2 = ataVar.getHeight();
            }
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + ul.M(2.0f);
                this.n0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + ul.M(2.0f);
                float M = (ul.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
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
        ata ataVar;
        if (this.F != null && (ataVar = this.simpleActionBar) != null && (ataVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.F.getParent() != this.simpleActionBar) {
                ul.D2(this.F);
                this.simpleActionBar.addView(this.F, n0f.c(56.0f, -1));
            }
            this.F.bringToFront();
            this.F.post(new dxc(this, (byte) 16));
        }
    }

    public final void j1() {
        o1d o1dVar = this.o0;
        if (o1dVar != null && this.x0 != null && o1dVar.x != 0.0f) {
            o1dVar.x = 0.0f;
            o1dVar.c.setVisibility(8);
            o1dVar.invalidate();
        }
    }

    public final void k1() {
        ya yaVar;
        hhc hhcVar;
        w2d w2dVar;
        o75 c = o75.c(this.currentAccount);
        boolean U0 = U0();
        if (U0 && (w2dVar = this.c0) != null) {
            w2dVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        m1();
        if (U0 != this.d0 && (yaVar = this.a) != null && (hhcVar = yaVar.h3) != null) {
            hhcVar.O(true);
        }
    }

    public final FrameLayout l0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(ul.M(16.0f), ul.M(14.0f), ul.M(16.0f), ul.M(14.0f));
        int i = svb.i6;
        kg0 f0 = svb.f0(getThemedColor(i), 2, -1);
        mwb M = qwb.M(i);
        nvb resourceProvider = getResourceProvider();
        frameLayout.setBackground(f0);
        qwb.j(frameLayout, f0, null, M, resourceProvider);
        qwb.X(textView, svb.G6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(19);
        frameLayout.addView(textView, n0f.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        qwb.s(imageView, svb.z6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, n0f.e(-2, -2, 21));
        frameLayout.setOnClickListener(new hn3(runnable, (byte) 10));
        textView.setDuplicateParentStateEnabled(true);
        b7f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, n0f.o(-1, -2));
        return frameLayout;
    }

    public final void l1() {
        o75 c;
        TL_wallet.walletStakingInfo b;
        CharSequence V;
        dxc dxcVar = this.e0;
        ul.r(dxcVar);
        if (this.b0 != null && (b = (c = o75.c(this.currentAccount)).b()) != null && b.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            ro2 ro2Var = new ro2(2131231962, 0);
            ro2Var.d = false;
            spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
            spannableStringBuilder.setSpan(new lr4(svb.Di, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int k = c.k();
            TextView textView = this.b0;
            if (k > 0) {
                V = fg6.V(null, null, 2131742530, spannableStringBuilder, o75.a(k));
            } else {
                V = fg6.V(null, null, 2131742529, spannableStringBuilder);
            }
            textView.setText(V);
            if (k > 0) {
                ul.f3(dxcVar, 1000L);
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
        hyc hycVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = D.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(D.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        hycVar.j(frameLayout, z2, z);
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
                a75 a75Var = (a75) obj;
                if (!a75Var.e) {
                    long j2 = a75Var.c;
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
            this.X.setText(q0(2131742654, j));
        }
        this.T.j(this.W, z3, z);
        long j3 = x4b.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.Z.setText(q0(2131742692, j3));
        }
        this.T.j(this.Y, z4, z);
        TL_wallet.walletStakingInfo b = o75.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            z5 = true;
        }
        l1();
        this.T.j(this.a0, z5, z);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        m69 m69Var = this.V0;
        if (m69Var != null) {
            if (z) {
                m69Var.e();
            }
            return false;
        }
        o1d o1dVar = this.o0;
        if (o1dVar != null && o1dVar.E) {
            if (z) {
                o1dVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        syc sycVar = this.y0;
        if (sycVar != null) {
            sycVar.c();
        }
        ya yaVar = this.a;
        if (yaVar != null) {
            yaVar.G0();
        }
        mhc r0 = r0();
        if (r0 != null) {
            r0.G0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (yyc.k0.compareAndSet(false, true)) {
            yyc.l0.postRunnable(new eh1(context, (byte) 27));
        }
        getNotificationCenter().b(this, yt7.e4);
        getNotificationCenter().b(this, yt7.B3);
        getNotificationCenter().b(this, yt7.f4);
        getNotificationCenter().b(this, yt7.g4);
        getNotificationCenter().b(this, yt7.s0);
        c D = c.D(this.currentAccount);
        w65 B = D.B();
        this.M0 = B;
        dxc dxcVar = this.O0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(dxcVar)) {
            arrayList.add(dxcVar);
        }
        kn3 kn3Var = this.c1;
        if (kn3Var != null) {
            kn3Var.run();
        }
        int i = D.F;
        D.F = i + 1;
        HashSet hashSet = D.G;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            D.d0();
        }
        this.c1 = new kn3(D, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new sc((byte) 0), new x6b(this, (byte) 12));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        m69 m69Var = this.V0;
        if (m69Var != null) {
            m69Var.g();
            ul.D2(this.V0);
            this.V0 = null;
        }
        ul.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        a1d a1dVar = this.p0;
        if (a1dVar != null) {
            a1dVar.p();
        }
        kyc kycVar = this.e;
        if (kycVar != null) {
            kycVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        w65 w65Var = this.M0;
        if (w65Var != null) {
            w65Var.d.remove(this.O0);
        }
        X0();
        syc sycVar = this.y0;
        if (sycVar != null) {
            sycVar.b(null);
        }
        getNotificationCenter().n(this, yt7.e4);
        getNotificationCenter().n(this, yt7.B3);
        getNotificationCenter().n(this, yt7.f4);
        getNotificationCenter().n(this, yt7.g4);
        getNotificationCenter().n(this, yt7.s0);
        ul.r(this.e0);
        ul.D2(this.F);
        b bVar = this.L0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        kn3 kn3Var = this.c1;
        if (kn3Var != null) {
            kn3Var.run();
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
        db6 db6Var = this.f0;
        if (db6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) db6Var.getLayoutParams();
            layoutParams.bottomMargin = ul.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        m69 m69Var = this.V0;
        if (m69Var != null) {
            m69Var.g();
            ul.D2(this.V0);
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
            alertDialog$Builder.a.U = ul.U2(fg6.M0(2131746178, null));
            alertDialog$Builder.j(fg6.M0(2131746975, null), new exc(this));
            alertDialog$Builder.g(fg6.M0(2131751730, null), null);
            int i2 = svb.L5;
            alertDialog$Builder.l(2131624120, 72, svb.x0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ata ataVar = this.simpleActionBar;
        if (ataVar != null) {
            ataVar.post(new dxc(this, (byte) 15));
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
            kyc kycVar = this.e;
            if (kycVar != null && this.J0 != null && this.K0 != null) {
                d1(kycVar.getStickerStyle());
            }
            db6 db6Var = this.f0;
            if (db6Var != null) {
                db6Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            hyc hycVar = this.T;
            if (hycVar != null) {
                hycVar.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ata ataVar = this.simpleActionBar;
        if (ataVar != null && ataVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.P0 = view2;
            view2.setOutlineProvider(null);
            this.P0.setTranslationZ(ul.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.n0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.n0));
            }
            frameLayout.addView(this.P0, indexOfChild, n0f.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().b(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        ata ataVar2 = this.simpleActionBar;
        if (ataVar2 != null) {
            ataVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(ul.M(20.0f));
        }
        getBaseSimpleGlass().o = new ps0(this, (byte) 12);
    }

    public final CharSequence q0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        ro2 ro2Var = new ro2(2131231962, 0);
        ro2Var.d = false;
        spannableStringBuilder.setSpan(ro2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new lr4(svb.Di, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return fg6.V(null, null, i, spannableStringBuilder);
    }

    public final mhc r0() {
        View currentView;
        if (t0()) {
            os1 os1Var = this.x0;
            if (os1Var == null) {
                currentView = null;
            } else {
                currentView = os1Var.getCurrentView();
            }
            if (currentView instanceof mhc) {
                return (mhc) currentView;
            }
        }
        return null;
    }

    public final boolean t0() {
        txc txcVar;
        if (!this.w0 && (txcVar = this.t0) != null && txcVar.isAttachedToWindow()) {
            ViewParent parent = this.t0.getParent();
            ya yaVar = this.a;
            if (parent == yaVar.g3.m(yaVar.h3.E.size() - 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean u0() {
        View m;
        ya yaVar = this.a;
        if (yaVar != null && (m = yaVar.g3.m(this.h)) != null && this.G0 < 0.5f && m.getBottom() > this.a.getPaddingTop()) {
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
        txc txcVar = this.t0;
        if (txcVar != null && this.a != null && (txcVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final void y0(Context context, hta htaVar, View view) {
        boolean z;
        c D = c.D(this.currentAccount);
        final sy5 L = sy5.L(this, view);
        L.d0(0.0f, -ul.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        sy5 M = L.M();
        M.b(2131231246, fg6.M0(2131742785, null), new uo1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        jxc jxcVar = new jxc(this, linearLayout, D, L, (byte) 0);
        M.r(scrollView, n0f.o(-1, 350));
        L.b(2131232848, fg6.M0(2131742741, null), new oyb(jxcVar, L, M, (byte) 25), false);
        c8 B = L.B();
        v63 v63Var = D.h;
        String i = v63Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131748523, null));
            spannableStringBuilder.setSpan(new of6(ul.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (v63Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final jxc jxcVar2 = new jxc(D, new boolean[]{z}, B, jxcVar);
        this.Y0.add(jxcVar2);
        jxcVar.run();
        L.b(2131232866, fg6.M0(2131747332, null), new Runnable(this) {
            public final wyc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                sy5 sy5Var = L;
                wyc wycVar = this.b;
                wycVar.getClass();
                switch (b) {
                    case 0:
                        sy5Var.v();
                        wycVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        sy5Var.v();
                        wycVar.presentFragment(new j1d());
                        return;
                    case 2:
                        sy5Var.v();
                        wycVar.presentFragment(new jhc());
                        return;
                    default:
                        sy5Var.v();
                        wyc.N0(wycVar.getParentActivity(), wycVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232859, fg6.M0(2131742672, null), new Runnable(this) {
            public final wyc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                sy5 sy5Var = L;
                wyc wycVar = this.b;
                wycVar.getClass();
                switch (b) {
                    case 0:
                        sy5Var.v();
                        wycVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        sy5Var.v();
                        wycVar.presentFragment(new j1d());
                        return;
                    case 2:
                        sy5Var.v();
                        wycVar.presentFragment(new jhc());
                        return;
                    default:
                        sy5Var.v();
                        wyc.N0(wycVar.getParentActivity(), wycVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232839, fg6.M0(2131742749, null), new Runnable(this) {
            public final wyc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                sy5 sy5Var = L;
                wyc wycVar = this.b;
                wycVar.getClass();
                switch (b) {
                    case 0:
                        sy5Var.v();
                        wycVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        sy5Var.v();
                        wycVar.presentFragment(new j1d());
                        return;
                    case 2:
                        sy5Var.v();
                        wycVar.presentFragment(new jhc());
                        return;
                    default:
                        sy5Var.v();
                        wyc.N0(wycVar.getParentActivity(), wycVar.getResourceProvider());
                        return;
                }
            }
        }, !D.g.d.isEmpty());
        L.k();
        L.b(2131232852, fg6.M0(2131742460, null), new Runnable(this) {
            public final wyc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                sy5 sy5Var = L;
                wyc wycVar = this.b;
                wycVar.getClass();
                switch (b) {
                    case 0:
                        sy5Var.v();
                        wycVar.presentFragment(PasscodeActivity.n0());
                        return;
                    case 1:
                        sy5Var.v();
                        wycVar.presentFragment(new j1d());
                        return;
                    case 2:
                        sy5Var.v();
                        wycVar.presentFragment(new jhc());
                        return;
                    default:
                        sy5Var.v();
                        wyc.N0(wycVar.getParentActivity(), wycVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        jta simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(ul.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ata ataVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                jta menuOverlay = ataVar.getMenuOverlay();
                if (menuOverlay != null && htaVar.getParent() == ataVar.d) {
                    menuOverlay.f(ataVar, htaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new fy0(simpleMenuOverlay, (byte) 3);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final wyc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            jxc jxcVar3 = jxcVar2;
                            wyc wycVar = this.b;
                            switch (b) {
                                case 0:
                                    wycVar.Y0.remove(jxcVar3);
                                    return;
                                default:
                                    wycVar.Y0.remove(jxcVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final wyc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                jxc jxcVar3 = jxcVar2;
                wyc wycVar = this.b;
                switch (b) {
                    case 0:
                        wycVar.Y0.remove(jxcVar3);
                        return;
                    default:
                        wycVar.Y0.remove(jxcVar3);
                        return;
                }
            }
        };
        L.c0();
    }

    public final void z0() {
        q11.u(getParentActivity(), c.D(this.currentAccount).j);
    }
}
