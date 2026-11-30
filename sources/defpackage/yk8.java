package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class yk8 extends jf0 implements b1a, tq3, hqb {
    public byte E;
    public int F;
    public int G;
    public boolean H;
    public StaticLayout I;
    public int J;
    public int K;
    public int L;
    public boolean f;
    public y57 h;
    public int n;
    public TextPaint r;
    public c1a s;
    public by8 w;
    public int x;
    public int y;

    public final void A() {
        int i;
        TextPaint textPaint = this.r;
        y57 y57Var = this.h;
        if (y57Var == null) {
            return;
        }
        c1a c1aVar = this.s;
        if (!c1aVar.e) {
            c1aVar.g(y57Var.b0);
        }
        if (!MediaController.z().H(this.h)) {
            int i2 = 0;
            while (true) {
                if (i2 < this.h.F0().attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = this.h.F0().attributes.get(i2);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                        i = (int) documentAttribute.duration;
                        break;
                    }
                    i2++;
                } else {
                    i = 0;
                    break;
                }
            }
        } else {
            i = this.h.i0;
        }
        String h0 = gl.h0(i, true, false);
        this.K = (int) Math.ceil(textPaint.measureText(h0));
        this.I = new StaticLayout(h0, textPaint, this.K, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override
    public final void B(boolean z) {
        y();
    }

    @Override
    public final void M(String str) {
        y();
    }

    @Override
    public final void g(float f) {
        y57 y57Var = this.h;
        if (y57Var == null) {
            return;
        }
        y57Var.b0 = f;
        MediaController.z().l0(this.h, f);
    }

    public final y57 getMessageObject() {
        return this.h;
    }

    @Override
    public int getObserverTag() {
        return this.L;
    }

    @Override
    public final void i(long j, long j2) {
        this.w.a(Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.E != 3) {
            y();
        }
        invalidate();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vq3.q(this.n).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.h != null) {
            if (!this.f) {
                requestLayout();
                return;
            }
            Point point = gl.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            pqb.q3.o((int) getY(), i2, i);
            y47 y47Var = pqb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (y47Var != null) {
                y47Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            pqb.q3.draw(canvas);
            if (this.h == null) {
                return;
            }
            canvas.save();
            byte b = this.E;
            if (b != 0 && b != 1) {
                canvas.translate(gl.M(12.0f) + this.x, this.y);
                by8 by8Var = this.w;
                float f = by8Var.e / 2;
                float f2 = by8Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, by8Var.d, f2 + f, by8Var.a);
                float f3 = by8Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, by8Var.c * by8Var.d, f2 + f3, by8Var.b);
            } else {
                canvas.translate(this.x, this.y);
                this.s.b(canvas);
            }
            canvas.restore();
            byte b2 = this.E;
            this.r.setColor(-6182221);
            Drawable drawable = pqb.U4[b2][this.H ? 1 : 0];
            int M = gl.M(36.0f);
            jf0.u(((M - drawable.getIntrinsicWidth()) / 2) + this.F, ((M - drawable.getIntrinsicHeight()) / 2) + this.G, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.J, gl.M(18.0f));
            this.I.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        by8 by8Var = this.w;
        if (this.h != null) {
            this.x = gl.M(54.0f);
            this.F = gl.M(10.0f);
            this.J = (getMeasuredWidth() - this.K) - gl.M(16.0f);
            this.s.h((getMeasuredWidth() - gl.M(70.0f)) - this.K, gl.M(30.0f));
            by8Var.d = (getMeasuredWidth() - gl.M(94.0f)) - this.K;
            by8Var.e = gl.M(30.0f);
            this.y = gl.M(13.0f);
            this.G = gl.M(10.0f);
            A();
            if (!z && this.f) {
                return;
            }
            this.f = true;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(56.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMessageObject(y57 y57Var) {
        if (this.h != y57Var) {
            this.n = y57Var.K1;
            c1a c1aVar = this.s;
            int i = pqb.le;
            int w0 = pqb.w0(null, i, false);
            int w02 = pqb.w0(null, i, false);
            int i2 = pqb.oe;
            c1aVar.f(w0, w02, pqb.w0(null, i2, false), pqb.w0(null, i2, false), pqb.w0(null, pqb.ne, false));
            by8 by8Var = this.w;
            by8Var.a.setColor(-2497813);
            by8Var.b.setColor(-7944712);
            this.h = y57Var;
            this.f = false;
            requestLayout();
        }
        y();
    }

    @Override
    public final void updateColors() {
        try {
            c1a c1aVar = this.s;
            if (c1aVar != null && this.h != null) {
                int i = pqb.le;
                int w0 = pqb.w0(null, i, false);
                int w02 = pqb.w0(null, i, false);
                int i2 = pqb.oe;
                c1aVar.f(w0, w02, pqb.w0(null, i2, false), pqb.w0(null, i2, false), pqb.w0(null, pqb.ne, false));
                invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void y() {
        by8 by8Var = this.w;
        String S0 = this.h.S0();
        tc4.H(this.n);
        boolean exists = tc4.N(this.h.k, false, true).exists();
        int i = this.n;
        if (exists) {
            vq3.q(i).v(this);
            boolean H = MediaController.z().H(this.h);
            if (H && (!H || !MediaController.z().G())) {
                this.E = (byte) 1;
            } else {
                this.E = (byte) 0;
            }
            by8Var.a(0.0f);
        } else {
            vq3.q(i).a(S0, null, this);
            if (!tc4.H(this.n).T(S0)) {
                this.E = (byte) 2;
                by8Var.a(0.0f);
            } else {
                this.E = (byte) 3;
                Float s = ho5.z().s(S0);
                if (s != null) {
                    by8Var.a(s.floatValue());
                } else {
                    by8Var.a(0.0f);
                }
            }
        }
        A();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void l(long j, long j2) {
    }
}
