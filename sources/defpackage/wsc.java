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
public final class wsc extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final mpc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final juc[] a;
    public final juc[] b;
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

    public wsc(Activity activity, TLRPC.User user, mpc mpcVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = hc6.e(512);
        this.L = e;
        this.I = mpcVar;
        if (!e) {
            return;
        }
        this.a = new juc[]{new juc(user, this, pl.M(32.0f)), new juc(user, this, pl.M(28.0f)), new juc(user, this, pl.M(35.0f)), new juc(user, this, pl.M(28.0f)), new juc(user, this, pl.M(26.0f))};
        this.b = new juc[]{new juc(user, this, pl.M(32.0f)), new juc(user, this, pl.M(28.0f)), new juc(user, this, pl.M(35.0f)), new juc(user, this, pl.M(28.0f)), new juc(user, this, pl.M(26.0f))};
        mpcVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        juc[] jucVarArr;
        juc[] jucVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (juc jucVar : this.a) {
                cm cmVar = jucVar.a;
                if (cmVar != null) {
                    cmVar.a();
                    ValueAnimator valueAnimator = jucVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (juc jucVar2 : this.b) {
                cm cmVar2 = jucVar2.a;
                if (cmVar2 != null) {
                    cmVar2.a();
                    ValueAnimator valueAnimator2 = jucVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        juc[] jucVarArr;
        juc[] jucVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (juc jucVar : this.a) {
                cm cmVar = jucVar.a;
                if (cmVar != null) {
                    ValueAnimator valueAnimator = jucVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        jucVar.b = null;
                    }
                    cmVar.b();
                }
            }
            for (juc jucVar2 : this.b) {
                cm cmVar2 = jucVar2.a;
                if (cmVar2 != null) {
                    ValueAnimator valueAnimator2 = jucVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        jucVar2.b = null;
                    }
                    cmVar2.b();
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
        mpc mpcVar = this.I;
        mpcVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        juc[] jucVarArr = this.a;
        jucVarArr[0].b((measuredWidth - pl.M(120.0f)) - this.d, pl.M(120.0f) - this.r);
        jucVarArr[1].b((measuredWidth - pl.M(180.0f)) - this.e, pl.M(150.0f) - this.s);
        jucVarArr[2].b((measuredWidth - pl.M(150.0f)) - this.f, pl.M(185.0f) - this.w);
        jucVarArr[3].b((measuredWidth - pl.M(176.0f)) - this.h, pl.M(240.0f) - this.x);
        jucVarArr[4].b((measuredWidth - pl.M(130.0f)) - this.n, pl.M(265.0f) - this.y);
        for (juc jucVar : jucVarArr) {
            jucVar.a(canvas);
        }
        juc[] jucVarArr2 = this.b;
        jucVarArr2[0].b(pl.M(50.0f) + measuredWidth + this.d, pl.M(120.0f) - this.r);
        jucVarArr2[1].b(pl.M(110.0f) + measuredWidth + this.e, pl.M(150.0f) - this.s);
        jucVarArr2[2].b(pl.M(80.0f) + measuredWidth + this.f, pl.M(185.0f) - this.w);
        jucVarArr2[3].b(pl.M(106.0f) + measuredWidth + this.h, pl.M(240.0f) - this.x);
        jucVarArr2[4].b(pl.M(60.0f) + measuredWidth + this.n, pl.M(265.0f) - this.y);
        for (juc jucVar2 : jucVarArr2) {
            jucVar2.a(canvas);
        }
        int alpha = mpcVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        mpcVar.b().setAlpha(255);
        canvas.drawRect(rect, mpcVar.b());
        mpcVar.b().setAlpha(alpha);
        if (mpcVar.e) {
            int alpha2 = ((Paint) mpcVar.d.a).getAlpha();
            ((Paint) mpcVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) mpcVar.d.a);
            ((Paint) mpcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        juc[] jucVarArr;
        juc[] jucVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (juc jucVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                jucVar.o = measuredWidth;
                jucVar.k.invalidate();
            }
            for (juc jucVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                jucVar2.o = measuredWidth2;
                jucVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
