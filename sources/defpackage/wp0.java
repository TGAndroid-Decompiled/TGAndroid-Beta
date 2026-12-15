package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class wp0 extends FrameLayout {
    public final yxb a;
    public final mf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final fd6 h;

    public wp0(Activity activity, yxb yxbVar) {
        super(activity);
        this.a = yxbVar;
        LinearLayout k = zu2.k(activity, 0);
        k.setPadding(bm.M(16.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        r9f.b(k, 0.025f, 1.4f);
        addView(k, h3f.e(-1, -1, 119));
        int i = cyb.xi;
        Drawable V = cyb.V(cyb.p1(0.1f, cyb.u0(i, yxbVar)), 0, 0);
        azb K = ezb.K(0.1f, i);
        setBackground(V);
        ezb.j(this, V, null, K, yxbVar);
        LinearLayout k2 = zu2.k(activity, 1);
        k.addView(k2, h3f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        k2.addView(linearLayout, h3f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = cyb.A6;
        ezb.X(textView, i2, yxbVar);
        textView.setTypeface(bm.o());
        linearLayout.addView(textView, h3f.p(-2, -2, 0.0f, 16));
        rv7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        ezb.X(textView2, i, yxbVar);
        r9f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(bm.M(6.33f), 0, bm.M(6.33f), 0);
        ShapeDrawable Y = cyb.Y(bm.M(9.0f), cyb.p1(0.1f, cyb.u0(i, yxbVar)));
        azb K2 = ezb.K(0.1f, i);
        textView2.setBackground(Y);
        ezb.j(textView2, Y, K2, null, yxbVar);
        textView2.setText(hi6.M0(2131753142, null));
        linearLayout.addView(textView2, h3f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        ezb.X(textView3, i2, yxbVar);
        textView3.setTypeface(bm.o());
        k2.addView(textView3, h3f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        rv7.i(textView3);
        fd6 fd6Var = new fd6(activity, null);
        this.h = fd6Var;
        fd6Var.setTextSize(1, 13.0f);
        ezb.G(fd6Var, cyb.Rc, yxbVar);
        ezb.X(fd6Var, i2, yxbVar);
        k2.addView(fd6Var, h3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        rv7.i(fd6Var);
        mf0 mf0Var = new mf0(activity);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(4.0f));
        mf0Var.setVisibility(8);
        k.addView(mf0Var, h3f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(cyb.c0(5, cyb.p1(0.2f, cyb.u0(cyb.Q5, yxbVar)), -1));
        r9f.a(imageView);
        imageView.setImageResource(2131232106);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ezb.s(imageView, cyb.Oe, yxbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new f20((byte) 1));
        imageView.setVisibility(8);
        k.addView(imageView, h3f.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.gw1 r24, final defpackage.ab7 r25, defpackage.xz r26, defpackage.xz r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wp0.a(gw1, ab7, xz, xz):void");
    }
}
