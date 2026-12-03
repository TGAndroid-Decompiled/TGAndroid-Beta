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
public final class x75 implements iic {
    public final byte a = 4;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public x75(pd pdVar, iic iicVar, f43 f43Var, Context context, int i) {
        this.d = pdVar;
        this.e = iicVar;
        this.f = f43Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        r85 r85Var;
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
                rtb rtbVar = (rtb) obj4;
                final t96 t96Var = (t96) obj3;
                final n85 n85Var = (n85) obj;
                String str2 = (String) obj2;
                if (n85Var != null) {
                    int i12 = n85Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = n85Var.a;
                    String str3 = n85Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || lka.v || lka.A || xgc.t0 != i10) {
                            cVar.g.u(n85Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final r85 r85Var2 = c.D(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(n85Var.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            uo7 uo7Var = new uo7(context, rtbVar, new View[0]);
                            uo7Var.z0(wtb.v0(wtb.a7, rtbVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView k = ig4.k(context, 2131231247);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            uub.s(k, wtb.G6, rtbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = wtb.i6;
                            eg0 f0 = wtb.f0(wtb.v0(i13, rtbVar), 1, -1);
                            qub M = uub.M(i13);
                            k.setBackground(f0);
                            uub.j(k, f0, null, M, rtbVar);
                            k.setContentDescription(of6.M0(2131751998, null));
                            k.setOnClickListener(new ig3(n85Var, uo7Var, (byte) 22));
                            linearLayout2.addView(k, sye.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            af0 af0Var = new af0(context);
                            af0Var.setRoundRadius(ol.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                af0Var.q(cr5.p(a4d.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(af0Var, sye.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = r85.v(context, of6.M0(2131742628, null), 18, rtbVar);
                            v.setTypeface(ol.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, sye.o(-1, -2));
                            TextView v2 = r85.v(context, ol.K0(tonconnectsession2.manifest.url, false), 14, rtbVar);
                            int i14 = wtb.z6;
                            uub.X(v2, i14, rtbVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, sye.o(-1, -2));
                            linearLayout2.addView(linearLayout3, sye.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, sye.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(ol.M(20.0f), ol.M(16.0f), ol.M(20.0f), ol.M(16.0f));
                            int M2 = ol.M(16.0f);
                            int i15 = wtb.d6;
                            ShapeDrawable b0 = wtb.b0(M2, wtb.v0(i15, rtbVar));
                            qub M3 = uub.M(i15);
                            linearLayout4.setBackground(b0);
                            uub.j(linearLayout4, b0, M3, null, rtbVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = of6.M0(2131742820, null);
                                i7 = 16;
                            }
                            TextView v3 = r85.v(context, M0, i7, rtbVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = r85.v(context, of6.M0(2131742627, null), 14, rtbVar);
                                v4.setGravity(3);
                                v4.setTypeface(ol.o());
                                uub.X(v4, wtb.L6, rtbVar);
                                linearLayout4.addView(v4, sye.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -2;
                                i9 = -1;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = r85.v(context, "!", 12, rtbVar);
                                v5.setTypeface(ol.o());
                                v5.setTextColor(-1);
                                int M4 = ol.M(8.0f);
                                int i16 = wtb.q7;
                                ShapeDrawable b02 = wtb.b0(M4, wtb.v0(i16, rtbVar));
                                qub M5 = uub.M(i16);
                                v5.setBackground(b02);
                                uub.j(v5, b02, M5, null, rtbVar);
                                linearLayout5.addView(v5, sye.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = r85.v(context, of6.M0(2131742821, null), 14, rtbVar);
                                v6.setGravity(3);
                                v6.setTypeface(ol.o());
                                i8 = -2;
                                i9 = -1;
                                linearLayout5.addView(v6, sye.o(-1, -2));
                                linearLayout4.addView(linearLayout5, sye.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, sye.o(i9, i8));
                            if (equals) {
                                v3.setOnClickListener(new tz4(jSONObject, uo7Var, rtbVar, (byte) 3));
                            }
                            rk3 rk3Var = new rk3(context, (byte) 1);
                            rk3Var.addView(linearLayout4);
                            linearLayout.addView(rk3Var, sye.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            to7 to7Var = new to7(context);
                            to7Var.getContent().addView(linearLayout, sye.c(-2.0f, -1));
                            uo7Var.y0(to7Var);
                            LinearLayout j = cn9.j(context, 1);
                            if (equals) {
                                TextView v7 = r85.v(context, of6.M0(2131742646, null), 14, rtbVar);
                                v7.setGravity(3);
                                uub.X(v7, i14, rtbVar);
                                j.addView(v7, sye.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
                            a61 a61Var = new a61(rtbVar, context, true);
                            a61Var.setRoundRadius(24);
                            a61Var.e();
                            a61Var.setText(of6.M0(2131752562, null));
                            a61 i17 = ttb.i(24, rtbVar, context, true);
                            i17.setText(of6.M0(2131742629, null));
                            i17.setEnabled(false);
                            linearLayout6.addView(a61Var, sye.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i17, sye.m(1.0f, 0, 44, 6, 0, 0));
                            j.addView(linearLayout6);
                            uo7Var.A0(j);
                            uo7Var.x0 = new fu(n85Var, (byte) 1);
                            oh4 oh4Var = new oh4(rk3Var, n85Var, i17, (byte) 16);
                            rk3Var.getViewTreeObserver().addOnScrollChangedListener(new jd(oh4Var, (byte) 1));
                            rk3Var.getViewTreeObserver().addOnGlobalLayoutListener(new c85(oh4Var, (byte) 0));
                            final d85 d85Var = new d85(i17, a61Var, r85Var2, n85Var, uo7Var, rtbVar, oh4Var);
                            i17.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    d85 d85Var2 = d85Var;
                                    switch (b2) {
                                        case 0:
                                            d85Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            d85Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            a61Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    d85 d85Var2 = d85Var;
                                    switch (b2) {
                                        case 0:
                                            d85Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            d85Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final l85 l85Var = new l85(zArr, n85Var, uo7Var, (byte) 0);
                            n85Var.r = new ul4(uo7Var, (byte) 27);
                            uo7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    t96 t96Var2 = t96Var;
                                    n85 n85Var2 = n85Var;
                                    r85 r85Var3 = r85Var2;
                                    Runnable runnable = l85Var;
                                    boolean[] zArr2 = zArr;
                                    l85 l85Var2 = (l85) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            ol.r(l85Var2);
                                            r85Var3.u(n85Var2);
                                            if (t96Var2 != null) {
                                                t96Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            ol.r(l85Var2);
                                            r85Var3.u(n85Var2);
                                            if (t96Var2 != null) {
                                                t96Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            uo7Var.show();
                            ol.e3(l85Var, Math.max(0L, i12 - r85Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            r85Var2.u(n85Var);
                            b41.c0(r85.h("display signing data", e));
                            return;
                        }
                    }
                    c D = c.D(i10);
                    r85 r85Var3 = D.g;
                    q85 q85Var = n85Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final uo7 uo7Var2 = new uo7(context, rtbVar, new View[0]);
                    uo7Var2.z0(wtb.v0(wtb.a7, rtbVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    af0 af0Var2 = new af0(context);
                    af0Var2.setRoundRadius(ol.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        r85Var = r85Var3;
                        i = i10;
                        z = equals2;
                        af0Var2.q(cr5.p(a4d.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        r85Var = r85Var3;
                        i = i10;
                        z = equals2;
                    }
                    linearLayout7.addView(af0Var2, sye.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742833;
                    } else {
                        i2 = 2131742832;
                    }
                    TextView v8 = r85.v(context, of6.V(null, null, i2, tonconnectsession2.manifest.name), 20, rtbVar);
                    v8.setTypeface(ol.o());
                    linearLayout7.addView(v8, sye.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String K0 = ol.K0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(K0)) {
                        linearLayout7.addView(r85.g(context, K0, rtbVar), sye.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    kxc kxcVar = new kxc(context, 2131232838, 24);
                    kxcVar.getCardHolderView().setMaxLines(2);
                    kxcVar.getCardHolderView().setSingleLine(false);
                    List<p85> list = q85Var.b;
                    long j2 = q85Var.c;
                    kxcVar.setCardHolder(gzc.a0(((p85) list.get(0)).a));
                    kxcVar.getBalanceView().setText(r85.j(j2));
                    kxcVar.getUsdBalanceView().setText(D.q(j2, false));
                    linearLayout7.addView(kxcVar, sye.o(-1, -2));
                    kxcVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            uo7 uo7Var3 = uo7Var2;
                            switch (b2) {
                                case 0:
                                    is1 is1Var = uo7Var3.h1;
                                    if (1 < uo7Var3.i1.size() && 1 != is1Var.getCurrentPosition()) {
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
                                    is1 is1Var2 = uo7Var3.h1;
                                    if (uo7Var3.i1.size() > 0 && is1Var2.getCurrentPosition() != 0) {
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
                    to7 to7Var2 = new to7(context);
                    to7Var2.getContent().addView(linearLayout7, sye.c(-2.0f, -1));
                    uo7Var2.y0(to7Var2);
                    ViewGroup j3 = cn9.j(context, 1);
                    LinearLayout j4 = cn9.j(context, 0);
                    j3.addView(j4, sye.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231246);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i18 = wtb.i6;
                    eg0 f02 = wtb.f0(wtb.v0(i18, rtbVar), 1, -1);
                    qub M6 = uub.M(i18);
                    imageView.setBackground(f02);
                    uub.j(imageView, f02, null, M6, rtbVar);
                    int i19 = wtb.G6;
                    uub.s(imageView, i19, rtbVar, PorterDuff.Mode.SRC_IN);
                    d5f.a(imageView);
                    j4.addView(imageView, sye.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    af0 af0Var3 = new af0(context);
                    af0Var3.setRoundRadius(ol.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = j3;
                        af0Var3.q(cr5.p(a4d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = j3;
                    }
                    j4.addView(af0Var3, sye.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    j4.addView(linearLayout8, sye.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(ol.o());
                    uub.X(textView, i19, rtbVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, sye.o(-1, -2));
                    textView.setText(of6.M0(2131742804, null));
                    if (!TextUtils.isEmpty(K0)) {
                        TextView textView2 = new TextView(context);
                        uub.X(textView2, wtb.z6, rtbVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, sye.o(-1, -2));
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
                            uo7 uo7Var3 = uo7Var2;
                            switch (b2) {
                                case 0:
                                    is1 is1Var = uo7Var3.h1;
                                    if (1 < uo7Var3.i1.size() && 1 != is1Var.getCurrentPosition()) {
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
                                    is1 is1Var2 = uo7Var3.h1;
                                    if (uo7Var3.i1.size() > 0 && is1Var2.getCurrentPosition() != 0) {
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
                    LinearLayout F = r85.F(context, of6.M0(2131742668, null), rtbVar);
                    String C = r85.C(((p85) list.get(0)).a);
                    SpannableStringBuilder w = c.w(j2, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = of6.V(null, null, 2131742533, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = of6.V(null, null, 2131742534, objArr2);
                    }
                    F.addView(r85.b(context, w, V, null, null, rtbVar), sye.o(-1, -2));
                    linearLayout9.addView(F, sye.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F2 = r85.F(context, of6.M0(2131742844, null), rtbVar);
                    for (p85 p85Var : list) {
                        if (p85Var.b != null && p85Var.d == null) {
                            i6 = 2131742790;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742539;
                        }
                        F2.addView(r85.b(context, of6.M0(i6, str), of6.V(str, str, 2131742534, r85.C(p85Var.a)), r85.a(-p85Var.e), p85Var.d, rtbVar), sye.o(-1, -2));
                    }
                    linearLayout9.addView(F2, sye.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    rk3 rk3Var2 = new rk3(context, (byte) 2);
                    rk3Var2.setFillViewport(false);
                    rk3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(rk3Var2, sye.o(-1, -2));
                    to7 to7Var3 = new to7(context);
                    to7Var3.getContent().addView(viewGroup2, sye.c(-2.0f, -1));
                    uo7Var2.y0(to7Var3);
                    LinearLayout j5 = cn9.j(context, 1);
                    TextView v9 = r85.v(context, null, 14, rtbVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new xe6(ol.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(of6.V(null, null, 2131742756, spannableStringBuilder));
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    uub.X(v9, wtb.z6, rtbVar);
                    j5.addView(v9, sye.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(16.0f));
                    a61 a61Var2 = new a61(rtbVar, context, true);
                    a61Var2.setRoundRadius(24);
                    a61Var2.e();
                    a61Var2.setText(of6.M0(2131742780, null));
                    linearLayout10.addView(a61Var2, sye.m(1.0f, 0, 44, 0, 6, 0));
                    a61 i20 = ttb.i(24, rtbVar, context, true);
                    if (z) {
                        i5 = 2131742629;
                    } else {
                        i5 = 2131742805;
                    }
                    i20.setText(of6.M0(i5, null));
                    i20.setEnabled(false);
                    linearLayout10.addView(i20, sye.m(1.0f, 0, 44, 6, 0, 0));
                    j5.addView(linearLayout10);
                    uo7Var2.A0(j5);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final r85 r85Var4 = r85Var;
                    final z75 z75Var = new z75(n85Var, zArr3, i20, a61Var2, r85Var4, uo7Var2, zArr2, rtbVar);
                    i20.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            z75 z75Var2 = z75Var;
                            switch (b2) {
                                case 0:
                                    z75Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    z75Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    a61Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            z75 z75Var2 = z75Var;
                            switch (b2) {
                                case 0:
                                    z75Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    z75Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final l85 l85Var2 = new l85(zArr2, n85Var, uo7Var2, (byte) 1);
                    long j6 = i12;
                    long j7 = q85Var.a;
                    if (j7 == 0) {
                        j7 = Long.MAX_VALUE;
                    }
                    n85Var.r = new ul4(uo7Var2, (byte) 27);
                    uo7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            t96 t96Var2 = t96Var;
                            n85 n85Var2 = n85Var;
                            r85 r85Var32 = r85Var4;
                            Runnable runnable = l85Var2;
                            boolean[] zArr22 = zArr2;
                            l85 l85Var22 = (l85) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    ol.r(l85Var22);
                                    r85Var32.u(n85Var2);
                                    if (t96Var2 != null) {
                                        t96Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    ol.r(l85Var22);
                                    r85Var32.u(n85Var2);
                                    if (t96Var2 != null) {
                                        t96Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    uo7Var2.show();
                    ol.e3(l85Var2, Math.max(0L, Math.min(j6, j7) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    y82 y82Var = new y82(zArr2, n85Var, zArr3, i20, z, D, v9, uo7Var2, rtbVar);
                    WalletEngine2 walletEngine2 = r85Var4.b.b;
                    if (!n85Var.n && !r85Var4.i(n85Var) && r85Var4.A(n85Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(q85Var, new st(r85Var4, n85Var, y82Var, (byte) 22));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(q85Var, new p(r85Var4, n85Var, y82Var, (byte) 21));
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
                yg7 yg7Var = (yg7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (j11Var != null) {
                    j11Var.b();
                }
                if (user2 != null) {
                    yg7Var.h4(user2, false, false);
                    yg7Var.e3(user2, 0, true, null);
                }
                launchActivity.m0(i10, user.id, tL_error);
                return;
            case 2:
                ba6 ba6Var = (ba6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = ba6Var.a;
                ba6Var.h = -1;
                if (!ba6Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        ba6Var.c();
                        if (ba6Var.a()) {
                            ba6.d().g0(tL_error2, false);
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
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(ba6Var.b).getCurrentTime()) {
                                    if (ba6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                        ba6Var.c();
                                        r85.q(ba6Var.a, ba6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new t96(ba6Var, str7, (byte) 3));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i21 = this.b;
                    if (i21 < 10) {
                        nb7 nb7Var = new nb7(ba6Var, str5, str6, str7, i21, (byte) 20);
                        ba6Var.i = nb7Var;
                        ol.e3(nb7Var, 500L);
                        return;
                    }
                    ba6Var.c();
                    if (ba6Var.a()) {
                        b41.c0(of6.M0(2131742551, null));
                        return;
                    }
                    return;
                }
                ba6Var.c();
                return;
            case 3:
                iic iicVar = (iic) obj4;
                f43 f43Var = (f43) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((pd) obj5).dismiss();
                if (tL_error3 != null) {
                    iicVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        f43Var.c(context2, new q33(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new n48(new qo1(iicVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        ue4.g(e2, true);
                        ol.d3(new q55(iicVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    ue4.g(e3, true);
                    iicVar.a(null, e3.getMessage());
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
                    ue4.b(p.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = a3d.a(rn2Var, queryParameter, currentDatacenterId, isTestBackend);
                        fdd fddVar = new id4(applicationContext, p35.c).i;
                        ybe ybeVar = new ybe(fddVar, (String) rn2Var.e, "/tg-wear-auth/token", a);
                        fddVar.b.d(0, ybeVar);
                        lnd.a(ybeVar, jj5.f).addOnSuccessListener(new j2a(rn2Var, a61Var3, (byte) 27)).addOnFailureListener(new y2d(a61Var3, (byte) 1));
                        ky0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        ue4.g(e4, true);
                        new b41(ky0Var.E, ky0Var.H0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = ky0Var.E;
                if (tL_error4 != null) {
                    np8.u(frameLayout, ky0Var.H0, tL_error4, false);
                    return;
                } else {
                    new b41(frameLayout, ky0Var.H0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public x75(a61 a61Var, ky0 ky0Var, int i, View view, rn2 rn2Var) {
        this.c = a61Var;
        this.d = ky0Var;
        this.b = i;
        this.e = view;
        this.f = rn2Var;
    }

    public x75(ba6 ba6Var, String str, String str2, String str3, int i) {
        this.c = ba6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public x75(Context context, int i, c cVar, rtb rtbVar, t96 t96Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = rtbVar;
        this.f = t96Var;
    }

    public x75(LaunchActivity launchActivity, j11 j11Var, yg7 yg7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = j11Var;
        this.e = yg7Var;
        this.b = i;
        this.f = user;
    }
}
