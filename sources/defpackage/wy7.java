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
public final class wy7 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final y88 d;
    public final ndb e;

    public wy7(ndb ndbVar, Context context, y88 y88Var) {
        super(context);
        this.e = ndbVar;
        this.d = y88Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = ndbVar.h1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        ndb ndbVar = this.e;
        yib yibVar = ndbVar.k1;
        Paint paint = ndbVar.i1;
        Paint paint2 = ndbVar.h1;
        Paint paint3 = ndbVar.j1;
        barView = ndbVar.getBarView();
        RectF rectF = gl.P;
        int left = barView.getLeft();
        ky7 ky7Var = ndbVar.g1;
        rectF.set(gl.V1(ndbVar.n1, left, ky7Var.getLeft()), gl.V1(ndbVar.n1, barView.getTop(), ky7Var.getTop()), gl.V1(ndbVar.n1, barView.getRight(), ky7Var.getRight()), gl.V1(ndbVar.n1, barView.getBottom(), ky7Var.getBottom()));
        float V1 = gl.V1(ndbVar.n1, gl.M(32.0f), gl.M(24.0f));
        canvas.drawRoundRect(rectF, V1, V1, ndbVar.o1);
        if (barView.getChildCount() >= 1 && ndbVar.n1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof jx7) {
                childAt = ((jx7) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - ndbVar.n1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = yibVar.a;
                int i2 = ndbVar.J0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = ndbVar.U0;
                    } else if (i2 == 2) {
                        viewGroup = ndbVar.V0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof jx7) {
                        childAt2 = ((jx7) viewGroup).getColorClickableView();
                    }
                    x = gl.S1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), ndbVar.K0);
                    y = gl.S1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), ndbVar.K0);
                }
                if (ky7Var != null && ky7Var.getChildCount() > 0) {
                    View childAt3 = ky7Var.getChildAt(0);
                    x = gl.S1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (ky7Var.getX() - barView.getLeft()), ndbVar.n1);
                    y = gl.S1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (ky7Var.getY() - barView.getTop()), ndbVar.n1);
                    i = en2.f(ndbVar.n1, yibVar.a, this.d.b(0));
                }
                if (x != this.a || y != this.b) {
                    this.a = x;
                    this.b = y;
                    paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - gl.M(0.5f);
                if (ky7Var != null && ky7Var.getChildCount() > 0) {
                    View childAt4 = ky7Var.getChildAt(0);
                    min = gl.S1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - gl.M(2.0f), ndbVar.n1);
                }
                float f = min;
                rectF.set(x - f, y - f, x + f, y + f);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f - gl.M(3.0f);
                if (ky7Var != null && ky7Var.getSelectedColorIndex() != 0) {
                    M = gl.S1(f - gl.M(3.0f), gl.M(2.0f) + f, ndbVar.n1);
                }
                cx7.D1(x, y, M, paint.getColor(), canvas2);
                if (ky7Var != null && ky7Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * ndbVar.n1));
                    canvas2.drawCircle(x, y, uv6.B(1.0f, ndbVar.n1, paint3.getStrokeWidth() + gl.M(3.0f), f), paint3);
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
        jy7 jy7Var = this.e.E0;
        if (jy7Var != null) {
            jy7Var.invalidate();
        }
    }
}
