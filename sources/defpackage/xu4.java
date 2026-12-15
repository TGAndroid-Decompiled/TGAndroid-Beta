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
public abstract class xu4 {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, rxb rxbVar) {
        int i2;
        int i3;
        String str2;
        String x;
        String a0;
        String f;
        String str3;
        fh fhVar;
        int i4;
        String x2;
        boolean z;
        CharSequence e;
        if (i == 0) {
            vy0 vy0Var = new vy0(1, rxbVar, (Context) activity, false);
            vy0Var.I(vxb.b5);
            vy0Var.t0 = false;
            LinearLayout k = zu2.k(activity, 1);
            String o = a37.o(ij7.s1(wkc.t0).P2, "/", str, new StringBuilder());
            wu4 wu4Var = new wu4(activity, str);
            k.addView(wu4Var, x2f.o(-1, 198));
            ImageView imageView = new ImageView(activity);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231250);
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            imageView.setBackground(vxb.c0(553648127, 1, -1));
            imageView.setContentDescription(fi6.M0(2131754834, null));
            imageView.setOnClickListener(new hi(vy0Var, imageView, rxbVar, activity, tL_collectibleInfo, (byte) 8));
            wu4Var.addView(imageView, x2f.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
            mj0 h = mj0.h();
            long j = tL_collectibleInfo.amount;
            String str4 = tL_collectibleInfo.currency;
            String f2 = mj0.f(str4, h.g(str4), j, true);
            if (!"TON".equals(tL_collectibleInfo.crypto_currency) && !"GRAM".equals(tL_collectibleInfo.crypto_currency)) {
                z = false;
            } else {
                z = true;
            }
            long j2 = tL_collectibleInfo.crypto_amount;
            if (z) {
                e = c5d.f(c5d.d(j2), false);
            } else {
                e = h.e(j2, tL_collectibleInfo.crypto_currency);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(e);
            if (!TextUtils.isEmpty(f2)) {
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) " ≈").append((CharSequence) f2);
                spannableStringBuilder.setSpan(new cs4(vxb.t6, rxbVar), length, spannableStringBuilder.length(), 33);
            }
            ctb ctbVar = new ctb(activity, rxbVar);
            btb[] btbVarArr = new btb[1];
            ctbVar.g(fi6.M0(2131750465, null), fi6.f0(tL_collectibleInfo.purchase_date), btbVarArr, null);
            btbVarArr[0].setMinWidth(bm.M(102.33f));
            ctbVar.g(fi6.M0(2131750470, null), spannableStringBuilder, null, null);
            k.addView(ctbVar, x2f.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
            o61 o61Var = new o61(rxbVar, activity, true);
            o61Var.setRoundRadius(24);
            o61Var.i(fi6.M0(2131750468, null), false, true);
            o61Var.setOnClickListener(new c0(o, vy0Var, rxbVar, (byte) 29));
            k.addView(o61Var, x2f.k(14.0f, 14.0f, 14.0f, 8.0f, -1, 48));
            vy0Var.N = k;
            vy0Var.show();
            return;
        }
        vy0 vy0Var2 = new vy0(1, rxbVar, (Context) activity, false);
        vy0Var2.I(vxb.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = bm.M(80.0f);
        int i5 = vxb.xi;
        ShapeDrawable H = vxb.H(M, vxb.u0(i5, rxbVar));
        tyb M2 = xyb.M(i5);
        frameLayout.setBackground(H);
        xyb.j(frameLayout, H, M2, null, rxbVar);
        linearLayout.addView(frameLayout, x2f.t(80, 80, 1, 0, 16, 0, 16));
        ?? imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = 2131624031;
        } else {
            i2 = 78;
            i3 = 2131624030;
        }
        imageView2.f(i3, i2, i2, null);
        imageView2.d();
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            imageView2.setScaleX(0.86f);
            imageView2.setScaleY(0.86f);
        } else {
            imageView2.setTranslationY(bm.M(2.0f));
        }
        frameLayout.addView((View) imageView2, x2f.r(-1, -1, 17));
        if (tLObject instanceof TLRPC.User) {
            str2 = klc.r((TLRPC.User) tLObject);
        } else if (!(tLObject instanceof TLRPC.Chat)) {
            str2 = "";
        } else {
            str2 = ((TLRPC.Chat) tLObject).title;
        }
        String str5 = str2;
        String e2 = mj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String e3 = mj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a02 = fi6.a0(null, null, 2131750464, o40.j("@", str));
            String Q = fi6.Q(tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e2)) {
                x2 = "";
            } else {
                x2 = go4.x("(", e2, ")");
            }
            a0 = fi6.a0(null, null, 2131750467, Q, e3, x2);
            f = a37.o(ij7.s1(wkc.t0).P2, "/", str, new StringBuilder());
            str3 = a02;
        } else if (i == 1) {
            String a03 = fi6.a0(null, null, 2131750471, sf8.g().f("+" + str));
            String Q2 = fi6.Q((long) tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e2)) {
                x = "";
            } else {
                x = go4.x("(", e2, ")");
            }
            a0 = fi6.a0(null, null, 2131750472, Q2, e3, x);
            f = sf8.g().f("+" + str);
            str3 = a03;
        } else {
            return;
        }
        if (f != null) {
            fhVar = new fh(f, i, vy0Var2, rxbVar);
        } else {
            fhVar = null;
        }
        SpannableStringBuilder Q22 = bm.Q2(str3, -1, 0, fhVar, null);
        SpannableString spannableString = new SpannableString("TON");
        ip2 ip2Var = new ip2(2131231964, 0);
        ip2Var.d = false;
        ip2Var.F = bm.M(13.0f);
        spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder J2 = bm.J2(bm.V2(a0), spannableString, "TON");
        dd6 dd6Var = new dd6(activity, null);
        dd6Var.setTypeface(bm.o());
        dd6Var.setGravity(17);
        int i6 = vxb.d5;
        xyb.X(dd6Var, i6, rxbVar);
        xyb.G(dd6Var, vxb.i6, rxbVar);
        dd6Var.setTextSize(1, 16.0f);
        dd6Var.setText(Q22);
        linearLayout.addView(dd6Var, x2f.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = bm.M(28.0f);
        int M4 = bm.M(28.0f);
        int i7 = vxb.Li;
        ShapeDrawable Z = vxb.Z(M3, M4, vxb.u0(i7, rxbVar));
        tyb M5 = xyb.M(i7);
        frameLayout2.setBackground(Z);
        xyb.j(frameLayout2, Z, M5, null, rxbVar);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(28.0f));
        ad0 ad0Var = new ad0((rxb) null);
        ad0Var.k(tLObject);
        mf0Var.g(tLObject, ad0Var);
        frameLayout2.addView(mf0Var, x2f.e(28, 28, 51));
        TextView textView = new TextView(activity);
        xyb.X(textView, i6, rxbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(oy3.m(str5, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, x2f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, x2f.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        xyb.X(textView2, i6, rxbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(J2);
        linearLayout.addView(textView2, x2f.t(-1, -2, 1, 32, 0, 32, 19));
        o61 o61Var2 = new o61(rxbVar, activity, true);
        o61Var2.setRoundRadius(24);
        o61Var2.i(fi6.M0(2131750466, null), false, true);
        o61Var2.setOnClickListener(new eh3(activity, tL_collectibleInfo, (byte) 16));
        linearLayout.addView(o61Var2, x2f.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (fhVar != null) {
            o61 o61Var3 = new o61(rxbVar, activity, true);
            o61Var3.setRoundRadius(24);
            o61Var3.e();
            if (i == 0) {
                i4 = 2131750468;
            } else {
                i4 = 2131750473;
            }
            o61Var3.i(fi6.M0(i4, null), false, true);
            o61Var3.setOnClickListener(new eh3(fhVar, vy0Var2, (byte) 17));
            linearLayout.addView(o61Var3, x2f.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        vy0Var2.N = linearLayout;
        vy0Var2.show();
    }
}
