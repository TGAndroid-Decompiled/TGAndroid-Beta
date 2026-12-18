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
public class wcb extends View implements c6c {
    public vcb a;
    public final x1b b;
    public int c;
    public nx9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public wcb(Context context) {
        super(context);
        int i;
        if (hwa.o() == 2) {
            i = 200;
        } else if (hwa.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new x1b(this, (byte) 1);
        this.e = true;
        this.a = new vcb(i);
        a();
    }

    public void a() {
        vcb vcbVar = this.a;
        vcbVar.N = 100;
        vcbVar.L = true;
        vcbVar.G = true;
        vcbVar.J = true;
        vcbVar.H = true;
        vcbVar.r = (byte) 4;
        vcbVar.w = 0.98f;
        vcbVar.v = 0.98f;
        vcbVar.u = 0.98f;
        vcbVar.c();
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
        vha vhaVar = new vha(this, (byte) 17);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(vhaVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(vhaVar);
        ofFloat2.setDuration(2000L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(12.0f), new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.f.setShader(linearGradient);
        this.n = new Matrix();
    }

    public int getStarsRectWidth() {
        return cm.M(140.0f);
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        nx9 nx9Var = new nx9(this, (byte) 10);
        this.d = nx9Var;
        fk6.a(nx9Var);
        boolean e = fk6.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        nx9 nx9Var = this.d;
        if (nx9Var != null && (hashSet = fk6.n) != null) {
            hashSet.remove(nx9Var);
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
                this.n.postTranslate(0.0f, (getHeight() + 1) - cm.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, getHeight() - cm.M(12.0f), getWidth(), getHeight(), this.f);
                this.n.reset();
                this.n.postRotate(180.0f);
                this.n.postTranslate(0.0f, cm.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, 0.0f, getWidth(), cm.M(12.0f), this.f);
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
        this.a.a.set(0.0f, 0.0f, getStarsRectWidth(), cm.M(140.0f));
        this.a.a.offset((getMeasuredWidth() - this.a.a.width()) / 2.0f, (getMeasuredHeight() - this.a.a.height()) / 2.0f);
        this.a.b.set(-cm.M(15.0f), -cm.M(15.0f), cm.M(15.0f) + getMeasuredWidth(), cm.M(15.0f) + getMeasuredHeight());
        if (this.c != measuredHeight) {
            this.c = measuredHeight;
            this.a.f();
        }
    }

    public void setPaused(boolean z) {
        vcb vcbVar = this.a;
        if (z == vcbVar.g) {
            return;
        }
        vcbVar.g = z;
        if (z) {
            vcbVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            ucb ucbVar = (ucb) this.a.n.get(i);
            ucbVar.a = (System.currentTimeMillis() - this.a.Q) + ucbVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        x1b x1bVar = this.b;
        removeCallbacks(x1bVar);
        postDelayed(x1bVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
