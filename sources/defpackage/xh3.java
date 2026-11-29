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
public final class xh3 extends FrameLayout {
    public yoa E;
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
    public final n9b P;
    public float Q;
    public float R;
    public v49 S;
    public qh3 T;
    public final float U;
    public boolean V;
    public boolean W;
    public boolean a;
    public boolean a0;
    public int b;
    public final mn b0;
    public boolean c;
    public final pj3 c0;
    public boolean d;
    public ow0 e;
    public TLRPC.User f;
    public TLRPC.Chat h;
    public final rc0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final rc0 w;
    public boolean x;
    public final FrameLayout y;

    public xh3(pj3 pj3Var, Context context) {
        super(context);
        boolean z;
        this.c0 = pj3Var;
        this.n = new rc0((wqb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new rc0((wqb) null);
        this.x = true;
        n9b n9bVar = new n9b(null, true);
        this.P = n9bVar;
        this.Q = 1.0f;
        this.R = 1.0f;
        this.U = 1.0f;
        this.b0 = new mn(this, 0L, 350L, r53.h);
        if (pj3Var.b == 1) {
            z = true;
        } else {
            z = false;
        }
        n9bVar.o = z;
        n9bVar.D = true;
        imageReceiver.K0 = true;
        imageReceiver.A1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.O) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, dve.c(-2.0f, -1));
        imageReceiver.q0(hm.L(48.0f) / 2);
        imageReceiver2.q0(hm.L(48.0f) / 2);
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
        yoa yoaVar = new yoa(getContext());
        this.E = yoaVar;
        yoaVar.setTypeface(hm.o());
        this.E.setGravity(17);
        this.E.setTextSize(11);
        this.E.setTextColor(yh3.a(this.c0));
        op7.i(this.E);
        this.E.setMaxLines(1);
        this.y.addView(this.E, dve.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.q0(hm.L(48.0f) / 2);
        this.s.q0(hm.L(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        int i;
        pj3 pj3Var = this.c0;
        Paint paint = pj3Var.I;
        int i2 = pj3Var.b;
        Paint paint2 = pj3Var.H;
        z8b z8bVar = pj3Var.s;
        Drawable drawable = pj3Var.c;
        if (this.G && !z8bVar.J(this.F) && Utilities.x(z8bVar.E(this.F))) {
            float L = f + hm.L(16.0f);
            float L2 = f2 + hm.L(16.0f);
            paint2.setColor(brb.p1(f3, pj3Var.f(brb.Yl)));
            if (i2 == 0) {
                paint.setColor(brb.p1(f3, pj3Var.f(brb.s8)));
            } else {
                paint.setColor(brb.p1(f3, pj3Var.f(brb.M8)));
            }
            canvas.drawCircle(L, L2, hm.L(11.0f), paint);
            canvas.drawCircle(L, L2, hm.L(9.0f), paint2);
            if (i2 == 0) {
                i = brb.s8;
            } else {
                i = brb.M8;
            }
            int f4 = pj3Var.f(i);
            if (f4 != pj3Var.e) {
                pj3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (L - (drawable.getIntrinsicWidth() / 2.0f)), (int) (L2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + L), (int) ((drawable.getIntrinsicHeight() / 2.0f) + L2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float i;
        int i2;
        int i3 = (this.K > f ? 1 : (this.K == f ? 0 : -1));
        pj3 pj3Var = this.c0;
        if (i3 != 0 || this.L != f2 || 0.0f != f3 || this.W != z) {
            this.W = z;
            this.K = f;
            this.L = f2;
            invalidate();
            pj3Var.h.invalidate();
        }
        if (this.O) {
            i = 0.0f;
        } else {
            i = 1.0f - Utilities.i(pj3Var.O / pj3Var.C0, 1.0f, 0.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh3.dispatchDraw(android.graphics.Canvas):void");
    }

    public float getCy() {
        float L = hm.L(26.33f);
        return hm.R1(hm.L(5.0f), (a.getCurrentActionBarHeight() - L) / 2.0f, this.c0.d0) + (hm.R1(hm.L(48.0f), L, this.K) / 2.0f);
    }

    @Override
    public final void invalidate() {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            pj3 pj3Var = this.c0;
            sh3 sh3Var = pj3Var.r;
            if (parent == sh3Var) {
                sh3Var.invalidate();
            } else {
                pj3Var.invalidate();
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
        ow0 ow0Var = this.e;
        if (ow0Var != null) {
            ow0Var.a();
            this.e = null;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.O) {
            i3 = hm.L(70.0f);
        } else {
            i3 = this.c0.N;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(81.0f), 1073741824));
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
                    TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(j));
                    this.f = Y1;
                    this.h = null;
                    user = Y1;
                } else {
                    TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-j));
                    this.h = N0;
                    this.f = null;
                    user = N0;
                }
                if (user != null) {
                    rc0 rc0Var = this.w;
                    rc0Var.o(user);
                    imageReceiver.U(user, rc0Var, null);
                    return;
                }
                return;
            }
            imageReceiver.f();
        }
    }

    public void setDialogId(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh3.setDialogId(long):void");
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        n9b n9bVar = this.P;
        if (z && n9bVar.H == null) {
            n9bVar.H = new v51(this, 1.5f, 5.0f);
        }
        v51 v51Var = n9bVar.H;
        if (v51Var != null) {
            v51Var.c(z);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            pj3 pj3Var = this.c0;
            sh3 sh3Var = pj3Var.r;
            if (parent == sh3Var) {
                sh3Var.invalidate();
            }
            pj3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
