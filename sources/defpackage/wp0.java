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
    public final ewb a;
    public final lf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final hc6 h;

    public wp0(Activity activity, ewb ewbVar) {
        super(activity);
        this.a = ewbVar;
        LinearLayout l = ku2.l(activity, 0);
        l.setPadding(am.M(16.0f), am.M(5.0f), am.M(8.0f), am.M(5.0f));
        n7f.b(l, 0.025f, 1.4f);
        addView(l, b1f.e(-1, -1, 119));
        int i = jwb.Di;
        Drawable Y = jwb.Y(jwb.r1(0.1f, jwb.w0(i, ewbVar)), 0, 0);
        dxb K = hxb.K(0.1f, i);
        setBackground(Y);
        hxb.j(this, Y, null, K, ewbVar);
        LinearLayout l2 = ku2.l(activity, 1);
        l.addView(l2, b1f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        l2.addView(linearLayout, b1f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = jwb.G6;
        hxb.X(textView, i2, ewbVar);
        textView.setTypeface(am.o());
        linearLayout.addView(textView, b1f.p(-2, -2, 0.0f, 16));
        ru7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        hxb.X(textView2, i, ewbVar);
        n7f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(am.M(6.33f), 0, am.M(6.33f), 0);
        ShapeDrawable b0 = jwb.b0(am.M(9.0f), jwb.r1(0.1f, jwb.w0(i, ewbVar)));
        dxb K2 = hxb.K(0.1f, i);
        textView2.setBackground(b0);
        hxb.j(textView2, b0, K2, null, ewbVar);
        textView2.setText(jh6.M0(2131753142, null));
        linearLayout.addView(textView2, b1f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        hxb.X(textView3, i2, ewbVar);
        textView3.setTypeface(am.o());
        l2.addView(textView3, b1f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        ru7.i(textView3);
        hc6 hc6Var = new hc6(activity, null);
        this.h = hc6Var;
        hc6Var.setTextSize(1, 13.0f);
        hxb.G(hc6Var, jwb.Xc, ewbVar);
        hxb.X(hc6Var, i2, ewbVar);
        l2.addView(hc6Var, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ru7.i(hc6Var);
        lf0 lf0Var = new lf0(activity);
        this.b = lf0Var;
        lf0Var.setRoundRadius(am.M(4.0f));
        lf0Var.setVisibility(8);
        l.addView(lf0Var, b1f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(jwb.f0(5, jwb.r1(0.2f, jwb.w0(jwb.W5, ewbVar)), -1));
        n7f.a(imageView);
        imageView.setImageResource(2131232106);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hxb.s(imageView, jwb.Ue, ewbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new f20((byte) 1));
        imageView.setVisibility(8);
        l.addView(imageView, b1f.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.hw1 r24, final defpackage.ca7 r25, defpackage.wz r26, defpackage.wz r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wp0.a(hw1, ca7, wz, wz):void");
    }
}
