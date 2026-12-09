package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
public final class zb9 extends r64 {
    public boolean A0;
    public float B0;
    public cva s0;
    public nib t0;
    public nib u0;
    public wb9 v0;
    public wb9 w0;
    public bd9 x0;
    public gn y0;
    public gn z0;

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        cva cvaVar = this.s0;
        int padding = getPadding();
        float e = this.z0.e(false, 1.0f);
        if (e == 1.0f) {
            this.u0 = null;
        }
        canvas.save();
        float f = this.B0;
        canvas.scale(f, f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        nib nibVar = this.u0;
        if (nibVar != null) {
            nibVar.e = (int) ((1.0f - e) * 255.0f);
            nibVar.setBounds(padding, padding, ((int) cvaVar.a) - padding, ((int) cvaVar.b) - padding);
            this.u0.draw(canvas);
        }
        nib nibVar2 = this.t0;
        nibVar2.e = (int) (e * 255.0f);
        nibVar2.setBounds(padding, padding, ((int) cvaVar.a) - padding, ((int) cvaVar.b) - padding);
        this.t0.draw(canvas);
        Rect rect = bm.Q;
        float width = (this.t0.getBounds().width() * 0.61f) / 2.0f;
        rect.set((int) (this.t0.getBounds().centerX() - width), (int) (this.t0.getBounds().centerY() - width), (int) (this.t0.getBounds().centerX() + width), (int) (this.t0.getBounds().centerY() + width));
        float e2 = this.y0.e(false, 1.0f);
        this.v0.c(rect);
        this.w0.c(rect);
        wb9 wb9Var = this.v0;
        if (this.t0.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        wb9Var.d(i);
        if (e2 == 1.0f) {
            this.v0.a(canvas);
        } else {
            canvas.save();
            float f2 = 1.0f - e2;
            canvas.scale(f2, f2, rect.centerX(), rect.top);
            wb9 wb9Var2 = this.w0;
            wb9Var2.h = f2;
            wb9Var2.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e2, e2, rect.centerX(), rect.bottom);
            wb9 wb9Var3 = this.v0;
            wb9Var3.h = e2;
            wb9Var3.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public bd9 getCurrentReaction() {
        return this.x0;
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
        return (int) ((this.s0.b - bm.M(84.0f)) / 2.0f);
    }

    @Override
    public ee9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new ee9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override
    public final void k() {
        cva cvaVar = this.s0;
        setX(getPositionX() - (cvaVar.a / 2.0f));
        setY(getPositionY() - (cvaVar.b / 2.0f));
        m();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.v0.b(true);
        this.w0.b(true);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.v0.b(false);
        this.w0.b(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cva cvaVar = this.s0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) cvaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) cvaVar.b, 1073741824));
    }

    public final void q(boolean z) {
        nib nibVar = this.t0;
        if (!z) {
            nibVar.a();
        } else {
            this.u0 = nibVar;
            nib nibVar2 = new nib(this);
            this.t0 = nibVar2;
            if (this.u0.a != 1) {
                nibVar2.a();
            }
            this.t0.b(this.A0, false);
            this.t0.c(getScaleX());
            this.z0.e(true, 0.0f);
        }
        invalidate();
    }

    public final void r(boolean z) {
        boolean z2 = !this.A0;
        this.A0 = z2;
        if (!z) {
            this.t0.b(z2, z);
            return;
        }
        boolean[] zArr = {false};
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new fl(this, zArr, (byte) 26));
        ofFloat.addListener(new qj8(this, zArr, (byte) 6));
        ofFloat.setInterpolator(t63.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(bd9 bd9Var, boolean z) {
        if (Objects.equals(this.x0, bd9Var)) {
            return;
        }
        if (!z) {
            this.x0 = bd9Var;
            this.v0.e(bd9Var);
            invalidate();
            return;
        }
        this.x0 = bd9Var;
        this.w0.e(bd9Var);
        wb9 wb9Var = this.v0;
        this.v0 = this.w0;
        this.w0 = wb9Var;
        this.y0.e(true, 0.0f);
        invalidate();
    }

    @Override
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            super.setScaleX(f);
            this.t0.c(f);
            invalidate();
        }
    }
}
