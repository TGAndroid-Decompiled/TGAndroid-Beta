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
public final class z26 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final ri8 d;

    public z26(ri8 ri8Var, Context context) {
        super(context);
        this.d = ri8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = ri8Var.B1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        ri8 ri8Var = this.d;
        rnb rnbVar = ri8Var.E1;
        Paint paint = ri8Var.C1;
        Paint paint2 = ri8Var.B1;
        Paint paint3 = ri8Var.D1;
        barView = ri8Var.getBarView();
        Rect rect = pl.Q;
        int left = barView.getLeft();
        y26 y26Var = ri8Var.A1;
        rect.set(pl.W1(ri8Var.H1, left, y26Var.getLeft()), pl.W1(ri8Var.H1, barView.getTop(), y26Var.getTop()), pl.W1(ri8Var.H1, barView.getRight(), y26Var.getRight()), pl.W1(ri8Var.H1, barView.getBottom(), y26Var.getBottom()));
        RectF rectF = pl.P;
        rectF.set(rect);
        float W1 = pl.W1(ri8Var.H1, pl.M(32.0f), pl.M(24.0f));
        if (ri8Var.a2 != null) {
            rect.inset(-pl.M(4.0f), -pl.M(4.0f));
            ri8Var.a2.s(W1);
            ri8Var.a2.setBounds(rect);
            ri8Var.a2.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, W1, W1, ri8Var.I1);
        }
        if (barView.getChildCount() >= 1 && ri8Var.H1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof s18) {
                childAt = ((s18) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - ri8Var.H1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = rnbVar.a;
                int i2 = ri8Var.b1;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = ri8Var.n1;
                    } else if (i2 == 2) {
                        viewGroup = ri8Var.o1;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof s18) {
                        childAt2 = ((s18) viewGroup).getColorClickableView();
                    }
                    x = pl.T1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), ri8Var.c1);
                    y = pl.T1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), ri8Var.c1);
                }
                if (y26Var != null && y26Var.getChildCount() > 0) {
                    View childAt3 = y26Var.getChildAt(0);
                    x = pl.T1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (y26Var.getX() - barView.getLeft()), ri8Var.H1);
                    y = pl.T1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (y26Var.getY() - barView.getTop()), ri8Var.H1);
                    i = mo2.f(ri8Var.H1, rnbVar.a, ri8Var.P1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - pl.M(0.5f);
                if (y26Var != null && y26Var.getChildCount() > 0) {
                    View childAt4 = y26Var.getChildAt(0);
                    min = pl.T1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - pl.M(2.0f), ri8Var.H1);
                }
                float f3 = min;
                rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f3 - pl.M(3.0f);
                if (y26Var != null && y26Var.getSelectedColorIndex() != 0) {
                    M = pl.T1(f3 - pl.M(3.0f), pl.M(2.0f) + f3, ri8Var.H1);
                }
                l18.G1(f, f2, M, paint.getColor(), canvas2);
                if (y26Var != null && y26Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * ri8Var.H1));
                    canvas2.drawCircle(f, f2, wx6.B(1.0f, ri8Var.H1, paint3.getStrokeWidth() + pl.M(3.0f), f3), paint3);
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
        hd hdVar = this.d.X0;
        if (hdVar != null) {
            hdVar.invalidate();
        }
    }
}
