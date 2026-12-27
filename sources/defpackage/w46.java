package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class w46 extends FrameLayout {
    public final eo0 a;
    private final Path b;
    public final RectF c;
    public float d;
    public final y46 e;

    public w46(y46 y46Var, Context context) {
        super(context);
        this.e = y46Var;
        this.b = new Path();
        this.c = new RectF();
        this.d = -1.0f;
        eo0 c = y46Var.getBaseSimpleGlass().c.c(this, null, false);
        c.q(r1g.m(y46Var.getResourceProvider()));
        c.r(an.M(6.0f));
        this.a = c;
        setWillNotDraw(false);
        addView(y46Var.e, tzg.c(-1.0f, -1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f = this.e.a.f;
        if (f < 1.0f) {
            return;
        }
        float min = Math.min(1.0f, f / an.M(44.0f));
        float M = (1.0f - min) * an.M(24.0f);
        RectF rectF = this.c;
        rectF.set(M, 0.0f, getWidth() - M, f);
        float min2 = Math.min(f / 2.0f, an.M(22.0f));
        int i = (Math.abs(min2 - this.d) > 0.5f ? 1 : (Math.abs(min2 - this.d) == 0.5f ? 0 : -1));
        eo0 eo0Var = this.a;
        if (i > 0) {
            this.d = min2;
            eo0Var.s(min2);
        }
        int M2 = an.M(6.0f);
        eo0Var.setBounds(((int) rectF.left) - M2, ((int) rectF.top) - M2, ((int) rectF.right) + M2, ((int) rectF.bottom) + M2);
        eo0Var.setAlpha((int) (min * 255.0f));
        eo0Var.draw(canvas);
        canvas.save();
        this.b.rewind();
        this.b.addRoundRect(rectF, min2, min2, Path.Direction.CW);
        canvas.clipPath(this.b);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > this.e.a.f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.e.x, 1073741824));
    }
}
