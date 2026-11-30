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
public final class xva extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final kxa d;

    public xva(kxa kxaVar, Context context) {
        super(context);
        this.d = kxaVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        kxa kxaVar = this.d;
        return (kxaVar.W2.a(3) * kxaVar.y2.getMeasuredHeight()) + (kxaVar.W2.a(2) * kxaVar.w2.getMeasuredHeight()) + (kxaVar.W2.a(1) * kxaVar.n2.getMeasuredHeight()) + (kxaVar.W2.a(0) * kxaVar.b2.getMeasuredHeight()) + kxaVar.a2.getRealHeight() + 0.0f;
    }

    public final float b() {
        mwa mwaVar;
        float max = Math.max(0.0f, getHeight() - a());
        kxa kxaVar = this.d;
        l99 l99Var = kxaVar.n1;
        int childCount = l99Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = l99Var.getChildAt(childCount);
            l99Var.getClass();
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                if (S == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (S == 1) {
                    max = childAt.getY();
                    break;
                } else if (S == 0) {
                    max = childAt.getY() - kxaVar.a2.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (kxaVar.W2.a(4) * kxaVar.O()) + max;
        Float f = kxaVar.V2;
        if (f != null && (mwaVar = kxaVar.W2) != null && mwaVar.c < 1.0f) {
            return gl.S1(f.floatValue(), a, kxaVar.W2.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        kxa kxaVar = this.d;
        vva vvaVar = kxaVar.Z1;
        vvaVar.setTranslationY(b - vvaVar.getHeight());
        float l = Utilities.l(gl.y1(b - vvaVar.getHeight(), 0.0f, gl.M(32.0f)));
        vvaVar.setAlpha(kxaVar.W2.a(0) * l);
        vvaVar.setScaleX(gl.S1(0.5f, 1.0f, l));
        vvaVar.setScaleY(gl.S1(0.5f, 1.0f, l));
        gxa gxaVar = kxaVar.a2;
        gxaVar.setTranslationY(b);
        kxaVar.b2.setTranslationY(gxaVar.getRealHeight() + b);
        kxaVar.n2.setTranslationY(gxaVar.getRealHeight() + b);
        kxaVar.w2.setTranslationY(gxaVar.getRealHeight() + b);
        kxaVar.y2.setTranslationY(gxaVar.getRealHeight() + b);
        FrameLayout frameLayout = kxaVar.F;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - gl.n);
        }
        gl.S3(kxaVar.j2, kxaVar.n1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        kxa kxaVar = this.d;
        ky0 ky0Var = kxaVar.o1;
        FrameLayout frameLayout = kxaVar.g2;
        kxaVar.S0(canvas, this);
        canvas.save();
        float b = b();
        float M = gl.M(12.0f);
        RectF rectF = this.a;
        rectF.set(kxaVar.u0, b, getWidth() - kxaVar.u0, getHeight() + M);
        int v0 = pqb.v0(pqb.h5, kxaVar.J0);
        Paint paint = this.b;
        paint.setColor(v0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(kxaVar.u0, getHeight() - getPaddingBottom(), getWidth() - kxaVar.u0, getHeight(), paint);
            paint.setAlpha(255);
        }
        c();
        canvas.restore();
        if (ky0Var != null && ky0Var.getVisibility() == 0 && ky0Var.getAlpha() > 0.0f) {
            if (ky0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(ky0Var.getX(), ky0Var.getY(), ky0Var.getMeasuredWidth() + ky0Var.getX(), ky0Var.getMeasuredHeight() + ky0Var.getY(), (int) (ky0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(ky0Var.getX(), ky0Var.getY(), ky0Var.getX() + ky0Var.getMeasuredWidth(), ky0Var.getY() + ky0Var.getMeasuredHeight());
            }
            canvas.translate(ky0Var.getX(), ky0Var.getY());
            ky0Var.draw(canvas);
            canvas.restore();
        }
        kxaVar.R0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            kxa kxaVar = this.d;
            if (kxaVar.b.isAttachedToWindow()) {
                kxaVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        kxa kxaVar = this.d;
        if (view == kxaVar.o1) {
            return false;
        }
        if (view != kxaVar.Z1) {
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
        kxa kxaVar = this.d;
        FrameLayout frameLayout = kxaVar.i2;
        ox0 ox0Var = kxaVar.O2;
        if (ox0Var != null) {
            int finalHeight = kxaVar.a2.getFinalHeight();
            int q1 = kxaVar.q1();
            if (kxaVar.W2.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            ox0Var.H(finalHeight, q1 + i5);
        }
        kxaVar.P1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        kxa kxaVar = this.d;
        FrameLayout frameLayout = kxaVar.i2;
        int O = kxaVar.O();
        int i4 = 0;
        setPadding(0, 0, 0, O);
        gxa gxaVar = kxaVar.a2;
        gxaVar.N.setPadding(0, 0, 0, O);
        int size = View.MeasureSpec.getSize(i2);
        kxaVar.q1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof jh5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(gl.M(100.0f), 1073741824));
            } else if (childAt == kxaVar.n1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - O, 1073741824));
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
        ox0 ox0Var = kxaVar.O2;
        if (ox0Var != null) {
            int finalHeight = gxaVar.getFinalHeight();
            int q1 = kxaVar.q1();
            if (kxaVar.W2.d(1) && frameLayout.getVisibility() == 0) {
                i4 = frameLayout.getMeasuredHeight();
            }
            ox0Var.H(finalHeight, q1 + i4);
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.F;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - gl.n);
        }
    }
}
