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
public final class yq8 extends rg0 implements n6a, us3, fwb {
    public int E;
    public int F;
    public boolean G;
    public StaticLayout H;
    public int I;
    public int J;
    public int K;
    public boolean e;
    public pa7 f;
    public int h;
    public TextPaint n;
    public o6a r;
    public g49 s;
    public int w;
    public int x;
    public byte y;

    @Override
    public final void C(boolean z) {
        v();
    }

    @Override
    public final void O(String str) {
        v();
    }

    @Override
    public final void f(float f) {
        pa7 pa7Var = this.f;
        if (pa7Var == null) {
            return;
        }
        pa7Var.b0 = f;
        MediaController.z().k0(this.f, f);
    }

    public final pa7 getMessageObject() {
        return this.f;
    }

    @Override
    public int getObserverTag() {
        return this.K;
    }

    @Override
    public final void h(long j, long j2) {
        this.s.a(Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.y != 3) {
            v();
        }
        invalidate();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws3.q(this.h).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = bm.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            nwb.q3.o((int) getY(), i2, i);
            n97 n97Var = nwb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (n97Var != null) {
                n97Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            nwb.q3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b != 0 && b != 1) {
                canvas.translate(bm.M(12.0f) + this.w, this.x);
                g49 g49Var = this.s;
                float f = g49Var.e / 2;
                float f2 = g49Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, g49Var.d, f2 + f, g49Var.a);
                float f3 = g49Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, g49Var.c * g49Var.d, f2 + f3, g49Var.b);
            } else {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = nwb.U4[b2][this.G ? 1 : 0];
            int M = bm.M(36.0f);
            rg0.r(((M - drawable.getIntrinsicWidth()) / 2) + this.E, ((M - drawable.getIntrinsicHeight()) / 2) + this.F, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.I, bm.M(18.0f));
            this.H.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        g49 g49Var = this.s;
        if (this.f != null) {
            this.w = bm.M(54.0f);
            this.E = bm.M(10.0f);
            this.I = (getMeasuredWidth() - this.J) - bm.M(16.0f);
            this.r.h((getMeasuredWidth() - bm.M(70.0f)) - this.J, bm.M(30.0f));
            g49Var.d = (getMeasuredWidth() - bm.M(94.0f)) - this.J;
            g49Var.e = bm.M(30.0f);
            this.x = bm.M(13.0f);
            this.F = bm.M(10.0f);
            w();
            if (!z && this.e) {
                return;
            }
            this.e = true;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(56.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMessageObject(pa7 pa7Var) {
        if (this.f != pa7Var) {
            this.h = pa7Var.K1;
            o6a o6aVar = this.r;
            int i = nwb.le;
            int x0 = nwb.x0(null, i, false);
            int x02 = nwb.x0(null, i, false);
            int i2 = nwb.oe;
            o6aVar.f(x0, x02, nwb.x0(null, i2, false), nwb.x0(null, i2, false), nwb.x0(null, nwb.ne, false));
            g49 g49Var = this.s;
            g49Var.a.setColor(-2497813);
            g49Var.b.setColor(-7944712);
            this.f = pa7Var;
            this.e = false;
            requestLayout();
        }
        v();
    }

    @Override
    public final void updateColors() {
        try {
            o6a o6aVar = this.r;
            if (o6aVar != null && this.f != null) {
                int i = nwb.le;
                int x0 = nwb.x0(null, i, false);
                int x02 = nwb.x0(null, i, false);
                int i2 = nwb.oe;
                o6aVar.f(x0, x02, nwb.x0(null, i2, false), nwb.x0(null, i2, false), nwb.x0(null, nwb.ne, false));
                invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void v() {
        g49 g49Var = this.s;
        String T0 = this.f.T0();
        hf4.H(this.h);
        boolean exists = hf4.O(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            ws3.q(i).v(this);
            boolean H = MediaController.z().H(this.f);
            if (H && (!H || !MediaController.z().G())) {
                this.y = (byte) 1;
            } else {
                this.y = (byte) 0;
            }
            g49Var.a(0.0f);
        } else {
            ws3.q(i).a(T0, null, this);
            if (!hf4.H(this.h).U(T0)) {
                this.y = (byte) 2;
                g49Var.a(0.0f);
            } else {
                this.y = (byte) 3;
                Float s = vs5.z().s(T0);
                if (s != null) {
                    g49Var.a(s.floatValue());
                } else {
                    g49Var.a(0.0f);
                }
            }
        }
        w();
    }

    public final void w() {
        int i;
        TextPaint textPaint = this.n;
        pa7 pa7Var = this.f;
        if (pa7Var == null) {
            return;
        }
        o6a o6aVar = this.r;
        if (!o6aVar.e) {
            o6aVar.g(pa7Var.b0);
        }
        if (!MediaController.z().H(this.f)) {
            int i2 = 0;
            while (true) {
                if (i2 < this.f.F0().attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = this.f.F0().attributes.get(i2);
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
        String h0 = bm.h0(i, true, false);
        this.J = (int) Math.ceil(textPaint.measureText(h0));
        this.H = new StaticLayout(h0, textPaint, this.J, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void g(float f) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
