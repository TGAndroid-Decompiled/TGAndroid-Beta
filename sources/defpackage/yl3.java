package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.ActionBar.a;
public final class yl3 extends View implements kvb {
    public final in0 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    public final hf3 f;

    public yl3(Context context) {
        super(context);
        this.a = new in0(380L, this, n63.h);
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new hf3(this, (byte) 11);
        updateColors();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ul.f3(this.f, 3000L);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ul.r(this.f);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f = this.a.e;
        RectF rectF = this.d;
        RectF rectF2 = this.c;
        RectF rectF3 = this.e;
        ul.X1(f, rectF, rectF2, rectF3);
        float W1 = ul.W1(f, ul.M(15.0f), 0);
        canvas.drawRoundRect(rectF3, W1, W1, this.b);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int paddingTop = getPaddingTop();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(paddingTop + currentActionBarHeight, 1073741824));
        this.c.set(0.0f, 0.0f, getMeasuredWidth(), paddingTop);
        int M = ((currentActionBarHeight / 2) + paddingTop) - ul.M(15.0f);
        int M2 = ul.M(12.0f);
        this.d.set(ul.M(12.0f), M, ul.M(30.0f) + M2, ul.M(30.0f) + M);
    }

    @Override
    public final void updateColors() {
        this.b.setColor(svb.x0(null, svb.Wl, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
