package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class yh1 extends FrameLayout implements xsb {
    public era a;
    public upb b;
    public tl c;
    public atb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        wf7 wf7Var;
        vf7 vf7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = etb.v0(etb.r8[i2], this.d);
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
        atb atbVar = this.d;
        if (vf7Var == null) {
            int i = etb.s8;
            if (gl.B(etb.v0(i, atbVar)) > 0.8f) {
                this.f = etb.v0(etb.n6, atbVar);
                return;
            } else if (gl.B(etb.v0(i, atbVar)) < 0.2f) {
                this.f = etb.p1(0.5f, etb.v0(etb.A8, atbVar));
                return;
            } else {
                this.f = etb.v(etb.v0(etb.d6, atbVar), etb.p1(0.7f, r88.z0(etb.v0(i, atbVar))));
                return;
            }
        }
        this.f = vf7Var.e(0, atbVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        tl tlVar = this.c;
        if (i == 0) {
            tlVar.g(null, z2);
            if (this.b == null) {
                this.b = new upb(ue6.M0(2131752269, null), 16.0f, null);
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
                this.b = new upb(ue6.M0(2131752269, null), 16.0f, null);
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
        atb atbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        tl tlVar = this.c;
        tlVar.k(Integer.valueOf(this.f));
        upb upbVar = this.b;
        if (upbVar != null) {
            canvas2 = canvas;
            upbVar.c((getMeasuredWidth() - this.b.j()) - gl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, etb.v0(etb.q6, atbVar), canvas2);
        } else {
            canvas2 = canvas;
            tlVar.draw(canvas2);
        }
        if (this.e) {
            if (atbVar != null) {
                paint = atbVar.e("paintDivider");
            } else {
                paint = etb.j0;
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
        era eraVar = this.a;
        if (i <= 0) {
            eraVar.i(null);
            return;
        }
        eraVar.i(new gc(i, this.d, getContext(), false));
        eraVar.setDrawablePadding(gl.M(6.0f));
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
        era eraVar = this.a;
        if (eraVar != null) {
            eraVar.setTextColor(etb.v0(etb.G6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
