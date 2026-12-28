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
import org.telegram.ui.ActionBar.a;
public abstract class zj3 extends FrameLayout implements uv7, kc4 {
    public final a23 A0;
    public LinearGradient B0;
    public Matrix C0;
    public Paint D0;
    public boolean E0;
    public final float F0;
    public ValueAnimator G0;
    public final ArrayList H;
    public ValueAnimator H0;
    public final vj3 I;
    public float I0;
    public final vj3 J;
    public ValueAnimator J0;
    public final Paint K;
    public float K0;
    public final Paint L;
    public ValueAnimator L0;
    public final pc1 M;
    public float M0;
    public ym5 N;
    public OvershootInterpolator N0;
    public boolean O;
    public AnimatorSet O0;
    public int P;
    public final sm4 P0;
    public int Q;
    public long Q0;
    public float R;
    public Drawable R0;
    public int S;
    public final ArrayList T;
    public final ArrayList U;
    public final qe3 V;
    public final tb6 W;
    public final fo0 a;
    public final vo a0;
    public final int b;
    public final b6 b0;
    public final Drawable c;
    public final ImageView c0;
    public final uj3 d;
    public final ImageView d0;
    public int e;
    public final an e0;
    public final int f;
    public final ArrayList f0;
    public float g0;
    public final sj3 h;
    public float h0;
    public final zm3 i0;
    public CharSequence j0;
    public boolean k0;
    public int l0;
    public SpannableStringBuilder m0;
    public ua9 n;
    public ValueAnimator n0;
    public xj3 o0;
    public boolean p0;
    public boolean q0;
    public final sj3 r;
    public float r0;
    public final deb s;
    public int s0;
    public yj3 t0;
    public a u0;
    public ex0 v0;
    public final ArrayList w;
    public float w0;
    public final ArrayList x;
    public final float x0;
    public final ArrayList y;
    public final float y0;
    public final float z0;

