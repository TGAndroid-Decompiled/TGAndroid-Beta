package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class yb2 extends FrameLayout implements fwb {
    public float E;
    public boolean F;
    public float G;
    public float H;
    public float I;
    public int J;
    public final Rect K;
    public final RectF L;
    public zm0 M;
    public float N;
    public float O;
    public int P;
    public float Q;
    public boolean R;
    public ybd a;
    public final wb b;
    public final FrameLayout c;
    public final kd d;
    public boolean e;
    public ep3 f;
    public q11 h;
    public q11 n;
    public qm0 r;
    public qm0 s;
    private final Path w;
    public int x;
    public float y;

    public yb2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.K = new Rect();
        this.L = new RectF();
        this.P = 255;
        this.Q = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, k1f.e(-1, -2, 80));
        kd kdVar = new kd((byte) 13, context, this);
        this.d = kdVar;
        addView(kdVar, k1f.e(-1, -2, 80));
        this.b = new wb((byte) 8, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + bm.M(9.0f) + this.J;
        if (this.x == round && !z) {
            return;
        }
        this.x = round;
        int M = bm.M(29.0f);
        RectF rectF = this.L;
        rectF.set(0.0f, getMeasuredHeight() - this.E, getMeasuredWidth(), getMeasuredHeight());
        this.w.rewind();
        float f = M;
        this.w.addRoundRect(rectF, new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
        this.w.close();
        invalidate();
    }

    public final void b() {
        int i;
        int measuredHeight;
        zm0 zm0Var = this.M;
        if (zm0Var != null && (i = zm0Var.getBounds().top) != (measuredHeight = getMeasuredHeight() - Math.round(this.N))) {
            this.M.setBounds(0, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
            this.b.invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
            invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void c() {
        int i;
        sbd sbdVar = ((bcd) this.a).r;
        if (sbdVar != null) {
            i = sbdVar.a.f(2).d;
        } else {
            i = 0;
        }
        float c = ((bcd) this.a).c();
        kd kdVar = this.d;
        int childCount = kdVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = kdVar.getChildAt(i2);
            if (childAt instanceof su5) {
                su5 su5Var = (su5) childAt;
                su5Var.b(i);
                su5Var.c(c);
            }
        }
    }

    public final void d() {
        boolean z;
        int i;
        WindowInsets rootWindowInsets;
        int i2;
        this.y = ((bcd) this.a).d();
        this.E = ((bcd) this.a).c();
        int i3 = 0;
        boolean z2 = true;
        if (((bcd) this.a).s != 1) {
            z = true;
        } else {
            z = false;
        }
        this.F = z;
        kd kdVar = this.d;
        if (kdVar.getVisibility() != 0) {
            z2 = false;
        }
        boolean z3 = this.F;
        if (z2 != z3) {
            if (z3) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            kdVar.setVisibility(i2);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kdVar.getLayoutParams();
        int i4 = layoutParams.height;
        int i5 = ((bcd) this.a).x;
        if (i4 != i5) {
            layoutParams.height = i5;
            requestLayout();
        }
        a(false);
        c();
        if (this.s != null) {
            if (Build.VERSION.SDK_INT >= 31 && (rootWindowInsets = getRootWindowInsets()) != null) {
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(3);
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(2);
                if (roundedCorner == null) {
                    i = 0;
                } else {
                    i = roundedCorner.getRadius();
                }
                if (roundedCorner2 != null) {
                    i3 = roundedCorner2.getRadius();
                }
            } else {
                i = 0;
            }
            this.s.u(bm.M(29.0f), bm.M(29.0f), i3, i, true);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb2.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (view == this.d) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.save();
            canvas.clipPath(this.s.m());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    public final void e() {
        this.c.setTranslationY((-this.y) - bm.M(9.0f));
        kd kdVar = this.d;
        kdVar.setTranslationY(kdVar.getMeasuredHeight() - this.E);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - bm.M(9.0f);
    }

    public float getInputBubbleHeight() {
        return this.I;
    }

    public float getInputBubbleTop() {
        return getInputBubbleBottom() - getInputBubbleHeight();
    }

    public FrameLayout getInputIslandBubbleContainer() {
        return this.c;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e();
        c();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        a(true);
        b();
        e();
        c();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qm0 qm0Var;
        boolean z;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            qm0 qm0Var2 = this.r;
            if ((qm0Var2 != null && qm0Var2.c == 255 && qm0Var2.getBounds().contains(x, y)) || ((qm0Var = this.s) != null && qm0Var.getBounds().contains(x, y))) {
                z = true;
            } else {
                z = false;
            }
            this.R = z;
        }
        if (action == 1 || action == 3) {
            this.R = false;
        }
        return this.R;
    }

    public void setBackgroundWithFadeDrawable(zm0 zm0Var) {
        this.M = zm0Var;
    }

    public void setBlurredBottomHeight(float f) {
        if (this.N != f) {
            this.N = f;
            b();
        }
    }

    public void setInputBubbleAlpha(int i) {
        this.P = i;
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.setAlpha((int) (i * this.Q));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.Q != f) {
            this.Q = f;
            qm0 qm0Var = this.r;
            if (qm0Var != null) {
                qm0Var.setAlpha((int) (this.P * f));
            }
            invalidate();
        }
    }

    public void setInputBubbleHeight(float f) {
        this.I = f;
        this.J = Math.round(f);
        a(false);
    }

    public void setInputBubbleTranslationY(float f) {
        this.O = f;
        invalidate();
    }

    public void setInputIslandBubbleDrawable(qm0 qm0Var) {
        this.r = qm0Var;
        qm0Var.r(bm.M(7.0f));
        this.r.s(bm.M(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(qm0 qm0Var) {
        this.s = qm0Var;
        qm0Var.V = true;
        qm0Var.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
        this.s.v(bm.M(32.0f));
        qm0 qm0Var2 = this.s;
        qm0Var2.T.g = 0.4f;
        qm0Var2.o();
    }

    public void setWindowInsetsProvider(ybd ybdVar) {
        this.a = ybdVar;
    }

    @Override
    public final void updateColors() {
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
        qm0 qm0Var2 = this.s;
        if (qm0Var2 != null) {
            qm0Var2.updateColors();
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
