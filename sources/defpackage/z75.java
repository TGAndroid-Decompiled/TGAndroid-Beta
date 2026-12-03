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
public final class z75 implements jic {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public z75(qd qdVar, jic jicVar, g43 g43Var, Context context, int i) {
        this.d = qdVar;
        this.e = jicVar;
        this.f = g43Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        t85 t85Var;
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
                final v96 v96Var = (v96) obj3;
                final p85 p85Var = (p85) obj;
                String str2 = (String) obj2;
                if (p85Var != null) {
                    int i12 = p85Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = p85Var.a;
                    String str3 = p85Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || mka.v || mka.A || ygc.t0 != i10) {
                            cVar.g.u(p85Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final t85 t85Var2 = c.D(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(p85Var.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            vo7 vo7Var = new vo7(context, stbVar, new View[0]);
                            vo7Var.z0(wtb.v0(wtb.a7, stbVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView k = en4.k(context, 2131231247);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            uub.s(k, wtb.G6, stbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = wtb.i6;
                            fg0 f0 = wtb.f0(wtb.v0(i13, stbVar), 1, -1);
                            qub M = uub.M(i13);
                            k.setBackground(f0);
                            uub.j(k, f0, null, M, stbVar);
                            k.setContentDescription(qf6.M0(2131751998, null));
                            k.setOnClickListener(new jg3(p85Var, vo7Var, (byte) 22));
                            linearLayout2.addView(k, sye.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            bf0 bf0Var = new bf0(context);
                            bf0Var.setRoundRadius(pl.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                bf0Var.q(er5.p(b4d.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(bf0Var, sye.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = t85.v(context, qf6.M0(2131742626, null), 18, stbVar);
                            v.setTypeface(pl.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, sye.o(-1, -2));
                            TextView v2 = t85.v(context, pl.K0(tonconnectsession2.manifest.url, false), 14, stbVar);
                            int i14 = wtb.z6;
                            uub.X(v2, i14, stbVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, sye.o(-1, -2));
                            linearLayout2.addView(linearLayout3, sye.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, sye.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(pl.M(20.0f), pl.M(16.0f), pl.M(20.0f), pl.M(16.0f));
                            int M2 = pl.M(16.0f);
                            int i15 = wtb.d6;
                            ShapeDrawable b0 = wtb.b0(M2, wtb.v0(i15, stbVar));
                            qub M3 = uub.M(i15);
                            linearLayout4.setBackground(b0);
                            uub.j(linearLayout4, b0, M3, null, stbVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = qf6.M0(2131742818, null);
                                i7 = 16;
                            }
                            TextView v3 = t85.v(context, M0, i7, stbVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = t85.v(context, qf6.M0(2131742625, null), 14, stbVar);
                                v4.setGravity(3);
                                v4.setTypeface(pl.o());
                                uub.X(v4, wtb.L6, stbVar);
                                linearLayout4.addView(v4, sye.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -2;
                                i9 = -1;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = t85.v(context, "!", 12, stbVar);
                                v5.setTypeface(pl.o());
                                v5.setTextColor(-1);
                                int M4 = pl.M(8.0f);
                                int i16 = wtb.q7;
                                ShapeDrawable b02 = wtb.b0(M4, wtb.v0(i16, stbVar));
                                qub M5 = uub.M(i16);
                                v5.setBackground(b02);
                                uub.j(v5, b02, M5, null, stbVar);
                                linearLayout5.addView(v5, sye.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = t85.v(context, qf6.M0(2131742819, null), 14, stbVar);
                                v6.setGravity(3);
                                v6.setTypeface(pl.o());
                                i8 = -2;
                                i9 = -1;
                                linearLayout5.addView(v6, sye.o(-1, -2));
                                linearLayout4.addView(linearLayout5, sye.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, sye.o(i9, i8));
                            if (equals) {
                                v3.setOnClickListener(new vz4(jSONObject, vo7Var, stbVar, (byte) 3));
                            }
                            sk3 sk3Var = new sk3(context, (byte) 1);
                            sk3Var.addView(linearLayout4);
                            linearLayout.addView(sk3Var, sye.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            uo7 uo7Var = new uo7(context);
                            uo7Var.getContent().addView(linearLayout, sye.c(-2.0f, -1));
                            vo7Var.y0(uo7Var);
                            LinearLayout i17 = ep9.i(context, 1);
                            if (equals) {
                                TextView v7 = t85.v(context, qf6.M0(2131742644, null), 14, stbVar);
                                v7.setGravity(3);
                                uub.X(v7, i14, stbVar);
                                i17.addView(v7, sye.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
                            b61 b61Var = new b61(stbVar, context, true);
                            b61Var.setRoundRadius(24);
                            b61Var.e();
                            b61Var.setText(qf6.M0(2131752562, null));
                            b61 i18 = zzb.i(24, stbVar, context, true);
                            i18.setText(qf6.M0(2131742627, null));
                            i18.setEnabled(false);
                            linearLayout6.addView(b61Var, sye.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i18, sye.m(1.0f, 0, 44, 6, 0, 0));
                            i17.addView(linearLayout6);
                            vo7Var.A0(i17);
                            vo7Var.x0 = new gu(p85Var, (byte) 1);
                            ph4 ph4Var = new ph4(sk3Var, p85Var, i18, (byte) 16);
                            sk3Var.getViewTreeObserver().addOnScrollChangedListener(new kd(ph4Var, (byte) 1));
                            sk3Var.getViewTreeObserver().addOnGlobalLayoutListener(new e85(ph4Var, (byte) 0));
                            final f85 f85Var = new f85(i18, b61Var, t85Var2, p85Var, vo7Var, stbVar, ph4Var);
                            i18.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    f85 f85Var2 = f85Var;
                                    switch (b2) {
                                        case 0:
                                            f85Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            f85Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            b61Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    f85 f85Var2 = f85Var;
                                    switch (b2) {
                                        case 0:
                                            f85Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            f85Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final n85 n85Var = new n85(zArr, p85Var, vo7Var, (byte) 0);
                            p85Var.r = new vl4(vo7Var, (byte) 27);
                            vo7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    v96 v96Var2 = v96Var;
                                    p85 p85Var2 = p85Var;
                                    t85 t85Var3 = t85Var2;
                                    Runnable runnable = n85Var;
                                    boolean[] zArr2 = zArr;
                                    n85 n85Var2 = (n85) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            pl.r(n85Var2);
                                            t85Var3.u(p85Var2);
                                            if (v96Var2 != null) {
                                                v96Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            pl.r(n85Var2);
                                            t85Var3.u(p85Var2);
                                            if (v96Var2 != null) {
                                                v96Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            vo7Var.show();
                            pl.f3(n85Var, Math.max(0L, i12 - t85Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            t85Var2.u(p85Var);
                            c41.c0(t85.h("display signing data", e));
                            return;
                        }
                    }
                    c D = c.D(i10);
                    t85 t85Var3 = D.g;
                    s85 s85Var = p85Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final vo7 vo7Var2 = new vo7(context, stbVar, new View[0]);
                    vo7Var2.z0(wtb.v0(wtb.a7, stbVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    bf0 bf0Var2 = new bf0(context);
                    bf0Var2.setRoundRadius(pl.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        t85Var = t85Var3;
                        i = i10;
                        z = equals2;
                        bf0Var2.q(er5.p(b4d.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        t85Var = t85Var3;
                        i = i10;
                        z = equals2;
                    }
                    linearLayout7.addView(bf0Var2, sye.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742831;
                    } else {
                        i2 = 2131742830;
                    }
                    TextView v8 = t85.v(context, qf6.V(null, null, i2, tonconnectsession2.manifest.name), 20, stbVar);
                    v8.setTypeface(pl.o());
                    linearLayout7.addView(v8, sye.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String K0 = pl.K0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(K0)) {
                        linearLayout7.addView(t85.g(context, K0, stbVar), sye.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    lxc lxcVar = new lxc(context, 2131232838, 24);
                    lxcVar.getCardHolderView().setMaxLines(2);
                    lxcVar.getCardHolderView().setSingleLine(false);
                    List<r85> list = s85Var.b;
                    long j = s85Var.c;
                    lxcVar.setCardHolder(hzc.a0(((r85) list.get(0)).a));
                    lxcVar.getBalanceView().setText(t85.j(j));
                    lxcVar.getUsdBalanceView().setText(D.q(j, false));
                    linearLayout7.addView(lxcVar, sye.o(-1, -2));
                    lxcVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            vo7 vo7Var3 = vo7Var2;
                            switch (b2) {
                                case 0:
                                    js1 js1Var = vo7Var3.h1;
                                    if (1 < vo7Var3.i1.size() && 1 != js1Var.getCurrentPosition()) {
                                        for (View view2 : js1Var.getViewPages()) {
                                            if (view2 != null) {
                                                pl.v1(view2);
                                            }
                                        }
                                        js1Var.D(1);
                                        return;
                                    }
                                    return;
                                default:
                                    js1 js1Var2 = vo7Var3.h1;
                                    if (vo7Var3.i1.size() > 0 && js1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : js1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                pl.v1(view3);
                                            }
                                        }
                                        js1Var2.D(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    uo7 uo7Var2 = new uo7(context);
                    uo7Var2.getContent().addView(linearLayout7, sye.c(-2.0f, -1));
                    vo7Var2.y0(uo7Var2);
                    ViewGroup i19 = ep9.i(context, 1);
                    LinearLayout i20 = ep9.i(context, 0);
                    i19.addView(i20, sye.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231246);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i21 = wtb.i6;
                    fg0 f02 = wtb.f0(wtb.v0(i21, stbVar), 1, -1);
                    qub M6 = uub.M(i21);
                    imageView.setBackground(f02);
                    uub.j(imageView, f02, null, M6, stbVar);
                    int i22 = wtb.G6;
                    uub.s(imageView, i22, stbVar, PorterDuff.Mode.SRC_IN);
                    d5f.a(imageView);
                    i20.addView(imageView, sye.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    bf0 bf0Var3 = new bf0(context);
                    bf0Var3.setRoundRadius(pl.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = i19;
                        bf0Var3.q(er5.p(b4d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = i19;
                    }
                    i20.addView(bf0Var3, sye.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    i20.addView(linearLayout8, sye.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(pl.o());
                    uub.X(textView, i22, stbVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, sye.o(-1, -2));
                    textView.setText(qf6.M0(2131742802, null));
                    if (!TextUtils.isEmpty(K0)) {
                        TextView textView2 = new TextView(context);
                        uub.X(textView2, wtb.z6, stbVar);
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
                            vo7 vo7Var3 = vo7Var2;
                            switch (b2) {
                                case 0:
                                    js1 js1Var = vo7Var3.h1;
                                    if (1 < vo7Var3.i1.size() && 1 != js1Var.getCurrentPosition()) {
                                        for (View view2 : js1Var.getViewPages()) {
                                            if (view2 != null) {
                                                pl.v1(view2);
                                            }
                                        }
                                        js1Var.D(1);
                                        return;
                                    }
                                    return;
                                default:
                                    js1 js1Var2 = vo7Var3.h1;
                                    if (vo7Var3.i1.size() > 0 && js1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : js1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                pl.v1(view3);
                                            }
                                        }
                                        js1Var2.D(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout9 = new LinearLayout(context);
                    linearLayout9.setOrientation(i3);
                    LinearLayout F = t85.F(context, qf6.M0(2131742666, null), stbVar);
                    String C = t85.C(((r85) list.get(0)).a);
                    SpannableStringBuilder w = c.w(j, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = qf6.V(null, null, 2131742531, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = qf6.V(null, null, 2131742532, objArr2);
                    }
                    F.addView(t85.b(context, w, V, null, null, stbVar), sye.o(-1, -2));
                    linearLayout9.addView(F, sye.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F2 = t85.F(context, qf6.M0(2131742842, null), stbVar);
                    for (r85 r85Var : list) {
                        if (r85Var.b != null && r85Var.d == null) {
                            i6 = 2131742788;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742537;
                        }
                        F2.addView(t85.b(context, qf6.M0(i6, str), qf6.V(str, str, 2131742532, t85.C(r85Var.a)), t85.a(-r85Var.e), r85Var.d, stbVar), sye.o(-1, -2));
                    }
                    linearLayout9.addView(F2, sye.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    sk3 sk3Var2 = new sk3(context, (byte) 2);
                    sk3Var2.setFillViewport(false);
                    sk3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(sk3Var2, sye.o(-1, -2));
                    uo7 uo7Var3 = new uo7(context);
                    uo7Var3.getContent().addView(viewGroup2, sye.c(-2.0f, -1));
                    vo7Var2.y0(uo7Var3);
                    LinearLayout i23 = ep9.i(context, 1);
                    TextView v9 = t85.v(context, null, 14, stbVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new ze6(pl.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(qf6.V(null, null, 2131742754, spannableStringBuilder));
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    uub.X(v9, wtb.z6, stbVar);
                    i23.addView(v9, sye.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(16.0f));
                    b61 b61Var2 = new b61(stbVar, context, true);
                    b61Var2.setRoundRadius(24);
                    b61Var2.e();
                    b61Var2.setText(qf6.M0(2131742778, null));
                    linearLayout10.addView(b61Var2, sye.m(1.0f, 0, 44, 0, 6, 0));
                    b61 i24 = zzb.i(24, stbVar, context, true);
                    if (z) {
                        i5 = 2131742627;
                    } else {
                        i5 = 2131742803;
                    }
                    i24.setText(qf6.M0(i5, null));
                    i24.setEnabled(false);
                    linearLayout10.addView(i24, sye.m(1.0f, 0, 44, 6, 0, 0));
                    i23.addView(linearLayout10);
                    vo7Var2.A0(i23);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final t85 t85Var4 = t85Var;
                    final b85 b85Var = new b85(p85Var, zArr3, i24, b61Var2, t85Var4, vo7Var2, zArr2, stbVar);
                    i24.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            b85 b85Var2 = b85Var;
                            switch (b2) {
                                case 0:
                                    b85Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    b85Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    b61Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            b85 b85Var2 = b85Var;
                            switch (b2) {
                                case 0:
                                    b85Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    b85Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final n85 n85Var2 = new n85(zArr2, p85Var, vo7Var2, (byte) 1);
                    long j2 = i12;
                    long j3 = s85Var.a;
                    if (j3 == 0) {
                        j3 = Long.MAX_VALUE;
                    }
                    p85Var.r = new vl4(vo7Var2, (byte) 27);
                    vo7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            v96 v96Var2 = v96Var;
                            p85 p85Var2 = p85Var;
                            t85 t85Var32 = t85Var4;
                            Runnable runnable = n85Var2;
                            boolean[] zArr22 = zArr2;
                            n85 n85Var22 = (n85) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    pl.r(n85Var22);
                                    t85Var32.u(p85Var2);
                                    if (v96Var2 != null) {
                                        v96Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    pl.r(n85Var22);
                                    t85Var32.u(p85Var2);
                                    if (v96Var2 != null) {
                                        v96Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    vo7Var2.show();
                    pl.f3(n85Var2, Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    z82 z82Var = new z82(zArr2, p85Var, zArr3, i24, z, D, v9, vo7Var2, stbVar);
                    WalletEngine2 walletEngine2 = t85Var4.b.b;
                    if (!p85Var.n && !t85Var4.i(p85Var) && t85Var4.A(p85Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(s85Var, new tt(t85Var4, p85Var, z82Var, (byte) 22));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(s85Var, new p(t85Var4, p85Var, z82Var, (byte) 21));
                            return;
                        }
                    }
                    z82Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    c41.c0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                k11 k11Var = (k11) obj5;
                ah7 ah7Var = (ah7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (k11Var != null) {
                    k11Var.b();
                }
                if (user2 != null) {
                    ah7Var.j4(user2, false, false);
                    ah7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i10, user.id, tL_error);
                return;
            case 2:
                da6 da6Var = (da6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = da6Var.a;
                da6Var.h = -1;
                if (!da6Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        da6Var.c();
                        if (da6Var.a()) {
                            da6.d().g0(tL_error2, false);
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
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(da6Var.b).getCurrentTime()) {
                                    if (da6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                        da6Var.c();
                                        t85.q(da6Var.a, da6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new v96(da6Var, str7, (byte) 3));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i25 = this.b;
                    if (i25 < 10) {
                        ob7 ob7Var = new ob7(da6Var, str5, str6, str7, i25, (byte) 20);
                        da6Var.i = ob7Var;
                        pl.f3(ob7Var, 500L);
                        return;
                    }
                    da6Var.c();
                    if (da6Var.a()) {
                        c41.c0(qf6.M0(2131742549, null));
                        return;
                    }
                    return;
                }
                da6Var.c();
                return;
            case 3:
                jic jicVar = (jic) obj4;
                g43 g43Var = (g43) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((qd) obj5).dismiss();
                if (tL_error3 != null) {
                    jicVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        g43Var.c(context2, new r33(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new o48(new oo1(jicVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                        pl.e3(new s55(jicVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    jicVar.a(null, e3.getMessage());
                    return;
                }
            default:
                b61 b61Var3 = (b61) obj6;
                ly0 ly0Var = (ly0) obj5;
                View view = (View) obj4;
                sn2 sn2Var = (sn2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                b61Var3.setLoading(false);
                if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
                    Uri parse = Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new c41(ly0Var.E, ly0Var.H0).f0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i10).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i10).isTestBackend();
                    StringBuilder o = zt2.o("wear-auth: sending /token account=", i10, " dcId=", currentDatacenterId, " isTest=");
                    o.append(isTestBackend);
                    ve4.b(o.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = b3d.a(sn2Var, queryParameter, currentDatacenterId, isTestBackend);
                        fdd fddVar = new jd4(applicationContext, r35.c).i;
                        ybe ybeVar = new ybe(fddVar, (String) sn2Var.e, "/tg-wear-auth/token", a);
                        fddVar.b.d(0, ybeVar);
                        lnd.a(ybeVar, lj5.f).addOnSuccessListener(new k2a(sn2Var, b61Var3, (byte) 27)).addOnFailureListener(new z2d(b61Var3, (byte) 1));
                        ly0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        ve4.g(e4, true);
                        new c41(ly0Var.E, ly0Var.H0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = ly0Var.E;
                if (tL_error4 != null) {
                    op8.u(frameLayout, ly0Var.H0, tL_error4, false);
                    return;
                } else {
                    new c41(frameLayout, ly0Var.H0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public z75(b61 b61Var, ly0 ly0Var, int i, View view, sn2 sn2Var) {
        this.c = b61Var;
        this.d = ly0Var;
        this.b = i;
        this.e = view;
        this.f = sn2Var;
    }

    public z75(da6 da6Var, String str, String str2, String str3, int i) {
        this.c = da6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public z75(Context context, int i, c cVar, stb stbVar, v96 v96Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = stbVar;
        this.f = v96Var;
    }

    public z75(LaunchActivity launchActivity, k11 k11Var, ah7 ah7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = k11Var;
        this.e = ah7Var;
        this.b = i;
        this.f = user;
    }
}
