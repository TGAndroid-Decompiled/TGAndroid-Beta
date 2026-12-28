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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class yb5 implements w7f {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public yb5(ze zeVar, w7f w7fVar, d43 d43Var, Context context, int i) {
        this.d = zeVar;
        this.e = w7fVar;
        this.f = d43Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        pc5 pc5Var;
        sc5 sc5Var;
        int i;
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
        ssc sscVar;
        e T;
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
                wie wieVar = (wie) obj4;
                final tc6 tc6Var = (tc6) obj3;
                final pc5 pc5Var2 = (pc5) obj;
                String str2 = (String) obj2;
                if (pc5Var2 != null) {
                    int i12 = pc5Var2.c;
                    ssc sscVar2 = pc5Var2.a;
                    String str3 = pc5Var2.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.M1 || fna.v || fna.A || b6f.w0 != i10) {
                            cVar.g.u(pc5Var2);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final sc5 sc5Var2 = c.F(i10).g;
                        try {
                            JSONObject c = twh.c(pc5Var2.k);
                            boolean equals = "text".equals(c.optString("type"));
                            or7 or7Var = new or7(context, wieVar, new View[0]);
                            or7Var.A0(aje.u0(aje.U6, wieVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView l = rh4.l(context, 2131231250);
                            l.setScaleType(ImageView.ScaleType.CENTER);
                            cke.s(l, aje.A6, wieVar, PorterDuff.Mode.SRC_IN);
                            int i13 = aje.c6;
                            wu9 d0 = aje.d0(aje.u0(i13, wieVar), 1, -1);
                            yje M = cke.M(i13);
                            l.setBackground(d0);
                            cke.j(l, d0, null, M, wieVar);
                            l.setContentDescription(ki6.M0(2131751964, null));
                            l.setOnClickListener(new uh3(pc5Var2, or7Var, (byte) 25));
                            linearLayout2.addView(l, nqh.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            cg0 cg0Var = new cg0(context);
                            cg0Var.setRoundRadius(nm.M(22.0f));
                            f2d f2dVar = sscVar2.manifest.icon;
                            if (f2dVar != null) {
                                cg0Var.q(yt5.p(zuf.c(f2dVar)), "44_44", null, sscVar2.manifest);
                            }
                            linearLayout2.addView(cg0Var, nqh.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = sc5.v(context, ki6.M0(2131742433, null), 18, wieVar);
                            v.setTypeface(nm.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, nqh.o(-1, -2));
                            TextView v2 = sc5.v(context, nm.L0(sscVar2.manifest.url, false), 14, wieVar);
                            int i14 = aje.t6;
                            cke.X(v2, i14, wieVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, nqh.o(-1, -2));
                            linearLayout2.addView(linearLayout3, nqh.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, nqh.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(nm.M(20.0f), nm.M(16.0f), nm.M(20.0f), nm.M(16.0f));
                            int M2 = nm.M(16.0f);
                            int i15 = aje.X5;
                            ShapeDrawable Z = aje.Z(M2, aje.u0(i15, wieVar));
                            yje M3 = cke.M(i15);
                            linearLayout4.setBackground(Z);
                            cke.j(linearLayout4, Z, M3, null, wieVar);
                            if (equals) {
                                M0 = c.optString("text");
                                i7 = 14;
                            } else {
                                M0 = ki6.M0(2131742627, null);
                                i7 = 16;
                            }
                            TextView v3 = sc5.v(context, M0, i7, wieVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = sc5.v(context, ki6.M0(2131742432, null), 14, wieVar);
                                v4.setGravity(3);
                                v4.setTypeface(nm.o());
                                cke.X(v4, aje.F6, wieVar);
                                linearLayout4.addView(v4, nqh.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = sc5.v(context, "!", 12, wieVar);
                                v5.setTypeface(nm.o());
                                v5.setTextColor(-1);
                                int M4 = nm.M(8.0f);
                                int i16 = aje.k7;
                                ShapeDrawable Z2 = aje.Z(M4, aje.u0(i16, wieVar));
                                yje M5 = cke.M(i16);
                                v5.setBackground(Z2);
                                cke.j(v5, Z2, M5, null, wieVar);
                                linearLayout5.addView(v5, nqh.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = sc5.v(context, ki6.M0(2131742628, null), 14, wieVar);
                                v6.setGravity(3);
                                v6.setTypeface(nm.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, nqh.o(-1, -2));
                                linearLayout4.addView(linearLayout5, nqh.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, nqh.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new k35(c, or7Var, wieVar, (byte) 3));
                            }
                            bm3 bm3Var = new bm3(context, (byte) 1);
                            bm3Var.addView(linearLayout4);
                            linearLayout.addView(bm3Var, nqh.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            nr7 nr7Var = new nr7(context);
                            nr7Var.getContent().addView(linearLayout, nqh.c(-2.0f, -1));
                            or7Var.z0(nr7Var);
                            LinearLayout j = g59.j(context, 1);
                            if (equals) {
                                TextView v7 = sc5.v(context, ki6.M0(2131742451, null), 14, wieVar);
                                v7.setGravity(3);
                                cke.X(v7, i14, wieVar);
                                j.addView(v7, nqh.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                            v61 v61Var = new v61(wieVar, context, true);
                            v61Var.setRoundRadius(24);
                            v61Var.e();
                            v61Var.setText(ki6.M0(2131752532, null));
                            v61 h = emb.h(24, wieVar, context, true);
                            h.setText(ki6.M0(2131742434, null));
                            h.setEnabled(false);
                            linearLayout6.addView(v61Var, nqh.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(h, nqh.m(1.0f, 0, 44, 6, 0, 0));
                            j.addView(linearLayout6);
                            or7Var.B0(j);
                            or7Var.A0 = new cv(pc5Var2, (byte) 1);
                            rj4 rj4Var = new rj4(bm3Var, pc5Var2, h, (byte) 16);
                            bm3Var.getViewTreeObserver().addOnScrollChangedListener(new le(rj4Var, (byte) 1));
                            bm3Var.getViewTreeObserver().addOnGlobalLayoutListener(new dc5(rj4Var, (byte) 0));
                            final ec5 ec5Var = new ec5(h, v61Var, sc5Var2, pc5Var2, or7Var, wieVar, rj4Var);
                            h.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    ec5 ec5Var2 = ec5Var;
                                    switch (b2) {
                                        case 0:
                                            ec5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            ec5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            v61Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    ec5 ec5Var2 = ec5Var;
                                    switch (b2) {
                                        case 0:
                                            ec5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            ec5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final nc5 nc5Var = new nc5(zArr, pc5Var2, or7Var, (byte) 0);
                            pc5Var2.r = new r45(or7Var, (byte) 8);
                            or7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    tc6 tc6Var2 = tc6Var;
                                    pc5 pc5Var3 = pc5Var2;
                                    sc5 sc5Var3 = sc5Var2;
                                    Runnable runnable = nc5Var;
                                    boolean[] zArr2 = zArr;
                                    nc5 nc5Var2 = (nc5) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            nm.r(nc5Var2);
                                            sc5Var3.u(pc5Var3);
                                            if (tc6Var2 != null) {
                                                tc6Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            nm.r(nc5Var2);
                                            sc5Var3.u(pc5Var3);
                                            if (tc6Var2 != null) {
                                                tc6Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            or7Var.show();
                            nm.i3(nc5Var, Math.max(0L, i12 - sc5Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            sc5Var2.u(pc5Var2);
                            u41.c0(sc5.h("display signing data", e));
                            return;
                        }
                    }
                    c F = c.F(i10);
                    sc5 sc5Var3 = F.g;
                    rc5 rc5Var = pc5Var2.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final or7 or7Var2 = new or7(context, wieVar, new View[0]);
                    or7Var2.A0(aje.u0(aje.U6, wieVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    cg0 cg0Var2 = new cg0(context);
                    cg0Var2.setRoundRadius(nm.M(38.0f));
                    f2d f2dVar2 = sscVar2.manifest.icon;
                    if (f2dVar2 != null) {
                        pc5Var = pc5Var2;
                        sc5Var = sc5Var3;
                        i = i10;
                        cg0Var2.q(yt5.p(zuf.c(f2dVar2)), "76_76", null, sscVar2.manifest);
                    } else {
                        pc5Var = pc5Var2;
                        sc5Var = sc5Var3;
                        i = i10;
                    }
                    linearLayout7.addView(cg0Var2, nqh.t(76, 76, 1, 0, 24, 0, 0));
                    if (equals2) {
                        i2 = 2131742640;
                    } else {
                        i2 = 2131742639;
                    }
                    TextView v8 = sc5.v(context, ki6.V(null, null, i2, sscVar2.manifest.name), 20, wieVar);
                    v8.setTypeface(nm.o());
                    linearLayout7.addView(v8, nqh.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String L0 = nm.L0(sscVar2.manifest.url, false);
                    if (!TextUtils.isEmpty(L0)) {
                        linearLayout7.addView(sc5.g(context, L0, wieVar), nqh.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    oof oofVar = new oof(context, 2131232850, 24);
                    oofVar.getCardHolderView().setMaxLines(2);
                    oofVar.getCardHolderView().setSingleLine(false);
                    List<qc5> list = rc5Var.b;
                    long j2 = rc5Var.c;
                    oofVar.setCardHolder(lqf.i0(((qc5) list.get(0)).a));
                    oofVar.getBalanceView().setText(sc5.j(j2));
                    oofVar.getUsdBalanceView().setText(F.s(j2, false));
                    linearLayout7.addView(oofVar, nqh.o(-1, -2));
                    oofVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            or7 or7Var3 = or7Var2;
                            switch (b2) {
                                case 0:
                                    ms1 ms1Var = or7Var3.k1;
                                    if (1 < or7Var3.l1.size() && 1 != ms1Var.getCurrentPosition()) {
                                        for (View view2 : ms1Var.getViewPages()) {
                                            if (view2 != null) {
                                                nm.x1(view2);
                                            }
                                        }
                                        ms1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    ms1 ms1Var2 = or7Var3.k1;
                                    if (or7Var3.l1.size() > 0 && ms1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : ms1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                nm.x1(view3);
                                            }
                                        }
                                        ms1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    nr7 nr7Var2 = new nr7(context);
                    nr7Var2.getContent().addView(linearLayout7, nqh.c(-2.0f, -1));
                    or7Var2.z0(nr7Var2);
                    ViewGroup j3 = g59.j(context, 1);
                    LinearLayout j4 = g59.j(context, 0);
                    j3.addView(j4, nqh.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231249);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i17 = aje.c6;
                    wu9 d02 = aje.d0(aje.u0(i17, wieVar), 1, -1);
                    yje M6 = cke.M(i17);
                    imageView.setBackground(d02);
                    cke.j(imageView, d02, null, M6, wieVar);
                    int i18 = aje.A6;
                    cke.s(imageView, i18, wieVar, PorterDuff.Mode.SRC_IN);
                    cxh.a(imageView);
                    j4.addView(imageView, nqh.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    cg0 cg0Var3 = new cg0(context);
                    cg0Var3.setRoundRadius(nm.M(22.0f));
                    f2d f2dVar3 = sscVar2.manifest.icon;
                    if (f2dVar3 != null) {
                        viewGroup = j3;
                        cg0Var3.q(yt5.p(zuf.c(f2dVar3)), "44_44", null, sscVar2.manifest);
                    } else {
                        viewGroup = j3;
                    }
                    j4.addView(cg0Var3, nqh.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    j4.addView(linearLayout8, nqh.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(nm.o());
                    cke.X(textView, i18, wieVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, nqh.o(-1, -2));
                    textView.setText(ki6.M0(2131742610, null));
                    if (!TextUtils.isEmpty(L0)) {
                        TextView textView2 = new TextView(context);
                        cke.X(textView2, aje.t6, wieVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, nqh.o(-1, -2));
                        textView2.setText(L0);
                    } else {
                        i3 = 1;
                    }
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = i3;
                            or7 or7Var3 = or7Var2;
                            switch (b2) {
                                case 0:
                                    ms1 ms1Var = or7Var3.k1;
                                    if (1 < or7Var3.l1.size() && 1 != ms1Var.getCurrentPosition()) {
                                        for (View view2 : ms1Var.getViewPages()) {
                                            if (view2 != null) {
                                                nm.x1(view2);
                                            }
                                        }
                                        ms1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    ms1 ms1Var2 = or7Var3.k1;
                                    if (or7Var3.l1.size() > 0 && ms1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : ms1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                nm.x1(view3);
                                            }
                                        }
                                        ms1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout9 = new LinearLayout(context);
                    linearLayout9.setOrientation(i3);
                    LinearLayout F2 = sc5.F(context, ki6.M0(2131742474, null), wieVar);
                    String C = sc5.C(((qc5) list.get(0)).a);
                    SpannableStringBuilder y = c.y(j2, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = ki6.V(null, null, 2131742335, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = ki6.V(null, null, 2131742336, objArr2);
                    }
                    F2.addView(sc5.b(context, y, V, null, null, wieVar), nqh.o(-1, -2));
                    linearLayout9.addView(F2, nqh.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F3 = sc5.F(context, ki6.M0(2131742651, null), wieVar);
                    for (qc5 qc5Var : list) {
                        if (qc5Var.b != null && qc5Var.d == null) {
                            i6 = 2131742596;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742341;
                        }
                        F3.addView(sc5.b(context, ki6.M0(i6, str), ki6.V(str, str, 2131742336, sc5.C(qc5Var.a)), sc5.a(-qc5Var.e), qc5Var.d, wieVar), nqh.o(-1, -2));
                    }
                    linearLayout9.addView(F3, nqh.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    bm3 bm3Var2 = new bm3(context, (byte) 2);
                    bm3Var2.setFillViewport(false);
                    bm3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(bm3Var2, nqh.o(-1, -2));
                    nr7 nr7Var3 = new nr7(context);
                    nr7Var3.getContent().addView(viewGroup2, nqh.c(-2.0f, -1));
                    or7Var2.z0(nr7Var3);
                    LinearLayout j5 = g59.j(context, 1);
                    TextView v9 = sc5.v(context, null, 14, wieVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new th6(nm.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(ki6.V(null, null, 2131742562, spannableStringBuilder));
                    if (equals2) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    cke.X(v9, aje.t6, wieVar);
                    j5.addView(v9, nqh.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(16.0f));
                    v61 v61Var2 = new v61(wieVar, context, true);
                    v61Var2.setRoundRadius(24);
                    v61Var2.e();
                    v61Var2.setText(ki6.M0(2131742586, null));
                    linearLayout10.addView(v61Var2, nqh.m(1.0f, 0, 44, 0, 6, 0));
                    v61 h2 = emb.h(24, wieVar, context, true);
                    if (equals2) {
                        i5 = 2131742434;
                    } else {
                        i5 = 2131742611;
                    }
                    h2.setText(ki6.M0(i5, null));
                    h2.setEnabled(false);
                    linearLayout10.addView(h2, nqh.m(1.0f, 0, 44, 6, 0, 0));
                    j5.addView(linearLayout10);
                    or7Var2.B0(j5);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final pc5 pc5Var3 = pc5Var;
                    final sc5 sc5Var4 = sc5Var;
                    final ac5 ac5Var = new ac5(pc5Var3, zArr3, h2, v61Var2, sc5Var4, or7Var2, zArr2, wieVar);
                    h2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            ac5 ac5Var2 = ac5Var;
                            switch (b2) {
                                case 0:
                                    ac5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    ac5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    v61Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            ac5 ac5Var2 = ac5Var;
                            switch (b2) {
                                case 0:
                                    ac5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    ac5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final nc5 nc5Var2 = new nc5(zArr2, pc5Var3, or7Var2, (byte) 1);
                    long j6 = i12;
                    long j7 = rc5Var.a;
                    if (j7 == 0) {
                        j7 = Long.MAX_VALUE;
                    }
                    pc5Var3.r = new r45(or7Var2, (byte) 8);
                    or7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            tc6 tc6Var2 = tc6Var;
                            pc5 pc5Var32 = pc5Var3;
                            sc5 sc5Var32 = sc5Var4;
                            Runnable runnable = nc5Var2;
                            boolean[] zArr22 = zArr2;
                            nc5 nc5Var22 = (nc5) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    nm.r(nc5Var22);
                                    sc5Var32.u(pc5Var32);
                                    if (tc6Var2 != null) {
                                        tc6Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    nm.r(nc5Var22);
                                    sc5Var32.u(pc5Var32);
                                    if (tc6Var2 != null) {
                                        tc6Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    or7Var2.show();
                    nm.i3(nc5Var2, Math.max(0L, Math.min(j6, j7) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    y82 y82Var = new y82(zArr2, pc5Var3, zArr3, h2, equals2, F, v9, or7Var2, wieVar);
                    WalletEngine2 walletEngine2 = sc5Var4.b.b;
                    if (!pc5Var3.n && !sc5Var4.i(pc5Var3) && sc5Var4.A(pc5Var3) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(rc5Var, new sh7(sc5Var4, pc5Var3, y82Var, (byte) 24));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(rc5Var, new p(sc5Var4, pc5Var3, y82Var, (byte) 21));
                            return;
                        }
                    }
                    y82Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    u41.c0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                d21 d21Var = (d21) obj5;
                gj7 gj7Var = (gj7) obj4;
                qzc qzcVar = (qzc) obj3;
                qzc qzcVar2 = (qzc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.I1;
                if (d21Var != null) {
                    d21Var.b();
                }
                if (qzcVar2 != null) {
                    gj7Var.p4(qzcVar2, false, false);
                    gj7Var.k3(qzcVar2, 0, true, null);
                }
                launchActivity.n0(i10, qzcVar.id, tL_error);
                return;
            case 2:
                zc6 zc6Var = (zc6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                jjd jjdVar = (jjd) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = zc6Var.a;
                zc6Var.h = -1;
                if (!zc6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        zc6Var.c();
                        if (zc6Var.a()) {
                            zc6.d().g0(tL_error2, false);
                            return;
                        }
                        return;
                    }
                    if (jjdVar != null && (sscVar = jjdVar.session) != null && !sscVar.closed && !sscVar.closing && !sscVar.pending && str5.equals(sscVar.dapp_client_id)) {
                        ArrayList<rsc> arrayList = jjdVar.requests;
                        int size = arrayList.size();
                        while (true) {
                            if (i11 < size) {
                                rsc rscVar = arrayList.get(i11);
                                i11++;
                                rsc rscVar2 = rscVar;
                                if (str6.equals(rscVar2.trace_id) && rscVar2.session_id == jjdVar.session.id && rscVar2.expires > ConnectionsManager.getInstance(zc6Var.b).getCurrentTime()) {
                                    if (zc6Var.a() && (T = LaunchActivity.T()) != null && T.getContext() != null) {
                                        zc6Var.c();
                                        sc5.q(zc6Var.a, zc6Var.b, rscVar2.session_id, rscVar2.msg_id, T.getResourceProvider(), new tc6(zc6Var, str7, (byte) 3));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i19 = this.b;
                    if (i19 < 10) {
                        qd7 qd7Var = new qd7(zc6Var, str5, str6, str7, i19, (byte) 20);
                        zc6Var.j = qd7Var;
                        nm.i3(qd7Var, 500L);
                        return;
                    }
                    zc6Var.c();
                    if (zc6Var.a()) {
                        u41.c0(ki6.M0(2131742353, null));
                        return;
                    }
                    return;
                }
                zc6Var.c();
                return;
            case 3:
                w7f w7fVar = (w7f) obj4;
                d43 d43Var = (d43) obj3;
                Context context2 = (Context) obj6;
                n3d n3dVar = (n3d) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((ze) obj5).dismiss();
                if (tL_error3 != null) {
                    w7fVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        d43Var.b(context2, new o33(new JSONObject(n3dVar.options.data).getJSONObject("publicKey").toString()), new j88(new wo1(w7fVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        tg4.g(e2, true);
                        nm.h3(new s95(w7fVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    w7fVar.a(null, e3.getMessage());
                    return;
                }
            default:
                v61 v61Var3 = (v61) obj6;
                dz0 dz0Var = (dz0) obj5;
                View view = (View) obj4;
                un2 un2Var = (un2) obj3;
                mzc mzcVar = (mzc) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                v61Var3.setLoading(false);
                if (mzcVar instanceof nzc) {
                    Uri parse = Uri.parse(((nzc) mzcVar).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new u41(dz0Var.H, dz0Var.K0).f0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i10).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i10).isTestBackend();
                    StringBuilder p = du2.p("wear-auth: sending /token account=", i10, " dcId=", currentDatacenterId, " isTest=");
                    p.append(isTestBackend);
                    tg4.b(p.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = cuf.a(un2Var, queryParameter, currentDatacenterId, isTestBackend);
                        h4g h4gVar = new hf4(applicationContext, s75.c).i;
                        u2h u2hVar = new u2h(h4gVar, (String) un2Var.e, "/tg-wear-auth/token", a);
                        h4gVar.b.d(0, u2hVar);
                        peg.a(u2hVar, g8h.e).addOnSuccessListener(new vhf(un2Var, v61Var3, (byte) 4)).addOnFailureListener(new auf(v61Var3, (byte) 1));
                        dz0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        tg4.g(e4, true);
                        new u41(dz0Var.H, dz0Var.K0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = dz0Var.H;
                if (tL_error4 != null) {
                    vs8.v(frameLayout, dz0Var.K0, tL_error4, false);
                    return;
                } else {
                    new u41(frameLayout, dz0Var.K0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public yb5(v61 v61Var, dz0 dz0Var, int i, View view, un2 un2Var) {
        this.c = v61Var;
        this.d = dz0Var;
        this.b = i;
        this.e = view;
        this.f = un2Var;
    }

    public yb5(zc6 zc6Var, String str, String str2, String str3, int i) {
        this.c = zc6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public yb5(Context context, int i, c cVar, wie wieVar, tc6 tc6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = wieVar;
        this.f = tc6Var;
    }

    public yb5(LaunchActivity launchActivity, d21 d21Var, gj7 gj7Var, int i, qzc qzcVar) {
        this.c = launchActivity;
        this.d = d21Var;
        this.e = gj7Var;
        this.b = i;
        this.f = qzcVar;
    }
}
