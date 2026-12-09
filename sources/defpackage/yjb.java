package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class yjb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final gkb e;

    public yjb(gkb gkbVar, Activity activity) {
        super(activity);
        this.e = gkbVar;
        this.c = new Paint(1);
    }

    public static void a(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
    }

    public final void b(float f) {
        float f2 = this.a;
        this.b = f;
        super.setTranslationY(f2 + f);
    }

    public final void c() {
        if (!this.e.K) {
            setBackground(nwb.b0(bm.M(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        gkb gkbVar = this.e;
        if (view == gkbVar.i0) {
            if (gkbVar.W) {
                f = bm.m;
            } else {
                f = 0.0f;
            }
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + bm.M(72.0f), new int[]{1073741824, 0}, new float[]{f / (bm.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(255);
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), bm.M(84.0f) + f);
            canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
        }
        return drawChild;
    }

    @Override
    public final void invalidate() {
        ValueAnimator valueAnimator = this.e.F;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        gkb gkbVar = this.e;
        if (gkbVar.W) {
            i5 = gkbVar.a0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        gkbVar.i0.layout(0, 0, gkbVar.T, gkbVar.U);
        gkbVar.i0.setPivotX(gkbVar.T * 0.5f);
        FrameLayout frameLayout = gkbVar.j0;
        frameLayout.layout(0, i5, gkbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = gkbVar.l0;
        frameLayout2.layout(0, gkbVar.U - frameLayout2.getMeasuredHeight(), gkbVar.T, gkbVar.U);
        FrameLayout frameLayout3 = gkbVar.n0;
        int i6 = gkbVar.U;
        frameLayout3.layout(0, i6, gkbVar.T, frameLayout3.getMeasuredHeight() + i6);
        gkbVar.m0.layout(0, 0, gkbVar.T, gkbVar.U);
        uy8 uy8Var = gkbVar.u0;
        if (uy8Var != null) {
            uy8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        gkbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        wc1 wc1Var = gkbVar.d1.N;
        if (wc1Var != null) {
            wc1Var.layout(0, 0, gkbVar.T, gkbVar.U);
            gkbVar.d1.y();
        }
        wg8 wg8Var = gkbVar.C1;
        if (wg8Var != null) {
            wg8Var.layout(0, 0, wg8Var.getMeasuredWidth(), gkbVar.C1.getMeasuredHeight());
        }
        kjb kjbVar = gkbVar.w1;
        if (kjbVar != null) {
            kjbVar.layout(0, 0, kjbVar.getMeasuredWidth(), gkbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof sz5) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            }
        }
        setPivotX(measuredWidth / 2.0f);
        setPivotY((-measuredHeight) * 0.2f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        gkb gkbVar = this.e;
        a(gkbVar.i0, gkbVar.T, gkbVar.U);
        gkbVar.h();
        a(gkbVar.j0, gkbVar.T, bm.M(150.0f));
        a(gkbVar.l0, gkbVar.T, bm.M(220.0f));
        a(gkbVar.n0, gkbVar.T, gkbVar.V);
        a(gkbVar.m0, gkbVar.T, gkbVar.U);
        a(gkbVar.s.c, size, size2);
        uy8 uy8Var = gkbVar.u0;
        if (uy8Var != null) {
            a(uy8Var, size, size2);
        }
        wc1 wc1Var = gkbVar.d1.N;
        if (wc1Var != null) {
            a(wc1Var, gkbVar.T, gkbVar.U);
        }
        wg8 wg8Var = gkbVar.C1;
        if (wg8Var != null) {
            a(wg8Var, size, size2);
        }
        kjb kjbVar = gkbVar.w1;
        if (kjbVar != null) {
            a(kjbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof sz5) {
                a(childAt, size, size2);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final void setTranslationY(float f) {
        this.a = f;
        super.setTranslationY(this.b + f);
        float i = Utilities.i((f / getMeasuredHeight()) * 4.0f, 1.0f, 0.0f);
        gkb gkbVar = this.e;
        gkbVar.L = i;
        gkbVar.m();
        gkbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / bm.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
