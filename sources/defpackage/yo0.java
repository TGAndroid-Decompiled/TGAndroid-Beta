package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class yo0 extends FrameLayout {
    public final ysb a;
    public final ne0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final t96 h;

    public yo0(Activity activity, ysb ysbVar) {
        super(activity);
        this.a = ysbVar;
        LinearLayout l = of4.l(activity, 0);
        l.setPadding(gl.M(16.0f), gl.M(5.0f), gl.M(8.0f), gl.M(5.0f));
        f4f.b(l, 0.025f, 1.4f);
        addView(l, uxe.e(-1, -1, 119));
        int i = ctb.Fi;
        Drawable Y = ctb.Y(ctb.p1(0.1f, ctb.v0(i, ysbVar)), 0, 0);
        wtb K = aub.K(0.1f, i);
        setBackground(Y);
        aub.j(this, Y, null, K, ysbVar);
        LinearLayout l2 = of4.l(activity, 1);
        l.addView(l2, uxe.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        l2.addView(linearLayout, uxe.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = ctb.G6;
        aub.X(textView, i2, ysbVar);
        textView.setTypeface(gl.o());
        linearLayout.addView(textView, uxe.p(-2, -2, 0.0f, 16));
        nr7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        aub.X(textView2, i, ysbVar);
        f4f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(gl.M(6.33f), 0, gl.M(6.33f), 0);
        ShapeDrawable b0 = ctb.b0(gl.M(9.0f), ctb.p1(0.1f, ctb.v0(i, ysbVar)));
        wtb K2 = aub.K(0.1f, i);
        textView2.setBackground(b0);
        aub.j(textView2, b0, K2, null, ysbVar);
        textView2.setText(ve6.M0(2131753140, null));
        linearLayout.addView(textView2, uxe.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        aub.X(textView3, i2, ysbVar);
        textView3.setTypeface(gl.o());
        l2.addView(textView3, uxe.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        nr7.i(textView3);
        t96 t96Var = new t96(activity, null);
        this.h = t96Var;
        t96Var.setTextSize(1, 13.0f);
        aub.G(t96Var, ctb.Xc, ysbVar);
        aub.X(t96Var, i2, ysbVar);
        l2.addView(t96Var, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        nr7.i(t96Var);
        ne0 ne0Var = new ne0(activity);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(4.0f));
        ne0Var.setVisibility(8);
        l.addView(ne0Var, uxe.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(ctb.f0(5, ctb.p1(0.2f, ctb.v0(ctb.W5, ysbVar)), -1));
        f4f.a(imageView);
        imageView.setImageResource(2131232104);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        aub.s(imageView, ctb.Ue, ysbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new i10((byte) 1));
        imageView.setVisibility(8);
        l.addView(imageView, uxe.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.ov1 r24, final defpackage.a87 r25, defpackage.yy r26, defpackage.yy r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yo0.a(ov1, a87, yy, yy):void");
    }
}
