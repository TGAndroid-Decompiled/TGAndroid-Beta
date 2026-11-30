package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class x06 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final pf8 d;

    public x06(pf8 pf8Var, Context context) {
        super(context);
        this.d = pf8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = pf8Var.x1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hl.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        pf8 pf8Var = this.d;
        fkb fkbVar = pf8Var.A1;
        Paint paint = pf8Var.y1;
        Paint paint2 = pf8Var.x1;
        Paint paint3 = pf8Var.z1;
        barView = pf8Var.getBarView();
        Rect rect = hl.Q;
        int left = barView.getLeft();
        w06 w06Var = pf8Var.w1;
        rect.set(hl.V1(pf8Var.D1, left, w06Var.getLeft()), hl.V1(pf8Var.D1, barView.getTop(), w06Var.getTop()), hl.V1(pf8Var.D1, barView.getRight(), w06Var.getRight()), hl.V1(pf8Var.D1, barView.getBottom(), w06Var.getBottom()));
        RectF rectF = hl.P;
        rectF.set(rect);
        float V1 = hl.V1(pf8Var.D1, hl.M(32.0f), hl.M(24.0f));
        if (pf8Var.W1 != null) {
            rect.inset(-hl.M(4.0f), -hl.M(4.0f));
            pf8Var.W1.s(V1);
            pf8Var.W1.setBounds(rect);
            pf8Var.W1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, V1, V1, pf8Var.E1);
        }
        if (barView.getChildCount() >= 1 && pf8Var.D1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof qy7) {
                childAt = ((qy7) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - pf8Var.D1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = fkbVar.a;
                int i2 = pf8Var.X0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = pf8Var.j1;
                    } else if (i2 == 2) {
                        viewGroup = pf8Var.k1;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof qy7) {
                        childAt2 = ((qy7) viewGroup).getColorClickableView();
                    }
                    x = hl.S1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), pf8Var.Y0);
                    y = hl.S1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), pf8Var.Y0);
                }
                if (w06Var != null && w06Var.getChildCount() > 0) {
                    View childAt3 = w06Var.getChildAt(0);
                    x = hl.S1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (w06Var.getX() - barView.getLeft()), pf8Var.D1);
                    y = hl.S1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (w06Var.getY() - barView.getTop()), pf8Var.D1);
                    i = fn2.f(pf8Var.D1, fkbVar.a, pf8Var.L1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - hl.M(0.5f);
                if (w06Var != null && w06Var.getChildCount() > 0) {
                    View childAt4 = w06Var.getChildAt(0);
                    min = hl.S1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - hl.M(2.0f), pf8Var.D1);
                }
                float f3 = min;
                rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f3 - hl.M(3.0f);
                if (w06Var != null && w06Var.getSelectedColorIndex() != 0) {
                    M = hl.S1(f3 - hl.M(3.0f), hl.M(2.0f) + f3, pf8Var.D1);
                }
                jy7.D1(f, f2, M, paint.getColor(), canvas2);
                if (w06Var != null && w06Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * pf8Var.D1));
                    canvas2.drawCircle(f, f2, uv6.B(1.0f, pf8Var.D1, paint3.getStrokeWidth() + hl.M(3.0f), f3), paint3);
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
        zc zcVar = this.d.T0;
        if (zcVar != null) {
            zcVar.invalidate();
        }
    }
}
