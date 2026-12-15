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
    public final cyb a;
    public final mf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final id6 h;

    public wp0(Activity activity, cyb cybVar) {
        super(activity);
        this.a = cybVar;
        LinearLayout k = zu2.k(activity, 0);
        k.setPadding(bm.M(16.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        v9f.b(k, 0.025f, 1.4f);
        addView(k, l3f.e(-1, -1, 119));
        int i = gyb.xi;
        Drawable V = gyb.V(gyb.p1(0.1f, gyb.u0(i, cybVar)), 0, 0);
        ezb K = izb.K(0.1f, i);
        setBackground(V);
        izb.j(this, V, null, K, cybVar);
        LinearLayout k2 = zu2.k(activity, 1);
        k.addView(k2, l3f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        k2.addView(linearLayout, l3f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = gyb.A6;
        izb.X(textView, i2, cybVar);
        textView.setTypeface(bm.o());
        linearLayout.addView(textView, l3f.p(-2, -2, 0.0f, 16));
        uv7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        izb.X(textView2, i, cybVar);
        v9f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(bm.M(6.33f), 0, bm.M(6.33f), 0);
        ShapeDrawable Y = gyb.Y(bm.M(9.0f), gyb.p1(0.1f, gyb.u0(i, cybVar)));
        ezb K2 = izb.K(0.1f, i);
        textView2.setBackground(Y);
        izb.j(textView2, Y, K2, null, cybVar);
        textView2.setText(ki6.M0(2131753142, null));
        linearLayout.addView(textView2, l3f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        izb.X(textView3, i2, cybVar);
        textView3.setTypeface(bm.o());
        k2.addView(textView3, l3f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        uv7.i(textView3);
        id6 id6Var = new id6(activity, null);
        this.h = id6Var;
        id6Var.setTextSize(1, 13.0f);
        izb.G(id6Var, gyb.Rc, cybVar);
        izb.X(id6Var, i2, cybVar);
        k2.addView(id6Var, l3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        uv7.i(id6Var);
        mf0 mf0Var = new mf0(activity);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(4.0f));
        mf0Var.setVisibility(8);
        k.addView(mf0Var, l3f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(gyb.c0(5, gyb.p1(0.2f, gyb.u0(gyb.Q5, cybVar)), -1));
        v9f.a(imageView);
        imageView.setImageResource(2131232106);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        izb.s(imageView, gyb.Oe, cybVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new f20((byte) 1));
        imageView.setVisibility(8);
        k.addView(imageView, l3f.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.gw1 r24, final defpackage.db7 r25, defpackage.xz r26, defpackage.xz r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wp0.a(gw1, db7, xz, xz):void");
    }
}
