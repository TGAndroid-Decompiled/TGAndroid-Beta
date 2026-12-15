package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class wi1 extends FrameLayout implements xxb {
    public wva a;
    public vub b;
    public om c;
    public ayb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        cj7 cj7Var;
        bj7 bj7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = eyb.u0(eyb.l8[i2], this.d);
        } else {
            mj7 s1 = mj7.s1(i);
            if (z) {
                cj7Var = s1.H3;
            } else {
                cj7Var = s1.I3;
            }
            if (cj7Var != null) {
                bj7Var = cj7Var.d(i2);
            }
            b(bj7Var);
        }
        invalidate();
    }

    public final void b(bj7 bj7Var) {
        ayb aybVar = this.d;
        if (bj7Var == null) {
            int i = eyb.m8;
            if (bm.B(eyb.u0(i, aybVar)) > 0.8f) {
                this.f = eyb.u0(eyb.h6, aybVar);
                return;
            } else if (bm.B(eyb.u0(i, aybVar)) < 0.2f) {
                this.f = eyb.p1(0.5f, eyb.u0(eyb.u8, aybVar));
                return;
            } else {
                this.f = eyb.s(eyb.u0(eyb.X5, aybVar), eyb.p1(0.7f, yc8.A0(eyb.u0(i, aybVar))));
                return;
            }
        }
        this.f = bj7Var.e(0, aybVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om omVar = this.c;
        if (i == 0) {
            omVar.g(null, z2);
            if (this.b == null) {
                this.b = new vub(ii6.M0(2131752271, null), 16.0f, null);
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
                this.b = new vub(ii6.M0(2131752271, null), 16.0f, null);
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
        ayb aybVar = this.d;
        super.dispatchDraw(canvas);
        f();
        om omVar = this.c;
        omVar.k(Integer.valueOf(this.f));
        vub vubVar = this.b;
        if (vubVar != null) {
            canvas2 = canvas;
            vubVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, eyb.u0(eyb.k6, aybVar), canvas2);
        } else {
            canvas2 = canvas;
            omVar.draw(canvas2);
        }
        if (this.e) {
            if (aybVar != null) {
                paint = aybVar.c("paintDivider");
            } else {
                paint = eyb.h0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (ii6.a0) {
                    M = 0.0f;
                } else {
                    M = bm.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (ii6.a0) {
                    i = bm.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        wva wvaVar = this.a;
        if (i <= 0) {
            wvaVar.i(null);
            return;
        }
        wvaVar.i(new sc(i, this.d, getContext(), false));
        wvaVar.setDrawablePadding(bm.M(6.0f));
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
        wva wvaVar = this.a;
        if (wvaVar != null) {
            wvaVar.setTextColor(eyb.u0(eyb.A6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
