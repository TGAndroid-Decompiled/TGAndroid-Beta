package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class wi1 extends FrameLayout implements zxb {
    public yva a;
    public xub b;
    public om c;
    public cyb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        ej7 ej7Var;
        dj7 dj7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = gyb.u0(gyb.l8[i2], this.d);
        } else {
            oj7 s1 = oj7.s1(i);
            if (z) {
                ej7Var = s1.H3;
            } else {
                ej7Var = s1.I3;
            }
            if (ej7Var != null) {
                dj7Var = ej7Var.d(i2);
            }
            b(dj7Var);
        }
        invalidate();
    }

    public final void b(dj7 dj7Var) {
        cyb cybVar = this.d;
        if (dj7Var == null) {
            int i = gyb.m8;
            if (bm.B(gyb.u0(i, cybVar)) > 0.8f) {
                this.f = gyb.u0(gyb.h6, cybVar);
                return;
            } else if (bm.B(gyb.u0(i, cybVar)) < 0.2f) {
                this.f = gyb.p1(0.5f, gyb.u0(gyb.u8, cybVar));
                return;
            } else {
                this.f = gyb.s(gyb.u0(gyb.X5, cybVar), gyb.p1(0.7f, ad8.A0(gyb.u0(i, cybVar))));
                return;
            }
        }
        this.f = dj7Var.e(0, cybVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om omVar = this.c;
        if (i == 0) {
            omVar.g(null, z2);
            if (this.b == null) {
                this.b = new xub(ki6.M0(2131752271, null), 16.0f, null);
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
                this.b = new xub(ki6.M0(2131752271, null), 16.0f, null);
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
        cyb cybVar = this.d;
        super.dispatchDraw(canvas);
        f();
        om omVar = this.c;
        omVar.k(Integer.valueOf(this.f));
        xub xubVar = this.b;
        if (xubVar != null) {
            canvas2 = canvas;
            xubVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, gyb.u0(gyb.k6, cybVar), canvas2);
        } else {
            canvas2 = canvas;
            omVar.draw(canvas2);
        }
        if (this.e) {
            if (cybVar != null) {
                paint = cybVar.c("paintDivider");
            } else {
                paint = gyb.h0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (ki6.a0) {
                    M = 0.0f;
                } else {
                    M = bm.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (ki6.a0) {
                    i = bm.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        yva yvaVar = this.a;
        if (i <= 0) {
            yvaVar.i(null);
            return;
        }
        yvaVar.i(new sc(i, this.d, getContext(), false));
        yvaVar.setDrawablePadding(bm.M(6.0f));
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
        yva yvaVar = this.a;
        if (yvaVar != null) {
            yvaVar.setTextColor(gyb.u0(gyb.A6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
