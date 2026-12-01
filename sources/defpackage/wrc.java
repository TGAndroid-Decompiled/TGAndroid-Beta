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
public final class wrc extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final koc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final jtc[] a;
    public final jtc[] b;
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

    public wrc(Activity activity, TLRPC.User user, koc kocVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = mb6.e(512);
        this.L = e;
        this.I = kocVar;
        if (!e) {
            return;
        }
        this.a = new jtc[]{new jtc(user, this, gl.M(32.0f)), new jtc(user, this, gl.M(28.0f)), new jtc(user, this, gl.M(35.0f)), new jtc(user, this, gl.M(28.0f)), new jtc(user, this, gl.M(26.0f))};
        this.b = new jtc[]{new jtc(user, this, gl.M(32.0f)), new jtc(user, this, gl.M(28.0f)), new jtc(user, this, gl.M(35.0f)), new jtc(user, this, gl.M(28.0f)), new jtc(user, this, gl.M(26.0f))};
        kocVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        jtc[] jtcVarArr;
        jtc[] jtcVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (jtc jtcVar : this.a) {
                tl tlVar = jtcVar.a;
                if (tlVar != null) {
                    tlVar.a();
                    ValueAnimator valueAnimator = jtcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (jtc jtcVar2 : this.b) {
                tl tlVar2 = jtcVar2.a;
                if (tlVar2 != null) {
                    tlVar2.a();
                    ValueAnimator valueAnimator2 = jtcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        jtc[] jtcVarArr;
        jtc[] jtcVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (jtc jtcVar : this.a) {
                tl tlVar = jtcVar.a;
                if (tlVar != null) {
                    ValueAnimator valueAnimator = jtcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        jtcVar.b = null;
                    }
                    tlVar.b();
                }
            }
            for (jtc jtcVar2 : this.b) {
                tl tlVar2 = jtcVar2.a;
                if (tlVar2 != null) {
                    ValueAnimator valueAnimator2 = jtcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        jtcVar2.b = null;
                    }
                    tlVar2.b();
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
        koc kocVar = this.I;
        kocVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        jtc[] jtcVarArr = this.a;
        jtcVarArr[0].b((measuredWidth - gl.M(120.0f)) - this.d, gl.M(120.0f) - this.r);
        jtcVarArr[1].b((measuredWidth - gl.M(180.0f)) - this.e, gl.M(150.0f) - this.s);
        jtcVarArr[2].b((measuredWidth - gl.M(150.0f)) - this.f, gl.M(185.0f) - this.w);
        jtcVarArr[3].b((measuredWidth - gl.M(176.0f)) - this.h, gl.M(240.0f) - this.x);
        jtcVarArr[4].b((measuredWidth - gl.M(130.0f)) - this.n, gl.M(265.0f) - this.y);
        for (jtc jtcVar : jtcVarArr) {
            jtcVar.a(canvas);
        }
        jtc[] jtcVarArr2 = this.b;
        jtcVarArr2[0].b(gl.M(50.0f) + measuredWidth + this.d, gl.M(120.0f) - this.r);
        jtcVarArr2[1].b(gl.M(110.0f) + measuredWidth + this.e, gl.M(150.0f) - this.s);
        jtcVarArr2[2].b(gl.M(80.0f) + measuredWidth + this.f, gl.M(185.0f) - this.w);
        jtcVarArr2[3].b(gl.M(106.0f) + measuredWidth + this.h, gl.M(240.0f) - this.x);
        jtcVarArr2[4].b(gl.M(60.0f) + measuredWidth + this.n, gl.M(265.0f) - this.y);
        for (jtc jtcVar2 : jtcVarArr2) {
            jtcVar2.a(canvas);
        }
        int alpha = kocVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        kocVar.b().setAlpha(255);
        canvas.drawRect(rect, kocVar.b());
        kocVar.b().setAlpha(alpha);
        if (kocVar.e) {
            int alpha2 = ((Paint) kocVar.d.a).getAlpha();
            ((Paint) kocVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) kocVar.d.a);
            ((Paint) kocVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        jtc[] jtcVarArr;
        jtc[] jtcVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (jtc jtcVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                jtcVar.o = measuredWidth;
                jtcVar.k.invalidate();
            }
            for (jtc jtcVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                jtcVar2.o = measuredWidth2;
                jtcVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
