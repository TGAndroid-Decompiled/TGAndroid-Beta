package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class wi1 extends FrameLayout implements oxb {
    public sva a;
    public mub b;
    public om c;
    public rxb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        yi7 yi7Var;
        xi7 xi7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = vxb.u0(vxb.l8[i2], this.d);
        } else {
            ij7 s1 = ij7.s1(i);
            if (z) {
                yi7Var = s1.H3;
            } else {
                yi7Var = s1.I3;
            }
            if (yi7Var != null) {
                xi7Var = yi7Var.d(i2);
            }
            b(xi7Var);
        }
        invalidate();
    }

    public final void b(xi7 xi7Var) {
        rxb rxbVar = this.d;
        if (xi7Var == null) {
            int i = vxb.m8;
            if (bm.B(vxb.u0(i, rxbVar)) > 0.8f) {
                this.f = vxb.u0(vxb.h6, rxbVar);
                return;
            } else if (bm.B(vxb.u0(i, rxbVar)) < 0.2f) {
                this.f = vxb.p1(0.5f, vxb.u0(vxb.u8, rxbVar));
                return;
            } else {
                this.f = vxb.s(vxb.u0(vxb.X5, rxbVar), vxb.p1(0.7f, uc8.A0(vxb.u0(i, rxbVar))));
                return;
            }
        }
        this.f = xi7Var.e(0, rxbVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om omVar = this.c;
        if (i == 0) {
            omVar.g(null, z2);
            if (this.b == null) {
                this.b = new mub(fi6.M0(2131752271, null), 16.0f, null);
            }
        } else {
            omVar.j(j, z2);
            this.b = null;
        }
        omVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        om omVar = this.c;
        if (document == null) {
            omVar.g(null, false);
            if (this.b == null) {
                this.b = new mub(fi6.M0(2131752271, null), 16.0f, null);
            }
        } else {
            omVar.i(document, false);
            this.b = null;
        }
        omVar.m(false, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        float M;
        int i;
        rxb rxbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        om omVar = this.c;
        omVar.k(Integer.valueOf(this.f));
        mub mubVar = this.b;
        if (mubVar != null) {
            canvas2 = canvas;
            mubVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, vxb.u0(vxb.k6, rxbVar), canvas2);
        } else {
            canvas2 = canvas;
            omVar.draw(canvas2);
        }
        if (this.e) {
            if (rxbVar != null) {
                paint = rxbVar.c("paintDivider");
            } else {
                paint = vxb.h0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (fi6.a0) {
                    M = 0.0f;
                } else {
                    M = bm.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (fi6.a0) {
                    i = bm.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        sva svaVar = this.a;
        if (i <= 0) {
            svaVar.i(null);
            return;
        }
        svaVar.i(new sc(i, this.d, getContext(), false));
        svaVar.setDrawablePadding(bm.M(6.0f));
    }

    public final void f() {
        om omVar = this.c;
        omVar.setBounds((getWidth() - omVar.s) - bm.M(21.0f), (getHeight() - omVar.s) / 2, getWidth() - bm.M(21.0f), (getHeight() + omVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        sva svaVar = this.a;
        if (svaVar != null) {
            svaVar.setTextColor(vxb.u0(vxb.A6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
