package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public abstract class wc0 extends FrameLayout {
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public sc0 O;
    public final xc0 P;
    public long a;
    public TLRPC.Document b;
    public final vc0 c;
    public final j75 d;
    public final j75 e;
    public float f;
    public sc0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final gn s;
    public boolean w;
    public float x;
    public float y;

    public wc0(xc0 xc0Var, Activity activity) {
        super(activity);
        this.P = xc0Var;
        this.d = new j75();
        this.e = new j75();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new gn(200L, this, f73.g);
        this.x = -1.0f;
        this.I = Float.NaN;
        vc0 vc0Var = new vc0((byte) 0, activity, this);
        this.c = vc0Var;
        vc0Var.getImageReceiver().N(1);
        vc0Var.getImageReceiver().S0 = true;
        setClipChildren(false);
        addView(vc0Var, h3f.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float U1 = bm.U1(f3, 0.0f, f5);
        RectF rectF = bm.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, U1, U1, paint);
    }

    public final void b(sc0 sc0Var, boolean z) {
        sc0 sc0Var2 = this.h;
        if (sc0Var2 != null) {
            this.e.d(sc0Var2.c, sc0Var2.d, sc0Var2.e, sc0Var2.f);
            this.f = 0.0f;
            this.P.n = true;
        }
        this.h = sc0Var;
        this.n = z;
        rv7.e().k(rv7.w4, new Object[0]);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        float f;
        int i;
        wc0 wc0Var;
        Canvas canvas2;
        int M2;
        this.E = getMeasuredWidth() / 2.0f;
        this.F = getMeasuredHeight() / 2.0f;
        xc0 xc0Var = this.P;
        if (xc0Var.T) {
            M = getMeasuredWidth() * 0.3f;
        } else {
            M = bm.M(50.0f);
        }
        float f2 = M;
        if (this.w) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        gn gnVar = this.s;
        gnVar.e(false, f);
        float f3 = this.x;
        if (f3 >= 0.0f) {
            gnVar.e(true, f3);
        }
        float U1 = bm.U1(f2, getMeasuredWidth() / 2.0f, gnVar.c);
        this.y = U1;
        this.y = bm.U1(U1, bm.M(21.0f), xc0Var.N);
        this.E = bm.U1(this.E, (getMeasuredWidth() - bm.M(12.0f)) - bm.M(21.0f), xc0Var.N);
        canvas.save();
        canvas.clipRect(0.0f, (-i) / 2.0f, getMeasuredWidth(), (((xc0Var.d - xc0Var.c) / 2.0f) * xc0Var.F) + getMeasuredHeight());
        sc0 sc0Var = this.h;
        if (sc0Var != null) {
            int i2 = sc0Var.c;
            int i3 = sc0Var.d;
            int i4 = sc0Var.e;
            int i5 = sc0Var.f;
            j75 j75Var = this.d;
            j75Var.d(i2, i3, i4, i5);
            Paint paint = j75Var.c;
            float f4 = this.E;
            float f5 = this.y;
            float f6 = this.F;
            j75Var.b(f4 - f5, f6 - f5, f4 + f5, f6 + f5);
            if (this.f != 1.0f) {
                float f7 = this.E;
                float f8 = this.y;
                float f9 = f7 - f8;
                float f10 = this.F;
                float f11 = f10 - f8;
                float f12 = f7 + f8;
                float f13 = f10 + f8;
                j75 j75Var2 = this.e;
                j75Var2.b(f9, f11, f12, f13);
                Paint paint2 = j75Var2.c;
                paint2.setAlpha(255);
                wc0Var = this;
                wc0Var.a(canvas, this.E, this.F, f2, this.y, paint2);
                paint.setAlpha((int) (wc0Var.f * 255.0f));
                wc0Var.a(canvas, wc0Var.E, wc0Var.F, f2, wc0Var.y, paint);
                float f14 = wc0Var.f + 0.064f;
                wc0Var.f = f14;
                if (f14 > 1.0f) {
                    wc0Var.f = 1.0f;
                }
                wc0Var.invalidate();
                canvas2 = canvas;
            } else {
                wc0Var = this;
                paint.setAlpha(255);
                canvas2 = canvas;
                wc0Var.a(canvas2, wc0Var.E, wc0Var.F, f2, wc0Var.y, paint);
            }
        } else {
            wc0Var = this;
            canvas2 = canvas;
        }
        if (xc0Var.T) {
            M2 = (int) (f2 * 2.0f * 0.7f);
        } else {
            M2 = bm.M(70.0f);
        }
        float U12 = bm.U1(bm.X1(gnVar.c, M2, (int) (wc0Var.getMeasuredWidth() * 0.7f)), (int) (bm.M(42.0f) * 0.7f), xc0Var.N) / 2.0f;
        vc0 vc0Var = wc0Var.c;
        qm qmVar = vc0Var.e;
        if (qmVar != null) {
            hm hmVar = qmVar.k;
            if (hmVar != null) {
                hmVar.q0((int) (2.0f * U12 * 0.13f));
            }
            qm qmVar2 = vc0Var.e;
            float f15 = wc0Var.E;
            float f16 = wc0Var.F;
            qmVar2.setBounds((int) (f15 - U12), (int) (f16 - U12), (int) (f15 + U12), (int) (f16 + U12));
            vc0Var.e.setColorFilter(wc0Var.r);
            vc0Var.e.draw(canvas2);
            return;
        }
        ImageReceiver imageReceiver = vc0Var.a;
        float f17 = wc0Var.E - U12;
        float f18 = wc0Var.F - U12;
        float f19 = U12 * 2.0f;
        imageReceiver.i0(f17, f18, f19, f19);
        vc0Var.a.q0((int) (f19 * 0.13f));
        vc0Var.a.h(canvas2, null);
    }

    public long getDuration() {
        vc0 vc0Var = this.c;
        ImageReceiver imageReceiver = vc0Var.getImageReceiver();
        qm qmVar = vc0Var.e;
        if (qmVar != null) {
            imageReceiver = qmVar.k;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            return imageReceiver.y().n();
        }
        return 5000L;
    }

    public ImageReceiver getImageReceiver() {
        vc0 vc0Var = this.c;
        ImageReceiver imageReceiver = vc0Var.getImageReceiver();
        qm qmVar = vc0Var.e;
        if (qmVar != null) {
            hm hmVar = qmVar.k;
            qmVar.setColorFilter(this.r);
            return hmVar;
        }
        return imageReceiver;
    }

    @Override
    public void invalidate() {
        super.invalidate();
        this.P.fragmentView.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.P.T) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(140.0f), 1073741824));
        }
    }

    public void setExpanded(boolean z) {
        hm hmVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            vc0 vc0Var = this.c;
            qm qmVar = vc0Var.e;
            if (qmVar != null && (hmVar = qmVar.k) != null) {
                hmVar.w0(false);
            }
            vc0Var.a.w0(false);
        }
        rv7.e().k(rv7.w4, new Object[0]);
        invalidate();
    }
}
