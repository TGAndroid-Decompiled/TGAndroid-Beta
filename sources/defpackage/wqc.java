package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class wqc extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final jnc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final jsc[] a;
    public final jsc[] b;
    public ValueAnimator c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public wqc(Activity activity, TLRPC.User user, jnc jncVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = oa6.e(512);
        this.L = e;
        this.I = jncVar;
        if (!e) {
            return;
        }
        this.a = new jsc[]{new jsc(user, this, hl.M(32.0f)), new jsc(user, this, hl.M(28.0f)), new jsc(user, this, hl.M(35.0f)), new jsc(user, this, hl.M(28.0f)), new jsc(user, this, hl.M(26.0f))};
        this.b = new jsc[]{new jsc(user, this, hl.M(32.0f)), new jsc(user, this, hl.M(28.0f)), new jsc(user, this, hl.M(35.0f)), new jsc(user, this, hl.M(28.0f)), new jsc(user, this, hl.M(26.0f))};
        jncVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        jsc[] jscVarArr;
        jsc[] jscVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (jsc jscVar : this.a) {
                ul ulVar = jscVar.a;
                if (ulVar != null) {
                    ulVar.a();
                    ValueAnimator valueAnimator = jscVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (jsc jscVar2 : this.b) {
                ul ulVar2 = jscVar2.a;
                if (ulVar2 != null) {
                    ulVar2.a();
                    ValueAnimator valueAnimator2 = jscVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        jsc[] jscVarArr;
        jsc[] jscVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (jsc jscVar : this.a) {
                ul ulVar = jscVar.a;
                if (ulVar != null) {
                    ValueAnimator valueAnimator = jscVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        jscVar.b = null;
                    }
                    ulVar.b();
                }
            }
            for (jsc jscVar2 : this.b) {
                ul ulVar2 = jscVar2.a;
                if (ulVar2 != null) {
                    ValueAnimator valueAnimator2 = jscVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        jscVar2.b = null;
                    }
                    ulVar2.b();
                }
            }
            ValueAnimator valueAnimator3 = this.c;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (!this.L || this.H) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        Rect rect = this.K;
        rect.set(0, 0, width, height);
        float x = getX();
        float y = getY();
        jnc jncVar = this.I;
        jncVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        jsc[] jscVarArr = this.a;
        jscVarArr[0].b((measuredWidth - hl.M(120.0f)) - this.d, hl.M(120.0f) - this.r);
        jscVarArr[1].b((measuredWidth - hl.M(180.0f)) - this.e, hl.M(150.0f) - this.s);
        jscVarArr[2].b((measuredWidth - hl.M(150.0f)) - this.f, hl.M(185.0f) - this.w);
        jscVarArr[3].b((measuredWidth - hl.M(176.0f)) - this.h, hl.M(240.0f) - this.x);
        jscVarArr[4].b((measuredWidth - hl.M(130.0f)) - this.n, hl.M(265.0f) - this.y);
        for (jsc jscVar : jscVarArr) {
            jscVar.a(canvas);
        }
        jsc[] jscVarArr2 = this.b;
        jscVarArr2[0].b(hl.M(50.0f) + measuredWidth + this.d, hl.M(120.0f) - this.r);
        jscVarArr2[1].b(hl.M(110.0f) + measuredWidth + this.e, hl.M(150.0f) - this.s);
        jscVarArr2[2].b(hl.M(80.0f) + measuredWidth + this.f, hl.M(185.0f) - this.w);
        jscVarArr2[3].b(hl.M(106.0f) + measuredWidth + this.h, hl.M(240.0f) - this.x);
        jscVarArr2[4].b(hl.M(60.0f) + measuredWidth + this.n, hl.M(265.0f) - this.y);
        for (jsc jscVar2 : jscVarArr2) {
            jscVar2.a(canvas);
        }
        int alpha = jncVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        jncVar.b().setAlpha(255);
        canvas.drawRect(rect, jncVar.b());
        jncVar.b().setAlpha(alpha);
        if (jncVar.e) {
            int alpha2 = ((Paint) jncVar.d.a).getAlpha();
            ((Paint) jncVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) jncVar.d.a);
            ((Paint) jncVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        jsc[] jscVarArr;
        jsc[] jscVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (jsc jscVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                jscVar.o = measuredWidth;
                jscVar.k.invalidate();
            }
            for (jsc jscVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                jscVar2.o = measuredWidth2;
                jscVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
