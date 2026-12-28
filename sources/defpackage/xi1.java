package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class xi1 extends FrameLayout implements tie {
    public hua a;
    public qfe b;
    public an c;
    public wie d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        l01 l01Var;
        xi7 xi7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = aje.u0(aje.l8[i2], this.d);
        } else {
            gj7 w1 = gj7.w1(i);
            if (z) {
                l01Var = w1.K3;
            } else {
                l01Var = w1.L3;
            }
            if (l01Var != null) {
                xi7Var = l01Var.g(i2);
            }
            b(xi7Var);
        }
        invalidate();
    }

    public final void b(xi7 xi7Var) {
        wie wieVar = this.d;
        if (xi7Var == null) {
            int i = aje.m8;
            if (nm.B(aje.u0(i, wieVar)) > 0.8f) {
                this.f = aje.u0(aje.h6, wieVar);
                return;
            } else if (nm.B(aje.u0(i, wieVar)) < 0.2f) {
                this.f = aje.q1(0.5f, aje.u0(aje.u8, wieVar));
                return;
            } else {
                this.f = aje.s(aje.u0(aje.X5, wieVar), aje.q1(0.7f, uc8.H0(aje.u0(i, wieVar))));
                return;
            }
        }
        this.f = xi7Var.e(0, wieVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        an anVar = this.c;
        if (i == 0) {
            anVar.g(null, z2);
            if (this.b == null) {
                this.b = new qfe(ki6.M0(2131752236, null), 16.0f, null);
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
                this.b = new qfe(ki6.M0(2131752236, null), 16.0f, null);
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
        wie wieVar = this.d;
        super.dispatchDraw(canvas);
        f();
        an anVar = this.c;
        anVar.k(Integer.valueOf(this.f));
        qfe qfeVar = this.b;
        if (qfeVar != null) {
            canvas2 = canvas;
            qfeVar.c((getMeasuredWidth() - this.b.j()) - nm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, aje.u0(aje.k6, wieVar), canvas2);
        } else {
            canvas2 = canvas;
            anVar.draw(canvas2);
        }
        if (this.e) {
            if (wieVar != null) {
                paint = wieVar.c("paintDivider");
            } else {
                paint = aje.h0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (ki6.a0) {
                    M = 0.0f;
                } else {
                    M = nm.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (ki6.a0) {
                    i = nm.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        hua huaVar = this.a;
        if (i <= 0) {
            huaVar.i(null);
            return;
        }
        huaVar.i(new qd(i, this.d, getContext(), false));
        huaVar.setDrawablePadding(nm.M(6.0f));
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
        hua huaVar = this.a;
        if (huaVar != null) {
            huaVar.setTextColor(aje.u0(aje.A6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
