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
public abstract class yg3 extends FrameLayout implements ap7, b94 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final ug3 F;
    public float F0;
    public final ug3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final bb1 J;
    public float J0;
    public jh5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final si4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final ic3 S;
    public final a66 T;
    public final hn U;
    public final c6 V;
    public final ImageView W;
    public final fm0 a;
    public final ImageView a0;
    public final int b;
    public final tl b0;
    public final Drawable c;
    public final ArrayList c0;
    public final tg3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final dk3 f0;
    public CharSequence g0;
    public final sg3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public wg3 l0;
    public boolean m0;
    public o49 n;
    public boolean n0;
    public float o0;
    public int p0;
    public xg3 q0;
    public final sg3 r;
    public a r0;
    public final s8b s;
    public pv0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final o03 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public yg3(Context context, dk3 dk3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new fm0(1, this, t43.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        ri3 ri3Var = (ri3) this;
        ug3 ug3Var = new ug3(ri3Var, false);
        this.F = ug3Var;
        ug3 ug3Var2 = new ug3(ri3Var, true);
        this.G = ug3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        bb1 bb1Var = new bb1(this);
        this.J = bb1Var;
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
        this.x0 = new o03((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        si4 si4Var = new si4(this);
        this.M0 = si4Var;
        this.b = i2;
        this.f = i;
        this.f0 = dk3Var;
        this.t0 = gl.M(68.0f);
        this.s = ce7.s1(i).O1();
        sg3 sg3Var = new sg3(ri3Var, context, (byte) 0);
        this.h = sg3Var;
        sg3Var.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        sg3Var.setClipToPadding(false);
        sg3Var.setClipChildren(false);
        bb1Var.h = new pg3(ri3Var, (byte) 0);
        jc jcVar = new jc(ri3Var, (byte) 27);
        bb1Var.l = true;
        bb1Var.j = jcVar;
        sg3Var.j(new cp2(ri3Var, (byte) 5));
        ic3 ic3Var = new ic3();
        this.S = ic3Var;
        ic3Var.C = false;
        ic3Var.n(150L);
        ic3Var.m = false;
        sg3Var.setItemAnimator(ic3Var);
        a66 a66Var = new a66(0, false);
        this.T = a66Var;
        sg3Var.setLayoutManager(a66Var);
        sg3Var.setOnItemClickListener(new u(ri3Var, (byte) 20));
        sg3Var.setOnItemLongClickListener(new qt2(ri3Var, (byte) 22));
        sg3Var.setAdapter(ug3Var);
        addView(sg3Var, que.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        hn hnVar = new hn(getContext(), true, true, false);
        this.U = hnVar;
        hnVar.setGravity(3);
        hnVar.setTextColor(getTextLogoColor());
        hnVar.setTypeface(gl.o());
        hnVar.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        if (!gl.P1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        hnVar.setTextSize(gl.M(f));
        hnVar.setImportantForAccessibility(1);
        hnVar.setFocusableInTouchMode(true);
        addView(hnVar, que.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(sc6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232802);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, que.c(22.0f, 90));
        tl tlVar = new tl(gl.M(26.0f), null);
        this.b0 = tlVar;
        tlVar.a = true;
        tlVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(tlVar);
        addView(imageView2, que.c(40.0f, 40));
        c6 c6Var = new c6(ri3Var, context, si4Var);
        this.V = c6Var;
        addView(c6Var, que.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(1.0f));
        this.c = getContext().getDrawable(2131232235);
        sg3 sg3Var2 = new sg3(ri3Var, getContext(), (byte) 1);
        this.r = sg3Var2;
        getContext();
        sg3Var2.setLayoutManager(new a66(0, false));
        sg3Var2.i(new dr1((byte) 1));
        ?? ic3Var2 = new ic3();
        this.d = ic3Var2;
        ic3Var2.C = false;
        ic3Var2.m = false;
        sg3Var2.setItemAnimator(ic3Var2);
        sg3Var2.setAdapter(ug3Var2);
        sg3Var2.setClipChildren(false);
        addView(sg3Var2, que.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(pqb.A8);
        }
        return f(pqb.P8);
    }

    private int getTextLogoColor() {
        return f(pqb.Xl);
    }

    public final void b() {
        int i;
        this.O = 1.0f - gl.S1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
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
                gl.d3(new ng3(this, (byte) 0));
            }
            int i2 = this.P;
            sg3 sg3Var = this.r;
            sg3 sg3Var2 = this.h;
            if (i2 == 0) {
                gl.e0(sg3Var2, new bm0((byte) 7));
                sg3Var.setVisibility(4);
                sg3Var2.setVisibility(0);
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
                        if (((vg3) arrayList2.get(i4)).c != pdc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((vg3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    sg3Var.setVisibility(4);
                    sg3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    sg3Var.setVisibility(0);
                    sg3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    vf7 vf7Var = ce7.s1(i3).O1().K;
                    gl.r(vf7Var);
                    vf7Var.run();
                    pv0 pv0Var = this.s0;
                    if (pv0Var != null) {
                        pv0Var.a();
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
        a66 a66Var = this.T;
        int M02 = a66Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        s8b s8bVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = a66Var.M0() + 9) < arrayList.size() && s8bVar.D(0, ((vg3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!s8bVar.z) {
                    return;
                }
            } else if (!s8bVar.p) {
                return;
            }
            s8bVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = bwe.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        int i4 = 8;
        hn hnVar = this.U;
        if (hnVar != null) {
            hnVar.setAlpha(f3);
            if (f3 > 0.0f) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            hnVar.setVisibility(i3);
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
        if (i == ep7.y5 && this.m0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            gl.d3(new ng3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final xg3 e(long j) {
        sg3 sg3Var;
        if (this.P == 2) {
            sg3Var = this.r;
        } else {
            sg3Var = this.h;
        }
        for (int i = 0; i < sg3Var.getChildCount(); i++) {
            View childAt = sg3Var.getChildAt(i);
            if (childAt instanceof xg3) {
                xg3 xg3Var = (xg3) childAt;
                if (xg3Var.F == j) {
                    return xg3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        dk3 dk3Var = this.f0;
        if (dk3Var != null && dk3Var.getResourceProvider() != null) {
            return dk3Var.getThemedColor(i);
        }
        return pqb.w0(null, i, false);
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

    public jh5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(pdc.h(this.f).n));
        this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, a9b.a(this.r), false);
    }

    public final void i(xg3 xg3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.I0) == null || !valueAnimator.isRunning()) && xg3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = xg3Var.G;
            s8b s8bVar = this.s;
            if (z2 && !s8bVar.I()) {
                if (!ce7.s1(this.f).k5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (s8bVar.J(xg3Var.F) || s8bVar.L(xg3Var.F)) {
                TL_stories.PeerStories x = s8bVar.x(xg3Var.F);
                long j = xg3Var.F;
                pv0 pv0Var = this.s0;
                if (pv0Var != null) {
                    pv0Var.a();
                    this.s0 = null;
                }
                df2 df2Var = new df2(this, xg3Var, j, (byte) 20);
                if (z) {
                    df2Var.run();
                    return;
                }
                pv0 n = i9b.n(x, df2Var);
                xg3Var.e = n;
                this.s0 = n;
                if (n != null) {
                    s8bVar.g0(xg3Var.F, true);
                }
            }
        }
    }

    public final void j(long j) {
        kqb kqbVar;
        xg3 xg3Var;
        wx n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        dk3 dk3Var = this.f0;
        int i2 = this.f;
        if (i == 0 && (n = ce7.s1(i2).O1().n()) != null && n.a(i2, 1)) {
            dk3Var.showDialog(new o56(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i3 = 0;
        while (true) {
            sg3 sg3Var = this.h;
            kqbVar = null;
            if (i3 < sg3Var.getChildCount()) {
                xg3Var = (xg3) sg3Var.getChildAt(i3);
                if (i == 0) {
                    if (xg3Var.G) {
                        break;
                    }
                    i3++;
                } else if (xg3Var.F == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                xg3Var = null;
                break;
            }
        }
        if (xg3Var == null) {
            return;
        }
        if (i != 0) {
            if (dk3Var != null) {
                kqbVar = dk3Var.getResourceProvider();
            }
            kqb kqbVar2 = kqbVar;
            hd hdVar = new hd(3, kqbVar2, getContext());
            hdVar.q(500L);
            ce7.s1(i2).O1().j(j, new i7c(this, hdVar, j, xg3Var, (byte) 2), true, kqbVar2);
            return;
        }
        jeb.D(dk3Var.getParentActivity(), i2).R(eeb.c(xg3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((vg3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            a66 a66Var = this.T;
            if (i < a66Var.H0()) {
                a66Var.g1(i, 0);
                return true;
            } else if (i > a66Var.L0()) {
                a66Var.h1(i, 0, true);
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
                        public final yg3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            yg3 yg3Var = this.b;
                            switch (b) {
                                case 0:
                                    yg3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yg3Var.b();
                                    return;
                                case 1:
                                    yg3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    yg3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    yg3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yg3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.D0.setInterpolator(t43.h);
                    float f6 = this.d0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.G0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final yg3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            yg3 yg3Var = this.b;
                            switch (b) {
                                case 0:
                                    yg3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yg3Var.b();
                                    return;
                                case 1:
                                    yg3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    yg3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    yg3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yg3Var.invalidate();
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
                            public final yg3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                yg3 yg3Var = this.b;
                                switch (b) {
                                    case 0:
                                        yg3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yg3Var.b();
                                        return;
                                    case 1:
                                        yg3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        yg3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        yg3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yg3Var.invalidate();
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
                            public final yg3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                yg3 yg3Var = this.b;
                                switch (b) {
                                    case 0:
                                        yg3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yg3Var.b();
                                        return;
                                    case 1:
                                        yg3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        yg3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        yg3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yg3Var.invalidate();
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
                gl.e0(this.h, new bm0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = pdc.h(this.f).n;
        s8b s8bVar = this.s;
        if (!s8bVar.K(j)) {
            if (!s8bVar.I() || s8bVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        jh5 jh5Var = this.K;
        if (jh5Var == null) {
            jh5 jh5Var2 = new jh5(getContext(), 1);
            jh5Var2.i(f(pqb.wj));
            jh5Var2.q(true);
            jh5Var2.L = Layout.Alignment.ALIGN_CENTER;
            jh5Var2.o(0.0f, 29.0f);
            this.K = jh5Var2;
            SpannableStringBuilder O2 = gl.O2(sc6.N0("StoriesPremiumHint2").replace('\n', ' '), pqb.xj, 0, new ng3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) O2.getSpans(0, O2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                O2.setSpan(new qac(gl.o()), O2.getSpanStart(clickableSpanArr[0]), O2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            jh5 jh5Var3 = this.K;
            jh5Var3.h = jh5.a(O2, jh5Var3.getTextPaint());
            this.K.u(O2);
            this.K.setPadding(gl.M(8.0f), gl.M(24.0f), gl.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, que.e(-1, 150, 51));
            }
            jh5Var = this.K;
        }
        if (jh5Var != null) {
            if (jh5Var.W) {
                yw0.APP_ERROR.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        l25 l25Var = i9b.b;
        if (l25Var != null) {
            l25Var.d(pqb.w0(null, pqb.cl, false), pqb.w0(null, pqb.dl, false), 0, 0);
        }
        l25 l25Var2 = i9b.c;
        if (l25Var2 != null) {
            l25Var2.d(pqb.w0(null, pqb.el, false), pqb.w0(null, pqb.fl, false), 0, 0);
        }
        l25[] l25VarArr = i9b.a;
        l25 l25Var3 = l25VarArr[0];
        if (l25Var3 != null) {
            l25Var3.d(pqb.w0(null, pqb.al, false), pqb.w0(null, pqb.bl, false), 0, 0);
        }
        l25 l25Var4 = l25VarArr[1];
        if (l25Var4 != null) {
            l25Var4.d(pqb.w0(null, pqb.Yk, false), pqb.w0(null, pqb.Zk, false), 0, 0);
        }
        if (i9b.d != null) {
            int w0 = pqb.w0(null, pqb.ok, false);
            int w02 = pqb.w0(null, pqb.q7, false);
            i9b.d.d(en2.f(0.25f, w0, w02), w02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.b();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        gl.e0(this.h, new og3(textColor, (byte) 0));
        gl.e0(this.r, new bm0((byte) 9));
        try {
            tl tlVar = this.b0;
            if (tlVar != null) {
                tlVar.k(Integer.valueOf(f(pqb.qi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        ep7.f(this.f).b(this, ep7.y5);
        si4 si4Var = this.M0;
        si4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) si4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.f).n(this, ep7.y5);
        si4 si4Var = this.M0;
        si4Var.a = false;
        ((AnimatorSet) si4Var.d).cancel();
        pv0 pv0Var = this.s0;
        if (pv0Var != null) {
            pv0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (!gl.P1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        this.U.setTextSize(gl.M(f));
        this.N = gl.M(70.0f);
        gl.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(89.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int size = this.E.size();
            int M = gl.M((size * 26.33f) - (Math.max(0, size - 1) * 16.0f));
            sg3 sg3Var = this.r;
            int x = (int) (sg3Var.getX() + M);
            int y = (int) (sg3Var.getY() + sg3Var.getHeight());
            bb1 bb1Var = this.J;
            bb1Var.getClass();
            RectF rectF = gl.P;
            rectF.set((int) sg3Var.getX(), (int) sg3Var.getY(), x, y);
            bb1Var.i = false;
            bb1Var.c = 0;
            bb1Var.a(rectF);
            if (bb1Var.b(motionEvent)) {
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
        s8b s8bVar = this.s;
        if (i != 1) {
            arrayList4.add(new vg3(pdc.h(i2).e()));
            arrayList = s8bVar.g;
        } else {
            arrayList = s8bVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = fg3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != pdc.h(i2).e()) {
                arrayList4.add(new vg3(n));
            }
        }
        int size = arrayList4.size();
        if (!s8bVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(s8bVar.C(z3), size));
        this.g0 = null;
        boolean H = s8bVar.H();
        hn hnVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (s8bVar.L(pdc.h(i2).e())) {
                String M02 = sc6.M0(2131743447, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        hdc hdcVar = new hdc();
                        spannableStringBuilder.setSpan(hdcVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        hdcVar.a = hnVar;
                        hdcVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M02;
                }
            } else {
                if (this.t0 < gl.M(50.0f)) {
                    M0 = null;
                } else {
                    M0 = sc6.M0(2131748047, null);
                }
                this.g0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.t0 < gl.M(50.0f)) {
                G = null;
            } else {
                G = sc6.G(max, "Stories", new Object[0]);
            }
            this.g0 = G;
        }
        if (!this.h0) {
            CharSequence charSequence = this.g0;
            if (z && !sc6.a0) {
                z6 = true;
            } else {
                z6 = false;
            }
            z4 = true;
            hnVar.c(charSequence, z6, true);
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
            if (((vg3) arrayList2.get(i4)).c != pdc.h(i2).n || m()) {
                arrayList6.add((vg3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        sg3 sg3Var = this.h;
        sg3 sg3Var2 = this.r;
        if (z) {
            if (this.P == 2) {
                sg3Var2.setItemAnimator(this.d);
                sg3Var.setItemAnimator(null);
            } else {
                sg3Var.setItemAnimator(this.S);
                sg3Var2.setItemAnimator(null);
            }
        } else {
            sg3Var.setItemAnimator(null);
            sg3Var2.setItemAnimator(null);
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
        this.o0 = f / gl.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        jh5 jh5Var = this.K;
        if (jh5Var != null) {
            jh5Var.setTranslationY(f);
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 1) {
            d();
        }
    }

    @Override
    public final void v0(float f, int i) {
    }
}
