package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class yi1 extends FrameLayout implements rle {
    public bwa a;
    public mie b;
    public an c;
    public ule d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        l01 l01Var;
        ck7 ck7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = yle.u0(yle.l8[i2], this.d);
        } else {
            mk7 w1 = mk7.w1(i);
            if (z) {
                l01Var = w1.K3;
            } else {
                l01Var = w1.L3;
            }
            if (l01Var != null) {
                ck7Var = l01Var.g(i2);
            }
            b(ck7Var);
        }
        invalidate();
    }

    public final void b(ck7 ck7Var) {
        ule uleVar = this.d;
        if (ck7Var == null) {
            int i = yle.m8;
            if (nm.B(yle.u0(i, uleVar)) > 0.8f) {
                this.f = yle.u0(yle.h6, uleVar);
                return;
            } else if (nm.B(yle.u0(i, uleVar)) < 0.2f) {
                this.f = yle.q1(0.5f, yle.u0(yle.u8, uleVar));
                return;
            } else {
                this.f = yle.s(yle.u0(yle.X5, uleVar), yle.q1(0.7f, ne8.H0(yle.u0(i, uleVar))));
                return;
            }
        }
        this.f = ck7Var.e(0, uleVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        an anVar = this.c;
        if (i == 0) {
            anVar.g(null, z2);
            if (this.b == null) {
                this.b = new mie(fj6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            anVar.j(j, z2);
            this.b = null;
        }
        anVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        an anVar = this.c;
        if (document == null) {
            anVar.g(null, false);
            if (this.b == null) {
                this.b = new mie(fj6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            anVar.i(document, false);
            this.b = null;
        }
        anVar.m(false, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        float M;
        int i;
        ule uleVar = this.d;
        super.dispatchDraw(canvas);
        f();
        an anVar = this.c;
        anVar.k(Integer.valueOf(this.f));
        mie mieVar = this.b;
        if (mieVar != null) {
            canvas2 = canvas;
            mieVar.c((getMeasuredWidth() - this.b.j()) - nm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, yle.u0(yle.k6, uleVar), canvas2);
        } else {
            canvas2 = canvas;
            anVar.draw(canvas2);
        }
        if (this.e) {
            if (uleVar != null) {
                paint = uleVar.c("paintDivider");
            } else {
                paint = yle.h0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (fj6.a0) {
                    M = 0.0f;
                } else {
                    M = nm.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (fj6.a0) {
                    i = nm.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        bwa bwaVar = this.a;
        if (i <= 0) {
            bwaVar.i(null);
            return;
        }
        bwaVar.i(new qd(i, this.d, getContext(), false));
        bwaVar.setDrawablePadding(nm.M(6.0f));
    }

    public final void f() {
        an anVar = this.c;
        anVar.setBounds((getWidth() - anVar.s) - nm.M(21.0f), (getHeight() - anVar.s) / 2, getWidth() - nm.M(21.0f), (getHeight() + anVar.s) / 2);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        bwa bwaVar = this.a;
        if (bwaVar != null) {
            bwaVar.setTextColor(yle.u0(yle.A6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
