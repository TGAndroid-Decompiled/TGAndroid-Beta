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
public class z4b extends View implements vxb {
    public y4b a;
    public final aua b;
    public int c;
    public hp9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public z4b(Context context) {
        super(context);
        int i;
        if (goa.o() == 2) {
            i = 200;
        } else if (goa.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new aua(this, (byte) 1);
        this.e = true;
        this.a = new y4b(i);
        a();
    }

    public void a() {
        y4b y4bVar = this.a;
        y4bVar.N = 100;
        y4bVar.L = true;
        y4bVar.G = true;
        y4bVar.J = true;
        y4bVar.H = true;
        y4bVar.r = (byte) 4;
        y4bVar.w = 0.98f;
        y4bVar.v = 0.98f;
        y4bVar.u = 0.98f;
        y4bVar.c();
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
        daa daaVar = new daa(this, (byte) 16);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(daaVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(daaVar);
        ofFloat2.setDuration(2000L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(12.0f), new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.f.setShader(linearGradient);
        this.n = new Matrix();
    }

    public int getStarsRectWidth() {
        return bm.M(140.0f);
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        hp9 hp9Var = new hp9(this, (byte) 11);
        this.d = hp9Var;
        ye6.a(hp9Var);
        boolean e = ye6.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        hp9 hp9Var = this.d;
        if (hp9Var != null && (hashSet = ye6.n) != null) {
            hashSet.remove(hp9Var);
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
                this.n.postTranslate(0.0f, (getHeight() + 1) - bm.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, getHeight() - bm.M(12.0f), getWidth(), getHeight(), this.f);
                this.n.reset();
                this.n.postRotate(180.0f);
                this.n.postTranslate(0.0f, bm.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, 0.0f, getWidth(), bm.M(12.0f), this.f);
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
        this.a.a.set(0.0f, 0.0f, getStarsRectWidth(), bm.M(140.0f));
        this.a.a.offset((getMeasuredWidth() - this.a.a.width()) / 2.0f, (getMeasuredHeight() - this.a.a.height()) / 2.0f);
        this.a.b.set(-bm.M(15.0f), -bm.M(15.0f), bm.M(15.0f) + getMeasuredWidth(), bm.M(15.0f) + getMeasuredHeight());
        if (this.c != measuredHeight) {
            this.c = measuredHeight;
            this.a.f();
        }
    }

    public void setPaused(boolean z) {
        y4b y4bVar = this.a;
        if (z == y4bVar.g) {
            return;
        }
        y4bVar.g = z;
        if (z) {
            y4bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            x4b x4bVar = (x4b) this.a.n.get(i);
            x4bVar.a = (System.currentTimeMillis() - this.a.Q) + x4bVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        aua auaVar = this.b;
        removeCallbacks(auaVar);
        postDelayed(auaVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
