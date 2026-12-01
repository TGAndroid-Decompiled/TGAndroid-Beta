package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class yh1 extends FrameLayout implements ssb {
    public ara a;
    public ppb b;
    public tl c;
    public vsb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        wf7 wf7Var;
        vf7 vf7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = zsb.v0(zsb.r8[i2], this.d);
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
        vsb vsbVar = this.d;
        if (vf7Var == null) {
            int i = zsb.s8;
            if (gl.B(zsb.v0(i, vsbVar)) > 0.8f) {
                this.f = zsb.v0(zsb.n6, vsbVar);
                return;
            } else if (gl.B(zsb.v0(i, vsbVar)) < 0.2f) {
                this.f = zsb.p1(0.5f, zsb.v0(zsb.A8, vsbVar));
                return;
            } else {
                this.f = zsb.v(zsb.v0(zsb.d6, vsbVar), zsb.p1(0.7f, n88.y0(zsb.v0(i, vsbVar))));
                return;
            }
        }
        this.f = vf7Var.e(0, vsbVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        tl tlVar = this.c;
        if (i == 0) {
            tlVar.g(null, z2);
            if (this.b == null) {
                this.b = new ppb(ue6.M0(2131752269, null), 16.0f, null);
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
                this.b = new ppb(ue6.M0(2131752269, null), 16.0f, null);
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
        vsb vsbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        tl tlVar = this.c;
        tlVar.k(Integer.valueOf(this.f));
        ppb ppbVar = this.b;
        if (ppbVar != null) {
            canvas2 = canvas;
            ppbVar.c((getMeasuredWidth() - this.b.j()) - gl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, zsb.v0(zsb.q6, vsbVar), canvas2);
        } else {
            canvas2 = canvas;
            tlVar.draw(canvas2);
        }
        if (this.e) {
            if (vsbVar != null) {
                paint = vsbVar.e("paintDivider");
            } else {
                paint = zsb.j0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (ue6.a0) {
                    M = 0.0f;
                } else {
                    M = gl.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (ue6.a0) {
                    i = gl.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        ara araVar = this.a;
        if (i <= 0) {
            araVar.i(null);
            return;
        }
        araVar.i(new gc(i, this.d, getContext(), false));
        araVar.setDrawablePadding(gl.M(6.0f));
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
        ara araVar = this.a;
        if (araVar != null) {
            araVar.setTextColor(zsb.v0(zsb.G6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
