package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
public abstract class xm3 extends FrameLayout implements a38, ag4 {
    public final v43 A0;
    public LinearGradient B0;
    public Matrix C0;
    public Paint D0;
    public boolean E0;
    public final float F0;
    public ValueAnimator G0;
    public final ArrayList H;
    public ValueAnimator H0;
    public final tm3 I;
    public float I0;
    public final tm3 J;
    public ValueAnimator J0;
    public final Paint K;
    public float K0;
    public final Paint L;
    public ValueAnimator L0;
    public final xd1 M;
    public float M0;
    public ns5 N;
    public OvershootInterpolator N0;
    public boolean O;
    public AnimatorSet O0;
    public int P;
    public final mq4 P0;
    public int Q;
    public long Q0;
    public float R;
    public Drawable R0;
    public int S;
    public final ArrayList T;
    public final ArrayList U;
    public final lh3 V;
    public final xh6 W;
    public final bp0 a;
    public final ip a0;
    public final int b;
    public final c6 b0;
    public final Drawable c;
    public final ImageView c0;
    public final sm3 d;
    public final ImageView d0;
    public int e;
    public final nn e0;
    public final int f;
    public final ArrayList f0;
    public float g0;
    public final qm3 h;
    public float h0;
    public final zp3 i0;
    public CharSequence j0;
    public boolean k0;
    public int l0;
    public SpannableStringBuilder m0;
    public vj9 n;
    public ValueAnimator n0;
    public vm3 o0;
    public boolean p0;
    public boolean q0;
    public final qm3 r;
    public float r0;
    public final npb s;
    public int s0;
    public wm3 t0;
    public a u0;
    public ey0 v0;
    public final ArrayList w;
    public float w0;
    public final ArrayList x;
    public final float x0;
    public final ArrayList y;
    public final float y0;
    public final float z0;

