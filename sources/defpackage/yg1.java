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
    public final ysb b;
    public final ne0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public yg1(int i, ysb ysbVar, Context context) {
        super(context);
        this.a = i;
        this.b = ysbVar;
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(46.0f));
        addView(ne0Var, uxe.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = gl.M(11.0f);
        int i2 = ctb.d6;
        Drawable K = ctb.K(M, ctb.v0(i2, ysbVar));
        wtb M2 = aub.M(i2);
        view.setBackground(K);
        aub.j(view, K, M2, null, ysbVar);
        addView(view, uxe.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = gl.M(9.665f);
        int i3 = ctb.lk;
        Drawable K2 = ctb.K(M3, ctb.v0(i3, ysbVar));
        wtb M4 = aub.M(i3);
        view2.setBackground(K2);
        aub.j(view2, K2, M4, null, ysbVar);
        addView(view2, uxe.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, uxe.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, uxe.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 16.0f);
        aub.X(textView, ctb.G6, ysbVar);
        nr7.i(textView);
        TextView m = yo8.m(linearLayout, textView, uxe.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = m;
        m.setMaxLines(1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setTextSize(1, 14.0f);
        aub.X(m, ctb.z6, ysbVar);
        linearLayout.addView(m, uxe.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        aub.s(imageView2, ctb.M6, ysbVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(2131232067);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, uxe.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(gl.M(72.0f), getHeight() - 1, getWidth(), getHeight(), ctb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(58.0f), 1073741824));
    }
}
