package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class yib extends FrameLayout {
    public final gn a;
    public float b;
    private final Path c;
    public final rjb d;

    public yib(rjb rjbVar, Context context) {
        super(context);
        this.d = rjbVar;
        this.a = new gn(250L, this, f73.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float paddingTop;
        float y;
        rjb rjbVar = this.d;
        View[] viewPages = rjbVar.h1.getViewPages();
        float f3 = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                ljb ljbVar = (ljb) view;
                float i2 = Utilities.i(1.0f - Math.abs(ljbVar.getTranslationX() / ljbVar.getMeasuredWidth()), 1.0f, f3);
                float f4 = this.b;
                ag9 ag9Var = ljbVar.f;
                FrameLayout frameLayout = ljbVar.e;
                lb6 lb6Var = ljbVar.h;
                if (!lb6Var.t && ljbVar.a != 0) {
                    f2 = f3;
                } else {
                    f2 = bm.q.y;
                }
                for (int i3 = 0; i3 < ag9Var.getChildCount(); i3++) {
                    View childAt = ag9Var.getChildAt(i3);
                    if (lb6Var.t) {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f2) {
                            f2 = bm.U1(f2, y2, alpha);
                        }
                    } else if (ljbVar.a == 0) {
                        if (!(childAt instanceof kjb)) {
                            f2 = Math.min(childAt.getY() + frameLayout.getPaddingTop(), f2);
                        }
                    } else {
                        if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 33) {
                            paddingTop = childAt.getBottom() + frameLayout.getPaddingTop();
                            y = childAt.getTranslationY();
                        } else if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                            paddingTop = frameLayout.getPaddingTop();
                            y = childAt.getY();
                        }
                        f2 = y + paddingTop;
                        break;
                    }
                }
                this.b = (f2 * i2) + f4;
                if (ljbVar.getVisibility() == 0) {
                    ljbVar.k();
                }
            }
            i++;
            f3 = 0.0f;
        }
        if (this.b <= bm.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.a.e(false, f);
        float max = Math.max(bm.m, this.b) - (bm.m * e);
        this.b = max;
        RectF rectF = bm.P;
        rectF.set(rjbVar.s0, max, getWidth() - rjbVar.s0, bm.M(8.0f) + getHeight());
        float X1 = bm.X1(e, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, rjbVar.H1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.b) {
            this.d.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
