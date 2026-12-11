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
public abstract class yi3 extends FrameLayout implements nu7, za4 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final ui3 F;
    public float F0;
    public final ui3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final kc1 J;
    public float J0;
    public xl5 K;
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
    public final he3 S;
    public final pa6 T;
    public final io U;
    public final c6 V;
    public final ImageView W;
    public final on0 a;
    public final ImageView a0;
    public final int b;
    public final nm b0;
    public final Drawable c;
    public final ArrayList c0;
    public final ti3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final am3 f0;
    public CharSequence g0;
    public final si3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public wi3 l0;
    public boolean m0;
    public ea9 n;
    public boolean n0;
    public float o0;
    public int p0;
    public xi3 q0;
    public final si3 r;
    public a r0;
    public final meb s;
    public ww0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final j23 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public yi3(Context context, am3 am3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new on0(1, this, r63.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        pk3 pk3Var = (pk3) this;
        ui3 ui3Var = new ui3(pk3Var, false);
        this.F = ui3Var;
        ui3 ui3Var2 = new ui3(pk3Var, true);
        this.G = ui3Var2;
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
        this.x0 = new j23((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        hl4 hl4Var = new hl4(this);
        this.M0 = hl4Var;
        this.b = i2;
        this.f = i;
        this.f0 = am3Var;
        this.t0 = am.M(68.0f);
        this.s = li7.s1(i).O1();
        si3 si3Var = new si3(pk3Var, context, (byte) 0);
        this.h = si3Var;
        si3Var.setPadding(am.M(3.0f), 0, am.M(3.0f), 0);
        si3Var.setClipToPadding(false);
        si3Var.setClipChildren(false);
        kc1Var.h = new pi3(pk3Var, (byte) 0);
        uc ucVar = new uc(pk3Var, (byte) 27);
        kc1Var.l = true;
        kc1Var.j = ucVar;
        si3Var.j(new pq2(pk3Var, (byte) 6));
        he3 he3Var = new he3();
        this.S = he3Var;
        he3Var.C = false;
        he3Var.n(150L);
        he3Var.m = false;
        si3Var.setItemAnimator(he3Var);
        pa6 pa6Var = new pa6(0, false);
        this.T = pa6Var;
        si3Var.setLayoutManager(pa6Var);
        si3Var.setOnItemClickListener(new u(pk3Var, (byte) 20));
        si3Var.setOnItemLongClickListener(new lv2(pk3Var, (byte) 22));
        si3Var.setAdapter(ui3Var);
        addView(si3Var, b1f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        io ioVar = new io(getContext(), true, true, false);
        this.U = ioVar;
        ioVar.setGravity(3);
        ioVar.setTextColor(getTextLogoColor());
        ioVar.setTypeface(am.o());
        ioVar.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        if (!am.R1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        ioVar.setTextSize(am.M(f));
        ioVar.setImportantForAccessibility(1);
        ioVar.setFocusableInTouchMode(true);
        addView(ioVar, b1f.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(jh6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232810);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, b1f.c(22.0f, 90));
        nm nmVar = new nm(am.M(26.0f), null);
        this.b0 = nmVar;
        nmVar.a = true;
        nmVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(nmVar);
        addView(imageView2, b1f.c(40.0f, 40));
        c6 c6Var = new c6(pk3Var, context, hl4Var);
        this.V = c6Var;
        addView(c6Var, b1f.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(am.M(1.0f));
        this.c = getContext().getDrawable(2131232237);
        si3 si3Var2 = new si3(pk3Var, getContext(), (byte) 1);
        this.r = si3Var2;
        getContext();
        si3Var2.setLayoutManager(new pa6(0, false));
        si3Var2.i(new ks1((byte) 1));
        ?? he3Var2 = new he3();
        this.d = he3Var2;
        he3Var2.C = false;
        he3Var2.m = false;
        si3Var2.setItemAnimator(he3Var2);
        si3Var2.setAdapter(ui3Var2);
        si3Var2.setClipChildren(false);
        addView(si3Var2, b1f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(jwb.A8);
        }
        return f(jwb.P8);
    }

    private int getTextLogoColor() {
        return f(jwb.Vl);
    }

    public final void b() {
        int i;
        this.O = 1.0f - am.U1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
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
                am.f3(new ni3(this, (byte) 0));
            }
            int i2 = this.P;
            si3 si3Var = this.r;
            si3 si3Var2 = this.h;
            if (i2 == 0) {
                am.e0(si3Var2, new jn0((byte) 7));
                si3Var.setVisibility(4);
                si3Var2.setVisibility(0);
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
                        if (((vi3) arrayList2.get(i4)).c != djc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((vi3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    si3Var.setVisibility(4);
                    si3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    si3Var.setVisibility(0);
                    si3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    jh7 jh7Var = li7.s1(i3).O1().K;
                    am.r(jh7Var);
                    jh7Var.run();
                    ww0 ww0Var = this.s0;
                    if (ww0Var != null) {
                        ww0Var.a();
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
        pa6 pa6Var = this.T;
        int M02 = pa6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        meb mebVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = pa6Var.M0() + 9) < arrayList.size() && mebVar.D(0, ((vi3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!mebVar.z) {
                    return;
                }
            } else if (!mebVar.p) {
                return;
            }
            mebVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = i2f.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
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
        if (i == ru7.A5 && this.m0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            am.f3(new ni3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final xi3 e(long j) {
        si3 si3Var;
        if (this.P == 2) {
            si3Var = this.r;
        } else {
            si3Var = this.h;
        }
        for (int i = 0; i < si3Var.getChildCount(); i++) {
            View childAt = si3Var.getChildAt(i);
            if (childAt instanceof xi3) {
                xi3 xi3Var = (xi3) childAt;
                if (xi3Var.F == j) {
                    return xi3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        am3 am3Var = this.f0;
        if (am3Var != null && am3Var.getResourceProvider() != null) {
            return am3Var.getThemedColor(i);
        }
        return jwb.x0(null, i, false);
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

    public xl5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(djc.h(this.f).n));
        this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, ueb.a(this.r), false);
    }

    public final void i(xi3 xi3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.I0) == null || !valueAnimator.isRunning()) && xi3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = xi3Var.G;
            meb mebVar = this.s;
            if (z2 && !mebVar.I()) {
                if (!li7.s1(this.f).l5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (mebVar.J(xi3Var.F) || mebVar.L(xi3Var.F)) {
                TL_stories.PeerStories x = mebVar.x(xi3Var.F);
                long j = xi3Var.F;
                ww0 ww0Var = this.s0;
                if (ww0Var != null) {
                    ww0Var.a();
                    this.s0 = null;
                }
                sg2 sg2Var = new sg2(this, xi3Var, j, (byte) 20);
                if (z) {
                    sg2Var.run();
                    return;
                }
                ww0 n = cfb.n(x, sg2Var);
                xi3Var.e = n;
                this.s0 = n;
                if (n != null) {
                    mebVar.g0(xi3Var.F, true);
                }
            }
        }
    }

    public final void j(long j) {
        ewb ewbVar;
        xi3 xi3Var;
        ty n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        am3 am3Var = this.f0;
        int i2 = this.f;
        if (i == 0 && (n = li7.s1(i2).O1().n()) != null && n.a(i2, 1)) {
            am3Var.showDialog(new da6(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i3 = 0;
        while (true) {
            si3 si3Var = this.h;
            ewbVar = null;
            if (i3 < si3Var.getChildCount()) {
                xi3Var = (xi3) si3Var.getChildAt(i3);
                if (i == 0) {
                    if (xi3Var.G) {
                        break;
                    }
                    i3++;
                } else if (xi3Var.F == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                xi3Var = null;
                break;
            }
        }
        if (xi3Var == null) {
            return;
        }
        if (i != 0) {
            if (am3Var != null) {
                ewbVar = am3Var.getResourceProvider();
            }
            ewb ewbVar2 = ewbVar;
            ce ceVar = new ce(3, ewbVar2, getContext());
            ceVar.r(500L);
            li7.s1(i2).O1().j(j, new xcc(this, ceVar, j, xi3Var, (byte) 2), true, ewbVar2);
            return;
        }
        bkb.D(am3Var.getParentActivity(), i2).R(wjb.c(xi3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((vi3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            pa6 pa6Var = this.T;
            if (i < pa6Var.H0()) {
                pa6Var.g1(i, 0);
                return true;
            } else if (i > pa6Var.L0()) {
                pa6Var.h1(i, 0, true);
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
                        public final yi3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            yi3 yi3Var = this.b;
                            switch (b) {
                                case 0:
                                    yi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yi3Var.b();
                                    return;
                                case 1:
                                    yi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    yi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    yi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yi3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.D0.setInterpolator(r63.h);
                    float f6 = this.d0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.G0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final yi3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            yi3 yi3Var = this.b;
                            switch (b) {
                                case 0:
                                    yi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yi3Var.b();
                                    return;
                                case 1:
                                    yi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    yi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    yi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yi3Var.invalidate();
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
                            public final yi3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                yi3 yi3Var = this.b;
                                switch (b) {
                                    case 0:
                                        yi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yi3Var.b();
                                        return;
                                    case 1:
                                        yi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        yi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        yi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yi3Var.invalidate();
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
                            public final yi3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                yi3 yi3Var = this.b;
                                switch (b) {
                                    case 0:
                                        yi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yi3Var.b();
                                        return;
                                    case 1:
                                        yi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        yi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        yi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yi3Var.invalidate();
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
                am.e0(this.h, new jn0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = djc.h(this.f).n;
        meb mebVar = this.s;
        if (!mebVar.K(j)) {
            if (!mebVar.I() || mebVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        xl5 xl5Var = this.K;
        if (xl5Var == null) {
            xl5 xl5Var2 = new xl5(getContext(), 1);
            xl5Var2.i(f(jwb.uj));
            xl5Var2.q(true);
            xl5Var2.L = Layout.Alignment.ALIGN_CENTER;
            xl5Var2.o(0.0f, 29.0f);
            this.K = xl5Var2;
            SpannableStringBuilder Q2 = am.Q2(jh6.N0("StoriesPremiumHint2").replace('\n', ' '), jwb.vj, 0, new ni3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) Q2.getSpans(0, Q2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                Q2.setSpan(new dgc(am.o()), Q2.getSpanStart(clickableSpanArr[0]), Q2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            xl5 xl5Var3 = this.K;
            xl5Var3.h = xl5.a(Q2, xl5Var3.getTextPaint());
            this.K.u(Q2);
            this.K.setPadding(am.M(8.0f), am.M(24.0f), am.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, b1f.e(-1, 150, 51));
            }
            xl5Var = this.K;
        }
        if (xl5Var != null) {
            if (xl5Var.W) {
                gy0.APP_ERROR.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        r65 r65Var = cfb.b;
        if (r65Var != null) {
            r65Var.d(jwb.x0(null, jwb.al, false), jwb.x0(null, jwb.bl, false), 0, 0);
        }
        r65 r65Var2 = cfb.c;
        if (r65Var2 != null) {
            r65Var2.d(jwb.x0(null, jwb.cl, false), jwb.x0(null, jwb.dl, false), 0, 0);
        }
        r65[] r65VarArr = cfb.a;
        r65 r65Var3 = r65VarArr[0];
        if (r65Var3 != null) {
            r65Var3.d(jwb.x0(null, jwb.Yk, false), jwb.x0(null, jwb.Zk, false), 0, 0);
        }
        r65 r65Var4 = r65VarArr[1];
        if (r65Var4 != null) {
            r65Var4.d(jwb.x0(null, jwb.Wk, false), jwb.x0(null, jwb.Xk, false), 0, 0);
        }
        if (cfb.d != null) {
            int x0 = jwb.x0(null, jwb.mk, false);
            int x02 = jwb.x0(null, jwb.q7, false);
            cfb.d.d(vo2.f(0.25f, x0, x02), x02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.c();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        am.e0(this.h, new oi3(textColor, (byte) 0));
        am.e0(this.r, new jn0((byte) 9));
        try {
            nm nmVar = this.b0;
            if (nmVar != null) {
                nmVar.k(Integer.valueOf(f(jwb.oi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        ru7.f(this.f).b(this, ru7.A5);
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
        ru7.f(this.f).n(this, ru7.A5);
        hl4 hl4Var = this.M0;
        hl4Var.a = false;
        ((AnimatorSet) hl4Var.d).cancel();
        ww0 ww0Var = this.s0;
        if (ww0Var != null) {
            ww0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (!am.R1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        this.U.setTextSize(am.M(f));
        this.N = am.M(70.0f);
        am.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(89.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int size = this.E.size();
            int M = am.M((size * 26.33f) - (Math.max(0, size - 1) * 16.0f));
            si3 si3Var = this.r;
            int x = (int) (si3Var.getX() + M);
            int y = (int) (si3Var.getY() + si3Var.getHeight());
            kc1 kc1Var = this.J;
            kc1Var.getClass();
            RectF rectF = am.P;
            rectF.set((int) si3Var.getX(), (int) si3Var.getY(), x, y);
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
        meb mebVar = this.s;
        if (i != 1) {
            arrayList4.add(new vi3(djc.h(i2).e()));
            arrayList = mebVar.g;
        } else {
            arrayList = mebVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = fi3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != djc.h(i2).e()) {
                arrayList4.add(new vi3(n));
            }
        }
        int size = arrayList4.size();
        if (!mebVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(mebVar.C(z3), size));
        this.g0 = null;
        boolean H = mebVar.H();
        io ioVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (mebVar.L(djc.h(i2).e())) {
                String M02 = jh6.M0(2131743374, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        vic vicVar = new vic();
                        spannableStringBuilder.setSpan(vicVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        vicVar.a = ioVar;
                        vicVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M02;
                }
            } else {
                if (this.t0 < am.M(50.0f)) {
                    M0 = null;
                } else {
                    M0 = jh6.M0(2131748028, null);
                }
                this.g0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.t0 < am.M(50.0f)) {
                G = null;
            } else {
                G = jh6.G(max, "Stories", new Object[0]);
            }
            this.g0 = G;
        }
        if (!this.h0) {
            CharSequence charSequence = this.g0;
            if (z && !jh6.a0) {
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
            if (((vi3) arrayList2.get(i4)).c != djc.h(i2).n || m()) {
                arrayList6.add((vi3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        si3 si3Var = this.h;
        si3 si3Var2 = this.r;
        if (z) {
            if (this.P == 2) {
                si3Var2.setItemAnimator(this.d);
                si3Var.setItemAnimator(null);
            } else {
                si3Var.setItemAnimator(this.S);
                si3Var2.setItemAnimator(null);
            }
        } else {
            si3Var.setItemAnimator(null);
            si3Var2.setItemAnimator(null);
        }
        this.F.E(arrayList3, arrayList2);
        this.G.E(arrayList5, arrayList6);
        arrayList3.clear();
        invalidate();
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 1) {
            d();
        }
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
        this.o0 = f / am.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        xl5 xl5Var = this.K;
        if (xl5Var != null) {
            xl5Var.setTranslationY(f);
        }
    }

    @Override
    public final void I(float f, int i) {
    }
}
