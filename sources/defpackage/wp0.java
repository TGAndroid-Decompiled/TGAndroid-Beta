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
    public final ayb a;
    public final mf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final gd6 h;

    public wp0(Activity activity, ayb aybVar) {
        super(activity);
        this.a = aybVar;
        LinearLayout k = zu2.k(activity, 0);
        k.setPadding(bm.M(16.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        t9f.b(k, 0.025f, 1.4f);
        addView(k, j3f.e(-1, -1, 119));
        int i = eyb.xi;
        Drawable V = eyb.V(eyb.p1(0.1f, eyb.u0(i, aybVar)), 0, 0);
        czb K = gzb.K(0.1f, i);
        setBackground(V);
        gzb.j(this, V, null, K, aybVar);
        LinearLayout k2 = zu2.k(activity, 1);
        k.addView(k2, j3f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        k2.addView(linearLayout, j3f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = eyb.A6;
        gzb.X(textView, i2, aybVar);
        textView.setTypeface(bm.o());
        linearLayout.addView(textView, j3f.p(-2, -2, 0.0f, 16));
        sv7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        gzb.X(textView2, i, aybVar);
        t9f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(bm.M(6.33f), 0, bm.M(6.33f), 0);
        ShapeDrawable Y = eyb.Y(bm.M(9.0f), eyb.p1(0.1f, eyb.u0(i, aybVar)));
        czb K2 = gzb.K(0.1f, i);
        textView2.setBackground(Y);
        gzb.j(textView2, Y, K2, null, aybVar);
        textView2.setText(ii6.M0(2131753142, null));
        linearLayout.addView(textView2, j3f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        gzb.X(textView3, i2, aybVar);
        textView3.setTypeface(bm.o());
        k2.addView(textView3, j3f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        sv7.i(textView3);
        gd6 gd6Var = new gd6(activity, null);
        this.h = gd6Var;
        gd6Var.setTextSize(1, 13.0f);
        gzb.G(gd6Var, eyb.Rc, aybVar);
        gzb.X(gd6Var, i2, aybVar);
        k2.addView(gd6Var, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        sv7.i(gd6Var);
        mf0 mf0Var = new mf0(activity);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(4.0f));
        mf0Var.setVisibility(8);
        k.addView(mf0Var, j3f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(eyb.c0(5, eyb.p1(0.2f, eyb.u0(eyb.Q5, aybVar)), -1));
        t9f.a(imageView);
        imageView.setImageResource(2131232106);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        gzb.s(imageView, eyb.Oe, aybVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new f20((byte) 1));
        imageView.setVisibility(8);
        k.addView(imageView, j3f.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.gw1 r24, final defpackage.bb7 r25, defpackage.xz r26, defpackage.xz r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wp0.a(gw1, bb7, xz, xz):void");
    }
}
