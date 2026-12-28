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
public final class xh1 extends FrameLayout {
    public final int a;
    public final wie b;
    public final cg0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public xh1(int i, wie wieVar, Context context) {
        super(context);
        this.a = i;
        this.b = wieVar;
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(46.0f));
        addView(cg0Var, nqh.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = nm.M(11.0f);
        int i2 = aje.X5;
        Drawable I = aje.I(M, aje.u0(i2, wieVar));
        yje M2 = cke.M(i2);
        view.setBackground(I);
        cke.j(view, I, M2, null, wieVar);
        addView(view, nqh.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = nm.M(9.665f);
        int i3 = aje.dk;
        Drawable I2 = aje.I(M3, aje.u0(i3, wieVar));
        yje M4 = cke.M(i3);
        view2.setBackground(I2);
        cke.j(view2, I2, M4, null, wieVar);
        addView(view2, nqh.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, nqh.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, nqh.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 16.0f);
        cke.X(textView, aje.A6, wieVar);
        yv7.i(textView);
        TextView l = g59.l(linearLayout, textView, nqh.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = l;
        l.setMaxLines(1);
        l.setSingleLine(true);
        l.setEllipsize(truncateAt);
        l.setTextSize(1, 14.0f);
        cke.X(l, aje.t6, wieVar);
        linearLayout.addView(l, nqh.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        cke.s(imageView2, aje.G6, wieVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(2131232074);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, nqh.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(nm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), aje.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(58.0f), 1073741824));
    }
}
