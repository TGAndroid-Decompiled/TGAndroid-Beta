package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class zeb extends FrameLayout {
    public final tm a;
    public float b;
    private final Path c;
    public final sfb d;

    public zeb(sfb sfbVar, Context context) {
        super(context);
        this.d = sfbVar;
        this.a = new tm(250L, this, j63.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float paddingTop;
        float y;
        sfb sfbVar = this.d;
        View[] viewPages = sfbVar.h1.getViewPages();
        float f3 = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                nfb nfbVar = (nfb) view;
                float i2 = Utilities.i(1.0f - Math.abs(nfbVar.getTranslationX() / nfbVar.getMeasuredWidth()), 1.0f, f3);
                float f4 = this.b;
                mc9 mc9Var = nfbVar.f;
                FrameLayout frameLayout = nfbVar.e;
                v86 v86Var = nfbVar.h;
                if (!v86Var.t && nfbVar.a != 0) {
                    f2 = f3;
                } else {
                    f2 = ol.q.y;
                }
                for (int i3 = 0; i3 < mc9Var.getChildCount(); i3++) {
                    View childAt = mc9Var.getChildAt(i3);
                    if (v86Var.t) {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f2) {
                            f2 = ol.S1(f2, y2, alpha);
                        }
                    } else if (nfbVar.a == 0) {
                        if (!(childAt instanceof mfb)) {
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
                if (nfbVar.getVisibility() == 0) {
                    nfbVar.k();
                }
            }
            i++;
            f3 = 0.0f;
        }
        if (this.b <= ol.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.a.e(false, f);
        float max = Math.max(ol.m, this.b) - (ol.m * e);
        this.b = max;
        RectF rectF = ol.P;
        rectF.set(sfbVar.s0, max, getWidth() - sfbVar.s0, ol.M(8.0f) + getHeight());
        float V1 = ol.V1(e, ol.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, sfbVar.H1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, V1, V1, Path.Direction.CW);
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
