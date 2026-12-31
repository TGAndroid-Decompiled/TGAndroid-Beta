package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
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
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import j$.util.Objects;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.telegram.messenger.time.FastDateFormat;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public class zxa extends sz0 implements ss7 {
    public static final int[] E3 = {0, 2000, 3000, 5000, 10000, 15000};
    public final kwa A2;
    public Boolean A3;
    public boolean B2;
    public boolean B3;
    public etc C2;
    public wj5 C3;
    public d0b D2;
    public View D3;
    public z77 E2;
    public String F2;
    public nxc G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public boolean K2;
    public boolean L2;
    public lxa M2;
    public boolean N2;
    public mwa O2;
    public boolean P2;
    public sg9 Q2;
    public final long R1;
    public final int[] R2;
    public final nwa S1;
    public xc S2;
    public final tr1 T1;
    public int T2;
    public final zl4 U1;
    public String U2;
    public final View V1;
    public final HashSet V2;
    public r15 W1;
    public final HashSet W2;
    public r15 X1;
    public sh9 X2;
    public final lwa Y1;
    public fn2 Y2;
    public final vxa Z1;
    public boolean Z2;
    public final kwa a2;
    public v a3;
    public final aa6 b2;
    public Float b3;
    public final mqe c2;
    public cxa c3;
    public final aa6 d2;
    public ValueAnimator d3;
    public final k61 e2;
    public fn2 e3;
    public final k61 f2;
    public boolean f3;
    public boolean g2;
    public wud g3;
    public i15 h2;
    public qqf h3;
    public final FrameLayout i2;
    public k49 i3;
    public final aa6 j2;
    public TL_wallet.walletTransaction j3;
    public final FrameLayout k2;
    public final LinearLayout k3;
    public final View l2;
    public final TextView l3;
    public final FrameLayout m2;
    public final TextView m3;
    public xxa n2;
    public View n3;
    public boolean o2;
    public sy8 o3;
    public final kwa p2;
    public boolean p3;
    public final ec[] q2;
    public Boolean q3;
    public final View r2;
    public boolean r3;
    public final LinearLayout s2;
    public ArrayList s3;
    public final xg2 t2;
    public ArrayList t3;
    public final TextView u2;
    public ArrayList u3;
    public final LinearLayout v2;
    public boolean v3;
    public final xg2 w2;
    public hqd w3;
    public boolean x2;
    public final fn2[] x3;
    public final kwa y2;
    public final rua y3;
    public final TextView z2;
    public int z3;

    public zxa(Context context, int i, long j, wue wueVar, View view) {
        super(context, (e) null, false, false, wueVar);
        this.o2 = false;
        this.R2 = new int[2];
        this.T2 = -1;
        this.U2 = "";
        this.V2 = new HashSet();
        this.W2 = new HashSet();
        this.c3 = new cxa(0, 0);
        this.f3 = true;
        this.x3 = new fn2[1];
        this.y3 = new rua(this, (byte) 13);
        this.B3 = true;
        this.a = i;
        this.R1 = j;
        this.t1 = Math.max(0.05f, pm.M(82.0f) / (pm.q.y + pm.m));
        this.w = true;
        this.b = new kna((byte) 1, context, this);
        nwa nwaVar = new nwa(this, context);
        this.S1 = nwaVar;
        tr1 tr1Var = new tr1((byte) 9, context, this);
        this.T1 = tr1Var;
        tr1Var.setAdapter(new to0((byte) 8, context, this));
        H2();
        View view2 = new View(context);
        this.V1 = view2;
        int i2 = ave.b5;
        bwe.h(i2, wueVar, view2);
        FrameLayout.LayoutParams e = g2i.e(-1, 50, 80);
        int i3 = this.v0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(tr1Var, g2i.e(-1, -1, 119));
        F(i2);
        pm.F2(this.m1);
        nwaVar.addView(this.m1, g2i.e(-1, -1, 119));
        if (Build.VERSION.SDK_INT >= 26) {
            this.m1.setDefaultFocusHighlightEnabled(false);
        }
        kwa kwaVar = new kwa(this, context, (byte) 0);
        this.a2 = kwaVar;
        kwaVar.setOrientation(1);
        kwaVar.setPadding(pm.M(14.0f) + this.v0, pm.M(16.0f), pm.M(14.0f) + this.v0, pm.M(68.0f));
        nwaVar.addView(kwaVar, g2i.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.k3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.l3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        os2.t(textView, 1, 40.0f);
        int i4 = ave.xi;
        bwe.X(textView, i4, wueVar);
        linearLayout.addView(textView, g2i.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.m3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        bwe.X(textView2, ave.t6, wueVar);
        linearLayout.addView(textView2, g2i.t(-1, 20, 1, 0, 3, 0, 0));
        kwaVar.addView(linearLayout, g2i.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        aa6 aa6Var = new aa6(context, wueVar);
        this.b2 = aa6Var;
        int i5 = ave.k5;
        bwe.X(aa6Var, i5, wueVar);
        aa6Var.setTextSize(1, 12.0f);
        aa6Var.setGravity(17);
        aa6Var.setLineSpacing(pm.M(2.0f), 1.0f);
        bwe.G(aa6Var, ave.Rc, wueVar);
        aa6Var.setDisablePaddingsOffsetY(true);
        kwaVar.addView(aa6Var, g2i.t(-2, -2, 1, 4, -2, 4, 16));
        aa6Var.setVisibility(8);
        mqe mqeVar = new mqe(context, wueVar);
        this.c2 = mqeVar;
        kwaVar.addView(mqeVar, g2i.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        aa6 aa6Var2 = new aa6(context, wueVar);
        this.d2 = aa6Var2;
        bwe.X(aa6Var2, i5, wueVar);
        aa6Var2.setTextSize(1, 12.0f);
        aa6Var2.setGravity(17);
        aa6Var2.setLineSpacing(pm.M(2.0f), 1.0f);
        bwe.G(aa6Var2, i4, wueVar);
        aa6Var2.setDisablePaddingsOffsetY(true);
        aa6Var2.setPadding(pm.M(5.0f), 0, pm.M(5.0f), 0);
        kwaVar.addView(aa6Var2, g2i.t(-2, -2, 1, 4, 2, 4, 8));
        aa6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.v2 = linearLayout2;
        linearLayout2.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = ave.c6;
        rq9 W = ave.W(ave.u0(i6, wueVar), 21, 21);
        xve M = bwe.M(i6);
        linearLayout2.setBackground(W);
        bwe.j(linearLayout2, W, null, M, wueVar);
        xg2 xg2Var = new xg2(24, wueVar, context);
        this.w2 = xg2Var;
        int i7 = ave.b7;
        int i8 = ave.d7;
        int i9 = ave.e7;
        xg2Var.b(i7, i8, i9);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(false, false);
        xg2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(xg2Var, g2i.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = ave.d5;
        bwe.X(textView3, i10, wueVar);
        os2.q(14.0f, 1, 2131750269, textView3, null);
        linearLayout2.addView(textView3, g2i.t(-2, -2, 16, 9, 0, 0, 0));
        kwaVar.addView(linearLayout2, g2i.t(-2, -2, 1, 0, -4, 0, 4));
        u8i.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new mua(this, (byte) 19));
        linearLayout2.setVisibility(8);
        kwa kwaVar2 = new kwa(this, context, (byte) 1);
        this.p2 = kwaVar2;
        kwaVar2.setOrientation(1);
        kwaVar2.setPadding(pm.M(4.0f) + this.v0, pm.M(24.0f), pm.M(4.0f) + this.v0, pm.M(66.0f));
        nwaVar.addView(kwaVar2, g2i.e(-1, -1, 55));
        this.q2 = r8;
        ec ecVar = new ec(wueVar, context, false);
        ecVar.a(2131231834, rf6.M0(2131749731, null), rf6.M0(2131749234, null));
        kwaVar2.addView(r8[0], g2i.o(-1, -2));
        ec ecVar2 = new ec(wueVar, context, false);
        ecVar2.a(2131231830, rf6.M0(2131749725, null), rf6.M0(2131749232, null));
        kwaVar2.addView(r8[1], g2i.o(-1, -2));
        ec ecVar3 = new ec(wueVar, context, false);
        ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
        ecVar3.a(2131231937, rf6.M0(2131749229, null), rf6.M0(2131749230, null));
        kwaVar2.addView(ecVarArr[2], g2i.o(-1, -2));
        View view3 = new View(context);
        this.r2 = view3;
        int i11 = ave.X6;
        bwe.h(i11, wueVar, view3);
        kwaVar2.addView(view3, g2i.n(1.0f / pm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.s2 = linearLayout3;
        linearLayout3.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        linearLayout3.setOrientation(0);
        rq9 W2 = ave.W(ave.u0(i6, wueVar), 6, 6);
        xve M2 = bwe.M(i6);
        linearLayout3.setBackground(W2);
        bwe.j(linearLayout3, W2, null, M2, wueVar);
        xg2 xg2Var2 = new xg2(24, wueVar, context);
        this.t2 = xg2Var2;
        xg2Var2.b(i7, i8, i9);
        xg2Var2.setDrawUnchecked(true);
        xg2Var2.a(false, false);
        xg2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(xg2Var2, g2i.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.u2 = textView4;
        bwe.X(textView4, i10, wueVar);
        os2.q(14.0f, 1, 2131750277, textView4, null);
        linearLayout3.addView(textView4, g2i.t(-2, -2, 16, 9, 0, 0, 0));
        kwaVar2.addView(linearLayout3, g2i.t(-2, -2, 1, 0, 0, 0, 4));
        u8i.b(linearLayout3, 0.025f, 1.5f);
        kwa kwaVar3 = new kwa(this, context, (byte) 2);
        this.y2 = kwaVar3;
        kwaVar3.setOrientation(1);
        kwaVar3.setPadding(pm.M(4.0f) + this.v0, pm.M(20.0f), pm.M(4.0f) + this.v0, pm.M(66.0f));
        nwaVar.addView(kwaVar3, g2i.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.z2 = textView5;
        bwe.X(textView5, i10, wueVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(pm.o());
        kwaVar3.addView(textView5, g2i.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        bwe.X(textView6, i10, wueVar);
        textView6.setTextSize(1, 14.0f);
        dd8.o(textView6, 17, null, 2131749700);
        kwaVar3.addView(textView6, g2i.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(wueVar, context, false);
        ecVar4.a(2131231834, rf6.M0(2131749706, null), rf6.M0(2131749707, null));
        kwaVar3.addView(r6[0], g2i.o(-1, -2));
        ec ecVar5 = new ec(wueVar, context, false);
        ecVar5.a(2131231812, rf6.M0(2131749704, null), rf6.M0(2131749705, null));
        kwaVar3.addView(r6[1], g2i.o(-1, -2));
        ec ecVar6 = new ec(wueVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(2131231924, rf6.M0(2131749702, null), rf6.M0(2131749703, null));
        kwaVar3.addView(ecVarArr2[2], g2i.o(-1, -2));
        kwa kwaVar4 = new kwa(this, context, (byte) 3);
        this.A2 = kwaVar4;
        kwaVar4.setOrientation(1);
        kwaVar4.setPadding(pm.M(4.0f) + this.v0, pm.M(10.0f), pm.M(4.0f) + this.v0, pm.M(92.0f));
        nwaVar.addView(kwaVar4, g2i.e(-1, -1, 55));
        ec ecVar7 = new ec(wueVar, context, false);
        ecVar7.a(2131231834, rf6.M0(2131749651, null), rf6.M0(2131749652, null));
        kwaVar4.addView(r7[0], g2i.o(-1, -2));
        ec ecVar8 = new ec(wueVar, context, false);
        ecVar8.a(2131231886, rf6.M0(2131749649, null), rf6.M0(2131749650, null));
        kwaVar4.addView(r7[1], g2i.o(-1, -2));
        ec ecVar9 = new ec(wueVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(2131231808, rf6.M0(2131749647, null), rf6.M0(2131749648, null));
        kwaVar4.addView(ecVarArr3[2], g2i.o(-1, -2));
        kwaVar.setAlpha(1.0f);
        kwaVar2.setAlpha(0.0f);
        kwaVar3.setAlpha(0.0f);
        kwaVar4.setAlpha(0.0f);
        vxa vxaVar = new vxa(context, wueVar, new rua(this, (byte) 14), new mua(this, (byte) 20), new mua(this, (byte) 21), new mua(this, (byte) 22), new mua(this, (byte) 23), new mua(this, (byte) 24), new mua(this, (byte) 25), new mua(this, (byte) 26));
        this.Z1 = vxaVar;
        vxaVar.Q.c.setOnClickListener(new mua(this, (byte) 16));
        int i12 = this.v0;
        vxaVar.setPadding(i12, 0, i12, 0);
        nwaVar.addView(vxaVar, g2i.e(-1, -2, 55));
        nt ntVar = this.l1;
        this.I1 = true;
        ntVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i2 = frameLayout;
        bwe.h(i2, wueVar, frameLayout);
        View view4 = new View(context);
        this.l2 = view4;
        bwe.h(i11, wueVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, g2i.a(-1.0f, 1.0f / pm.p, 55));
        k61 i13 = loa.i(24, wueVar, context, true);
        this.e2 = i13;
        i13.i(rf6.M0(2131747363, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = g2i.d(-1, 48.0f, 119, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = pm.M(14.0f) + this.v0;
        d.rightMargin = pm.M(14.0f) + this.v0;
        frameLayout.addView(i13, d);
        nwaVar.addView(frameLayout, g2i.e(-1, 72, 87));
        k61 k61Var = new k61(wueVar, context, true);
        k61Var.setRoundRadius(24);
        k61Var.e();
        this.f2 = k61Var;
        k61Var.i(rf6.M0(2131749601, null), false, true);
        k61Var.setVisibility(8);
        k61Var.setOnClickListener(new mua(this, (byte) 17));
        FrameLayout.LayoutParams d2 = g2i.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(k61Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k2 = frameLayout2;
        bwe.h(i2, wueVar, frameLayout2);
        aa6 aa6Var3 = new aa6(context, null);
        this.j2 = aa6Var3;
        aa6Var3.setTextSize(1, 12.0f);
        bwe.X(aa6Var3, i4, wueVar);
        bwe.G(aa6Var3, i4, wueVar);
        aa6Var3.setGravity(17);
        frameLayout2.addView(aa6Var3, g2i.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        nwaVar.addView(frameLayout2, g2i.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.m1.setOnScrollListener(new pma(this, (byte) 4));
        linearLayout3.setOnClickListener(new mua(this, (byte) 18));
        zl4 zl4Var = new zl4(context);
        this.U1 = zl4Var;
        nwaVar.addView(zl4Var, g2i.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.m2 = frameLayout3;
        frameLayout3.setPadding(pm.M(6.0f) + this.v0, 0, pm.M(6.0f) + this.v0, 0);
        nwaVar.addView(frameLayout3, g2i.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        pm.F2(this.n1);
        nwaVar.addView(this.n1, g2i.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        lwa lwaVar = new lwa(context);
        this.Y1 = lwaVar;
        nwaVar.addView(lwaVar, g2i.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        pm.o2(new pk9(lwaVar, (byte) 12), 12.0f, 12, arrayList);
    }

    public static boolean E1(int i, fwc fwcVar) {
        if (!mz7.p(fwcVar)) {
            return false;
        }
        us usVar = gg7.w1(i).r4;
        if (((nxc) fwcVar).fixed_sale) {
            return false;
        }
        return !usVar.s.f;
    }

    public static boolean G1(int i, long j) {
        if (j >= 0) {
            if (zhf.h(i).e() == j) {
                return true;
            }
            return false;
        }
        return gd2.w(5, gg7.w1(i).O0(Long.valueOf(-j)));
    }

    public static boolean H1(int i, long j) {
        if (j >= 0) {
            if (zhf.h(i).e() != j) {
                return false;
            }
            return true;
        }
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
        if (O0 == null || !O0.creator) {
            return false;
        }
        return true;
    }

    public static boolean J1(int i, nxc nxcVar) {
        if (nxcVar == null) {
            return false;
        }
        bnc bncVar = nxcVar.owner_id;
        if (bncVar == null) {
            bncVar = nxcVar.host_id;
        }
        long n = nth.n(bncVar);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i2 == 0) {
            return false;
        }
        if (i2 > 0) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(n));
            if (b2 != null) {
                rwb rwbVar = b2.emoji_status;
                if (!(rwbVar instanceof twb) || ((twb) rwbVar).collectible_id != nxcVar.id) {
                    return false;
                }
                return true;
            }
        } else {
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-n));
            if (O0 != null) {
                rwb rwbVar2 = O0.emoji_status;
                if ((rwbVar2 instanceof twb) && ((twb) rwbVar2).collectible_id == nxcVar.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow V0(mqe mqeVar, String str, String str2, float f, float f2, wue wueVar) {
        String str3;
        if (!WalletEngine2.isValidAddress(str2)) {
            return mqeVar.g(str, str2, null, null);
        }
        float M = pm.M(f);
        TextView gwaVar = new gwa(mqeVar.getContext(), M);
        gwaVar.setTypeface(pm.r1("fonts/rmono.ttf"));
        int i = 0;
        gwaVar.setTextSize(0, M);
        gwaVar.setLineSpacing(pm.O(f2), 1.0f);
        bwe.X(gwaVar, ave.A6, wueVar);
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
                spannableStringBuilder.setSpan(new nq4(ave.s6, wueVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        gwaVar.setText(spannableStringBuilder);
        return mqeVar.d(gwaVar, str);
    }

    public static void X0(mqe mqeVar, hwc hwcVar) {
        String M0;
        if (hwcVar instanceof vwc) {
            M0 = rf6.M0(2131750267, null);
        } else if (hwcVar instanceof zwc) {
            M0 = rf6.M0(2131750260, null);
        } else if (hwcVar instanceof twc) {
            M0 = rf6.M0(2131750268, null);
        } else {
            return;
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        mqeVar.f(str, hwcVar.name, z1(hwcVar.rarity, numArr), null, numArr[0]);
    }

    public static void i2(e eVar) {
        e T = LaunchActivity.T();
        if (T == 0) {
            return;
        }
        ?? obj = new Object();
        obj.a = true;
        T.showAsSheet(eVar, obj);
    }

    public static boolean l1(etc etcVar, etc etcVar2) {
        if (etcVar != etcVar2) {
            if (etcVar != null) {
                fwc fwcVar = etcVar.gift;
                fwc fwcVar2 = etcVar2.gift;
                if (fwcVar != fwcVar2) {
                    if ((fwcVar instanceof nxc) && (fwcVar2 instanceof nxc)) {
                        if (fwcVar.id == fwcVar2.id) {
                            return true;
                        }
                        return false;
                    } else if ((fwcVar instanceof mxc) && (fwcVar2 instanceof mxc) && fwcVar.id == fwcVar2.id && etcVar.date == etcVar2.date) {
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

    public static SpannableStringBuilder l2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new fn2(2131231186, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new fn2(2131231170, 0), 0, spannableString2.length(), 33);
        pm.N2(spannableStringBuilder, spannableString, "👌");
        pm.N2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean m1(nxc nxcVar, nxc nxcVar2) {
        if (nxcVar != nxcVar2) {
            if (nxcVar != null) {
                if (nxcVar.id == nxcVar2.id || TextUtils.equals(nxcVar.slug, nxcVar2.slug)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static String o1(int i) {
        FastDateFormat r0;
        Date date = new Date(i * 1000);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        rf6 D0 = rf6.D0();
        if (calendar.get(1) == calendar2.get(1)) {
            r0 = D0.p0();
        } else {
            r0 = D0.r0();
        }
        return rf6.a0(null, null, 2131742092, r0.format(date), D0.o0().format(date));
    }

    public static String t1(fwc fwcVar) {
        if (fwcVar instanceof nxc) {
            nxc nxcVar = (nxc) fwcVar;
            StringBuilder sb = new StringBuilder();
            sb.append(nxcVar.title);
            sb.append(" #");
            return zo6.m(nxcVar.num, ',', sb);
        } else if ((fwcVar instanceof mxc) && !TextUtils.isEmpty(fwcVar.title)) {
            return fwcVar.title;
        } else {
            return rf6.M0(2131750070, null);
        }
    }

    public static String z1(nwc nwcVar, Integer[] numArr) {
        if (nwcVar instanceof swc) {
            numArr[0] = -12539616;
            return rf6.M0(2131749308, null);
        } else if (nwcVar instanceof rwc) {
            numArr[0] = -15619394;
            return rf6.M0(2131749309, null);
        } else if (nwcVar instanceof pwc) {
            numArr[0] = -6988581;
            return rf6.M0(2131749311, null);
        } else if (nwcVar instanceof qwc) {
            numArr[0] = -4229632;
            return rf6.M0(2131749310, null);
        } else if (nwcVar instanceof owc) {
            int i = ((owc) nwcVar).permille;
            if (i <= 0) {
                return "<0.1%";
            }
            return fc.R0(i);
        } else {
            return "";
        }
    }

    @Override
    public final boolean A() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return false;
        }
        return this.f0;
    }

    public final long A1() {
        if (this.G2 != null && this.H2) {
            long j = this.R1;
            if (j != 0) {
                return j;
            }
        }
        return zhf.h(this.a).e();
    }

    public final void A2(int i, Context context, boolean z) {
        int i2;
        int i3;
        LinearLayout j = dd8.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pm.M(64.0f);
        int i4 = ave.xi;
        ShapeDrawable I = ave.I(M, ave.u0(i4, this.K0));
        xve M2 = bwe.M(i4);
        wue wueVar = this.K0;
        frameLayout.setBackground(I);
        bwe.j(frameLayout, I, M2, null, wueVar);
        j.addView(frameLayout, g2i.t(64, 64, 49, 0, 6, 0, 0));
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624304, 42, 42, null);
        frameLayout.addView((View) imageView, g2i.r(64, 64, 17));
        imageView.d();
        TextView b = nci.b(context, 20.0f, ave.A6, true, null);
        b.setGravity(17);
        if (z) {
            i2 = 2131749871;
        } else {
            i2 = 2131749777;
        }
        b.setText(rf6.M0(i2, null));
        j.addView(b, g2i.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = nci.b(context, 14.0f, ave.z6, false, null);
        b2.setGravity(17);
        if (z) {
            i3 = 2131749872;
        } else {
            i3 = 2131749778;
        }
        b2.setText(rf6.a0(null, null, i3, rf6.c0(Math.max(10, i))));
        j.addView(b2, g2i.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        alertDialog$Builder.o();
    }

    @Override
    public final boolean B(MotionEvent motionEvent) {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        xc xcVar = new xc(this, (byte) 20);
        this.S2 = xcVar;
        return xcVar;
    }

    public final nxc B1() {
        fwc r1 = r1();
        if (r1 instanceof nxc) {
            return (nxc) r1;
        }
        return null;
    }

    public final boolean B2() {
        if (!mz7.p(B1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = rf6.M0(2131749784, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131749376, null);
        if (f1()) {
            alertDialog$Builder.j(rf6.M0(2131750312, null), new nua(this, (byte) 0));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    public final boolean C1(boolean z) {
        if (x1(z) == null && y1(z) == null) {
            return false;
        }
        return true;
    }

    public final boolean C2(nxc nxcVar) {
        if (qp8.B(nxcVar) && !TextUtils.isEmpty(nxcVar.gift_address) && !TextUtils.isEmpty(nxcVar.owner_address) && !mz7.p(nxcVar)) {
            c F = c.F(this.a);
            if (c.b(nxcVar.owner_address, F.A()) || F.D().c(nxcVar.gift_address)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int D0() {
        return pm.M(12.0f);
    }

    public final void D1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, s95 s95Var) {
        TLMethod<?> tLMethod;
        y5c u1 = u1();
        if (u1 == null) {
            if (s95Var != null) {
                s95Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.keep_on_profile = this.B3;
            tLMethod2.stargift = u1;
            tLMethod2.tmp_password = bArr;
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.stargift = u1;
            tLMethod3.tmp_password = bArr;
            tLMethod = tLMethod3;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new tj1(this, s95Var, twoStepVerificationActivity, z));
    }

    public final void D2(boolean z, bf bfVar, t11 t11Var, Runnable runnable) {
        t11Var.d();
        zhf h = zhf.h(this.a);
        lfd lfdVar = h.y;
        if (lfdVar != null && lfdVar.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        lfd lfdVar2 = h.y;
        if (lfdVar2 == null) {
            a2(z, t11Var, runnable);
        } else {
            D1(lfdVar2.tmp_password, null, z, new s95(this, z, t11Var, runnable, bfVar));
        }
    }

    @Override
    public final CharSequence E0() {
        return this.U2;
    }

    public final void E2(int r13, boolean r14, defpackage.xw7 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxa.E2(int, boolean, xw7):void");
    }

    public final boolean F1(nxc nxcVar) {
        if (nxcVar != null && !TextUtils.isEmpty(nxcVar.owner_address)) {
            c F = c.F(this.a);
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                bnc bncVar = nxcVar.host_id;
                if (bncVar == null || nth.n(bncVar) != zhf.h(this.a).e()) {
                    return false;
                }
                return true;
            } else if (c.b(nxcVar.owner_address, A) || F.D().c(nxcVar.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void F2(boolean z) {
        zxa zxaVar;
        int i;
        int i2;
        nxc B1 = B1();
        if (B1 == null) {
            return;
        }
        gg7.g1().edit().putInt("statusgiftpage", 3).apply();
        boolean J1 = J1(this.a, B1());
        boolean z2 = !J1;
        boolean J12 = J1(this.a, B1());
        k61 k61Var = this.e2;
        if (J12) {
            gg7.w1(this.a).z5(q1(), new TLObject(), null, null);
            zxaVar = this;
        } else {
            long q1 = q1();
            if (q1 >= 0) {
                if (!zhf.h(this.a).p()) {
                    c41 P = j().P(2131624228, pm.S2(rf6.M0(2131750303, null), -1, 2, new rua(this, (byte) 5), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                gg7 w1 = gg7.w1(this.a);
                k61Var.setLoading(true);
                gg7.w1(this.a).I0().j(q1, new qbf(this, w1, q1, (byte) 8));
                return;
            }
            zxaVar = this;
            ?? tLObject = new TLObject();
            tLObject.collectible_id = B1.id;
            gg7.w1(zxaVar.a).z5(zxaVar.q1(), tLObject, B1, null);
        }
        i39 i39Var = zxaVar.Z1.M[1];
        if (!J1) {
            i = 2131231108;
            i2 = 2131750302;
        } else {
            i = 2131231109;
            i2 = 2131750305;
        }
        i39Var.a(i, rf6.M0(i2, null), true);
        if (zxaVar.x2) {
            zxaVar.dismiss();
            return;
        }
        xw7 xw7Var = new xw7(zxaVar, z2, (byte) 16);
        if (zxaVar.c3.c(0)) {
            xw7Var.run();
        } else {
            zxaVar.E2(0, true, xw7Var);
        }
        k61Var.i(rf6.M0(2131747363, null), !zxaVar.f3, true);
        k61Var.g(null, !zxaVar.f3);
        k61Var.setOnClickListener(new mua(zxaVar, (byte) 8));
    }

    public final void G2() {
        FrameLayout frameLayout = this.k2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.m2;
        FrameLayout frameLayout3 = this.i2;
        if (visibility == 0) {
            frameLayout3.setTranslationY(this.c3.a(1) * (-frameLayout.getMeasuredHeight()));
            frameLayout.setTranslationY((1.0f - this.c3.a(1)) * frameLayout.getMeasuredHeight());
            frameLayout2.setTranslationY(this.c3.a(1) * (-frameLayout.getMeasuredHeight()));
            return;
        }
        frameLayout3.setTranslationY(0.0f);
        frameLayout.setTranslationY(0.0f);
        frameLayout2.setTranslationY(0.0f);
    }

    public final void H2() {
        boolean C1 = C1(false);
        tr1 tr1Var = this.T1;
        tr1Var.setPosition(C1 ? 1 : 0);
        tr1Var.B(false);
        if (this.D2 != null && !C1(true) && this.D2.e() < this.D2.c()) {
            this.D2.a();
        }
    }

    public final boolean I1(nxc nxcVar) {
        if (qp8.B(nxcVar) && mz7.p(nxcVar)) {
            if (!nxcVar.my_sale && this.g3 == null) {
                bnc bncVar = nxcVar.host_id;
                if (bncVar == null || nth.n(bncVar) != zhf.h(this.a).e()) {
                    if (!TextUtils.isEmpty(nxcVar.owner_address) && c.b(nxcVar.owner_address, c.F(this.a).A())) {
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

    public final void I2() {
        nxc B1 = B1();
        wud wudVar = this.g3;
        LinearLayout linearLayout = this.v2;
        if (wudVar != null && B1 != null) {
            this.b2.setVisibility(8);
            this.d2.setVisibility(8);
            boolean z = false;
            linearLayout.setVisibility(0);
            if (B1.host_id != null) {
                z = true;
            }
            this.w2.a(z, linearLayout.isAttachedToWindow());
            return;
        }
        linearLayout.setVisibility(8);
    }

    public final wud J2() {
        wud wudVar = this.g3;
        if (wudVar != null) {
            return wudVar;
        }
        nxc B1 = B1();
        if (C2(B1)) {
            return c.F(this.a).g(B1);
        }
        return null;
    }

    public final void K1(xrd xrdVar) {
        nxc nxcVar = (nxc) xrdVar.gift;
        this.G2 = nxcVar;
        o2(nxcVar, false, null, null);
        super.show();
    }

    public final void L1(bf bfVar, z77 z77Var) {
        bfVar.dismiss();
        this.J2 = true;
        m2(z77Var, null);
        super.show();
    }

    public final void M1(bf bfVar, etc etcVar) {
        if (etcVar != null) {
            bfVar.dismiss();
            this.L2 = true;
            n2(etcVar, null);
            super.show();
            return;
        }
        bfVar.dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            c41 Q = j41.b0(T).Q(2131624012, 36, rf6.M0(2131748158, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void N1(long j) {
        xk xkVar;
        nxc B1 = B1();
        if (!this.e2.U && B1 != null && !E1(this.a, B1) && !I1(B1)) {
            if (mz7.p(B1) && !gg7.w1(this.a).r4.D0.f) {
                e T = LaunchActivity.T();
                dismiss();
                if (T != null) {
                    T.presentFragment(new zoe());
                }
            } else if (mz7.p(B1)) {
                if (this.G2 != null && this.H2 && j != zhf.h(this.a).e()) {
                    q05 q05Var = new q05(getContext(), this.K0, B1, j);
                    q05Var.E1 = new bo1(this, q05Var, B1, j, (byte) 9);
                    q05Var.show();
                    return;
                }
                a1(B1, j, null, true, null);
            } else {
                if (B1.resale_ton_only) {
                    xkVar = xk.b;
                } else {
                    xkVar = xk.a;
                }
                xk xkVar2 = xkVar;
                if (this.G2 != null && this.H2 && j != zhf.h(this.a).e()) {
                    q05 q05Var2 = new q05(getContext(), this.K0, B1, j);
                    q05Var2.E1 = new jp1(this, q05Var2, B1, j, xkVar2, (byte) 2);
                    q05Var2.show();
                    return;
                }
                this.e2.setLoading(true);
                l0b.u(this.a, xkVar2).E(B1, j, null, true, new bva(this, null, xkVar2, B1, j, null, true));
            }
        }
    }

    public final void O1() {
        v vVar = this.a3;
        if (vVar != null && !vVar.L) {
            vVar.dismiss();
        }
        String v1 = v1();
        v vVar2 = new v(this, getContext(), v1, v1, this.K0);
        this.a3 = vVar2;
        vVar2.m2 = new je8(this, (byte) 21);
        vVar2.show();
    }

    public final void P1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxa.P1():void");
    }

    @Override
    public final boolean Q0() {
        return false;
    }

    public final void Q1(jxb jxbVar, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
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
        if (jxbVar == null) {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.A0();
            }
            j41.d0("NULL_ERROR");
        } else if (!"PASSWORD_MISSING".equals(jxbVar.text) && !jxbVar.text.startsWith("PASSWORD_TOO_FRESH_") && !jxbVar.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(jxbVar.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new oua(this, twoStepVerificationActivity, z, (byte) 0), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.A0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(jxbVar.text) || "WALLET_UNAVAILABLE".equals(jxbVar.text))) {
                mz7.w(getContext(), this.a, this.K0, null, jxbVar.text, null);
                return;
            }
            String str = jxbVar.text;
            if (str != null && str.startsWith("FLOOD_WAIT")) {
                loa.v(null, 2131750605, j41.Y(), null);
            } else {
                j41.c0(jxbVar);
            }
        } else {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.A0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            String M0 = rf6.M0(2131749766, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(pm.M(24.0f), pm.M(2.0f), pm.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(getContext());
            int i8 = ave.d5;
            bwe.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (rf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(pm.X2(rf6.M0(2131749770, null)));
            linearLayout.addView(textView, g2i.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231633);
            if (rf6.a0) {
                i2 = pm.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = pm.M(9.0f);
            if (rf6.a0) {
                M = 0;
            } else {
                M = pm.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            bwe.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(getContext());
            bwe.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (rf6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(pm.X2(rf6.M0(2131749769, null)));
            if (rf6.a0) {
                linearLayout2.addView(textView2, g2i.o(-1, -2));
                linearLayout2.addView(imageView, g2i.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, g2i.o(-2, -2));
                linearLayout2.addView(textView2, g2i.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageResource(2131231633);
            if (rf6.a0) {
                i4 = pm.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = pm.M(9.0f);
            if (rf6.a0) {
                M2 = 0;
            } else {
                M2 = pm.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            bwe.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(getContext());
            bwe.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (rf6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(pm.X2(rf6.M0(2131749768, null)));
            if (rf6.a0) {
                linearLayout3.addView(textView3, g2i.o(-1, -2));
                i6 = 5;
                linearLayout3.addView(imageView2, g2i.r(-2, -2, 5));
            } else {
                i6 = 5;
                linearLayout3.addView(imageView2, g2i.o(-2, -2));
                linearLayout3.addView(textView3, g2i.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(jxbVar.text)) {
                alertDialog$Builder.j(rf6.M0(2131749765, null), new qba(this, (byte) 17));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            } else {
                TextView textView4 = new TextView(getContext());
                bwe.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (rf6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                dd8.o(textView4, i7 | 48, null, 2131749767);
                linearLayout.addView(textView4, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(rf6.M0(2131747363, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(bfVar);
            } else {
                alertDialog$Builder.o();
            }
        }
    }

    public final void R1() {
        nxc B1 = B1();
        if (B1 == null) {
            return;
        }
        if (mz7.B(B1)) {
            if (f1()) {
                W1();
                return;
            } else {
                mz7.w(getContext(), this.a, this.K0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(B1.fixed_sale));
                return;
            }
        }
        n2b.r1(getContext(), this.a, B1, new qua(this, B1, (byte) 0), this.K0);
    }

    public final void S1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxa.S1():void");
    }

    public final void T1() {
        if (zhf.h(this.a).p() && (J1(this.a, B1()) || this.Z2)) {
            F2(false);
            return;
        }
        nxc B1 = B1();
        if (B1 == null) {
            return;
        }
        bnc bncVar = B1.owner_id;
        if (bncVar == null) {
            bncVar = B1.host_id;
        }
        long n = nth.n(bncVar);
        StringBuilder sb = new StringBuilder();
        sb.append(B1.title);
        sb.append(" #");
        this.z2.setText(rf6.a0(null, null, 2131749699, zo6.m(B1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131749701, null));
        if (!zhf.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            fn2 fn2Var = this.Y2;
            if (fn2Var == null) {
                fn2Var = new fn2(2131232258, 0);
                this.Y2 = fn2Var;
            }
            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        k61 k61Var = this.e2;
        k61Var.i(spannableStringBuilder, true, true);
        k61Var.g(null, true);
        k61Var.setOnClickListener(new mua(this, (byte) 5));
        this.Z1.setWearPreview(gg7.w1(this.a).f2(n));
        E2(2, true, null);
    }

    public final j41 U0() {
        jy0 jy0Var = this.c;
        c41.a(jy0Var, new jwa(this, jy0Var));
        return new j41(jy0Var, this.K0);
    }

    public final void U1(boolean z) {
        int i;
        z77 z77Var = this.E2;
        if (z77Var != null) {
            fac facVar = z77Var.k;
            if (facVar != null) {
                gac gacVar = facVar.action;
                if (gacVar instanceof ldc) {
                    i = ((ldc) gacVar).can_craft_at;
                }
            }
            i = 0;
        } else {
            etc etcVar = this.C2;
            if (etcVar != null) {
                i = etcVar.can_craft_at;
            }
            i = 0;
        }
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder.a.V = rf6.M0(2131749643, null);
            alertDialog$Builder.a.X = rf6.a0(null, null, 2131749644, rf6.x(i, true));
            c50.v(null, 2131747363, alertDialog$Builder, null);
            return;
        }
        nxc B1 = B1();
        if (B1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(B1.gift_address) && !gg7.w1(this.a).r4.z.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder2.a.V = rf6.M0(2131749658, null);
            alertDialog$Builder2.a.X = rf6.M0(2131749659, null);
            c50.v(null, 2131747363, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.Z1.Q.b(this.a, B1.gift_id, roe.b(B1), B1.title);
            if (c1()) {
                axa axaVar = this.Z1.Q;
                nxc B12 = B1();
                if (B12 == null) {
                    axaVar.getClass();
                } else {
                    int i2 = 0;
                    while (true) {
                        ywa[] ywaVarArr = axaVar.n;
                        if (i2 >= ywaVarArr.length) {
                            break;
                        }
                        ywa ywaVar = ywaVarArr[i2];
                        fwc fwcVar = ywaVar.r;
                        if (fwcVar == null) {
                            fwcVar = null;
                        }
                        if (fwcVar == null) {
                            ywaVar.a(B12, true);
                            break;
                        }
                        i2++;
                    }
                    axaVar.e(true);
                }
            }
        }
        this.Z1.Q.setOnCraft(new ava(this, (byte) 1));
        if (this.X2 == null) {
            sh9 sh9Var = new sh9(this.a, B1.gift_id);
            this.X2 = sh9Var;
            sh9Var.a();
        }
        this.Z1.Q.setOnAddGift(new qua(this, B1, (byte) 2));
        this.Z1.Q.setOnClose(new rua(this, (byte) 29));
        this.Z1.Q.setOnPendingTap(new bwa(this, (byte) 0));
        E2(4, true, null);
    }

    public final void V1(long j) {
        if (j > 0 && iif.c(gg7.w1(this.a).c2(j))) {
            j().Q(2131624012, 36, pm.X2(rf6.a0(null, null, 2131743155, nth.s(j)))).k(false);
        } else {
            new d25(getContext(), this.a, j, null, new uua(this, (byte) 0)).show();
        }
    }

    public final void W0(hwc hwcVar) {
        String M0;
        boolean z;
        lxa lxaVar;
        boolean z2;
        Runnable runnable;
        Runnable pu8Var;
        h61[] h61VarArr;
        float f;
        if (hwcVar instanceof vwc) {
            M0 = rf6.M0(2131750267, null);
            z = true;
        } else if (hwcVar instanceof zwc) {
            M0 = rf6.M0(2131750260, null);
            z = true;
        } else if (hwcVar instanceof twc) {
            M0 = rf6.M0(2131750268, null);
            z = false;
        } else {
            return;
        }
        if (!this.N2 && ((lxaVar = this.M2) == null || !lxaVar.o)) {
            boolean[] zArr = new boolean[1];
            g61[] g61VarArr = new g61[1];
            Integer[] numArr = new Integer[1];
            String z1 = z1(hwcVar.rarity, numArr);
            if (this.Q2 != null && (r1() instanceof nxc)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                pu8Var = new jua(this, hwcVar, (byte) 1);
            } else if (hwcVar.rarity instanceof owc) {
                pu8Var = new pu8(this, zArr, hwcVar, g61VarArr, (byte) 29);
            } else {
                runnable = null;
                TableRow f2 = this.c2.f(M0, hwcVar.name, z1, runnable, numArr[0]);
                g61VarArr[0] = (g61) ((jqe) f2.getChildAt(1)).getChildAt(0);
                if (!z2 && f2.getChildCount() >= 2) {
                    View childAt = f2.getChildAt(1);
                    if (childAt instanceof jqe) {
                        jqe jqeVar = (jqe) childAt;
                        if (jqeVar.getChildCount() > 0 && (jqeVar.getChildAt(0) instanceof TextView)) {
                            TextView textView = (TextView) jqeVar.getChildAt(0);
                            if (textView.getText() instanceof Spanned) {
                                for (h61 h61Var : (h61[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), h61.class)) {
                                    h61Var.n = pm.M(1.0f);
                                    int u0 = ave.u0(ave.C6, this.K0);
                                    Integer num = h61Var.f;
                                    if (num == null) {
                                        num = Integer.valueOf(u0);
                                        h61Var.f = num;
                                    }
                                    if (num.intValue() == u0) {
                                        f = 0.12f;
                                    } else {
                                        f = 0.14f;
                                    }
                                    h61Var.h = f;
                                }
                                textView.setText(textView.getText());
                            }
                            textView.setSingleLine(true);
                            textView.setMaxLines(1);
                            textView.setEllipsize(null);
                            textView.addOnLayoutChangeListener(new rva(textView, textView.getText(), (byte) 0));
                        }
                    }
                    if (childAt instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) childAt;
                        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), pm.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                        viewGroup.setClipToPadding(false);
                        i91 i91Var = new i91(getContext(), ave.u0(ave.C6, this.K0));
                        i91Var.setContentDescription(rf6.M0(2131749611, null));
                        i91Var.setOnClickListener(new nea(f2, (byte) 8));
                        u8i.b(i91Var, 0.15f, 1.5f);
                        viewGroup.addView(i91Var, g2i.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                    }
                    f2.setBackground(null);
                    f2.setClickable(true);
                    f2.setOnClickListener(new sm3(runnable, (byte) 10));
                    return;
                }
                return;
            }
            runnable = pu8Var;
            TableRow f22 = this.c2.f(M0, hwcVar.name, z1, runnable, numArr[0]);
            g61VarArr[0] = (g61) ((jqe) f22.getChildAt(1)).getChildAt(0);
            if (!z2) {
                return;
            }
            return;
        }
        qxa qxaVar = new qxa(getContext(), this.K0, new ava(this, (byte) 0));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        mqe mqeVar = this.c2;
        tableRow.addView(new lqe(mqeVar, M0), layoutParams);
        tableRow.addView(new jqe(mqeVar, qxaVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
        mqeVar.addView(tableRow);
        lxa lxaVar2 = this.M2;
        if (lxaVar2 != null) {
            if (!z) {
                lxaVar2.d = qxaVar;
            }
            if (z) {
                lxaVar2.c = qxaVar;
            }
            if (z) {
                lxaVar2.b = qxaVar;
            }
        }
    }

    public final void W1() {
        nxc B1 = B1();
        if (B1 != null && B1.fixed_sale) {
            if (!f1()) {
                return;
            }
            rz7 rz7Var = new rz7(this.a, this.K0, new eva(this, r5, B1, (byte) 1), getContext());
            rz7[] rz7VarArr = {rz7Var};
            xk xkVar = xk.b;
            long j = roe.c(B1, xkVar).b;
            rz7Var.t1 = true;
            rz7Var.u1 = j;
            rz7Var.q1.setText(rf6.M0(2131750142, null));
            if (j > 0) {
                String b = wk.j(j, xkVar).b();
                EditTextBoldCursor editTextBoldCursor = rz7Var.m1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                rz7Var.v1 = true;
                editTextBoldCursor.setText(b);
                rz7Var.v1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            rz7Var.y0(rz7Var.r1);
            rz7VarArr[0].show();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = rf6.M0(2131750142, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131749515, null);
        alertDialog$Builder.j(rf6.M0(2131750312, null), new nua(this, (byte) 1));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    public final void X1() {
        boolean z;
        int i;
        nxc B1 = B1();
        if (!f1()) {
            return;
        }
        rz7[] rz7VarArr = {new rz7(this.a, this.K0, new eva(this, rz7VarArr, B1, (byte) 0), getContext())};
        us usVar = gg7.w1(this.a).r4;
        rz7 rz7Var = rz7VarArr[0];
        if (B1 != null && B1.onchain_sale) {
            z = B1.fixed_sale;
        } else {
            z = usVar.t.f;
        }
        rz7Var.w1 = z;
        if (!rz7Var.t1) {
            TextView textView = rz7Var.q1;
            if (z) {
                i = 2131749390;
            } else {
                i = 2131749377;
            }
            textView.setText(rf6.M0(i, null));
        }
        rz7Var.y0(rz7Var.r1);
        rz7VarArr[0].show();
    }

    public final void Y0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        int i4;
        int i5;
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        wue wueVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView, i3, wueVar, mode);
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
        linearLayout.addView(imageView, g2i.t(i2, i2, 16, i4, 0, i5, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i6 = ave.l5;
        bwe.X(textView, i6, this.K0);
        textView.setText(str);
        linearLayout.addView(textView, g2i.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131232265);
            bwe.s(imageView2, i6, this.K0, mode);
            linearLayout.addView(imageView2, g2i.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void Y1() {
        nxc B1 = B1();
        if (f1()) {
            Context context = getContext();
            int i = this.a;
            wue wueVar = this.K0;
            k61 k61Var = this.e2;
            Objects.requireNonNull(k61Var);
            i87 i87Var = new i87(k61Var, (byte) 8);
            j41 j = j();
            rua ruaVar = new rua(this, (byte) 6);
            HashMap hashMap = mz7.a;
            if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
                ?? tLMethod = new TLMethod();
                tLMethod.slug = B1.slug;
                mz7.s(context, i, tLMethod, Boolean.valueOf(B1.fixed_sale), wueVar, i87Var, j, new ba5(B1, context, i, wueVar, mz7.j(B1), ruaVar), null);
            }
        }
    }

    public final void Z0(y5c y5cVar, g8d g8dVar, Runnable runnable) {
        fac facVar;
        fwc fwcVar;
        if (g8dVar == null) {
            l0b.v(this.a, false).M(q1());
            dismiss();
            return;
        }
        a2d a2dVar = g8dVar.update;
        if (a2dVar instanceof h5d) {
            facVar = ((h5d) a2dVar).message;
        } else {
            if (g8dVar.updates != null) {
                for (int i = 0; i < g8dVar.updates.size(); i++) {
                    a2d a2dVar2 = g8dVar.updates.get(i);
                    if (a2dVar2 instanceof h5d) {
                        facVar = ((h5d) a2dVar2).message;
                        break;
                    }
                }
            }
            facVar = null;
        }
        if (facVar != null) {
            etc etcVar = this.C2;
            if (etcVar != null && (!(y5cVar instanceof b6c) ? !(!(y5cVar instanceof z5c) ? !(y5cVar instanceof a6c) || (fwcVar = etcVar.gift) == null || !TextUtils.equals(fwcVar.slug, ((a6c) y5cVar).slug) : etcVar.saved_id != ((z5c) y5cVar).saved_id) : etcVar.msg_id == ((b6c) y5cVar).msg_id)) {
                gac gacVar = facVar.action;
                if (gacVar instanceof ldc) {
                    this.N2 = true;
                    ldc ldcVar = (ldc) gacVar;
                    etc etcVar2 = this.C2;
                    etcVar2.gift = ldcVar.gift;
                    etcVar2.msg_id = facVar.id;
                    etcVar2.flags = (etcVar2.flags | 8) & (-2049);
                    etcVar2.saved_id = 0L;
                    etcVar2.unsaved = !ldcVar.saved;
                    etcVar2.refunded = ldcVar.refunded;
                    etcVar2.can_upgrade = false;
                    etcVar2.can_resell_at = ldcVar.can_resell_at;
                    etcVar2.can_transfer_at = ldcVar.can_transfer_at;
                    etcVar2.can_export_at = ldcVar.can_export_at;
                    n2(etcVar2, this.D2);
                    this.s3 = null;
                    this.N2 = false;
                    d0b d0bVar = this.D2;
                    if (d0bVar != null) {
                        d0bVar.d();
                    } else {
                        l0b.v(this.a, false).M(this.R1);
                    }
                    pm.h3(runnable);
                    return;
                }
            }
            if (this.D2 == null) {
                l0b.v(this.a, false).M(q1());
            }
            this.N2 = true;
            this.C2 = null;
            this.B2 = false;
            z77 z77Var = new z77(this.a, facVar, false, false);
            z77Var.b6();
            m2(z77Var, this.D2);
            this.s3 = null;
            this.N2 = false;
            pm.h3(runnable);
            return;
        }
        l0b.v(this.a, false).M(q1());
        dismiss();
    }

    public final void Z1(long j) {
        wj5 wj5Var = this.C3;
        if (wj5Var != null) {
            wj5Var.f(true);
            this.C3 = null;
        }
        dismiss();
        e T = LaunchActivity.T();
        if (T != null && !iif.C(j)) {
            Bundle bundle = new Bundle();
            if (j > 0) {
                bundle.putLong("user_id", j);
                if (j == zhf.h(this.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putBoolean("open_gifts", true);
            T.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    public final void a1(nxc nxcVar, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, q05 q05Var) {
        j41 j2;
        d0b d0bVar = this.D2;
        if (q05Var != null) {
            jy0 jy0Var = q05Var.c;
            pm.x1(jy0Var.findFocus());
            j2 = new j41(jy0Var, this.K0);
        } else {
            j2 = j();
        }
        mz7.d(getContext(), this.a, nxcVar, j, tL_textWithEntities, !z, this.K0, new gva(this, q05Var, (byte) 0), j2, new hva(this, q05Var, (byte) 0), new iva(d0bVar, nxcVar, (byte) 0), null, null);
    }

    public final void a2(boolean z, t11 t11Var, Runnable runnable) {
        byte b;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        if (z) {
            b = 3;
        } else {
            b = 2;
        }
        li liVar = new li(this, twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.c0 = b;
        twoStepVerificationActivity.e0 = liVar;
        twoStepVerificationActivity.d0 = s1();
        twoStepVerificationActivity.E0(new lea(this, runnable, t11Var, twoStepVerificationActivity));
    }

    public final boolean b1() {
        int i;
        boolean z;
        boolean z2;
        bnc bncVar;
        if (u1() == null) {
            return false;
        }
        z77 z77Var = this.E2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (z77Var != null) {
            gac gacVar = z77Var.k.action;
            if (gacVar instanceof hdc) {
                hdc hdcVar = (hdc) gacVar;
                if (hdcVar.peer != null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean c4 = z77Var.c4();
                if (z77.E0(this.E2.k) == zhf.h(this.a).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int g = ((int) gg7.w1(this.a).r4.N3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date);
                if (((z || (c4 && !z2)) && ((bncVar = hdcVar.peer) == null || !H1(this.a, nth.n(bncVar)))) || hdcVar.converted || hdcVar.convert_stars <= 0 || g <= 0) {
                    return false;
                }
                return true;
            }
        } else {
            etc etcVar = this.C2;
            if (etcVar != null) {
                int g2 = ((int) gg7.w1(this.a).r4.N3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - etcVar.date);
                int i2 = this.a;
                long j = this.R1;
                if (H1(i2, j)) {
                    int i3 = this.C2.flags;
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

    public final void b2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxa.b2():void");
    }

    public final boolean c1() {
        int i;
        nxc B1 = B1();
        if (B1 != null && !B1.crafted && !mz7.p(B1)) {
            if (gg7.w1(this.a).r4.D0.f) {
                wud J2 = J2();
                c[] cVarArr = c.U;
                if (J2 != null) {
                    fwc fwcVar = J2.gift;
                    if ((fwcVar instanceof nxc) && !fwcVar.crafted && TLObject.hasFlag(fwcVar.flags, 65536)) {
                        return true;
                    }
                }
            }
            if (H1(this.a, nth.n(B1.owner_id))) {
                z77 z77Var = this.E2;
                if (z77Var != null) {
                    fac facVar = z77Var.k;
                    if (facVar != null) {
                        gac gacVar = facVar.action;
                        if (gacVar instanceof ldc) {
                            i = ((ldc) gacVar).can_craft_at;
                        } else {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else {
                    etc etcVar = this.C2;
                    if (etcVar != null && (etcVar.gift instanceof nxc)) {
                        i = etcVar.can_craft_at;
                    } else {
                        return false;
                    }
                }
                int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                if (i > 0 && currentTime >= i) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void c2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, yjf yjfVar) {
        String str;
        s8d s8dVar;
        String a0;
        SpannableStringBuilder X2;
        CharSequence M0;
        nxc B1 = B1();
        if (B1 == null) {
            return;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i >= 0) {
            s8d b2 = gg7.w1(i2).b2(Long.valueOf(j));
            str = iif.l(b2);
            s8dVar = b2;
        } else {
            iqb O0 = gg7.w1(i2).O0(Long.valueOf(-j));
            if (O0 == null) {
                str = "";
                s8dVar = O0;
            } else {
                str = O0.title;
                s8dVar = O0;
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(new bxa(getContext(), B1, s8dVar), g2i.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        bwe.X(textView, ave.d5, this.K0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            X2 = spannableStringBuilder;
        } else {
            if (j2 > 0) {
                a0 = rf6.K("Gift2TransferPriceText", (int) j2, ',', s1(), nth.s(j));
            } else {
                a0 = rf6.a0(null, null, 2131749779, s1(), str);
            }
            X2 = pm.X2(a0);
        }
        textView.setText(X2);
        linearLayout.addView(textView, g2i.t(-1, -2, 48, 24, 4, 24, 4));
        mqe mqeVar = new mqe(getContext(), this.K0);
        X0(mqeVar, l0b.i(B1.attributes, vwc.class));
        X0(mqeVar, l0b.i(B1.attributes, twc.class));
        X0(mqeVar, l0b.i(B1.attributes, zwc.class));
        if (!TextUtils.isEmpty(B1.slug) && (B1.flags & 256) != 0) {
            wj0.h();
            mqeVar.g(rf6.M0(2131749251, null), c50.i("~", wj0.f(B1.value_currency, wj0.h().g(B1.value_currency), B1.value_amount, true)), null, null);
        }
        linearLayout.addView(mqeVar, g2i.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        alertDialog$Builder.n(linearLayout);
        if (j2 > 0) {
            M0 = n2b.c1(rf6.a0(null, null, 2131749786, Integer.valueOf((int) j2)));
        } else {
            M0 = rf6.M0(2131749787, null);
        }
        alertDialog$Builder.j(M0, new o62(yjfVar, (byte) 3));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.Y0 = z;
        bfVar.show();
    }

    public final boolean d1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxa.d1():boolean");
    }

    public final void d2(long j, yjf yjfVar) {
        fac facVar;
        long j2;
        etc etcVar = this.C2;
        if (etcVar != null && (etcVar.gift instanceof nxc)) {
            j2 = etcVar.transfer_stars;
        } else {
            z77 z77Var = this.E2;
            if (z77Var != null && (facVar = z77Var.k) != null) {
                gac gacVar = facVar.action;
                if (gacVar instanceof ldc) {
                    ldc ldcVar = (ldc) gacVar;
                    if (ldcVar.gift instanceof nxc) {
                        j2 = ldcVar.transfer_stars;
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
        c2(j, j2, null, true, yjfVar);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.M3;
        vxa vxaVar = this.Z1;
        boolean z = true;
        if (i == i3) {
            if (this.D2 == ((c0b) objArr[1])) {
                axa axaVar = vxaVar.Q;
                if (axaVar == null || !axaVar.m0) {
                    H2();
                }
            }
        } else if (i == ws7.i4) {
            vxaVar.setInWallet((this.j3 == null && this.g3 == null && C2(B1())) ? false : false);
        }
    }

    @Override
    public final void dismiss() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return;
        }
        sh9 sh9Var = this.X2;
        if (sh9Var != null) {
            sh9Var.b();
            this.X2 = null;
        }
        c41.h(this.c);
        lxa lxaVar = this.M2;
        if (lxaVar != null) {
            lxaVar.a();
        }
        super.dismiss();
    }

    public final boolean e1() {
        boolean z;
        ArrayList<xxc> arrayList;
        String A;
        nxc B1;
        bnc bncVar;
        if (this.j3 == null) {
            int i = this.a;
            nxc B12 = B1();
            if (this.g3 == null && !F1(B1()) && ((B1 = B1()) == null || (bncVar = B1.host_id) == null || nth.n(bncVar) != zhf.h(this.a).e())) {
                z = false;
            } else {
                z = true;
            }
            HashMap hashMap = uy7.a;
            if (B12 != null && !TextUtils.isEmpty(B12.gift_address) && !TextUtils.isEmpty(B12.owner_address) && !TextUtils.isEmpty(B12.slug) && !z && B12.offer_min_amount > 0 && (((arrayList = B12.resell_amount) == null || arrayList.isEmpty()) && gg7.w1(i).r4.D0.f)) {
                long n = nth.n(B12.owner_id);
                if ((n == 0 || n != zhf.h(i).e()) && (TextUtils.isEmpty(B12.owner_address) || (A = c.F(i).A()) == null || !c.b(B12.owner_address, A))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e2() {
        y5c u1;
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
        wj5 wj5Var = this.C3;
        if (wj5Var != null) {
            wj5Var.f(true);
            this.C3 = null;
        }
        if (this.d3 == null && (u1 = u1()) != null) {
            z77 z77Var = this.E2;
            long j4 = this.R1;
            if (z77Var != null) {
                gac gacVar = z77Var.k.action;
                if (gacVar instanceof hdc) {
                    hdc hdcVar = (hdc) gacVar;
                    j2 = hdcVar.gift.id;
                    j3 = hdcVar.upgrade_stars;
                    z = hdcVar.name_hidden;
                    TLRPC.TL_textWithEntities tL_textWithEntities = hdcVar.message;
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    j = 0;
                    z3 = hdcVar.peer instanceof snc;
                    str = hdcVar.prepaid_upgrade_hash;
                    if (hdcVar.prepaid_upgrade) {
                        if (nth.n(hdcVar.from_id) != this.E2.d1()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = hdcVar.upgrade_separate;
                    }
                } else {
                    return;
                }
            } else {
                j = 0;
                etc etcVar = this.C2;
                if (etcVar != null) {
                    fwc fwcVar = etcVar.gift;
                    j2 = fwcVar.id;
                    j3 = etcVar.upgrade_stars;
                    if ((fwcVar instanceof mxc) && etcVar.name_hidden) {
                        z = true;
                    } else {
                        z = false;
                    }
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = etcVar.message;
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
                    etc etcVar2 = this.C2;
                    str = etcVar2.prepaid_upgrade_hash;
                    z4 = etcVar2.upgrade_separate;
                } else {
                    return;
                }
            }
            TextView textView = this.u2;
            if (z) {
                if (z3) {
                    i = 2131750278;
                } else {
                    i = 2131750279;
                }
                textView.setText(rf6.M0(i, null));
            } else if (z2) {
                textView.setText(rf6.M0(2131750276, null));
            } else {
                textView.setText(rf6.M0(2131750277, null));
            }
            if (!z && j3 > j && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            xg2 xg2Var = this.t2;
            xg2Var.a(z5, false);
            if (this.s3 != null) {
                if (j3 > j || this.w3 != null) {
                    f2();
                    return;
                }
            } else {
                l0b.v(this.a, false).H(j2, new uua(this, (byte) 2));
            }
            if (j3 <= j && this.w3 == null) {
                this.v3 = true;
                ?? tLMethod = new TLMethod();
                if (!TextUtils.isEmpty(str)) {
                    ?? tLObject = new TLObject();
                    tLObject.hash = str;
                    tLObject.peer = gg7.w1(this.a).n1(j4);
                    tLMethod.invoice = tLObject;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.keep_original_details = xg2Var.a.q;
                    tLObject2.stargift = u1;
                    tLMethod.invoice = tLObject2;
                }
                JSONObject u = cy0.u(this.K0, false);
                if (u != null) {
                    ?? tLObject3 = new TLObject();
                    tLMethod.theme_params = tLObject3;
                    tLObject3.data = u.toString();
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new cwa(this, (byte) 0));
            }
        }
    }

    public final boolean f1() {
        nxc B1 = B1();
        if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
            if (this.g3 != null || I1(B1) || F1(B1) || (mz7.B(B1) && G1(this.a, nth.n(B1.owner_id)))) {
                us usVar = gg7.w1(this.a).r4;
                if (usVar.D0.f) {
                    if (usVar.s.f || usVar.t.f || I1(B1)) {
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

    public final void f2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxa.f2():void");
    }

    public final boolean g1() {
        nxc B1 = B1();
        if (this.g2 && this.H2 && this.G2 != null && B1 != null && B1.resell_amount != null && A1() == zhf.h(this.a).e() && !E1(this.a, B1) && !I1(B1)) {
            return true;
        }
        return false;
    }

    public final void g2() {
        nxc B1 = B1();
        if (!B2() && J2() != null && B1 != null && !TextUtils.isEmpty(B1.slug)) {
            ?? obj = new Object();
            obj.d = rf6.M0(2131749780, null);
            obj.a = true;
            obj.e = new zva(this, r1, (byte) 1);
            Context context = getContext();
            int i = this.a;
            i15 i15Var = new i15(context, i, false, gl0.a(i).b(), null, obj, this.K0);
            i15[] i15VarArr = {i15Var};
            i15Var.show();
        }
    }

    public final void h1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = rf6.M0(2131750144, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131750145, null);
        nxc B1 = B1();
        if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
            alertDialog$Builder.j(rf6.M0(2131747337, null), new pua(this, B1, (byte) 0));
        }
        qp8.z(null, 2131752532, alertDialog$Builder, null);
    }

    public final void h2(ArrayList arrayList, int i, av6 av6Var) {
        if (i >= arrayList.size()) {
            return;
        }
        nxc nxcVar = (nxc) arrayList.get(i);
        hp2 hp2Var = new hp2(this, arrayList, i, av6Var, (byte) 7);
        av6 av6Var2 = new av6(this, nxcVar, av6Var, (byte) 15);
        int i2 = this.a;
        c F = c.F(i2);
        long e = zhf.h(i2).e();
        jua juaVar = new jua(hp2Var, av6Var2, (byte) 9);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gg7.w1(i2).n1(e);
        tLMethod.slug = nxcVar.slug;
        ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new mc((byte) 0), new q95(this, juaVar, F, i2, e, nxcVar, hp2Var, av6Var2));
    }

    public final void i1(long j, drd drdVar, long j2, t11 t11Var, i15 i15Var) {
        boolean z;
        wud J2 = J2();
        nxc B1 = B1();
        if (J2 != null && B1 != null && !TextUtils.isEmpty(B1.slug)) {
            if (this.g3 != null) {
                z = true;
            } else {
                z = false;
            }
            String s1 = s1();
            t11Var.d();
            kva kvaVar = new kva(this, j2, t11Var, j, B1, J2, i15Var, z, s1);
            if (drdVar != null) {
                kvaVar.a(drdVar);
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.peer = gg7.w1(this.a).n1(j);
            tLMethod.slug = B1.slug;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new mc((byte) 0), new tv0(this, t11Var, i15Var, kvaVar, (byte) 15));
        }
    }

    @Override
    public j41 j() {
        return new j41(this.m2, this.K0);
    }

    public final void j1(long j, yjf yjfVar) {
        fac facVar;
        long n;
        long j2;
        y5c u1 = u1();
        if (u1 != null) {
            etc etcVar = this.C2;
            if (etcVar != null && (etcVar.gift instanceof nxc)) {
                j2 = etcVar.transfer_stars;
                n = this.R1;
            } else {
                z77 z77Var = this.E2;
                if (z77Var != null && (facVar = z77Var.k) != null) {
                    gac gacVar = facVar.action;
                    if (gacVar instanceof ldc) {
                        ldc ldcVar = (ldc) gacVar;
                        n = nth.n(ldcVar.gift.owner_id);
                        j2 = ldcVar.transfer_stars;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            long j3 = n;
            if (j2 <= 0) {
                ?? tLMethod = new TLMethod();
                tLMethod.stargift = u1;
                tLMethod.to_id = gg7.w1(this.a).n1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ws6(this, yjfVar, j, j3, (byte) 2));
                return;
            }
            l0b v = l0b.v(this.a, false);
            if (!v.e) {
                v.o(new a69(this, v, j, yjfVar, (byte) 3));
                return;
            }
            ?? tLObject = new TLObject();
            tLObject.stargift = u1;
            tLObject.to_id = gg7.w1(this.a).n1(j);
            ?? tLMethod2 = new TLMethod();
            tLMethod2.invoice = tLObject;
            JSONObject u = cy0.u(this.K0, false);
            if (u != null) {
                ?? tLObject2 = new TLObject();
                tLMethod2.theme_params = tLObject2;
                tLObject2.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, new fe5(this, (s2c) tLObject, j, j3, yjfVar));
        }
    }

    public final SpannableStringBuilder j2(bnc bncVar) {
        if (bncVar != null) {
            String q = nth.q(gg7.w1(this.a).f2(nth.n(bncVar)));
            if (!TextUtils.isEmpty(q)) {
                return pm.S2(rf6.a0(null, null, 2131749920, c50.i("@", q)), -1, 0, new tua(this, q, (byte) 2), null);
            }
        }
        return null;
    }

    @Override
    public final void k0() {
        wj5 wj5Var = this.C3;
        if (wj5Var != null) {
            wj5Var.f(true);
            this.C3 = null;
        }
    }

    public final void k1() {
        y5c u1;
        long j;
        k61 k61Var = this.e2;
        if (!k61Var.U && (u1 = u1()) != null) {
            z77 z77Var = this.E2;
            String str = null;
            long j2 = 0;
            if (z77Var != null) {
                gac gacVar = z77Var.k.action;
                if (gacVar instanceof hdc) {
                    hdc hdcVar = (hdc) gacVar;
                    j = hdcVar.upgrade_stars;
                    if (j <= 0) {
                        str = hdcVar.prepaid_upgrade_hash;
                    }
                } else {
                    return;
                }
            } else {
                etc etcVar = this.C2;
                if (etcVar != null) {
                    j = etcVar.upgrade_stars;
                    if (j <= 0) {
                        str = etcVar.prepaid_upgrade_hash;
                    }
                } else {
                    return;
                }
            }
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0 || this.w3 != null) {
                k61Var.setLoading(true);
                xg2 xg2Var = this.t2;
                if (i > 0) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.keep_original_details = xg2Var.a.q;
                    tLMethod.stargift = u1;
                    ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new boa(this, u1, (byte) 4));
                    return;
                }
                int i2 = 0;
                l0b v = l0b.v(this.a, false);
                if (!v.e) {
                    v.o(new jua(this, v, (byte) 5));
                    return;
                }
                ?? tLMethod2 = new TLMethod();
                tLMethod2.form_id = this.w3.form_id;
                if (!TextUtils.isEmpty(str)) {
                    ?? tLObject = new TLObject();
                    tLObject.hash = str;
                    tLObject.peer = gg7.w1(this.a).n1(this.R1);
                    tLMethod2.invoice = tLObject;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.keep_original_details = xg2Var.a.q;
                    tLObject2.stargift = u1;
                    tLMethod2.invoice = tLObject2;
                }
                ArrayList<i9c> arrayList = this.w3.invoice.prices;
                int size = arrayList.size();
                while (i2 < size) {
                    i9c i9cVar = arrayList.get(i2);
                    i2++;
                    j2 += i9cVar.amount;
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, new lu0(this, str, u1, j2, (byte) 6));
            }
        }
    }

    public final SpannableStringBuilder k2(fwc fwcVar) {
        if (fwcVar != null && !(fwcVar instanceof nxc)) {
            return j2(fwcVar.released_by);
        }
        return null;
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            F(ave.b5);
            vxa vxaVar = this.Z1;
            if (vxaVar != null) {
                vxaVar.l();
            }
            fn2 fn2Var = this.e3;
            if (fn2Var != null) {
                Drawable drawable = fn2Var.c;
                if (drawable instanceof wxa) {
                    ((wxa) drawable).d.setColor(ave.u0(ave.xi, this.K0));
                    k61 k61Var = this.e2;
                    if (k61Var != null) {
                        k61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void m2(defpackage.z77 r60, defpackage.d0b r61) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxa.m2(z77, d0b):void");
    }

    public final void n1() {
        int i;
        int i2;
        ?? r10;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        mqe mqeVar;
        boolean z3;
        int i5;
        ?? r102;
        mqe mqeVar2;
        int i6;
        BigDecimal stripTrailingZeros;
        String format;
        String str;
        this.n3 = null;
        mqe mqeVar3 = this.c2;
        mqeVar3.removeAllViews();
        nz7 c = nz7.c(this.j3);
        if (c != null) {
            i = 0;
        } else {
            i = 8;
        }
        LinearLayout linearLayout = this.k3;
        linearLayout.setVisibility(i);
        if (c != null) {
            long j = c.e;
            int i7 = c.j;
            byte b = c.a;
            long j2 = c.g;
            long j3 = c.f;
            long abs = Math.abs(j);
            SpannableStringBuilder w = c.w(c.u(abs, false), 0.75f);
            int i8 = (abs > 0L ? 1 : (abs == 0L ? 0 : -1));
            if (i8 != 0) {
                if (j > 0) {
                    str = "+";
                } else {
                    str = "–";
                }
                w.insert(0, (CharSequence) str);
            }
            if (j > 0) {
                i3 = ave.dk;
            } else {
                i3 = ave.A6;
            }
            w.setSpan(new ForegroundColorSpan(ave.u0(i3, this.K0)), 0, w.length(), 33);
            if (b != 9 && b != 4) {
                z = false;
            } else {
                z = true;
            }
            if (i8 != 0 && !z) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            linearLayout.setVisibility(i4);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c.r("GramCapital", w, 2131749178));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, w);
            int length = w.length() + indexOf;
            if (indexOf > 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), 0, indexOf, 33);
            }
            if (indexOf >= 0 && length < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), length, spannableStringBuilder.length(), 33);
            }
            this.l3.setText(spannableStringBuilder);
            this.m3.setText(c.F(this.a).s(abs, false));
            if (b != 0 && b != 1 && b != 2) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (b == 0 && j3 > 0 && j2 > 0) {
                mqeVar = mqeVar3;
                mqeVar.g(rf6.M0(2131749394, null), mz7.l(j3), null, null);
            } else {
                mqeVar = mqeVar3;
                if (z2 && j3 > 0) {
                    mqeVar.g(rf6.M0(2131749396, null), mz7.l(j3), null, null);
                }
            }
            if (z2 && j2 > 0) {
                CharSequence l = mz7.l(j2);
                if (j3 > 0) {
                    double d = (j2 * 100.0d) / j3;
                    StringBuilder sb = new StringBuilder();
                    if (Math.abs(d - Math.round(d)) < 0.05d) {
                        format = String.valueOf(Math.round(d));
                    } else {
                        format = String.format(Locale.US, "%.1f", Double.valueOf(d));
                    }
                    SpannableString spannableString = new SpannableString(zo6.o("(", c50.k(sb, format, "%"), ")"));
                    spannableString.setSpan(new nq4(ave.t6, this.K0), 0, spannableString.length(), 33);
                    l = TextUtils.concat(l, " ", spannableString);
                }
                mqeVar.g(rf6.M0(2131749436, null), l, null, null);
            }
            long j4 = this.j3.fee;
            if (j4 != 0) {
                long abs2 = Math.abs(j4);
                StringBuilder sb2 = new StringBuilder("⭐️ ");
                BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                if (movePointLeft.signum() == 0) {
                    stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
                } else {
                    stripTrailingZeros = movePointLeft.stripTrailingZeros();
                }
                sb2.append(stripTrailingZeros.toPlainString());
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n2b.j1(true, sb2.toString(), 0.8f, null));
                CharSequence s = c.F(this.a).s(abs2, true);
                if (!TextUtils.isEmpty(s)) {
                    int length2 = spannableStringBuilder2.length();
                    spannableStringBuilder2.append((CharSequence) " ~").append(s);
                    spannableStringBuilder2.setSpan(new nq4(ave.t6, this.K0), length2, spannableStringBuilder2.length(), 33);
                }
                mqeVar.g(rf6.M0(2131749399, null), spannableStringBuilder2, null, null);
            }
            if (b == 9) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((b == 3 || z3) && j3 > 0) {
                if (z3) {
                    i5 = 2131749398;
                } else {
                    i5 = 2131749396;
                }
                r102 = 0;
                mqeVar.g(rf6.M0(i5, null), mz7.l(j3), null, null);
            } else {
                r102 = 0;
            }
            if (z3 && c.i > 0) {
                mqeVar.g(rf6.M0(2131749397, r102), mz7.m(c.i), r102, r102);
            }
            if (b == 5 && i7 > 0) {
                mqeVar.g(rf6.M0(2131749400, r102), o1(i7), r102, r102);
            }
            if (b == 6 && c.k) {
                mqeVar.g(rf6.M0(2131749402, r102), mz7.l(c.h), r102, r102);
            }
            String str2 = c.l;
            if (str2 != null && (i6 = c.m) != 0) {
                mqeVar2 = mqeVar;
                V0(mqeVar2, rf6.M0(i6, r102), str2, 14.0f, 2.0f, this.K0).setOnClickListener(new lua(this, str2, (byte) 1));
            } else {
                mqeVar2 = mqeVar;
            }
            if (this.j3.date != 0) {
                mqeVar2.g(rf6.M0(2131742550, null), o1(this.j3.date), null, null);
                return;
            }
            return;
        }
        long e = zhf.h(this.a).e();
        if (this.j3.incoming) {
            i2 = 2131742400;
        } else {
            i2 = 2131742425;
        }
        this.c2.o(rf6.M0(i2, null), this.a, e, new kua(this, e, (byte) 5));
        long abs3 = Math.abs(this.j3.fee);
        if (abs3 > 0) {
            TextView textView = new TextView(getContext());
            textView.setGravity(16);
            textView.setIncludeFontPadding(false);
            textView.setTextSize(1, 14.0f);
            bwe.X(textView, ave.A6, this.K0);
            textView.setText(wzf.w0(this.a, abs3, this.K0));
            r10 = 0;
            mqeVar3.d(textView, rf6.M0(2131742526, null));
        } else {
            r10 = 0;
        }
        if (this.j3.date != 0) {
            mqeVar3.g(rf6.M0(2131742550, r10), rf6.Q(this.j3.date), r10, r10);
        }
    }

    public final void n2(defpackage.etc r36, defpackage.d0b r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxa.n2(etc, d0b):void");
    }

    public final void o2(defpackage.nxc r45, boolean r46, org.telegram.tgnet.TLObject r47, org.telegram.tgnet.TLRPC.TL_textWithEntities r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxa.o2(nxc, boolean, org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_textWithEntities):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.a).b(this, ws7.M3);
        ws7.f(this.a).b(this, ws7.i4);
    }

    @Override
    public final void onBackPressed() {
        vxa vxaVar;
        axa axaVar;
        if (this.c3.c(4) && (vxaVar = this.Z1) != null && (axaVar = vxaVar.Q) != null) {
            if (axaVar.m0) {
                return;
            }
            if (axaVar.n0) {
                super.onBackPressed();
                return;
            }
        }
        if (!this.x2 && this.c3.b > 0 && !this.e2.U && !this.r3) {
            z77 z77Var = this.E2;
            if (z77Var != null) {
                m2(z77Var, null);
            } else {
                etc etcVar = this.C2;
                if (etcVar != null) {
                    n2(etcVar, this.D2);
                } else {
                    nxc nxcVar = this.G2;
                    if (nxcVar != null) {
                        p2(this.F2, nxcVar, this.D2);
                    }
                }
            }
            E2(0, true, null);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.a).n(this, ws7.M3);
        ws7.f(this.a).n(this, ws7.i4);
    }

    public final int p1() {
        if (this.c3.d(1)) {
            return this.p2.getMeasuredHeight();
        }
        if (this.c3.d(2)) {
            return this.y2.getMeasuredHeight();
        }
        if (this.c3.d(3)) {
            return this.A2.getMeasuredHeight();
        }
        if (this.c3.d(4)) {
            return 0;
        }
        return this.a2.getMeasuredHeight();
    }

    public final void p2(String str, nxc nxcVar, d0b d0bVar) {
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        float f2;
        lxa lxaVar;
        nxc nxcVar2;
        this.F2 = str;
        this.G2 = nxcVar;
        this.D2 = d0bVar;
        if (this.j3 == null && nxcVar.resell_amount != null && !G1(this.a, nth.n(nxcVar.owner_id)) && !E1(this.a, nxcVar) && !I1(nxcVar)) {
            z = true;
        } else {
            z = false;
        }
        this.H2 = z;
        if (!this.N2 && (lxaVar = this.M2) != null && lxaVar.o && (nxcVar2 = lxaVar.l) != null && nxcVar2.id != nxcVar.id) {
            lxaVar.a();
            this.M2 = null;
            vxa vxaVar = this.Z1;
            vxaVar.b.setAlpha(1.0f);
            vxaVar.c.setAlpha(0.0f);
        }
        this.Y1.a(this.a, this.C2);
        o2(nxcVar, false, null, null);
        String str2 = nxcVar.owner_address;
        String str3 = nxcVar.gift_address;
        if (nxcVar.host_id != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        TL_wallet.walletTransaction wallettransaction = this.j3;
        int i = 8;
        aa6 aa6Var = this.b2;
        if (wallettransaction == null && z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            f = 0.66f;
            aa6Var.setText(pm.J2(pm.S2(rf6.M0(2131750059, null), -1, 0, new tua(this, str3, (byte) 3), null), true, pm.M(2.6666667f), pm.M(0.66f)));
            aa6Var.setVisibility(0);
            bwe.X(aa6Var, ave.k5, this.K0);
        } else {
            f = 0.66f;
            aa6Var.setVisibility(8);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.j3;
        aa6 aa6Var2 = this.d2;
        if (wallettransaction2 == null && !z2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            aa6Var2.setText(pm.J2(pm.S2(rf6.M0(2131750059, null), -1, 0, new tua(this, str3, (byte) 4), null), true, pm.M(2.6666667f), pm.M(f)));
            aa6Var2.setVisibility(0);
        } else {
            aa6Var2.setVisibility(8);
        }
        I2();
        if (this.H2) {
            q2(nxcVar);
            this.e2.setOnClickListener(new mua(this, (byte) 9));
        }
        boolean g1 = g1();
        k61 k61Var = this.f2;
        if (k61Var.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 != g1) {
            if (g1) {
                i = 0;
            }
            k61Var.setVisibility(i);
            kwa kwaVar = this.a2;
            int paddingLeft = kwaVar.getPaddingLeft();
            int paddingTop = kwaVar.getPaddingTop();
            int paddingRight = kwaVar.getPaddingRight();
            if (g1) {
                f2 = 124.0f;
            } else {
                f2 = 68.0f;
            }
            kwaVar.setPadding(paddingLeft, paddingTop, paddingRight, pm.M(f2));
        }
        if (this.f3) {
            E2(0, false, null);
            this.l1.m0(1);
            this.f3 = false;
        }
        H2();
    }

    public final long q1() {
        bnc bncVar;
        z77 z77Var = this.E2;
        if (z77Var != null) {
            fac facVar = z77Var.k;
            if (facVar != null) {
                gac gacVar = facVar.action;
                if (gacVar instanceof hdc) {
                    bnc bncVar2 = ((hdc) gacVar).peer;
                    if (bncVar2 != null) {
                        return nth.n(bncVar2);
                    }
                    if (z77Var.c4()) {
                        return z77.E0(this.E2.k);
                    }
                    return zhf.h(this.a).e();
                } else if (gacVar instanceof ldc) {
                    ldc ldcVar = (ldc) gacVar;
                    fwc fwcVar = ldcVar.gift;
                    if ((fwcVar instanceof nxc) && (bncVar = fwcVar.owner_id) != null) {
                        return nth.n(bncVar);
                    }
                    bnc bncVar3 = ldcVar.peer;
                    if (bncVar3 != null) {
                        return nth.n(bncVar3);
                    }
                    return 0L;
                } else {
                    return 0L;
                }
            }
            return 0L;
        }
        etc etcVar = this.C2;
        if (etcVar != null) {
            fwc fwcVar2 = etcVar.gift;
            if (fwcVar2 instanceof nxc) {
                return nth.n(((nxc) fwcVar2).owner_id);
            }
            return this.R1;
        }
        nxc nxcVar = this.G2;
        if (nxcVar != null) {
            return nth.n(nxcVar.owner_id);
        }
        return 0L;
    }

    public final void q2(nxc nxcVar) {
        wk c = roe.c(nxcVar, xk.a);
        boolean z = nxcVar.resale_ton_only;
        xk xkVar = xk.b;
        CharSequence charSequence = null;
        k61 k61Var = this.e2;
        if (z) {
            k61Var.i(n2b.B1(n2b.e1(rf6.a0(null, null, 2131745674, roe.c(nxcVar, xkVar).d()), true), true), !this.f3, true);
            if (!mz7.p(nxcVar)) {
                charSequence = n2b.c1(rf6.H(',', "ResellGiftBuyEq", (int) c.a()));
            }
            k61Var.g(charSequence, !this.f3);
            return;
        }
        k61Var.i(n2b.c1(rf6.H(',', "ResellGiftBuy", (int) c.a())), !this.f3, true);
        wk c2 = roe.c(nxcVar, xkVar);
        if (c2 != null && c2.b > 0 && mz7.g(this.a, nxcVar, A1())) {
            charSequence = n2b.B1(n2b.e1(rf6.a0(null, null, 2131745675, c2.d()), true), true);
        }
        k61Var.g(charSequence, !this.f3);
    }

    public final fwc r1() {
        z77 z77Var = this.E2;
        if (z77Var != null) {
            fac facVar = z77Var.k;
            if (facVar == null) {
                return null;
            }
            gac gacVar = facVar.action;
            if (gacVar instanceof hdc) {
                return ((hdc) gacVar).gift;
            }
            if (gacVar instanceof ldc) {
                return ((ldc) gacVar).gift;
            }
        } else {
            etc etcVar = this.C2;
            if (etcVar != null) {
                return etcVar.gift;
            }
            nxc nxcVar = this.G2;
            if (nxcVar != null) {
                return nxcVar;
            }
        }
        return null;
    }

    public final void r2() {
        vxa vxaVar = this.Z1;
        vxaVar.S = true;
        kwa kwaVar = this.a2;
        kwaVar.setPadding(kwaVar.getPaddingLeft(), pm.M(18.0f), kwaVar.getPaddingRight(), kwaVar.getPaddingBottom());
        mqe mqeVar = this.c2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mqeVar.getLayoutParams();
        marginLayoutParams.bottomMargin = pm.M(9.33f);
        mqeVar.setLayoutParams(marginLayoutParams);
        vxaVar.d[0].setOnClickListener(new mua(this, (byte) 0));
        aa6 aa6Var = vxaVar.H[0];
        if (aa6Var != null) {
            aa6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final String s1() {
        fwc r1 = r1();
        if (r1 instanceof nxc) {
            nxc nxcVar = (nxc) r1;
            StringBuilder sb = new StringBuilder();
            sb.append(nxcVar.title);
            sb.append(" #");
            return zo6.m(nxcVar.num, ',', sb);
        }
        return "";
    }

    public final void s2(nxc nxcVar, boolean z) {
        if (z) {
            ?? tLObject = new TLObject();
            tLObject.user_id = zhf.h(this.a).e();
            nxcVar.host_id = tLObject;
            nxcVar.flags |= 4096;
        } else {
            nxcVar.host_id = null;
            nxcVar.flags &= -4097;
        }
        this.Z1.setWalletDisplayed(z);
        I2();
    }

    @Override
    public final void show() {
        z77 z77Var;
        fac facVar;
        String str;
        if (gg7.w1(this.a).B2()) {
            rzg.b(this.a);
            return;
        }
        wud wudVar = this.g3;
        if (wudVar != null && (str = this.F2) != null && this.G2 != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new z78((ss7) this, (Object) wudVar, str, (byte) 21));
        }
        if (this.F2 != null && this.G2 == null) {
            bf bfVar = new bf(3, null, getContext());
            bfVar.r(500L);
            ?? tLMethod2 = new TLMethod();
            tLMethod2.slug = this.F2;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, new boa(this, bfVar, (byte) 3));
        } else if (this.C2 == null && (z77Var = this.E2) != null && (facVar = z77Var.k) != null) {
            gac gacVar = facVar.action;
            if (gacVar instanceof hdc) {
                hdc hdcVar = (hdc) gacVar;
                if (hdcVar.upgraded) {
                    if (hdcVar.upgrade_msg_id != 0) {
                        bf bfVar2 = new bf(3, null, getContext());
                        bfVar2.r(500L);
                        zae zaeVar = new zae();
                        zaeVar.id.add(gg7.l1(hdcVar.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(zaeVar, new z78(this, hdcVar, bfVar2, (byte) 20));
                        return;
                    } else if (u1() != null) {
                        bf bfVar3 = new bf(3, null, getContext());
                        bfVar3.r(500L);
                        l0b.v(this.a, false).J(u1(), new li9(this, bfVar3, (byte) 14));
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
        pm.t3(this, 0, false, null);
    }

    public final void t2(boolean z) {
        int i;
        Object obj;
        r15 r15Var;
        r15 r15Var2;
        r15 r15Var3;
        int w1 = w1();
        if (w1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + w1;
            int i3 = this.T2;
            if (i3 >= 0 && (!z ? i3 < w1 : i3 > w1)) {
                i2 = i3;
            }
            d0b d0bVar = this.D2;
            if (d0bVar != null && i2 >= 0 && i2 < d0bVar.e()) {
                obj = this.D2.get(i2);
            } else {
                obj = null;
            }
            if (obj != null) {
                if (z) {
                    r15Var = this.X1;
                } else {
                    r15Var = this.W1;
                }
                if (r15Var != null) {
                    if (obj instanceof etc) {
                        if (z) {
                            r15Var3 = this.X1;
                        } else {
                            r15Var3 = this.W1;
                        }
                        if (l1(r15Var3.C2, (etc) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof nxc) {
                        if (z) {
                            r15Var2 = this.X1;
                        } else {
                            r15Var2 = this.W1;
                        }
                        if (m1(r15Var2.G2, (nxc) obj)) {
                            return;
                        }
                    }
                }
                r15 r15Var4 = new r15(this, getContext(), this.a, this.R1, this.K0, this.S1.getRootView());
                if (this.Z1.S) {
                    r15Var4.r2();
                }
                sg9 sg9Var = this.Q2;
                if (sg9Var != null) {
                    r15Var4.Q2 = sg9Var;
                }
                if (this.g2) {
                    r15Var4.g2 = true;
                }
                if (obj instanceof etc) {
                    r15Var4.n2((etc) obj, this.D2);
                } else if (obj instanceof nxc) {
                    nxc nxcVar = (nxc) obj;
                    r15Var4.p2(nxcVar.slug, nxcVar, this.D2);
                }
                pm.F2(r15Var4.b);
                if (z) {
                    this.X1 = r15Var4;
                } else {
                    this.W1 = r15Var4;
                }
            }
        }
    }

    public final y5c u1() {
        fac facVar;
        long E0;
        fac facVar2;
        long E02;
        fac facVar3;
        long j = this.R1;
        if (j < 0) {
            ?? tLObject = new TLObject();
            tLObject.peer = gg7.w1(this.a).n1(j);
            z77 z77Var = this.E2;
            if (z77Var != null && (facVar3 = z77Var.k) != null) {
                gac gacVar = facVar3.action;
                if (gacVar instanceof hdc) {
                    hdc hdcVar = (hdc) gacVar;
                    if ((hdcVar.flags & 4096) == 0) {
                        return null;
                    }
                    tLObject.saved_id = hdcVar.saved_id;
                    return tLObject;
                } else if (!(gacVar instanceof ldc)) {
                    return null;
                } else {
                    ldc ldcVar = (ldc) gacVar;
                    if ((ldcVar.flags & 128) == 0) {
                        return null;
                    }
                    tLObject.saved_id = ldcVar.saved_id;
                    return tLObject;
                }
            }
            etc etcVar = this.C2;
            if (etcVar != null) {
                if ((etcVar.flags & 2048) == 0) {
                    return null;
                }
                tLObject.saved_id = etcVar.saved_id;
                return tLObject;
            } else if (this.G2 != null && !TextUtils.isEmpty(this.F2)) {
                ?? tLObject2 = new TLObject();
                tLObject2.slug = this.F2;
                return tLObject2;
            } else {
                return tLObject;
            }
        }
        z77 z77Var2 = this.E2;
        if (z77Var2 != null && (facVar2 = z77Var2.k) != null) {
            gac gacVar2 = facVar2.action;
            if ((gacVar2 instanceof hdc) && (gacVar2.flags & 4096) != 0) {
                hdc hdcVar2 = (hdc) gacVar2;
                ?? tLObject3 = new TLObject();
                gg7 w1 = gg7.w1(this.a);
                bnc bncVar = hdcVar2.peer;
                if (bncVar != null) {
                    E02 = nth.n(bncVar);
                } else {
                    E02 = z77.E0(this.E2.k);
                }
                tLObject3.peer = w1.n1(E02);
                tLObject3.saved_id = hdcVar2.saved_id;
                return tLObject3;
            }
        }
        if (z77Var2 != null && (facVar = z77Var2.k) != null) {
            gac gacVar3 = facVar.action;
            if ((gacVar3 instanceof ldc) && (gacVar3.flags & 128) != 0) {
                ldc ldcVar2 = (ldc) gacVar3;
                ?? tLObject4 = new TLObject();
                gg7 w12 = gg7.w1(this.a);
                bnc bncVar2 = ldcVar2.peer;
                if (bncVar2 != null) {
                    E0 = nth.n(bncVar2);
                } else {
                    E0 = z77.E0(this.E2.k);
                }
                tLObject4.peer = w12.n1(E0);
                tLObject4.saved_id = ldcVar2.saved_id;
                return tLObject4;
            }
        }
        ?? tLObject5 = new TLObject();
        z77 z77Var3 = this.E2;
        if (z77Var3 != null) {
            fac facVar4 = z77Var3.k;
            if (facVar4 != null) {
                gac gacVar4 = facVar4.action;
                if ((gacVar4 instanceof hdc) && (gacVar4.flags & 32768) != 0) {
                    tLObject5.msg_id = ((hdc) gacVar4).gift_msg_id;
                    return tLObject5;
                }
            }
            tLObject5.msg_id = z77Var3.j1();
            return tLObject5;
        }
        etc etcVar2 = this.C2;
        if (etcVar2 != null) {
            tLObject5.msg_id = etcVar2.msg_id;
            return tLObject5;
        } else if (this.G2 != null && !TextUtils.isEmpty(this.F2)) {
            ?? tLObject6 = new TLObject();
            tLObject6.slug = this.F2;
            return tLObject6;
        } else {
            return tLObject5;
        }
    }

    public final void u2() {
        nxc B1 = B1();
        if (B1 == null) {
            return;
        }
        bnc bncVar = B1.owner_id;
        if (bncVar == null) {
            bncVar = B1.host_id;
        }
        long n = nth.n(bncVar);
        StringBuilder sb = new StringBuilder();
        sb.append(B1.title);
        sb.append(" #");
        this.z2.setText(rf6.a0(null, null, 2131749699, zo6.m(B1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131749701, null));
        if (n == zhf.h(this.a).e() && !zhf.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            fn2 fn2Var = this.Y2;
            if (fn2Var == null) {
                fn2Var = new fn2(2131232258, 0);
                this.Y2 = fn2Var;
            }
            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        k61 k61Var = this.e2;
        k61Var.i(spannableStringBuilder, true, true);
        k61Var.g(null, true);
        k61Var.setOnClickListener(new mua(this, (byte) 6));
        this.Z1.setWearPreview(gg7.w1(this.a).f2(n));
        E2(2, false, null);
        this.x2 = true;
    }

    public final String v1() {
        fwc r1 = r1();
        if ((r1 instanceof nxc) && r1.slug != null) {
            return gg7.w1(this.a).S2 + "/nft/" + r1.slug;
        }
        return null;
    }

    public final void v2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, new j63(), getContext());
        String M0 = rf6.M0(2131749618, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(rf6.M0(2131749620, null));
        c50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public final int w1() {
        int indexOf;
        d0b d0bVar = this.D2;
        if (d0bVar != null) {
            etc etcVar = this.C2;
            if (etcVar != null) {
                indexOf = d0bVar.indexOf(etcVar);
            } else {
                nxc nxcVar = this.G2;
                if (nxcVar != null) {
                    indexOf = d0bVar.indexOf(nxcVar);
                } else {
                    return -1;
                }
            }
            if (indexOf >= 0) {
                return indexOf;
            }
            fwc r1 = r1();
            for (int i = 0; i < this.D2.e(); i++) {
                Object obj = this.D2.get(i);
                if (obj instanceof etc) {
                    etc etcVar2 = this.C2;
                    if (etcVar2 != null) {
                        if (l1(etcVar2, (etc) obj)) {
                            return i;
                        }
                    }
                    if (r1 != null) {
                        fwc fwcVar = ((etc) obj).gift;
                        if (r1 != fwcVar) {
                            if ((r1 instanceof nxc) && (fwcVar instanceof nxc) && r1.id == fwcVar.id) {
                            }
                        }
                        return i;
                    }
                    continue;
                } else {
                    if ((obj instanceof nxc) && m1(this.G2, (nxc) obj)) {
                        return i;
                    }
                }
            }
            return -1;
        }
        return -1;
    }

    public final void w2(CharSequence charSequence) {
        nxc B1 = B1();
        y5c u1 = u1();
        if (u1 != null && B1 != null) {
            ?? tLObject = new TLObject();
            tLObject.stargift = u1;
            ?? tLMethod = new TLMethod();
            tLMethod.invoice = tLObject;
            JSONObject u = cy0.u(this.K0, false);
            if (u != null) {
                ?? tLObject2 = new TLObject();
                tLMethod.theme_params = tLObject2;
                tLObject2.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new gv0(this, charSequence, B1, (Object) tLObject, (byte) 21));
        }
    }

    public final etc x1(boolean z) {
        int i;
        Object obj;
        int w1 = w1();
        if (w1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + w1;
            int i3 = this.T2;
            if (i3 >= 0 && (!z ? i3 < w1 : i3 > w1)) {
                i2 = i3;
            }
            d0b d0bVar = this.D2;
            if (d0bVar != null && i2 >= 0 && i2 < d0bVar.e()) {
                obj = this.D2.get(i2);
            } else {
                obj = null;
            }
            if (obj instanceof etc) {
                return (etc) obj;
            }
        }
        return null;
    }

    public final void x2() {
        nxc B1 = B1();
        Context context = getContext();
        new x05(this.a, nth.n(B1.owner_id), new rua(this, (byte) 4), B1, this.K0, context).show();
    }

    public final nxc y1(boolean z) {
        int i;
        Object obj;
        int w1 = w1();
        if (w1 >= 0) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = i + w1;
            int i3 = this.T2;
            if (i3 >= 0 && (!z ? i3 < w1 : i3 > w1)) {
                i2 = i3;
            }
            d0b d0bVar = this.D2;
            if (d0bVar != null && i2 >= 0 && i2 < d0bVar.e()) {
                obj = this.D2.get(i2);
            } else {
                obj = null;
            }
            if (obj instanceof nxc) {
                return (nxc) obj;
            }
        }
        return null;
    }

    public final void y2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        h61 h61Var;
        float primaryHorizontal;
        int i;
        wj5 wj5Var = this.C3;
        if ((wj5Var == null || !wj5Var.c0 || this.D3 != view) && view != null) {
            if (z) {
                if (view instanceof kpa) {
                    kpa kpaVar = (kpa) view;
                    primaryHorizontal = (kpaVar.getRightDrawableWidth() / 2.0f) + kpaVar.getRightDrawableX();
                } else {
                    return;
                }
            } else {
                if (view instanceof TextView) {
                    layout = ((TextView) view).getLayout();
                } else if (view instanceof kpa) {
                    layout = ((kpa) view).getLayout();
                } else {
                    return;
                }
                if (layout != null) {
                    CharSequence text = layout.getText();
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        h61[] h61VarArr = (h61[]) spanned.getSpans(0, spanned.length(), h61.class);
                        if (h61VarArr != null && h61VarArr.length > 0) {
                            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(h61VarArr[h61VarArr.length - 1])) + view.getPaddingLeft() + (h61Var.a() / 2.0f);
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
            nwa nwaVar = this.S1;
            nwaVar.getLocationOnScreen(iArr);
            int[] iArr2 = {iArr2[0] - iArr[0], iArr2[1] - iArr[1]};
            wj5 wj5Var2 = this.C3;
            if (wj5Var2 != null) {
                wj5Var2.f(true);
                this.C3 = null;
            }
            wj5 wj5Var3 = new wj5(getContext(), 3);
            wj5Var3.r(!z);
            wj5Var3.v(charSequence);
            wj5Var3.q(0.0f, (iArr2[0] + primaryHorizontal) - (pm.M(16.0f) + this.v0));
            float M = (iArr2[1] - pm.M(100.0f)) - (view.getHeight() / 2.0f);
            if (z) {
                i = 18;
            } else {
                i = 0;
            }
            wj5Var3.setTranslationY(M + pm.M(i + 4.33f));
            wj5Var3.d = 3000L;
            wj5Var3.setPadding(pm.M(16.0f) + this.v0, 0, pm.M(16.0f) + this.v0, 0);
            wj5Var3.u0 = new pi(wj5Var3, (byte) 8);
            wj5Var3.y();
            nwaVar.addView(wj5Var3, g2i.c(100.0f, -1));
            this.C3 = wj5Var3;
            this.D3 = view;
        }
    }

    @Override
    public final boolean z() {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    public final void z2() {
        nxc B1 = B1();
        Context context = getContext();
        new qz7(this.a, nth.n(B1.owner_id), new rua(this, (byte) 2), B1, this.K0, context).show();
    }
}
