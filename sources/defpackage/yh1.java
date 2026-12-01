package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class yh1 extends FrameLayout implements vsb {
    public dra a;
    public spb b;
    public tl c;
    public ysb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        wf7 wf7Var;
        vf7 vf7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = ctb.v0(ctb.r8[i2], this.d);
        } else {
            fg7 s1 = fg7.s1(i);
            if (z) {
                wf7Var = s1.F3;
            } else {
                wf7Var = s1.G3;
            }
            if (wf7Var != null) {
                vf7Var = wf7Var.d(i2);
            }
            b(vf7Var);
        }
        invalidate();
    }

    public final void b(vf7 vf7Var) {
        ysb ysbVar = this.d;
        if (vf7Var == null) {
            int i = ctb.s8;
            if (gl.B(ctb.v0(i, ysbVar)) > 0.8f) {
                this.f = ctb.v0(ctb.n6, ysbVar);
                return;
            } else if (gl.B(ctb.v0(i, ysbVar)) < 0.2f) {
                this.f = ctb.p1(0.5f, ctb.v0(ctb.A8, ysbVar));
                return;
            } else {
                this.f = ctb.v(ctb.v0(ctb.d6, ysbVar), ctb.p1(0.7f, q88.y0(ctb.v0(i, ysbVar))));
                return;
            }
        }
        this.f = vf7Var.e(0, ysbVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        tl tlVar = this.c;
        if (i == 0) {
            tlVar.g(null, z2);
            if (this.b == null) {
                this.b = new spb(ve6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            tlVar.j(j, z2);
            this.b = null;
        }
        tlVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        tl tlVar = this.c;
        if (document == null) {
            tlVar.g(null, false);
            if (this.b == null) {
                this.b = new spb(ve6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            tlVar.i(document, false);
            this.b = null;
        }
        tlVar.m(false, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        float M;
        int i;
        ysb ysbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        tl tlVar = this.c;
        tlVar.k(Integer.valueOf(this.f));
        spb spbVar = this.b;
        if (spbVar != null) {
            canvas2 = canvas;
            spbVar.c((getMeasuredWidth() - this.b.j()) - gl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, ctb.v0(ctb.q6, ysbVar), canvas2);
        } else {
            canvas2 = canvas;
            tlVar.draw(canvas2);
        }
        if (this.e) {
            if (ysbVar != null) {
                paint = ysbVar.e("paintDivider");
            } else {
                paint = ctb.j0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (ve6.a0) {
                    M = 0.0f;
                } else {
                    M = gl.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (ve6.a0) {
                    i = gl.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        dra draVar = this.a;
        if (i <= 0) {
            draVar.i(null);
            return;
        }
        draVar.i(new gc(i, this.d, getContext(), false));
        draVar.setDrawablePadding(gl.M(6.0f));
    }

    public final void f() {
        tl tlVar = this.c;
        tlVar.setBounds((getWidth() - tlVar.s) - gl.M(21.0f), (getHeight() - tlVar.s) / 2, getWidth() - gl.M(21.0f), (getHeight() + tlVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        dra draVar = this.a;
        if (draVar != null) {
            draVar.setTextColor(ctb.v0(ctb.G6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
