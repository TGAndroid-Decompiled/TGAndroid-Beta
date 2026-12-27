package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class wx1 extends FrameLayout implements hrd {
    private Path a;
    public float b;
    public int c;
    public final boolean d;
    public int e;
    public int f;
    public final View h;
    public yr0 n;

    public wx1(Context context) {
        super(context);
        this.a = new Path();
        this.c = ord.v0(null, ord.xi, false);
        this.d = true;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        textView.setAlpha(0.0f);
        textView.setGravity(17);
        textView.setTypeface(an.o());
        addView(textView, tzg.d(-1, -1.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setSize(an.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.0f);
        radialProgressView.setScaleY(0.0f);
        addView(radialProgressView, tzg.d(28, 28.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        View view = new View(context);
        this.h = view;
        int i = ord.zi;
        Drawable d0 = ord.d0(ord.v0(null, i, false), 2, -1);
        msd M = qsd.M(i);
        view.setBackground(d0);
        qsd.j(view, d0, null, M, null);
        addView(view, tzg.d(-1, -1.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.Of));
        hashSet.add(Integer.valueOf(ord.xi));
    }

    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        float height = (getHeight() - an.M(32.0f)) / 2.0f;
        float max = Math.max((getWidth() - this.f) - an.M(4.0f), getHeight()) * this.b;
        float M = an.M(16.0f) + max;
        RectF rectF = an.P;
        rectF.set(an.M(14.0f) - max, (an.M(4.0f) + height) - max, an.M(6.0f) + this.f + max, (getHeight() - an.M(12.0f)) + max);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.drawColor(this.e);
        canvas.saveLayerAlpha(rectF, (int) ((1.0f - (Math.min(0.5f, this.b) / 0.5f)) * 255.0f), 31);
        canvas.translate(an.M(10.0f), height);
        yr0 yr0Var = this.n;
        if (yr0Var != null) {
            yr0Var.setDrawBackgroundDrawable(false);
            this.n.draw(canvas);
            this.n.setDrawBackgroundDrawable(true);
        }
        canvas.restore();
        canvas.translate((1.0f - this.b) * (-an.M(8.0f)), 0.0f);
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        if (getParent() instanceof View) {
            i3 = ((View) getParent()).getHeight();
        } else {
            i3 = 0;
        }
        if (i3 > 0) {
            size = Math.min(size, i3);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(i2)));
    }

    public void setBotMenuButton(yr0 yr0Var) {
        this.n = yr0Var;
        invalidate();
    }

    public void setMeasuredButtonWidth(int i) {
        this.f = i;
        invalidate();
    }

    public void setProgress(float f) {
        this.b = f;
        this.e = gr2.f(f, ord.v0(null, ord.Of, false), this.c);
        for (int i = 0; i < getChildCount(); i++) {
            getChildAt(i).setAlpha(f);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        try {
            if (this.d) {
                this.c = ord.v0(null, ord.xi, false);
            }
            if (this.e != 0) {
                this.e = gr2.f(this.b, ord.v0(null, ord.Of, false), this.c);
                invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
