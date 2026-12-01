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
public final class yg1 extends FrameLayout {
    public final int a;
    public final vsb b;
    public final ne0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public yg1(int i, vsb vsbVar, Context context) {
        super(context);
        this.a = i;
        this.b = vsbVar;
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(46.0f));
        addView(ne0Var, rxe.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = gl.M(11.0f);
        int i2 = zsb.d6;
        Drawable K = zsb.K(M, zsb.v0(i2, vsbVar));
        ttb M2 = xtb.M(i2);
        view.setBackground(K);
        xtb.j(view, K, M2, null, vsbVar);
        addView(view, rxe.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = gl.M(9.665f);
        int i3 = zsb.lk;
        Drawable K2 = zsb.K(M3, zsb.v0(i3, vsbVar));
        ttb M4 = xtb.M(i3);
        view2.setBackground(K2);
        xtb.j(view2, K2, M4, null, vsbVar);
        addView(view2, rxe.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, rxe.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rxe.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 16.0f);
        xtb.X(textView, zsb.G6, vsbVar);
        kr7.i(textView);
        TextView m = vo8.m(linearLayout, textView, rxe.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = m;
        m.setMaxLines(1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setTextSize(1, 14.0f);
        xtb.X(m, zsb.z6, vsbVar);
        linearLayout.addView(m, rxe.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        xtb.s(imageView2, zsb.M6, vsbVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(2131232067);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, rxe.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(gl.M(72.0f), getHeight() - 1, getWidth(), getHeight(), zsb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(58.0f), 1073741824));
    }
}
