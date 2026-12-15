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
    public final yxb b;
    public final mf0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public wh1(int i, yxb yxbVar, Context context) {
        super(context);
        this.a = i;
        this.b = yxbVar;
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(46.0f));
        addView(mf0Var, h3f.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = bm.M(11.0f);
        int i2 = cyb.X5;
        Drawable H = cyb.H(M, cyb.u0(i2, yxbVar));
        azb M2 = ezb.M(i2);
        view.setBackground(H);
        ezb.j(view, H, M2, null, yxbVar);
        addView(view, h3f.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = bm.M(9.665f);
        int i3 = cyb.dk;
        Drawable H2 = cyb.H(M3, cyb.u0(i3, yxbVar));
        azb M4 = ezb.M(i3);
        view2.setBackground(H2);
        ezb.j(view2, H2, M4, null, yxbVar);
        addView(view2, h3f.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, h3f.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, h3f.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        ezb.X(textView, cyb.A6, yxbVar);
        rv7.i(textView);
        TextView m = ct8.m(linearLayout, textView, h3f.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = m;
        m.setMaxLines(1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setTextSize(1, 14.0f);
        ezb.X(m, cyb.t6, yxbVar);
        linearLayout.addView(m, h3f.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        ezb.s(imageView2, cyb.G6, yxbVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(2131232069);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, h3f.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(bm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), cyb.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), 1073741824));
    }
}