    public xm3(Context context, zp3 zp3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new bp0(1, this, d93.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.H = new ArrayList();
        oo3 oo3Var = (oo3) this;
        tm3 tm3Var = new tm3(oo3Var, false);
        this.I = tm3Var;
        tm3 tm3Var2 = new tm3(oo3Var, true);
        this.J = tm3Var2;
        Paint paint = new Paint();
        this.K = new Paint(1);
        this.L = new Paint(1);
        xd1 xd1Var = new xd1(this);
        this.M = xd1Var;
        this.R = -1.0f;
        this.S = -1;
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = -1.0f;
        this.p0 = true;
        this.x0 = 1.0f;
        this.y0 = 0.95f;
        this.z0 = 0.9f;
        this.A0 = new v43((byte) 11);
        this.F0 = 0.3f;
        this.I0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.N0 = new OvershootInterpolator(0.95f);
        mq4 mq4Var = new mq4(this);
        this.P0 = mq4Var;
        this.b = i2;
        this.f = i;
        this.i0 = zp3Var;
        this.w0 = an.M(68.0f);
        this.s = kq7.w1(i).S1();
        qm3 qm3Var = new qm3(oo3Var, context, (byte) 0);
        this.h = qm3Var;
        qm3Var.setPadding(an.M(3.0f), 0, an.M(3.0f), 0);
        qm3Var.setClipToPadding(false);
        qm3Var.setClipChildren(false);
        xd1Var.h = new nm3(oo3Var, (byte) 0);
        wd wdVar = new wd(oo3Var, (byte) 26);
        xd1Var.l = true;
        xd1Var.j = wdVar;
        qm3Var.l(new ts2(oo3Var, (byte) 7));
        lh3 lh3Var = new lh3();
        this.V = lh3Var;
        lh3Var.C = false;
        lh3Var.n(150L);
        lh3Var.m = false;
        qm3Var.setItemAnimator(lh3Var);
        xh6 xh6Var = new xh6(0, false);
        this.W = xh6Var;
        qm3Var.setLayoutManager(xh6Var);
        qm3Var.setOnItemClickListener(new t(oo3Var, (byte) 21));
        qm3Var.setOnItemLongClickListener(new oq2(oo3Var, (byte) 23));
        qm3Var.setAdapter(tm3Var);
        addView(qm3Var, tzg.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        ip ipVar = new ip(getContext(), true, true, false);
        this.a0 = ipVar;
        ipVar.setGravity(3);
        ipVar.setTextColor(getTextLogoColor());
        ipVar.setTypeface(an.o());
        ipVar.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        if (!an.S1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        ipVar.setTextSize(an.M(f));
        ipVar.setImportantForAccessibility(1);
        ipVar.setFocusableInTouchMode(true);
        addView(ipVar, tzg.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.c0 = imageView;
        imageView.setContentDescription(qo6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232815);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, tzg.c(22.0f, 90));
        nn nnVar = new nn(an.M(26.0f), null);
        this.e0 = nnVar;
        nnVar.a = true;
        nnVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.d0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(nnVar);
        addView(imageView2, tzg.c(40.0f, 40));
        c6 c6Var = new c6(oo3Var, context, mq4Var);
        this.b0 = c6Var;
        addView(c6Var, tzg.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(1.0f));
        this.c = getContext().getDrawable(2131232242);
        qm3 qm3Var2 = new qm3(oo3Var, getContext(), (byte) 1);
        this.r = qm3Var2;
        getContext();
        qm3Var2.setLayoutManager(new xh6(0, false));
        qm3Var2.i(new rm3((byte) 0));
        ?? lh3Var2 = new lh3();
        this.d = lh3Var2;
        lh3Var2.C = false;
        lh3Var2.m = false;
        qm3Var2.setItemAnimator(lh3Var2);
        qm3Var2.setAdapter(tm3Var2);
        qm3Var2.setClipChildren(false);
        addView(qm3Var2, tzg.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(ord.u8);
        }
        return f(ord.J8);
    }

    private int getTextLogoColor() {
        return f(ord.Pl);
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        int i;
        this.R = 1.0f - an.V1(1.0f - this.g0, 1.0f, 1.0f - this.h0);
        d();
        float f = this.R;
        if (f == 1.0f) {
            i = 2;
        } else if (f != 0.0f) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.S != i) {
            this.S = i;
            if (i != 1 && this.O) {
                an.h3(new lm3(this, (byte) 0));
            }
            int i2 = this.S;
            qm3 qm3Var = this.r;
            qm3 qm3Var2 = this.h;
            if (i2 == 0) {
                an.e0(qm3Var2, new wo0((byte) 7));
                qm3Var.setVisibility(4);
                qm3Var2.setVisibility(0);
                if (System.currentTimeMillis() >= this.Q0) {
                    this.Q0 = System.currentTimeMillis() + 60000;
                }
            } else {
                int i3 = this.f;
                if (i2 == 1) {
                    ArrayList arrayList = this.U;
                    arrayList.clear();
                    int i4 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.y;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        if (((um3) arrayList2.get(i4)).c != mfe.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((um3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    qm3Var.setVisibility(4);
                    qm3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    qm3Var.setVisibility(0);
                    qm3Var2.setVisibility(4);
                    this.W.g1(0, 0);
                    xr7 xr7Var = kq7.w1(i3).S1().K;
                    an.r(xr7Var);
                    xr7Var.run();
                    ey0 ey0Var = this.v0;
                    if (ey0Var != null) {
                        ey0Var.a();
                        this.v0 = null;
                    }
                }
            }
            invalidate();
        }
        invalidate();
    }

    public final void c() {
        int M0;
        xh6 xh6Var = this.W;
        int M02 = xh6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        npb npbVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = xh6Var.M0() + 9) < arrayList.size() && npbVar.D(0, ((um3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!npbVar.z) {
                    return;
                }
            } else if (!npbVar.p) {
                return;
            }
            npbVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = x0h.a(Math.min(this.R, this.h0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        int i4 = 8;
        ip ipVar = this.a0;
        if (ipVar != null) {
            ipVar.setAlpha(f3);
            if (f3 > 0.0f) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            ipVar.setVisibility(i3);
        }
        ImageView imageView = this.c0;
        if (imageView != null) {
            imageView.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
        }
        ImageView imageView2 = this.d0;
        if (imageView2 != null) {
            imageView2.setAlpha(f4);
            if (f4 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
        }
        c6 c6Var = this.b0;
        if (c6Var != null) {
            c6Var.setAlpha(a);
            if (a > 0.0f) {
                i4 = 0;
            }
            c6Var.setVisibility(i4);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        if (i == e38.E5 && this.p0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            an.h3(new lm3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xm3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final wm3 e(long j) {
        qm3 qm3Var;
        if (this.S == 2) {
            qm3Var = this.r;
        } else {
            qm3Var = this.h;
        }
        for (int i = 0; i < qm3Var.getChildCount(); i++) {
            View childAt = qm3Var.getChildAt(i);
            if (childAt instanceof wm3) {
                wm3 wm3Var = (wm3) childAt;
                if (wm3Var.I == j) {
                    return wm3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        zp3 zp3Var = this.i0;
        if (zp3Var != null && zp3Var.getResourceProvider() != null) {
            return zp3Var.getThemedColor(i);
        }
        return ord.v0(null, i, false);
    }

    public final boolean g() {
        int i = this.S;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public float getCollapsedProgress() {
        return this.R;
    }

    public float getOverScrollCoef() {
        return this.x0;
    }

    public ns5 getPremiumHint() {
        return this.N;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(mfe.h(this.f).n));
        this.i0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, vpb.a(this.r), false);
    }

    public final void i(wm3 wm3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.L0) == null || !valueAnimator.isRunning()) && wm3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = wm3Var.J;
            npb npbVar = this.s;
            if (z2 && !npbVar.I()) {
                if (!kq7.w1(this.f).r5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (npbVar.J(wm3Var.I) || npbVar.L(wm3Var.I)) {
                TL_stories.PeerStories x = npbVar.x(wm3Var.I);
                long j = wm3Var.I;
                ey0 ey0Var = this.v0;
                if (ey0Var != null) {
                    ey0Var.a();
                    this.v0 = null;
                }
                zi2 zi2Var = new zi2(this, wm3Var, j, (byte) 21);
                if (z) {
                    zi2Var.run();
                    return;
                }
                ey0 n = dqb.n(x, zi2Var);
                wm3Var.e = n;
                this.v0 = n;
                if (n != null) {
                    npbVar.g0(wm3Var.I, true);
                }
            }
        }
    }

    public final void j(long j) {
        krd krdVar;
        wm3 wm3Var;
        xz n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        zp3 zp3Var = this.i0;
        int i2 = this.f;
        if (i == 0 && (n = kq7.w1(i2).S1().n()) != null && n.a(i2, 1)) {
            zp3Var.showDialog(new kh6(n.b(), this.f, null, getContext(), this.i0));
            return;
        }
        int i3 = 0;
        while (true) {
            qm3 qm3Var = this.h;
            krdVar = null;
            if (i3 < qm3Var.getChildCount()) {
                wm3Var = (wm3) qm3Var.getChildAt(i3);
                if (i == 0) {
                    if (wm3Var.J) {
                        break;
                    }
                    i3++;
                } else if (wm3Var.I == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                wm3Var = null;
                break;
            }
        }
        if (wm3Var == null) {
            return;
        }
        if (i != 0) {
            if (zp3Var != null) {
                krdVar = zp3Var.getResourceProvider();
            }
            krd krdVar2 = krdVar;
            df dfVar = new df(3, krdVar2, getContext());
            dfVar.r(500L);
            kq7.w1(i2).S1().j(j, new b9e(this, dfVar, j, wm3Var, (byte) 2), true, krdVar2);
            return;
        }
        lvb.D(zp3Var.getParentActivity(), i2).R(hvb.c(wm3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((um3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            xh6 xh6Var = this.W;
            if (i < xh6Var.H0()) {
                xh6Var.g1(i, 0);
                return true;
            } else if (i > xh6Var.L0()) {
                xh6Var.h1(i, 0, true);
                return true;
            }
        }
        return false;
    }

    public final void l(boolean z, float f) {
        boolean z2;
        float f2;
        float f3;
        if (this.g0 != f) {
            this.g0 = f;
            b();
            if (f > this.F0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 != this.E0) {
                this.E0 = z2;
                AnimatorSet animatorSet = this.O0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    this.O0.cancel();
                    this.O0 = null;
                }
                float f4 = 1.0f;
                if (z) {
                    float f5 = this.h0;
                    if (z2) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f2);
                    this.G0 = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final xm3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            xm3 xm3Var = this.b;
                            switch (b) {
                                case 0:
                                    xm3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    xm3Var.b();
                                    return;
                                case 1:
                                    xm3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    xm3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    xm3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    xm3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.G0.setInterpolator(d93.h);
                    float f6 = this.g0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.J0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final xm3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            xm3 xm3Var = this.b;
                            switch (b) {
                                case 0:
                                    xm3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    xm3Var.b();
                                    return;
                                case 1:
                                    xm3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    xm3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    xm3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    xm3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.J0.setDuration(100L);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.O0 = animatorSet2;
                    animatorSet2.addListener(new a8((byte) 27, this, z2));
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.G0);
                    arrayList.add(this.J0);
                    if (this.E0) {
                        this.O0.setDuration(1000L);
                        float f7 = this.h0;
                        if (!z2) {
                            f4 = 0.0f;
                        }
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(f7, f4);
                        this.H0 = ofFloat3;
                        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final xm3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                xm3 xm3Var = this.b;
                                switch (b) {
                                    case 0:
                                        xm3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        xm3Var.b();
                                        return;
                                    case 1:
                                        xm3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        xm3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        xm3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        xm3Var.invalidate();
                                        return;
                                }
                            }
                        });
                        OvershootInterpolator overshootInterpolator = new OvershootInterpolator(this.y0);
                        this.N0 = overshootInterpolator;
                        this.H0.setInterpolator(overshootInterpolator);
                        this.H0.setDuration(750L);
                        arrayList.add(this.H0);
                    } else {
                        float f8 = this.h0;
                        if (!z2) {
                            f4 = 0.0f;
                        }
                        this.L0 = ValueAnimator.ofFloat(f8, f4);
                        this.L0.setInterpolator(new OvershootInterpolator(this.z0));
                        this.L0.setDuration(350L);
                        this.L0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final xm3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                xm3 xm3Var = this.b;
                                switch (b) {
                                    case 0:
                                        xm3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        xm3Var.b();
                                        return;
                                    case 1:
                                        xm3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        xm3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        xm3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        xm3Var.invalidate();
                                        return;
                                }
                            }
                        });
                        arrayList.add(this.L0);
                    }
                    this.O0.playTogether(arrayList);
                    this.O0.start();
                    return;
                }
                if (!z2) {
                    f4 = 0.0f;
                }
                this.h0 = f4;
                b();
                an.e0(this.h, new wo0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = mfe.h(this.f).n;
        npb npbVar = this.s;
        if (!npbVar.K(j)) {
            if (!npbVar.I() || npbVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        ns5 ns5Var = this.N;
        if (ns5Var == null) {
            ns5 ns5Var2 = new ns5(getContext(), 1);
            ns5Var2.i(f(ord.oj));
            ns5Var2.r(true);
            ns5Var2.O = Layout.Alignment.ALIGN_CENTER;
            ns5Var2.p(0.0f, 29.0f);
            this.N = ns5Var2;
            SpannableStringBuilder S2 = an.S2(qo6.N0("StoriesPremiumHint2").replace('\n', ' '), ord.pj, 0, new lm3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) S2.getSpans(0, S2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                S2.setSpan(new ice(an.o()), S2.getSpanStart(clickableSpanArr[0]), S2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            ns5 ns5Var3 = this.N;
            ns5Var3.h = ns5.a(S2, ns5Var3.getTextPaint());
            this.N.v(S2);
            this.N.setPadding(an.M(8.0f), an.M(24.0f), an.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.N, tzg.e(-1, 150, 51));
            }
            ns5Var = this.N;
        }
        if (ns5Var != null) {
            if (ns5Var.c0) {
                oz0.APP_ERROR.a();
            }
            this.N.y();
        }
    }

    public final void o() {
        dd5 dd5Var = dqb.b;
        if (dd5Var != null) {
            dd5Var.d(ord.v0(null, ord.Uk, false), ord.v0(null, ord.Vk, false), 0, 0);
        }
        dd5 dd5Var2 = dqb.c;
        if (dd5Var2 != null) {
            dd5Var2.d(ord.v0(null, ord.Wk, false), ord.v0(null, ord.Xk, false), 0, 0);
        }
        dd5[] dd5VarArr = dqb.a;
        dd5 dd5Var3 = dd5VarArr[0];
        if (dd5Var3 != null) {
            dd5Var3.d(ord.v0(null, ord.Sk, false), ord.v0(null, ord.Tk, false), 0, 0);
        }
        dd5 dd5Var4 = dd5VarArr[1];
        if (dd5Var4 != null) {
            dd5Var4.d(ord.v0(null, ord.Qk, false), ord.v0(null, ord.Rk, false), 0, 0);
        }
        if (dqb.d != null) {
            int v0 = ord.v0(null, ord.gk, false);
            int v02 = ord.v0(null, ord.k7, false);
            dqb.d.d(gr2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.a0.setTextColor(getTextLogoColor());
        c6 c6Var = this.b0;
        if (c6Var != null) {
            c6Var.c();
        }
        this.c0.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        an.e0(this.h, new mm3(textColor, (byte) 0));
        an.e0(this.r, new wo0((byte) 9));
        try {
            nn nnVar = this.e0;
            if (nnVar != null) {
                nnVar.k(Integer.valueOf(f(ord.ii)));
            }
            ImageView imageView = this.d0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        e38.f(this.f).b(this, e38.E5);
        mq4 mq4Var = this.P0;
        mq4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) mq4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.e0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.f).n(this, e38.E5);
        mq4 mq4Var = this.P0;
        mq4Var.a = false;
        ((AnimatorSet) mq4Var.d).cancel();
        ey0 ey0Var = this.v0;
        if (ey0Var != null) {
            ey0Var.a();
            this.v0 = null;
        }
        this.e0.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (!an.S1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        this.a0.setTextSize(an.M(f));
        this.Q = an.M(70.0f);
        an.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(89.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.S == 2) {
            int size = this.H.size();
            int M = an.M((size * 26.33f) - (Math.max(0, size - 1) * 16.0f));
            qm3 qm3Var = this.r;
            int x = (int) (qm3Var.getX() + M);
            int y = (int) (qm3Var.getY() + qm3Var.getHeight());
            xd1 xd1Var = this.M;
            xd1Var.getClass();
            RectF rectF = an.P;
            rectF.set((int) qm3Var.getX(), (int) qm3Var.getY(), x, y);
            xd1Var.i = false;
            xd1Var.c = 0;
            xd1Var.a(rectF);
            if (xd1Var.b(motionEvent)) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p(boolean z, boolean z2) {
        ArrayList arrayList;
        boolean z3;
        ArrayList arrayList2;
        String G;
        boolean z4;
        boolean z5;
        boolean z6;
        String M0;
        if ((this.S == 1 || this.r0 != 0.0f) && !z2) {
            this.O = true;
            return;
        }
        ArrayList arrayList3 = this.w;
        arrayList3.clear();
        ArrayList arrayList4 = this.y;
        arrayList3.addAll(arrayList4);
        ArrayList arrayList5 = this.x;
        arrayList5.clear();
        ArrayList arrayList6 = this.H;
        arrayList5.addAll(arrayList6);
        arrayList4.clear();
        int i = this.b;
        int i2 = this.f;
        npb npbVar = this.s;
        if (i != 1) {
            arrayList4.add(new um3(mfe.h(i2).e()));
            arrayList = npbVar.g;
        } else {
            arrayList = npbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = dm3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != mfe.h(i2).e()) {
                arrayList4.add(new um3(n));
            }
        }
        int size = arrayList4.size();
        if (!npbVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(npbVar.C(z3), size));
        this.j0 = null;
        boolean H = npbVar.H();
        ip ipVar = this.a0;
        if (H) {
            arrayList2 = arrayList4;
            if (npbVar.L(mfe.h(i2).e())) {
                String M02 = qo6.M0(2131743249, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.m0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        efe efeVar = new efe();
                        spannableStringBuilder.setSpan(efeVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        efeVar.a = ipVar;
                        efeVar.n = true;
                        this.m0 = spannableStringBuilder;
                    }
                    this.j0 = spannableStringBuilder;
                } else {
                    this.j0 = M02;
                }
            } else {
                if (this.w0 < an.M(50.0f)) {
                    M0 = null;
                } else {
                    M0 = qo6.M0(2131747935, null);
                }
                this.j0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.w0 < an.M(50.0f)) {
                G = null;
            } else {
                G = qo6.G(max, "Stories", new Object[0]);
            }
            this.j0 = G;
        }
        if (!this.k0) {
            CharSequence charSequence = this.j0;
            if (z && !qo6.a0) {
                z6 = true;
            } else {
                z6 = false;
            }
            z4 = true;
            ipVar.c(charSequence, z6, true);
        } else {
            z4 = true;
        }
        if (TextUtils.isEmpty(this.j0) && !this.k0) {
            z5 = false;
        } else {
            z5 = z4;
        }
        this.a.a(z5, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((um3) arrayList2.get(i4)).c != mfe.h(i2).n || m()) {
                arrayList6.add((um3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        qm3 qm3Var = this.h;
        qm3 qm3Var2 = this.r;
        if (z) {
            if (this.S == 2) {
                qm3Var2.setItemAnimator(this.d);
                qm3Var.setItemAnimator(null);
            } else {
                qm3Var.setItemAnimator(this.V);
                qm3Var2.setItemAnimator(null);
            }
        } else {
            qm3Var.setItemAnimator(null);
            qm3Var2.setItemAnimator(null);
        }
        this.I.E(arrayList3, arrayList2);
        this.J.E(arrayList5, arrayList6);
        arrayList3.clear();
        invalidate();
    }

    public void setActionBar(a aVar) {
        this.u0 = aVar;
    }

    public void setClipTop(int i) {
        if (i < 0) {
            i = 0;
        }
        if (this.P != i) {
            this.P = i;
            invalidate();
        }
    }

    public void setMenuItemsOffset(float f) {
        this.w0 = f;
    }

    public void setOverscroll(float f) {
        this.r0 = f / an.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        ns5 ns5Var = this.N;
        if (ns5Var != null) {
            ns5Var.setTranslationY(f);
        }
    }

    @Override
    public final void e0(float f, int i) {
    }
}
