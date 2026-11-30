package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
public abstract class yr4 {
    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, kqb kqbVar) {
        int i2;
        int i3;
        String str2;
        String y;
        String e;
        String str3;
        String str4;
        kg kgVar;
        int i4;
        String y2;
        nx0 nx0Var = new nx0(1, kqbVar, (Context) activity, false);
        nx0Var.L(pqb.h5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = gl.M(80.0f);
        int i5 = pqb.Fi;
        ShapeDrawable K = pqb.K(M, pqb.v0(i5, kqbVar));
        jrb M2 = nrb.M(i5);
        frameLayout.setBackground(K);
        nrb.j(frameLayout, K, M2, null, kqbVar);
        linearLayout.addView(frameLayout, que.t(80, 80, 1, 0, 16, 0, 16));
        ?? imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = 2131624031;
        } else {
            i2 = 78;
            i3 = 2131624030;
        }
        imageView.f(i3, i2, i2, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            imageView.setScaleX(0.86f);
            imageView.setScaleY(0.86f);
        } else {
            imageView.setTranslationY(gl.M(2.0f));
        }
        frameLayout.addView((View) imageView, que.r(-1, -1, 17));
        if (tLObject instanceof TLRPC.User) {
            str2 = cec.r((TLRPC.User) tLObject);
        } else if (!(tLObject instanceof TLRPC.Chat)) {
            str2 = "";
        } else {
            str2 = ((TLRPC.Chat) tLObject).title;
        }
        String e2 = di0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str5 = str2;
        String e3 = di0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = sc6.a0(null, null, 2131750465, b00.i("@", str));
            String Q = sc6.Q(tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e2)) {
                y2 = "";
            } else {
                y2 = me4.y("(", e2, ")");
            }
            str3 = sc6.a0(null, null, 2131750467, Q, e3, y2);
            e = uv6.o(ce7.s1(pdc.t0).N2, "/", str, new StringBuilder());
            str4 = a0;
        } else if (i == 1) {
            d98 f = d98.f();
            String a02 = sc6.a0(null, null, 2131750469, f.e("+" + str));
            String Q2 = sc6.Q((long) tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e2)) {
                y = "";
            } else {
                y = me4.y("(", e2, ")");
            }
            String a03 = sc6.a0(null, null, 2131750470, Q2, e3, y);
            d98 f2 = d98.f();
            e = f2.e("+" + str);
            str3 = a03;
            str4 = a02;
        } else {
            return;
        }
        if (e != null) {
            kgVar = new kg(e, i, nx0Var, kqbVar);
        } else {
            kgVar = null;
        }
        SpannableStringBuilder O2 = gl.O2(str4, -1, 0, kgVar, null);
        SpannableString spannableString = new SpannableString("TON");
        fn2 fn2Var = new fn2(2131231962, 0);
        fn2Var.d = false;
        fn2Var.F = gl.M(13.0f);
        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder H2 = gl.H2(gl.T2(str3), spannableString, "TON");
        s76 s76Var = new s76(activity, null);
        s76Var.setTypeface(gl.o());
        s76Var.setGravity(17);
        int i6 = pqb.j5;
        nrb.X(s76Var, i6, kqbVar);
        nrb.G(s76Var, pqb.o6, kqbVar);
        s76Var.setTextSize(1, 16.0f);
        s76Var.setText(O2);
        linearLayout.addView(s76Var, que.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = gl.M(28.0f);
        int M4 = gl.M(28.0f);
        int i7 = pqb.Ti;
        ShapeDrawable c0 = pqb.c0(M3, M4, pqb.v0(i7, kqbVar));
        jrb M5 = nrb.M(i7);
        frameLayout2.setBackground(c0);
        nrb.j(frameLayout2, c0, M5, null, kqbVar);
        de0 de0Var = new de0(activity);
        de0Var.setRoundRadius(gl.M(28.0f));
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.k(tLObject);
        de0Var.g(tLObject, rb0Var);
        frameLayout2.addView(de0Var, que.e(28, 28, 51));
        TextView textView = new TextView(activity);
        nrb.X(textView, i6, kqbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(yv3.m(str5, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, que.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, que.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        nrb.X(textView2, i6, kqbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(H2);
        linearLayout.addView(textView2, que.t(-1, -2, 1, 32, 0, 32, 19));
        d51 d51Var = new d51(kqbVar, activity, true);
        d51Var.setRoundRadius(24);
        d51Var.i(sc6.M0(2131750466, null), false, true);
        d51Var.setOnClickListener(new se3(activity, tL_collectibleInfo, (byte) 15));
        linearLayout.addView(d51Var, que.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (kgVar != null) {
            d51 d51Var2 = new d51(kqbVar, activity, true);
            d51Var2.setRoundRadius(24);
            d51Var2.e();
            if (i == 0) {
                i4 = 2131750468;
            } else {
                i4 = 2131750471;
            }
            d51Var2.i(sc6.M0(i4, null), false, true);
            d51Var2.setOnClickListener(new se3(kgVar, nx0Var, (byte) 16));
            linearLayout.addView(d51Var2, que.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        nx0Var.O = linearLayout;
        nx0Var.show();
    }
}
