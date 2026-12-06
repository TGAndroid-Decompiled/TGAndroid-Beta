package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class z0b extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final m2b d;

    public z0b(m2b m2bVar, Context context) {
        super(context);
        this.d = m2bVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        m2b m2bVar = this.d;
        return (m2bVar.S2.a(3) * m2bVar.u2.getMeasuredHeight()) + (m2bVar.S2.a(2) * m2bVar.s2.getMeasuredHeight()) + (m2bVar.S2.a(1) * m2bVar.j2.getMeasuredHeight()) + (m2bVar.S2.a(0) * m2bVar.X1.getMeasuredHeight()) + m2bVar.W1.getRealHeight() + 0.0f;
    }

    public final float b() {
        o1b o1bVar;
        float max = Math.max(0.0f, getHeight() - a());
        m2b m2bVar = this.d;
        ce9 ce9Var = m2bVar.j1;
        int childCount = ce9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = ce9Var.getChildAt(childCount);
            ce9Var.getClass();
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                if (S == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (S == 1) {
                    max = childAt.getY();
                    break;
                } else if (S == 0) {
                    max = childAt.getY() - m2bVar.W1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (m2bVar.S2.a(4) * m2bVar.K()) + max;
        Float f = m2bVar.R2;
        if (f != null && (o1bVar = m2bVar.S2) != null && o1bVar.c < 1.0f) {
            return ul.T1(f.floatValue(), a, m2bVar.S2.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        m2b m2bVar = this.d;
        x0b x0bVar = m2bVar.V1;
        x0bVar.setTranslationY(b - x0bVar.getHeight());
        float l = Utilities.l(ul.z1(b - x0bVar.getHeight(), 0.0f, ul.M(32.0f)));
        x0bVar.setAlpha(m2bVar.S2.a(0) * l);
        x0bVar.setScaleX(ul.T1(0.5f, 1.0f, l));
        x0bVar.setScaleY(ul.T1(0.5f, 1.0f, l));
        i2b i2bVar = m2bVar.W1;
        i2bVar.setTranslationY(b);
        m2bVar.X1.setTranslationY(i2bVar.getRealHeight() + b);
        m2bVar.j2.setTranslationY(i2bVar.getRealHeight() + b);
        m2bVar.s2.setTranslationY(i2bVar.getRealHeight() + b);
        m2bVar.u2.setTranslationY(i2bVar.getRealHeight() + b);
        FrameLayout frameLayout = m2bVar.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - ul.n);
        }
        ul.T3(m2bVar.f2, m2bVar.j1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        m2b m2bVar = this.d;
        nz0 nz0Var = m2bVar.k1;
        FrameLayout frameLayout = m2bVar.c2;
        m2bVar.M0(canvas, this);
        canvas.save();
        float b = b();
        float M = ul.M(12.0f);
        RectF rectF = this.a;
        rectF.set(m2bVar.s0, b, getWidth() - m2bVar.s0, getHeight() + M);
        int w0 = svb.w0(svb.h5, m2bVar.H0);
        Paint paint = this.b;
        paint.setColor(w0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(m2bVar.s0, getHeight() - getPaddingBottom(), getWidth() - m2bVar.s0, getHeight(), paint);
            paint.setAlpha(255);
        }
        c();
        canvas.restore();
        if (nz0Var != null && nz0Var.getVisibility() == 0 && nz0Var.getAlpha() > 0.0f) {
            if (nz0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(nz0Var.getX(), nz0Var.getY(), nz0Var.getMeasuredWidth() + nz0Var.getX(), nz0Var.getMeasuredHeight() + nz0Var.getY(), (int) (nz0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(nz0Var.getX(), nz0Var.getY(), nz0Var.getX() + nz0Var.getMeasuredWidth(), nz0Var.getY() + nz0Var.getMeasuredHeight());
            }
            canvas.translate(nz0Var.getX(), nz0Var.getY());
            nz0Var.draw(canvas);
            canvas.restore();
        }
        m2bVar.L0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            m2b m2bVar = this.d;
            if (m2bVar.b.isAttachedToWindow()) {
                m2bVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        m2b m2bVar = this.d;
        if (view == m2bVar.k1) {
            return false;
        }
        if (view != m2bVar.V1) {
            canvas.save();
            canvas.clipPath(this.c);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        m2b m2bVar = this.d;
        FrameLayout frameLayout = m2bVar.e2;
        ry0 ry0Var = m2bVar.K2;
        if (ry0Var != null) {
            int finalHeight = m2bVar.W1.getFinalHeight();
            int k1 = m2bVar.k1();
            if (m2bVar.S2.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            ry0Var.H(finalHeight, k1 + i5);
        }
        m2bVar.J1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        m2b m2bVar = this.d;
        FrameLayout frameLayout = m2bVar.e2;
        int K = m2bVar.K();
        int i4 = 0;
        setPadding(0, 0, 0, K);
        i2b i2bVar = m2bVar.W1;
        i2bVar.N.setPadding(0, 0, 0, K);
        int size = View.MeasureSpec.getSize(i2);
        m2bVar.m1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof uk5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(ul.M(100.0f), 1073741824));
            } else if (childAt == m2bVar.j1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - K, 1073741824));
            } else {
                if (childAt.getLayoutParams() != null && childAt.getLayoutParams().height == -1) {
                    i3 = size;
                } else {
                    i3 = 9999;
                }
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE));
            }
        }
        setMeasuredDimension(size2, size);
        ry0 ry0Var = m2bVar.K2;
        if (ry0Var != null) {
            int finalHeight = i2bVar.getFinalHeight();
            int k1 = m2bVar.k1();
            if (m2bVar.S2.d(1) && frameLayout.getVisibility() == 0) {
                i4 = frameLayout.getMeasuredHeight();
            }
            ry0Var.H(finalHeight, k1 + i4);
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - ul.n);
        }
    }
}
