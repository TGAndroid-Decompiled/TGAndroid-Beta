package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class y1f extends FrameLayout implements rle {
    private Path a;
    public final Paint b;
    public final ec c;
    public Boolean d;
    public final h2f e;

    public y1f(h2f h2fVar, Context context) {
        super(context);
        this.e = h2fVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new ec(this, (byte) 12);
        paint.setColor(yle.u0(yle.b5, h2fVar.K0));
        yle.m(paint);
    }

    public final void a() {
        h2f h2fVar = this.e;
        if (h2fVar.H != null) {
            float max = ((Math.max(h2fVar.H.getHeight() + (nm.M(56.0f) + nm.m), h2fVar.D0(true)) + getY()) - h2fVar.H.getTop()) - h2fVar.H.getHeight();
            if (Math.abs(h2fVar.H.getTranslationY() - max) > 0.5f) {
                h2fVar.H.setTranslationY(max);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int s;
        h2f h2fVar = this.e;
        boolean z2 = true;
        float D0 = h2fVar.D0(true);
        float Y1 = nm.Y1(mvh.a(D0 / nm.O(24.0f), 0.0f, 1.0f), 0, nm.M(12.0f));
        h2fVar.v1.setTranslationY(Math.max(nm.m, D0));
        if (D0 <= nm.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            this.d = Boolean.valueOf(z);
            Window window = h2fVar.getWindow();
            if (z) {
                s = yle.u0(yle.b5, h2fVar.K0);
            } else {
                s = yle.s(yle.u0(yle.m8, h2fVar.K0), 855638016);
            }
            if (nm.B(s) <= 0.721f) {
                z2 = false;
            }
            nm.s3(window, z2);
        }
        a();
        this.a.rewind();
        RectF rectF = nm.P;
        rectF.set(0.0f, D0, getWidth(), getHeight() + Y1);
        this.a.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        h2f h2fVar = this.e;
        jke jkeVar = h2fVar.I1;
        yje yjeVar = h2fVar.H1;
        if (yjeVar != null && jkeVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + yjeVar.w());
            }
            if (yjeVar.w() && jkeVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = jkeVar.b(motionEvent);
            if (motionEvent.getAction() == 1) {
                Log.d("TA2", "checkOnTap=" + b);
            }
            if (b) {
                motionEvent.setAction(3);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.c);
        setTag(2131296353, new o00((byte) 17));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.c);
        setTag(2131296353, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        a();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(yle.u0(yle.b5, this.e.K0));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
