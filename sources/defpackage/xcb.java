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
public final class xcb extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final meb d;

    public xcb(meb mebVar, Context context) {
        super(context);
        this.d = mebVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        meb mebVar = this.d;
        return (mebVar.c3.a(3) * mebVar.A2.getMeasuredHeight()) + (mebVar.c3.a(2) * mebVar.y2.getMeasuredHeight()) + (mebVar.c3.a(1) * mebVar.p2.getMeasuredHeight()) + (mebVar.c3.a(0) * mebVar.a2.getMeasuredHeight()) + mebVar.Z1.getRealHeight() + 0.0f;
    }

    public final float b() {
        odb odbVar;
        float max = Math.max(0.0f, getHeight() - a());
        meb mebVar = this.d;
        uo9 uo9Var = mebVar.m1;
        int childCount = uo9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = uo9Var.getChildAt(childCount);
            uo9Var.getClass();
            int U = RecyclerView.U(childAt);
            if (U >= 0) {
                if (U == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (U == 1) {
                    max = childAt.getY();
                    break;
                } else if (U == 0) {
                    max = childAt.getY() - mebVar.Z1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (mebVar.c3.a(4) * mebVar.J()) + max;
        Float f = mebVar.b3;
        if (f != null && (odbVar = mebVar.c3) != null && odbVar.c < 1.0f) {
            return cn.V1(f.floatValue(), a, mebVar.c3.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        meb mebVar = this.d;
        vcb vcbVar = mebVar.Y1;
        vcbVar.setTranslationY(b - vcbVar.getHeight());
        float l = Utilities.l(cn.B1(b - vcbVar.getHeight(), 0.0f, cn.M(32.0f)));
        vcbVar.setAlpha(mebVar.c3.a(0) * l);
        vcbVar.setScaleX(cn.V1(0.5f, 1.0f, l));
        vcbVar.setScaleY(cn.V1(0.5f, 1.0f, l));
        ieb iebVar = mebVar.Z1;
        iebVar.setTranslationY(b);
        mebVar.a2.setTranslationY(iebVar.getRealHeight() + b);
        mebVar.p2.setTranslationY(iebVar.getRealHeight() + b);
        mebVar.y2.setTranslationY(iebVar.getRealHeight() + b);
        mebVar.A2.setTranslationY(iebVar.getRealHeight() + b);
        FrameLayout frameLayout = mebVar.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - cn.n);
        }
        cn.V3(mebVar.l2, mebVar.m1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        meb mebVar = this.d;
        g11 g11Var = mebVar.n1;
        FrameLayout frameLayout = mebVar.i2;
        mebVar.N0(canvas, this);
        canvas.save();
        float b = b();
        ieb iebVar = mebVar.Z1;
        if (iebVar != null && iebVar.S) {
            f = 20.0f;
        } else {
            f = 12.0f;
        }
        float M = cn.M(f);
        RectF rectF = this.a;
        rectF.set(mebVar.v0, b, getWidth() - mebVar.v0, getHeight() + M);
        int u0 = l8c.u0(l8c.b5, mebVar.K0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(mebVar.v0, getHeight() - getPaddingBottom(), getWidth() - mebVar.v0, getHeight(), paint);
            paint.setAlpha(255);
        }
        c();
        canvas.restore();
        if (g11Var != null && g11Var.getVisibility() == 0 && g11Var.getAlpha() > 0.0f) {
            if (g11Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(g11Var.getX(), g11Var.getY(), g11Var.getMeasuredWidth() + g11Var.getX(), g11Var.getMeasuredHeight() + g11Var.getY(), (int) (g11Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(g11Var.getX(), g11Var.getY(), g11Var.getX() + g11Var.getMeasuredWidth(), g11Var.getY() + g11Var.getMeasuredHeight());
            }
            canvas.translate(g11Var.getX(), g11Var.getY());
            g11Var.draw(canvas);
            canvas.restore();
        }
        mebVar.M0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            meb mebVar = this.d;
            if (mebVar.b.isAttachedToWindow()) {
                mebVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        meb mebVar = this.d;
        if (view == mebVar.n1) {
            return false;
        }
        if (view != mebVar.Y1) {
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
        meb mebVar = this.d;
        FrameLayout frameLayout = mebVar.k2;
        j01 j01Var = mebVar.S2;
        if (j01Var != null) {
            int finalHeight = mebVar.Z1.getFinalHeight();
            int o1 = mebVar.o1();
            if (mebVar.c3.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            j01Var.H(finalHeight, o1 + i5);
        }
        mebVar.O1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        meb mebVar = this.d;
        FrameLayout frameLayout = mebVar.k2;
        int J = mebVar.J();
        int i4 = 0;
        setPadding(0, 0, 0, J);
        ieb iebVar = mebVar.Z1;
        iebVar.Q.setPadding(0, 0, 0, J);
        int size = View.MeasureSpec.getSize(i2);
        mebVar.p1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof ws5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(cn.M(100.0f), 1073741824));
            } else if (childAt == mebVar.m1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - J, 1073741824));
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
        j01 j01Var = mebVar.S2;
        if (j01Var != null) {
            int finalHeight = iebVar.getFinalHeight();
            int o1 = mebVar.o1();
            if (mebVar.c3.d(1) && frameLayout.getVisibility() == 0) {
                i4 = frameLayout.getMeasuredHeight();
            }
            j01Var.H(finalHeight, o1 + i4);
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - cn.n);
        }
    }
}