    public zj3(Context context, zm3 zm3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new fo0(1, this, h63.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.H = new ArrayList();
        ql3 ql3Var = (ql3) this;
        vj3 vj3Var = new vj3(ql3Var, false);
        this.I = vj3Var;
        vj3 vj3Var2 = new vj3(ql3Var, true);
        this.J = vj3Var2;
        Paint paint = new Paint();
        this.K = new Paint(1);
        this.L = new Paint(1);
        pc1 pc1Var = new pc1(this);
        this.M = pc1Var;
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
        this.A0 = new a23((byte) 11);
        this.F0 = 0.3f;
        this.I0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.N0 = new OvershootInterpolator(0.95f);
        sm4 sm4Var = new sm4(this);
        this.P0 = sm4Var;
        this.b = i2;
        this.f = i;
        this.i0 = zm3Var;
        this.w0 = nm.M(68.0f);
        this.s = gj7.w1(i).S1();
        sj3 sj3Var = new sj3(ql3Var, context, (byte) 0);
        this.h = sj3Var;
        sj3Var.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        sj3Var.setClipToPadding(false);
        sj3Var.setClipChildren(false);
        pc1Var.h = new pj3(ql3Var, (byte) 0);
        sd sdVar = new sd(ql3Var, (byte) 26);
        pc1Var.l = true;
        pc1Var.j = sdVar;
        sj3Var.l(new eq2(ql3Var, (byte) 7));
        qe3 qe3Var = new qe3();
        this.V = qe3Var;
        qe3Var.C = false;
        qe3Var.n(150L);
        qe3Var.m = false;
        sj3Var.setItemAnimator(qe3Var);
        tb6 tb6Var = new tb6(0, false);
        this.W = tb6Var;
        sj3Var.setLayoutManager(tb6Var);
        sj3Var.setOnItemClickListener(new t(ql3Var, (byte) 21));
        sj3Var.setOnItemLongClickListener(new zn2(ql3Var, (byte) 23));
        sj3Var.setAdapter(vj3Var);
        addView(sj3Var, nqh.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        vo voVar = new vo(getContext(), true, true, false);
        this.a0 = voVar;
        voVar.setGravity(3);
        voVar.setTextColor(getTextLogoColor());
        voVar.setTypeface(nm.o());
        voVar.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        if (!nm.S1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        voVar.setTextSize(nm.M(f));
        voVar.setImportantForAccessibility(1);
        voVar.setFocusableInTouchMode(true);
        addView(voVar, nqh.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.c0 = imageView;
        imageView.setContentDescription(ki6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232815);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, nqh.c(22.0f, 90));
        an anVar = new an(nm.M(26.0f), null);
        this.e0 = anVar;
        anVar.a = true;
        anVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.d0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(anVar);
        addView(imageView2, nqh.c(40.0f, 40));
        b6 b6Var = new b6(ql3Var, context, sm4Var);
        this.b0 = b6Var;
        addView(b6Var, nqh.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(1.0f));
        this.c = getContext().getDrawable(2131232242);
        sj3 sj3Var2 = new sj3(ql3Var, getContext(), (byte) 1);
        this.r = sj3Var2;
        getContext();
        sj3Var2.setLayoutManager(new tb6(0, false));
        sj3Var2.i(new tj3((byte) 0));
        ?? qe3Var2 = new qe3();
        this.d = qe3Var2;
        qe3Var2.C = false;
        qe3Var2.m = false;
        sj3Var2.setItemAnimator(qe3Var2);
        sj3Var2.setAdapter(vj3Var2);
        sj3Var2.setClipChildren(false);
        addView(sj3Var2, nqh.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(aje.u8);
        }
        return f(aje.J8);
    }

    private int getTextLogoColor() {
        return f(aje.Pl);
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        int i;
        this.R = 1.0f - nm.V1(1.0f - this.g0, 1.0f, 1.0f - this.h0);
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
                nm.h3(new nj3(this, (byte) 0));
            }
            int i2 = this.S;
            sj3 sj3Var = this.r;
            sj3 sj3Var2 = this.h;
            if (i2 == 0) {
                nm.e0(sj3Var2, new ao0((byte) 7));
                sj3Var.setVisibility(4);
                sj3Var2.setVisibility(0);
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
                        if (((wj3) arrayList2.get(i4)).c != b6f.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((wj3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    sj3Var.setVisibility(4);
                    sj3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    sj3Var.setVisibility(0);
                    sj3Var2.setVisibility(4);
                    this.W.g1(0, 0);
                    sk7 sk7Var = gj7.w1(i3).S1().K;
                    nm.r(sk7Var);
                    sk7Var.run();
                    ex0 ex0Var = this.v0;
                    if (ex0Var != null) {
                        ex0Var.a();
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
        tb6 tb6Var = this.W;
        int M02 = tb6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        deb debVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = tb6Var.M0() + 9) < arrayList.size() && debVar.D(0, ((wj3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!debVar.z) {
                    return;
                }
            } else if (!debVar.p) {
                return;
            }
            debVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = trh.a(Math.min(this.R, this.h0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        int i4 = 8;
        vo voVar = this.a0;
        if (voVar != null) {
            voVar.setAlpha(f3);
            if (f3 > 0.0f) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            voVar.setVisibility(i3);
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
        b6 b6Var = this.b0;
        if (b6Var != null) {
            b6Var.setAlpha(a);
            if (a > 0.0f) {
                i4 = 0;
            }
            b6Var.setVisibility(i4);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        if (i == yv7.E5 && this.p0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            nm.h3(new nj3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zj3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final yj3 e(long j) {
        sj3 sj3Var;
        if (this.S == 2) {
            sj3Var = this.r;
        } else {
            sj3Var = this.h;
        }
        for (int i = 0; i < sj3Var.getChildCount(); i++) {
            View childAt = sj3Var.getChildAt(i);
            if (childAt instanceof yj3) {
                yj3 yj3Var = (yj3) childAt;
                if (yj3Var.I == j) {
                    return yj3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        zm3 zm3Var = this.i0;
        if (zm3Var != null && zm3Var.getResourceProvider() != null) {
            return zm3Var.getThemedColor(i);
        }
        return aje.v0(null, i, false);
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

    public ym5 getPremiumHint() {
        return this.N;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(b6f.h(this.f).n));
        this.i0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, leb.a(this.r), false);
    }

    public final void i(yj3 yj3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.L0) == null || !valueAnimator.isRunning()) && yj3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = yj3Var.J;
            deb debVar = this.s;
            if (z2 && !debVar.I()) {
                if (!gj7.w1(this.f).r5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (debVar.J(yj3Var.I) || debVar.L(yj3Var.I)) {
                nic x = debVar.x(yj3Var.I);
                long j = yj3Var.I;
                ex0 ex0Var = this.v0;
                if (ex0Var != null) {
                    ex0Var.a();
                    this.v0 = null;
                }
                ng2 ng2Var = new ng2(this, yj3Var, j, (byte) 21);
                if (z) {
                    ng2Var.run();
                    return;
                }
                ex0 n = teb.n(x, ng2Var);
                yj3Var.e = n;
                this.v0 = n;
                if (n != null) {
                    debVar.g0(yj3Var.I, true);
                }
            }
        }
    }

    public final void j(long j) {
        wie wieVar;
        yj3 yj3Var;
        iz n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        zm3 zm3Var = this.i0;
        int i2 = this.f;
        if (i == 0 && (n = gj7.w1(i2).S1().n()) != null && n.a(i2, 1)) {
            zm3Var.showDialog(new gb6(n.b(), this.f, null, getContext(), this.i0));
            return;
        }
        int i3 = 0;
        while (true) {
            sj3 sj3Var = this.h;
            wieVar = null;
            if (i3 < sj3Var.getChildCount()) {
                yj3Var = (yj3) sj3Var.getChildAt(i3);
                if (i == 0) {
                    if (yj3Var.J) {
                        break;
                    }
                    i3++;
                } else if (yj3Var.I == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                yj3Var = null;
                break;
            }
        }
        if (yj3Var == null) {
            return;
        }
        if (i != 0) {
            if (zm3Var != null) {
                wieVar = zm3Var.getResourceProvider();
            }
            wie wieVar2 = wieVar;
            ze zeVar = new ze(3, wieVar2, getContext());
            zeVar.r(500L);
            gj7.w1(i2).S1().j(j, new yze(this, zeVar, j, yj3Var, (byte) 2), true, wieVar2);
            return;
        }
        xjb.D(zm3Var.getParentActivity(), i2).R(sjb.c(yj3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((wj3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            tb6 tb6Var = this.W;
            if (i < tb6Var.H0()) {
                tb6Var.g1(i, 0);
                return true;
            } else if (i > tb6Var.L0()) {
                tb6Var.h1(i, 0, true);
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
                        public final zj3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            zj3 zj3Var = this.b;
                            switch (b) {
                                case 0:
                                    zj3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zj3Var.b();
                                    return;
                                case 1:
                                    zj3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    zj3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    zj3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zj3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.G0.setInterpolator(h63.h);
                    float f6 = this.g0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.J0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final zj3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            zj3 zj3Var = this.b;
                            switch (b) {
                                case 0:
                                    zj3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zj3Var.b();
                                    return;
                                case 1:
                                    zj3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    zj3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    zj3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zj3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.J0.setDuration(100L);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.O0 = animatorSet2;
                    animatorSet2.addListener(new y7(this, z2, (byte) 27));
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
                            public final zj3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                zj3 zj3Var = this.b;
                                switch (b) {
                                    case 0:
                                        zj3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zj3Var.b();
                                        return;
                                    case 1:
                                        zj3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        zj3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        zj3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zj3Var.invalidate();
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
                            public final zj3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                zj3 zj3Var = this.b;
                                switch (b) {
                                    case 0:
                                        zj3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zj3Var.b();
                                        return;
                                    case 1:
                                        zj3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        zj3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        zj3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zj3Var.invalidate();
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
                nm.e0(this.h, new ao0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = b6f.h(this.f).n;
        deb debVar = this.s;
        if (!debVar.K(j)) {
            if (!debVar.I() || debVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        ym5 ym5Var = this.N;
        if (ym5Var == null) {
            ym5 ym5Var2 = new ym5(getContext(), 1);
            ym5Var2.i(f(aje.oj));
            ym5Var2.r(true);
            ym5Var2.O = Layout.Alignment.ALIGN_CENTER;
            ym5Var2.p(0.0f, 29.0f);
            this.N = ym5Var2;
            SpannableStringBuilder S2 = nm.S2(ki6.N0("StoriesPremiumHint2").replace('\n', ' '), aje.pj, 0, new nj3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) S2.getSpans(0, S2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                S2.setSpan(new a3f(nm.o()), S2.getSpanStart(clickableSpanArr[0]), S2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            ym5 ym5Var3 = this.N;
            ym5Var3.h = ym5.a(S2, ym5Var3.getTextPaint());
            this.N.v(S2);
            this.N.setPadding(nm.M(8.0f), nm.M(24.0f), nm.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.N, nqh.e(-1, 150, 51));
            }
            ym5Var = this.N;
        }
        if (ym5Var != null) {
            if (ym5Var.c0) {
                oy0.APP_ERROR.a();
            }
            this.N.y();
        }
    }

    public final void o() {
        a95 a95Var = teb.b;
        if (a95Var != null) {
            a95Var.d(aje.v0(null, aje.Uk, false), aje.v0(null, aje.Vk, false), 0, 0);
        }
        a95 a95Var2 = teb.c;
        if (a95Var2 != null) {
            a95Var2.d(aje.v0(null, aje.Wk, false), aje.v0(null, aje.Xk, false), 0, 0);
        }
        a95[] a95VarArr = teb.a;
        a95 a95Var3 = a95VarArr[0];
        if (a95Var3 != null) {
            a95Var3.d(aje.v0(null, aje.Sk, false), aje.v0(null, aje.Tk, false), 0, 0);
        }
        a95 a95Var4 = a95VarArr[1];
        if (a95Var4 != null) {
            a95Var4.d(aje.v0(null, aje.Qk, false), aje.v0(null, aje.Rk, false), 0, 0);
        }
        if (teb.d != null) {
            int v0 = aje.v0(null, aje.gk, false);
            int v02 = aje.v0(null, aje.k7, false);
            teb.d.d(ro2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.a0.setTextColor(getTextLogoColor());
        b6 b6Var = this.b0;
        if (b6Var != null) {
            b6Var.c();
        }
        this.c0.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        nm.e0(this.h, new oj3(textColor, (byte) 0));
        nm.e0(this.r, new ao0((byte) 9));
        try {
            an anVar = this.e0;
            if (anVar != null) {
                anVar.k(Integer.valueOf(f(aje.ii)));
            }
            ImageView imageView = this.d0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        yv7.f(this.f).b(this, yv7.E5);
        sm4 sm4Var = this.P0;
        sm4Var.b = true;
        AnimatorSet animatorSet = (AnimatorSet) sm4Var.e;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.e0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.f).n(this, yv7.E5);
        sm4 sm4Var = this.P0;
        sm4Var.b = false;
        ((AnimatorSet) sm4Var.e).cancel();
        ex0 ex0Var = this.v0;
        if (ex0Var != null) {
            ex0Var.a();
            this.v0 = null;
        }
        this.e0.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (!nm.S1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        this.a0.setTextSize(nm.M(f));
        this.Q = nm.M(70.0f);
        nm.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(89.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.S == 2) {
            int size = this.H.size();
            int M = nm.M((size * 26.33f) - (Math.max(0, size - 1) * 16.0f));
            sj3 sj3Var = this.r;
            int x = (int) (sj3Var.getX() + M);
            int y = (int) (sj3Var.getY() + sj3Var.getHeight());
            pc1 pc1Var = this.M;
            pc1Var.getClass();
            RectF rectF = nm.P;
            rectF.set((int) sj3Var.getX(), (int) sj3Var.getY(), x, y);
            pc1Var.i = false;
            pc1Var.c = 0;
            pc1Var.a(rectF);
            if (pc1Var.b(motionEvent)) {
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
        deb debVar = this.s;
        if (i != 1) {
            arrayList4.add(new wj3(b6f.h(i2).e()));
            arrayList = debVar.g;
        } else {
            arrayList = debVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = fj3.n(((nic) arrayList.get(i3)).peer);
            if (n != b6f.h(i2).e()) {
                arrayList4.add(new wj3(n));
            }
        }
        int size = arrayList4.size();
        if (!debVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(debVar.C(z3), size));
        this.j0 = null;
        boolean H = debVar.H();
        vo voVar = this.a0;
        if (H) {
            arrayList2 = arrayList4;
            if (debVar.L(b6f.h(i2).e())) {
                String M02 = ki6.M0(2131743249, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.m0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        u5f u5fVar = new u5f();
                        spannableStringBuilder.setSpan(u5fVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        u5fVar.a = voVar;
                        u5fVar.n = true;
                        this.m0 = spannableStringBuilder;
                    }
                    this.j0 = spannableStringBuilder;
                } else {
                    this.j0 = M02;
                }
            } else {
                if (this.w0 < nm.M(50.0f)) {
                    M0 = null;
                } else {
                    M0 = ki6.M0(2131747935, null);
                }
                this.j0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.w0 < nm.M(50.0f)) {
                G = null;
            } else {
                G = ki6.G(max, "Stories", new Object[0]);
            }
            this.j0 = G;
        }
        if (!this.k0) {
            CharSequence charSequence = this.j0;
            if (z && !ki6.a0) {
                z6 = true;
            } else {
                z6 = false;
            }
            z4 = true;
            voVar.c(charSequence, z6, true);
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
            if (((wj3) arrayList2.get(i4)).c != b6f.h(i2).n || m()) {
                arrayList6.add((wj3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        sj3 sj3Var = this.h;
        sj3 sj3Var2 = this.r;
        if (z) {
            if (this.S == 2) {
                sj3Var2.setItemAnimator(this.d);
                sj3Var.setItemAnimator(null);
            } else {
                sj3Var.setItemAnimator(this.V);
                sj3Var2.setItemAnimator(null);
            }
        } else {
            sj3Var.setItemAnimator(null);
            sj3Var2.setItemAnimator(null);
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
        this.r0 = f / nm.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        ym5 ym5Var = this.N;
        if (ym5Var != null) {
            ym5Var.setTranslationY(f);
        }
    }

    @Override
    public final void a0(float f, int i) {
    }
}
