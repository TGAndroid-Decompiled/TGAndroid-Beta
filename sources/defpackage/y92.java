package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;
public abstract class y92 extends z92 {
    public final View H0;
    public o61 I0;
    public final ImageReceiver J0;
    public final sd0 K0;
    public final qeb L0;

    public y92(wie wieVar, Context context, boolean z) {
        super(wieVar, context, z);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.J0 = imageReceiver;
        this.K0 = new sd0((wie) null);
        qeb qebVar = new qeb(null, false);
        this.L0 = qebVar;
        imageReceiver.o0(nm.u / 2);
        qebVar.a = false;
        View view = new View(context);
        this.H0 = view;
        view.setBackground(aje.d0(aje.q1(0.1f, -16777216), 7, nm.M(16.0f)));
        view.setVisibility(8);
        addView(view);
    }

    @Override
    public final void K(Canvas canvas) {
        super.K(canvas);
        o61 n0 = n0();
        if (n0 != null) {
            l0();
            canvas.save();
            canvas.translate((this.M / 2.0f) + this.C0, getPaddingTop() + this.D0);
            n0.o(canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean U() {
        o61 n0 = n0();
        if (n0 != null && n0.M != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int Y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y92.Y():int");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent, boolean z) {
        o61 n0 = n0();
        if (z && n0 != null) {
            if (n0.g((this.M / 2.0f) + this.C0, this.D0 + getPaddingTop(), motionEvent)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void c0() {
        float M;
        o61 n0 = n0();
        if (n0 != null) {
            xa7 xa7Var = n0.i;
            if (nm.S1()) {
                M = nm.S0() * 0.6f;
            } else {
                M = (nm.q.x * 0.62f) - nm.M(34.0f);
            }
            int z = h50.z(64.0f, (nm.q.y - a.getCurrentActionBarHeight()) - nm.m, (int) M);
            n0.n = z;
            int w = (int) (n0.w(xa7Var) * z);
            n0.n = w;
            n0.o = w - nm.M(106.0f);
            n0.T(xa7Var);
            n0.e.o0(n0.u());
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.H0) {
            float a = this.e.a(0.02f);
            canvas.save();
            canvas.scale(a, a, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    public l61 getBounce() {
        return this.e;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public oa7 getCurrentPosition() {
        return null;
    }

    public Paint getDimPaint() {
        if (this.q0 > 0.0f) {
            return this.r0;
        }
        return null;
    }

    @Override
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override
    public ImageReceiver getPhotoImage() {
        return this.J0;
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override
    public final boolean i0() {
        o61 n0 = n0();
        if (n0 != null && n0.S()) {
            return true;
        }
        return false;
    }

    @Override
    public final o8 k0(xa7 xa7Var, boolean z) {
        o61 o61Var = this.I0;
        if (o61Var == null) {
            o61 m0 = m0();
            this.I0 = m0;
            return m0;
        }
        return o61Var;
    }

    @Override
    public final void l0() {
        super.l0();
        o61 n0 = n0();
        if (n0 != null) {
            float f = this.C0;
            float f2 = this.D0;
            n0.k = f;
            n0.l = f2;
        }
    }

    public abstract o61 m0();

    public final o61 n0() {
        if (this.B0 != null) {
            return this.I0;
        }
        return null;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J0.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J0.J();
        this.L0.g();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        o61 n0 = n0();
        if (n0 != null) {
            l0();
            RectF rectF = n0.t;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = getPaddingTop() + this.D0;
            this.H0.layout((int) (rectF.left + f), (int) (rectF.top + paddingTop), (int) (rectF.right + f), (int) (rectF.bottom + paddingTop));
        }
    }

    @Override
    public final void u(xa7 xa7Var, boolean z, boolean z2) {
        int i;
        ImageReceiver imageReceiver = this.J0;
        imageReceiver.M(0);
        imageReceiver.e();
        super.u(xa7Var, z, z2);
        o61 n0 = n0();
        if (n0 != null) {
            i = 0;
        } else {
            i = 8;
        }
        this.H0.setVisibility(i);
        if (n0 != null) {
            if (n0.i != xa7Var) {
                n0.a0 = null;
            }
            n0.i = xa7Var;
            n0.j = n0.F(xa7Var);
            n0.f0 = false;
            n61 n61Var = n0.H;
            if (n61Var != null && z2) {
                nn.release(n61Var.i.a, n61Var.h);
                n0.H = null;
                n0.C = false;
            }
            n0.P(xa7Var, z2);
            return;
        }
        imageReceiver.y0 = true;
        imageReceiver.k1 = null;
        imageReceiver.e0(null);
    }

    @Override
    public final void v(CharSequence charSequence) {
        o61 n0 = n0();
        if (n0 != null) {
            n0.l(charSequence);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        o61 o61Var = this.I0;
        if ((o61Var != null && o61Var.U(drawable)) || super.verifyDrawable(drawable)) {
            return true;
        }
        return false;
    }
}
