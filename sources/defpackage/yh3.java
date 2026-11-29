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
public abstract class yh3 extends FrameLayout implements kp7, v94 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final uh3 F;
    public float F0;
    public final uh3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final bc1 J;
    public float J0;
    public ei5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final bj4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final hd3 S;
    public final v66 T;
    public final jo U;
    public final c6 V;
    public final ImageView W;
    public final fn0 a;
    public final ImageView a0;
    public final int b;
    public final um b0;
    public final Drawable c;
    public final ArrayList c0;
    public final th3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final bl3 f0;
    public CharSequence g0;
    public final sh3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public wh3 l0;
    public boolean m0;
    public v49 n;
    public boolean n0;
    public float o0;
    public int p0;
    public xh3 q0;
    public final sh3 r;
    public a r0;
    public final z8b s;
    public ow0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final k13 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public yh3(Context context, bl3 bl3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new fn0(1, this, r53.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        pj3 pj3Var = (pj3) this;
        uh3 uh3Var = new uh3(pj3Var, false);
        this.F = uh3Var;
        uh3 uh3Var2 = new uh3(pj3Var, true);
        this.G = uh3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        bc1 bc1Var = new bc1(this);
        this.J = bc1Var;
        this.O = -1.0f;
        this.P = -1;
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = -1.0f;
        this.m0 = true;
        this.u0 = 1.0f;
        this.v0 = 0.95f;
        this.w0 = 0.9f;
        this.x0 = new k13((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        bj4 bj4Var = new bj4(this);
        this.M0 = bj4Var;
        this.b = i2;
        this.f = i;
        this.f0 = bl3Var;
        this.t0 = hm.L(68.0f);
        this.s = ye7.t1(i).P1();
        sh3 sh3Var = new sh3(pj3Var, context, (byte) 0);
        this.h = sh3Var;
        sh3Var.setPadding(hm.L(3.0f), 0, hm.L(3.0f), 0);
        sh3Var.setClipToPadding(false);
        sh3Var.setClipChildren(false);
        bc1Var.h = new ph3(pj3Var, (byte) 0);
        kd kdVar = new kd(pj3Var, (byte) 27);
        bc1Var.l = true;
        bc1Var.j = kdVar;
        sh3Var.j(new wp2(pj3Var, (byte) 6));
        hd3 hd3Var = new hd3();
        this.S = hd3Var;
        hd3Var.C = false;
        hd3Var.n(150L);
        hd3Var.m = false;
        sh3Var.setItemAnimator(hd3Var);
        v66 v66Var = new v66(0, false);
        this.T = v66Var;
        sh3Var.setLayoutManager(v66Var);
        sh3Var.setOnItemClickListener(new u(pj3Var, (byte) 21));
        sh3Var.setOnItemLongClickListener(new uh2(pj3Var, (byte) 24));
        sh3Var.setAdapter(uh3Var);
        addView(sh3Var, dve.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        jo joVar = new jo(getContext(), true, true, false);
        this.U = joVar;
        joVar.setGravity(3);
        joVar.setTextColor(getTextLogoColor());
        joVar.setTypeface(hm.o());
        joVar.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        if (!hm.O1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        joVar.setTextSize(hm.L(f));
        joVar.setImportantForAccessibility(1);
        joVar.setFocusableInTouchMode(true);
        addView(joVar, dve.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(nd6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232800);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, dve.c(22.0f, 90));
        um umVar = new um(hm.L(26.0f), null);
        this.b0 = umVar;
        umVar.a = true;
        umVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(umVar);
        addView(imageView2, dve.c(40.0f, 40));
        c6 c6Var = new c6(pj3Var, context, bj4Var);
        this.V = c6Var;
        addView(c6Var, dve.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.L(1.0f));
        this.c = getContext().getDrawable(2131232233);
        sh3 sh3Var2 = new sh3(pj3Var, getContext(), (byte) 1);
        this.r = sh3Var2;
        getContext();
        sh3Var2.setLayoutManager(new v66(0, false));
        sh3Var2.i(new bs1((byte) 1));
        ?? hd3Var2 = new hd3();
        this.d = hd3Var2;
        hd3Var2.C = false;
        hd3Var2.m = false;
        sh3Var2.setItemAnimator(hd3Var2);
        sh3Var2.setAdapter(uh3Var2);
        sh3Var2.setClipChildren(false);
        addView(sh3Var2, dve.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public static int a(pj3 pj3Var) {
        return pj3Var.getTextColor();
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(brb.A8);
        }
        return f(brb.P8);
    }

    private int getTextLogoColor() {
        return f(brb.Xl);
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        int i;
        this.O = 1.0f - hm.R1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
        d();
        float f = this.O;
        if (f == 1.0f) {
            i = 2;
        } else if (f != 0.0f) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.P != i) {
            this.P = i;
            if (i != 1 && this.L) {
                hm.c3(new nh3(this, (byte) 0));
            }
            int i2 = this.P;
            sh3 sh3Var = this.r;
            sh3 sh3Var2 = this.h;
            if (i2 == 0) {
                hm.d0(sh3Var2, new bn0((byte) 7));
                sh3Var.setVisibility(4);
                sh3Var2.setVisibility(0);
                if (System.currentTimeMillis() >= this.N0) {
                    this.N0 = System.currentTimeMillis() + 60000;
                }
            } else {
                int i3 = this.f;
                if (i2 == 1) {
                    ArrayList arrayList = this.R;
                    arrayList.clear();
                    int i4 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.y;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        if (((vh3) arrayList2.get(i4)).c != aec.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((vh3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    sh3Var.setVisibility(4);
                    sh3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    sh3Var.setVisibility(0);
                    sh3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    rg7 rg7Var = ye7.t1(i3).P1().K;
                    hm.r(rg7Var);
                    rg7Var.run();
                    ow0 ow0Var = this.s0;
                    if (ow0Var != null) {
                        ow0Var.a();
                        this.s0 = null;
                    }
                }
            }
            invalidate();
        }
        invalidate();
    }

    public final void c() {
        int M0;
        v66 v66Var = this.T;
        int M02 = v66Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        z8b z8bVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = v66Var.M0() + 9) < arrayList.size() && z8bVar.D(0, ((vh3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!z8bVar.z) {
                    return;
                }
            } else if (!z8bVar.p) {
                return;
            }
            z8bVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = owe.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        int i4 = 8;
        jo joVar = this.U;
        if (joVar != null) {
            joVar.setAlpha(f3);
            if (f3 > 0.0f) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            joVar.setVisibility(i3);
        }
        ImageView imageView = this.W;
        if (imageView != null) {
            imageView.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
        }
        ImageView imageView2 = this.a0;
        if (imageView2 != null) {
            imageView2.setAlpha(f4);
            if (f4 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
        }
        c6 c6Var = this.V;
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
        if (i == op7.y5 && this.m0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            hm.c3(new nh3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final xh3 e(long j) {
        sh3 sh3Var;
        if (this.P == 2) {
            sh3Var = this.r;
        } else {
            sh3Var = this.h;
        }
        for (int i = 0; i < sh3Var.getChildCount(); i++) {
            View childAt = sh3Var.getChildAt(i);
            if (childAt instanceof xh3) {
                xh3 xh3Var = (xh3) childAt;
                if (xh3Var.F == j) {
                    return xh3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        bl3 bl3Var = this.f0;
        if (bl3Var != null && bl3Var.getResourceProvider() != null) {
            return bl3Var.getThemedColor(i);
        }
        return brb.w0(null, i, false);
    }

    public final boolean g() {
        int i = this.P;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public float getCollapsedProgress() {
        return this.O;
    }

    public float getOverScrollCoef() {
        return this.u0;
    }

    public ei5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(aec.h(this.f).n));
        this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, i9b.a(this.r), false);
    }

    public final void i(xh3 xh3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.I0) == null || !valueAnimator.isRunning()) && xh3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = xh3Var.G;
            z8b z8bVar = this.s;
            if (z2 && !z8bVar.I()) {
                if (!ye7.t1(this.f).l5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (z8bVar.J(xh3Var.F) || z8bVar.L(xh3Var.F)) {
                TL_stories.PeerStories x = z8bVar.x(xh3Var.F);
                long j = xh3Var.F;
                ow0 ow0Var = this.s0;
                if (ow0Var != null) {
                    ow0Var.a();
                    this.s0 = null;
                }
                ag2 ag2Var = new ag2(this, xh3Var, j, (byte) 20);
                if (z) {
                    ag2Var.run();
                    return;
                }
                ow0 n = q9b.n(x, ag2Var);
                xh3Var.e = n;
                this.s0 = n;
                if (n != null) {
                    z8bVar.g0(xh3Var.F, true);
                }
            }
        }
    }

    public final void j(long j) {
        wqb wqbVar;
        xh3 xh3Var;
        xy n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        bl3 bl3Var = this.f0;
        int i2 = this.f;
        if (i == 0 && (n = ye7.t1(i2).P1().n()) != null && n.a(i2, 1)) {
            bl3Var.showDialog(new j66(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i3 = 0;
        while (true) {
            sh3 sh3Var = this.h;
            wqbVar = null;
            if (i3 < sh3Var.getChildCount()) {
                xh3Var = (xh3) sh3Var.getChildAt(i3);
                if (i == 0) {
                    if (xh3Var.G) {
                        break;
                    }
                    i3++;
                } else if (xh3Var.F == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                xh3Var = null;
                break;
            }
        }
        if (xh3Var == null) {
            return;
        }
        if (i != 0) {
            if (bl3Var != null) {
                wqbVar = bl3Var.getResourceProvider();
            }
            wqb wqbVar2 = wqbVar;
            ie ieVar = new ie(3, wqbVar2, getContext());
            ieVar.q(500L);
            ye7.t1(i2).P1().j(j, new s7c(this, ieVar, j, xh3Var, (byte) 2), true, wqbVar2);
            return;
        }
        seb.D(bl3Var.getParentActivity(), i2).R(neb.c(xh3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((vh3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            v66 v66Var = this.T;
            if (i < v66Var.H0()) {
                v66Var.g1(i, 0);
                return true;
            } else if (i > v66Var.L0()) {
                v66Var.h1(i, 0, true);
                return true;
            }
        }
        return false;
    }

    public final void l(boolean z, float f) {
        boolean z2;
        float f2;
        float f3;
        if (this.d0 != f) {
            this.d0 = f;
            b();
            if (f > this.C0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 != this.B0) {
                this.B0 = z2;
                AnimatorSet animatorSet = this.L0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    this.L0.cancel();
                    this.L0 = null;
                }
                float f4 = 1.0f;
                if (z) {
                    float f5 = this.e0;
                    if (z2) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f2);
                    this.D0 = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final yh3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            yh3 yh3Var = this.b;
                            switch (b) {
                                case 0:
                                    yh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yh3Var.b();
                                    return;
                                case 1:
                                    yh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    yh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    yh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yh3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.D0.setInterpolator(r53.h);
                    float f6 = this.d0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.G0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final yh3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            yh3 yh3Var = this.b;
                            switch (b) {
                                case 0:
                                    yh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yh3Var.b();
                                    return;
                                case 1:
                                    yh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    yh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    yh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yh3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.G0.setDuration(100L);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.L0 = animatorSet2;
                    animatorSet2.addListener(new y7((byte) 28, this, z2));
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.D0);
                    arrayList.add(this.G0);
                    if (this.B0) {
                        this.L0.setDuration(1000L);
                        float f7 = this.e0;
                        if (!z2) {
                            f4 = 0.0f;
                        }
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(f7, f4);
                        this.E0 = ofFloat3;
                        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final yh3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                yh3 yh3Var = this.b;
                                switch (b) {
                                    case 0:
                                        yh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yh3Var.b();
                                        return;
                                    case 1:
                                        yh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        yh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        yh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yh3Var.invalidate();
                                        return;
                                }
                            }
                        });
                        OvershootInterpolator overshootInterpolator = new OvershootInterpolator(this.v0);
                        this.K0 = overshootInterpolator;
                        this.E0.setInterpolator(overshootInterpolator);
                        this.E0.setDuration(750L);
                        arrayList.add(this.E0);
                    } else {
                        float f8 = this.e0;
                        if (!z2) {
                            f4 = 0.0f;
                        }
                        this.I0 = ValueAnimator.ofFloat(f8, f4);
                        this.I0.setInterpolator(new OvershootInterpolator(this.w0));
                        this.I0.setDuration(350L);
                        this.I0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final yh3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                yh3 yh3Var = this.b;
                                switch (b) {
                                    case 0:
                                        yh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yh3Var.b();
                                        return;
                                    case 1:
                                        yh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        yh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        yh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yh3Var.invalidate();
                                        return;
                                }
                            }
                        });
                        arrayList.add(this.I0);
                    }
                    this.L0.playTogether(arrayList);
                    this.L0.start();
                    return;
                }
                if (!z2) {
                    f4 = 0.0f;
                }
                this.e0 = f4;
                b();
                hm.d0(this.h, new bn0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = aec.h(this.f).n;
        z8b z8bVar = this.s;
        if (!z8bVar.K(j)) {
            if (!z8bVar.I() || z8bVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        ei5 ei5Var = this.K;
        if (ei5Var == null) {
            ei5 ei5Var2 = new ei5(getContext(), 1);
            ei5Var2.i(f(brb.wj));
            ei5Var2.q(true);
            ei5Var2.L = Layout.Alignment.ALIGN_CENTER;
            ei5Var2.o(0.0f, 29.0f);
            this.K = ei5Var2;
            SpannableStringBuilder N2 = hm.N2(nd6.N0("StoriesPremiumHint2").replace('\n', ' '), brb.xj, 0, new nh3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) N2.getSpans(0, N2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                N2.setSpan(new bbc(hm.o()), N2.getSpanStart(clickableSpanArr[0]), N2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            ei5 ei5Var3 = this.K;
            ei5Var3.h = ei5.a(N2, ei5Var3.getTextPaint());
            this.K.u(N2);
            this.K.setPadding(hm.L(8.0f), hm.L(24.0f), hm.L(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, dve.e(-1, 150, 51));
            }
            ei5Var = this.K;
        }
        if (ei5Var != null) {
            if (ei5Var.W) {
                xx0.APP_ERROR.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        g35 g35Var = q9b.b;
        if (g35Var != null) {
            g35Var.d(brb.w0(null, brb.cl, false), brb.w0(null, brb.dl, false), 0, 0);
        }
        g35 g35Var2 = q9b.c;
        if (g35Var2 != null) {
            g35Var2.d(brb.w0(null, brb.el, false), brb.w0(null, brb.fl, false), 0, 0);
        }
        g35[] g35VarArr = q9b.a;
        g35 g35Var3 = g35VarArr[0];
        if (g35Var3 != null) {
            g35Var3.d(brb.w0(null, brb.al, false), brb.w0(null, brb.bl, false), 0, 0);
        }
        g35 g35Var4 = g35VarArr[1];
        if (g35Var4 != null) {
            g35Var4.d(brb.w0(null, brb.Yk, false), brb.w0(null, brb.Zk, false), 0, 0);
        }
        if (q9b.d != null) {
            int w0 = brb.w0(null, brb.ok, false);
            int w02 = brb.w0(null, brb.q7, false);
            q9b.d.d(co2.f(0.25f, w0, w02), w02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.b();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        hm.d0(this.h, new oh3(textColor, (byte) 0));
        hm.d0(this.r, new bn0((byte) 9));
        try {
            um umVar = this.b0;
            if (umVar != null) {
                umVar.k(Integer.valueOf(f(brb.qi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        op7.f(this.f).b(this, op7.y5);
        bj4 bj4Var = this.M0;
        bj4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) bj4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.f).n(this, op7.y5);
        bj4 bj4Var = this.M0;
        bj4Var.a = false;
        ((AnimatorSet) bj4Var.d).cancel();
        ow0 ow0Var = this.s0;
        if (ow0Var != null) {
            ow0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (!hm.O1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        this.U.setTextSize(hm.L(f));
        this.N = hm.L(70.0f);
        hm.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(89.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int size = this.E.size();
            int L = hm.L((size * 26.33f) - (Math.max(0, size - 1) * 16.0f));
            sh3 sh3Var = this.r;
            int x = (int) (sh3Var.getX() + L);
            int y = (int) (sh3Var.getY() + sh3Var.getHeight());
            bc1 bc1Var = this.J;
            bc1Var.getClass();
            RectF rectF = hm.P;
            rectF.set((int) sh3Var.getX(), (int) sh3Var.getY(), x, y);
            bc1Var.i = false;
            bc1Var.c = 0;
            bc1Var.a(rectF);
            if (bc1Var.b(motionEvent)) {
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
        if ((this.P == 1 || this.o0 != 0.0f) && !z2) {
            this.L = true;
            return;
        }
        ArrayList arrayList3 = this.w;
        arrayList3.clear();
        ArrayList arrayList4 = this.y;
        arrayList3.addAll(arrayList4);
        ArrayList arrayList5 = this.x;
        arrayList5.clear();
        ArrayList arrayList6 = this.E;
        arrayList5.addAll(arrayList6);
        arrayList4.clear();
        int i = this.b;
        int i2 = this.f;
        z8b z8bVar = this.s;
        if (i != 1) {
            arrayList4.add(new vh3(aec.h(i2).e()));
            arrayList = z8bVar.g;
        } else {
            arrayList = z8bVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = fh3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != aec.h(i2).e()) {
                arrayList4.add(new vh3(n));
            }
        }
        int size = arrayList4.size();
        if (!z8bVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(z8bVar.C(z3), size));
        this.g0 = null;
        boolean H = z8bVar.H();
        jo joVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (z8bVar.L(aec.h(i2).e())) {
                String M02 = nd6.M0(2131743423, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        sdc sdcVar = new sdc();
                        spannableStringBuilder.setSpan(sdcVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        sdcVar.a = joVar;
                        sdcVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M02;
                }
            } else {
                if (this.t0 < hm.L(50.0f)) {
                    M0 = null;
                } else {
                    M0 = nd6.M0(2131748023, null);
                }
                this.g0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.t0 < hm.L(50.0f)) {
                G = null;
            } else {
                G = nd6.G(max, "Stories", new Object[0]);
            }
            this.g0 = G;
        }
        if (!this.h0) {
            CharSequence charSequence = this.g0;
            if (z && !nd6.a0) {
                z6 = true;
            } else {
                z6 = false;
            }
            z4 = true;
            joVar.c(charSequence, z6, true);
        } else {
            z4 = true;
        }
        if (TextUtils.isEmpty(this.g0) && !this.h0) {
            z5 = false;
        } else {
            z5 = z4;
        }
        this.a.a(z5, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((vh3) arrayList2.get(i4)).c != aec.h(i2).n || m()) {
                arrayList6.add((vh3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        sh3 sh3Var = this.h;
        sh3 sh3Var2 = this.r;
        if (z) {
            if (this.P == 2) {
                sh3Var2.setItemAnimator(this.d);
                sh3Var.setItemAnimator(null);
            } else {
                sh3Var.setItemAnimator(this.S);
                sh3Var2.setItemAnimator(null);
            }
        } else {
            sh3Var.setItemAnimator(null);
            sh3Var2.setItemAnimator(null);
        }
        this.F.E(arrayList3, arrayList2);
        this.G.E(arrayList5, arrayList6);
        arrayList3.clear();
        invalidate();
    }

    public void setActionBar(a aVar) {
        this.r0 = aVar;
    }

    public void setClipTop(int i) {
        if (i < 0) {
            i = 0;
        }
        if (this.M != i) {
            this.M = i;
            invalidate();
        }
    }

    public void setMenuItemsOffset(float f) {
        this.t0 = f;
    }

    public void setOverscroll(float f) {
        this.o0 = f / hm.L(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        ei5 ei5Var = this.K;
        if (ei5Var != null) {
            ei5Var.setTranslationY(f);
        }
    }

    @Override
    public final void X(float f, int i) {
    }
}
