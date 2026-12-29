package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
public final class zd9 extends o74 {
    public af9 A0;
    public sn B0;
    public sn C0;
    public boolean D0;
    public float E0;
    public owa v0;
    public zjb w0;
    public zjb x0;
    public wd9 y0;
    public wd9 z0;

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        owa owaVar = this.v0;
        int padding = getPadding();
        float f = this.C0.f(false, 1.0f);
        if (f == 1.0f) {
            this.x0 = null;
        }
        canvas.save();
        float f2 = this.E0;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        zjb zjbVar = this.x0;
        if (zjbVar != null) {
            zjbVar.e = (int) ((1.0f - f) * 255.0f);
            zjbVar.setBounds(padding, padding, ((int) owaVar.a) - padding, ((int) owaVar.b) - padding);
            this.x0.draw(canvas);
        }
        zjb zjbVar2 = this.w0;
        zjbVar2.e = (int) (f * 255.0f);
        zjbVar2.setBounds(padding, padding, ((int) owaVar.a) - padding, ((int) owaVar.b) - padding);
        this.w0.draw(canvas);
        Rect rect = nm.Q;
        float width = (this.w0.getBounds().width() * 0.61f) / 2.0f;
        rect.set((int) (this.w0.getBounds().centerX() - width), (int) (this.w0.getBounds().centerY() - width), (int) (this.w0.getBounds().centerX() + width), (int) (this.w0.getBounds().centerY() + width));
        float f3 = this.B0.f(false, 1.0f);
        this.y0.c(rect);
        this.z0.c(rect);
        wd9 wd9Var = this.y0;
        if (this.w0.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        wd9Var.d(i);
        if (f3 == 1.0f) {
            this.y0.a(canvas);
        } else {
            canvas.save();
            float f4 = 1.0f - f3;
            canvas.scale(f4, f4, rect.centerX(), rect.top);
            wd9 wd9Var2 = this.z0;
            wd9Var2.h = f4;
            wd9Var2.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f3, f3, rect.centerX(), rect.bottom);
            wd9 wd9Var3 = this.y0;
            wd9Var3.h = f3;
            wd9Var3.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public af9 getCurrentReaction() {
        return this.A0;
    }

    @Override
    public float getMaxScale() {
        return 1.8f;
    }

    @Override
    public float getMinScale() {
        return 0.5f;
    }

    public int getPadding() {
        return (int) ((this.v0.b - nm.M(84.0f)) / 2.0f);
    }

    @Override
    public ag9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new ag9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override
    public final void k() {
        owa owaVar = this.v0;
        setX(getPositionX() - (owaVar.a / 2.0f));
        setY(getPositionY() - (owaVar.b / 2.0f));
        m();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y0.b(true);
        this.z0.b(true);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y0.b(false);
        this.z0.b(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        owa owaVar = this.v0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) owaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) owaVar.b, 1073741824));
    }

    public final void q(boolean z) {
        zjb zjbVar = this.w0;
        if (!z) {
            zjbVar.a();
        } else {
            this.x0 = zjbVar;
            zjb zjbVar2 = new zjb(this);
            this.w0 = zjbVar2;
            if (this.x0.a != 1) {
                zjbVar2.a();
            }
            this.w0.b(this.D0, false);
            this.w0.c(getScaleX());
            this.C0.f(true, 0.0f);
        }
        invalidate();
    }

    public final void r(boolean z) {
        boolean z2 = !this.D0;
        this.D0 = z2;
        if (!z) {
            this.w0.b(z2, z);
            return;
        }
        boolean[] zArr = {false};
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new rl(this, zArr, (byte) 26));
        ofFloat.addListener(new wa8(this, zArr, (byte) 7));
        ofFloat.setInterpolator(i63.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(af9 af9Var, boolean z) {
        if (Objects.equals(this.A0, af9Var)) {
            return;
        }
        if (!z) {
            this.A0 = af9Var;
            this.y0.e(af9Var);
            invalidate();
            return;
        }
        this.A0 = af9Var;
        this.z0.e(af9Var);
        wd9 wd9Var = this.y0;
        this.y0 = this.z0;
        this.z0 = wd9Var;
        this.B0.f(true, 0.0f);
        invalidate();
    }

    @Override
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            super.setScaleX(f);
            this.w0.c(f);
            invalidate();
        }
    }
}
