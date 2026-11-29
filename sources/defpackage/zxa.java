package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.View;
import java.util.HashSet;
public class zxa extends View implements tqb {
    public yxa a;
    public final mpa b;
    public int c;
    public kk9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public zxa(Context context) {
        super(context);
        int i;
        if (rha.o() == 2) {
            i = 200;
        } else if (rha.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new mpa(this, (byte) 1);
        this.e = true;
        this.a = new yxa(i);
        a();
    }

    public void a() {
        yxa yxaVar = this.a;
        yxaVar.N = 100;
        yxaVar.L = true;
        yxaVar.G = true;
        yxaVar.J = true;
        yxaVar.H = true;
        yxaVar.r = (byte) 4;
        yxaVar.w = 0.98f;
        yxaVar.v = 0.98f;
        yxaVar.u = 0.98f;
        yxaVar.c();
    }

    public final void b(float f) {
        float f2;
        if (f < 60.0f) {
            f2 = 5.0f;
        } else if (f < 180.0f) {
            f2 = 9.0f;
        } else {
            f2 = 15.0f;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        pia piaVar = new pia(this, (byte) 7);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(piaVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(piaVar);
        ofFloat2.setDuration(2000L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(12.0f), new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.f.setShader(linearGradient);
        this.n = new Matrix();
    }

    public int getStarsRectWidth() {
        return hm.L(140.0f);
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        kk9 kk9Var = new kk9(this, (byte) 9);
        this.d = kk9Var;
        ga6.a(kk9Var);
        boolean e = ga6.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        kk9 kk9Var = this.d;
        if (kk9Var != null && (hashSet = ga6.n) != null) {
            hashSet.remove(kk9Var);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        if (this.e) {
            if (this.f != null) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            this.a.d(canvas2);
            if (this.f != null) {
                canvas2.save();
                this.n.reset();
                this.n.postTranslate(0.0f, (getHeight() + 1) - hm.L(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, getHeight() - hm.L(12.0f), getWidth(), getHeight(), this.f);
                this.n.reset();
                this.n.postRotate(180.0f);
                this.n.postTranslate(0.0f, hm.L(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, 0.0f, getWidth(), hm.L(12.0f), this.f);
                canvas2.restore();
                canvas2.restore();
            }
            if (!this.a.g) {
                invalidate();
            }
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        this.a.a.set(0.0f, 0.0f, getStarsRectWidth(), hm.L(140.0f));
        this.a.a.offset((getMeasuredWidth() - this.a.a.width()) / 2.0f, (getMeasuredHeight() - this.a.a.height()) / 2.0f);
        this.a.b.set(-hm.L(15.0f), -hm.L(15.0f), hm.L(15.0f) + getMeasuredWidth(), hm.L(15.0f) + getMeasuredHeight());
        if (this.c != measuredHeight) {
            this.c = measuredHeight;
            this.a.f();
        }
    }

    public void setPaused(boolean z) {
        yxa yxaVar = this.a;
        if (z == yxaVar.g) {
            return;
        }
        yxaVar.g = z;
        if (z) {
            yxaVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            xxa xxaVar = (xxa) this.a.n.get(i);
            xxaVar.a = (System.currentTimeMillis() - this.a.Q) + xxaVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        mpa mpaVar = this.b;
        removeCallbacks(mpaVar);
        postDelayed(mpaVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
