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
public class zya extends View implements qrb {
    public yya a;
    public final mqa b;
    public int c;
    public hl9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public zya(Context context) {
        super(context);
        int i;
        if (qia.o() == 2) {
            i = 200;
        } else if (qia.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new mqa(this, (byte) 1);
        this.e = true;
        this.a = new yya(i);
        a();
    }

    public void a() {
        yya yyaVar = this.a;
        yyaVar.N = 100;
        yyaVar.L = true;
        yyaVar.G = true;
        yyaVar.J = true;
        yyaVar.H = true;
        yyaVar.r = (byte) 4;
        yyaVar.w = 0.98f;
        yyaVar.v = 0.98f;
        yyaVar.u = 0.98f;
        yyaVar.c();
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
        opa opaVar = new opa(this, (byte) 5);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(opaVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(opaVar);
        ofFloat2.setDuration(2000L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, hl.M(12.0f), new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.f.setShader(linearGradient);
        this.n = new Matrix();
    }

    public int getStarsRectWidth() {
        return hl.M(140.0f);
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        hl9 hl9Var = new hl9(this, (byte) 9);
        this.d = hl9Var;
        oa6.a(hl9Var);
        boolean e = oa6.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        hl9 hl9Var = this.d;
        if (hl9Var != null && (hashSet = oa6.n) != null) {
            hashSet.remove(hl9Var);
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
                this.n.postTranslate(0.0f, (getHeight() + 1) - hl.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, getHeight() - hl.M(12.0f), getWidth(), getHeight(), this.f);
                this.n.reset();
                this.n.postRotate(180.0f);
                this.n.postTranslate(0.0f, hl.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, 0.0f, getWidth(), hl.M(12.0f), this.f);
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
        this.a.a.set(0.0f, 0.0f, getStarsRectWidth(), hl.M(140.0f));
        this.a.a.offset((getMeasuredWidth() - this.a.a.width()) / 2.0f, (getMeasuredHeight() - this.a.a.height()) / 2.0f);
        this.a.b.set(-hl.M(15.0f), -hl.M(15.0f), hl.M(15.0f) + getMeasuredWidth(), hl.M(15.0f) + getMeasuredHeight());
        if (this.c != measuredHeight) {
            this.c = measuredHeight;
            this.a.f();
        }
    }

    public void setPaused(boolean z) {
        yya yyaVar = this.a;
        if (z == yyaVar.g) {
            return;
        }
        yyaVar.g = z;
        if (z) {
            yyaVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            xya xyaVar = (xya) this.a.n.get(i);
            xyaVar.a = (System.currentTimeMillis() - this.a.Q) + xyaVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        mqa mqaVar = this.b;
        removeCallbacks(mqaVar);
        postDelayed(mqaVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
