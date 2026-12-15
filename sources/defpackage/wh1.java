package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class wh1 extends FrameLayout {
    public final int a;
    public final rxb b;
    public final mf0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public wh1(int i, rxb rxbVar, Context context) {
        super(context);
        this.a = i;
        this.b = rxbVar;
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(46.0f));
        addView(mf0Var, x2f.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = bm.M(11.0f);
        int i2 = vxb.X5;
        Drawable H = vxb.H(M, vxb.u0(i2, rxbVar));
        tyb M2 = xyb.M(i2);
        view.setBackground(H);
        xyb.j(view, H, M2, null, rxbVar);
        addView(view, x2f.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = bm.M(9.665f);
        int i3 = vxb.dk;
        Drawable H2 = vxb.H(M3, vxb.u0(i3, rxbVar));
        tyb M4 = xyb.M(i3);
        view2.setBackground(H2);
        xyb.j(view2, H2, M4, null, rxbVar);
        addView(view2, x2f.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, x2f.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, x2f.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        xyb.X(textView, vxb.A6, rxbVar);
        ov7.i(textView);
        TextView m = zs8.m(linearLayout, textView, x2f.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = m;
        m.setMaxLines(1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setTextSize(1, 14.0f);
        xyb.X(m, vxb.t6, rxbVar);
        linearLayout.addView(m, x2f.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        xyb.s(imageView2, vxb.G6, rxbVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(2131232069);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, x2f.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(bm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), vxb.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), 1073741824));
    }
}
