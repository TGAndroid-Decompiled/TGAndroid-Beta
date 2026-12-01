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
    public final atb a;
    public final ne0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final t96 h;

    public yo0(Activity activity, atb atbVar) {
        super(activity);
        this.a = atbVar;
        LinearLayout l = nf4.l(activity, 0);
        l.setPadding(gl.M(16.0f), gl.M(5.0f), gl.M(8.0f), gl.M(5.0f));
        g4f.b(l, 0.025f, 1.4f);
        addView(l, vxe.e(-1, -1, 119));
        int i = etb.Fi;
        Drawable Y = etb.Y(etb.p1(0.1f, etb.v0(i, atbVar)), 0, 0);
        ytb K = cub.K(0.1f, i);
        setBackground(Y);
        cub.j(this, Y, null, K, atbVar);
        LinearLayout l2 = nf4.l(activity, 1);
        l.addView(l2, vxe.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        l2.addView(linearLayout, vxe.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = etb.G6;
        cub.X(textView, i2, atbVar);
        textView.setTypeface(gl.o());
        linearLayout.addView(textView, vxe.p(-2, -2, 0.0f, 16));
        or7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        cub.X(textView2, i, atbVar);
        g4f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(gl.M(6.33f), 0, gl.M(6.33f), 0);
        ShapeDrawable b0 = etb.b0(gl.M(9.0f), etb.p1(0.1f, etb.v0(i, atbVar)));
        ytb K2 = cub.K(0.1f, i);
        textView2.setBackground(b0);
        cub.j(textView2, b0, K2, null, atbVar);
        textView2.setText(ue6.M0(2131753140, null));
        linearLayout.addView(textView2, vxe.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        cub.X(textView3, i2, atbVar);
        textView3.setTypeface(gl.o());
        l2.addView(textView3, vxe.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        or7.i(textView3);
        t96 t96Var = new t96(activity, null);
        this.h = t96Var;
        t96Var.setTextSize(1, 13.0f);
        cub.G(t96Var, etb.Xc, atbVar);
        cub.X(t96Var, i2, atbVar);
        l2.addView(t96Var, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        or7.i(t96Var);
        ne0 ne0Var = new ne0(activity);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(4.0f));
        ne0Var.setVisibility(8);
        l.addView(ne0Var, vxe.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(etb.f0(5, etb.p1(0.2f, etb.v0(etb.W5, atbVar)), -1));
        g4f.a(imageView);
        imageView.setImageResource(2131232104);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cub.s(imageView, etb.Ue, atbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new i10((byte) 1));
        imageView.setVisibility(8);
        l.addView(imageView, vxe.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.ov1 r24, final defpackage.z77 r25, defpackage.yy r26, defpackage.yy r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yo0.a(ov1, z77, yy, yy):void");
    }
}
