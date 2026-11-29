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
public final class wpc extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final mmc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final jrc[] a;
    public final jrc[] b;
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

    public wpc(Activity activity, TLRPC.User user, mmc mmcVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = ga6.e(512);
        this.L = e;
        this.I = mmcVar;
        if (!e) {
            return;
        }
        this.a = new jrc[]{new jrc(user, this, hm.L(32.0f)), new jrc(user, this, hm.L(28.0f)), new jrc(user, this, hm.L(35.0f)), new jrc(user, this, hm.L(28.0f)), new jrc(user, this, hm.L(26.0f))};
        this.b = new jrc[]{new jrc(user, this, hm.L(32.0f)), new jrc(user, this, hm.L(28.0f)), new jrc(user, this, hm.L(35.0f)), new jrc(user, this, hm.L(28.0f)), new jrc(user, this, hm.L(26.0f))};
        mmcVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        jrc[] jrcVarArr;
        jrc[] jrcVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (jrc jrcVar : this.a) {
                um umVar = jrcVar.a;
                if (umVar != null) {
                    umVar.a();
                    ValueAnimator valueAnimator = jrcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (jrc jrcVar2 : this.b) {
                um umVar2 = jrcVar2.a;
                if (umVar2 != null) {
                    umVar2.a();
                    ValueAnimator valueAnimator2 = jrcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        jrc[] jrcVarArr;
        jrc[] jrcVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (jrc jrcVar : this.a) {
                um umVar = jrcVar.a;
                if (umVar != null) {
                    ValueAnimator valueAnimator = jrcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        jrcVar.b = null;
                    }
                    umVar.b();
                }
            }
            for (jrc jrcVar2 : this.b) {
                um umVar2 = jrcVar2.a;
                if (umVar2 != null) {
                    ValueAnimator valueAnimator2 = jrcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        jrcVar2.b = null;
                    }
                    umVar2.b();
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
        mmc mmcVar = this.I;
        mmcVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        jrc[] jrcVarArr = this.a;
        jrcVarArr[0].b((measuredWidth - hm.L(120.0f)) - this.d, hm.L(120.0f) - this.r);
        jrcVarArr[1].b((measuredWidth - hm.L(180.0f)) - this.e, hm.L(150.0f) - this.s);
        jrcVarArr[2].b((measuredWidth - hm.L(150.0f)) - this.f, hm.L(185.0f) - this.w);
        jrcVarArr[3].b((measuredWidth - hm.L(176.0f)) - this.h, hm.L(240.0f) - this.x);
        jrcVarArr[4].b((measuredWidth - hm.L(130.0f)) - this.n, hm.L(265.0f) - this.y);
        for (jrc jrcVar : jrcVarArr) {
            jrcVar.a(canvas);
        }
        jrc[] jrcVarArr2 = this.b;
        jrcVarArr2[0].b(hm.L(50.0f) + measuredWidth + this.d, hm.L(120.0f) - this.r);
        jrcVarArr2[1].b(hm.L(110.0f) + measuredWidth + this.e, hm.L(150.0f) - this.s);
        jrcVarArr2[2].b(hm.L(80.0f) + measuredWidth + this.f, hm.L(185.0f) - this.w);
        jrcVarArr2[3].b(hm.L(106.0f) + measuredWidth + this.h, hm.L(240.0f) - this.x);
        jrcVarArr2[4].b(hm.L(60.0f) + measuredWidth + this.n, hm.L(265.0f) - this.y);
        for (jrc jrcVar2 : jrcVarArr2) {
            jrcVar2.a(canvas);
        }
        int alpha = mmcVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        mmcVar.b().setAlpha(255);
        canvas.drawRect(rect, mmcVar.b());
        mmcVar.b().setAlpha(alpha);
        if (mmcVar.e) {
            int alpha2 = ((Paint) mmcVar.d.a).getAlpha();
            ((Paint) mmcVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) mmcVar.d.a);
            ((Paint) mmcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        jrc[] jrcVarArr;
        jrc[] jrcVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (jrc jrcVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                jrcVar.o = measuredWidth;
                jrcVar.k.invalidate();
            }
            for (jrc jrcVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                jrcVar2.o = measuredWidth2;
                jrcVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
