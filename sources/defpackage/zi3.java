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
public abstract class zi3 extends FrameLayout implements zu7, ab4 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final vi3 F;
    public float F0;
    public final vi3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final kc1 J;
    public float J0;
    public yl5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final hl4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final je3 S;
    public final ra6 T;
    public final io U;
    public final c6 V;
    public final ImageView W;
    public final nn0 a;
    public final ImageView a0;
    public final int b;
    public final om b0;
    public final Drawable c;
    public final ArrayList c0;
    public final ui3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final bm3 f0;
    public CharSequence g0;
    public final ti3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public xi3 l0;
    public boolean m0;
    public na9 n;
    public boolean n0;
    public float o0;
    public int p0;
    public yi3 q0;
    public final ti3 r;
    public a r0;
    public final reb s;
    public xw0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final l23 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public zi3(Context context, bm3 bm3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new nn0(1, this, t63.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        qk3 qk3Var = (qk3) this;
        vi3 vi3Var = new vi3(qk3Var, false);
        this.F = vi3Var;
        vi3 vi3Var2 = new vi3(qk3Var, true);
        this.G = vi3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        kc1 kc1Var = new kc1(this);
        this.J = kc1Var;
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
        this.x0 = new l23((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        hl4 hl4Var = new hl4(this);
        this.M0 = hl4Var;
        this.b = i2;
        this.f = i;
        this.f0 = bm3Var;
        this.t0 = bm.M(68.0f);
        this.s = xi7.s1(i).O1();
        ti3 ti3Var = new ti3(qk3Var, context, (byte) 0);
        this.h = ti3Var;
        ti3Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        ti3Var.setClipToPadding(false);
        ti3Var.setClipChildren(false);
        kc1Var.h = new qi3(qk3Var, (byte) 0);
        vc vcVar = new vc(qk3Var, (byte) 27);
        kc1Var.l = true;
        kc1Var.j = vcVar;
        ti3Var.j(new qq2(qk3Var, (byte) 6));
        je3 je3Var = new je3();
        this.S = je3Var;
        je3Var.C = false;
        je3Var.n(150L);
        je3Var.m = false;
        ti3Var.setItemAnimator(je3Var);
        ra6 ra6Var = new ra6(0, false);
        this.T = ra6Var;
        ti3Var.setLayoutManager(ra6Var);
        ti3Var.setOnItemClickListener(new u(qk3Var, (byte) 20));
        ti3Var.setOnItemLongClickListener(new nv2(qk3Var, (byte) 22));
        ti3Var.setAdapter(vi3Var);
        addView(ti3Var, k1f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        io ioVar = new io(getContext(), true, true, false);
        this.U = ioVar;
        ioVar.setGravity(3);
        ioVar.setTextColor(getTextLogoColor());
        ioVar.setTypeface(bm.o());
        ioVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        if (!bm.R1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        ioVar.setTextSize(bm.M(f));
        ioVar.setImportantForAccessibility(1);
        ioVar.setFocusableInTouchMode(true);
        addView(ioVar, k1f.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(kh6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232810);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, k1f.c(22.0f, 90));
        om omVar = new om(bm.M(26.0f), null);
        this.b0 = omVar;
        omVar.a = true;
        omVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(omVar);
        addView(imageView2, k1f.c(40.0f, 40));
        c6 c6Var = new c6(qk3Var, context, hl4Var);
        this.V = c6Var;
        addView(c6Var, k1f.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(1.0f));
        this.c = getContext().getDrawable(2131232237);
        ti3 ti3Var2 = new ti3(qk3Var, getContext(), (byte) 1);
        this.r = ti3Var2;
        getContext();
        ti3Var2.setLayoutManager(new ra6(0, false));
        ti3Var2.i(new ms1((byte) 1));
        ?? je3Var2 = new je3();
        this.d = je3Var2;
        je3Var2.C = false;
        je3Var2.m = false;
        ti3Var2.setItemAnimator(je3Var2);
        ti3Var2.setAdapter(vi3Var2);
        ti3Var2.setClipChildren(false);
        addView(ti3Var2, k1f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public static int a(qk3 qk3Var) {
        return qk3Var.getTextColor();
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(nwb.A8);
        }
        return f(nwb.P8);
    }

    private int getTextLogoColor() {
        return f(nwb.Vl);
    }

    public final void b() {
        int i;
        this.O = 1.0f - bm.U1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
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
                bm.f3(new oi3(this, (byte) 0));
            }
            int i2 = this.P;
            ti3 ti3Var = this.r;
            ti3 ti3Var2 = this.h;
            if (i2 == 0) {
                bm.e0(ti3Var2, new jn0((byte) 7));
                ti3Var.setVisibility(4);
                ti3Var2.setVisibility(0);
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
                        if (((wi3) arrayList2.get(i4)).c != njc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((wi3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    ti3Var.setVisibility(4);
                    ti3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    ti3Var.setVisibility(0);
                    ti3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    xh7 xh7Var = xi7.s1(i3).O1().K;
                    bm.r(xh7Var);
                    xh7Var.run();
                    xw0 xw0Var = this.s0;
                    if (xw0Var != null) {
                        xw0Var.a();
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
        ra6 ra6Var = this.T;
        int M02 = ra6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        reb rebVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = ra6Var.M0() + 9) < arrayList.size() && rebVar.D(0, ((wi3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!rebVar.z) {
                    return;
                }
            } else if (!rebVar.p) {
                return;
            }
            rebVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = r2f.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        int i4 = 8;
        io ioVar = this.U;
        if (ioVar != null) {
            ioVar.setAlpha(f3);
            if (f3 > 0.0f) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            ioVar.setVisibility(i3);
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
        if (i == dv7.A5 && this.m0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            bm.f3(new oi3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zi3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final yi3 e(long j) {
        ti3 ti3Var;
        if (this.P == 2) {
            ti3Var = this.r;
        } else {
            ti3Var = this.h;
        }
        for (int i = 0; i < ti3Var.getChildCount(); i++) {
            View childAt = ti3Var.getChildAt(i);
            if (childAt instanceof yi3) {
                yi3 yi3Var = (yi3) childAt;
                if (yi3Var.F == j) {
                    return yi3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        bm3 bm3Var = this.f0;
        if (bm3Var != null && bm3Var.getResourceProvider() != null) {
            return bm3Var.getThemedColor(i);
        }
        return nwb.x0(null, i, false);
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

    public yl5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(njc.h(this.f).n));
        this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, zeb.a(this.r), false);
    }

    public final void i(yi3 yi3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.I0) == null || !valueAnimator.isRunning()) && yi3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = yi3Var.G;
            reb rebVar = this.s;
            if (z2 && !rebVar.I()) {
                if (!xi7.s1(this.f).l5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (rebVar.J(yi3Var.F) || rebVar.L(yi3Var.F)) {
                TL_stories.PeerStories x = rebVar.x(yi3Var.F);
                long j = yi3Var.F;
                xw0 xw0Var = this.s0;
                if (xw0Var != null) {
                    xw0Var.a();
                    this.s0 = null;
                }
                tg2 tg2Var = new tg2(this, yi3Var, j, (byte) 20);
                if (z) {
                    tg2Var.run();
                    return;
                }
                xw0 n = hfb.n(x, tg2Var);
                yi3Var.e = n;
                this.s0 = n;
                if (n != null) {
                    rebVar.g0(yi3Var.F, true);
                }
            }
        }
    }

    public final void j(long j) {
        iwb iwbVar;
        yi3 yi3Var;
        uy n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        bm3 bm3Var = this.f0;
        int i2 = this.f;
        if (i == 0 && (n = xi7.s1(i2).O1().n()) != null && n.a(i2, 1)) {
            bm3Var.showDialog(new fa6(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i3 = 0;
        while (true) {
            ti3 ti3Var = this.h;
            iwbVar = null;
            if (i3 < ti3Var.getChildCount()) {
                yi3Var = (yi3) ti3Var.getChildAt(i3);
                if (i == 0) {
                    if (yi3Var.G) {
                        break;
                    }
                    i3++;
                } else if (yi3Var.F == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                yi3Var = null;
                break;
            }
        }
        if (yi3Var == null) {
            return;
        }
        if (i != 0) {
            if (bm3Var != null) {
                iwbVar = bm3Var.getResourceProvider();
            }
            iwb iwbVar2 = iwbVar;
            de deVar = new de(3, iwbVar2, getContext());
            deVar.r(500L);
            xi7.s1(i2).O1().j(j, new ddc(this, deVar, j, yi3Var, (byte) 2), true, iwbVar2);
            return;
        }
        gkb.D(bm3Var.getParentActivity(), i2).R(bkb.c(yi3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((wi3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            ra6 ra6Var = this.T;
            if (i < ra6Var.H0()) {
                ra6Var.g1(i, 0);
                return true;
            } else if (i > ra6Var.L0()) {
                ra6Var.h1(i, 0, true);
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
                        public final zi3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            zi3 zi3Var = this.b;
                            switch (b) {
                                case 0:
                                    zi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zi3Var.b();
                                    return;
                                case 1:
                                    zi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    zi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    zi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zi3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.D0.setInterpolator(t63.h);
                    float f6 = this.d0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.G0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final zi3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            zi3 zi3Var = this.b;
                            switch (b) {
                                case 0:
                                    zi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zi3Var.b();
                                    return;
                                case 1:
                                    zi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    zi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    zi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zi3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.G0.setDuration(100L);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.L0 = animatorSet2;
                    animatorSet2.addListener(new a8((byte) 28, this, z2));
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
                            public final zi3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                zi3 zi3Var = this.b;
                                switch (b) {
                                    case 0:
                                        zi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zi3Var.b();
                                        return;
                                    case 1:
                                        zi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        zi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        zi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zi3Var.invalidate();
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
                            public final zi3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                zi3 zi3Var = this.b;
                                switch (b) {
                                    case 0:
                                        zi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zi3Var.b();
                                        return;
                                    case 1:
                                        zi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        zi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        zi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zi3Var.invalidate();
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
                bm.e0(this.h, new jn0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = njc.h(this.f).n;
        reb rebVar = this.s;
        if (!rebVar.K(j)) {
            if (!rebVar.I() || rebVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        yl5 yl5Var = this.K;
        if (yl5Var == null) {
            yl5 yl5Var2 = new yl5(getContext(), 1);
            yl5Var2.i(f(nwb.uj));
            yl5Var2.q(true);
            yl5Var2.L = Layout.Alignment.ALIGN_CENTER;
            yl5Var2.o(0.0f, 29.0f);
            this.K = yl5Var2;
            SpannableStringBuilder Q2 = bm.Q2(kh6.N0("StoriesPremiumHint2").replace('\n', ' '), nwb.vj, 0, new oi3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) Q2.getSpans(0, Q2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                Q2.setSpan(new pgc(bm.o()), Q2.getSpanStart(clickableSpanArr[0]), Q2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            yl5 yl5Var3 = this.K;
            yl5Var3.h = yl5.a(Q2, yl5Var3.getTextPaint());
            this.K.u(Q2);
            this.K.setPadding(bm.M(8.0f), bm.M(24.0f), bm.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, k1f.e(-1, 150, 51));
            }
            yl5Var = this.K;
        }
        if (yl5Var != null) {
            if (yl5Var.W) {
                gy0.APP_ERROR.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        r65 r65Var = hfb.b;
        if (r65Var != null) {
            r65Var.d(nwb.x0(null, nwb.al, false), nwb.x0(null, nwb.bl, false), 0, 0);
        }
        r65 r65Var2 = hfb.c;
        if (r65Var2 != null) {
            r65Var2.d(nwb.x0(null, nwb.cl, false), nwb.x0(null, nwb.dl, false), 0, 0);
        }
        r65[] r65VarArr = hfb.a;
        r65 r65Var3 = r65VarArr[0];
        if (r65Var3 != null) {
            r65Var3.d(nwb.x0(null, nwb.Yk, false), nwb.x0(null, nwb.Zk, false), 0, 0);
        }
        r65 r65Var4 = r65VarArr[1];
        if (r65Var4 != null) {
            r65Var4.d(nwb.x0(null, nwb.Wk, false), nwb.x0(null, nwb.Xk, false), 0, 0);
        }
        if (hfb.d != null) {
            int x0 = nwb.x0(null, nwb.mk, false);
            int x02 = nwb.x0(null, nwb.q7, false);
            hfb.d.d(vo2.f(0.25f, x0, x02), x02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.c();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        bm.e0(this.h, new pi3(textColor, (byte) 0));
        bm.e0(this.r, new jn0((byte) 9));
        try {
            om omVar = this.b0;
            if (omVar != null) {
                omVar.k(Integer.valueOf(f(nwb.oi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        dv7.f(this.f).b(this, dv7.A5);
        hl4 hl4Var = this.M0;
        hl4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) hl4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.f).n(this, dv7.A5);
        hl4 hl4Var = this.M0;
        hl4Var.a = false;
        ((AnimatorSet) hl4Var.d).cancel();
        xw0 xw0Var = this.s0;
        if (xw0Var != null) {
            xw0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (!bm.R1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        this.U.setTextSize(bm.M(f));
        this.N = bm.M(70.0f);
        bm.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(89.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int size = this.E.size();
            int M = bm.M((size * 26.33f) - (Math.max(0, size - 1) * 16.0f));
            ti3 ti3Var = this.r;
            int x = (int) (ti3Var.getX() + M);
            int y = (int) (ti3Var.getY() + ti3Var.getHeight());
            kc1 kc1Var = this.J;
            kc1Var.getClass();
            RectF rectF = bm.P;
            rectF.set((int) ti3Var.getX(), (int) ti3Var.getY(), x, y);
            kc1Var.i = false;
            kc1Var.c = 0;
            kc1Var.a(rectF);
            if (kc1Var.b(motionEvent)) {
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
        reb rebVar = this.s;
        if (i != 1) {
            arrayList4.add(new wi3(njc.h(i2).e()));
            arrayList = rebVar.g;
        } else {
            arrayList = rebVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = gi3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != njc.h(i2).e()) {
                arrayList4.add(new wi3(n));
            }
        }
        int size = arrayList4.size();
        if (!rebVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(rebVar.C(z3), size));
        this.g0 = null;
        boolean H = rebVar.H();
        io ioVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (rebVar.L(njc.h(i2).e())) {
                String M02 = kh6.M0(2131743388, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        fjc fjcVar = new fjc();
                        spannableStringBuilder.setSpan(fjcVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        fjcVar.a = ioVar;
                        fjcVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M02;
                }
            } else {
                if (this.t0 < bm.M(50.0f)) {
                    M0 = null;
                } else {
                    M0 = kh6.M0(2131748036, null);
                }
                this.g0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.t0 < bm.M(50.0f)) {
                G = null;
            } else {
                G = kh6.G(max, "Stories", new Object[0]);
            }
            this.g0 = G;
        }
        if (!this.h0) {
            CharSequence charSequence = this.g0;
            if (z && !kh6.a0) {
                z6 = true;
            } else {
                z6 = false;
            }
            z4 = true;
            ioVar.c(charSequence, z6, true);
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
            if (((wi3) arrayList2.get(i4)).c != njc.h(i2).n || m()) {
                arrayList6.add((wi3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        ti3 ti3Var = this.h;
        ti3 ti3Var2 = this.r;
        if (z) {
            if (this.P == 2) {
                ti3Var2.setItemAnimator(this.d);
                ti3Var.setItemAnimator(null);
            } else {
                ti3Var.setItemAnimator(this.S);
                ti3Var2.setItemAnimator(null);
            }
        } else {
            ti3Var.setItemAnimator(null);
            ti3Var2.setItemAnimator(null);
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
        this.o0 = f / bm.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        yl5 yl5Var = this.K;
        if (yl5Var != null) {
            yl5Var.setTranslationY(f);
        }
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 1) {
            d();
        }
    }

    @Override
    public final void D(float f, int i) {
    }
}
