package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class y75 implements jic {
    public final byte a = 4;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public y75(pd pdVar, jic jicVar, f43 f43Var, Context context, int i) {
        this.d = pdVar;
        this.e = jicVar;
        this.f = f43Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        s85 s85Var;
        int i;
        boolean z;
        int i2;
        ViewGroup viewGroup;
        final int i3;
        CharSequence V;
        int i4;
        int i5;
        String str;
        int i6;
        String M0;
        int i7;
        int i8;
        int i9;
        TL_wallet.tonConnectSession tonconnectsession;
        e S;
        byte b = this.a;
        int i10 = this.b;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        int i11 = 0;
        switch (b) {
            case 0:
                Context context = (Context) obj6;
                c cVar = (c) obj5;
                stb stbVar = (stb) obj4;
                final u96 u96Var = (u96) obj3;
                final o85 o85Var = (o85) obj;
                String str2 = (String) obj2;
                if (o85Var != null) {
                    int i12 = o85Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = o85Var.a;
                    String str3 = o85Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || mka.v || mka.A || ygc.t0 != i10) {
                            cVar.g.u(o85Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final s85 s85Var2 = c.D(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(o85Var.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            vo7 vo7Var = new vo7(context, stbVar, new View[0]);
                            vo7Var.z0(xtb.v0(xtb.a7, stbVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView k = jg4.k(context, 2131231247);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            vub.s(k, xtb.G6, stbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = xtb.i6;
                            eg0 f0 = xtb.f0(xtb.v0(i13, stbVar), 1, -1);
                            rub M = vub.M(i13);
                            k.setBackground(f0);
                            vub.j(k, f0, null, M, stbVar);
                            k.setContentDescription(pf6.M0(2131751998, null));
                            k.setOnClickListener(new ig3(o85Var, vo7Var, (byte) 22));
                            linearLayout2.addView(k, tye.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            af0 af0Var = new af0(context);
                            af0Var.setRoundRadius(ol.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                af0Var.q(dr5.p(b4d.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(af0Var, tye.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = s85.v(context, pf6.M0(2131742628, null), 18, stbVar);
                            v.setTypeface(ol.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, tye.o(-1, -2));
                            TextView v2 = s85.v(context, ol.K0(tonconnectsession2.manifest.url, false), 14, stbVar);
                            int i14 = xtb.z6;
                            vub.X(v2, i14, stbVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, tye.o(-1, -2));
                            linearLayout2.addView(linearLayout3, tye.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, tye.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(ol.M(20.0f), ol.M(16.0f), ol.M(20.0f), ol.M(16.0f));
                            int M2 = ol.M(16.0f);
                            int i15 = xtb.d6;
                            ShapeDrawable b0 = xtb.b0(M2, xtb.v0(i15, stbVar));
                            rub M3 = vub.M(i15);
                            linearLayout4.setBackground(b0);
                            vub.j(linearLayout4, b0, M3, null, stbVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = pf6.M0(2131742820, null);
                                i7 = 16;
                            }
                            TextView v3 = s85.v(context, M0, i7, stbVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = s85.v(context, pf6.M0(2131742627, null), 14, stbVar);
                                v4.setGravity(3);
                                v4.setTypeface(ol.o());
                                vub.X(v4, xtb.L6, stbVar);
                                linearLayout4.addView(v4, tye.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -2;
                                i9 = -1;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = s85.v(context, "!", 12, stbVar);
                                v5.setTypeface(ol.o());
                                v5.setTextColor(-1);
                                int M4 = ol.M(8.0f);
                                int i16 = xtb.q7;
                                ShapeDrawable b02 = xtb.b0(M4, xtb.v0(i16, stbVar));
                                rub M5 = vub.M(i16);
                                v5.setBackground(b02);
                                vub.j(v5, b02, M5, null, stbVar);
                                linearLayout5.addView(v5, tye.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = s85.v(context, pf6.M0(2131742821, null), 14, stbVar);
                                v6.setGravity(3);
                                v6.setTypeface(ol.o());
                                i8 = -2;
                                i9 = -1;
                                linearLayout5.addView(v6, tye.o(-1, -2));
                                linearLayout4.addView(linearLayout5, tye.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, tye.o(i9, i8));
                            if (equals) {
                                v3.setOnClickListener(new uz4(jSONObject, vo7Var, stbVar, (byte) 3));
                            }
                            rk3 rk3Var = new rk3(context, (byte) 1);
                            rk3Var.addView(linearLayout4);
                            linearLayout.addView(rk3Var, tye.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            uo7 uo7Var = new uo7(context);
                            uo7Var.getContent().addView(linearLayout, tye.c(-2.0f, -1));
                            vo7Var.y0(uo7Var);
                            LinearLayout j = dn9.j(context, 1);
                            if (equals) {
                                TextView v7 = s85.v(context, pf6.M0(2131742646, null), 14, stbVar);
                                v7.setGravity(3);
                                vub.X(v7, i14, stbVar);
                                j.addView(v7, tye.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
                            a61 a61Var = new a61(stbVar, context, true);
                            a61Var.setRoundRadius(24);
                            a61Var.e();
                            a61Var.setText(pf6.M0(2131752562, null));
                            a61 i17 = utb.i(24, stbVar, context, true);
                            i17.setText(pf6.M0(2131742629, null));
                            i17.setEnabled(false);
                            linearLayout6.addView(a61Var, tye.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i17, tye.m(1.0f, 0, 44, 6, 0, 0));
                            j.addView(linearLayout6);
                            vo7Var.A0(j);
                            vo7Var.x0 = new fu(o85Var, (byte) 1);
                            ph4 ph4Var = new ph4(rk3Var, o85Var, i17, (byte) 16);
                            rk3Var.getViewTreeObserver().addOnScrollChangedListener(new jd(ph4Var, (byte) 1));
                            rk3Var.getViewTreeObserver().addOnGlobalLayoutListener(new d85(ph4Var, (byte) 0));
                            final e85 e85Var = new e85(i17, a61Var, s85Var2, o85Var, vo7Var, stbVar, ph4Var);
                            i17.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    e85 e85Var2 = e85Var;
                                    switch (b2) {
                                        case 0:
                                            e85Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            e85Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            a61Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    e85 e85Var2 = e85Var;
                                    switch (b2) {
                                        case 0:
                                            e85Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            e85Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final m85 m85Var = new m85(zArr, o85Var, vo7Var, (byte) 0);
                            o85Var.r = new vl4(vo7Var, (byte) 27);
                            vo7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    u96 u96Var2 = u96Var;
                                    o85 o85Var2 = o85Var;
                                    s85 s85Var3 = s85Var2;
                                    Runnable runnable = m85Var;
                                    boolean[] zArr2 = zArr;
                                    m85 m85Var2 = (m85) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            ol.r(m85Var2);
                                            s85Var3.u(o85Var2);
                                            if (u96Var2 != null) {
                                                u96Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            ol.r(m85Var2);
                                            s85Var3.u(o85Var2);
                                            if (u96Var2 != null) {
                                                u96Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            vo7Var.show();
                            ol.e3(m85Var, Math.max(0L, i12 - s85Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            s85Var2.u(o85Var);
                            b41.c0(s85.h("display signing data", e));
                            return;
                        }
                    }
                    c D = c.D(i10);
                    s85 s85Var3 = D.g;
                    r85 r85Var = o85Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final vo7 vo7Var2 = new vo7(context, stbVar, new View[0]);
                    vo7Var2.z0(xtb.v0(xtb.a7, stbVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    af0 af0Var2 = new af0(context);
                    af0Var2.setRoundRadius(ol.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        s85Var = s85Var3;
                        i = i10;
                        z = equals2;
                        af0Var2.q(dr5.p(b4d.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        s85Var = s85Var3;
                        i = i10;
                        z = equals2;
                    }
                    linearLayout7.addView(af0Var2, tye.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742833;
                    } else {
                        i2 = 2131742832;
                    }
                    TextView v8 = s85.v(context, pf6.V(null, null, i2, tonconnectsession2.manifest.name), 20, stbVar);
                    v8.setTypeface(ol.o());
                    linearLayout7.addView(v8, tye.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String K0 = ol.K0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(K0)) {
                        linearLayout7.addView(s85.g(context, K0, stbVar), tye.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    lxc lxcVar = new lxc(context, 2131232838, 24);
                    lxcVar.getCardHolderView().setMaxLines(2);
                    lxcVar.getCardHolderView().setSingleLine(false);
                    List<q85> list = r85Var.b;
                    long j2 = r85Var.c;
                    lxcVar.setCardHolder(hzc.a0(((q85) list.get(0)).a));
                    lxcVar.getBalanceView().setText(s85.j(j2));
                    lxcVar.getUsdBalanceView().setText(D.q(j2, false));
                    linearLayout7.addView(lxcVar, tye.o(-1, -2));
                    lxcVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            vo7 vo7Var3 = vo7Var2;
                            switch (b2) {
                                case 0:
                                    is1 is1Var = vo7Var3.h1;
                                    if (1 < vo7Var3.i1.size() && 1 != is1Var.getCurrentPosition()) {
                                        for (View view2 : is1Var.getViewPages()) {
                                            if (view2 != null) {
                                                ol.u1(view2);
                                            }
                                        }
                                        is1Var.D(1);
                                        return;
                                    }
                                    return;
                                default:
                                    is1 is1Var2 = vo7Var3.h1;
                                    if (vo7Var3.i1.size() > 0 && is1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : is1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                ol.u1(view3);
                                            }
                                        }
                                        is1Var2.D(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    uo7 uo7Var2 = new uo7(context);
                    uo7Var2.getContent().addView(linearLayout7, tye.c(-2.0f, -1));
                    vo7Var2.y0(uo7Var2);
                    ViewGroup j3 = dn9.j(context, 1);
                    LinearLayout j4 = dn9.j(context, 0);
                    j3.addView(j4, tye.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231246);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i18 = xtb.i6;
                    eg0 f02 = xtb.f0(xtb.v0(i18, stbVar), 1, -1);
                    rub M6 = vub.M(i18);
                    imageView.setBackground(f02);
                    vub.j(imageView, f02, null, M6, stbVar);
                    int i19 = xtb.G6;
                    vub.s(imageView, i19, stbVar, PorterDuff.Mode.SRC_IN);
                    e5f.a(imageView);
                    j4.addView(imageView, tye.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    af0 af0Var3 = new af0(context);
                    af0Var3.setRoundRadius(ol.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = j3;
                        af0Var3.q(dr5.p(b4d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = j3;
                    }
                    j4.addView(af0Var3, tye.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    j4.addView(linearLayout8, tye.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(ol.o());
                    vub.X(textView, i19, stbVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, tye.o(-1, -2));
                    textView.setText(pf6.M0(2131742804, null));
                    if (!TextUtils.isEmpty(K0)) {
                        TextView textView2 = new TextView(context);
                        vub.X(textView2, xtb.z6, stbVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, tye.o(-1, -2));
                        textView2.setText(K0);
                    } else {
                        i3 = 1;
                    }
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = i3;
                            vo7 vo7Var3 = vo7Var2;
                            switch (b2) {
                                case 0:
                                    is1 is1Var = vo7Var3.h1;
                                    if (1 < vo7Var3.i1.size() && 1 != is1Var.getCurrentPosition()) {
                                        for (View view2 : is1Var.getViewPages()) {
                                            if (view2 != null) {
                                                ol.u1(view2);
                                            }
                                        }
                                        is1Var.D(1);
                                        return;
                                    }
                                    return;
                                default:
                                    is1 is1Var2 = vo7Var3.h1;
                                    if (vo7Var3.i1.size() > 0 && is1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : is1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                ol.u1(view3);
                                            }
                                        }
                                        is1Var2.D(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout9 = new LinearLayout(context);
                    linearLayout9.setOrientation(i3);
                    LinearLayout F = s85.F(context, pf6.M0(2131742668, null), stbVar);
                    String C = s85.C(((q85) list.get(0)).a);
                    SpannableStringBuilder w = c.w(j2, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = pf6.V(null, null, 2131742533, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = pf6.V(null, null, 2131742534, objArr2);
                    }
                    F.addView(s85.b(context, w, V, null, null, stbVar), tye.o(-1, -2));
                    linearLayout9.addView(F, tye.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F2 = s85.F(context, pf6.M0(2131742844, null), stbVar);
                    for (q85 q85Var : list) {
                        if (q85Var.b != null && q85Var.d == null) {
                            i6 = 2131742790;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742539;
                        }
                        F2.addView(s85.b(context, pf6.M0(i6, str), pf6.V(str, str, 2131742534, s85.C(q85Var.a)), s85.a(-q85Var.e), q85Var.d, stbVar), tye.o(-1, -2));
                    }
                    linearLayout9.addView(F2, tye.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    rk3 rk3Var2 = new rk3(context, (byte) 2);
                    rk3Var2.setFillViewport(false);
                    rk3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(rk3Var2, tye.o(-1, -2));
                    uo7 uo7Var3 = new uo7(context);
                    uo7Var3.getContent().addView(viewGroup2, tye.c(-2.0f, -1));
                    vo7Var2.y0(uo7Var3);
                    LinearLayout j5 = dn9.j(context, 1);
                    TextView v9 = s85.v(context, null, 14, stbVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new ye6(ol.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(pf6.V(null, null, 2131742756, spannableStringBuilder));
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    vub.X(v9, xtb.z6, stbVar);
                    j5.addView(v9, tye.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(16.0f));
                    a61 a61Var2 = new a61(stbVar, context, true);
                    a61Var2.setRoundRadius(24);
                    a61Var2.e();
                    a61Var2.setText(pf6.M0(2131742780, null));
                    linearLayout10.addView(a61Var2, tye.m(1.0f, 0, 44, 0, 6, 0));
                    a61 i20 = utb.i(24, stbVar, context, true);
                    if (z) {
                        i5 = 2131742629;
                    } else {
                        i5 = 2131742805;
                    }
                    i20.setText(pf6.M0(i5, null));
                    i20.setEnabled(false);
                    linearLayout10.addView(i20, tye.m(1.0f, 0, 44, 6, 0, 0));
                    j5.addView(linearLayout10);
                    vo7Var2.A0(j5);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final s85 s85Var4 = s85Var;
                    final a85 a85Var = new a85(o85Var, zArr3, i20, a61Var2, s85Var4, vo7Var2, zArr2, stbVar);
                    i20.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            a85 a85Var2 = a85Var;
                            switch (b2) {
                                case 0:
                                    a85Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    a85Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    a61Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            a85 a85Var2 = a85Var;
                            switch (b2) {
                                case 0:
                                    a85Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    a85Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final m85 m85Var2 = new m85(zArr2, o85Var, vo7Var2, (byte) 1);
                    long j6 = i12;
                    long j7 = r85Var.a;
                    if (j7 == 0) {
                        j7 = Long.MAX_VALUE;
                    }
                    o85Var.r = new vl4(vo7Var2, (byte) 27);
                    vo7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            u96 u96Var2 = u96Var;
                            o85 o85Var2 = o85Var;
                            s85 s85Var32 = s85Var4;
                            Runnable runnable = m85Var2;
                            boolean[] zArr22 = zArr2;
                            m85 m85Var22 = (m85) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    ol.r(m85Var22);
                                    s85Var32.u(o85Var2);
                                    if (u96Var2 != null) {
                                        u96Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    ol.r(m85Var22);
                                    s85Var32.u(o85Var2);
                                    if (u96Var2 != null) {
                                        u96Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    vo7Var2.show();
                    ol.e3(m85Var2, Math.max(0L, Math.min(j6, j7) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    y82 y82Var = new y82(zArr2, o85Var, zArr3, i20, z, D, v9, vo7Var2, stbVar);
                    WalletEngine2 walletEngine2 = s85Var4.b.b;
                    if (!o85Var.n && !s85Var4.i(o85Var) && s85Var4.A(o85Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(r85Var, new st(s85Var4, o85Var, y82Var, (byte) 22));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(r85Var, new p(s85Var4, o85Var, y82Var, (byte) 21));
                            return;
                        }
                    }
                    y82Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    b41.c0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                j11 j11Var = (j11) obj5;
                zg7 zg7Var = (zg7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (j11Var != null) {
                    j11Var.b();
                }
                if (user2 != null) {
                    zg7Var.h4(user2, false, false);
                    zg7Var.e3(user2, 0, true, null);
                }
                launchActivity.m0(i10, user.id, tL_error);
                return;
            case 2:
                ca6 ca6Var = (ca6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = ca6Var.a;
                ca6Var.h = -1;
                if (!ca6Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        ca6Var.c();
                        if (ca6Var.a()) {
                            ca6.d().g0(tL_error2, false);
                            return;
                        }
                        return;
                    }
                    if (tonconnectpending != null && (tonconnectsession = tonconnectpending.session) != null && !tonconnectsession.closed && !tonconnectsession.closing && !tonconnectsession.pending && str5.equals(tonconnectsession.dapp_client_id)) {
                        ArrayList<TL_wallet.tonConnectRequest> arrayList = tonconnectpending.requests;
                        int size = arrayList.size();
                        while (true) {
                            if (i11 < size) {
                                TL_wallet.tonConnectRequest tonconnectrequest = arrayList.get(i11);
                                i11++;
                                TL_wallet.tonConnectRequest tonconnectrequest2 = tonconnectrequest;
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(ca6Var.b).getCurrentTime()) {
                                    if (ca6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                        ca6Var.c();
                                        s85.q(ca6Var.a, ca6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new u96(ca6Var, str7, (byte) 3));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i21 = this.b;
                    if (i21 < 10) {
                        ob7 ob7Var = new ob7(ca6Var, str5, str6, str7, i21, (byte) 20);
                        ca6Var.i = ob7Var;
                        ol.e3(ob7Var, 500L);
                        return;
                    }
                    ca6Var.c();
                    if (ca6Var.a()) {
                        b41.c0(pf6.M0(2131742551, null));
                        return;
                    }
                    return;
                }
                ca6Var.c();
                return;
            case 3:
                jic jicVar = (jic) obj4;
                f43 f43Var = (f43) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((pd) obj5).dismiss();
                if (tL_error3 != null) {
                    jicVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        f43Var.c(context2, new q33(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new o48(new qo1(jicVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                        ol.d3(new r55(jicVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    jicVar.a(null, e3.getMessage());
                    return;
                }
            default:
                a61 a61Var3 = (a61) obj6;
                ky0 ky0Var = (ky0) obj5;
                View view = (View) obj4;
                rn2 rn2Var = (rn2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                a61Var3.setLoading(false);
                if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
                    Uri parse = Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new b41(ky0Var.E, ky0Var.H0).f0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i10).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i10).isTestBackend();
                    StringBuilder p = wt2.p("wear-auth: sending /token account=", i10, " dcId=", currentDatacenterId, " isTest=");
                    p.append(isTestBackend);
                    ve4.b(p.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = b3d.a(rn2Var, queryParameter, currentDatacenterId, isTestBackend);
                        gdd gddVar = new jd4(applicationContext, q35.c).i;
                        zbe zbeVar = new zbe(gddVar, (String) rn2Var.e, "/tg-wear-auth/token", a);
                        gddVar.b.d(0, zbeVar);
                        mnd.a(zbeVar, kj5.f).addOnSuccessListener(new k2a(rn2Var, a61Var3, (byte) 27)).addOnFailureListener(new z2d(a61Var3, (byte) 1));
                        ky0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        ve4.g(e4, true);
                        new b41(ky0Var.E, ky0Var.H0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = ky0Var.E;
                if (tL_error4 != null) {
                    op8.u(frameLayout, ky0Var.H0, tL_error4, false);
                    return;
                } else {
                    new b41(frameLayout, ky0Var.H0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public y75(a61 a61Var, ky0 ky0Var, int i, View view, rn2 rn2Var) {
        this.c = a61Var;
        this.d = ky0Var;
        this.b = i;
        this.e = view;
        this.f = rn2Var;
    }

    public y75(ca6 ca6Var, String str, String str2, String str3, int i) {
        this.c = ca6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public y75(Context context, int i, c cVar, stb stbVar, u96 u96Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = stbVar;
        this.f = u96Var;
    }

    public y75(LaunchActivity launchActivity, j11 j11Var, zg7 zg7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = j11Var;
        this.e = zg7Var;
        this.b = i;
        this.f = user;
    }
}
