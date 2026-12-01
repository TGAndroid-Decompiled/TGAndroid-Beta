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
public abstract class xb0 extends FrameLayout {
    public float E;
    public float F;
    public final yb0 G;
    public long a;
    public TLRPC.Document b;
    public final wb0 c;
    public final d45 d;
    public final d45 e;
    public float f;
    public tb0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final lm s;
    public boolean w;
    public float x;
    public float y;

    public xb0(yb0 yb0Var, Activity activity) {
        super(activity);
        this.G = yb0Var;
        this.d = new d45();
        this.e = new d45();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new lm(200L, this, q53.g);
        this.x = -1.0f;
        wb0 wb0Var = new wb0((byte) 0, activity, this);
        this.c = wb0Var;
        wb0Var.getImageReceiver().N(1);
        wb0Var.getImageReceiver().S0 = true;
        setClipChildren(false);
        addView(wb0Var, vxe.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float S1 = gl.S1(f3, 0.0f, f5);
        RectF rectF = gl.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, S1, S1, paint);
    }

    public final void b(tb0 tb0Var, boolean z) {
        tb0 tb0Var2 = this.h;
        if (tb0Var2 != null) {
            this.e.d(tb0Var2.c, tb0Var2.d, tb0Var2.e, tb0Var2.f);
            this.f = 0.0f;
            this.G.n = true;
        }
        this.h = tb0Var;
        this.n = z;
        or7.e().k(or7.u4, new Object[0]);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        float f;
        int i;
        xb0 xb0Var;
        Canvas canvas2;
        int M2;
        this.E = getMeasuredWidth() / 2.0f;
        this.F = getMeasuredHeight() / 2.0f;
        yb0 yb0Var = this.G;
        if (yb0Var.V) {
            M = getMeasuredWidth() * 0.3f;
        } else {
            M = gl.M(50.0f);
        }
        float f2 = M;
        if (this.w) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        lm lmVar = this.s;
        lmVar.e(false, f);
        float f3 = this.x;
        if (f3 >= 0.0f) {
            lmVar.e(true, f3);
        }
        float S1 = gl.S1(f2, getMeasuredWidth() / 2.0f, lmVar.c);
        this.y = S1;
        this.y = gl.S1(S1, gl.M(21.0f), yb0Var.O);
        this.E = gl.S1(this.E, (getMeasuredWidth() - gl.M(12.0f)) - gl.M(21.0f), yb0Var.O);
        canvas.save();
        canvas.clipRect(0.0f, (-i) / 2.0f, getMeasuredWidth(), (((yb0Var.d - yb0Var.c) / 2.0f) * yb0Var.F) + getMeasuredHeight());
        tb0 tb0Var = this.h;
        if (tb0Var != null) {
            int i2 = tb0Var.c;
            int i3 = tb0Var.d;
            int i4 = tb0Var.e;
            int i5 = tb0Var.f;
            d45 d45Var = this.d;
            d45Var.d(i2, i3, i4, i5);
            Paint paint = d45Var.c;
            float f4 = this.E;
            float f5 = this.y;
            float f6 = this.F;
            d45Var.b(f4 - f5, f6 - f5, f4 + f5, f6 + f5);
            if (this.f != 1.0f) {
                float f7 = this.E;
                float f8 = this.y;
                float f9 = f7 - f8;
                float f10 = this.F;
                float f11 = f10 - f8;
                float f12 = f7 + f8;
                float f13 = f10 + f8;
                d45 d45Var2 = this.e;
                d45Var2.b(f9, f11, f12, f13);
                Paint paint2 = d45Var2.c;
                paint2.setAlpha(255);
                xb0Var = this;
                xb0Var.a(canvas, this.E, this.F, f2, this.y, paint2);
                paint.setAlpha((int) (xb0Var.f * 255.0f));
                xb0Var.a(canvas, xb0Var.E, xb0Var.F, f2, xb0Var.y, paint);
                float f14 = xb0Var.f + 0.064f;
                xb0Var.f = f14;
                if (f14 > 1.0f) {
                    xb0Var.f = 1.0f;
                }
                xb0Var.invalidate();
                canvas2 = canvas;
            } else {
                xb0Var = this;
                paint.setAlpha(255);
                canvas2 = canvas;
                xb0Var.a(canvas2, xb0Var.E, xb0Var.F, f2, xb0Var.y, paint);
            }
        } else {
            xb0Var = this;
            canvas2 = canvas;
        }
        if (yb0Var.V) {
            M2 = (int) (f2 * 2.0f * 0.7f);
        } else {
            M2 = gl.M(70.0f);
        }
        float S12 = gl.S1(gl.V1(lmVar.c, M2, (int) (xb0Var.getMeasuredWidth() * 0.7f)), (int) (gl.M(42.0f) * 0.7f), yb0Var.O) / 2.0f;
        wb0 wb0Var = xb0Var.c;
        vl vlVar = wb0Var.e;
        if (vlVar != null) {
            ml mlVar = vlVar.k;
            if (mlVar != null) {
                mlVar.q0((int) (2.0f * S12 * 0.13f));
            }
            vl vlVar2 = wb0Var.e;
            float f15 = xb0Var.E;
            float f16 = xb0Var.F;
            vlVar2.setBounds((int) (f15 - S12), (int) (f16 - S12), (int) (f15 + S12), (int) (f16 + S12));
            wb0Var.e.setColorFilter(xb0Var.r);
            wb0Var.e.draw(canvas2);
            return;
        }
        ImageReceiver imageReceiver = wb0Var.a;
        float f17 = xb0Var.E - S12;
        float f18 = xb0Var.F - S12;
        float f19 = S12 * 2.0f;
        imageReceiver.i0(f17, f18, f19, f19);
        wb0Var.a.q0((int) (f19 * 0.13f));
        wb0Var.a.h(canvas2, null);
    }

    public long getDuration() {
        wb0 wb0Var = this.c;
        ImageReceiver imageReceiver = wb0Var.getImageReceiver();
        vl vlVar = wb0Var.e;
        if (vlVar != null) {
            imageReceiver = vlVar.k;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            return imageReceiver.y().m();
        }
        return 5000L;
    }

    public ImageReceiver getImageReceiver() {
        wb0 wb0Var = this.c;
        ImageReceiver imageReceiver = wb0Var.getImageReceiver();
        vl vlVar = wb0Var.e;
        if (vlVar != null) {
            ml mlVar = vlVar.k;
            vlVar.setColorFilter(this.r);
            return mlVar;
        }
        return imageReceiver;
    }

    @Override
    public void invalidate() {
        super.invalidate();
        this.G.fragmentView.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.G.V) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(140.0f), 1073741824));
        }
    }

    public void setExpanded(boolean z) {
        ml mlVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            wb0 wb0Var = this.c;
            vl vlVar = wb0Var.e;
            if (vlVar != null && (mlVar = vlVar.k) != null) {
                mlVar.w0(false);
            }
            wb0Var.a.w0(false);
        }
        or7.e().k(or7.u4, new Object[0]);
        invalidate();
    }
}
