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
public final class yh1 extends FrameLayout {
    public final int a;
    public final ule b;
    public final cg0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public yh1(int i, ule uleVar, Context context) {
        super(context);
        this.a = i;
        this.b = uleVar;
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(46.0f));
        addView(cg0Var, euh.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = nm.M(11.0f);
        int i2 = yle.X5;
        Drawable I = yle.I(M, yle.u0(i2, uleVar));
        wme M2 = ane.M(i2);
        view.setBackground(I);
        ane.j(view, I, M2, null, uleVar);
        addView(view, euh.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = nm.M(9.665f);
        int i3 = yle.dk;
        Drawable I2 = yle.I(M3, yle.u0(i3, uleVar));
        wme M4 = ane.M(i3);
        view2.setBackground(I2);
        ane.j(view2, I2, M4, null, uleVar);
        addView(view2, euh.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, euh.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, euh.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 16.0f);
        ane.X(textView, yle.A6, uleVar);
        ex7.i(textView);
        TextView l = y69.l(linearLayout, textView, euh.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = l;
        l.setMaxLines(1);
        l.setSingleLine(true);
        l.setEllipsize(truncateAt);
        l.setTextSize(1, 14.0f);
        ane.X(l, yle.t6, uleVar);
        linearLayout.addView(l, euh.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        ane.s(imageView2, yle.G6, uleVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(2131232074);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, euh.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(nm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), yle.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(58.0f), 1073741824));
    }
}
