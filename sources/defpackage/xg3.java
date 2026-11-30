package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class xg3 extends FrameLayout {
    public qoa E;
    public long F;
    public boolean G;
    public boolean H;
    public boolean I;
    public long J;
    public float K;
    public float L;
    public float M;
    public float N;
    public boolean O;
    public final f9b P;
    public float Q;
    public float R;
    public o49 S;
    public qg3 T;
    public final float U;
    public boolean V;
    public boolean W;
    public boolean a;
    public boolean a0;
    public int b;
    public final lm b0;
    public boolean c;
    public final ri3 c0;
    public boolean d;
    public pv0 e;
    public TLRPC.User f;
    public TLRPC.Chat h;
    public final rb0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final rb0 w;
    public boolean x;
    public final FrameLayout y;

    public xg3(ri3 ri3Var, Context context) {
        super(context);
        boolean z;
        this.c0 = ri3Var;
        this.n = new rb0((kqb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new rb0((kqb) null);
        this.x = true;
        f9b f9bVar = new f9b(null, true);
        this.P = f9bVar;
        this.Q = 1.0f;
        this.R = 1.0f;
        this.U = 1.0f;
        this.b0 = new lm(this, 0L, 350L, t43.h);
        if (ri3Var.b == 1) {
            z = true;
        } else {
            z = false;
        }
        f9bVar.o = z;
        f9bVar.D = true;
        imageReceiver.K0 = true;
        imageReceiver.A1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.O) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, que.c(-2.0f, -1));
        imageReceiver.q0(gl.M(48.0f) / 2);
        imageReceiver2.q0(gl.M(48.0f) / 2);
    }

    public void setClipInParent(boolean z) {
        if (getParent() != null) {
            ((ViewGroup) getParent()).setClipChildren(z);
        }
        if (getParent() != null && getParent().getParent() != null && getParent().getParent().getParent() != null) {
            ((ViewGroup) getParent().getParent().getParent()).setClipChildren(z);
        }
    }

    public final void b() {
        int textColor;
        qoa qoaVar = new qoa(getContext());
        this.E = qoaVar;
        qoaVar.setTypeface(gl.o());
        this.E.setGravity(17);
        this.E.setTextSize(11);
        qoa qoaVar2 = this.E;
        textColor = this.c0.getTextColor();
        qoaVar2.setTextColor(textColor);
        ep7.i(this.E);
        this.E.setMaxLines(1);
        this.y.addView(this.E, que.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.q0(gl.M(48.0f) / 2);
        this.s.q0(gl.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        int i;
        ri3 ri3Var = this.c0;
        Paint paint = ri3Var.I;
        int i2 = ri3Var.b;
        Paint paint2 = ri3Var.H;
        s8b s8bVar = ri3Var.s;
        Drawable drawable = ri3Var.c;
        if (this.G && !s8bVar.J(this.F) && Utilities.x(s8bVar.E(this.F))) {
            float M = f + gl.M(16.0f);
            float M2 = f2 + gl.M(16.0f);
            paint2.setColor(pqb.p1(f3, ri3Var.f(pqb.Yl)));
            if (i2 == 0) {
                paint.setColor(pqb.p1(f3, ri3Var.f(pqb.s8)));
            } else {
                paint.setColor(pqb.p1(f3, ri3Var.f(pqb.M8)));
            }
            canvas.drawCircle(M, M2, gl.M(11.0f), paint);
            canvas.drawCircle(M, M2, gl.M(9.0f), paint2);
            if (i2 == 0) {
                i = pqb.s8;
            } else {
                i = pqb.M8;
            }
            int f4 = ri3Var.f(i);
            if (f4 != ri3Var.e) {
                ri3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (M - (drawable.getIntrinsicWidth() / 2.0f)), (int) (M2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + M), (int) ((drawable.getIntrinsicHeight() / 2.0f) + M2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float i;
        int i2;
        int i3 = (this.K > f ? 1 : (this.K == f ? 0 : -1));
        ri3 ri3Var = this.c0;
        if (i3 != 0 || this.L != f2 || 0.0f != f3 || this.W != z) {
            this.W = z;
            this.K = f;
            this.L = f2;
            invalidate();
            ri3Var.h.invalidate();
        }
        if (this.O) {
            i = 0.0f;
        } else {
            i = 1.0f - Utilities.i(ri3Var.O / ri3Var.C0, 1.0f, 0.0f);
        }
        this.R = i;
        float f4 = i * this.Q;
        FrameLayout frameLayout = this.y;
        frameLayout.setAlpha(f4);
        if (f4 > 0.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        frameLayout.setVisibility(i2);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg3.dispatchDraw(android.graphics.Canvas):void");
    }

    public float getCy() {
        float M = gl.M(26.33f);
        return gl.S1(gl.M(5.0f), (a.getCurrentActionBarHeight() - M) / 2.0f, this.c0.d0) + (gl.S1(gl.M(48.0f), M, this.K) / 2.0f);
    }

    @Override
    public final void invalidate() {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            ri3 ri3Var = this.c0;
            sg3 sg3Var = ri3Var.r;
            if (parent == sg3Var) {
                sg3Var.invalidate();
            } else {
                ri3Var.invalidate();
            }
        }
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.I();
        this.s.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.K();
        this.s.K();
        this.P.g();
        pv0 pv0Var = this.e;
        if (pv0Var != null) {
            pv0Var.a();
            this.e = null;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.O) {
            i3 = gl.M(70.0f);
        } else {
            i3 = this.c0.N;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(81.0f), 1073741824));
    }

    public void setCrossfadeTo(long j) {
        boolean z;
        TLRPC.User user;
        if (this.J != j) {
            this.J = j;
            if (j != -1) {
                z = true;
            } else {
                z = false;
            }
            this.I = z;
            ImageReceiver imageReceiver = this.s;
            if (z) {
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i2 = this.c0.f;
                if (i > 0) {
                    TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(j));
                    this.f = X1;
                    this.h = null;
                    user = X1;
                } else {
                    TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-j));
                    this.h = M0;
                    this.f = null;
                    user = M0;
                }
                if (user != null) {
                    rb0 rb0Var = this.w;
                    rb0Var.o(user);
                    imageReceiver.U(user, rb0Var, null);
                    return;
                }
                return;
            }
            imageReceiver.f();
        }
    }

    public void setDialogId(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg3.setDialogId(long):void");
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        f9b f9bVar = this.P;
        if (z && f9bVar.H == null) {
            f9bVar.H = new w41(this, 1.5f, 5.0f);
        }
        w41 w41Var = f9bVar.H;
        if (w41Var != null) {
            w41Var.c(z);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            ri3 ri3Var = this.c0;
            sg3 sg3Var = ri3Var.r;
            if (parent == sg3Var) {
                sg3Var.invalidate();
            }
            ri3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
