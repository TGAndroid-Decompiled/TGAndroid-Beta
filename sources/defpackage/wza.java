package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.telegram.messenger.time.FastDateFormat;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public class wza extends zy0 implements jr7 {
    public TL_stars.TL_starGiftUnique A2;
    public boolean B2;
    public boolean C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public iza G2;
    public boolean H2;
    public iya I2;
    public final int[] J2;
    public zx0 K2;
    public int L2;
    public String M2;
    public gi9 N2;
    public final long O1;
    public zn2 O2;
    public final jya P1;
    public boolean P2;
    public final fya Q1;
    public zxa Q2;
    public final sl4 R1;
    public Float R2;
    public final View S1;
    public yya S2;
    public b05 T1;
    public ValueAnimator T2;
    public b05 U1;
    public zn2 U2;
    public final hya V1;
    public boolean V2;
    public final sza W1;
    public TL_wallet.nftItem W2;
    public final gya X1;
    public lvc X2;
    public final t96 Y1;
    public mvc Y2;
    public final kob Z1;
    public TL_wallet.walletTransaction Z2;
    public final t96 a2;
    public final LinearLayout a3;
    public final o51 b2;
    public final TextView b3;
    public final FrameLayout c2;
    public final TextView c3;
    public final t96 d2;
    public View d3;
    public final FrameLayout e2;
    public iy8 e3;
    public final View f2;
    public boolean f3;
    public final FrameLayout g2;
    public Boolean g3;
    public uza h2;
    public boolean h3;
    public boolean i2;
    public ArrayList i3;
    public final gya j2;
    public ArrayList j3;
    public final ac[] k2;
    public ArrayList k3;
    public final View l2;
    public boolean l3;
    public final LinearLayout m2;
    public TLRPC.PaymentForm m3;
    public final qh2 n2;
    public final zn2[] n3;
    public final TextView o2;
    public final hwa o3;
    public final LinearLayout p2;
    public int p3;
    public final qh2 q2;
    public Boolean q3;
    public boolean r2;
    public boolean r3;
    public final gya s2;
    public lj5 s3;
    public final TextView t2;
    public View t3;
    public final gya u2;
    public boolean v2;
    public TL_stars.SavedStarGift w2;
    public a2b x2;
    public a87 y2;
    public String z2;

    public wza(Context context, int i, long j, ysb ysbVar, View view) {
        super(context, null, false, false, ysbVar);
        this.i2 = false;
        this.J2 = new int[2];
        this.L2 = -1;
        this.M2 = "";
        this.S2 = new yya(0, 0);
        this.V2 = true;
        this.n3 = new zn2[1];
        this.o3 = new hwa(this, (byte) 15);
        this.r3 = true;
        this.a = i;
        this.O1 = j;
        this.q1 = Math.max(0.05f, gl.M(82.0f) / (gl.q.y + gl.m));
        this.w = true;
        this.b = new g56((byte) 26, context, this);
        jya jyaVar = new jya(this, context);
        this.P1 = jyaVar;
        fya fyaVar = new fya(this, context);
        this.Q1 = fyaVar;
        fyaVar.setAdapter(new mn0((byte) 7, context, this));
        x2();
        View view2 = new View(context);
        this.S1 = view2;
        int i2 = ctb.h5;
        aub.h(i2, ysbVar, view2);
        FrameLayout.LayoutParams e = uxe.e(-1, 50, 80);
        int i3 = this.s0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(fyaVar, uxe.e(-1, -1, 119));
        I(i2);
        gl.C2(this.j1);
        jyaVar.addView(this.j1, uxe.e(-1, -1, 119));
        if (Build.VERSION.SDK_INT >= 26) {
            this.j1.setDefaultFocusHighlightEnabled(false);
        }
        gya gyaVar = new gya(this, context, (byte) 0);
        this.X1 = gyaVar;
        gyaVar.setOrientation(1);
        gyaVar.setPadding(gl.M(14.0f) + this.s0, gl.M(16.0f), gl.M(14.0f) + this.s0, gl.M(68.0f));
        jyaVar.addView(gyaVar, uxe.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.a3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.b3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        et2.s(textView, 1, 40.0f);
        int i4 = ctb.Fi;
        aub.X(textView, i4, ysbVar);
        linearLayout.addView(textView, uxe.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.c3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        aub.X(textView2, ctb.z6, ysbVar);
        linearLayout.addView(textView2, uxe.t(-1, 20, 1, 0, 3, 0, 0));
        gyaVar.addView(linearLayout, uxe.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        t96 t96Var = new t96(context, ysbVar);
        this.Y1 = t96Var;
        int i5 = ctb.q5;
        aub.X(t96Var, i5, ysbVar);
        t96Var.setTextSize(1, 12.0f);
        t96Var.setGravity(17);
        t96Var.setLineSpacing(gl.M(2.0f), 1.0f);
        aub.G(t96Var, ctb.Xc, ysbVar);
        t96Var.setDisablePaddingsOffsetY(true);
        gyaVar.addView(t96Var, uxe.t(-2, -2, 1, 4, -2, 4, 16));
        t96Var.setVisibility(8);
        kob kobVar = new kob(context, ysbVar);
        this.Z1 = kobVar;
        gyaVar.addView(kobVar, uxe.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        t96 t96Var2 = new t96(context, ysbVar);
        this.a2 = t96Var2;
        aub.X(t96Var2, i5, ysbVar);
        t96Var2.setTextSize(1, 12.0f);
        t96Var2.setGravity(17);
        t96Var2.setLineSpacing(gl.M(2.0f), 1.0f);
        aub.G(t96Var2, i4, ysbVar);
        t96Var2.setDisablePaddingsOffsetY(true);
        t96Var2.setPadding(gl.M(5.0f), 0, gl.M(5.0f), 0);
        gyaVar.addView(t96Var2, uxe.t(-2, -2, 1, 4, 2, 4, 8));
        t96Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.p2 = linearLayout2;
        linearLayout2.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = ctb.i6;
        rf0 Y = ctb.Y(ctb.v0(i6, ysbVar), 21, 21);
        wtb M = aub.M(i6);
        linearLayout2.setBackground(Y);
        aub.j(linearLayout2, Y, null, M, ysbVar);
        qh2 qh2Var = new qh2(24, ysbVar, context);
        this.q2 = qh2Var;
        int i7 = ctb.h7;
        int i8 = ctb.j7;
        int i9 = ctb.k7;
        qh2Var.b(i7, i8, i9);
        qh2Var.setDrawUnchecked(true);
        qh2Var.a(false, false);
        qh2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(qh2Var, uxe.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = ctb.j5;
        aub.X(textView3, i10, ysbVar);
        et2.q(14.0f, 1, 2131750342, textView3, null);
        linearLayout2.addView(textView3, uxe.t(-2, -2, 16, 9, 0, 0, 0));
        gyaVar.addView(linearLayout2, uxe.t(-2, -2, 1, 0, -4, 0, 4));
        f4f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new fwa(this, (byte) 21));
        linearLayout2.setVisibility(8);
        gya gyaVar2 = new gya(this, context, (byte) 1);
        this.j2 = gyaVar2;
        gyaVar2.setOrientation(1);
        gyaVar2.setPadding(gl.M(4.0f) + this.s0, gl.M(24.0f), gl.M(4.0f) + this.s0, gl.M(66.0f));
        jyaVar.addView(gyaVar2, uxe.e(-1, -1, 55));
        this.k2 = r6;
        ac acVar = new ac(ysbVar, context, false);
        acVar.a(2131231828, ve6.M0(2131749803, null), ve6.M0(2131749338, null));
        gyaVar2.addView(r6[0], uxe.o(-1, -2));
        ac acVar2 = new ac(ysbVar, context, false);
        acVar2.a(2131231824, ve6.M0(2131749797, null), ve6.M0(2131749336, null));
        gyaVar2.addView(r6[1], uxe.o(-1, -2));
        ac acVar3 = new ac(ysbVar, context, false);
        ac[] acVarArr = {acVar, acVar2, acVar3};
        acVar3.a(2131231931, ve6.M0(2131749333, null), ve6.M0(2131749334, null));
        gyaVar2.addView(acVarArr[2], uxe.o(-1, -2));
        View view3 = new View(context);
        this.l2 = view3;
        int i11 = ctb.d7;
        aub.h(i11, ysbVar, view3);
        gyaVar2.addView(view3, uxe.n(1.0f / gl.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.m2 = linearLayout3;
        linearLayout3.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(8.0f));
        linearLayout3.setOrientation(0);
        rf0 Y2 = ctb.Y(ctb.v0(i6, ysbVar), 6, 6);
        wtb M2 = aub.M(i6);
        linearLayout3.setBackground(Y2);
        aub.j(linearLayout3, Y2, null, M2, ysbVar);
        qh2 qh2Var2 = new qh2(24, ysbVar, context);
        this.n2 = qh2Var2;
        qh2Var2.b(i7, i8, i9);
        qh2Var2.setDrawUnchecked(true);
        qh2Var2.a(false, false);
        qh2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(qh2Var2, uxe.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.o2 = textView4;
        aub.X(textView4, i10, ysbVar);
        et2.q(14.0f, 1, 2131750350, textView4, null);
        linearLayout3.addView(textView4, uxe.t(-2, -2, 16, 9, 0, 0, 0));
        gyaVar2.addView(linearLayout3, uxe.t(-2, -2, 1, 0, 0, 0, 4));
        f4f.b(linearLayout3, 0.025f, 1.5f);
        gya gyaVar3 = new gya(this, context, (byte) 2);
        this.s2 = gyaVar3;
        gyaVar3.setOrientation(1);
        gyaVar3.setPadding(gl.M(4.0f) + this.s0, gl.M(20.0f), gl.M(4.0f) + this.s0, gl.M(66.0f));
        jyaVar.addView(gyaVar3, uxe.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.t2 = textView5;
        aub.X(textView5, i10, ysbVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(gl.o());
        gyaVar3.addView(textView5, uxe.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        aub.X(textView6, i10, ysbVar);
        textView6.setTextSize(1, 14.0f);
        mm9.p(textView6, 17, null, 2131749772);
        gyaVar3.addView(textView6, uxe.t(-1, -2, 7, 20, 6, 20, 24));
        ac acVar4 = new ac(ysbVar, context, false);
        acVar4.a(2131231828, ve6.M0(2131749778, null), ve6.M0(2131749779, null));
        gyaVar3.addView(r6[0], uxe.o(-1, -2));
        ac acVar5 = new ac(ysbVar, context, false);
        acVar5.a(2131231806, ve6.M0(2131749776, null), ve6.M0(2131749777, null));
        gyaVar3.addView(r6[1], uxe.o(-1, -2));
        ac acVar6 = new ac(ysbVar, context, false);
        ac[] acVarArr2 = {acVar4, acVar5, acVar6};
        acVar6.a(2131231918, ve6.M0(2131749774, null), ve6.M0(2131749775, null));
        gyaVar3.addView(acVarArr2[2], uxe.o(-1, -2));
        gya gyaVar4 = new gya(this, context, (byte) 3);
        this.u2 = gyaVar4;
        gyaVar4.setOrientation(1);
        gyaVar4.setPadding(gl.M(4.0f) + this.s0, gl.M(10.0f), gl.M(4.0f) + this.s0, gl.M(92.0f));
        jyaVar.addView(gyaVar4, uxe.e(-1, -1, 55));
        ac acVar7 = new ac(ysbVar, context, false);
        acVar7.a(2131231828, ve6.M0(2131749723, null), ve6.M0(2131749724, null));
        gyaVar4.addView(r7[0], uxe.o(-1, -2));
        ac acVar8 = new ac(ysbVar, context, false);
        acVar8.a(2131231880, ve6.M0(2131749721, null), ve6.M0(2131749722, null));
        gyaVar4.addView(r7[1], uxe.o(-1, -2));
        ac acVar9 = new ac(ysbVar, context, false);
        ac[] acVarArr3 = {acVar7, acVar8, acVar9};
        acVar9.a(2131231802, ve6.M0(2131749719, null), ve6.M0(2131749720, null));
        gyaVar4.addView(acVarArr3[2], uxe.o(-1, -2));
        gyaVar.setAlpha(1.0f);
        gyaVar2.setAlpha(0.0f);
        gyaVar3.setAlpha(0.0f);
        gyaVar4.setAlpha(0.0f);
        sza szaVar = new sza(context, ysbVar, new hwa(this, (byte) 16), new fwa(this, (byte) 22), new fwa(this, (byte) 23), new fwa(this, (byte) 24), new fwa(this, (byte) 25), new fwa(this, (byte) 26), new fwa(this, (byte) 27), new fwa(this, (byte) 28));
        this.W1 = szaVar;
        szaVar.N.c.setOnClickListener(new fwa(this, (byte) 19));
        int i12 = this.s0;
        szaVar.setPadding(i12, 0, i12, 0);
        jyaVar.addView(szaVar, uxe.e(-1, -2, 55));
        yr yrVar = this.i1;
        this.F1 = true;
        yrVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c2 = frameLayout;
        aub.h(i2, ysbVar, frameLayout);
        View view4 = new View(context);
        this.f2 = view4;
        aub.h(i11, ysbVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, uxe.a(-1.0f, 1.0f / gl.p, 55));
        o51 i13 = nsb.i(24, ysbVar, context, true);
        this.b2 = i13;
        i13.i(ve6.M0(2131747550, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = uxe.d(-1, 48.0f, 119, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = gl.M(14.0f) + this.s0;
        d.rightMargin = gl.M(14.0f) + this.s0;
        frameLayout.addView(i13, d);
        jyaVar.addView(frameLayout, uxe.e(-1, 72, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        aub.h(i2, ysbVar, frameLayout2);
        t96 t96Var3 = new t96(context, null);
        this.d2 = t96Var3;
        t96Var3.setTextSize(1, 12.0f);
        aub.X(t96Var3, i4, ysbVar);
        aub.G(t96Var3, i4, ysbVar);
        t96Var3.setGravity(17);
        frameLayout2.addView(t96Var3, uxe.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        jyaVar.addView(frameLayout2, uxe.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.j1.setOnScrollListener(new vt7(this, (byte) 27));
        linearLayout3.setOnClickListener(new fwa(this, (byte) 20));
        sl4 sl4Var = new sl4(context);
        this.R1 = sl4Var;
        jyaVar.addView(sl4Var, uxe.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.g2 = frameLayout3;
        frameLayout3.setPadding(gl.M(6.0f) + this.s0, 0, gl.M(6.0f) + this.s0, 0);
        jyaVar.addView(frameLayout3, uxe.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        gl.C2(this.k1);
        jyaVar.addView(this.k1, uxe.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        hya hyaVar = new hya(context);
        this.V1 = hyaVar;
        jyaVar.addView(hyaVar, uxe.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        gl.l2(new km9(hyaVar, (byte) 8), 12.0f, 12, arrayList);
    }

    public static boolean A1(int i, long j) {
        if (j >= 0) {
            if (bgc.h(i).e() == j) {
                return true;
            }
            return false;
        }
        return ae2.w(5, fg7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean B1(int i, long j) {
        if (j >= 0) {
            if (bgc.h(i).e() != j) {
                return false;
            }
            return true;
        }
        TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
        if (M0 == null || !M0.creator) {
            return false;
        }
        return true;
    }

    public static boolean D1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        TLRPC.Peer peer = tL_starGiftUnique.owner_id;
        if (peer == null) {
            peer = tL_starGiftUnique.host_id;
        }
        long n = bh3.n(peer);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i2 == 0) {
            return false;
        }
        if (i2 > 0) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) || ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id != tL_starGiftUnique.id) {
                    return false;
                }
                return true;
            }
        } else {
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow T0(kob kobVar, String str, String str2, ysb ysbVar) {
        String str3;
        if (!WalletEngine2.isValidAddress(str2)) {
            return kobVar.g(str, str2, null, null);
        }
        float M = gl.M(14.0f);
        TextView cyaVar = new cya(kobVar.getContext(), M);
        cyaVar.setTypeface(gl.o1("fonts/rmono.ttf"));
        int i = 0;
        cyaVar.setTextSize(0, M);
        cyaVar.setLineSpacing(gl.M(2.0f), 1.0f);
        aub.X(cyaVar, ctb.G6, ysbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i2 = 0;
        while (i < str2.length()) {
            int i3 = i2 / 4;
            int i4 = i2 % 4;
            if (i2 > 0) {
                if (i4 == 0) {
                    str3 = "\n";
                } else {
                    str3 = " ";
                }
                spannableStringBuilder.append((CharSequence) str3);
            }
            int length = spannableStringBuilder.length();
            int i5 = i + 4;
            spannableStringBuilder.append((CharSequence) str2, i, Math.min(str2.length(), i5));
            if (((i3 + i4) & 1) == 1) {
                spannableStringBuilder.setSpan(new hq4(ctb.y6, ysbVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        cyaVar.setText(spannableStringBuilder);
        return kobVar.d(cyaVar, str);
    }

    public static void U0(kob kobVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = ve6.M0(2131750340, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = ve6.M0(2131750333, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = ve6.M0(2131750341, null);
        } else {
            return;
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        kobVar.f(str, starGiftAttribute.name, u1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void b2(e eVar) {
        e S = LaunchActivity.S();
        if (S == 0) {
            return;
        }
        ?? obj = new Object();
        obj.a = true;
        S.showAsSheet(eVar, obj);
    }

    public static SpannableStringBuilder e2(String str) {
        int i;
        int i2;
        int indexOf = str.indexOf("**");
        int indexOf2 = str.indexOf("**", indexOf + 1);
        String replace = str.replace("**", "");
        if (indexOf >= 0 && indexOf2 >= 0 && (i2 = indexOf2 - indexOf) > 2) {
            i = i2 - 2;
        } else {
            indexOf = -1;
            i = 0;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(replace);
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new ga2((byte) 1), indexOf, i + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new zn2(2131231185, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new zn2(2131231169, 0), 0, spannableString2.length(), 33);
        gl.J2(spannableStringBuilder, spannableString, "👌");
        gl.J2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean h1(TL_stars.SavedStarGift savedStarGift, TL_stars.SavedStarGift savedStarGift2) {
        if (savedStarGift != savedStarGift2) {
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
                TL_stars.StarGift starGift2 = savedStarGift2.gift;
                if (starGift != starGift2) {
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (starGift2 instanceof TL_stars.TL_starGiftUnique)) {
                        if (starGift.id == starGift2.id) {
                            return true;
                        }
                        return false;
                    } else if ((starGift instanceof TL_stars.TL_starGift) && (starGift2 instanceof TL_stars.TL_starGift) && starGift.id == starGift2.id && savedStarGift.date == savedStarGift2.date) {
                        return true;
                    } else {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean i1(TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique2) {
        if (tL_starGiftUnique != tL_starGiftUnique2) {
            if (tL_starGiftUnique != null) {
                if (tL_starGiftUnique.id == tL_starGiftUnique2.id || TextUtils.equals(tL_starGiftUnique.slug, tL_starGiftUnique2.slug)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static String j1(int i) {
        FastDateFormat r0;
        Date date = new Date(i * 1000);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        ve6 D0 = ve6.D0();
        if (calendar.get(1) == calendar2.get(1)) {
            r0 = D0.p0();
        } else {
            r0 = D0.r0();
        }
        return ve6.a0(null, null, 2131742333, r0.format(date), D0.o0().format(date));
    }

    public static String o1(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return sw6.m(tL_starGiftUnique.num, ',', sb);
        } else if ((starGift instanceof TL_stars.TL_starGift) && !TextUtils.isEmpty(starGift.title)) {
            return starGift.title;
        } else {
            return ve6.M0(2131750143, null);
        }
    }

    public static String u1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return ve6.M0(2131749400, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return ve6.M0(2131749401, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return ve6.M0(2131749403, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return ve6.M0(2131749402, null);
        } else if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity) {
            int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
            if (i <= 0) {
                return "<0.1%";
            }
            return bc.I0(i);
        } else {
            return "";
        }
    }

    public static boolean y1(int i, TL_stars.StarGift starGift) {
        if (px7.n(starGift)) {
            fr frVar = fg7.s1(i).l4;
            if (!frVar.v0.f) {
                return true;
            }
            if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
                return false;
            }
            return !frVar.s.f;
        }
        return false;
    }

    @Override
    public final boolean A() {
        if (this.S2.c(4)) {
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        zx0 zx0Var = new zx0(this, (byte) 10);
        this.K2 = zx0Var;
        return zx0Var;
    }

    @Override
    public final boolean C() {
        if (this.S2.c(4) && this.W1.N.i0) {
            return false;
        }
        return this.c0;
    }

    public final boolean C1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (yo8.A(tL_starGiftUnique) && px7.n(tL_starGiftUnique)) {
            if (!tL_starGiftUnique.my_sale && this.W2 == null) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || bh3.n(peer) != bgc.h(this.a).e()) {
                    if (!TextUtils.isEmpty(tL_starGiftUnique.owner_address) && c.b(tL_starGiftUnique.owner_address, c.D(this.a).y())) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final int D0() {
        return gl.M(12.0f);
    }

    @Override
    public final boolean E(MotionEvent motionEvent) {
        if (this.S2.c(4)) {
            boolean z = this.W1.N.i0;
        }
        return false;
    }

    @Override
    public final CharSequence E0() {
        return this.M2;
    }

    public final void E1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.A2 = tL_starGiftUnique;
        j2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void F1(hd hdVar, a87 a87Var) {
        hdVar.dismiss();
        this.D2 = true;
        g2(a87Var, null);
        super.show();
    }

    public final void G1(hd hdVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            hdVar.dismiss();
            this.F2 = true;
            i2(savedStarGift, null);
            super.show();
            return;
        }
        hdVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            h31 Q = p31.b0(S).Q(2131624012, 36, ve6.M0(2131748298, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void H1() {
        oj ojVar;
        TL_stars.TL_starGiftUnique v1 = v1();
        o51 o51Var = this.b2;
        if (!o51Var.R && v1 != null && !y1(this.a, v1) && !C1(v1)) {
            boolean n = px7.n(v1);
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
            long j = this.O1;
            if (n) {
                if (tL_starGiftUnique == null || !this.B2 || j == 0) {
                    j = bgc.h(this.a).e();
                }
                long j2 = j;
                if (this.A2 != null && this.B2 && j2 != bgc.h(this.a).e()) {
                    wy4 wy4Var = new wy4(getContext(), this.H0, v1, j2);
                    wy4Var.A1 = new xn1(this, wy4Var, v1, j2, (byte) 9);
                    wy4Var.show();
                    return;
                }
                Y0(v1, j2, null, true, null);
                return;
            }
            if (tL_starGiftUnique == null || !this.B2 || j == 0) {
                j = bgc.h(this.a).e();
            }
            long j3 = j;
            if (v1.resale_ton_only) {
                ojVar = oj.b;
            } else {
                ojVar = oj.a;
            }
            oj ojVar2 = ojVar;
            if (this.A2 != null && this.B2 && j3 != bgc.h(this.a).e()) {
                wy4 wy4Var2 = new wy4(getContext(), this.H0, v1, j3);
                wy4Var2.A1 = new cp1(this, wy4Var2, v1, j3, ojVar2, (byte) 3);
                wy4Var2.show();
                return;
            }
            o51Var.setLoading(true);
            i2b.u(this.a, ojVar2).E(v1, j3, null, true, new nwa(this, null, ojVar2, v1, j3, null, true));
        }
    }

    public final void I1() {
        zxa zxaVar = this.Q2;
        if (zxaVar != null && !zxaVar.I) {
            zxaVar.dismiss();
        }
        String q1 = q1();
        zxa zxaVar2 = new zxa(this, getContext(), q1, q1, this.H0);
        this.Q2 = zxaVar2;
        zxaVar2.j2 = new wm8(this, (byte) 17);
        zxaVar2.show();
    }

    public final void J1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wza.J1():void");
    }

    public final void K1(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        int M2;
        int i5;
        int i6;
        int i7;
        if (getContext() == null) {
            return;
        }
        if (tL_error == null) {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.s0();
            }
            p31.c0("NULL_ERROR");
        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new qxa(this, twoStepVerificationActivity, z, (byte) 1), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.s0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                px7.t(getContext(), this.a, this.H0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str != null && str.startsWith("FLOOD_WAIT")) {
                nsb.y(null, 2131750639, p31.Y(), null);
            } else {
                p31.e0(tL_error);
            }
        } else {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.s0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            String M0 = ve6.M0(2131749838, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(gl.M(24.0f), gl.M(2.0f), gl.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(getContext());
            int i8 = ctb.j5;
            aub.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (ve6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(gl.T2(ve6.M0(2131749842, null)));
            linearLayout.addView(textView, uxe.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, uxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231630);
            if (ve6.a0) {
                i2 = gl.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = gl.M(9.0f);
            if (ve6.a0) {
                M = 0;
            } else {
                M = gl.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            aub.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(getContext());
            aub.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (ve6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(gl.T2(ve6.M0(2131749841, null)));
            if (ve6.a0) {
                linearLayout2.addView(textView2, uxe.o(-1, -2));
                linearLayout2.addView(imageView, uxe.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, uxe.o(-2, -2));
                linearLayout2.addView(textView2, uxe.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, uxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageResource(2131231630);
            if (ve6.a0) {
                i4 = gl.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = gl.M(9.0f);
            if (ve6.a0) {
                M2 = 0;
            } else {
                M2 = gl.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            aub.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(getContext());
            aub.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (ve6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(gl.T2(ve6.M0(2131749840, null)));
            if (ve6.a0) {
                linearLayout3.addView(textView3, uxe.o(-1, -2));
                i6 = 5;
                linearLayout3.addView(imageView2, uxe.r(-2, -2, 5));
            } else {
                i6 = 5;
                linearLayout3.addView(imageView2, uxe.o(-2, -2));
                linearLayout3.addView(textView3, uxe.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(ve6.M0(2131749837, null), new vka(this));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
            } else {
                TextView textView4 = new TextView(getContext());
                aub.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (ve6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                mm9.p(textView4, i7 | 48, null, 2131749839);
                linearLayout.addView(textView4, uxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(ve6.M0(2131747550, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(hdVar);
            } else {
                alertDialog$Builder.o();
            }
        }
    }

    public final void L1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        if (px7.y(v1)) {
            if (c1()) {
                Q1();
                return;
            } else {
                px7.t(getContext(), this.a, this.H0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(v1.fixed_sale));
                return;
            }
        }
        l4b.i1(getContext(), this.a, v1, new uxa(this, v1, (byte) 2), this.H0);
    }

    public final void M1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wza.M1():void");
    }

    public final void N1() {
        if (bgc.h(this.a).p() && (D1(this.a, v1()) || this.P2)) {
            v2(false);
            return;
        }
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        TLRPC.Peer peer = v1.owner_id;
        if (peer == null) {
            peer = v1.host_id;
        }
        long n = bh3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(v1.title);
        sb.append(" #");
        this.t2.setText(ve6.a0(null, null, 2131749771, sw6.m(v1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131749773, null));
        if (!bgc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            zn2 zn2Var = this.O2;
            if (zn2Var == null) {
                zn2Var = new zn2(2131232251, 0);
                this.O2 = zn2Var;
            }
            spannableStringBuilder.setSpan(zn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        o51 o51Var = this.b2;
        o51Var.i(spannableStringBuilder, true, true);
        o51Var.g(null, true);
        o51Var.setOnClickListener(new fwa(this, (byte) 8));
        this.W1.setWearPreview(fg7.s1(this.a).b2(n));
        u2(2, true, null);
    }

    public final void O1(boolean z) {
        int i;
        a87 a87Var = this.y2;
        int i2 = 0;
        if (a87Var != null) {
            TLRPC.Message message = a87Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
                }
            }
            i = 0;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                i = savedStarGift.can_craft_at;
            }
            i = 0;
        }
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder.a.S = ve6.M0(2131749715, null);
            alertDialog$Builder.a.U = ve6.a0(null, null, 2131749716, ve6.x(i, true));
            m00.u(null, 2131747550, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(v1.gift_address) && !fg7.s1(this.a).l4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder2.a.S = ve6.M0(2131749730, null);
            alertDialog$Builder2.a.U = ve6.M0(2131749731, null);
            m00.u(null, 2131747550, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.W1.N.a(this.a, v1.gift_id, v1.getDocument(), v1.title);
            if (a1()) {
                vya vyaVar = this.W1.N;
                TL_stars.TL_starGiftUnique v12 = v1();
                if (v12 == null) {
                    vyaVar.getClass();
                } else {
                    while (true) {
                        tya[] tyaVarArr = vyaVar.n;
                        if (i2 >= tyaVarArr.length) {
                            break;
                        }
                        tya tyaVar = tyaVarArr[i2];
                        TL_stars.StarGift starGift = tyaVar.h;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            tyaVar.a(v12, true);
                            break;
                        }
                        i2++;
                    }
                    vyaVar.d(true);
                }
            }
        }
        this.W1.N.setOnCraft(new mwa(this, (byte) 1));
        if (this.N2 == null) {
            gi9 gi9Var = new gi9(this.a, v1.gift_id);
            this.N2 = gi9Var;
            gi9Var.a();
        }
        this.W1.N.setOnAddGift(new uxa(this, v1, (byte) 1));
        this.W1.N.setOnClose(new sxa(this, (byte) 1));
        u2(4, true, null);
    }

    @Override
    public final boolean P0() {
        return false;
    }

    public final void P1(long j) {
        if (j > 0 && ogc.c(fg7.s1(this.a).Y1(j))) {
            j().Q(2131624012, 36, gl.T2(ve6.a0(null, null, 2131743389, bh3.s(j)))).k(false);
        } else {
            new n05(getContext(), this.a, j, null, new kwa(this, (byte) 0)).show();
        }
    }

    public final void Q1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && v1.fixed_sale) {
            if (!c1()) {
                return;
            }
            wx7 wx7Var = new wx7(this.a, this.H0, new qwa(this, r5, v1, (byte) 1), getContext());
            wx7[] wx7VarArr = {wx7Var};
            oj ojVar = oj.b;
            long j = v1.getResellAmount(ojVar).b;
            wx7Var.q1 = true;
            wx7Var.r1 = j;
            wx7Var.n1.setText(ve6.M0(2131750215, null));
            if (j > 0) {
                String b = nj.j(j, ojVar).b();
                EditTextBoldCursor editTextBoldCursor = wx7Var.j1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                wx7Var.s1 = true;
                editTextBoldCursor.setText(b);
                wx7Var.s1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            wx7Var.y0(wx7Var.o1);
            wx7VarArr[0].show();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = ve6.M0(2131750215, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131749604, null);
        alertDialog$Builder.j(ve6.M0(2131750385, null), new wwa(this, (byte) 0));
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    public final void R1() {
        boolean z;
        int i;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (!c1()) {
            return;
        }
        wx7[] wx7VarArr = {new wx7(this.a, this.H0, new qwa(this, wx7VarArr, v1, (byte) 0), getContext())};
        fr frVar = fg7.s1(this.a).l4;
        wx7 wx7Var = wx7VarArr[0];
        if (v1 != null && v1.onchain_sale) {
            z = v1.fixed_sale;
        } else {
            z = frVar.t.f;
        }
        wx7Var.t1 = z;
        if (!wx7Var.q1) {
            TextView textView = wx7Var.n1;
            if (z) {
                i = 2131749482;
            } else {
                i = 2131749469;
            }
            textView.setText(ve6.M0(i, null));
        }
        wx7Var.y0(wx7Var.o1);
        wx7VarArr[0].show();
    }

    public final void S1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (c1()) {
            Context context = getContext();
            int i = this.a;
            ysb ysbVar = this.H0;
            o51 o51Var = this.b2;
            Objects.requireNonNull(o51Var);
            vl7 vl7Var = new vl7(o51Var, (byte) 7);
            p31 j = j();
            hwa hwaVar = new hwa(this, (byte) 7);
            HashMap hashMap = px7.a;
            if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
                TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
                cancelstargiftonchainsale.slug = v1.slug;
                px7.q(context, i, cancelstargiftonchainsale, Boolean.valueOf(v1.fixed_sale), ysbVar, vl7Var, j, new z75(v1, context, i, ysbVar, px7.i(v1), hwaVar));
            }
        }
    }

    public final void T1(long j) {
        lj5 lj5Var = this.s3;
        if (lj5Var != null) {
            lj5Var.f(true);
            this.s3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S != null && !ogc.C(j)) {
            Bundle bundle = new Bundle();
            if (j > 0) {
                bundle.putLong("user_id", j);
                if (j == bgc.h(this.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putBoolean("open_gifts", true);
            S.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    public final void U1(boolean z, x01 x01Var, Runnable runnable) {
        byte b;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        if (z) {
            b = 3;
        } else {
            b = 2;
        }
        ah ahVar = new ah(this, twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.a0 = b;
        twoStepVerificationActivity.c0 = ahVar;
        twoStepVerificationActivity.b0 = n1();
        twoStepVerificationActivity.w0(new os9(this, runnable, x01Var, twoStepVerificationActivity));
    }

    public final void V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        boolean z;
        iza izaVar;
        wza wzaVar;
        TL_stars.StarGiftAttribute starGiftAttribute2;
        du8 du8Var;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = ve6.M0(2131750340, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = ve6.M0(2131750333, null);
            z = true;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            M0 = ve6.M0(2131750341, null);
            z = false;
        } else {
            return;
        }
        if (!this.H2 && ((izaVar = this.G2) == null || !izaVar.o)) {
            boolean[] zArr = new boolean[1];
            k51[] k51VarArr = new k51[1];
            Integer[] numArr = new Integer[1];
            String u1 = u1(starGiftAttribute.rarity, numArr);
            if (starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                wzaVar = this;
                starGiftAttribute2 = starGiftAttribute;
                du8Var = new du8(wzaVar, zArr, starGiftAttribute2, k51VarArr, (byte) 26);
            } else {
                wzaVar = this;
                starGiftAttribute2 = starGiftAttribute;
                du8Var = null;
            }
            k51VarArr[0] = (k51) ((hob) wzaVar.Z1.f(M0, starGiftAttribute2.name, u1, du8Var, numArr[0]).getChildAt(1)).getChildAt(0);
            return;
        }
        nza nzaVar = new nza(getContext(), this.H0, new mwa(this, (byte) 0));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        kob kobVar = this.Z1;
        tableRow.addView(new job(kobVar, M0), layoutParams);
        tableRow.addView(new hob(kobVar, nzaVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        kobVar.addView(tableRow);
        iza izaVar2 = this.G2;
        if (izaVar2 != null) {
            if (!z) {
                izaVar2.d = nzaVar;
            }
            if (z) {
                izaVar2.c = nzaVar;
            }
            if (z) {
                izaVar2.b = nzaVar;
            }
        }
    }

    public final void V1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wza.V1():void");
    }

    public final void W0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        int i4;
        int i5;
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        ysb ysbVar = this.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        aub.s(imageView, i3, ysbVar, mode);
        if (i2 < 15) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        if (i2 < 15) {
            i5 = 1;
        } else {
            i5 = 0;
        }
        linearLayout.addView(imageView, uxe.t(i2, i2, 16, i4, 0, i5, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i6 = ctb.r5;
        aub.X(textView, i6, this.H0);
        textView.setText(str);
        linearLayout.addView(textView, uxe.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131232258);
            aub.s(imageView2, i6, this.H0, mode);
            linearLayout.addView(imageView2, uxe.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void W1(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, shc shcVar) {
        String str;
        TLRPC.User user;
        String a0;
        SpannableStringBuilder T2;
        CharSequence M0;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(j));
            str = ogc.l(X1);
            user = X1;
        } else {
            TLRPC.Chat M02 = fg7.s1(i2).M0(Long.valueOf(-j));
            if (M02 == null) {
                str = "";
                user = M02;
            } else {
                str = M02.title;
                user = M02;
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(new xya(getContext(), v1, user), uxe.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        aub.X(textView, ctb.j5, this.H0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            T2 = spannableStringBuilder;
        } else {
            if (j2 > 0) {
                a0 = ve6.K("Gift2TransferPriceText", (int) j2, ',', n1(), bh3.s(j));
            } else {
                a0 = ve6.a0(null, null, 2131749851, n1(), str);
            }
            T2 = gl.T2(a0);
        }
        textView.setText(T2);
        linearLayout.addView(textView, uxe.t(-1, -2, 48, 24, 4, 24, 4));
        kob kobVar = new kob(getContext(), this.H0);
        U0(kobVar, i2b.i(v1.attributes, TL_stars.starGiftAttributeModel.class));
        U0(kobVar, i2b.i(v1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        U0(kobVar, i2b.i(v1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(v1.slug) && (v1.flags & 256) != 0) {
            ni0.h();
            kobVar.g(ve6.M0(2131749354, null), m00.i("~", ni0.f(v1.value_currency, ni0.h().g(v1.value_currency), v1.value_amount, true)), null, null);
        }
        linearLayout.addView(kobVar, uxe.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        alertDialog$Builder.n(linearLayout);
        if (j2 > 0) {
            M0 = l4b.S0(ve6.a0(null, null, 2131749858, Integer.valueOf((int) j2)));
        } else {
            M0 = ve6.M0(2131749859, null);
        }
        alertDialog$Builder.j(M0, new g72(shcVar, (byte) 2));
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.Y0 = z;
        hdVar.show();
    }

    public final void X0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            i2b.v(this.a, false).M(l1());
            dismiss();
            return;
        }
        TLRPC.Update update = updates.update;
        if (update instanceof TL_update.TL_updateNewMessage) {
            message = ((TL_update.TL_updateNewMessage) update).message;
        } else {
            if (updates.updates != null) {
                for (int i = 0; i < updates.updates.size(); i++) {
                    TLRPC.Update update2 = updates.updates.get(i);
                    if (update2 instanceof TL_update.TL_updateNewMessage) {
                        message = ((TL_update.TL_updateNewMessage) update2).message;
                        break;
                    }
                }
            }
            message = null;
        }
        if (message != null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null && (!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) ? !(!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) ? !(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftSlug) || (starGift = savedStarGift.gift) == null || !TextUtils.equals(starGift.slug, ((TL_stars.TL_inputSavedStarGiftSlug) inputSavedStarGift).slug) : savedStarGift.saved_id != ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id) : savedStarGift.msg_id == ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id)) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    this.H2 = true;
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.SavedStarGift savedStarGift2 = this.w2;
                    savedStarGift2.gift = tL_messageActionStarGiftUnique.gift;
                    savedStarGift2.msg_id = message.id;
                    savedStarGift2.flags = (savedStarGift2.flags | 8) & (-2049);
                    savedStarGift2.saved_id = 0L;
                    savedStarGift2.unsaved = !tL_messageActionStarGiftUnique.saved;
                    savedStarGift2.refunded = tL_messageActionStarGiftUnique.refunded;
                    savedStarGift2.can_upgrade = false;
                    savedStarGift2.can_resell_at = tL_messageActionStarGiftUnique.can_resell_at;
                    savedStarGift2.can_transfer_at = tL_messageActionStarGiftUnique.can_transfer_at;
                    savedStarGift2.can_export_at = tL_messageActionStarGiftUnique.can_export_at;
                    i2(savedStarGift2, this.x2);
                    this.i3 = null;
                    this.H2 = false;
                    a2b a2bVar = this.x2;
                    if (a2bVar != null) {
                        a2bVar.d();
                    } else {
                        i2b.v(this.a, false).M(this.O1);
                    }
                    gl.d3(runnable);
                    return;
                }
            }
            if (this.x2 == null) {
                i2b.v(this.a, false).M(l1());
            }
            this.H2 = true;
            this.w2 = null;
            this.v2 = false;
            a87 a87Var = new a87(this.a, message, false, false);
            a87Var.K5();
            g2(a87Var, this.x2);
            this.i3 = null;
            this.H2 = false;
            gl.d3(runnable);
            return;
        }
        i2b.v(this.a, false).M(l1());
        dismiss();
    }

    public final void X1(long j, shc shcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.w2;
        if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            j2 = savedStarGift.transfer_stars;
        } else {
            a87 a87Var = this.y2;
            if (a87Var != null && (message = a87Var.k) != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    if (tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique) {
                        j2 = tL_messageActionStarGiftUnique.transfer_stars;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        W1(j, j2, null, true, shcVar);
    }

    public final void Y0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, wy4 wy4Var) {
        p31 j2;
        a2b a2bVar = this.x2;
        if (wy4Var != null) {
            px0 px0Var = wy4Var.c;
            gl.u1(px0Var.findFocus());
            j2 = new p31(px0Var, this.H0);
        } else {
            j2 = j();
        }
        px7.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.H0, new twa(this, wy4Var, (byte) 0), j2, new uwa(this, wy4Var, (byte) 0), new vwa(a2bVar, tL_starGiftUnique, (byte) 0));
    }

    public final void Y1() {
        TL_stars.InputSavedStarGift p1;
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        boolean z5;
        int i;
        lj5 lj5Var = this.s3;
        if (lj5Var != null) {
            lj5Var.f(true);
            this.s3 = null;
        }
        if (this.T2 == null && (p1 = p1()) != null) {
            a87 a87Var = this.y2;
            long j4 = this.O1;
            if (a87Var != null) {
                TLRPC.MessageAction messageAction = a87Var.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                    j2 = tL_messageActionStarGift.gift.id;
                    j3 = tL_messageActionStarGift.upgrade_stars;
                    z = tL_messageActionStarGift.name_hidden;
                    TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGift.message;
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    j = 0;
                    z3 = tL_messageActionStarGift.peer instanceof TLRPC.TL_peerChannel;
                    str = tL_messageActionStarGift.prepaid_upgrade_hash;
                    if (tL_messageActionStarGift.prepaid_upgrade) {
                        if (bh3.n(tL_messageActionStarGift.from_id) != this.y2.Z0()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = tL_messageActionStarGift.upgrade_separate;
                    }
                } else {
                    return;
                }
            } else {
                j = 0;
                TL_stars.SavedStarGift savedStarGift = this.w2;
                if (savedStarGift != null) {
                    TL_stars.StarGift starGift = savedStarGift.gift;
                    j2 = starGift.id;
                    j3 = savedStarGift.upgrade_stars;
                    if ((starGift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden) {
                        z = true;
                    } else {
                        z = false;
                    }
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = savedStarGift.message;
                    if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j4 < 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    TL_stars.SavedStarGift savedStarGift2 = this.w2;
                    str = savedStarGift2.prepaid_upgrade_hash;
                    z4 = savedStarGift2.upgrade_separate;
                } else {
                    return;
                }
            }
            TextView textView = this.o2;
            if (z) {
                if (z3) {
                    i = 2131750351;
                } else {
                    i = 2131750352;
                }
                textView.setText(ve6.M0(i, null));
            } else if (z2) {
                textView.setText(ve6.M0(2131750349, null));
            } else {
                textView.setText(ve6.M0(2131750350, null));
            }
            if (!z && j3 > j && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            qh2 qh2Var = this.n2;
            qh2Var.a(z5, false);
            if (this.i3 != null) {
                if (j3 > j || this.m3 != null) {
                    Z1();
                    return;
                }
            } else {
                i2b.v(this.a, false).H(j2, new kwa(this, (byte) 2));
            }
            if (j3 <= j && this.m3 == null) {
                this.l3 = true;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = fg7.s1(this.a).j1(j4);
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = qh2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = p1;
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                JSONObject u = ix0.u(this.H0, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new xxa(this, (byte) 0));
            }
        }
    }

    public final boolean Z0() {
        int i;
        boolean z;
        boolean z2;
        TLRPC.Peer peer;
        if (p1() == null) {
            return false;
        }
        a87 a87Var = this.y2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (a87Var != null) {
            TLRPC.MessageAction messageAction = a87Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.peer != null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean O3 = a87Var.O3();
                if (a87.B0(this.y2.k) == bgc.h(this.a).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int g = ((int) fg7.s1(this.a).l4.E3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.y2.k.date);
                if (((z || (O3 && !z2)) && ((peer = tL_messageActionStarGift.peer) == null || !B1(this.a, bh3.n(peer)))) || tL_messageActionStarGift.converted || tL_messageActionStarGift.convert_stars <= 0 || g <= 0) {
                    return false;
                }
                return true;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                int g2 = ((int) fg7.s1(this.a).l4.E3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                int i2 = this.a;
                long j = this.O1;
                if (B1(i2, j)) {
                    int i3 = this.w2.flags;
                    if (j < 0) {
                        i = 2048;
                    } else {
                        i = 8;
                    }
                    if ((i & i3) != 0 && (i3 & 16) != 0 && (i3 & 2) != 0 && g2 > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void Z1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wza.Z1():void");
    }

    public final boolean a1() {
        int i;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null || v1.crafted || px7.n(v1) || !B1(this.a, bh3.n(v1.owner_id))) {
            return false;
        }
        a87 a87Var = this.y2;
        if (a87Var != null) {
            TLRPC.Message message = a87Var.k;
            if (message == null) {
                return false;
            }
            TLRPC.MessageAction messageAction = message.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return false;
            }
            i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                i = savedStarGift.can_craft_at;
            }
            return false;
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        if (i <= 0 || currentTime < i) {
            return false;
        }
        return true;
    }

    public final void a2() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (!r2() && z2() != null && v1 != null && !TextUtils.isEmpty(v1.slug)) {
            ?? obj = new Object();
            obj.a = ve6.M0(2131749852, null);
            obj.b = true;
            obj.e = new yv9(this, r1, (byte) 10);
            Context context = getContext();
            int i = this.a;
            qz4 qz4Var = new qz4(context, i, false, ak0.a(i).b(), null, obj, this.H0);
            qz4[] qz4VarArr = {qz4Var};
            qz4Var.show();
        }
    }

    public final boolean b1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wza.b1():boolean");
    }

    public final boolean c1() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
            if (this.W2 != null || C1(v1) || z1(v1) || (px7.y(v1) && A1(this.a, bh3.n(v1.owner_id)))) {
                fr frVar = fg7.s1(this.a).l4;
                if (frVar.v0.f) {
                    if (frVar.s.f || frVar.t.f || C1(v1)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final SpannableStringBuilder c2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = bh3.q(fg7.s1(this.a).b2(bh3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return gl.O2(ve6.a0(null, null, 2131749993, m00.i("@", q)), -1, 0, new rwa(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    public final void d1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = ve6.M0(2131750217, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131750218, null);
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
            alertDialog$Builder.j(ve6.M0(2131747524, null), new txa(this, v1, (byte) 1));
        }
        yo8.y(null, 2131752562, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder d2(TL_stars.StarGift starGift) {
        if (starGift != null && !(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return c2(starGift.released_by);
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.H3;
        sza szaVar = this.W1;
        boolean z = true;
        if (i == i3) {
            if (this.x2 == ((z1b) objArr[1])) {
                vya vyaVar = szaVar.N;
                if (vyaVar == null || !vyaVar.i0) {
                    x2();
                }
            }
        } else if (i == nr7.c4) {
            szaVar.setInWallet((this.Z2 == null && this.W2 == null && s2(v1())) ? false : false);
        }
    }

    @Override
    public final void dismiss() {
        if (this.S2.c(4) && this.W1.N.i0) {
            return;
        }
        gi9 gi9Var = this.N2;
        if (gi9Var != null) {
            gi9Var.b();
            this.N2 = null;
        }
        iza izaVar = this.G2;
        if (izaVar != null) {
            izaVar.a();
        }
        super.dismiss();
    }

    public final void e1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, x01 x01Var, qz4 qz4Var) {
        boolean z;
        TL_wallet.nftItem z2 = z2();
        TL_stars.TL_starGiftUnique v1 = v1();
        if (z2 != null && v1 != null && !TextUtils.isEmpty(v1.slug)) {
            if (this.W2 != null) {
                z = true;
            } else {
                z = false;
            }
            String n1 = n1();
            x01Var.d();
            exa exaVar = new exa(this, j2, x01Var, j, v1, z2, qz4Var, z, n1);
            if (stargiftdepositpayload != null) {
                exaVar.a(stargiftdepositpayload);
                return;
            }
            TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
            depositstargift.peer = fg7.s1(this.a).j1(j);
            depositstargift.slug = v1.slug;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new hc((byte) 0), new zu0(this, x01Var, qz4Var, exaVar, (byte) 16));
        }
    }

    public final void f1(long j, shc shcVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                j2 = savedStarGift.transfer_stars;
                n = this.O1;
            } else {
                a87 a87Var = this.y2;
                if (a87Var != null && (message = a87Var.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                        n = bh3.n(tL_messageActionStarGiftUnique.gift.owner_id);
                        j2 = tL_messageActionStarGiftUnique.transfer_stars;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            long j3 = n;
            if (j2 <= 0) {
                TL_stars.transferStarGift transferstargift = new TL_stars.transferStarGift();
                transferstargift.stargift = p1;
                transferstargift.to_id = fg7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new ts6(this, shcVar, j, j3, (byte) 2));
                return;
            }
            i2b v = i2b.v(this.a, false);
            if (!v.e) {
                v.o(new p59(this, v, j, shcVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = p1;
            tL_inputInvoiceStarGiftTransfer.to_id = fg7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = ix0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new ad5(this, tL_inputInvoiceStarGiftTransfer, j, j3, shcVar));
        }
    }

    public final void g1() {
        TL_stars.InputSavedStarGift p1;
        long j;
        o51 o51Var = this.b2;
        if (!o51Var.R && (p1 = p1()) != null) {
            a87 a87Var = this.y2;
            String str = null;
            long j2 = 0;
            if (a87Var != null) {
                TLRPC.MessageAction messageAction = a87Var.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                    j = tL_messageActionStarGift.upgrade_stars;
                    if (j <= 0) {
                        str = tL_messageActionStarGift.prepaid_upgrade_hash;
                    }
                } else {
                    return;
                }
            } else {
                TL_stars.SavedStarGift savedStarGift = this.w2;
                if (savedStarGift != null) {
                    j = savedStarGift.upgrade_stars;
                    if (j <= 0) {
                        str = savedStarGift.prepaid_upgrade_hash;
                    }
                } else {
                    return;
                }
            }
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0 || this.m3 != null) {
                o51Var.setLoading(true);
                int i2 = 0;
                qh2 qh2Var = this.n2;
                if (i > 0) {
                    TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                    upgradestargift.keep_original_details = qh2Var.a.q;
                    upgradestargift.stargift = p1;
                    ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new fxa(this, p1, (byte) 0));
                    return;
                }
                i2b v = i2b.v(this.a, false);
                if (!v.e) {
                    v.o(new bca(this, v, (byte) 18));
                    return;
                }
                TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                tL_payments_sendStarsForm.form_id = this.m3.form_id;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                    tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                    tL_inputInvoiceStarGiftPrepaidUpgrade.peer = fg7.s1(this.a).j1(this.O1);
                    tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                } else {
                    TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                    tL_inputInvoiceStarGiftUpgrade.keep_original_details = qh2Var.a.q;
                    tL_inputInvoiceStarGiftUpgrade.stargift = p1;
                    tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                }
                ArrayList<TLRPC.TL_labeledPrice> arrayList = this.m3.invoice.prices;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i2);
                    i2++;
                    j2 += tL_labeledPrice.amount;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new rt0(this, str, p1, j2, (byte) 5));
            }
        }
    }

    public final void g2(defpackage.a87 r58, defpackage.a2b r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wza.g2(a87, a2b):void");
    }

    public final void h2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, a2b a2bVar) {
        boolean z;
        boolean z2;
        float f;
        iza izaVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.z2 = str;
        this.A2 = tL_starGiftUnique;
        this.x2 = a2bVar;
        if (this.Z2 == null && tL_starGiftUnique.resell_amount != null && !A1(this.a, bh3.n(tL_starGiftUnique.owner_id)) && !y1(this.a, tL_starGiftUnique) && !C1(tL_starGiftUnique)) {
            z = true;
        } else {
            z = false;
        }
        this.B2 = z;
        if (!this.H2 && (izaVar = this.G2) != null && izaVar.o && (tL_starGiftUnique2 = izaVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            izaVar.a();
            this.G2 = null;
            sza szaVar = this.W1;
            szaVar.b.setAlpha(1.0f);
            szaVar.c.setAlpha(0.0f);
        }
        this.V1.b(this.a, this.w2);
        j2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        if (tL_starGiftUnique.host_id != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        TL_wallet.walletTransaction wallettransaction = this.Z2;
        t96 t96Var = this.Y1;
        if (wallettransaction == null && z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            f = 0.66f;
            t96Var.setText(gl.F2(gl.O2(ve6.M0(2131750132, null), -1, 0, new rwa(this, str3, (byte) 0), null), true, gl.M(2.6666667f), gl.M(0.66f)));
            t96Var.setVisibility(0);
            aub.X(t96Var, ctb.q5, this.H0);
        } else {
            f = 0.66f;
            t96Var.setVisibility(8);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.Z2;
        t96 t96Var2 = this.a2;
        if (wallettransaction2 == null && !z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            t96Var2.setText(gl.F2(gl.O2(ve6.M0(2131750132, null), -1, 0, new rwa(this, str3, (byte) 1), null), true, gl.M(2.6666667f), gl.M(f)));
            t96Var2.setVisibility(0);
        } else {
            t96Var2.setVisibility(8);
        }
        y2();
        if (this.B2) {
            k2(tL_starGiftUnique);
            this.b2.setOnClickListener(new fwa(this, (byte) 12));
        }
        if (this.V2) {
            u2(0, false, null);
            this.i1.m0(1);
            this.V2 = false;
        }
        x2();
    }

    public final void i2(org.telegram.tgnet.tl.TL_stars.SavedStarGift r35, defpackage.a2b r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wza.i2(org.telegram.tgnet.tl.TL_stars$SavedStarGift, a2b):void");
    }

    @Override
    public p31 j() {
        return new p31(this.g2, this.H0);
    }

    public final void j2(org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r43, boolean r44, org.telegram.tgnet.TLObject r45, org.telegram.tgnet.TLRPC.TL_textWithEntities r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wza.j2(org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, boolean, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_textWithEntities):void");
    }

    @Override
    public final void k0() {
        lj5 lj5Var = this.s3;
        if (lj5Var != null) {
            lj5Var.f(true);
            this.s3 = null;
        }
    }

    public final int k1() {
        if (this.S2.d(1)) {
            return this.j2.getMeasuredHeight();
        }
        if (this.S2.d(2)) {
            return this.s2.getMeasuredHeight();
        }
        if (this.S2.d(3)) {
            return this.u2.getMeasuredHeight();
        }
        if (this.S2.d(4)) {
            return 0;
        }
        return this.X1.getMeasuredHeight();
    }

    public final void k2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        nj resellAmount = tL_starGiftUnique.getResellAmount(oj.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        SpannableStringBuilder spannableStringBuilder = null;
        o51 o51Var = this.b2;
        if (z) {
            o51Var.i(l4b.s1(l4b.U0(ve6.a0(null, null, 2131745865, tL_starGiftUnique.getResellAmount(oj.b).d()), true), true), !this.V2, true);
            if (!px7.n(tL_starGiftUnique)) {
                spannableStringBuilder = l4b.S0(ve6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            }
            o51Var.g(spannableStringBuilder, !this.V2);
            return;
        }
        o51Var.i(l4b.S0(ve6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.V2, true);
        o51Var.g(null, !this.V2);
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            I(ctb.h5);
            sza szaVar = this.W1;
            if (szaVar != null) {
                szaVar.l();
            }
            zn2 zn2Var = this.U2;
            if (zn2Var != null) {
                Drawable drawable = zn2Var.c;
                if (drawable instanceof tza) {
                    ((tza) drawable).d.setColor(ctb.v0(ctb.Fi, this.H0));
                    o51 o51Var = this.b2;
                    if (o51Var != null) {
                        o51Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final long l1() {
        TLRPC.Peer peer;
        a87 a87Var = this.y2;
        if (a87Var != null) {
            TLRPC.Message message = a87Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
                    if (peer2 != null) {
                        return bh3.n(peer2);
                    }
                    if (a87Var.O3()) {
                        return a87.B0(this.y2.k);
                    }
                    return bgc.h(this.a).e();
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && (peer = starGift.owner_id) != null) {
                        return bh3.n(peer);
                    }
                    TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
                    if (peer3 != null) {
                        return bh3.n(peer3);
                    }
                    return 0L;
                } else {
                    return 0L;
                }
            }
            return 0L;
        }
        TL_stars.SavedStarGift savedStarGift = this.w2;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift2 = savedStarGift.gift;
            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                return bh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id);
            }
            return this.O1;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
        if (tL_starGiftUnique != null) {
            return bh3.n(tL_starGiftUnique.owner_id);
        }
        return 0L;
    }

    public final void l2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = bgc.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= 4096;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.W1.setWalletDisplayed(z);
        y2();
    }

    public final TL_stars.StarGift m1() {
        a87 a87Var = this.y2;
        if (a87Var != null) {
            TLRPC.Message message = a87Var.k;
            if (message == null) {
                return null;
            }
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                return ((TLRPC.TL_messageActionStarGift) messageAction).gift;
            }
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                return ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                return savedStarGift.gift;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
            if (tL_starGiftUnique != null) {
                return tL_starGiftUnique;
            }
        }
        return null;
    }

    public final void m2(boolean z) {
        int i;
        Object obj;
        b05 b05Var;
        b05 b05Var2;
        b05 b05Var3;
        int r1 = r1();
        if (r1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + r1;
            int i3 = this.L2;
            if (i3 >= 0 && (!z ? i3 < r1 : i3 > r1)) {
                i2 = i3;
            }
            a2b a2bVar = this.x2;
            if (a2bVar != null && i2 >= 0 && i2 < a2bVar.e()) {
                obj = this.x2.get(i2);
            } else {
                obj = null;
            }
            if (obj != null) {
                if (z) {
                    b05Var = this.U1;
                } else {
                    b05Var = this.T1;
                }
                if (b05Var != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (z) {
                            b05Var3 = this.U1;
                        } else {
                            b05Var3 = this.T1;
                        }
                        if (h1(b05Var3.w2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (z) {
                            b05Var2 = this.U1;
                        } else {
                            b05Var2 = this.T1;
                        }
                        if (i1(b05Var2.A2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                b05 b05Var4 = new b05(this, getContext(), this.a, this.O1, this.H0, this.P1.getRootView());
                if (obj instanceof TL_stars.SavedStarGift) {
                    b05Var4.i2((TL_stars.SavedStarGift) obj, this.x2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    b05Var4.h2(tL_starGiftUnique.slug, tL_starGiftUnique, this.x2);
                }
                gl.C2(b05Var4.b);
                if (z) {
                    this.U1 = b05Var4;
                } else {
                    this.T1 = b05Var4;
                }
            }
        }
    }

    public final String n1() {
        TL_stars.StarGift m1 = m1();
        if (m1 instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) m1;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            return sw6.m(tL_starGiftUnique.num, ',', sb);
        }
        return "";
    }

    public final void n2() {
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        TLRPC.Peer peer = v1.owner_id;
        if (peer == null) {
            peer = v1.host_id;
        }
        long n = bh3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(v1.title);
        sb.append(" #");
        this.t2.setText(ve6.a0(null, null, 2131749771, sw6.m(v1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131749773, null));
        if (n == bgc.h(this.a).e() && !bgc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            zn2 zn2Var = this.O2;
            if (zn2Var == null) {
                zn2Var = new zn2(2131232251, 0);
                this.O2 = zn2Var;
            }
            spannableStringBuilder.setSpan(zn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        o51 o51Var = this.b2;
        o51Var.i(spannableStringBuilder, true, true);
        o51Var.g(null, true);
        o51Var.setOnClickListener(new fwa(this, (byte) 9));
        this.W1.setWearPreview(fg7.s1(this.a).b2(n));
        u2(2, false, null);
        this.r2 = true;
    }

    public final void o2(CharSequence charSequence) {
        TL_stars.TL_starGiftUnique v1 = v1();
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 != null && v1 != null) {
            TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
            tL_inputInvoiceStarGiftDropOriginalDetails.stargift = p1;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
            JSONObject u = ix0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new mu0(this, charSequence, v1, tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 20));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.f(this.a).b(this, nr7.H3);
        nr7.f(this.a).b(this, nr7.c4);
    }

    @Override
    public final void onBackPressed() {
        sza szaVar;
        vya vyaVar;
        if (this.S2.c(4) && (szaVar = this.W1) != null && (vyaVar = szaVar.N) != null) {
            if (vyaVar.i0) {
                return;
            }
            if (vyaVar.j0) {
                super.onBackPressed();
                return;
            }
        }
        if (!this.r2 && this.S2.b > 0 && !this.b2.R && !this.h3) {
            a87 a87Var = this.y2;
            if (a87Var != null) {
                g2(a87Var, null);
            } else {
                TL_stars.SavedStarGift savedStarGift = this.w2;
                if (savedStarGift != null) {
                    i2(savedStarGift, this.x2);
                } else {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
                    if (tL_starGiftUnique != null) {
                        h2(this.z2, tL_starGiftUnique, this.x2);
                    }
                }
            }
            u2(0, true, null);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.a).n(this, nr7.H3);
        nr7.f(this.a).n(this, nr7.c4);
    }

    public final TL_stars.InputSavedStarGift p1() {
        TLRPC.Message message;
        long B0;
        TLRPC.Message message2;
        long B02;
        TLRPC.Message message3;
        long j = this.O1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = fg7.s1(this.a).j1(j);
            a87 a87Var = this.y2;
            if (a87Var != null && (message3 = a87Var.k) != null) {
                TLRPC.MessageAction messageAction = message3.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                    if ((tL_messageActionStarGift.flags & 4096) == 0) {
                        return null;
                    }
                    tL_inputSavedStarGiftChat.saved_id = tL_messageActionStarGift.saved_id;
                    return tL_inputSavedStarGiftChat;
                } else if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return null;
                } else {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    if ((tL_messageActionStarGiftUnique.flags & 128) == 0) {
                        return null;
                    }
                    tL_inputSavedStarGiftChat.saved_id = tL_messageActionStarGiftUnique.saved_id;
                    return tL_inputSavedStarGiftChat;
                }
            }
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                if ((savedStarGift.flags & 2048) == 0) {
                    return null;
                }
                tL_inputSavedStarGiftChat.saved_id = savedStarGift.saved_id;
                return tL_inputSavedStarGiftChat;
            } else if (this.A2 != null && !TextUtils.isEmpty(this.z2)) {
                TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                tL_inputSavedStarGiftSlug.slug = this.z2;
                return tL_inputSavedStarGiftSlug;
            } else {
                return tL_inputSavedStarGiftChat;
            }
        }
        a87 a87Var2 = this.y2;
        if (a87Var2 != null && (message2 = a87Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & 4096) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                fg7 s1 = fg7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                if (peer != null) {
                    B02 = bh3.n(peer);
                } else {
                    B02 = a87.B0(this.y2.k);
                }
                tL_inputSavedStarGiftChat2.peer = s1.j1(B02);
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (a87Var2 != null && (message = a87Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                fg7 s12 = fg7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                if (peer2 != null) {
                    B0 = bh3.n(peer2);
                } else {
                    B0 = a87.B0(this.y2.k);
                }
                tL_inputSavedStarGiftChat3.peer = s12.j1(B0);
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        a87 a87Var3 = this.y2;
        if (a87Var3 != null) {
            TLRPC.Message message4 = a87Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = a87Var3.e1();
            return tL_inputSavedStarGiftUser;
        }
        TL_stars.SavedStarGift savedStarGift2 = this.w2;
        if (savedStarGift2 != null) {
            tL_inputSavedStarGiftUser.msg_id = savedStarGift2.msg_id;
            return tL_inputSavedStarGiftUser;
        } else if (this.A2 != null && !TextUtils.isEmpty(this.z2)) {
            TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug2 = new TL_stars.TL_inputSavedStarGiftSlug();
            tL_inputSavedStarGiftSlug2.slug = this.z2;
            return tL_inputSavedStarGiftSlug2;
        } else {
            return tL_inputSavedStarGiftUser;
        }
    }

    public final void p2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        l51 l51Var;
        float primaryHorizontal;
        int i;
        lj5 lj5Var = this.s3;
        if ((lj5Var == null || !lj5Var.W || this.t3 != view) && view != null) {
            if (z) {
                if (view instanceof dra) {
                    dra draVar = (dra) view;
                    primaryHorizontal = (draVar.getRightDrawableWidth() / 2.0f) + draVar.getRightDrawableX();
                } else {
                    return;
                }
            } else {
                if (view instanceof TextView) {
                    layout = ((TextView) view).getLayout();
                } else if (view instanceof dra) {
                    layout = ((dra) view).getLayout();
                } else {
                    return;
                }
                if (layout != null) {
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        l51[] l51VarArr = (l51[]) spanned.getSpans(0, spanned.length(), l51.class);
                        if (l51VarArr != null && l51VarArr.length > 0) {
                            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(l51VarArr[l51VarArr.length - 1])) + view.getPaddingLeft() + (l51Var.a() / 2.0f);
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            int[] iArr = new int[2];
            view.getLocationOnScreen(r5);
            jya jyaVar = this.P1;
            jyaVar.getLocationOnScreen(iArr);
            int[] iArr2 = {iArr2[0] - iArr[0], iArr2[1] - iArr[1]};
            lj5 lj5Var2 = this.s3;
            if (lj5Var2 != null) {
                lj5Var2.f(true);
                this.s3 = null;
            }
            lj5 lj5Var3 = new lj5(getContext(), 3);
            lj5Var3.q(!z);
            lj5Var3.u(charSequence);
            lj5Var3.p(0.0f, (iArr2[0] + primaryHorizontal) - (gl.M(16.0f) + this.s0));
            float M = (iArr2[1] - gl.M(100.0f)) - (view.getHeight() / 2.0f);
            if (z) {
                i = 18;
            } else {
                i = 0;
            }
            lj5Var3.setTranslationY(M + gl.M(i + 4.33f));
            lj5Var3.d = 3000L;
            lj5Var3.setPadding(gl.M(16.0f) + this.s0, 0, gl.M(16.0f) + this.s0, 0);
            lj5Var3.r0 = new tg(lj5Var3, (byte) 8);
            lj5Var3.w();
            jyaVar.addView(lj5Var3, uxe.c(100.0f, -1));
            this.s3 = lj5Var3;
            this.t3 = view;
        }
    }

    public final String q1() {
        TL_stars.StarGift m1 = m1();
        if ((m1 instanceof TL_stars.TL_starGiftUnique) && m1.slug != null) {
            return fg7.s1(this.a).N2 + "/nft/" + m1.slug;
        }
        return null;
    }

    public final void q2(int i, Context context, boolean z) {
        int i2;
        int i3;
        LinearLayout i4 = mm9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = gl.M(64.0f);
        int i5 = ctb.Fi;
        ShapeDrawable K = ctb.K(M, ctb.v0(i5, this.H0));
        wtb M2 = aub.M(i5);
        ysb ysbVar = this.H0;
        frameLayout.setBackground(K);
        aub.j(frameLayout, K, M2, null, ysbVar);
        i4.addView(frameLayout, uxe.t(64, 64, 49, 0, 6, 0, 0));
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624289, 42, 42, null);
        frameLayout.addView((View) imageView, uxe.r(64, 64, 17));
        imageView.d();
        TextView b = u5f.b(context, 20.0f, ctb.G6, true, null);
        b.setGravity(17);
        if (z) {
            i2 = 2131749943;
        } else {
            i2 = 2131749849;
        }
        b.setText(ve6.M0(i2, null));
        i4.addView(b, uxe.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = u5f.b(context, 14.0f, ctb.F6, false, null);
        b2.setGravity(17);
        if (z) {
            i3 = 2131749944;
        } else {
            i3 = 2131749850;
        }
        b2.setText(ve6.a0(null, null, i3, ve6.c0(Math.max(10, i))));
        i4.addView(b2, uxe.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, context);
        alertDialog$Builder.n(i4);
        alertDialog$Builder.j(ve6.M0(2131747550, null), null);
        alertDialog$Builder.o();
    }

    public final int r1() {
        int indexOf;
        a2b a2bVar = this.x2;
        if (a2bVar != null) {
            TL_stars.SavedStarGift savedStarGift = this.w2;
            if (savedStarGift != null) {
                indexOf = a2bVar.indexOf(savedStarGift);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.A2;
                if (tL_starGiftUnique != null) {
                    indexOf = a2bVar.indexOf(tL_starGiftUnique);
                } else {
                    return -1;
                }
            }
            if (indexOf >= 0) {
                return indexOf;
            }
            TL_stars.StarGift m1 = m1();
            for (int i = 0; i < this.x2.e(); i++) {
                Object obj = this.x2.get(i);
                if (obj instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift2 = this.w2;
                    if (savedStarGift2 != null) {
                        if (h1(savedStarGift2, (TL_stars.SavedStarGift) obj)) {
                            return i;
                        }
                    }
                    if (m1 != null) {
                        TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) obj).gift;
                        if (m1 != starGift) {
                            if ((m1 instanceof TL_stars.TL_starGiftUnique) && (starGift instanceof TL_stars.TL_starGiftUnique) && m1.id == starGift.id) {
                            }
                        }
                        return i;
                    }
                    continue;
                } else {
                    if ((obj instanceof TL_stars.TL_starGiftUnique) && i1(this.A2, (TL_stars.TL_starGiftUnique) obj)) {
                        return i;
                    }
                }
            }
            return -1;
        }
        return -1;
    }

    public final boolean r2() {
        if (!px7.n(v1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = ve6.M0(2131749856, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131749468, null);
        if (c1()) {
            alertDialog$Builder.j(ve6.M0(2131750385, null), new wwa(this, (byte) 2));
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.j(ve6.M0(2131747550, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    public final TL_stars.SavedStarGift s1(boolean z) {
        int i;
        Object obj;
        int r1 = r1();
        if (r1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + r1;
            int i3 = this.L2;
            if (i3 >= 0 && (!z ? i3 < r1 : i3 > r1)) {
                i2 = i3;
            }
            a2b a2bVar = this.x2;
            if (a2bVar != null && i2 >= 0 && i2 < a2bVar.e()) {
                obj = this.x2.get(i2);
            } else {
                obj = null;
            }
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final boolean s2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (yo8.A(tL_starGiftUnique) && !TextUtils.isEmpty(tL_starGiftUnique.gift_address) && !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && !px7.n(tL_starGiftUnique)) {
            c D = c.D(this.a);
            if (c.b(tL_starGiftUnique.owner_address, D.y()) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void show() {
        a87 a87Var;
        TLRPC.Message message;
        String str;
        if (fg7.s1(this.a).x2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.W2;
        if (nftitem != null && (str = this.z2) != null && this.A2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new cs8(this, nftitem, str, (byte) 17));
        }
        if (this.z2 != null && this.A2 == null) {
            hd hdVar = new hd(3, null, getContext());
            hdVar.q(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.z2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new bp7(this, hdVar, (byte) 28));
        } else if (this.w2 == null && (a87Var = this.y2) != null && (message = a87Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        hd hdVar2 = new hd(3, null, getContext());
                        hdVar2.q(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new cs8(this, tL_messageActionStarGift, hdVar2, (byte) 15));
                        return;
                    } else if (p1() != null) {
                        hd hdVar3 = new hd(3, null, getContext());
                        hdVar3.q(500L);
                        i2b.v(this.a, false).J(p1(), new yv9(this, hdVar3, (byte) 8));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    @Override
    public final void t0(int i) {
        super.t0(i);
        gl.p3(this, 0, false, null);
    }

    public final TL_stars.TL_starGiftUnique t1(boolean z) {
        int i;
        Object obj;
        int r1 = r1();
        if (r1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + r1;
            int i3 = this.L2;
            if (i3 >= 0 && (!z ? i3 < r1 : i3 > r1)) {
                i2 = i3;
            }
            a2b a2bVar = this.x2;
            if (a2bVar != null && i2 >= 0 && i2 < a2bVar.e()) {
                obj = this.x2.get(i2);
            } else {
                obj = null;
            }
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final void t2(boolean z, hd hdVar, x01 x01Var, Runnable runnable) {
        x01Var.d();
        bgc h = bgc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            U1(z, x01Var, runnable);
        } else {
            x1(tmppassword2.tmp_password, null, z, new q75(this, z, x01Var, runnable, hdVar));
        }
    }

    public final void u2(int r13, boolean r14, defpackage.a88 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wza.u2(int, boolean, a88):void");
    }

    public final TL_stars.TL_starGiftUnique v1() {
        TL_stars.StarGift m1 = m1();
        if (m1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) m1;
        }
        return null;
    }

    public final void v2(boolean z) {
        boolean z2;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique v1 = v1();
        if (v1 == null) {
            return;
        }
        fg7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean D1 = D1(this.a, v1());
        boolean z3 = !D1;
        boolean D12 = D1(this.a, v1());
        o51 o51Var = this.b2;
        if (D12) {
            fg7.s1(this.a).u5(l1(), new TLRPC.TL_emojiStatusEmpty(), null);
            z2 = z3;
        } else {
            z2 = z3;
            long l1 = l1();
            if (l1 >= 0) {
                if (!bgc.h(this.a).p()) {
                    h31 P = j().P(2131624213, gl.O2(ve6.M0(2131750376, null), -1, 2, new hwa(this, (byte) 6), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                fg7 s1 = fg7.s1(this.a);
                o51Var.setLoading(true);
                fg7.s1(this.a).G0().a(l1, new s9c(this, s1, l1, (byte) 8));
                return;
            }
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = v1.id;
            fg7.s1(this.a).u5(l1(), tL_inputEmojiStatusCollectible, v1);
        }
        rt rtVar = this.W1.J[1];
        if (!D1) {
            i = 2131231107;
            i2 = 2131750375;
        } else {
            i = 2131231108;
            i2 = 2131750378;
        }
        rtVar.e(i, ve6.M0(i2, null), true);
        if (this.r2) {
            dismiss();
            return;
        }
        a88 a88Var = new a88((byte) 18, this, z2);
        if (this.S2.c(0)) {
            a88Var.run();
        } else {
            u2(0, true, a88Var);
        }
        o51Var.i(ve6.M0(2131747550, null), !this.V2, true);
        o51Var.g(null, !this.V2);
        o51Var.setOnClickListener(new fwa(this, (byte) 13));
    }

    public final boolean w1(boolean z) {
        if (s1(z) == null && t1(z) == null) {
            return false;
        }
        return true;
    }

    public final void w2() {
        FrameLayout frameLayout = this.e2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.g2;
        FrameLayout frameLayout3 = this.c2;
        if (visibility == 0) {
            frameLayout3.setTranslationY(this.S2.a(1) * (-frameLayout.getMeasuredHeight()));
            frameLayout.setTranslationY((1.0f - this.S2.a(1)) * frameLayout.getMeasuredHeight());
            frameLayout2.setTranslationY(this.S2.a(1) * (-frameLayout.getMeasuredHeight()));
            return;
        }
        frameLayout3.setTranslationY(0.0f);
        frameLayout.setTranslationY(0.0f);
        frameLayout2.setTranslationY(0.0f);
    }

    public final void x1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, q75 q75Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift p1 = p1();
        if (p1 == null) {
            if (q75Var != null) {
                q75Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            TL_stars.withdrawStarGift withdrawstargift = new TL_stars.withdrawStarGift();
            withdrawstargift.keep_on_profile = this.r3;
            withdrawstargift.stargift = p1;
            withdrawstargift.tmp_password = bArr;
            getstargiftwithdrawalurl = withdrawstargift;
        } else {
            TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl2 = new TL_stars.getStarGiftWithdrawalUrl();
            getstargiftwithdrawalurl2.stargift = p1;
            getstargiftwithdrawalurl2.tmp_password = bArr;
            getstargiftwithdrawalurl = getstargiftwithdrawalurl2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new gj1(this, q75Var, twoStepVerificationActivity, z));
    }

    public final void x2() {
        boolean w1 = w1(false);
        fya fyaVar = this.Q1;
        fyaVar.setPosition(w1 ? 1 : 0);
        fyaVar.D(false);
        if (this.x2 != null && !w1(true) && this.x2.e() < this.x2.c()) {
            this.x2.a();
        }
    }

    public final void y2() {
        TL_stars.TL_starGiftUnique v1 = v1();
        TL_wallet.nftItem nftitem = this.W2;
        LinearLayout linearLayout = this.p2;
        if (nftitem != null && v1 != null) {
            this.Y1.setVisibility(8);
            this.a2.setVisibility(8);
            boolean z = false;
            linearLayout.setVisibility(0);
            if (v1.host_id != null) {
                z = true;
            }
            this.q2.a(z, linearLayout.isAttachedToWindow());
            return;
        }
        linearLayout.setVisibility(8);
    }

    public final boolean z1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c D = c.D(this.a);
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                if (peer == null || bh3.n(peer) != bgc.h(this.a).e()) {
                    return false;
                }
                return true;
            } else if (c.b(tL_starGiftUnique.owner_address, y) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final TL_wallet.nftItem z2() {
        TL_wallet.nftItem nftitem = this.W2;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique v1 = v1();
        if (s2(v1)) {
            c D = c.D(this.a);
            if (v1 != null && !TextUtils.isEmpty(v1.gift_address)) {
                ArrayList arrayList = D.B().b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) obj;
                    if (c.b(nftitem2.address, v1.gift_address)) {
                        return nftitem2;
                    }
                }
                TL_wallet.nftItem nftitem3 = new TL_wallet.nftItem();
                nftitem3.address = v1.gift_address;
                nftitem3.owner_address = D.y();
                nftitem3.index = "";
                nftitem3.name = v1.title + " #" + v1.num;
                nftitem3.gift = v1;
                return nftitem3;
            }
            return null;
        }
        return null;
    }
}
