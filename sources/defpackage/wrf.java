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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class wrf extends i8f implements ax7 {
    public static Typeface h1;
    public os1 A0;
    public rrf B0;
    public LinearLayout D0;
    public vo E0;
    public vo F0;
    public gsf G0;
    public View H;
    public mrf H0;
    public daa I;
    public float I0;
    public boolean J;
    public float J0;
    public mme K0;
    public float L0;
    public w61 M0;
    public w61 N0;
    public b O0;
    public ka5 P0;
    public boolean Q0;
    public View S0;
    public float T0;
    public float U0;
    public sqf V;
    public ValueAnimator V0;
    public grf W;
    public FrameLayout X;
    public nva X0;
    public TextView Y;
    public t99 Y0;
    public FrameLayout Z;
    public int Z0;
    public TextView a0;
    public FrameLayout b0;
    public TextView c0;
    public SpannableString c1;
    public FrameLayout d0;
    public boolean d1;
    public jrf e;
    public TextView e0;
    public boolean e1;
    public hrf f;
    public yvf f0;
    public l23 f1;
    public boolean g0;
    public tva g1;
    public int h;
    public od6 i0;
    public hrf j0;
    public boolean k0;
    public FrameLayout l0;
    public FrameLayout m0;
    public krf n;
    public boolean o0;
    public pjf p0;
    public FrameLayout q0;
    public int r;
    public quf r0;
    public boolean s;
    public auf s0;
    public float u0;
    public ValueAnimator v0;
    public sqf w0;
    public int x0;
    public FrameLayout y;
    public boolean y0;
    public boolean z0;
    public final oca w = new oca(this, (byte) 21);
    public final ww3 x = new ww3(this, (byte) 3);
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
    public final eqf h0 = new eqf(this, (byte) 5);
    public int n0 = 0;
    public String t0 = "";
    public final l8f[] C0 = new l8f[2];
    public final eqf R0 = new eqf(this, (byte) 6);
    public final eqf W0 = new eqf(this, (byte) 7);
    public final CharSequence[] a1 = new CharSequence[2];
    public final HashSet b1 = new HashSet();

    public static Typeface A0(Context context) {
        Typeface typeface = h1;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                ml.e();
                Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                h1 = build;
                return build;
            }
            Typeface r1 = nm.r1("fonts/rmono.ttf");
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

    public static void V0(Context context, int i, TL_wallet.walletTransaction wallettransaction, pbf pbfVar, nbf nbfVar, byte[] bArr, wh2 wh2Var, ule uleVar) {
        TL_wallet.nftItem nftitem;
        String str;
        kt7[] kt7VarArr;
        View[] viewArr;
        nbf nbfVar2;
        LinearLayout s0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                v4b v4bVar = new v4b(context, i, 0L, uleVar, null);
                v4bVar.j3 = wallettransaction;
                w38 c = w38.c(wallettransaction);
                if (c != null) {
                    str = c.e();
                } else {
                    str = null;
                }
                v4bVar.Z1.setStatusPill(str);
                v4bVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                v4bVar.show();
                return;
            }
        }
        boolean z = true;
        kt7[] kt7VarArr2 = new kt7[1];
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
        if (pbfVar == null && wh2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(2131232760).getPadding(rect);
            viewArr = viewArr2;
            ?? vqfVar = new vqf(context, uleVar, arrayList, J, i, rect, viewArr);
            vqfVar.setPosition(i2);
            kt7VarArr = kt7VarArr2;
            vqfVar.setAdapter(new wqf(arrayList, context, uleVar, rect, i, kt7VarArr2));
            nbfVar2 = nbfVar;
            s0 = vqfVar;
        } else {
            kt7VarArr = kt7VarArr2;
            viewArr = viewArr2;
            nbfVar2 = nbfVar;
            s0 = s0(context, i, wallettransaction, pbfVar, nbfVar, bArr, wh2Var, uleVar, kt7VarArr, false);
        }
        kt7[] kt7VarArr3 = kt7VarArr;
        xqf xqfVar = new xqf(context, s0, uleVar, s0, viewArr, context);
        kt7VarArr3[0] = xqfVar;
        if ((s0 instanceof qjf) && nbfVar2 != null) {
            xqfVar.m(new lkf(nbfVar2, wallettransaction, (byte) 13));
        }
        kt7 kt7Var = kt7VarArr3[0];
        if (pbfVar == null) {
            z = false;
        }
        kt7Var.s0(z);
        kt7 kt7Var2 = kt7VarArr3[0];
        kt7Var2.U0 = false;
        kt7Var2.show();
    }

    public static void X0(Context context, ule uleVar) {
        dz0 h = y69.h(1, uleVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = nm.M(16.0f);
        int i = yle.b5;
        Drawable Z = yle.Z(M, yle.u0(i, uleVar));
        wme M2 = ane.M(i);
        frameLayout.setBackground(Z);
        ane.j(frameLayout, Z, M2, null, uleVar);
        frameLayout.setPadding(nm.M(36.0f), 0, nm.M(36.0f), nm.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, euh.c(-2.0f, -1));
        linearLayout.addView(new btf(160, context, false), euh.t(160, 160, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131742504, null));
        ane.X(textView, yle.d5, uleVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(nm.r1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView l = y69.l(linearLayout, textView, euh.t(-1, -2, 1, 0, 0, 0, 6), context);
        l.setText(fj6.M0(2131742503, null));
        int i2 = yle.t6;
        ane.X(l, i2, uleVar);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        l.setLineSpacing(nm.M(1.0f), 1.0f);
        linearLayout.addView(l, euh.t(-1, -2, 1, 0, 0, 0, 24));
        orf orfVar = new orf(context, uleVar);
        orfVar.setPadding(nm.M(0.0f), nm.M(8.0f), nm.M(0.0f), nm.M(8.0f));
        orfVar.a(2131232870, fj6.M0(2131742406, null), fj6.M0(2131742405, null));
        linearLayout.addView(orfVar, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        orf orfVar2 = new orf(context, uleVar);
        orfVar2.setPadding(nm.M(0.0f), nm.M(8.0f), nm.M(0.0f), nm.M(8.0f));
        orfVar2.a(2131232868, fj6.M0(2131742475, null), fj6.M0(2131742474, null));
        linearLayout.addView(orfVar2, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        orf orfVar3 = new orf(context, uleVar);
        orfVar3.setPadding(nm.M(0.0f), nm.M(8.0f), nm.M(0.0f), nm.M(8.0f));
        orfVar3.a(2131232872, fj6.M0(2131742591, null), fj6.M0(2131742590, null));
        linearLayout.addView(orfVar3, euh.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        w61 h2 = mob.h(24, uleVar, context, true);
        h2.setText(fj6.M0(2131742508, null));
        linearLayout.addView(h2, euh.t(-1, 48, 1, 0, 0, 0, 0));
        u0i.b(h2, 0.02f, 1.1f);
        od6 od6Var = new od6(context, null);
        ane.X(od6Var, i2, uleVar);
        od6Var.setTextSize(1, 13.0f);
        od6Var.setGravity(17);
        od6Var.setText(j1(fj6.M0(2131742331, null), yle.Rc, uleVar, new rh1(context, (byte) 26)));
        linearLayout.addView(od6Var, euh.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.Q = frameLayout;
        dz0[] dz0VarArr = {h};
        dz0VarArr[0].o0(true);
        dz0VarArr[0].D();
        h2.setOnClickListener(new g5(dz0VarArr, (byte) 8));
        dz0VarArr[0].show();
    }

    public static void Y0(int i, ule uleVar, Context context) {
        c F = c.F(i);
        if (F.R()) {
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                return;
            }
            Z0(context, i, A, true, null, uleVar);
        }
    }

    public static void Z0(Context context, final int i, String str, final boolean z, final e49 e49Var, final ule uleVar) {
        final dz0 dz0Var = new dz0(1, uleVar, context, false);
        dz0Var.p0(-12207881);
        dz0Var.E(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new vrf());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, euh.f(-2.0f, -1, 55, nm.M(12.0f), nm.M(30.0f), nm.M(12.0f), nm.M(12.0f) + nm.n));
        urf urfVar = new urf(context, str);
        if (!z) {
            urfVar.b.setText(fj6.M0(2131746031, null));
        }
        linearLayout.addView(urfVar, euh.r(288, 302, 1));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131742428, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(nm.M(1.0f), 1.0f);
        linearLayout.addView(textView, euh.t(-1, -2, 1, 24, 0, 24, 20));
        final w61 w61Var = new w61(null, context, true);
        w61Var.setRoundRadius(24);
        w61Var.setColor(-1);
        w61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new to2(2131232848, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fj6.M0(2131742589, null));
        } else {
            to2 to2Var = new to2(2131231970, 0);
            to2Var.c(nm.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(to2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) fj6.M0(2131742404, null));
        }
        w61Var.setText(spannableStringBuilder);
        linearLayout.addView(w61Var, euh.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            int i2 = 8;
            textView.setVisibility(8);
            if (e49Var != null) {
                i2 = 0;
            }
            w61Var.setVisibility(i2);
        }
        View l = sh4.l(context, 2131231278);
        l.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
        l.setContentDescription(fj6.M0(2131751964, null));
        u0i.a(l);
        frameLayout.addView(l, euh.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        dz0Var.Q = frameLayout;
        dz0Var.w = true;
        dz0Var.w0 = false;
        dz0Var.x0 = false;
        dz0Var.E(-12207881);
        l.setOnClickListener(new ki(dz0Var, (byte) 7));
        urfVar.f = new ow2(str, (byte) 10);
        dz0Var.show();
        dz0Var.u0(-12207881);
        nm.t3(dz0Var, -12207881, false, null);
        nm.n3(dz0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && dz0Var.getWindow() != null) {
            dz0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        w61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z2 = z;
                dz0 dz0Var2 = dz0Var;
                if (!z2) {
                    dz0Var2.dismiss();
                    e49Var.run();
                    return;
                }
                w61 w61Var2 = w61Var;
                if (w61Var2.U) {
                    return;
                }
                w61Var2.setLoading(true);
                lqf lqfVar = new lqf(w61Var2, dz0Var2, uleVar, (byte) 0);
                int i3 = i;
                c F = c.F(i3);
                F.H0(new mre(i3, lqfVar, F, (byte) 6));
            }
        });
    }

    public static SpannableStringBuilder j1(String str, int i, ule uleVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new vh1(i, uleVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void r1(l8f l8fVar, boolean z) {
        boolean canScrollVertically = l8fVar.canScrollVertically(-1);
        l8fVar.j3.O(z);
        l8fVar.e0();
        if (!canScrollVertically) {
            l8fVar.i3.g1(0, 0);
        }
    }

    public static android.widget.LinearLayout s0(final android.content.Context r37, int r38, org.telegram.tgnet.tl.TL_wallet.walletTransaction r39, defpackage.pbf r40, defpackage.nbf r41, byte[] r42, defpackage.wh2 r43, defpackage.ule r44, defpackage.kt7[] r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wrf.s0(android.content.Context, int, org.telegram.tgnet.tl.TL_wallet$walletTransaction, pbf, nbf, byte[], wh2, ule, kt7[], boolean):android.widget.LinearLayout");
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
        char c;
        if (TextUtils.isEmpty(str)) {
            return fj6.M0(2131742298, null);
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

    public static SpannableStringBuilder x0(int i, long j, ule uleVar) {
        BigDecimal stripTrailingZeros;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        to2 to2Var = new to2(2131232859, 2);
        to2Var.d = false;
        to2Var.c(nm.M(16.0f));
        spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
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
            spannableStringBuilder.setSpan(new bt4(yle.t6, uleVar), length, spannableStringBuilder.length(), 33);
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
        sqf sqfVar;
        if (!this.z0 && (sqfVar = this.w0) != null && sqfVar.isAttachedToWindow()) {
            ViewParent parent = this.w0.getParent();
            xa xaVar = this.a;
            if (parent == xaVar.i3.m(xaVar.j3.H.size() - 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean C0() {
        View m;
        xa xaVar = this.a;
        if (xaVar != null && (m = xaVar.i3.m(this.h)) != null && this.J0 < 0.5f && m.getBottom() > this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final boolean D0() {
        sqf sqfVar = this.w0;
        if (sqfVar != null && this.a != null && (sqfVar.getParent() instanceof View) && ((View) this.w0.getParent()).getTop() <= this.a.getPaddingTop()) {
            return true;
        }
        return false;
    }

    public final void G0(Context context, nva nvaVar, View view) {
        boolean z;
        c F = c.F(this.currentAccount);
        final h16 L = h16.L(this, view);
        L.d0(0.0f, -nm.M(48.0f));
        L.s = (short) 0;
        L.Y(5);
        h16 M = L.M();
        M.b(2131231249, fj6.M0(2131742601, null), new hp1(L, (byte) 0), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        tmf tmfVar = new tmf(this, linearLayout, F, L, (byte) 4);
        M.r(scrollView, euh.o(-1, 350));
        L.b(2131232856, fj6.M0(2131742556, null), new def(tmfVar, L, M, (byte) 10), false);
        a8 B = L.B();
        q63 q63Var = F.h;
        String i = q63Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131748415, null));
            spannableStringBuilder.setSpan(new xh6(nm.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        if (q63Var.f() != null) {
            z = true;
        } else {
            z = false;
        }
        final tmf tmfVar2 = new tmf(F, new boolean[]{z}, B, tmfVar, (byte) 5);
        this.b1.add(tmfVar2);
        tmfVar.run();
        L.b(2131232874, fj6.M0(2131747189, null), new Runnable(this) {
            public final wrf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                h16 h16Var = L;
                wrf wrfVar = this.b;
                wrfVar.getClass();
                switch (b) {
                    case 0:
                        h16Var.v();
                        wrfVar.presentFragment(PasscodeActivity.v0());
                        return;
                    case 1:
                        h16Var.v();
                        wrfVar.presentFragment(new luf());
                        return;
                    case 2:
                        h16Var.v();
                        wrfVar.presentFragment(new f61((byte) 1));
                        return;
                    default:
                        h16Var.v();
                        wrf.X0(wrfVar.getParentActivity(), wrfVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.b(2131232867, fj6.M0(2131742487, null), new Runnable(this) {
            public final wrf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                h16 h16Var = L;
                wrf wrfVar = this.b;
                wrfVar.getClass();
                switch (b) {
                    case 0:
                        h16Var.v();
                        wrfVar.presentFragment(PasscodeActivity.v0());
                        return;
                    case 1:
                        h16Var.v();
                        wrfVar.presentFragment(new luf());
                        return;
                    case 2:
                        h16Var.v();
                        wrfVar.presentFragment(new f61((byte) 1));
                        return;
                    default:
                        h16Var.v();
                        wrf.X0(wrfVar.getParentActivity(), wrfVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        L.l(2131232847, fj6.M0(2131742564, null), new Runnable(this) {
            public final wrf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                h16 h16Var = L;
                wrf wrfVar = this.b;
                wrfVar.getClass();
                switch (b) {
                    case 0:
                        h16Var.v();
                        wrfVar.presentFragment(PasscodeActivity.v0());
                        return;
                    case 1:
                        h16Var.v();
                        wrfVar.presentFragment(new luf());
                        return;
                    case 2:
                        h16Var.v();
                        wrfVar.presentFragment(new f61((byte) 1));
                        return;
                    default:
                        h16Var.v();
                        wrf.X0(wrfVar.getParentActivity(), wrfVar.getResourceProvider());
                        return;
                }
            }
        }, !F.g.d.isEmpty());
        L.k();
        L.b(2131232860, fj6.M0(2131742271, null), new Runnable(this) {
            public final wrf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                h16 h16Var = L;
                wrf wrfVar = this.b;
                wrfVar.getClass();
                switch (b) {
                    case 0:
                        h16Var.v();
                        wrfVar.presentFragment(PasscodeActivity.v0());
                        return;
                    case 1:
                        h16Var.v();
                        wrfVar.presentFragment(new luf());
                        return;
                    case 2:
                        h16Var.v();
                        wrfVar.presentFragment(new f61((byte) 1));
                        return;
                    default:
                        h16Var.v();
                        wrf.X0(wrfVar.getParentActivity(), wrfVar.getResourceProvider());
                        return;
                }
            }
        }, false);
        pva simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(nm.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                gva gvaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                pva menuOverlay = gvaVar.getMenuOverlay();
                if (menuOverlay != null && nvaVar.getParent() == gvaVar.d) {
                    menuOverlay.h(gvaVar, nvaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new sy0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) {
                        public final wrf b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r3;
                            tmf tmfVar3 = tmfVar2;
                            wrf wrfVar = this.b;
                            switch (b) {
                                case 0:
                                    wrfVar.b1.remove(tmfVar3);
                                    return;
                                default:
                                    wrfVar.b1.remove(tmfVar3);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) {
            public final wrf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                tmf tmfVar3 = tmfVar2;
                wrf wrfVar = this.b;
                switch (b) {
                    case 0:
                        wrfVar.b1.remove(tmfVar3);
                        return;
                    default:
                        wrfVar.b1.remove(tmfVar3);
                        return;
                }
            }
        };
        L.c0();
    }

    public final void H0() {
        f21.u(getParentActivity(), c.F(this.currentAccount).j);
    }

    public final void I0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo d = bb5.e(this.currentAccount).d();
        if (d != null && d.pending_ton > 0) {
            wallettransaction = new TL_wallet.walletTransaction();
            TL_wallet.walletTransactionPeerStaking wallettransactionpeerstaking = new TL_wallet.walletTransactionPeerStaking();
            wallettransactionpeerstaking.action = t4d.walletStakingActionWithdraw;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wrf.J0():void");
    }

    public final void K0() {
        Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void L0() {
        Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void M0() {
        c F = c.F(this.currentAccount);
        w61 w61Var = this.N0;
        if (w61Var.U) {
            return;
        }
        w61Var.setLoading(true);
        F.H0(new sb1((Object) F, (Object) new yn9(this, F, (byte) 29), false, false, (byte) 3));
    }

    public final void N0(String str, c cVar, h16 h16Var, LinearLayout linearLayout, c0c c0cVar) {
        String str2;
        float f;
        if (c0cVar == null) {
            return;
        }
        a8 a8Var = new a8(2, this.resourceProvider, getParentActivity(), false, false);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        a8Var.setText(c0cVar.currency);
        if (!TextUtils.isEmpty(c0cVar.translatedTitle)) {
            str2 = c0cVar.translatedTitle;
        } else {
            str2 = c0cVar.title;
        }
        a8Var.setSubtext(str2);
        boolean equals = TextUtils.equals(str, c0cVar.currency);
        TextView textView = a8Var.b;
        if (equals) {
            f = 42.0f;
        } else {
            f = 0.0f;
        }
        textView.setPadding(0, 0, nm.M(f), 0);
        a8Var.setChecked(equals);
        a8Var.setOnClickListener(new l35(cVar, c0cVar, h16Var, (byte) 25));
        linearLayout.addView(a8Var, euh.o(200, -2));
    }

    public final void O0(LinearLayout linearLayout, c cVar, h16 h16Var) {
        c0c c0cVar;
        wrf wrfVar;
        ArrayList<c0c> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        ohd f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                lp4 lp4Var = new lp4(getParentActivity(), getResourceProvider());
                lp4Var.setIsSingleCell(true);
                lp4Var.setViewType(31);
                linearLayout2.addView(lp4Var, euh.o(200, -2));
            }
            return;
        }
        q63 q63Var = cVar2.h;
        q63Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        ohd f2 = q63Var.f();
        c0c c0cVar2 = null;
        if (f2 != null && (arrayList = f2.rates) != null) {
            int size = arrayList.size();
            c0cVar = null;
            int i2 = 0;
            while (i2 < size) {
                c0c c0cVar3 = arrayList.get(i2);
                i2++;
                c0c c0cVar4 = c0cVar3;
                if (c0cVar4 != null) {
                    if (TextUtils.equals(c0cVar4.currency, "USD")) {
                        c0cVar2 = c0cVar4;
                    } else if (TextUtils.equals(c0cVar4.currency, "EUR")) {
                        c0cVar = c0cVar4;
                    }
                }
            }
        } else {
            c0cVar = null;
        }
        if (c0cVar2 == null) {
            c0cVar2 = q63.e();
        }
        arrayList2.add(c0cVar2);
        if (c0cVar != null) {
            arrayList2.add(c0cVar);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(q63Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    q63.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            q63.b(linkedHashSet, inputMethodSubtype);
                        }
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
            q63.a(linkedHashSet, (String) mk7.w1(q63Var.a).r4.g0.g);
            q63.c(linkedHashSet, fj6.D0().y);
            q63.c(linkedHashSet, fj6.D0().z);
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!TextUtils.equals(str, "USD") && !TextUtils.equals(str, "EUR")) {
                    ArrayList<c0c> arrayList3 = f2.rates;
                    int size2 = arrayList3.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            c0c c0cVar5 = arrayList3.get(i3);
                            i3++;
                            c0c c0cVar6 = c0cVar5;
                            if (c0cVar6 != null && TextUtils.equals(c0cVar6.currency, str)) {
                                arrayList2.add(c0cVar6);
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
            c0c c0cVar7 = (c0c) arrayList2.get(i4);
            if (c0cVar7 != null && hashSet.add(c0cVar7.currency)) {
                N0(g, cVar2, h16Var, linearLayout2, c0cVar7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (!hashSet.isEmpty() && !f.rates.isEmpty()) {
            wrfVar = this;
            linearLayout2.addView(new j8(getParentActivity(), wrfVar.resourceProvider), euh.o(-1, 8));
        } else {
            wrfVar = this;
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            c0c c0cVar8 = f.rates.get(i5);
            if (c0cVar8 != null && !hashSet.contains(c0cVar8.currency)) {
                wrfVar.N0(g, cVar, h16Var, linearLayout2, c0cVar8);
            }
            i5++;
            wrfVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void P0(String str) {
        Uri y1 = y1(str);
        String z1 = z1(y1);
        if (z1 != null) {
            int i = this.currentAccount;
            mk7.w1(i).e2().a(z1, null, new fs0(i, new iqf(this, (byte) 4), (byte) 6));
        } else if ((getParentActivity() instanceof LaunchActivity) && new dd6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(y1)) {
        } else {
            nm.h3(new eqf(this, (byte) 18));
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
        ule resourceProvider = getResourceProvider();
        Pattern pattern = yaf.a;
        taf tafVar = new taf(parentActivity, str, resourceProvider, true, i);
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.username = str;
        tLMethod.collectible = tLObject;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new c95(tafVar, (byte) 2));
    }

    public final void S0() {
        b bVar;
        l8f l8fVar = this.C0[0];
        if (l8fVar != null && l8fVar.K && (bVar = this.O0) != null && !bVar.l && !bVar.i && l8fVar.i3.M0() >= l8fVar.j3.H.size() - 3) {
            this.O0.i();
        }
    }

    public final CharSequence T0(int i) {
        vo voVar;
        float f;
        CharSequence[] charSequenceArr = this.a1;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                voVar = this.E0;
                f = 100.0f;
            } else {
                voVar = this.F0;
                f = 50.0f;
            }
            xh6 xh6Var = new xh6(nm.M(f), voVar);
            xh6Var.a(yle.q1(0.45f, -1), yle.q1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(xh6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void U0(boolean z) {
        if (bb5.e(this.currentAccount).j()) {
            eu2.v(null, 2131742338, v41.b0(this), 2131624012, 36);
        } else {
            presentFragment(new xvf(z));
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
            v4b v4bVar = new v4b(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            v4bVar.g3 = nftitem;
            if (this.s0 != null) {
                v4bVar.h3 = new erf(this, tL_starGiftUnique, nftitem);
                v4bVar.i3 = new frf(this, nftitem);
            }
            v4bVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(v4bVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        ule resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            String l = yaf.l(t9f.w0, nftitem);
            if (l != null) {
                int i6 = t9f.w0;
                taf tafVar = new taf(parentActivity, l, resourceProvider, false, i6);
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLObject.username = l;
                tLMethod.collectible = tLObject;
                ConnectionsManager.getInstance(i6).sendRequest(tLMethod, new c95(tafVar, (byte) 2));
                return;
            }
            int i7 = yle.U6;
            int u0 = yle.u0(i7, resourceProvider);
            int i8 = yle.A6;
            yle.u0(i8, resourceProvider);
            dz0 dz0Var = new dz0(1, resourceProvider, (Context) parentActivity, false);
            dz0Var.d0 = i7;
            dz0Var.p0(u0);
            dz0Var.E(u0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            float f = 12.0f;
            linearLayout.setPadding(nm.M(12.0f), nm.M(28.0f), nm.M(12.0f), nm.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            cg0 cg0Var = new cg0(parentActivity);
            cg0Var.setRoundRadius(nm.M(12.0f));
            cg0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(2131232876).mutate();
            int i9 = yle.t6;
            ane.x(cg0Var, mutate, i9, resourceProvider, PorterDuff.Mode.SRC_IN);
            au5 c = kn2.c(nftitem, false);
            if (c != null) {
                cg0Var.m(c, "120_120", mutate, nftitem);
            } else {
                cg0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(cg0Var, euh.r(120, 120, 1));
            TextView textView = new TextView(parentActivity);
            if (TextUtils.isEmpty(nftitem.name)) {
                str = fj6.M0(2131742584, null);
            } else {
                str = nftitem.name;
            }
            textView.setText(str);
            sh4.w(textView, i8, resourceProvider, 1, 17.0f);
            int i10 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, euh.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            ane.X(textView2, i9, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            if (TextUtils.isEmpty(nftitem.description)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            linearLayout.addView(textView2, euh.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, euh.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i11 = 0;
            while (i11 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i10);
                int M = nm.M(16.0f);
                int i12 = yle.X5;
                int u02 = yle.u0(i12, resourceProvider);
                int i13 = yle.c6;
                int u03 = yle.u0(i13, resourceProvider);
                qw9 h0 = yle.h0(M, M, M, M, u02, u03, u03);
                wme M2 = ane.M(i12);
                wme M3 = ane.M(i13);
                linearLayout3.setBackground(h0);
                ane.j(linearLayout3, h0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                if (i11 == 0) {
                    i2 = 2131742306;
                } else {
                    i2 = 2131742410;
                }
                String M0 = fj6.M0(i2, str2);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                if (i11 == 0) {
                    i3 = 2131232889;
                } else {
                    i3 = 2131232880;
                }
                imageView.setImageResource(i3);
                imageView.setImportantForAccessibility(2);
                int i14 = yle.A6;
                ane.s(imageView, i14, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, euh.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                float f2 = f;
                sh4.w(textView3, i14, resourceProvider, 1, f2);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, euh.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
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
                linearLayout2.addView(linearLayout3, euh.m(1.0f, 0, -1, i4, i5, 0));
                i11++;
                f = f2;
                i10 = 17;
                str2 = null;
            }
            ArrayList<xld> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                jhe jheVar = new jhe(parentActivity, resourceProvider);
                int M4 = nm.M(10.0f);
                int i15 = yle.X5;
                ShapeDrawable Z = yle.Z(M4, yle.u0(i15, resourceProvider));
                wme M5 = ane.M(i15);
                jheVar.setBackground(Z);
                ane.j(jheVar, Z, M5, null, resourceProvider);
                ArrayList<xld> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i16 = 0;
                while (i16 < size) {
                    xld xldVar = arrayList2.get(i16);
                    i16++;
                    xld xldVar2 = xldVar;
                    jheVar.g(xldVar2.trait_type, xldVar2.value, null, null);
                }
                linearLayout.addView(jheVar, euh.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            w61 w61Var = new w61(resourceProvider, parentActivity, true);
            w61Var.setRoundRadius(24);
            w61Var.setText(fj6.M0(2131742470, null));
            linearLayout.addView(w61Var, euh.o(-1, 48));
            dz0Var.Q = scrollView;
            dz0Var.U0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new hge(dz0Var, nftitem, (byte) 20));
            linearLayout2.getChildAt(1).setOnClickListener(new tve(parentActivity, (byte) 5));
            w61Var.setOnClickListener(new tve(dz0Var, (byte) 6));
            dz0Var.show();
            dz0Var.E(u0);
            nm.t3(dz0Var, u0, false, null);
        }
    }

    public final void a1() {
        if (getParentActivity() != null && this.Y0 == null && this.X0 != null) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.Y0 = t99.k(this, this.X0, new tb((byte) 14), new iqf(this, (byte) 3), new eqf(this, (byte) 14));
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
                this.v0.setInterpolator(i63.h);
                this.v0.addUpdateListener(new hqf(this, (byte) 0));
                this.v0.addListener(new t7(this, f, (byte) 8));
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
        int round = Math.round(nm.M(46.0f) * f);
        if (this.x0 != round) {
            this.x0 = round;
            s1(0);
            s1(1);
        }
    }

    @Override
    public final boolean canBeginSlide() {
        auf aufVar = this.s0;
        if ((aufVar == null || !aufVar.t0) && super.canBeginSlide()) {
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
        rrf rrfVar = this.B0;
        if (rrfVar != null) {
            rrfVar.b(null);
        }
        this.f = null;
        this.W = null;
        this.V = null;
        this.w0 = null;
        this.A0 = null;
        l8f[] l8fVarArr = this.C0;
        l8fVarArr[0] = null;
        l8fVarArr[1] = null;
        ka5 ka5Var = this.P0;
        if (ka5Var != null && !ka5Var.a.isEmpty()) {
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
        auf aufVar = this.s0;
        if (aufVar != null) {
            aufVar.p();
        }
        this.s0 = null;
        View createView = super.createView(context);
        srf srfVar = new srf(this, context);
        srfVar.addView(createView, euh.c(-1.0f, -1));
        this.fragmentView = srfVar;
        ane.h(yle.U6, getResourceProvider(), srfVar);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        mva E = this.simpleActionBar.E();
        nva a = E.a(2, 2131232709);
        this.X0 = a;
        a.setOnClickListener(new View.OnClickListener(this) {
            public final wrf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wrf wrfVar = this.b;
                switch (b) {
                    case 0:
                        wrfVar.a1();
                        return;
                    case 1:
                        wrfVar.presentFragment(new i6f(6, null));
                        return;
                    case 2:
                        wrfVar.K0();
                        return;
                    case 3:
                        wrfVar.L0();
                        return;
                    default:
                        wrfVar.M0();
                        return;
                }
            }
        });
        nva a2 = E.a(1, 2131231253);
        a2.setOnClickListener(new l35(this, context, a2, (byte) 26));
        sqf sqfVar = new sqf(this, context, (byte) 1);
        this.V = sqfVar;
        sqfVar.setClipToPadding(false);
        this.V.setClipChildren(false);
        this.V.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(4.0f));
        grf grfVar = new grf(this, context);
        this.W = grfVar;
        grfVar.setDefaultRadiusDp(22);
        this.W.setOnAnimatedHeightChangedListener(new eqf(this, (byte) 17));
        TextView textView = new TextView(context);
        this.Y = textView;
        textView.setText(fj6.M0(2131742273, null));
        this.X = t0(this.Y, new eqf(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.a0 = textView2;
        this.Z = t0(textView2, new eqf(this, (byte) 0));
        TextView textView3 = new TextView(context);
        this.c0 = textView3;
        this.b0 = t0(textView3, new eqf(this, (byte) 1));
        TextView textView4 = new TextView(context);
        this.e0 = textView4;
        this.d0 = t0(textView4, new eqf(this, (byte) 2));
        this.f0 = new yvf(context, getResourceProvider(), new eqf(this, (byte) 3), new eqf(this, (byte) 4));
        this.V.addView(this.W, euh.c(-2.0f, -1));
        od6 od6Var = new od6(context, null);
        this.i0 = od6Var;
        this.k0 = false;
        od6Var.setAlpha(0.0f);
        od6 od6Var2 = this.i0;
        int i = yle.t6;
        ane.X(od6Var2, i, this.resourceProvider);
        this.i0.setTextSize(1, 13.0f);
        this.i0.setGravity(17);
        this.i0.setText(j1(fj6.M0(2131742331, null), yle.Rc, this.resourceProvider, new rh1(context, (byte) 25)));
        this.i0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.i0, euh.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        hrf hrfVar = new hrf(this, context, (byte) 0);
        this.j0 = hrfVar;
        hrfVar.setImportantForAccessibility(2);
        this.l0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m0 = frameLayout;
        int i2 = yle.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = yle.c6;
        qw9 X = yle.X(themedColor, yle.s(themedColor2, getThemedColor(i3)), 16, 16);
        wme M = ane.M(i2);
        wme p = ane.p(i2, i3);
        ule resourceProvider = getResourceProvider();
        frameLayout.setBackground(X);
        ane.j(frameLayout, X, M, p, resourceProvider);
        this.l0.addView(this.m0, euh.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = nm.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232877);
        this.m0.addView(imageView, euh.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        ane.X(textView5, yle.k7, this.resourceProvider);
        eu2.q(16.0f, 1, 2131742431, textView5, null);
        this.m0.addView(textView5, euh.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        this.m0.setOnClickListener(new View.OnClickListener(this) {
            public final wrf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wrf wrfVar = this.b;
                switch (b) {
                    case 0:
                        wrfVar.a1();
                        return;
                    case 1:
                        wrfVar.presentFragment(new i6f(6, null));
                        return;
                    case 2:
                        wrfVar.K0();
                        return;
                    case 3:
                        wrfVar.L0();
                        return;
                    default:
                        wrfVar.M0();
                        return;
                }
            }
        });
        u0i.b(this.m0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, euh.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.H = view;
        this.y.addView(view, euh.e(1, 1, 19));
        this.J = false;
        this.K.setEmpty();
        this.M.reset();
        daa daaVar = new daa(this, context);
        this.I = daaVar;
        daaVar.setClipChildren(false);
        this.I.setClipToPadding(false);
        jrf jrfVar = new jrf(this, context);
        this.e = jrfVar;
        jrfVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) {
            public final wrf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wrf wrfVar = this.b;
                switch (b) {
                    case 0:
                        wrfVar.a1();
                        return;
                    case 1:
                        wrfVar.presentFragment(new i6f(6, null));
                        return;
                    case 2:
                        wrfVar.K0();
                        return;
                    case 3:
                        wrfVar.L0();
                        return;
                    default:
                        wrfVar.M0();
                        return;
                }
            }
        });
        this.a.H2.b.add(this.x);
        hrf hrfVar2 = new hrf(this, context, (byte) 1);
        this.f = hrfVar2;
        hrfVar2.setImportantForAccessibility(2);
        krf krfVar = new krf(this, context);
        this.n = krfVar;
        krfVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, euh.c(-2.0f, -1));
        srfVar.addView(this.n, euh.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.D0 = this.e.getBalanceLayout();
        this.E0 = this.e.getBalanceView();
        this.F0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(faf.r(getUserConfig().f()).toUpperCase());
        this.L0 = 0.0f;
        mme mmeVar = new mme((byte) 23, context, this);
        this.K0 = mmeVar;
        mmeVar.setOrientation(0);
        this.K0.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(12.0f));
        w61 w61Var = new w61(this.resourceProvider, context, true);
        w61Var.setRoundRadius(24);
        this.M0 = w61Var;
        w61Var.setText(fj6.M0(2131742613, null));
        this.K0.addView(this.M0, euh.m(1.0f, 0, 48, 0, 4, 0));
        this.M0.setOnClickListener(new View.OnClickListener(this) {
            public final wrf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wrf wrfVar = this.b;
                switch (b) {
                    case 0:
                        wrfVar.a1();
                        return;
                    case 1:
                        wrfVar.presentFragment(new i6f(6, null));
                        return;
                    case 2:
                        wrfVar.K0();
                        return;
                    case 3:
                        wrfVar.L0();
                        return;
                    default:
                        wrfVar.M0();
                        return;
                }
            }
        });
        w61 w61Var2 = new w61(this.resourceProvider, context, true);
        w61Var2.setRoundRadius(24);
        this.N0 = w61Var2;
        w61Var2.setText(fj6.M0(2131742409, null));
        this.N0.setEnabled(c.F(this.currentAccount).e());
        this.N0.setOnClickListener(new View.OnClickListener(this) {
            public final wrf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wrf wrfVar = this.b;
                switch (b) {
                    case 0:
                        wrfVar.a1();
                        return;
                    case 1:
                        wrfVar.presentFragment(new i6f(6, null));
                        return;
                    case 2:
                        wrfVar.K0();
                        return;
                    case 3:
                        wrfVar.L0();
                        return;
                    default:
                        wrfVar.M0();
                        return;
                }
            }
        });
        this.K0.addView(this.N0, euh.m(1.0f, 0, 48, 4, 0, 0));
        o1(this.e.getStickerStyle());
        this.O0 = c.F(this.currentAccount).J();
        this.a.setDescendantFocusability(131072);
        auf aufVar2 = new auf(this, this.e, new uk9(this, srfVar, (byte) 15), null);
        this.s0 = aufVar2;
        srfVar.addView(aufVar2, euh.c(-1.0f, -1));
        this.t0 = "";
        this.w0 = new sqf(this, context, (byte) 0);
        os1 os1Var = new os1(this, context, this.resourceProvider, (byte) 11);
        this.A0 = os1Var;
        os1Var.setAllowDisallowInterceptTouch(false);
        this.A0.setAdapter(new ap0((byte) 12, context, this));
        this.glassEngine.c(this.A0);
        pjf l = this.A0.l(-2, true);
        this.p0 = l;
        l.i(i, yle.A6, i, i3, i2);
        di0 baseSimpleGlass = getBaseSimpleGlass();
        nn0 m = awg.m(this.resourceProvider);
        pjf pjfVar = this.p0;
        in0 c = baseSimpleGlass.c.c(pjfVar, null, false);
        c.q(m);
        c.s(nm.M(20.0f));
        pjfVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.q0 = frameLayout3;
        frameLayout3.setTranslationZ(nm.M(20.0f));
        this.q0.setClipChildren(false);
        this.q0.setClipToPadding(false);
        quf qufVar = new quf(context, this.p0, this.resourceProvider, new iqf(this, (byte) 0), new iqf(this, (byte) 1), new iqf(this, (byte) 2));
        this.r0 = qufVar;
        qufVar.setClipChildren(false);
        quf qufVar2 = this.r0;
        in0 c2 = baseSimpleGlass.c.c(qufVar2, null, false);
        c2.q(m);
        c2.s(nm.M(20.0f));
        qufVar2.y = c2;
        qufVar2.invalidate();
        this.q0.addView(this.r0, euh.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.A0.setPosition(this.n0);
        u1();
        this.w0.addView(this.A0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.q0;
        auf aufVar3 = this.s0;
        if (aufVar3 != null) {
            childCount = viewGroup.indexOfChild(aufVar3);
        } else {
            childCount = viewGroup.getChildCount();
        }
        viewGroup.addView(frameLayout4, childCount, euh.e(-1, 40, 48));
        b1(this.o0);
        ka5 ka5Var2 = this.P0;
        if (ka5Var2 != null) {
            this.s0.a0(ka5Var2);
        }
        this.a.l(new aua(this, (byte) 22));
        f8f f8fVar = this.a.j3;
        f8fVar.r = false;
        f8fVar.O(false);
        rrf rrfVar2 = new rrf(this);
        this.B0 = rrfVar2;
        rrfVar2.b(this.a);
        k1();
        this.O0.i();
        this.simpleActionBar.post(new eqf(this, (byte) 15));
        this.a.post(new eqf(this, (byte) 16));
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
        xa xaVar;
        f8f f8fVar;
        if (i2 == this.currentAccount) {
            if (i == ex7.i4 && this.E0 != null) {
                k1();
                Iterator it = this.b1.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            } else if (i == ex7.E3) {
                x1();
            } else if (i == ex7.k4) {
                v1();
            } else if (i == ex7.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof j6d) {
                        this.d1 = true;
                        this.e1 = ((j6d) obj).has_password;
                        xa xaVar2 = this.a;
                        if (xaVar2 != null && (f8fVar = xaVar2.j3) != null) {
                            f8fVar.O(true);
                            return;
                        }
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TLMethod(), new lc((byte) 0), new h9b(this, (byte) 15));
            } else if (i == ex7.j4 && objArr.length > 0) {
                Object obj2 = objArr[0];
                b bVar = this.O0;
                if (obj2 == bVar && (xaVar = this.a) != null && xaVar.j3 != null) {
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
        TL_wallet.walletStakingInfo d = bb5.e(this.currentAccount).d();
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
            quf qufVar = this.r0;
            if (qufVar != null) {
                qufVar.a();
            }
            if (this.U0 <= 0.0f && C0()) {
                int top = this.a.i3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.I0();
                if (top < 0) {
                    this.a.C0(0, top, i63.h);
                    return;
                }
                return;
            }
            this.a.I0();
            q0(true);
            eqf eqfVar = this.W0;
            nm.r(eqfVar);
            if (j > 0) {
                nm.i3(eqfVar, j + 260);
            }
        }
    }

    public final void g1(h16 h16Var, View view) {
        pva simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(nm.M(20.0f));
            tva tvaVar = this.g1;
            if (tvaVar == null || tvaVar.H != simpleMenuOverlay) {
                tvaVar = new tva(simpleMenuOverlay, getBaseSimpleGlass(), getResourceProvider(), new wh0(this, (byte) 7));
                tvaVar.J = nm.O(3.33f);
                tvaVar.K = nm.M(4.0f);
                tvaVar.L = nm.M(11.0f);
                this.g1 = tvaVar;
            }
            pva pvaVar = tvaVar.H;
            if (!pvaVar.L) {
                if (pvaVar.g(tvaVar)) {
                    pvaVar.a(false);
                }
                tvaVar.M = view;
                if (!tvaVar.f) {
                    tvaVar.e = view;
                }
                ViewGroup viewGroup = h16Var.H;
                viewGroup.measure(View.MeasureSpec.makeMeasureSpec(view.getRootView().getWidth(), Integer.MIN_VALUE), 0);
                int M = nm.M(6.0f) + viewGroup.getMeasuredHeight();
                pvaVar.c(((View) pvaVar.getParent()).getHeight());
                pvaVar.b(view);
                float[] fArr = pvaVar.t0;
                boolean z = true;
                float height = pvaVar.r0 - (fArr[1] + view.getHeight());
                float f = fArr[1] - pvaVar.q0;
                if (height >= M || f <= height) {
                    z = false;
                }
                tvaVar.N = z;
                h16Var.G0 = pvaVar;
                h16Var.H0 = tvaVar;
                h16Var.c0();
            }
            View view2 = this.fragmentView;
            if (view2 instanceof srf) {
                srf srfVar = (srf) view2;
                srfVar.Q();
                srfVar.c0 = h16Var;
                srfVar.d0 = false;
                return;
            }
            return;
        }
        h16Var.c0();
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, f8f f8fVar) {
        boolean z;
        c F = c.F(this.currentAccount);
        x1();
        arrayList.add(v6f.m(this.V));
        this.h = arrayList.size();
        hrf hrfVar = this.f;
        v6f v6fVar = new v6f(-4);
        v6fVar.c = hrfVar;
        v6fVar.A = -1;
        v6fVar.e = true;
        arrayList.add(v6fVar);
        arrayList.add(v6f.m(this.K0));
        if (this.f0 != null && e1()) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (z) {
            bb5 e = bb5.e(this.currentAccount);
            this.f0.a(e.d(), F.C(), e.j());
            arrayList.add(v6f.m(this.f0));
        }
        boolean d1 = d1();
        this.z0 = d1;
        if (d1) {
            String M0 = fj6.M0(2131742406, null);
            String M02 = fj6.M0(2131742405, null);
            int i = nrf.b;
            v6f M = v6f.M(nrf.class);
            M.k = 2131232870;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = fj6.M0(2131742475, null);
            String M04 = fj6.M0(2131742474, null);
            v6f M2 = v6f.M(nrf.class);
            M2.k = 2131232868;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = fj6.M0(2131742591, null);
            String M06 = fj6.M0(2131742590, null);
            v6f M3 = v6f.M(nrf.class);
            M3.k = 2131232872;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(v6f.m(this.j0));
        } else if (this.w0 != null) {
            if (this.d1 && !this.e1 && F.C() > 500000000) {
                arrayList.add(v6f.k(this.l0));
            }
            arrayList.add(v6f.r(this.w0, true));
        }
        od6 od6Var = this.i0;
        if (od6Var != null) {
            this.k0 = false;
            od6Var.animate().cancel();
            this.i0.setAlpha(0.0f);
            this.i0.setVisibility(4);
        }
    }

    public final void h1() {
        this.Q0 = false;
        quf qufVar = this.r0;
        if (qufVar != null) {
            qufVar.b(false);
        }
        this.n0 = 0;
        os1 os1Var = this.A0;
        if (os1Var != null) {
            os1Var.setPosition(0);
        }
    }

    @Override
    public final CharSequence i0() {
        return fj6.M0(2131742328, null);
    }

    public final void i1() {
        this.s = false;
        xa xaVar = this.a;
        if (xaVar != null) {
            xaVar.H2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        jrf jrfVar = this.e;
        if (jrfVar != null) {
            jrfVar.setAdditionalTilt(0.0f);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(v6f v6fVar, View view) {
        ka5 ka5Var;
        Object obj = v6fVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            W0((TL_wallet.nftItem) obj);
        } else if (v6fVar.d == -10001 && (ka5Var = this.P0) != null) {
            ka5Var.f();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            V0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) v6fVar.H, null, null, null, null, getResourceProvider());
        }
    }

    @Override
    public final boolean k0(v6f v6fVar, View view) {
        TL_wallet.nftItem nftitem;
        final String l;
        auf aufVar;
        if ((view instanceof otf) && (aufVar = this.s0) != null) {
            aufVar.T((otf) view);
            return true;
        }
        if (view instanceof kn2) {
            Object obj = v6fVar.H;
            if ((obj instanceof TL_wallet.nftItem) && (l = yaf.l(this.currentAccount, (nftitem = (TL_wallet.nftItem) obj))) != null) {
                final String q = zt6.q(mk7.w1(this.currentAccount).S2, "/", l, new StringBuilder("https://"));
                h16 K = h16.K(this, view);
                K.b(2131232237, fj6.M0(2131750432, null), new Runnable(this) {
                    public final wrf b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        String str = l;
                        wrf wrfVar = this.b;
                        switch (b) {
                            case 0:
                                wrfVar.R0(str);
                                return;
                            case 1:
                                nm.g(str);
                                v41.b0(wrfVar).k(false).j();
                                return;
                            default:
                                Activity parentActivity = wrfVar.getParentActivity();
                                ule resourceProvider = wrfVar.getResourceProvider();
                                String str2 = l;
                                wrfVar.showDialog(new noa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                return;
                        }
                    }
                }, false);
                K.b(2131232218, fj6.M0(2131751685, null), new Runnable(this) {
                    public final wrf b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        String str = q;
                        wrf wrfVar = this.b;
                        switch (b) {
                            case 0:
                                wrfVar.R0(str);
                                return;
                            case 1:
                                nm.g(str);
                                v41.b0(wrfVar).k(false).j();
                                return;
                            default:
                                Activity parentActivity = wrfVar.getParentActivity();
                                ule resourceProvider = wrfVar.getResourceProvider();
                                String str2 = q;
                                wrfVar.showDialog(new noa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                return;
                        }
                    }
                }, false);
                K.b(2131232378, fj6.M0(2131744982, null), new Runnable(this) {
                    public final wrf b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        String str = q;
                        wrf wrfVar = this.b;
                        switch (b) {
                            case 0:
                                wrfVar.R0(str);
                                return;
                            case 1:
                                nm.g(str);
                                v41.b0(wrfVar).k(false).j();
                                return;
                            default:
                                Activity parentActivity = wrfVar.getParentActivity();
                                ule resourceProvider = wrfVar.getResourceProvider();
                                String str2 = q;
                                wrfVar.showDialog(new noa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                return;
                        }
                    }
                }, false);
                K.b(2131231919, fj6.M0(2131742306, null), new lkf(this, nftitem, (byte) 16), false);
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
        w61 w61Var = this.N0;
        if (F.R() && F.e()) {
            z = true;
        } else {
            z = false;
        }
        w61Var.setEnabled(z);
        if (!F.R()) {
            this.E0.setText(T0(0));
            this.F0.setText(T0(1));
            this.e.k(0L, 0L);
            return;
        }
        bb5.e(this.currentAccount).k(false);
        v1();
        ka5 ka5Var = this.P0;
        if (ka5Var != null && !ka5Var.h && !ka5Var.i && ka5Var.m == null) {
            ka5Var.f();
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
            jrf jrfVar = this.e;
            daa daaVar = this.I;
            Matrix matrix = this.L;
            if (jrfVar.g(daaVar, matrix)) {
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
                daa daaVar2 = this.I;
                int[] iArr = this.S;
                daaVar2.getLocationInWindow(iArr);
                View view = this.H;
                int[] iArr2 = this.R;
                view.getLocationInWindow(iArr2);
                this.e.i(this.I0, this.y.getWidth() / 0.7826087f);
                float f3 = iArr2[0] - iArr[0];
                float f4 = oq1.f(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = i4 << 1;
                    float V1 = nm.V1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.I0);
                    float[] fArr3 = this.Q;
                    fArr3[i5] = V1;
                    int i6 = i5 + 1;
                    fArr3[i6] = nm.V1(fArr2[i6], (fArr[i6] * 0.7826087f) + f4, this.I0);
                }
                Matrix matrix2 = this.N;
                boolean polyToPoly = matrix2.setPolyToPoly(this.O, 0, this.Q, 0, 4);
                Matrix matrix3 = this.M;
                if (polyToPoly && !matrix3.equals(matrix2)) {
                    matrix3.set(matrix2);
                    this.I.invalidate();
                }
                jrf jrfVar2 = this.e;
                Matrix matrix4 = jrfVar2.c;
                Matrix matrix5 = jrfVar2.e;
                Matrix matrix6 = jrfVar2.d;
                if (matrix.invert(matrix6)) {
                    matrix5.setConcat(matrix6, matrix3);
                    if (!jrfVar2.n || !matrix4.equals(matrix5)) {
                        matrix4.set(matrix5);
                        jrfVar2.n = true;
                        jrfVar2.R.invalidate();
                    }
                }
                float V12 = nm.V1(1.0f, 1.0952381f, this.I0);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
                this.F0.setScaleX(V12);
                this.F0.setScaleY(V12);
            }
        }
    }

    public final void m1() {
        daa daaVar;
        float i;
        boolean z;
        float f;
        float f2;
        jrf jrfVar;
        int i2;
        ?? r16;
        boolean z2;
        LinearLayout linearLayout;
        boolean z3;
        float min;
        float f3;
        float height;
        jrf jrfVar2;
        if (this.a != null && this.e != null && this.D0 != null && this.H != null && (daaVar = this.I) != null && this.simpleActionBar != null) {
            daaVar.bringToFront();
            View m = this.a.i3.m(this.h);
            xa xaVar = this.a;
            if (m == null) {
                if (xaVar.i3.K0() > this.h) {
                    i = 1.0f;
                } else {
                    i = 0.0f;
                }
            } else {
                i = Utilities.i((xaVar.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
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
            float M = nm.M(f);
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
                f2 = Math.max(0.0f, (m.getHeight() / 2.0f) + nm.M(24.0f)) * this.I0;
            } else {
                f2 = 0.0f;
            }
            float V1 = nm.V1(1.0f, 0.8f, this.I0);
            this.e.setPivotX(jrfVar.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(V1);
            this.e.setScaleY(V1);
            this.e.setAlpha(1.0f - Utilities.l(nm.B1(i, 0.75f, 1.0f)));
            jrf jrfVar3 = this.e;
            if (!z && (m == null || i >= 1.0f || m.getBottom() <= this.a.getPaddingTop() || m.getTop() >= this.a.getHeight() - this.a.getPaddingBottom())) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            jrfVar3.setVisibility(i2);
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
                float M2 = nm.M(4.0f) + this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]);
                float f6 = 1.0f - f4;
                if (z3) {
                    height = 0.0f;
                } else {
                    height = this.e.getHeight() * 0.35f;
                }
                float f7 = M2 - (f6 * height);
                if (z3) {
                    f7 = zt6.d(0.9f - f5, this.e.getHeight(), 2.0f, f7);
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
                        nm.r(this.W0);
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
                    width = nm.V1(width, width2, l);
                    f7 = nm.V1(f7, y, l);
                    f5 = nm.V1(f5, 1.0f, l);
                    f4 = nm.V1(f4, 1.0f, l);
                }
                this.e.setPivotX(jrfVar2.getWidth() * 0.5f);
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
                nm.F2(this.D0);
                this.J = z2;
                if (z2) {
                    this.I.addView(this.D0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                    this.D0.layout(0, 0, rect.width(), rect.height());
                    l1();
                } else {
                    jrf jrfVar4 = this.e;
                    jrfVar4.i(0.0f, 0.0f);
                    LinearLayout linearLayout2 = jrfVar4.Q;
                    nm.F2(linearLayout2);
                    linearLayout2.setScaleX(1.0f);
                    linearLayout2.setScaleY(1.0f);
                    linearLayout2.setRotationX(0.0f);
                    linearLayout2.setRotationY(0.0f);
                    linearLayout2.setTranslationX(0.0f);
                    linearLayout2.setTranslationY(0.0f);
                    fsf fsfVar = jrfVar4.S;
                    fsfVar.setScaleX(1.0f);
                    fsfVar.setScaleY(1.0f);
                    jrfVar4.I.addView(linearLayout2, jrfVar4.U);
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
                this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f8) * (-nm.M(8.0f)));
            }
        }
    }

    public final void n1(float f) {
        int themedColor = getThemedColor(yle.A6);
        this.E0.setTextColor(nm.f2(f, -1, themedColor));
        vo voVar = this.F0;
        float[] fArr = this.e.f0;
        int i = -7868417;
        if (fArr != null) {
            i = so2.f(fArr[8], ptf.q(-7868417, 0, fArr), ptf.q(-7868417, 3, fArr));
        }
        voVar.setTextColor(nm.f2(f, i, so2.p(themedColor, 143)));
        gsf gsfVar = this.G0;
        if (gsfVar != null) {
            gsfVar.y = nm.f2(f, -1, getThemedColor(yle.xi));
        }
        mrf mrfVar = this.H0;
        if (mrfVar != null) {
            float[] fArr2 = this.e.f0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = so2.f(fArr2[8], ptf.q(-9577217, 0, fArr2), ptf.q(-9577217, 3, fArr2));
            }
            mrfVar.a = so2.p(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.E0.invalidate();
    }

    public final void o1(float[] fArr) {
        boolean z;
        float f;
        float f2;
        if (this.M0 != null && this.N0 != null) {
            float f3 = ptf.k(getThemedColor(yle.U6))[0];
            if (f3 < 0.6f) {
                z = true;
            } else {
                z = false;
            }
            int c = ptf.c(getThemedColor(yle.xi), fArr);
            if (z) {
                f2 = f3 + 0.25f;
                f = 1.0f;
            } else {
                f = f3 - 0.2f;
                f2 = 0.0f;
            }
            float[] k = ptf.k(c);
            float f4 = k[0];
            int i = -16777216;
            if (f4 < f2 || f4 > f) {
                c = (c & (-16777216)) | (ptf.m(Math.max(f2, Math.min(f, f4)), k[1], k[2]) & 16777215);
            }
            if (c != this.Z0) {
                this.Z0 = c;
                if (so2.h(c) <= 0.550000011920929d) {
                    i = getThemedColor(yle.Bi);
                }
                w61[] w61VarArr = {this.M0, this.N0};
                for (int i2 = 0; i2 < 2; i2++) {
                    w61 w61Var = w61VarArr[i2];
                    w61Var.setColor(c);
                    w61Var.setTextColor(i);
                }
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        t99 t99Var = this.Y0;
        if (t99Var != null) {
            if (z) {
                t99Var.e();
            }
            return false;
        }
        quf qufVar = this.r0;
        if (qufVar != null && qufVar.H) {
            if (z) {
                qufVar.b(false);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBeginSlide() {
        rrf rrfVar = this.B0;
        if (rrfVar != null) {
            rrfVar.c();
        }
        xa xaVar = this.a;
        if (xaVar != null) {
            xaVar.I0();
        }
        l8f z0 = z0();
        if (z0 != null) {
            z0.I0();
        }
        super.onBeginSlide();
    }

    @Override
    public final boolean onFragmentCreate() {
        Context context = a.b;
        if (yrf.k0.compareAndSet(false, true)) {
            yrf.l0.postRunnable(new rh1(context, (byte) 27));
        }
        getNotificationCenter().b(this, ex7.i4);
        getNotificationCenter().b(this, ex7.E3);
        getNotificationCenter().b(this, ex7.j4);
        getNotificationCenter().b(this, ex7.k4);
        getNotificationCenter().b(this, ex7.s0);
        c F = c.F(this.currentAccount);
        ka5 D = F.D();
        this.P0 = D;
        eqf eqfVar = this.R0;
        ArrayList arrayList = D.d;
        if (!arrayList.contains(eqfVar)) {
            arrayList.add(eqfVar);
        }
        l23 l23Var = this.f1;
        if (l23Var != null) {
            l23Var.run();
        }
        int i = F.G;
        F.G = i + 1;
        HashSet hashSet = F.H;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            F.g0();
        }
        this.f1 = new l23(F, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new TLMethod(), new lc((byte) 0), new h9b(this, (byte) 15));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        t99 t99Var = this.Y0;
        if (t99Var != null) {
            t99Var.g();
            nm.F2(this.Y0);
            this.Y0 = null;
        }
        nm.r(this.W0);
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        auf aufVar = this.s0;
        if (aufVar != null) {
            aufVar.p();
        }
        jrf jrfVar = this.e;
        if (jrfVar != null) {
            jrfVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.v0;
        if (valueAnimator2 != null) {
            this.v0 = null;
            valueAnimator2.cancel();
        }
        ka5 ka5Var = this.P0;
        if (ka5Var != null) {
            ka5Var.d.remove(this.R0);
        }
        i1();
        rrf rrfVar = this.B0;
        if (rrfVar != null) {
            rrfVar.b(null);
        }
        getNotificationCenter().n(this, ex7.i4);
        getNotificationCenter().n(this, ex7.E3);
        getNotificationCenter().n(this, ex7.j4);
        getNotificationCenter().n(this, ex7.k4);
        getNotificationCenter().n(this, ex7.s0);
        nm.r(this.h0);
        nm.F2(this.I);
        b bVar = this.O0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        l23 l23Var = this.f1;
        if (l23Var != null) {
            l23Var.run();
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
        od6 od6Var = this.i0;
        if (od6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) od6Var.getLayoutParams();
            layoutParams.bottomMargin = nm.M(24.0f) + i4;
            this.i0.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        t99 t99Var = this.Y0;
        if (t99Var != null) {
            t99Var.g();
            nm.F2(this.Y0);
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
            alertDialog$Builder.a.X = nm.X2(fj6.M0(2131746034, null));
            alertDialog$Builder.j(fj6.M0(2131746832, null), new fqf(this));
            alertDialog$Builder.g(fj6.M0(2131751695, null), null);
            int i2 = yle.F5;
            alertDialog$Builder.l(2131624137, 72, yle.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            gvaVar.post(new eqf(this, (byte) 15));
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
            jrf jrfVar = this.e;
            if (jrfVar != null && this.M0 != null && this.N0 != null) {
                o1(jrfVar.getStickerStyle());
            }
            od6 od6Var = this.i0;
            if (od6Var != null) {
                od6Var.invalidate();
            }
            TextView textView = this.a0;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.c0;
            if (textView2 != null) {
                textView2.invalidate();
            }
            grf grfVar = this.W;
            if (grfVar != null) {
                grfVar.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null && gvaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.S0 = view2;
            view2.setOutlineProvider(null);
            this.S0.setTranslationZ(nm.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.q0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.q0));
            }
            frameLayout.addView(this.S0, indexOfChild, euh.e(-1, 0, 48));
            this.S0.setBackground(getBaseSimpleGlass().b(this.S0));
            this.simpleActionBar.setBackground(null);
        }
        gva gvaVar2 = this.simpleActionBar;
        if (gvaVar2 != null) {
            gvaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(nm.M(20.0f));
        }
        getBaseSimpleGlass().p = new cd0(this, (byte) 13);
    }

    public final void p1() {
        xa xaVar = this.a;
        if (xaVar != null && this.e != null) {
            float b = xaVar.H2.b(1);
            float min = Math.min(10.0f, this.a.H2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f));
            this.e.setAdditionalTilt(Math.max(0.0f, (this.I0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.I0))) * 90.0f) - 10.0f)) + min);
            this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.I0, 0.33000001311302185d)));
        }
    }

    public final void q0(boolean z) {
        float f;
        long j;
        i63 i63Var;
        nm.r(this.W0);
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
            i63Var = new i63(0.05d, 0.7d, 0.1d, 1.0d);
        } else {
            i63Var = new i63(0.4d, 0.0d, 0.2d, 1.0d);
        }
        valueAnimator2.setInterpolator(i63Var);
        this.V0.addUpdateListener(new hqf(this, (byte) 1));
        this.V0.addListener(new fkf(this, (byte) 9));
        this.V0.start();
    }

    public final void q1(boolean z) {
        boolean d1 = d1();
        xa xaVar = this.a;
        l8f[] l8fVarArr = this.C0;
        if (xaVar != null && this.z0 != d1) {
            this.z0 = d1;
            xaVar.I0();
            for (l8f l8fVar : l8fVarArr) {
                if (l8fVar != null) {
                    l8fVar.I0();
                }
            }
            this.a.j3.O(false);
            this.a.i3.g1(0, 0);
            this.a.post(new eqf(this, (byte) 16));
        }
        if (!d1) {
            for (l8f l8fVar2 : l8fVarArr) {
                if (l8fVar2 != null) {
                    r1(l8fVar2, z);
                }
            }
            sqf sqfVar = this.w0;
            if (sqfVar != null) {
                sqfVar.post(new eqf(this, (byte) 8));
                this.w0.post(new eqf(this, (byte) 9));
            }
        }
    }

    public final void r0() {
        gva gvaVar;
        if (this.I != null && (gvaVar = this.simpleActionBar) != null && (gvaVar.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            if (this.I.getParent() != this.simpleActionBar) {
                nm.F2(this.I);
                this.simpleActionBar.addView(this.I, euh.c(56.0f, -1));
            }
            this.I.bringToFront();
            this.I.post(new eqf(this, (byte) 16));
        }
    }

    public final void s1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        l8f l8fVar = this.C0[i];
        if (l8fVar != null) {
            xa xaVar = this.a;
            if (xaVar != null) {
                i2 = xaVar.getPaddingTop();
            } else {
                i2 = 0;
            }
            int i6 = i2 + this.x0;
            if (i == 1) {
                i3 = nm.M(4.0f);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            xa xaVar2 = this.a;
            if (xaVar2 != null) {
                i4 = xaVar2.getPaddingBottom();
            } else {
                i4 = 0;
            }
            if (i == 1) {
                i5 = nm.M(12.0f);
            } else {
                i5 = 0;
            }
            int i8 = i4 + i5;
            if (l8fVar.getPaddingTop() != i7 || l8fVar.getPaddingBottom() != i8) {
                boolean canScrollVertically = l8fVar.canScrollVertically(-1);
                if (i == 1) {
                    l8fVar.setPadding(nm.M(9.0f), i7, nm.M(9.0f), i8);
                } else {
                    l8fVar.setPadding(0, i7, 0, i8);
                }
                if (!canScrollVertically) {
                    l8fVar.i3.g1(0, 0);
                }
            }
        }
    }

    public final FrameLayout t0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(nm.M(16.0f), nm.M(14.0f), nm.M(16.0f), nm.M(14.0f));
        int i = yle.c6;
        qw9 d0 = yle.d0(getThemedColor(i), 2, -1);
        wme M = ane.M(i);
        ule resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        ane.j(frameLayout, d0, null, M, resourceProvider);
        ane.X(textView, yle.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(19);
        frameLayout.addView(textView, euh.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230879);
        ane.s(imageView, yle.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, euh.e(-2, -2, 21));
        frameLayout.setOnClickListener(new ko3(runnable, (byte) 13));
        textView.setDuplicateParentStateEnabled(true);
        u0i.b(textView, 0.02f, 1.2f);
        this.W.addView(frameLayout, euh.o(-1, -2));
        return frameLayout;
    }

    public final void t1() {
        View view;
        boolean z;
        int i;
        sqf sqfVar;
        if (this.q0 != null) {
            boolean D0 = D0();
            if (this.y0 != D0 && (sqfVar = this.w0) != null) {
                this.y0 = D0;
                sqfVar.invalidate();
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
            gva gvaVar = this.simpleActionBar;
            if (gvaVar != null) {
                i2 = gvaVar.getHeight();
            }
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + nm.M(2.0f);
                this.q0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + nm.M(2.0f);
                float M = (nm.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.u0;
                i2 = Math.max(i2, Math.round(((1.0f - f) * i2) + (M * f)));
            }
            u0(this.V);
            u0(this.K0);
            u0(this.l0);
            View view3 = this.S0;
            if (view3 != null && view3.getLayoutParams().height != i2) {
                this.S0.getLayoutParams().height = i2;
                this.S0.requestLayout();
            }
        }
    }

    public final void u0(ViewGroup viewGroup) {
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

    public final void u1() {
        quf qufVar = this.r0;
        if (qufVar != null && this.A0 != null && qufVar.x != 0.0f) {
            qufVar.x = 0.0f;
            qufVar.c.setVisibility(8);
            qufVar.invalidate();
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
        xa xaVar;
        f8f f8fVar;
        long max;
        TL_wallet.walletStakingInfo d;
        yvf yvfVar;
        bb5 e = bb5.e(this.currentAccount);
        boolean e1 = e1();
        if (e1 && (yvfVar = this.f0) != null) {
            yvfVar.a(e.d(), c.F(this.currentAccount).C(), e.j());
        }
        if (c.F(this.currentAccount).R() && this.E0 != null && this.e != null) {
            bb5 e2 = bb5.e(this.currentAccount);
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
                jrf jrfVar = this.e;
                jrfVar.getClass();
                gsf gsfVar = new gsf(jrfVar);
                this.G0 = gsfVar;
                SpannableString spannableString = this.c1;
                spannableString.setSpan(gsfVar, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.c1);
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) isf.e(f));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) fj6.M0(2131749175, null));
            mrf mrfVar = this.H0;
            mrf mrfVar2 = mrfVar;
            if (mrfVar == null) {
                ?? characterStyle = new CharacterStyle();
                characterStyle.a = -9577217;
                this.H0 = characterStyle;
                mrfVar2 = characterStyle;
            }
            spannableStringBuilder.setSpan(mrfVar2, length, spannableStringBuilder.length(), 33);
            this.E0.setText(spannableStringBuilder);
            CharSequence s = c.F(this.currentAccount).s(f, false);
            boolean isEmpty = TextUtils.isEmpty(s);
            vo voVar = this.F0;
            if (isEmpty) {
                voVar.setText(T0(1));
            } else {
                voVar.setText(s);
            }
            n1(this.I0);
            jrf jrfVar2 = this.e;
            if (max > 0 && (d = e2.d()) != null && d.hasMonthlyProfit()) {
                j = Math.max(0L, d.monthly_profit);
            }
            jrfVar2.k(max, j);
        }
        x1();
        if (e1 != this.g0 && (xaVar = this.a) != null && (f8fVar = xaVar.j3) != null) {
            f8fVar.O(true);
        }
    }

    public final void w1() {
        bb5 e;
        TL_wallet.walletStakingInfo d;
        CharSequence V;
        eqf eqfVar = this.h0;
        nm.r(eqfVar);
        if (this.e0 != null && (d = (e = bb5.e(this.currentAccount)).d()) != null && d.pending_ton > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((char) 65532);
            to2 to2Var = new to2(2131231969, 0);
            to2Var.d = false;
            spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) c.u(d.pending_ton, false));
            spannableStringBuilder.setSpan(new bt4(yle.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
            int o = e.o();
            TextView textView = this.e0;
            if (o > 0) {
                V = fj6.V(null, null, 2131742341, spannableStringBuilder, bb5.c(o));
            } else {
                V = fj6.V(null, null, 2131742340, spannableStringBuilder);
            }
            textView.setText(V);
            if (o > 0) {
                nm.i3(eqfVar, 1000L);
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
        grf grfVar = this.W;
        FrameLayout frameLayout = this.X;
        Boolean bool = F.i;
        if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(F.j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        grfVar.j(frameLayout, z2, z);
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
                oa5 oa5Var = (oa5) obj;
                if (!oa5Var.e) {
                    long j2 = oa5Var.c;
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
            this.a0.setText(y0(2131742469, j));
        }
        this.W.j(this.Z, z3, z);
        long j3 = h7b.v(this.currentAccount, true).m().amount;
        if (j3 > 500000000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            this.c0.setText(y0(2131742507, j3));
        }
        this.W.j(this.b0, z4, z);
        TL_wallet.walletStakingInfo d = bb5.e(this.currentAccount).d();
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
        to2 to2Var = new to2(2131231969, 0);
        to2Var.d = false;
        spannableStringBuilder.setSpan(to2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(j, false));
        spannableStringBuilder.setSpan(new bt4(yle.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return fj6.V(null, null, i, spannableStringBuilder);
    }

    public final l8f z0() {
        View currentView;
        if (B0()) {
            os1 os1Var = this.A0;
            if (os1Var == null) {
                currentView = null;
            } else {
                currentView = os1Var.getCurrentView();
            }
            if (currentView instanceof l8f) {
                return (l8f) currentView;
            }
        }
        return null;
    }
}
