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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_fragment_getCollectibleInfo;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class ycd extends ltc implements r28 {
    public static Typeface h1;
    public eu1 A0;
    public tcd B0;
    public LinearLayout D0;
    public kp E0;
    public kp F0;
    public idd G0;
    public View H;
    public ocd H0;
    public b9c I;
    public float I0;
    public boolean J;
    public float J0;
    public r7c K0;
    public float L0;
    public d81 M0;
    public d81 N0;
    public b O0;
    public pe5 P0;
    public boolean Q0;
    public View S0;
    public float T0;
    public float U0;
    public ubd V;
    public ValueAnimator V0;
    public icd W;
    public FrameLayout X;
    public c4b X0;
    public TextView Y;
    public dg9 Y0;
    public FrameLayout Z;
    public int Z0;
    public TextView a0;
    public FrameLayout b0;
    public TextView c0;
    public SpannableString c1;
    public FrameLayout d0;
    public boolean d1;
    public lcd e;
    public TextView e0;
    public boolean e1;
    public jcd f;
    public bhd f0;
    public l53 f1;
    public boolean g0;
    public i4b g1;
    public int h;
    public tj6 i0;
    public jcd j0;
    public boolean k0;
    public FrameLayout l0;
    public FrameLayout m0;
    public mcd n;
    public boolean o0;
    public n4d p0;
    public FrameLayout q0;
    public int r;
    public ufd r0;
    public boolean s;
    public dfd s0;
    public float u0;
    public ValueAnimator v0;
    public ubd w0;
    public int x0;
    public FrameLayout y;
    public boolean y0;
    public boolean z0;
    public final l2b w = new l2b(this, (byte) 17);
    public final a04 x = new a04(this, (byte) 3);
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
    public final gbd h0 = new gbd(this, (byte) 5);
    public int n0 = 0;
    public String t0 = "";
    public final ptc[] C0 = new ptc[2];
    public final gbd R0 = new gbd(this, (byte) 6);
    public final gbd W0 = new gbd(this, (byte) 7);
    public final CharSequence[] a1 = new CharSequence[2];
    public final HashSet b1 = new HashSet();

    public static Typeface A0(Context context) {
        Typeface typeface = h1;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                bm.e();
                Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                h1 = build;
                return build;
            }
            Typeface r1 = cn.r1("fonts/rmono.ttf");
            h1 = r1;
            return r1;
        }
        return typeface;
    }

    public static boolean E0(String str) {
        if (str != null) {
            if ("t.me".equalsIgnoreCase(str) || "telegram.me".equalsIgnoreCase(str) || "telegram.dog".equalsIgnoreCase(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean F0(Uri uri) {
        String scheme = uri.getScheme();
        if (!"ton".equalsIgnoreCase(scheme) && !"tc".equalsIgnoreCase(scheme)) {
            if (("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && E0(uri.getHost())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && z1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    public static void V0(Context context, int i, TL_wallet.walletTransaction wallettransaction, xwc xwcVar, vwc vwcVar, byte[] bArr, pk2 pk2Var, z6c z6cVar) {
        TL_wallet.nftItem nftitem;
        String str;
        az7[] az7VarArr;
        View[] viewArr;
        vwc vwcVar2;
        LinearLayout r0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                ndb ndbVar = new ndb(context, i, 0L, z6cVar, null);
                ndbVar.j3 = wallettransaction;
                c98 c = c98.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                ndbVar.Z1.setStatusPill(str);
                ndbVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                ndbVar.show();
                return;
            }
        }
        boolean z = true;
        az7[] az7VarArr2 = new az7[1];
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
        if (xwcVar == null && pk2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232760).getPadding(rect);
            viewArr = viewArr2;
            ?? xbdVar = new xbd(context, z6cVar, arrayList, J, i, rect, viewArr);
            xbdVar.setPosition(i2);
            az7VarArr = az7VarArr2;
            xbdVar.setAdapter(new ybd(arrayList, context, z6cVar, rect, i, az7VarArr2));
            vwcVar2 = vwcVar;
            r0 = xbdVar;
        } else {
            az7VarArr = az7VarArr2;
            viewArr = viewArr2;
            vwcVar2 = vwcVar;
            r0 = r0(context, i, wallettransaction, xwcVar, vwcVar, bArr, pk2Var, z6cVar, az7VarArr, false);
        }
        az7[] az7VarArr3 = az7VarArr;
        zbd zbdVar = new zbd(context, r0, z6cVar, r0, viewArr, context);
        az7VarArr3[0] = zbdVar;
        if ((r0 instanceof o4d) && vwcVar2 != null) {
            zbdVar.m(new l9d(vwcVar2, wallettransaction, (byte) 7));
        }
        az7 az7Var = az7VarArr3[0];
        if (xwcVar == null) {
            z = false;
        }
        az7Var.r0(z);
        az7 az7Var2 = az7VarArr3[0];
        az7Var2.U0 = false;
        az7Var2.show();
    }

    public static void X0(Context context, z6c z6cVar) {
        h01 h = hd9.h(1, z6cVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cn.M(16.0f);
        int i = d7c.b5;
        Drawable Z = d7c.Z(M, d7c.u0(i, z6cVar));
        b8c M2 = f8c.M(i);
        frameLayout.setBackground(Z);
        f8c.j(frameLayout, Z, M2, null, z6cVar);
        frameLayout.setPadding(cn.M(36.0f), 0, cn.M(36.0f), cn.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, eff.c(-2.0f, -1));
        linearLayout.addView(new ded(160, context, false), eff.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131742539, null));
        f8c.X(textView, d7c.d5, z6cVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(cn.r1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView l = hd9.l(linearLayout, textView, eff.t(-1, -2, 1, 0, 0, 0, 6), context);
        l.setText(uo6.M0(2131742538, null));
        int i2 = d7c.t6;
        f8c.X(l, i2, z6cVar);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        l.setLineSpacing(cn.M(1.0f), 1.0f);
        linearLayout.addView(l, eff.t(-1, -2, 1, 0, 0, 0, 24));
        qcd qcdVar = new qcd(context, z6cVar);
        qcdVar.setPadding(cn.M(0.0f), cn.M(8.0f), cn.M(0.0f), cn.M(8.0f));
        qcdVar.a(2131232870, uo6.M0(2131742441, null), uo6.M0(2131742440, null));
        linearLayout.addView(qcdVar, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        qcd qcdVar2 = new qcd(context, z6cVar);
        qcdVar2.setPadding(cn.M(0.0f), cn.M(8.0f), cn.M(0.0f), cn.M(8.0f));
        qcdVar2.a(2131232868, uo6.M0(2131742510, null), uo6.M0(2131742509, null));
        linearLayout.addView(qcdVar2, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        qcd qcdVar3 = new qcd(context, z6cVar);
        qcdVar3.setPadding(cn.M(0.0f), cn.M(8.0f), cn.M(0.0f), cn.M(8.0f));
        qcdVar3.a(2131232872, uo6.M0(2131742626, null), uo6.M0(2131742625, null));
        linearLayout.addView(qcdVar3, eff.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        d81 g = bxb.g(24, z6cVar, context, true);
        g.setText(uo6.M0(2131742543, null));
        linearLayout.addView(g, eff.t(-1, 48, 1, 0, 0, 0, 0));
        slf.b(g, 0.02f, 1.1f);
        tj6 tj6Var = new tj6(context, null);
        f8c.X(tj6Var, i2, z6cVar);
        tj6Var.setTextSize(1, 13.0f);
        tj6Var.setGravity(17);
        tj6Var.setText(j1(uo6.M0(2131742366, null), d7c.Rc, z6cVar, new zi1(context, (byte) 26)));
        linearLayout.addView(tj6Var, eff.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.Q = frameLayout;
        h01[] h01VarArr = {h};
        h01VarArr[0].n0(true);
        h01VarArr[0].E();
        g.setOnClickListener(new g5(h01VarArr, (byte) 8));
        h01VarArr[0].show();
    }

    public static void Y0(int i, z6c z6cVar, Context context) {
        c F = c.F(i);
        if (F.R()) {
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                return;
            }
            Z0(context, i, A, true, null, z6cVar);
        }
    }

    public static void Z0(Context context, final int i, String str, final boolean z, final m98 m98Var, final z6c z6cVar) {
        int i2;
        final h01 h01Var = new h01(1, z6cVar, context, false);
        h01Var.o0(-12207881);
        h01Var.F(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new xcd());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, eff.f(-2.0f, -1, 55, cn.M(12.0f), cn.M(30.0f), cn.M(12.0f), cn.M(12.0f) + cn.n));
        wcd wcdVar = new wcd(context, str);
        if (!z) {
            wcdVar.b.setText(uo6.M0(2131746064, null));
        }
        linearLayout.addView(wcdVar, eff.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131742463, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(cn.M(1.0f), 1.0f);
        linearLayout.addView(textView, eff.t(-1, -2, 1, 24, 0, 24, 20));
        final d81 d81Var = new d81(null, context, true);
        d81Var.setRoundRadius(24);
        d81Var.setColor(-1);
        d81Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new nr2(2131232848, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) uo6.M0(2131742624, null));
        } else {
            nr2 nr2Var = new nr2(2131231970, 0);
            nr2Var.c(cn.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(nr2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) uo6.M0(2131742439, null));
        }
        d81Var.setText(spannableStringBuilder);
        linearLayout.addView(d81Var, eff.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            if (m98Var != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            d81Var.setVisibility(i2);
        }
        View l = pl4.l(context, 2131231278);
        l.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
        l.setContentDescription(uo6.M0(2131751964, null));
        slf.a(l);
        frameLayout.addView(l, eff.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        h01Var.Q = frameLayout;
        h01Var.w = true;
        h01Var.w0 = false;
        h01Var.x0 = false;
        h01Var.F(-12207881);
        l.setOnClickListener(new mi(h01Var, (byte) 7));
        wcdVar.f = new nz2(str, (byte) 8);
        h01Var.show();
        h01Var.t0(-12207881);
        cn.s3(h01Var, -12207881, false, null);
        cn.m3(h01Var, false);
        if (Build.VERSION.SDK_INT >= 29 && h01Var.getWindow() != null) {
            h01Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        d81Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z2 = z;
                h01 h01Var2 = h01Var;
                if (!z2) {
                    h01Var2.dismiss();
                    m98Var.run();
                    return;
                }
                d81 d81Var2 = d81Var;
                if (d81Var2.U) {
                    return;
                }
                d81Var2.setLoading(true);
                nbd nbdVar = new nbd(d81Var2, h01Var2, z6cVar, (byte) 0);
                int i3 = i;
                c F = c.F(i3);
                F.H0(new vcc(i3, nbdVar, F, (byte) 5));
            }
        });
    }

    public static SpannableStringBuilder j1(String str, int i, z6c z6cVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new jj1(i, z6cVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static android.widget.LinearLayout r0(final android.content.Context r37, int r38, org.telegram.tgnet.tl.TL_wallet.walletTransaction r39, defpackage.xwc r40, defpackage.vwc r41, byte[] r42, defpackage.pk2 r43, final defpackage.z6c r44, defpackage.az7[] r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ycd.r0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, xwc, vwc, byte[], pk2, z6c, az7[], boolean):android.widget.LinearLayout");
    }

    public static void r1(ptc ptcVar, boolean z) {
        boolean canScrollVertically = ptcVar.canScrollVertically(-1);
        ptcVar.j3.O(z);
        ptcVar.e0();
        if (!canScrollVertically) {
            ptcVar.i3.g1(0, 0);
        }
    }

    public static String v0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static CharSequence w0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return uo6.M0(2131742333, null);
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
                spannableStringBuilder.setSpan(new q1((Object) str, runnable, (byte) 10), 0, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
        }
    }

    public static SpannableStringBuilder x0(int i, long j, z6c z6cVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        nr2 nr2Var = new nr2(2131232859, 2);
        nr2Var.d = false;
        nr2Var.c(cn.M(16.0f));
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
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
            spannableStringBuilder.setSpan(new dx4(d7c.t6, z6cVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Uri y1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (E0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static String z1(Uri uri) {
        if (E0(uri.getHost())) {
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

    public final boolean B0() {
        ubd ubdVar;
        if (!this.z0 && (ubdVar = this.w0) != null && ubdVar.isAttachedToWindow()) {
            ViewParent parent = this.w0.getParent();
            za zaVar = this.a;
            if (parent == zaVar.i3.m(zaVar.j3.H.size() - 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean C0() {
        View m;
        za zaVar = this.a;
        if (zaVar != null && (m = zaVar.i3.m(this.h)) != null && this.J0 < 0.5f && m.getBottom() > this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final boolean D0() {
        ubd ubdVar = this.w0;
        if (ubdVar != null && this.a != null && (ubdVar.getParent() instanceof View) && ((View) this.w0.getParent()).getTop() <= this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final void G0(Context context, c4b c4bVar, View view) {
        boolean z;
        c F = c.F(this.currentAccount);
        final d76 L = d76.L(this, view);
        L.d0(0.0f, -cn.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        d76 M = L.M();
        M.b(2131231249, uo6.M0(2131742636, null), new wq1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        u7d u7dVar = new u7d(this, linearLayout, F, L, (byte) 3);
        M.r(scrollView, eff.o(-1, 350));
        L.b(2131232856, uo6.M0(2131742591, null), new l1d(u7dVar, L, M, (byte) 8), false);
        c8 B = L.B();
        s93 s93Var = F.h;
        String i = s93Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131748418, null));
            spannableStringBuilder.setSpan(new do6(cn.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (s93Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final u7d u7dVar2 = new u7d(F, new boolean[]{z}, B, u7dVar, (byte) 4);
        this.b1.add(u7dVar2);
        u7dVar.run();
        L.b(2131232874, uo6.M0(2131747222, null), new Runnable(this) {
            public final ycd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                d76 d76Var = L;
                ycd ycdVar = this.b;
                ycdVar.getClass();
                switch (b) {
                    case 0:
                        d76Var.v();
                        ycdVar.presentFragment(PasscodeActivity.v0());
                        return;
                    case 1:
                        d76Var.v();
                        ycdVar.presentFragment(new pfd());
                        return;
                    case 2:
                        d76Var.v();
                        ycdVar.presentFragment(new ltc());
                        return;
                    default:
                        d76Var.v();
                        ycd.X0(ycdVar.getParentActivity(), ycdVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232867, uo6.M0(2131742522, null), new Runnable(this) {
            public final ycd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                d76 d76Var = L;
                ycd ycdVar = this.b;
                ycdVar.getClass();
                switch (b) {
                    case 0:
                        d76Var.v();
                        ycdVar.presentFragment(PasscodeActivity.v0());
                        return;
                    case 1:
                        d76Var.v();
                        ycdVar.presentFragment(new pfd());
                        return;
                    case 2:
                        d76Var.v();
                        ycdVar.presentFragment(new ltc());
                        return;
                    default:
                        d76Var.v();
                        ycd.X0(ycdVar.getParentActivity(), ycdVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232847, uo6.M0(2131742599, null), new Runnable(this) {
            public final ycd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                d76 d76Var = L;
                ycd ycdVar = this.b;
                ycdVar.getClass();
                switch (b) {
                    case 0:
                        d76Var.v();
                        ycdVar.presentFragment(PasscodeActivity.v0());
                        return;
                    case 1:
                        d76Var.v();
                        ycdVar.presentFragment(new pfd());
                        return;
                    case 2:
                        d76Var.v();
                        ycdVar.presentFragment(new ltc());
                        return;
                    default:
                        d76Var.v();
                        ycd.X0(ycdVar.getParentActivity(), ycdVar.getResourceProvider());
                        return;
                }
            }
        }, !F.g.d.isEmpty());
        L.k();
        L.b(2131232860, uo6.M0(2131742306, null), new Runnable(this) {
            public final ycd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                d76 d76Var = L;
                ycd ycdVar = this.b;
                ycdVar.getClass();
                switch (b) {
                    case 0:
                        d76Var.v();
                        ycdVar.presentFragment(PasscodeActivity.v0());
                        return;
                    case 1:
                        d76Var.v();
                        ycdVar.presentFragment(new pfd());
                        return;
                    case 2:
                        d76Var.v();
                        ycdVar.presentFragment(new ltc());
                        return;
                    default:
                        d76Var.v();
                        ycd.X0(ycdVar.getParentActivity(), ycdVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        e4b simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(cn.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                v3b v3bVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                e4b menuOverlay = v3bVar.getMenuOverlay();
                if (menuOverlay != null && c4bVar.getParent() == v3bVar.d) {
                    menuOverlay.h(v3bVar, c4bVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new wz0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final ycd b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            u7d u7dVar3 = u7dVar2;
                            ycd ycdVar = this.b;
                            switch (b) {
                                case 0:
                                    ycdVar.b1.remove(u7dVar3);
                                    return;
                                default:
                                    ycdVar.b1.remove(u7dVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final ycd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                u7d u7dVar3 = u7dVar2;
                ycd ycdVar = this.b;
                switch (b) {
                    case 0:
                        ycdVar.b1.remove(u7dVar3);
                        return;
                    default:
                        ycdVar.b1.remove(u7dVar3);
                        return;
                }
            }
        };
        L.c0();
    }

    public final void H0() {
        k31.u(getParentActivity(), c.F(this.currentAccount).j);
    }

    public final void I0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo d = hf5.e(this.currentAccount).d();
        if (d != null && d.pending_ton > 0) {
            wallettransaction = new TL_wallet.walletTransaction();
            TL_wallet.walletTransactionPeerStaking wallettransactionpeerstaking = new TL_wallet.walletTransactionPeerStaking();
            wallettransactionpeerstaking.action = new TL_wallet.walletStakingActionWithdraw();
            wallettransaction.peer = wallettransactionpeerstaking;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ycd.J0():void");
    }

    public final void K0() {
        Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void L0() {
        Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void M0() {
        c F = c.F(this.currentAccount);
        d81 d81Var = this.N0;
        if (d81Var.U) {
            return;
        }
        d81Var.setLoading(true);
        F.H0(new dd1((Object) F, (Object) new ut9(this, F, (byte) 29), false, false, (byte) 3));
    }

    public final void N0(String str, c cVar, d76 d76Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        String str2;
        float f;
        if (currencyrate == null) {
            return;
        }
        c8 c8Var = new c8(2, this.resourceProvider, getParentActivity(), false, false);
        c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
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
        textView.setPadding(0, 0, cn.M(f), 0);
        c8Var.setChecked(equals);
        c8Var.setOnClickListener(new o75(cVar, currencyrate, d76Var, (byte) 27));
        linearLayout.addView(c8Var, eff.o(200, -2));
    }

    public final void O0(LinearLayout linearLayout, c cVar, d76 d76Var) {
        TL_wallet.currencyRate currencyrate;
        ycd ycdVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                nt4 nt4Var = new nt4(getParentActivity(), getResourceProvider());
                nt4Var.setIsSingleCell(true);
                nt4Var.setViewType(31);
                linearLayout2.addView(nt4Var, eff.o(200, -2));
            }
            return;
        }
        s93 s93Var = cVar2.h;
        s93Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = s93Var.f();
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
            currencyrate2 = s93.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(s93Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    s93.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            s93.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
            s93.a(linkedHashSet, cq7.w1(s93Var.a).r4.g0.f);
            s93.c(linkedHashSet, uo6.D0().y);
            s93.c(linkedHashSet, uo6.D0().z);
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
                N0(g, cVar2, d76Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            ycdVar = this;
            linearLayout2.addView(new l8(getParentActivity(), ycdVar.resourceProvider), eff.o(-1, 8));
        } else {
            ycdVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                ycdVar.N0(g, cVar, d76Var, linearLayout2, currencyrate8);
            }
            i5++;
            ycdVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void P0(String str) {
        Uri y1 = y1(str);
        String z1 = z1(y1);
        if (z1 != null) {
            int i = this.currentAccount;
            cq7.w1(i).e2().a(z1, null, new ht0(i, new kbd(this, (byte) 4), (byte) 6));
        } else if ((getParentActivity() instanceof LaunchActivity) && new ij6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(y1)) {
        } else {
            cn.g3(new gbd(this, (byte) 18));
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
        z6c resourceProvider = getResourceProvider();
        Pattern pattern = fwc.a;
        zvc zvcVar = new zvc(parentActivity, str, resourceProvider, true, i);
        TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
        tL_inputCollectibleUsername.username = str;
        tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_fragment_getCollectibleInfo, new hd5(zvcVar, (byte) 2));
    }

    public final void S0() {
        b bVar;
        ptc ptcVar = this.C0[0];
        if (ptcVar != null && ptcVar.K && (bVar = this.O0) != null && !bVar.l && !bVar.i && ptcVar.i3.M0() >= ptcVar.j3.H.size() - 3) {
            this.O0.i();
        }
    }

    public final CharSequence T0(int i) {
        kp kpVar;
        float f;
        CharSequence[] charSequenceArr = this.a1;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                kpVar = this.E0;
                f = 100.0f;
            } else {
                kpVar = this.F0;
                f = 50.0f;
            }
            do6 do6Var = new do6(cn.M(f), kpVar);
            do6Var.a(d7c.q1(0.45f, -1), d7c.q1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(do6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void U0(boolean z) {
        if (hf5.e(this.currentAccount).i()) {
            yw2.v(null, 2131742373, b61.b0(this), 2131624012, 36);
        } else {
            presentFragment(new ahd(z));
        }
    }

    public final void W0(TL_wallet.nftItem nftitem) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        TL_stars.StarGift starGift = nftitem.gift;
        String str2 = null;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            ndb ndbVar = new ndb(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            ndbVar.g3 = nftitem;
            if (this.s0 != null) {
                ndbVar.h3 = new gcd(this, tL_starGiftUnique, nftitem);
                ndbVar.i3 = new hcd(this, nftitem);
            }
            ndbVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(ndbVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        z6c resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            String l = fwc.l(yuc.w0, nftitem);
            if (l != null) {
                int i6 = yuc.w0;
                zvc zvcVar = new zvc(parentActivity, l, resourceProvider, false, i6);
                TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
                TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                tL_inputCollectibleUsername.username = l;
                tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                ConnectionsManager.getInstance(i6).sendRequest(tLMethod_fragment_getCollectibleInfo, new hd5(zvcVar, (byte) 2));
                return;
            }
            int i7 = d7c.U6;
            int u0 = d7c.u0(i7, resourceProvider);
            int i8 = d7c.A6;
            d7c.u0(i8, resourceProvider);
            h01 h01Var = new h01(1, resourceProvider, (Context) parentActivity, false);
            h01Var.d0 = i7;
            h01Var.o0(u0);
            h01Var.F(u0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            float f = 12.0f;
            linearLayout.setPadding(cn.M(12.0f), cn.M(28.0f), cn.M(12.0f), cn.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            yg0 yg0Var = new yg0(parentActivity);
            yg0Var.setRoundRadius(cn.M(12.0f));
            yg0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232876).mutate();
            int i9 = d7c.t6;
            f8c.x(yg0Var, mutate, i9, resourceProvider, PorterDuff.Mode.SRC_IN);
            tz5 c = eq2.c(nftitem, false);
            if (c != null) {
                yg0Var.m(c, "120_120", mutate, nftitem);
            } else {
                yg0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(yg0Var, eff.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = uo6.M0(2131742619, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            pl4.w(textView, i8, resourceProvider, 1, 17.0f);
            int i10 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, eff.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            f8c.X(textView2, i9, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, eff.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, eff.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i11 = 0;
            while (i11 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i10);
                int M = cn.M(16.0f);
                int i12 = d7c.X5;
                int u02 = d7c.u0(i12, resourceProvider);
                int i13 = d7c.c6;
                int u03 = d7c.u0(i13, resourceProvider);
                k3a h0 = d7c.h0(M, M, M, M, u02, u03, u03);
                b8c M2 = f8c.M(i12);
                b8c M3 = f8c.M(i13);
                linearLayout3.setBackground(h0);
                f8c.j(linearLayout3, h0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i11 == 0) {
                    i2 = 2131742341;
                } else {
                    i2 = 2131742445;
                }
                String M0 = uo6.M0(i2, str2);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i11 == 0) {
                    i3 = 2131232889;
                } else {
                    i3 = 2131232880;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i14 = d7c.A6;
                f8c.s(imageView, i14, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, eff.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                float f2 = f;
                pl4.w(textView3, i14, resourceProvider, 1, f2);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, eff.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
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
                linearLayout2.addView(linearLayout3, eff.m(1.0f, 0, -1, i4, i5, 0));
                i11++;
                f = f2;
                i10 = 17;
                str2 = null;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                l2c l2cVar = new l2c(parentActivity, resourceProvider);
                int M4 = cn.M(10.0f);
                int i15 = d7c.X5;
                ShapeDrawable Z = d7c.Z(M4, d7c.u0(i15, resourceProvider));
                b8c M5 = f8c.M(i15);
                l2cVar.setBackground(Z);
                f8c.j(l2cVar, Z, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i16 = 0;
                while (i16 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i16);
                    i16++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    l2cVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(l2cVar, eff.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            d81 d81Var = new d81(resourceProvider, parentActivity, true);
            d81Var.setRoundRadius(24);
            d81Var.setText(uo6.M0(2131742505, null));
            linearLayout.addView(d81Var, eff.o(-1, 48));
            h01Var.Q = scrollView;
            h01Var.U0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new i1c(h01Var, nftitem, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new wmc(parentActivity, (byte) 3));
            d81Var.setOnClickListener(new wmc(h01Var, (byte) 4));
            h01Var.show();
            h01Var.F(u0);
            cn.s3(h01Var, u0, false, null);
        }
    }

    public final void a1() {
        if (getParentActivity() != null && this.Y0 == null && this.X0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.Y0 = dg9.k(this, this.X0, new vb((byte) 14), new kbd(this, (byte) 3), new gbd(this, (byte) 14));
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
                this.A0.n(false);
            }
            if (z2 && this.u0 != f) {
                this.q0.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.u0, f);
                this.v0 = ofFloat;
                ofFloat.setDuration(250L);
                this.v0.setInterpolator(k93.h);
                this.v0.addUpdateListener(new jbd(this, (byte) 0));
                this.v0.addListener(new v7(this, f, (byte) 8));
                this.v0.start();
            } else {
                c1(f);
                this.A0.n(false);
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
        int round = Math.round(cn.M(46.0f) * f);
        if (this.x0 != round) {
            this.x0 = round;
            s1(0);
            s1(1);
        }
    }

    @Override
    public final boolean canBeginSlide() {
        dfd dfdVar = this.s0;
        if ((dfdVar == null || !dfdVar.t0) && super.canBeginSlide()) {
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
        tcd tcdVar = this.B0;
        if (tcdVar != null) {
            tcdVar.b(null);
        }
        this.f = null;
        this.W = null;
        this.V = null;
        this.w0 = null;
        this.A0 = null;
        ptc[] ptcVarArr = this.C0;
        ptcVarArr[0] = null;
        ptcVarArr[1] = null;
        pe5 pe5Var = this.P0;
        if (pe5Var != null && !pe5Var.a.isEmpty()) {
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
        dfd dfdVar = this.s0;
        if (dfdVar != null) {
            dfdVar.p();
        }
        this.s0 = null;
        View createView = super.createView(context);
        ucd ucdVar = new ucd(this, context);
        ucdVar.addView(createView, eff.c(-1.0f, -1));
        this.fragmentView = ucdVar;
        f8c.h(d7c.U6, getResourceProvider(), ucdVar);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        b4b F = this.simpleActionBar.F();
        c4b a = F.a(2, 2131232709);
        this.X0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final ycd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ycd ycdVar = this.b;
                switch (b) {
                    case 0:
                        ycdVar.a1();
                        return;
                    case 1:
                        ycdVar.presentFragment(new lrc(6, null));
                        return;
                    case 2:
                        ycdVar.K0();
                        return;
                    case 3:
                        ycdVar.L0();
                        return;
                    default:
                        ycdVar.M0();
                        return;
                }
            }
        });
        c4b a2 = F.a(1, 2131231253);
        a2.setOnClickListener(new o75(this, context, a2, (byte) 26));
        ubd ubdVar = new ubd(this, context, (byte) 1);
        this.V = ubdVar;
        ubdVar.setClipToPadding(false);
        this.V.setClipChildren(false);
        this.V.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(4.0f));
        icd icdVar = new icd(this, context);
        this.W = icdVar;
        icdVar.setDefaultRadiusDp(22);
        this.W.setOnAnimatedHeightChangedListener(new gbd(this, (byte) 17));
        TextView textView = new TextView(context);
        this.Y = textView;
        textView.setText(uo6.M0(2131742308, null));
        this.X = s0(this.Y, new gbd(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.a0 = textView2;
        this.Z = s0(textView2, new gbd(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.c0 = textView3;
        this.b0 = s0(textView3, new gbd(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.e0 = textView4;
        this.d0 = s0(textView4, new gbd(this, (byte) 2));
        this.f0 = new bhd(context, getResourceProvider(), new gbd(this, (byte) 3), new gbd(this, (byte) 4));
        this.V.addView(this.W, eff.c(-2.0f, -1));
        tj6 tj6Var = new tj6(context, null);
        this.i0 = tj6Var;
        this.k0 = false;
        tj6Var.setAlpha(0.0f);
        tj6 tj6Var2 = this.i0;
        int i = d7c.t6;
        f8c.X(tj6Var2, i, this.resourceProvider);
        this.i0.setTextSize(1, 13.0f);
        this.i0.setGravity(17);
        this.i0.setText(j1(uo6.M0(2131742366, null), d7c.Rc, this.resourceProvider, new zi1(context, (byte) 25)));
        this.i0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.i0, eff.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        jcd jcdVar = new jcd(this, context, (byte) 0);
        this.j0 = jcdVar;
        jcdVar.setImportantForAccessibility(2);
        this.l0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m0 = frameLayout;
        int i2 = d7c.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = d7c.c6;
        k3a X = d7c.X(themedColor, d7c.s(themedColor2, getThemedColor(i3)), 16, 16);
        b8c M = f8c.M(i2);
        b8c p = f8c.p(i2, i3);
        z6c resourceProvider = getResourceProvider();
        frameLayout.setBackground(X);
        f8c.j(frameLayout, X, M, p, resourceProvider);
        this.l0.addView(this.m0, eff.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = cn.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232877);
        this.m0.addView(imageView, eff.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        f8c.X(textView5, d7c.k7, this.resourceProvider);
        yw2.q(16.0f, 1, 2131742466, textView5, null);
        this.m0.addView(textView5, eff.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.m0.setOnClickListener(new View.OnClickListener(this) {
            public final ycd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ycd ycdVar = this.b;
                switch (b) {
                    case 0:
                        ycdVar.a1();
                        return;
                    case 1:
                        ycdVar.presentFragment(new lrc(6, null));
                        return;
                    case 2:
                        ycdVar.K0();
                        return;
                    case 3:
                        ycdVar.L0();
                        return;
                    default:
                        ycdVar.M0();
                        return;
                }
            }
        });
        slf.b(this.m0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, eff.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.H = view;
        this.y.addView(view, eff.e(1, 1, 19));
        this.J = false;
        this.K.setEmpty();
        this.M.reset();
        b9c b9cVar = new b9c(this, context);
        this.I = b9cVar;
        b9cVar.setClipChildren(false);
        this.I.setClipToPadding(false);
        lcd lcdVar = new lcd(this, context);
        this.e = lcdVar;
        lcdVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final ycd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ycd ycdVar = this.b;
                switch (b) {
                    case 0:
                        ycdVar.a1();
                        return;
                    case 1:
                        ycdVar.presentFragment(new lrc(6, null));
                        return;
                    case 2:
                        ycdVar.K0();
                        return;
                    case 3:
                        ycdVar.L0();
                        return;
                    default:
                        ycdVar.M0();
                        return;
                }
            }
        });
        this.a.H2.b.add(this.x);
        jcd jcdVar2 = new jcd(this, context, (byte) 1);
        this.f = jcdVar2;
        jcdVar2.setImportantForAccessibility(2);
        mcd mcdVar = new mcd(this, context);
        this.n = mcdVar;
        mcdVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, eff.c(-2.0f, -1));
        ucdVar.addView(this.n, eff.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.D0 = this.e.getBalanceLayout();
        this.E0 = this.e.getBalanceView();
        this.F0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(lvc.r(getUserConfig().f()).toUpperCase());
        this.L0 = 0.0f;
        r7c r7cVar = new r7c((byte) 23, context, this);
        this.K0 = r7cVar;
        r7cVar.setOrientation(0);
        this.K0.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(12.0f));
        d81 d81Var = new d81(this.resourceProvider, context, true);
        d81Var.setRoundRadius(24);
        this.M0 = d81Var;
        d81Var.setText(uo6.M0(2131742648, null));
        this.K0.addView(this.M0, eff.m(1.0f, 0, 48, 0, 4, 0));
        this.M0.setOnClickListener(new View.OnClickListener(this) {
            public final ycd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ycd ycdVar = this.b;
                switch (b) {
                    case 0:
                        ycdVar.a1();
                        return;
                    case 1:
                        ycdVar.presentFragment(new lrc(6, null));
                        return;
                    case 2:
                        ycdVar.K0();
                        return;
                    case 3:
                        ycdVar.L0();
                        return;
                    default:
                        ycdVar.M0();
                        return;
                }
            }
        });
        d81 d81Var2 = new d81(this.resourceProvider, context, true);
        d81Var2.setRoundRadius(24);
        this.N0 = d81Var2;
        d81Var2.setText(uo6.M0(2131742444, null));
        this.N0.setEnabled(c.F(this.currentAccount).e());
        this.N0.setOnClickListener(new View.OnClickListener(this) {
            public final ycd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ycd ycdVar = this.b;
                switch (b) {
                    case 0:
                        ycdVar.a1();
                        return;
                    case 1:
                        ycdVar.presentFragment(new lrc(6, null));
                        return;
                    case 2:
                        ycdVar.K0();
                        return;
                    case 3:
                        ycdVar.L0();
                        return;
                    default:
                        ycdVar.M0();
                        return;
                }
            }
        });
        this.K0.addView(this.N0, eff.m(1.0f, 0, 48, 4, 0, 0));
        o1(this.e.getStickerStyle());
        this.O0 = c.F(this.currentAccount).J();
        this.a.setDescendantFocusability(131072);
        dfd dfdVar2 = new dfd(this, this.e, new t7b(this, ucdVar, false, (byte) 8), null);
        this.s0 = dfdVar2;
        ucdVar.addView(dfdVar2, eff.c(-1.0f, -1));
        this.t0 = "";
        this.w0 = new ubd(this, context, (byte) 0);
        eu1 eu1Var = new eu1(this, context, this.resourceProvider, (byte) 10);
        this.A0 = eu1Var;
        eu1Var.setAllowDisallowInterceptTouch(false);
        this.A0.setAdapter(new zp0((byte) 11, context, this));
        this.glassEngine.c(this.A0);
        n4d m = this.A0.m(-2, true);
        this.p0 = m;
        m.i(i, d7c.A6, i, i3, i2);
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        mo0 m2 = che.m(this.resourceProvider);
        n4d n4dVar = this.p0;
        ho0 c = baseSimpleGlass.c.c(n4dVar, null, false);
        c.q(m2);
        c.s(cn.M(20.0f));
        n4dVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.q0 = frameLayout3;
        frameLayout3.setTranslationZ(cn.M(20.0f));
        this.q0.setClipChildren(false);
        this.q0.setClipToPadding(false);
        ufd ufdVar = new ufd(context, this.p0, this.resourceProvider, new kbd(this, (byte) 0), new kbd(this, (byte) 1), new kbd(this, (byte) 2));
        this.r0 = ufdVar;
        ufdVar.setClipChildren(false);
        ufd ufdVar2 = this.r0;
        ho0 c2 = baseSimpleGlass.c.c(ufdVar2, null, false);
        c2.q(m2);
        c2.s(cn.M(20.0f));
        ufdVar2.y = c2;
        ufdVar2.invalidate();
        this.q0.addView(this.r0, eff.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.A0.setPosition(this.n0);
        u1();
        this.w0.addView(this.A0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.q0;
        dfd dfdVar3 = this.s0;
        if (dfdVar3 != null) {
            childCount = viewGroup.indexOfChild(dfdVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, eff.e(-1, 40, 48));
        b1(this.o0);
        pe5 pe5Var2 = this.P0;
        if (pe5Var2 != null) {
            this.s0.a0(pe5Var2);
        }
        this.a.l(new wbb(this, (byte) 16));
        jtc jtcVar = this.a.j3;
        jtcVar.r = false;
        jtcVar.O(false);
        tcd tcdVar2 = new tcd(this);
        this.B0 = tcdVar2;
        tcdVar2.b(this.a);
        k1();
        this.O0.i();
        this.simpleActionBar.post(new gbd(this, (byte) 15));
        this.a.post(new gbd(this, (byte) 16));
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
        jtc jtcVar;
        if (i2 == this.currentAccount) {
            if (i == v28.i4 && this.E0 != null) {
                k1();
                Iterator it = this.b1.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == v28.E3) {
                x1();
            } else if (i == v28.k4) {
                v1();
            } else if (i == v28.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.d1 = true;
                        this.e1 = ((TL_account.Password) obj).has_password;
                        za zaVar2 = this.a;
                        if (zaVar2 != null && (jtcVar = zaVar2.j3) != null) {
                            jtcVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TLMethod_account_getPassword(), new oc((byte) 0), new aib(this, (byte) 15));
            } else if (i == v28.j4 && objArr.length > 0) {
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

    public final boolean e1() {
        TL_wallet.walletStakingInfo d = hf5.e(this.currentAccount).d();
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

    public final void f1(long j) {
        if (this.a != null) {
            ufd ufdVar = this.r0;
            if (ufdVar != null) {
                ufdVar.a();
            }
            if (this.U0 <= 0.0f && C0()) {
                int top = this.a.i3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.I0();
                if (top < 0) {
                    this.a.C0(0, top, k93.h);
                    return;
                }
                return;
            }
            this.a.I0();
            p0(true);
            gbd gbdVar = this.W0;
            cn.r(gbdVar);
            if (j > 0) {
                cn.h3(gbdVar, j + 260);
            }
        }
    }

    @Override
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        boolean z;
        c F = c.F(this.currentAccount);
        x1();
        arrayList.add(yrc.m(this.V));
        this.h = arrayList.size();
        jcd jcdVar = this.f;
        yrc yrcVar = new yrc(-4);
        yrcVar.c = jcdVar;
        yrcVar.A = -1;
        yrcVar.e = true;
        arrayList.add(yrcVar);
        arrayList.add(yrc.m(this.K0));
        if (this.f0 != null && e1()) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (z) {
            hf5 e = hf5.e(this.currentAccount);
            this.f0.a(e.d(), F.C(), e.i());
            arrayList.add(yrc.m(this.f0));
        }
        boolean d1 = d1();
        this.z0 = d1;
        if (d1) {
            String M0 = uo6.M0(2131742441, null);
            String M02 = uo6.M0(2131742440, null);
            int i = pcd.b;
            yrc M = yrc.M(pcd.class);
            M.k = 2131232870;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = uo6.M0(2131742510, null);
            String M04 = uo6.M0(2131742509, null);
            yrc M2 = yrc.M(pcd.class);
            M2.k = 2131232868;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = uo6.M0(2131742626, null);
            String M06 = uo6.M0(2131742625, null);
            yrc M3 = yrc.M(pcd.class);
            M3.k = 2131232872;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(yrc.m(this.j0));
        } else if (this.w0 != null) {
            if (this.d1 && !this.e1 && F.C() > 500000000) {
                arrayList.add(yrc.k(this.l0));
            }
            arrayList.add(yrc.r(this.w0, true));
        }
        tj6 tj6Var = this.i0;
        if (tj6Var != null) {
            this.k0 = false;
            tj6Var.animate().cancel();
            this.i0.setAlpha(0.0f);
            this.i0.setVisibility(4);
        }
    }

    public final void g1(d76 d76Var, View view) {
        e4b simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(cn.M(20.0f));
            i4b i4bVar = this.g1;
            if (i4bVar == null || i4bVar.H != simpleMenuOverlay) {
                i4bVar = new i4b(simpleMenuOverlay, getBaseSimpleGlass(), getResourceProvider(), new si0(this, (byte) 7));
                i4bVar.J = cn.O(3.33f);
                i4bVar.K = cn.M(4.0f);
                i4bVar.L = cn.M(11.0f);
                this.g1 = i4bVar;
            }
            e4b e4bVar = i4bVar.H;
            if (!e4bVar.L) {
                if (e4bVar.g(i4bVar)) {
                    e4bVar.a(false);
                }
                i4bVar.M = view;
                if (!i4bVar.f) {
                    i4bVar.e = view;
                }
                ViewGroup viewGroup = d76Var.H;
                viewGroup.measure(View.MeasureSpec.makeMeasureSpec(view.getRootView().getWidth(), Integer.MIN_VALUE), 0);
                int M = cn.M(6.0f) + viewGroup.getMeasuredHeight();
                e4bVar.c(((View) e4bVar.getParent()).getHeight());
                e4bVar.b(view);
                float[] fArr = e4bVar.t0;
                boolean z = true;
                float height = e4bVar.r0 - (fArr[1] + view.getHeight());
                float f = fArr[1] - e4bVar.q0;
                if (height >= M || f <= height) {
                    z = false;
                }
                i4bVar.N = z;
                d76Var.G0 = e4bVar;
                d76Var.H0 = i4bVar;
                d76Var.c0();
            }
            View view2 = this.fragmentView;
            if (view2 instanceof ucd) {
                ucd ucdVar = (ucd) view2;
                ucdVar.R();
                ucdVar.c0 = d76Var;
                ucdVar.d0 = false;
                return;
            }
            return;
        }
        d76Var.c0();
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return uo6.M0(2131742363, null);
    }

    public final void h1() {
        this.Q0 = false;
        ufd ufdVar = this.r0;
        if (ufdVar != null) {
            ufdVar.b(false);
        }
        this.n0 = 0;
        eu1 eu1Var = this.A0;
        if (eu1Var != null) {
            eu1Var.setPosition(0);
        }
    }

    @Override
    public final void i0(yrc yrcVar, View view) {
        pe5 pe5Var;
        Object obj = yrcVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            W0((TL_wallet.nftItem) obj);
        } else if (yrcVar.d == -10001 && (pe5Var = this.P0) != null) {
            pe5Var.f();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            V0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) yrcVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void i1() {
        this.s = false;
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.H2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        lcd lcdVar = this.e;
        if (lcdVar != null) {
            lcdVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(yrc yrcVar, View view) {
        TL_wallet.nftItem nftitem;
        final String l;
        dfd dfdVar;
        if ((view instanceof qed) && (dfdVar = this.s0) != null) {
            dfdVar.T((qed) view);
            return true;
        }
        if (view instanceof eq2) {
            Object obj = yrcVar.H;
            if ((obj instanceof TL_wallet.nftItem) && (l = fwc.l(this.currentAccount, (nftitem = (TL_wallet.nftItem) obj))) != null) {
                final String p = jz6.p(cq7.w1(this.currentAccount).S2, "/", l, new StringBuilder("https://"));
                d76 K = d76.K(this, view);
                K.b(2131232237, uo6.M0(2131750432, null), new Runnable(this) {
                    public final ycd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        String str = l;
                        ycd ycdVar = this.b;
                        switch (b) {
                            case 0:
                                ycdVar.R0(str);
                                return;
                            case 1:
                                cn.g(str);
                                b61.b0(ycdVar).k(false).j();
                                return;
                            default:
                                Activity parentActivity = ycdVar.getParentActivity();
                                z6c resourceProvider = ycdVar.getResourceProvider();
                                String str2 = l;
                                ycdVar.showDialog(new jwa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                return;
                        }
                    }
                }, false);
                K.b(2131232218, uo6.M0(2131751685, null), new Runnable(this) {
                    public final ycd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        String str = p;
                        ycd ycdVar = this.b;
                        switch (b) {
                            case 0:
                                ycdVar.R0(str);
                                return;
                            case 1:
                                cn.g(str);
                                b61.b0(ycdVar).k(false).j();
                                return;
                            default:
                                Activity parentActivity = ycdVar.getParentActivity();
                                z6c resourceProvider = ycdVar.getResourceProvider();
                                String str2 = p;
                                ycdVar.showDialog(new jwa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                return;
                        }
                    }
                }, false);
                K.b(2131232378, uo6.M0(2131745015, null), new Runnable(this) {
                    public final ycd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        String str = p;
                        ycd ycdVar = this.b;
                        switch (b) {
                            case 0:
                                ycdVar.R0(str);
                                return;
                            case 1:
                                cn.g(str);
                                b61.b0(ycdVar).k(false).j();
                                return;
                            default:
                                Activity parentActivity = ycdVar.getParentActivity();
                                z6c resourceProvider = ycdVar.getResourceProvider();
                                String str2 = p;
                                ycdVar.showDialog(new jwa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                return;
                        }
                    }
                }, false);
                K.b(2131231919, uo6.M0(2131742341, null), new l9d(this, nftitem, (byte) 10), false);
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
        d81 d81Var = this.N0;
        if (F.R() && F.e()) {
            z = true;
        } else {
            z = false;
        }
        d81Var.setEnabled(z);
        if (!F.R()) {
            this.E0.setText(T0(0));
            this.F0.setText(T0(1));
            this.e.k(0L, 0L);
            return;
        }
        hf5.e(this.currentAccount).j(false);
        v1();
        pe5 pe5Var = this.P0;
        if (pe5Var != null && !pe5Var.h && !pe5Var.i && pe5Var.m == null) {
            pe5Var.f();
        }
        String A = F.A();
        if (!TextUtils.isEmpty(A)) {
            this.e.setCardNumber(v0(A.toUpperCase()));
        }
    }

    public final void l1() {
        float[] fArr;
        float[] fArr2;
        float f;
        Rect rect = this.K;
        if (!rect.isEmpty() && this.H.isAttachedToWindow()) {
            lcd lcdVar = this.e;
            b9c b9cVar = this.I;
            Matrix matrix = this.L;
            if (lcdVar.g(b9cVar, matrix)) {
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
                b9c b9cVar2 = this.I;
                int[] iArr = this.S;
                b9cVar2.getLocationInWindow(iArr);
                View view = this.H;
                int[] iArr2 = this.R;
                view.getLocationInWindow(iArr2);
                this.e.i(this.I0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float f4 = bs1.f(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = i4 << 1;
                    float V1 = cn.V1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.I0);
                    float[] fArr3 = this.Q;
                    fArr3[i5] = V1;
                    int i6 = i5 + 1;
                    fArr3[i6] = cn.V1(fArr2[i6], (fArr[i6] * 0.7826087f) + f4, this.I0);
                }
                Matrix matrix2 = this.N;
                boolean polyToPoly = matrix2.setPolyToPoly(this.O, 0, this.Q, 0, 4);
                Matrix matrix3 = this.M;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.I.invalidate();
                }
                lcd lcdVar2 = this.e;
                Matrix matrix4 = lcdVar2.c;
                Matrix matrix5 = lcdVar2.e;
                Matrix matrix6 = lcdVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!lcdVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        lcdVar2.n = true;
                        lcdVar2.R.invalidate();
                    }
                }
                float V12 = cn.V1(1.0f, 1.0952381f, this.I0);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
                this.F0.setScaleX(V12);
                this.F0.setScaleY(V12);
            }
        }
    }

    public final void m1() {
        b9c b9cVar;
        float i;
        boolean z;
        float f;
        float f2;
        lcd lcdVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f3;
        float height;
        lcd lcdVar2;
        if (this.a != null && this.e != null && this.D0 != null && this.H != null && (b9cVar = this.I) != null && this.simpleActionBar != null) {
            b9cVar.bringToFront();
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
            float M = cn.M(f);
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
                f2 = Math.max(0.0f, (m.getHeight() / 2.0f) + cn.M(24.0f)) * this.I0;
            } else {
                f2 = 0.0f;
            }
            float V1 = cn.V1(1.0f, 0.8f, this.I0);
            this.e.setPivotX(lcdVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(V1);
            this.e.setScaleY(V1);
            this.e.setAlpha(1.0f - Utilities.l(cn.B1(i, 0.75f, 1.0f)));
            lcd lcdVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            lcdVar3.setVisibility(i2);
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
                float M2 = cn.M(4.0f) + this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]);
                float f6 = 1.0f - f4;
                if (z3) {
                    height = 0.0f;
                } else {
                    height = this.e.getHeight() * 0.35f;
                }
                float f7 = M2 - (f6 * height);
                if (z3) {
                    f7 = jz6.c(0.9f - f5, this.e.getHeight(), 2.0f, f7);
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
                        cn.r(this.W0);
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
                    width = cn.V1(width, width2, l);
                    f7 = cn.V1(f7, y, l);
                    f5 = cn.V1(f5, 1.0f, l);
                    f4 = cn.V1(f4, 1.0f, l);
                }
                this.e.setPivotX(lcdVar2.getWidth() * 0.5f);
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
                cn.F2(this.D0);
                this.J = z2;
                if (z2) {
                    this.I.addView(this.D0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                    this.D0.layout(0, 0, rect.width(), rect.height());
                    l1();
                } else {
                    lcd lcdVar4 = this.e;
                    lcdVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = lcdVar4.Q;
                    cn.F2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    hdd hddVar = lcdVar4.S;
                    hddVar.setScaleX(1.0f);
                    hddVar.setScaleY(1.0f);
                    lcdVar4.I.addView(linearLayout2, lcdVar4.U);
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
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f8) * (-cn.M(8.0f)));
            }
        }
    }

    public final void n1(float f) {
        int themedColor = getThemedColor(d7c.A6);
        this.E0.setTextColor(cn.f2(f, -1, themedColor));
        kp kpVar = this.F0;
        float[] fArr = this.e.f0;
        int i = -7868417;
        if (fArr != null) {
            i = mr2.f(fArr[8], red.q(-7868417, 0, fArr), red.q(-7868417, 3, fArr));
        }
        kpVar.setTextColor(cn.f2(f, i, mr2.p(themedColor, 143)));
        idd iddVar = this.G0;
        if (iddVar != null) {
            iddVar.y = cn.f2(f, -1, getThemedColor(d7c.xi));
        }
        ocd ocdVar = this.H0;
        if (ocdVar != null) {
            float[] fArr2 = this.e.f0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = mr2.f(fArr2[8], red.q(-9577217, 0, fArr2), red.q(-9577217, 3, fArr2));
            }
            ocdVar.a = mr2.p(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.E0.invalidate();
    }

    public final void o1(float[] fArr) {
        boolean z;
        float f;
        float f2;
        if (this.M0 != null && this.N0 != null) {
            float f3 = red.k(getThemedColor(d7c.U6))[0];
            if (f3 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int c = red.c(getThemedColor(d7c.xi), fArr);
            if (z) {
                f2 = f3 + 0.25f;
                f = 1.0f;
            } else {
                f = f3 - 0.2f;
                f2 = 0.0f;
            }
            float[] k = red.k(c);
            float f4 = k[0];
            int i = -16777216;
            if (f4 < f2 || f4 > f) {
                c = (c & (-16777216)) | (red.m(Math.max(f2, Math.min(f, f4)), k[1], k[2]) & 16777215);
            }
            if (c != this.Z0) {
                this.Z0 = c;
                if (mr2.h(c) <= 0.550000011920929d) {
                    i = getThemedColor(d7c.Bi);
                }
                d81[] d81VarArr = {this.M0, this.N0};
                for (int i2 = 0; i2 < 2; i2++) {
                    d81 d81Var = d81VarArr[i2];
                    d81Var.setColor(c);
                    d81Var.setTextColor(i);
                }
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        dg9 dg9Var = this.Y0;
        if (dg9Var != null) {
            if (z) {
                dg9Var.e();
            }
            return false;
        }
        ufd ufdVar = this.r0;
        if (ufdVar != null && ufdVar.H) {
            if (z) {
                ufdVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        tcd tcdVar = this.B0;
        if (tcdVar != null) {
            tcdVar.c();
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.I0();
        }
        ptc z0 = z0();
        if (z0 != null) {
            z0.I0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (add.k0.compareAndSet(false, true)) {
            add.l0.postRunnable(new zi1(context, (byte) 27));
        }
        getNotificationCenter().b(this, v28.i4);
        getNotificationCenter().b(this, v28.E3);
        getNotificationCenter().b(this, v28.j4);
        getNotificationCenter().b(this, v28.k4);
        getNotificationCenter().b(this, v28.s0);
        c F = c.F(this.currentAccount);
        pe5 D = F.D();
        this.P0 = D;
        gbd gbdVar = this.R0;
        ArrayList arrayList = D.d;
        if (!arrayList.contains(gbdVar)) {
            arrayList.add(gbdVar);
        }
        l53 l53Var = this.f1;
        if (l53Var != null) {
            l53Var.run();
        }
        int i = F.G;
        F.G = i + 1;
        HashSet hashSet = F.H;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            F.g0();
        }
        this.f1 = new l53(F, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new TLMethod_account_getPassword(), new oc((byte) 0), new aib(this, (byte) 15));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        dg9 dg9Var = this.Y0;
        if (dg9Var != null) {
            dg9Var.g();
            cn.F2(this.Y0);
            this.Y0 = null;
        }
        cn.r(this.W0);
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        dfd dfdVar = this.s0;
        if (dfdVar != null) {
            dfdVar.p();
        }
        lcd lcdVar = this.e;
        if (lcdVar != null) {
            lcdVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.v0;
        if (valueAnimator2 != null) {
            this.v0 = null;
            valueAnimator2.cancel();
        }
        pe5 pe5Var = this.P0;
        if (pe5Var != null) {
            pe5Var.d.remove(this.R0);
        }
        i1();
        tcd tcdVar = this.B0;
        if (tcdVar != null) {
            tcdVar.b(null);
        }
        getNotificationCenter().n(this, v28.i4);
        getNotificationCenter().n(this, v28.E3);
        getNotificationCenter().n(this, v28.j4);
        getNotificationCenter().n(this, v28.k4);
        getNotificationCenter().n(this, v28.s0);
        cn.r(this.h0);
        cn.F2(this.I);
        b bVar = this.O0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        l53 l53Var = this.f1;
        if (l53Var != null) {
            l53Var.run();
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
        tj6 tj6Var = this.i0;
        if (tj6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tj6Var.getLayoutParams();
            layoutParams.bottomMargin = cn.M(24.0f) + i4;
            this.i0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        dg9 dg9Var = this.Y0;
        if (dg9Var != null) {
            dg9Var.g();
            cn.F2(this.Y0);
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
            alertDialog$Builder.a.X = cn.W2(uo6.M0(2131746067, null));
            alertDialog$Builder.j(uo6.M0(2131746865, null), new hbd(this));
            alertDialog$Builder.g(uo6.M0(2131751695, null), null);
            int i2 = d7c.F5;
            alertDialog$Builder.l(2131624137, 72, d7c.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null) {
            v3bVar.post(new gbd(this, (byte) 15));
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
            lcd lcdVar = this.e;
            if (lcdVar != null && this.M0 != null && this.N0 != null) {
                o1(lcdVar.getStickerStyle());
            }
            tj6 tj6Var = this.i0;
            if (tj6Var != null) {
                tj6Var.invalidate();
            }
            TextView textView = this.a0;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.c0;
            if (textView2 != null) {
                textView2.invalidate();
            }
            icd icdVar = this.W;
            if (icdVar != null) {
                icdVar.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null && v3bVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.S0 = view2;
            view2.setOutlineProvider(null);
            this.S0.setTranslationZ(cn.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.q0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.q0));
            }
            frameLayout.addView(this.S0, indexOfChild, eff.e(-1, 0, 48));
            this.S0.setBackground(getBaseSimpleGlass().b(this.S0));
            this.simpleActionBar.setBackground(null);
        }
        v3b v3bVar2 = this.simpleActionBar;
        if (v3bVar2 != null) {
            v3bVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(cn.M(20.0f));
        }
        getBaseSimpleGlass().p = new ud0(this, (byte) 13);
    }

    public final void p0(boolean z) {
        float f;
        long j;
        k93 k93Var;
        cn.r(this.W0);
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
            k93Var = new k93(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            k93Var = new k93(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(k93Var);
        this.V0.addUpdateListener(new jbd(this, (byte) 1));
        this.V0.addListener(new e8d(this, (byte) 6));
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
        v3b v3bVar;
        if (this.I != null && (v3bVar = this.simpleActionBar) != null && (v3bVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.I.getParent() != this.simpleActionBar) {
                cn.F2(this.I);
                this.simpleActionBar.addView(this.I, eff.c(56.0f, -1));
            }
            this.I.bringToFront();
            this.I.post(new gbd(this, (byte) 16));
        }
    }

    public final void q1(boolean z) {
        boolean d1 = d1();
        za zaVar = this.a;
        ptc[] ptcVarArr = this.C0;
        if (zaVar != null && this.z0 != d1) {
            this.z0 = d1;
            zaVar.I0();
            for (ptc ptcVar : ptcVarArr) {
                if (ptcVar != null) {
                    ptcVar.I0();
                }
            }
            this.a.j3.O(false);
            this.a.i3.g1(0, 0);
            this.a.post(new gbd(this, (byte) 16));
        }
        if (!d1) {
            for (ptc ptcVar2 : ptcVarArr) {
                if (ptcVar2 != null) {
                    r1(ptcVar2, z);
                }
            }
            ubd ubdVar = this.w0;
            if (ubdVar != null) {
                ubdVar.post(new gbd(this, (byte) 8));
                this.w0.post(new gbd(this, (byte) 9));
            }
        }
    }

    public final FrameLayout s0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(cn.M(16.0f), cn.M(14.0f), cn.M(16.0f), cn.M(14.0f));
        int i = d7c.c6;
        k3a d0 = d7c.d0(getThemedColor(i), 2, -1);
        b8c M = f8c.M(i);
        z6c resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        f8c.j(frameLayout, d0, null, M, resourceProvider);
        f8c.X(textView, d7c.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(19);
        frameLayout.addView(textView, eff.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230879);
        f8c.s(imageView, d7c.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, eff.e(-2, -2, 21));
        frameLayout.setOnClickListener(new or3(runnable, (byte) 13));
        textView.setDuplicateParentStateEnabled(true);
        slf.b(textView, 0.02f, 1.2f);
        this.W.addView(frameLayout, eff.o(-1, -2));
        return frameLayout;
    }

    public final void s1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        ptc ptcVar = this.C0[i];
        if (ptcVar != null) {
            za zaVar = this.a;
            if (zaVar != null) {
                i2 = zaVar.getPaddingTop();
            } else {
                i2 = 0;
            }
            int i6 = i2 + this.x0;
            if (i == 1) {
                i3 = cn.M(4.0f);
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
                i5 = cn.M(12.0f);
            } else {
                i5 = 0;
            }
            int i8 = i4 + i5;
            if (ptcVar.getPaddingTop() != i7 || ptcVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = ptcVar.canScrollVertically(-1);
                if (i == 1) {
                    ptcVar.setPadding(cn.M(9.0f), i7, cn.M(9.0f), i8);
                } else {
                    ptcVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    ptcVar.i3.g1(0, 0);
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
        ubd ubdVar;
        if (this.q0 != null) {
            boolean D0 = D0();
            if (this.y0 != D0 && (ubdVar = this.w0) != null) {
                this.y0 = D0;
                ubdVar.invalidate();
            }
            if (B0()) {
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
            v3b v3bVar = this.simpleActionBar;
            if (v3bVar != null) {
                i2 = v3bVar.getHeight();
            }
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + cn.M(2.0f);
                this.q0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + cn.M(2.0f);
                float M = (cn.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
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
        ufd ufdVar = this.r0;
        if (ufdVar != null && this.A0 != null && ufdVar.x != 0.0f) {
            ufdVar.x = 0.0f;
            ufdVar.c.setVisibility(8);
            ufdVar.invalidate();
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
        jtc jtcVar;
        long max;
        TL_wallet.walletStakingInfo d;
        bhd bhdVar;
        hf5 e = hf5.e(this.currentAccount);
        boolean e1 = e1();
        if (e1 && (bhdVar = this.f0) != null) {
            bhdVar.a(e.d(), c.F(this.currentAccount).C(), e.i());
        }
        if (c.F(this.currentAccount).R() && this.E0 != null && this.e != null) {
            hf5 e2 = hf5.e(this.currentAccount);
            TL_wallet.walletStakingInfo d2 = e2.d();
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
                lcd lcdVar = this.e;
                lcdVar.getClass();
                idd iddVar = new idd(lcdVar);
                this.G0 = iddVar;
                SpannableString spannableString = this.c1;
                spannableString.setSpan(iddVar, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.c1);
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) kdd.e(f));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) uo6.M0(2131749175, null));
            ocd ocdVar = this.H0;
            ocd ocdVar2 = ocdVar;
            if (ocdVar == null) {
                ?? characterStyle = new CharacterStyle();
                characterStyle.a = -9577217;
                this.H0 = characterStyle;
                ocdVar2 = characterStyle;
            }
            spannableStringBuilder.setSpan(ocdVar2, length, spannableStringBuilder.length(), 33);
            this.E0.setText(spannableStringBuilder);
            CharSequence s = c.F(this.currentAccount).s(f, false);
            boolean isEmpty = TextUtils.isEmpty(s);
            kp kpVar = this.F0;
            if (isEmpty) {
                kpVar.setText(T0(1));
            } else {
                kpVar.setText(s);
            }
            n1(this.I0);
            lcd lcdVar2 = this.e;
            if (max > 0 && (d = e2.d()) != null && d.hasMonthlyProfit()) {
                j = Math.max(0L, d.monthly_profit);
            }
            lcdVar2.k(max, j);
        }
        x1();
        if (e1 != this.g0 && (zaVar = this.a) != null && (jtcVar = zaVar.j3) != null) {
            jtcVar.O(true);
        }
    }

    public final void w1() {
        hf5 e;
        TL_wallet.walletStakingInfo d;
        CharSequence V;
        gbd gbdVar = this.h0;
        cn.r(gbdVar);
        if (this.e0 != null && (d = (e = hf5.e(this.currentAccount)).d()) != null && d.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            nr2 nr2Var = new nr2(2131231969, 0);
            nr2Var.d = false;
            spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.u(d.pending_ton, false));
            spannableStringBuilder.setSpan(new dx4(d7c.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int n = e.n();
            TextView textView = this.e0;
            if (n > 0) {
                V = uo6.V(null, null, 2131742376, spannableStringBuilder, hf5.c(n));
            } else {
                V = uo6.V(null, null, 2131742375, spannableStringBuilder);
            }
            textView.setText(V);
            if (n > 0) {
                cn.h3(gbdVar, 1000L);
            }
        }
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
        icd icdVar = this.W;
        FrameLayout frameLayout = this.X;
        Boolean bool = F.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(F.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        icdVar.j(frameLayout, z2, z);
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
                te5 te5Var = (te5) obj;
                if (!te5Var.e) {
                    long j2 = te5Var.c;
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
            this.a0.setText(y0(2131742504, j));
        }
        this.W.j(this.Z, z3, z);
        long j3 = zfb.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.c0.setText(y0(2131742542, j3));
        }
        this.W.j(this.b0, z4, z);
        TL_wallet.walletStakingInfo d = hf5.e(this.currentAccount).d();
        if (d != null && d.pending_ton > 0) {
            z5 = true;
        }
        w1();
        this.W.j(this.d0, z5, z);
    }

    public final CharSequence y0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        nr2 nr2Var = new nr2(2131231969, 0);
        nr2Var.d = false;
        spannableStringBuilder.setSpan(nr2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(j, false));
        spannableStringBuilder.setSpan(new dx4(d7c.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return uo6.V(null, null, i, spannableStringBuilder);
    }

    public final ptc z0() {
        View currentView;
        if (B0()) {
            eu1 eu1Var = this.A0;
            if (eu1Var == null) {
                currentView = null;
            } else {
                currentView = eu1Var.getCurrentView();
            }
            if (currentView instanceof ptc) {
                return (ptc) currentView;
            }
        }
        return null;
    }
}
