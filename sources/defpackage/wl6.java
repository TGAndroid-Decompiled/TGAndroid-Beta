package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class wl6 extends ViewGroup {
    public int H;
    public boolean I;
    public final xl6 J;
    public final long a;
    public boolean b;
    public long c;
    public final ImageReceiver d;
    public final TextView e;
    public final wu3 f;
    public final Paint h;
    public final go n;
    public final go r;
    public final RectF s;
    private final Path w;
    public int x;
    public int y;

    public wl6(xl6 xl6Var, Context context, long j) {
        super(context);
        this.J = xl6Var;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        Paint paint = new Paint(1);
        this.h = paint;
        d93 d93Var = d93.h;
        this.n = new go(this, 0L, 320L, d93Var);
        this.r = new go(this, 0L, 320L, d93Var);
        this.s = new RectF();
        this.w = new Path();
        this.a = j;
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setIncludeFontPadding(false);
        addView(textView);
        wu3 wu3Var = new wu3(textView);
        this.f = wu3Var;
        wu3Var.c(-9717249, -1, true);
        imageReceiver.p0(an.M(11.0f));
        paint.setColor(-13946053);
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = false;
        float f = this.n.f(false, this.y);
        float f2 = this.r.f(false, this.H);
        RectF rectF = this.s;
        float f3 = 0.0f;
        rectF.set(0.0f, 0.0f, f, f2);
        this.w.rewind();
        this.w.addRoundRect(rectF, an.M(14.0f), an.M(14.0f), Path.Direction.CW);
        canvas.drawPath(this.w, this.h);
        if (Build.VERSION.SDK_INT >= 29) {
            xl6 xl6Var = this.J;
            if (xl6Var.b != null && canvas.isHardwareAccelerated()) {
                View view = this;
                float f4 = 0.0f;
                while (true) {
                    if (view != xl6Var.d) {
                        f3 += view.getX();
                        f4 += view.getY();
                        ViewParent parent = view.getParent();
                        if (!(parent instanceof View)) {
                            break;
                        }
                        view = (View) parent;
                    } else {
                        z = true;
                        break;
                    }
                }
                if (z) {
                    canvas.save();
                    canvas.clipPath(this.w);
                    canvas.translate(-f3, -f4);
                    float f5 = xl6Var.c;
                    canvas.scale(f5, f5);
                    canvas.drawRenderNode(xl6Var.b);
                    canvas.restore();
                }
            }
        }
        canvas.save();
        canvas.clipPath(this.w);
        super.dispatchDraw(canvas);
        canvas.restore();
        this.d.g(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TextView textView = this.e;
        Layout layout = textView.getLayout();
        int M = an.M(19.0f);
        int i5 = 0;
        if (layout != null && layout.getLineCount() > 0) {
            i5 = layout.getLineBaseline(0);
        }
        int i6 = M - i5;
        textView.layout(an.M(32.0f), i6, textView.getMeasuredWidth() + an.M(32.0f), textView.getMeasuredHeight() + i6);
        this.d.h0(an.M(4.0f), an.M(3.0f), an.M(22.0f), an.M(22.0f));
        setPivotX(0.0f);
        setPivotY(i4 - i2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, size - an.M(44.0f)), Integer.MIN_VALUE);
        TextView textView = this.e;
        textView.measure(makeMeasureSpec, 0);
        this.y = an.M(44.0f) + textView.getMeasuredWidth();
        int d = qz6.d(8.0f, textView.getMeasuredHeight(), an.M(28.0f));
        this.H = d;
        setMeasuredDimension(size, d);
        if (!this.I) {
            this.I = true;
            this.n.f(true, this.y);
            this.r.f(true, this.H);
        }
        invalidate();
    }
}
