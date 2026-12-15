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
public final class vwc extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final ktc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final jyc[] a;
    public final jyc[] b;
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

    public vwc(Activity activity, TLRPC.User user, ktc ktcVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = we6.e(512);
        this.L = e;
        this.I = ktcVar;
        if (!e) {
            return;
        }
        this.a = new jyc[]{new jyc(user, this, bm.M(32.0f)), new jyc(user, this, bm.M(28.0f)), new jyc(user, this, bm.M(35.0f)), new jyc(user, this, bm.M(28.0f)), new jyc(user, this, bm.M(26.0f))};
        this.b = new jyc[]{new jyc(user, this, bm.M(32.0f)), new jyc(user, this, bm.M(28.0f)), new jyc(user, this, bm.M(35.0f)), new jyc(user, this, bm.M(28.0f)), new jyc(user, this, bm.M(26.0f))};
        ktcVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        jyc[] jycVarArr;
        jyc[] jycVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (jyc jycVar : this.a) {
                om omVar = jycVar.a;
                if (omVar != null) {
                    omVar.a();
                    ValueAnimator valueAnimator = jycVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (jyc jycVar2 : this.b) {
                om omVar2 = jycVar2.a;
                if (omVar2 != null) {
                    omVar2.a();
                    ValueAnimator valueAnimator2 = jycVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        jyc[] jycVarArr;
        jyc[] jycVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (jyc jycVar : this.a) {
                om omVar = jycVar.a;
                if (omVar != null) {
                    ValueAnimator valueAnimator = jycVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        jycVar.b = null;
                    }
                    omVar.b();
                }
            }
            for (jyc jycVar2 : this.b) {
                om omVar2 = jycVar2.a;
                if (omVar2 != null) {
                    ValueAnimator valueAnimator2 = jycVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        jycVar2.b = null;
                    }
                    omVar2.b();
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
        ktc ktcVar = this.I;
        ktcVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        jyc[] jycVarArr = this.a;
        jycVarArr[0].b((measuredWidth - bm.M(120.0f)) - this.d, bm.M(120.0f) - this.r);
        jycVarArr[1].b((measuredWidth - bm.M(180.0f)) - this.e, bm.M(150.0f) - this.s);
        jycVarArr[2].b((measuredWidth - bm.M(150.0f)) - this.f, bm.M(185.0f) - this.w);
        jycVarArr[3].b((measuredWidth - bm.M(176.0f)) - this.h, bm.M(240.0f) - this.x);
        jycVarArr[4].b((measuredWidth - bm.M(130.0f)) - this.n, bm.M(265.0f) - this.y);
        for (jyc jycVar : jycVarArr) {
            jycVar.a(canvas);
        }
        jyc[] jycVarArr2 = this.b;
        jycVarArr2[0].b(bm.M(50.0f) + measuredWidth + this.d, bm.M(120.0f) - this.r);
        jycVarArr2[1].b(bm.M(110.0f) + measuredWidth + this.e, bm.M(150.0f) - this.s);
        jycVarArr2[2].b(bm.M(80.0f) + measuredWidth + this.f, bm.M(185.0f) - this.w);
        jycVarArr2[3].b(bm.M(106.0f) + measuredWidth + this.h, bm.M(240.0f) - this.x);
        jycVarArr2[4].b(bm.M(60.0f) + measuredWidth + this.n, bm.M(265.0f) - this.y);
        for (jyc jycVar2 : jycVarArr2) {
            jycVar2.a(canvas);
        }
        int alpha = ktcVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        ktcVar.b().setAlpha(255);
        canvas.drawRect(rect, ktcVar.b());
        ktcVar.b().setAlpha(alpha);
        if (ktcVar.e) {
            int alpha2 = ((Paint) ktcVar.d.a).getAlpha();
            ((Paint) ktcVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) ktcVar.d.a);
            ((Paint) ktcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        jyc[] jycVarArr;
        jyc[] jycVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (jyc jycVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                jycVar.o = measuredWidth;
                jycVar.k.invalidate();
            }
            for (jyc jycVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                jycVar2.o = measuredWidth2;
                jycVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
