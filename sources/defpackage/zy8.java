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
public final class zy8 extends di0 implements zfa, ex3, w6c {
    public int H;
    public int I;
    public boolean J;
    public StaticLayout K;
    public int L;
    public int M;
    public int N;
    public boolean e;
    public qh7 f;
    public int h;
    public TextPaint n;
    public aga r;
    public nc9 s;
    public int w;
    public int x;
    public byte y;

    @Override
    public final void G(boolean z) {
        t();
    }

    @Override
    public final void S(String str) {
        t();
    }

    @Override
    public final void Y(float f) {
        qh7 qh7Var = this.f;
        if (qh7Var == null) {
            return;
        }
        qh7Var.b0 = f;
        MediaController.x().f0(this.f, f);
    }

    public final qh7 getMessageObject() {
        return this.f;
    }

    @Override
    public int getObserverTag() {
        return this.N;
    }

    @Override
    public final void i(long j, long j2) {
        this.s.a(Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.y != 3) {
            t();
        }
        invalidate();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx3.q(this.h).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = cn.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            d7c.k3.o((int) getY(), i2, i);
            qg7 qg7Var = d7c.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (qg7Var != null) {
                qg7Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            d7c.k3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b != 0 && b != 1) {
                canvas.translate(cn.M(12.0f) + this.w, this.x);
                nc9 nc9Var = this.s;
                float f = nc9Var.e / 2;
                float f2 = nc9Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, nc9Var.d, f2 + f, nc9Var.a);
                float f3 = nc9Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, nc9Var.c * nc9Var.d, f2 + f3, nc9Var.b);
            } else {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = d7c.O4[b2][this.J ? 1 : 0];
            int M = cn.M(36.0f);
            di0.o(((M - drawable.getIntrinsicWidth()) / 2) + this.H, ((M - drawable.getIntrinsicHeight()) / 2) + this.I, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.L, cn.M(18.0f));
            this.K.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        nc9 nc9Var = this.s;
        if (this.f != null) {
            this.w = cn.M(54.0f);
            this.H = cn.M(10.0f);
            this.L = (getMeasuredWidth() - this.M) - cn.M(16.0f);
            this.r.h((getMeasuredWidth() - cn.M(70.0f)) - this.M, cn.M(30.0f));
            nc9Var.d = (getMeasuredWidth() - cn.M(94.0f)) - this.M;
            nc9Var.e = cn.M(30.0f);
            this.x = cn.M(13.0f);
            this.I = cn.M(10.0f);
            u();
            if (!z && this.e) {
                return;
            }
            this.e = true;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(56.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zy8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMessageObject(qh7 qh7Var) {
        if (this.f != qh7Var) {
            this.h = qh7Var.K1;
            aga agaVar = this.r;
            int i = d7c.fe;
            int v0 = d7c.v0(null, i, false);
            int v02 = d7c.v0(null, i, false);
            int i2 = d7c.ie;
            agaVar.f(v0, v02, d7c.v0(null, i2, false), d7c.v0(null, i2, false), d7c.v0(null, d7c.he, false));
            nc9 nc9Var = this.s;
            nc9Var.a.setColor(-2497813);
            nc9Var.b.setColor(-7944712);
            this.f = qh7Var;
            this.e = false;
            requestLayout();
        }
        t();
    }

    public final void t() {
        nc9 nc9Var = this.s;
        String W0 = this.f.W0();
        mk4.I(this.h);
        boolean exists = mk4.P(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            gx3.q(i).v(this);
            boolean H = MediaController.x().H(this.f);
            if (H && (!H || !MediaController.x().G())) {
                this.y = (byte) 1;
            } else {
                this.y = (byte) 0;
            }
            nc9Var.a(0.0f);
        } else {
            gx3.q(i).a(W0, null, this);
            if (!mk4.I(this.h).V(W0)) {
                this.y = (byte) 2;
                nc9Var.a(0.0f);
            } else {
                this.y = (byte) 3;
                Float s = sz5.z().s(W0);
                if (s != null) {
                    nc9Var.a(s.floatValue());
                } else {
                    nc9Var.a(0.0f);
                }
            }
        }
        u();
    }

    public final void u() {
        int i;
        TextPaint textPaint = this.n;
        qh7 qh7Var = this.f;
        if (qh7Var == null) {
            return;
        }
        aga agaVar = this.r;
        if (!agaVar.e) {
            agaVar.g(qh7Var.b0);
        }
        if (!MediaController.x().H(this.f)) {
            int i2 = 0;
            while (true) {
                if (i2 < this.f.I0().attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = this.f.I0().attributes.get(i2);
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
            i = this.f.i0;
        }
        String h0 = cn.h0(i, true, false);
        this.M = (int) Math.ceil(textPaint.measureText(h0));
        this.K = new StaticLayout(h0, textPaint, this.M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override
    public final void updateColors() {
        try {
            aga agaVar = this.r;
            if (agaVar != null && this.f != null) {
                int i = d7c.fe;
                int v0 = d7c.v0(null, i, false);
                int v02 = d7c.v0(null, i, false);
                int i2 = d7c.ie;
                agaVar.f(v0, v02, d7c.v0(null, i2, false), d7c.v0(null, i2, false), d7c.v0(null, d7c.he, false));
                invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void G0(float f) {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
