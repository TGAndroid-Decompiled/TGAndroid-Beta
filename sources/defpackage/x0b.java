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
public class x0b extends View implements ptb {
    public w0b a;
    public final ppa b;
    public int c;
    public bn9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public x0b(Context context) {
        super(context);
        int i;
        if (mka.o() == 2) {
            i = 200;
        } else if (mka.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new ppa(this, (byte) 3);
        this.e = true;
        this.a = new w0b(i);
        a();
    }

    public void a() {
        w0b w0bVar = this.a;
        w0bVar.N = 100;
        w0bVar.L = true;
        w0bVar.G = true;
        w0bVar.J = true;
        w0bVar.H = true;
        w0bVar.r = (byte) 4;
        w0bVar.w = 0.98f;
        w0bVar.v = 0.98f;
        w0bVar.u = 0.98f;
        w0bVar.c();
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
        dja djaVar = new dja(this, (byte) 9);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(djaVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(djaVar);
        ofFloat2.setDuration(2000L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(12.0f), new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.f.setShader(linearGradient);
        this.n = new Matrix();
    }

    public int getStarsRectWidth() {
        return ol.M(140.0f);
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        bn9 bn9Var = new bn9(this, (byte) 9);
        this.d = bn9Var;
        gc6.a(bn9Var);
        boolean e = gc6.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        bn9 bn9Var = this.d;
        if (bn9Var != null && (hashSet = gc6.n) != null) {
            hashSet.remove(bn9Var);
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
                this.n.postTranslate(0.0f, (getHeight() + 1) - ol.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, getHeight() - ol.M(12.0f), getWidth(), getHeight(), this.f);
                this.n.reset();
                this.n.postRotate(180.0f);
                this.n.postTranslate(0.0f, ol.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, 0.0f, getWidth(), ol.M(12.0f), this.f);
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
        this.a.a.set(0.0f, 0.0f, getStarsRectWidth(), ol.M(140.0f));
        this.a.a.offset((getMeasuredWidth() - this.a.a.width()) / 2.0f, (getMeasuredHeight() - this.a.a.height()) / 2.0f);
        this.a.b.set(-ol.M(15.0f), -ol.M(15.0f), ol.M(15.0f) + getMeasuredWidth(), ol.M(15.0f) + getMeasuredHeight());
        if (this.c != measuredHeight) {
            this.c = measuredHeight;
            this.a.f();
        }
    }

    public void setPaused(boolean z) {
        w0b w0bVar = this.a;
        if (z == w0bVar.g) {
            return;
        }
        w0bVar.g = z;
        if (z) {
            w0bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            v0b v0bVar = (v0b) this.a.n.get(i);
            v0bVar.a = (System.currentTimeMillis() - this.a.Q) + v0bVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        ppa ppaVar = this.b;
        removeCallbacks(ppaVar);
        postDelayed(ppaVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
