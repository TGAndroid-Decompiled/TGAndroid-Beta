package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class x18 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final zb8 d;
    public final rgb e;

    public x18(rgb rgbVar, Context context, zb8 zb8Var) {
        super(context);
        this.e = rgbVar;
        this.d = zb8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = rgbVar.r1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ol.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        rgb rgbVar = this.e;
        dmb dmbVar = rgbVar.u1;
        Paint paint = rgbVar.s1;
        Paint paint2 = rgbVar.r1;
        Paint paint3 = rgbVar.t1;
        barView = rgbVar.getBarView();
        RectF rectF = ol.P;
        int left = barView.getLeft();
        l18 l18Var = rgbVar.q1;
        rectF.set(ol.V1(rgbVar.x1, left, l18Var.getLeft()), ol.V1(rgbVar.x1, barView.getTop(), l18Var.getTop()), ol.V1(rgbVar.x1, barView.getRight(), l18Var.getRight()), ol.V1(rgbVar.x1, barView.getBottom(), l18Var.getBottom()));
        float V1 = ol.V1(rgbVar.x1, ol.M(32.0f), ol.M(24.0f));
        canvas.drawRoundRect(rectF, V1, V1, rgbVar.y1);
        if (barView.getChildCount() >= 1 && rgbVar.x1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof k08) {
                childAt = ((k08) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - rgbVar.x1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = dmbVar.a;
                int i2 = rgbVar.T0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = rgbVar.e1;
                    } else if (i2 == 2) {
                        viewGroup = rgbVar.f1;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof k08) {
                        childAt2 = ((k08) viewGroup).getColorClickableView();
                    }
                    x = ol.S1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), rgbVar.U0);
                    y = ol.S1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), rgbVar.U0);
                }
                if (l18Var != null && l18Var.getChildCount() > 0) {
                    View childAt3 = l18Var.getChildAt(0);
                    x = ol.S1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (l18Var.getX() - barView.getLeft()), rgbVar.x1);
                    y = ol.S1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (l18Var.getY() - barView.getTop()), rgbVar.x1);
                    i = lo2.f(rgbVar.x1, dmbVar.a, this.d.b(0));
                }
                if (x != this.a || y != this.b) {
                    this.a = x;
                    this.b = y;
                    paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - ol.M(0.5f);
                if (l18Var != null && l18Var.getChildCount() > 0) {
                    View childAt4 = l18Var.getChildAt(0);
                    min = ol.S1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - ol.M(2.0f), rgbVar.x1);
                }
                float f = min;
                rectF.set(x - f, y - f, x + f, y + f);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f - ol.M(3.0f);
                if (l18Var != null && l18Var.getSelectedColorIndex() != 0) {
                    M = ol.S1(f - ol.M(3.0f), ol.M(2.0f) + f, rgbVar.x1);
                }
                d08.H1(x, y, M, paint.getColor(), canvas2);
                if (l18Var != null && l18Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * rgbVar.x1));
                    canvas2.drawCircle(x, y, my6.B(1.0f, rgbVar.x1, paint3.getStrokeWidth() + ol.M(3.0f), f), paint3);
                }
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        k18 k18Var = this.e.O0;
        if (k18Var != null) {
            k18Var.invalidate();
        }
    }
}
