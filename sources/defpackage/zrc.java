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
public final class zrc extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final noc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final mtc[] a;
    public final mtc[] b;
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

    public zrc(Activity activity, TLRPC.User user, noc nocVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = mb6.e(512);
        this.L = e;
        this.I = nocVar;
        if (!e) {
            return;
        }
        this.a = new mtc[]{new mtc(user, this, gl.M(32.0f)), new mtc(user, this, gl.M(28.0f)), new mtc(user, this, gl.M(35.0f)), new mtc(user, this, gl.M(28.0f)), new mtc(user, this, gl.M(26.0f))};
        this.b = new mtc[]{new mtc(user, this, gl.M(32.0f)), new mtc(user, this, gl.M(28.0f)), new mtc(user, this, gl.M(35.0f)), new mtc(user, this, gl.M(28.0f)), new mtc(user, this, gl.M(26.0f))};
        nocVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        mtc[] mtcVarArr;
        mtc[] mtcVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (mtc mtcVar : this.a) {
                tl tlVar = mtcVar.a;
                if (tlVar != null) {
                    tlVar.a();
                    ValueAnimator valueAnimator = mtcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (mtc mtcVar2 : this.b) {
                tl tlVar2 = mtcVar2.a;
                if (tlVar2 != null) {
                    tlVar2.a();
                    ValueAnimator valueAnimator2 = mtcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        mtc[] mtcVarArr;
        mtc[] mtcVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (mtc mtcVar : this.a) {
                tl tlVar = mtcVar.a;
                if (tlVar != null) {
                    ValueAnimator valueAnimator = mtcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        mtcVar.b = null;
                    }
                    tlVar.b();
                }
            }
            for (mtc mtcVar2 : this.b) {
                tl tlVar2 = mtcVar2.a;
                if (tlVar2 != null) {
                    ValueAnimator valueAnimator2 = mtcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        mtcVar2.b = null;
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
        noc nocVar = this.I;
        nocVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        mtc[] mtcVarArr = this.a;
        mtcVarArr[0].b((measuredWidth - gl.M(120.0f)) - this.d, gl.M(120.0f) - this.r);
        mtcVarArr[1].b((measuredWidth - gl.M(180.0f)) - this.e, gl.M(150.0f) - this.s);
        mtcVarArr[2].b((measuredWidth - gl.M(150.0f)) - this.f, gl.M(185.0f) - this.w);
        mtcVarArr[3].b((measuredWidth - gl.M(176.0f)) - this.h, gl.M(240.0f) - this.x);
        mtcVarArr[4].b((measuredWidth - gl.M(130.0f)) - this.n, gl.M(265.0f) - this.y);
        for (mtc mtcVar : mtcVarArr) {
            mtcVar.a(canvas);
        }
        mtc[] mtcVarArr2 = this.b;
        mtcVarArr2[0].b(gl.M(50.0f) + measuredWidth + this.d, gl.M(120.0f) - this.r);
        mtcVarArr2[1].b(gl.M(110.0f) + measuredWidth + this.e, gl.M(150.0f) - this.s);
        mtcVarArr2[2].b(gl.M(80.0f) + measuredWidth + this.f, gl.M(185.0f) - this.w);
        mtcVarArr2[3].b(gl.M(106.0f) + measuredWidth + this.h, gl.M(240.0f) - this.x);
        mtcVarArr2[4].b(gl.M(60.0f) + measuredWidth + this.n, gl.M(265.0f) - this.y);
        for (mtc mtcVar2 : mtcVarArr2) {
            mtcVar2.a(canvas);
        }
        int alpha = nocVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        nocVar.b().setAlpha(255);
        canvas.drawRect(rect, nocVar.b());
        nocVar.b().setAlpha(alpha);
        if (nocVar.e) {
            int alpha2 = ((Paint) nocVar.d.a).getAlpha();
            ((Paint) nocVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) nocVar.d.a);
            ((Paint) nocVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        mtc[] mtcVarArr;
        mtc[] mtcVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (mtc mtcVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                mtcVar.o = measuredWidth;
                mtcVar.k.invalidate();
            }
            for (mtc mtcVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                mtcVar2.o = measuredWidth2;
                mtcVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
