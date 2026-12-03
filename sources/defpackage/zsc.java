package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
public final class zsc extends FrameLayout {
    public final nl7 E;
    public int F;
    public int G;
    public short H;
    public int I;
    public float J;
    public boolean K;
    private final Path L;
    public int M;
    public int N;
    public ValueAnimator O;
    public ValueAnimator P;
    public AnimatorSet Q;
    public final AnimatorSet R;
    public boolean S;
    public volatile boolean T;
    public final mpc U;
    public final boolean V;
    public int W;
    public final Drawable a;
    public final Drawable b;
    public final nl7 c;
    public final nl7 d;
    public final Drawable e;
    public final Drawable f;
    public final nl7 h;
    public final nl7 n;
    public final Drawable r;
    public final Drawable s;
    public final nl7 w;
    public final nl7 x;
    public final nl7 y;

    public zsc(Activity activity, boolean z, mpc mpcVar) {
        super(activity);
        Drawable nl7Var;
        Drawable nl7Var2;
        Drawable nl7Var3;
        Drawable nl7Var4;
        Drawable nl7Var5;
        Drawable nl7Var6;
        this.F = 0;
        this.G = 0;
        this.H = (short) 0;
        this.I = 0;
        this.J = 0.0f;
        this.K = false;
        this.L = new Path();
        this.M = 0;
        this.N = 0;
        this.S = false;
        this.T = false;
        this.U = mpcVar;
        this.V = hc6.e(512);
        if (z) {
            nl7Var = new ysc();
        } else {
            nl7Var = new nl7(true, -4958504, -8304404, -14637865, -12612630);
        }
        this.a = nl7Var;
        if (z) {
            nl7Var2 = new ysc();
        } else {
            nl7Var2 = new nl7(true, -12224791, -12879119, -16207709, -15226140);
        }
        this.b = nl7Var2;
        nl7 nl7Var7 = new nl7(true, -16275028, -16270749, -5649306, -10833593);
        this.c = nl7Var7;
        nl7 nl7Var8 = new nl7(true, -1545896, -1613425, -2387892, -2198984);
        this.d = nl7Var8;
        if (z) {
            nl7Var3 = new ysc();
        } else {
            nl7Var3 = new nl7(true, -5818672, -9819171, -15755831, -14124319);
        }
        this.e = nl7Var3;
        if (z) {
            nl7Var4 = new ysc();
        } else {
            nl7Var4 = new nl7(true, -13803306, -13866273, -16738923, -16608823);
        }
        this.f = nl7Var4;
        nl7 nl7Var9 = new nl7(true, -16741490, -16673972, -7357129, -13525721);
        this.h = nl7Var9;
        nl7 nl7Var10 = new nl7(true, -1949911, -1691537, -3705322, -2663914);
        this.n = nl7Var10;
        if (z) {
            nl7Var5 = new ysc();
        } else {
            nl7Var5 = new nl7(true, -2726657, -7186179, -13778695, -11034113);
        }
        this.r = nl7Var5;
        if (z) {
            nl7Var6 = new ysc();
        } else {
            nl7Var6 = new nl7(true, -11170817, -10507265, -16458548, -14105857);
        }
        this.s = nl7Var6;
        nl7 nl7Var11 = new nl7(true, -16723243, -16129415, -3674272, -9578153);
        this.w = nl7Var11;
        nl7 nl7Var12 = new nl7(true, -34714, -32091, -85931, -29103);
        this.x = nl7Var12;
        nl7 nl7Var13 = new nl7(true, -16723243, -16129415, -3674272, -9578153);
        this.y = nl7Var13;
        nl7 nl7Var14 = new nl7(true, -16741490, -16673972, -7357129, -13525721);
        this.E = nl7Var14;
        nl7Var3.setBounds(0, 0, 80, 80);
        nl7Var4.setBounds(0, 0, 80, 80);
        nl7Var9.setBounds(0, 0, 80, 80);
        nl7Var10.setBounds(0, 0, 80, 80);
        nl7Var5.setBounds(0, 0, 80, 80);
        nl7Var6.setBounds(0, 0, 80, 80);
        nl7Var11.setBounds(0, 0, 80, 80);
        nl7Var12.setBounds(0, 0, 80, 80);
        Drawable[] drawableArr = {nl7Var, nl7Var2, nl7Var7, nl7Var8, nl7Var3, nl7Var4, nl7Var9, nl7Var10, nl7Var5, nl7Var6, nl7Var11, nl7Var12, nl7Var13, nl7Var14};
        for (int i = 0; i < 14; i++) {
            Drawable drawable = drawableArr[i];
            if (drawable instanceof nl7) {
                ((nl7) drawable).T = true;
            }
        }
        setWillNotDraw(false);
        setLayerType(2, null);
        AnimatorSet animatorSet = new AnimatorSet();
        this.R = animatorSet;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 360);
        ofInt.addUpdateListener(new apc(this, mpcVar, (byte) 2));
        ofInt.setRepeatCount(-1);
        ofInt.setRepeatMode(1);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.playTogether(ofInt);
        animatorSet.setDuration(12000L);
        if (this.V) {
            animatorSet.start();
        }
        if (this.W != 1) {
            this.W = 1;
            this.G = 255;
            ValueAnimator ofInt2 = ValueAnimator.ofInt(255, 0, 255);
            this.O = ofInt2;
            ofInt2.addUpdateListener(new xsc(this, (byte) 3));
            this.O.setRepeatCount(-1);
            this.O.setRepeatMode(1);
            this.O.setInterpolator(new LinearInterpolator());
            this.O.setDuration(12000L);
            if (this.V) {
                this.O.start();
            }
        }
    }

    public final void a() {
        if (this.S) {
            this.S = false;
            AnimatorSet animatorSet = this.R;
            if (animatorSet.isPaused()) {
                animatorSet.resume();
            }
            AnimatorSet animatorSet2 = this.Q;
            if (animatorSet2 != null && animatorSet2.isPaused()) {
                this.Q.resume();
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        long j;
        int i3 = this.W;
        if (i3 != 2 && i3 != 3) {
            this.W = 2;
            ValueAnimator valueAnimator = this.O;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                this.O.cancel();
                this.O = null;
            }
            this.M = i;
            this.N = i2;
            Point point = pl.q;
            int i4 = point.x - i;
            int i5 = i4 * i4;
            int i6 = ((point.y + pl.m) + pl.n) - i2;
            int i7 = i6 * i6;
            double sqrt = Math.sqrt(i5 + i7);
            int i8 = i * i;
            double sqrt2 = Math.sqrt(i7 + i8);
            int i9 = i2 * i2;
            double max = Math.max(Math.max(Math.max(sqrt, sqrt2), Math.sqrt(i8 + i9)), Math.sqrt(i5 + i9));
            this.K = true;
            this.U.e = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, (float) max);
            ofFloat.addUpdateListener(new xsc(this, (byte) 1));
            ofFloat.addListener(new kfb(this, (byte) 24));
            if (z) {
                j = 400;
            } else {
                j = 0;
            }
            ofFloat.setDuration(j);
            ofFloat.start();
        }
    }

    public final void c() {
        if (this.Q != null) {
            return;
        }
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.O.cancel();
            this.O = null;
        }
        this.H = (short) 255;
        this.Q = new AnimatorSet();
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255, 255, 255, 0);
        ofInt.addUpdateListener(new xsc(this, (byte) 4));
        ofInt.setRepeatCount(-1);
        ofInt.setRepeatMode(1);
        ValueAnimator ofInt2 = ValueAnimator.ofInt(0, 0, 255, 0, 0);
        ofInt2.addUpdateListener(new xsc(this, (byte) 5));
        ofInt2.setRepeatCount(-1);
        ofInt2.setRepeatMode(1);
        this.Q.playTogether(ofInt2, ofInt);
        this.Q.setInterpolator(new LinearInterpolator());
        this.Q.setDuration(24000L);
        if (this.V) {
            this.Q.start();
        } else {
            this.G = 0;
            this.F = 0;
        }
        invalidate();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.R;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.Q;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            return;
        }
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        canvas.save();
        float sqrt = ((float) Math.sqrt((height * width) + (width * width))) / Math.min(height, width);
        canvas.scale(sqrt, sqrt, width, height);
        canvas.rotate(this.U.h, width, height);
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) this.U.a.b).drawColor(0, mode);
        ((Canvas) this.U.b.b).drawColor(0, mode);
        short s = this.H;
        if (s != 0 && this.I != 255) {
            nl7 nl7Var = this.c;
            nl7Var.x = s;
            this.w.x = s;
            this.h.x = s;
            nl7Var.draw(canvas);
            this.w.draw((Canvas) this.U.a.b);
            this.h.draw((Canvas) this.U.b.b);
        }
        int i = this.G;
        if (i != 0 && this.I != 255) {
            this.b.setAlpha(i);
            this.f.setAlpha(this.G);
            this.s.setAlpha(this.G);
            this.b.draw(canvas);
            this.f.draw((Canvas) this.U.b.b);
            this.s.draw((Canvas) this.U.a.b);
        }
        int i2 = this.F;
        if (i2 != 0 && this.I != 255) {
            this.a.setAlpha(i2);
            this.e.setAlpha(this.F);
            this.r.setAlpha(this.F);
            this.a.draw(canvas);
            this.e.draw((Canvas) this.U.b.b);
            this.r.draw((Canvas) this.U.a.b);
        }
        int i3 = this.I;
        if (i3 != 0) {
            nl7 nl7Var2 = this.d;
            nl7Var2.x = i3;
            this.n.x = i3;
            this.x.x = i3;
            nl7Var2.draw(canvas);
            this.n.draw((Canvas) this.U.b.b);
            this.x.draw((Canvas) this.U.a.b);
        }
        canvas.restore();
        if (this.K) {
            this.L.rewind();
            float f = this.J;
            Path.Direction direction = Path.Direction.CW;
            this.L.addCircle(this.M, this.N, f, direction);
            canvas.clipPath(this.L);
            Objects.requireNonNull(this.U);
            Objects.requireNonNull(this.U);
            canvas.scale(1.12f, 1.12f, width, height);
            nl7 nl7Var3 = this.c;
            nl7Var3.x = 255;
            nl7Var3.draw(canvas);
            this.L.rewind();
            this.L.addCircle(this.M / 4.0f, this.N / 4.0f, this.J / 4.0f, direction);
            ((Canvas) this.U.c.b).drawColor(0, mode);
            ((Canvas) this.U.c.b).save();
            ((Canvas) this.U.c.b).clipPath(this.L);
            nl7 nl7Var4 = this.y;
            nl7Var4.x = 255;
            nl7Var4.draw((Canvas) this.U.c.b);
            ((Canvas) this.U.c.b).restore();
            ((Canvas) this.U.d.b).drawColor(0, mode);
            ((Canvas) this.U.d.b).save();
            ((Canvas) this.U.d.b).clipPath(this.L);
            nl7 nl7Var5 = this.E;
            nl7Var5.x = 255;
            nl7Var5.draw((Canvas) this.U.d.b);
            ((Canvas) this.U.d.b).restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.c.setBounds(0, 0, getWidth(), getHeight());
        this.d.setBounds(0, 0, getWidth(), getHeight());
        this.b.setBounds(0, 0, getWidth(), getHeight());
        this.a.setBounds(0, 0, getWidth(), getHeight());
        this.y.setBounds(0, 0, getWidth() / 4, getHeight() / 4);
        this.E.setBounds(0, 0, getWidth() / 4, getHeight() / 4);
        int width = getWidth();
        int height = getHeight();
        mpc mpcVar = this.U;
        mpcVar.f = width;
        mpcVar.g = height;
        int i5 = width / 4;
        int i6 = height / 4;
        mpcVar.c = new rp(i5, i6);
        rp rpVar = new rp(i5, i6);
        mpcVar.d = rpVar;
        ((Paint) rpVar.a).setAlpha(180);
    }
}
