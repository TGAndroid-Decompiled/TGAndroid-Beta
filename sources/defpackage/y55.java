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
public final class y55 implements kfc {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public y55(ie ieVar, kfc kfcVar, vk0 vk0Var, Context context, int i) {
        this.d = ieVar;
        this.e = kfcVar;
        this.f = vk0Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        s65 s65Var;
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
                wqb wqbVar = (wqb) obj4;
                final u76 u76Var = (u76) obj3;
                final o65 o65Var = (o65) obj;
                String str2 = (String) obj2;
                if (o65Var != null) {
                    int i12 = o65Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = o65Var.a;
                    String str3 = o65Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || rha.w || rha.B || aec.t0 != i10) {
                            cVar.g.u(o65Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final s65 s65Var2 = c.C(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(o65Var.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            ym7 ym7Var = new ym7(context, wqbVar, new View[0]);
                            ym7Var.F0(brb.v0(brb.a7, wqbVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView k = te4.k(context, 2131231245);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            asb.s(k, brb.G6, wqbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = brb.i6;
                            hg0 f0 = brb.f0(brb.v0(i13, wqbVar), 1, -1);
                            wrb M = asb.M(i13);
                            k.setBackground(f0);
                            asb.j(k, f0, null, M, wqbVar);
                            k.setContentDescription(nd6.M0(2131751974, null));
                            k.setOnClickListener(new sf3(o65Var, ym7Var, (byte) 22));
                            linearLayout2.addView(k, dve.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            df0 df0Var = new df0(context);
                            df0Var.setRoundRadius(hm.L(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                df0Var.q(ep5.p(r0d.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(df0Var, dve.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = s65.v(context, nd6.M0(2131742610, null), 18, wqbVar);
                            v.setTypeface(hm.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, dve.o(-1, -2));
                            TextView v2 = s65.v(context, hm.J0(tonconnectsession2.manifest.url, false), 14, wqbVar);
                            int i14 = brb.z6;
                            asb.X(v2, i14, wqbVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, dve.o(-1, -2));
                            linearLayout2.addView(linearLayout3, dve.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, dve.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(hm.L(20.0f), hm.L(16.0f), hm.L(20.0f), hm.L(16.0f));
                            int L = hm.L(16.0f);
                            int i15 = brb.d6;
                            ShapeDrawable b0 = brb.b0(L, brb.v0(i15, wqbVar));
                            wrb M2 = asb.M(i15);
                            linearLayout4.setBackground(b0);
                            asb.j(linearLayout4, b0, M2, null, wqbVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = nd6.M0(2131742802, null);
                                i7 = 16;
                            }
                            TextView v3 = s65.v(context, M0, i7, wqbVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = s65.v(context, nd6.M0(2131742609, null), 14, wqbVar);
                                v4.setGravity(3);
                                v4.setTypeface(hm.o());
                                asb.X(v4, brb.L6, wqbVar);
                                linearLayout4.addView(v4, dve.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = s65.v(context, "!", 12, wqbVar);
                                v5.setTypeface(hm.o());
                                v5.setTextColor(-1);
                                int L2 = hm.L(8.0f);
                                int i16 = brb.q7;
                                ShapeDrawable b02 = brb.b0(L2, brb.v0(i16, wqbVar));
                                wrb M3 = asb.M(i16);
                                v5.setBackground(b02);
                                asb.j(v5, b02, M3, null, wqbVar);
                                linearLayout5.addView(v5, dve.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = s65.v(context, nd6.M0(2131742803, null), 14, wqbVar);
                                v6.setGravity(3);
                                v6.setTypeface(hm.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, dve.o(-1, -2));
                                linearLayout4.addView(linearLayout5, dve.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, dve.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new ey4(jSONObject, ym7Var, wqbVar, (byte) 3));
                            }
                            ak3 ak3Var = new ak3(context, (byte) 1);
                            ak3Var.addView(linearLayout4);
                            linearLayout.addView(ak3Var, dve.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            xm7 xm7Var = new xm7(context);
                            xm7Var.getContent().addView(linearLayout, dve.c(-2.0f, -1));
                            ym7Var.E0(xm7Var);
                            LinearLayout j = mk9.j(context, 1);
                            if (equals) {
                                TextView v7 = s65.v(context, nd6.M0(2131742628, null), 14, wqbVar);
                                v7.setGravity(3);
                                asb.X(v7, i14, wqbVar);
                                j.addView(v7, dve.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
                            c61 c61Var = new c61(wqbVar, context, true);
                            c61Var.setRoundRadius(24);
                            c61Var.e();
                            c61Var.setText(nd6.M0(2131752538, null));
                            c61 i17 = yqb.i(24, wqbVar, context, true);
                            i17.setText(nd6.M0(2131742611, null));
                            i17.setEnabled(false);
                            linearLayout6.addView(c61Var, dve.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i17, dve.m(1.0f, 0, 44, 6, 0, 0));
                            j.addView(linearLayout6);
                            ym7Var.G0(j);
                            ym7Var.z0 = new tu(o65Var, (byte) 1);
                            wf4 wf4Var = new wf4(ak3Var, o65Var, i17, (byte) 17);
                            ak3Var.getViewTreeObserver().addOnScrollChangedListener(new ce(wf4Var, (byte) 1));
                            ak3Var.getViewTreeObserver().addOnGlobalLayoutListener(new d65(wf4Var, (byte) 0));
                            final e65 e65Var = new e65(i17, c61Var, s65Var2, o65Var, ym7Var, wqbVar, wf4Var);
                            i17.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    e65 e65Var2 = e65Var;
                                    switch (b2) {
                                        case 0:
                                            e65Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            e65Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            c61Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    e65 e65Var2 = e65Var;
                                    switch (b2) {
                                        case 0:
                                            e65Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            e65Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final m65 m65Var = new m65(zArr, o65Var, ym7Var, (byte) 0);
                            o65Var.r = new qi4(ym7Var, (byte) 28);
                            ym7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    u76 u76Var2 = u76Var;
                                    o65 o65Var2 = o65Var;
                                    s65 s65Var3 = s65Var2;
                                    Runnable runnable = m65Var;
                                    boolean[] zArr2 = zArr;
                                    m65 m65Var2 = (m65) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            hm.r(m65Var2);
                                            s65Var3.u(o65Var2);
                                            if (u76Var2 != null) {
                                                u76Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            hm.r(m65Var2);
                                            s65Var3.u(o65Var2);
                                            if (u76Var2 != null) {
                                                u76Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            ym7Var.show();
                            hm.d3(m65Var, Math.max(0L, i12 - s65Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            s65Var2.u(o65Var);
                            d41.c0(s65.h("display signing data", e));
                            return;
                        }
                    }
                    c C = c.C(i10);
                    s65 s65Var3 = C.g;
                    r65 r65Var = o65Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final ym7 ym7Var2 = new ym7(context, wqbVar, new View[0]);
                    ym7Var2.F0(brb.v0(brb.a7, wqbVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    df0 df0Var2 = new df0(context);
                    df0Var2.setRoundRadius(hm.L(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        s65Var = s65Var3;
                        i = i10;
                        z = equals2;
                        df0Var2.q(ep5.p(r0d.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        s65Var = s65Var3;
                        i = i10;
                        z = equals2;
                    }
                    linearLayout7.addView(df0Var2, dve.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742815;
                    } else {
                        i2 = 2131742814;
                    }
                    TextView v8 = s65.v(context, nd6.V(null, null, i2, tonconnectsession2.manifest.name), 20, wqbVar);
                    v8.setTypeface(hm.o());
                    linearLayout7.addView(v8, dve.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String J0 = hm.J0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(J0)) {
                        linearLayout7.addView(s65.g(context, J0, wqbVar), dve.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    kuc kucVar = new kuc(context, 2131232835, 24);
                    kucVar.getCardHolderView().setMaxLines(2);
                    kucVar.getCardHolderView().setSingleLine(false);
                    List<q65> list = r65Var.b;
                    long j2 = r65Var.c;
                    kucVar.setCardHolder(gwc.a0(((q65) list.get(0)).a));
                    kucVar.getBalanceView().setText(s65.j(j2));
                    kucVar.getUsdBalanceView().setText(C.q(j2, false));
                    linearLayout7.addView(kucVar, dve.o(-1, -2));
                    kucVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            ym7 ym7Var3 = ym7Var2;
                            switch (b2) {
                                case 0:
                                    is1 is1Var = ym7Var3.l1;
                                    if (1 < ym7Var3.m1.size() && 1 != is1Var.getCurrentPosition()) {
                                        for (View view2 : is1Var.getViewPages()) {
                                            if (view2 != null) {
                                                hm.t1(view2);
                                            }
                                        }
                                        is1Var.F(1);
                                        return;
                                    }
                                    return;
                                default:
                                    is1 is1Var2 = ym7Var3.l1;
                                    if (ym7Var3.m1.size() > 0 && is1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : is1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                hm.t1(view3);
                                            }
                                        }
                                        is1Var2.F(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    xm7 xm7Var2 = new xm7(context);
                    xm7Var2.getContent().addView(linearLayout7, dve.c(-2.0f, -1));
                    ym7Var2.E0(xm7Var2);
                    ViewGroup j3 = mk9.j(context, 1);
                    LinearLayout j4 = mk9.j(context, 0);
                    j3.addView(j4, dve.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231244);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i18 = brb.i6;
                    hg0 f02 = brb.f0(brb.v0(i18, wqbVar), 1, -1);
                    wrb M4 = asb.M(i18);
                    imageView.setBackground(f02);
                    asb.j(imageView, f02, null, M4, wqbVar);
                    int i19 = brb.G6;
                    asb.s(imageView, i19, wqbVar, PorterDuff.Mode.SRC_IN);
                    s1f.a(imageView);
                    j4.addView(imageView, dve.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    df0 df0Var3 = new df0(context);
                    df0Var3.setRoundRadius(hm.L(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = j3;
                        df0Var3.q(ep5.p(r0d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = j3;
                    }
                    j4.addView(df0Var3, dve.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    j4.addView(linearLayout8, dve.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(hm.o());
                    asb.X(textView, i19, wqbVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, dve.o(-1, -2));
                    textView.setText(nd6.M0(2131742786, null));
                    if (!TextUtils.isEmpty(J0)) {
                        TextView textView2 = new TextView(context);
                        asb.X(textView2, brb.z6, wqbVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, dve.o(-1, -2));
                        textView2.setText(J0);
                    } else {
                        i3 = 1;
                    }
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = i3;
                            ym7 ym7Var3 = ym7Var2;
                            switch (b2) {
                                case 0:
                                    is1 is1Var = ym7Var3.l1;
                                    if (1 < ym7Var3.m1.size() && 1 != is1Var.getCurrentPosition()) {
                                        for (View view2 : is1Var.getViewPages()) {
                                            if (view2 != null) {
                                                hm.t1(view2);
                                            }
                                        }
                                        is1Var.F(1);
                                        return;
                                    }
                                    return;
                                default:
                                    is1 is1Var2 = ym7Var3.l1;
                                    if (ym7Var3.m1.size() > 0 && is1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : is1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                hm.t1(view3);
                                            }
                                        }
                                        is1Var2.F(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout9 = new LinearLayout(context);
                    linearLayout9.setOrientation(i3);
                    LinearLayout F = s65.F(context, nd6.M0(2131742650, null), wqbVar);
                    String C2 = s65.C(((q65) list.get(0)).a);
                    SpannableStringBuilder w = c.w(j2, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C2;
                        objArr[i3] = valueOf;
                        V = nd6.V(null, null, 2131742574, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C2;
                        V = nd6.V(null, null, 2131742575, objArr2);
                    }
                    F.addView(s65.b(context, w, V, null, null, wqbVar), dve.o(-1, -2));
                    linearLayout9.addView(F, dve.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F2 = s65.F(context, nd6.M0(2131742826, null), wqbVar);
                    for (q65 q65Var : list) {
                        if (q65Var.b != null && q65Var.d == null) {
                            i6 = 2131742772;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742580;
                        }
                        F2.addView(s65.b(context, nd6.M0(i6, str), nd6.V(str, str, 2131742575, s65.C(q65Var.a)), s65.a(-q65Var.e), q65Var.d, wqbVar), dve.o(-1, -2));
                    }
                    linearLayout9.addView(F2, dve.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    ak3 ak3Var2 = new ak3(context, (byte) 2);
                    ak3Var2.setFillViewport(false);
                    ak3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(ak3Var2, dve.o(-1, -2));
                    xm7 xm7Var3 = new xm7(context);
                    xm7Var3.getContent().addView(viewGroup2, dve.c(-2.0f, -1));
                    ym7Var2.E0(xm7Var3);
                    LinearLayout j5 = mk9.j(context, 1);
                    TextView v9 = s65.v(context, null, 14, wqbVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new xc6(hm.L(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(nd6.V(null, null, 2131742738, spannableStringBuilder));
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    asb.X(v9, brb.z6, wqbVar);
                    j5.addView(v9, dve.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(16.0f));
                    c61 c61Var2 = new c61(wqbVar, context, true);
                    c61Var2.setRoundRadius(24);
                    c61Var2.e();
                    c61Var2.setText(nd6.M0(2131742762, null));
                    linearLayout10.addView(c61Var2, dve.m(1.0f, 0, 44, 0, 6, 0));
                    c61 i20 = yqb.i(24, wqbVar, context, true);
                    if (z) {
                        i5 = 2131742611;
                    } else {
                        i5 = 2131742787;
                    }
                    i20.setText(nd6.M0(i5, null));
                    i20.setEnabled(false);
                    linearLayout10.addView(i20, dve.m(1.0f, 0, 44, 6, 0, 0));
                    j5.addView(linearLayout10);
                    ym7Var2.G0(j5);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final s65 s65Var4 = s65Var;
                    final a65 a65Var = new a65(o65Var, zArr3, i20, c61Var2, s65Var4, ym7Var2, zArr2, wqbVar);
                    i20.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            a65 a65Var2 = a65Var;
                            switch (b2) {
                                case 0:
                                    a65Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    a65Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    c61Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            a65 a65Var2 = a65Var;
                            switch (b2) {
                                case 0:
                                    a65Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    a65Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final m65 m65Var2 = new m65(zArr2, o65Var, ym7Var2, (byte) 1);
                    long j6 = i12;
                    long j7 = r65Var.a;
                    if (j7 == 0) {
                        j7 = Long.MAX_VALUE;
                    }
                    o65Var.r = new qi4(ym7Var2, (byte) 28);
                    ym7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            u76 u76Var2 = u76Var;
                            o65 o65Var2 = o65Var;
                            s65 s65Var32 = s65Var4;
                            Runnable runnable = m65Var2;
                            boolean[] zArr22 = zArr2;
                            m65 m65Var22 = (m65) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    hm.r(m65Var22);
                                    s65Var32.u(o65Var2);
                                    if (u76Var2 != null) {
                                        u76Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    hm.r(m65Var22);
                                    s65Var32.u(o65Var2);
                                    if (u76Var2 != null) {
                                        u76Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ym7Var2.show();
                    hm.d3(m65Var2, Math.max(0L, Math.min(j6, j7) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    m82 m82Var = new m82(zArr2, o65Var, zArr3, i20, z, C, v9, ym7Var2, wqbVar);
                    WalletEngine2 walletEngine2 = s65Var4.b.b;
                    if (!o65Var.n && !s65Var4.i(o65Var) && s65Var4.A(o65Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(r65Var, new gu(s65Var4, o65Var, m82Var, (byte) 21));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(r65Var, new p(s65Var4, o65Var, m82Var, (byte) 21));
                            return;
                        }
                    }
                    m82Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    d41.c0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                l11 l11Var = (l11) obj5;
                ye7 ye7Var = (ye7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (l11Var != null) {
                    l11Var.b();
                }
                if (user2 != null) {
                    ye7Var.j4(user2, false, false);
                    ye7Var.g3(user2, 0, true, null);
                }
                launchActivity.m0(i10, user.id, tL_error);
                return;
            case 2:
                c86 c86Var = (c86) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = c86Var.a;
                c86Var.h = -1;
                if (!c86Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        c86Var.c();
                        if (c86Var.a()) {
                            c86.d().g0(tL_error2, false);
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
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(c86Var.b).getCurrentTime()) {
                                    if (c86Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                        c86Var.c();
                                        s65.q(c86Var.a, c86Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new u76(c86Var, str7, (byte) 3));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i21 = this.b;
                    if (i21 < 10) {
                        o97 o97Var = new o97(c86Var, str5, str6, str7, i21, (byte) 20);
                        c86Var.i = o97Var;
                        hm.d3(o97Var, 500L);
                        return;
                    }
                    c86Var.c();
                    if (c86Var.a()) {
                        d41.c0(nd6.M0(2131742592, null));
                        return;
                    }
                    return;
                }
                c86Var.c();
                return;
            case 3:
                kfc kfcVar = (kfc) obj4;
                vk0 vk0Var = (vk0) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((ie) obj5).dismiss();
                if (tL_error3 != null) {
                    kfcVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        vk0Var.c(context2, new z23(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new x18(new po1(kfcVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                        hm.c3(new z35(kfcVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    kfcVar.a(null, e3.getMessage());
                    return;
                }
            default:
                c61 c61Var3 = (c61) obj6;
                my0 my0Var = (my0) obj5;
                View view = (View) obj4;
                hn2 hn2Var = (hn2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c61Var3.setLoading(false);
                if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
                    Uri parse = Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new d41(my0Var.F, my0Var.J0).f0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i10).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i10).isTestBackend();
                    StringBuilder p = ht2.p("wear-auth: sending /token account=", i10, " dcId=", currentDatacenterId, " isTest=");
                    p.append(isTestBackend);
                    fd4.b(p.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = szc.a(hn2Var, queryParameter, currentDatacenterId, isTestBackend);
                        x9d x9dVar = new tb4(applicationContext, y15.c).i;
                        r8e r8eVar = new r8e(x9dVar, (String) hn2Var.e, "/tg-wear-auth/token", a);
                        x9dVar.b.d(0, r8eVar);
                        zjd.a(r8eVar, jh5.f).addOnSuccessListener(new sz9(hn2Var, c61Var3, (byte) 27)).addOnFailureListener(new qzc(c61Var3, (byte) 1));
                        my0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        fd4.g(e4, true);
                        new d41(my0Var.F, my0Var.J0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = my0Var.F;
                if (tL_error4 != null) {
                    um8.u(frameLayout, my0Var.J0, tL_error4, false);
                    return;
                } else {
                    new d41(frameLayout, my0Var.J0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public y55(c61 c61Var, my0 my0Var, int i, View view, hn2 hn2Var) {
        this.c = c61Var;
        this.d = my0Var;
        this.b = i;
        this.e = view;
        this.f = hn2Var;
    }

    public y55(c86 c86Var, String str, String str2, String str3, int i) {
        this.c = c86Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public y55(Context context, int i, c cVar, wqb wqbVar, u76 u76Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = wqbVar;
        this.f = u76Var;
    }

    public y55(LaunchActivity launchActivity, l11 l11Var, ye7 ye7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = l11Var;
        this.e = ye7Var;
        this.b = i;
        this.f = user;
    }
}
