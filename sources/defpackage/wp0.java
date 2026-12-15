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
    public final rxb a;
    public final mf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final dd6 h;

    public wp0(Activity activity, rxb rxbVar) {
        super(activity);
        this.a = rxbVar;
        LinearLayout k = zu2.k(activity, 0);
        k.setPadding(bm.M(16.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        h9f.b(k, 0.025f, 1.4f);
        addView(k, x2f.e(-1, -1, 119));
        int i = vxb.xi;
        Drawable V = vxb.V(vxb.p1(0.1f, vxb.u0(i, rxbVar)), 0, 0);
        tyb K = xyb.K(0.1f, i);
        setBackground(V);
        xyb.j(this, V, null, K, rxbVar);
        LinearLayout k2 = zu2.k(activity, 1);
        k.addView(k2, x2f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        k2.addView(linearLayout, x2f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = vxb.A6;
        xyb.X(textView, i2, rxbVar);
        textView.setTypeface(bm.o());
        linearLayout.addView(textView, x2f.p(-2, -2, 0.0f, 16));
        ov7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        xyb.X(textView2, i, rxbVar);
        h9f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(bm.M(6.33f), 0, bm.M(6.33f), 0);
        ShapeDrawable Y = vxb.Y(bm.M(9.0f), vxb.p1(0.1f, vxb.u0(i, rxbVar)));
        tyb K2 = xyb.K(0.1f, i);
        textView2.setBackground(Y);
        xyb.j(textView2, Y, K2, null, rxbVar);
        textView2.setText(fi6.M0(2131753142, null));
        linearLayout.addView(textView2, x2f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        xyb.X(textView3, i2, rxbVar);
        textView3.setTypeface(bm.o());
        k2.addView(textView3, x2f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        ov7.i(textView3);
        dd6 dd6Var = new dd6(activity, null);
        this.h = dd6Var;
        dd6Var.setTextSize(1, 13.0f);
        xyb.G(dd6Var, vxb.Rc, rxbVar);
        xyb.X(dd6Var, i2, rxbVar);
        k2.addView(dd6Var, x2f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ov7.i(dd6Var);
        mf0 mf0Var = new mf0(activity);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(4.0f));
        mf0Var.setVisibility(8);
        k.addView(mf0Var, x2f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(vxb.c0(5, vxb.p1(0.2f, vxb.u0(vxb.Q5, rxbVar)), -1));
        h9f.a(imageView);
        imageView.setImageResource(2131232106);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        xyb.s(imageView, vxb.Oe, rxbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new f20((byte) 1));
        imageView.setVisibility(8);
        k.addView(imageView, x2f.t(32, 32, 53, 10, 3, 0, 2));
    }

    public final void a(final defpackage.gw1 r24, final defpackage.xa7 r25, defpackage.xz r26, defpackage.xz r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wp0.a(gw1, xa7, xz, xz):void");
    }
}
