package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class wi1 extends FrameLayout implements vxb {
    public vva a;
    public tub b;
    public om c;
    public yxb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        bj7 bj7Var;
        aj7 aj7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = cyb.u0(cyb.l8[i2], this.d);
        } else {
            lj7 s1 = lj7.s1(i);
            if (z) {
                bj7Var = s1.H3;
            } else {
                bj7Var = s1.I3;
            }
            if (bj7Var != null) {
                aj7Var = bj7Var.d(i2);
            }
            b(aj7Var);
        }
        invalidate();
    }

    public final void b(aj7 aj7Var) {
        yxb yxbVar = this.d;
        if (aj7Var == null) {
            int i = cyb.m8;
            if (bm.B(cyb.u0(i, yxbVar)) > 0.8f) {
                this.f = cyb.u0(cyb.h6, yxbVar);
                return;
            } else if (bm.B(cyb.u0(i, yxbVar)) < 0.2f) {
                this.f = cyb.p1(0.5f, cyb.u0(cyb.u8, yxbVar));
                return;
            } else {
                this.f = cyb.s(cyb.u0(cyb.X5, yxbVar), cyb.p1(0.7f, xc8.A0(cyb.u0(i, yxbVar))));
                return;
            }
        }
        this.f = aj7Var.e(0, yxbVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om omVar = this.c;
        if (i == 0) {
            omVar.g(null, z2);
            if (this.b == null) {
                this.b = new tub(hi6.M0(2131752271, null), 16.0f, null);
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
                this.b = new tub(hi6.M0(2131752271, null), 16.0f, null);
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
        yxb yxbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        om omVar = this.c;
        omVar.k(Integer.valueOf(this.f));
        tub tubVar = this.b;
        if (tubVar != null) {
            canvas2 = canvas;
            tubVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, cyb.u0(cyb.k6, yxbVar), canvas2);
        } else {
            canvas2 = canvas;
            omVar.draw(canvas2);
        }
        if (this.e) {
            if (yxbVar != null) {
                paint = yxbVar.c("paintDivider");
            } else {
                paint = cyb.h0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (hi6.a0) {
                    M = 0.0f;
                } else {
                    M = bm.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (hi6.a0) {
                    i = bm.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        vva vvaVar = this.a;
        if (i <= 0) {
            vvaVar.i(null);
            return;
        }
        vvaVar.i(new sc(i, this.d, getContext(), false));
        vvaVar.setDrawablePadding(bm.M(6.0f));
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
        vva vvaVar = this.a;
        if (vvaVar != null) {
            vvaVar.setTextColor(cyb.u0(cyb.A6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
