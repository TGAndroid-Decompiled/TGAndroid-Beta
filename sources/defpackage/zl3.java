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
public abstract class zl3 extends FrameLayout implements r18, df4 {
    public final a43 A0;
    public LinearGradient B0;
    public Matrix C0;
    public Paint D0;
    public boolean E0;
    public final float F0;
    public ValueAnimator G0;
    public final ArrayList H;
    public ValueAnimator H0;
    public final vl3 I;
    public float I0;
    public final vl3 J;
    public ValueAnimator J0;
    public final Paint K;
    public float K0;
    public final Paint L;
    public ValueAnimator L0;
    public final ed1 M;
    public float M0;
    public pr5 N;
    public OvershootInterpolator N0;
    public boolean O;
    public AnimatorSet O0;
    public int P;
    public final pp4 P0;
    public int Q;
    public long Q0;
    public float R;
    public Drawable R0;
    public int S;
    public final ArrayList T;
    public final ArrayList U;
    public final pg3 V;
    public final ug6 W;
    public final fo0 a;
    public final ko a0;
    public final int b;
    public final c6 b0;
    public final Drawable c;
    public final ImageView c0;
    public final ul3 d;
    public final ImageView d0;
    public int e;
    public final pm e0;
    public final int f;
    public final ArrayList f0;
    public float g0;
    public final tl3 h;
    public float h0;
    public final bp3 i0;
    public CharSequence j0;
    public boolean k0;
    public int l0;
    public SpannableStringBuilder m0;
    public gi9 n;
    public ValueAnimator n0;
    public xl3 o0;
    public boolean p0;
    public boolean q0;
    public final tl3 r;
    public float r0;
    public final vnb s;
    public int s0;
    public yl3 t0;
    public a u0;
    public kx0 v0;
    public final ArrayList w;
    public float w0;
    public final ArrayList x;
    public final float x0;
    public final ArrayList y;
    public final float y0;
    public final float z0;

    public zl3(Context context, bp3 bp3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new fo0(1, this, i83.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.H = new ArrayList();
        qn3 qn3Var = (qn3) this;
        vl3 vl3Var = new vl3(qn3Var, false);
        this.I = vl3Var;
        vl3 vl3Var2 = new vl3(qn3Var, true);
        this.J = vl3Var2;
        Paint paint = new Paint();
        this.K = new Paint(1);
        this.L = new Paint(1);
        ed1 ed1Var = new ed1(this);
        this.M = ed1Var;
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
        this.A0 = new a43((byte) 11);
        this.F0 = 0.3f;
        this.I0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.N0 = new OvershootInterpolator(0.95f);
        pp4 pp4Var = new pp4(this);
        this.P0 = pp4Var;
        this.b = i2;
        this.f = i;
        this.i0 = bp3Var;
        this.w0 = cm.M(68.0f);
        this.s = ep7.s1(i).O1();
        tl3 tl3Var = new tl3(qn3Var, context, (byte) 0);
        this.h = tl3Var;
        tl3Var.setPadding(cm.M(3.0f), 0, cm.M(3.0f), 0);
        tl3Var.setClipToPadding(false);
        tl3Var.setClipChildren(false);
        ed1Var.h = new ql3(qn3Var, (byte) 0);
        vc vcVar = new vc(qn3Var, (byte) 27);
        ed1Var.l = true;
        ed1Var.j = vcVar;
        tl3Var.l(new gs2(qn3Var, (byte) 6));
        pg3 pg3Var = new pg3();
        this.V = pg3Var;
        pg3Var.C = false;
        pg3Var.n(150L);
        pg3Var.m = false;
        tl3Var.setItemAnimator(pg3Var);
        ug6 ug6Var = new ug6(0, false);
        this.W = ug6Var;
        tl3Var.setLayoutManager(ug6Var);
        tl3Var.setOnItemClickListener(new t(qn3Var, (byte) 20));
        tl3Var.setOnItemLongClickListener(new lz2(qn3Var, (byte) 20));
        tl3Var.setAdapter(vl3Var);
        addView(tl3Var, zdf.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        ko koVar = new ko(getContext(), true, true, false);
        this.a0 = koVar;
        koVar.setGravity(3);
        koVar.setTextColor(getTextLogoColor());
        koVar.setTypeface(cm.o());
        koVar.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        if (!cm.R1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        koVar.setTextSize(cm.M(f));
        koVar.setImportantForAccessibility(1);
        koVar.setFocusableInTouchMode(true);
        addView(koVar, zdf.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.c0 = imageView;
        imageView.setContentDescription(on6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232814);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, zdf.c(22.0f, 90));
        pm pmVar = new pm(cm.M(26.0f), null);
        this.e0 = pmVar;
        pmVar.a = true;
        pmVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.d0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(pmVar);
        addView(imageView2, zdf.c(40.0f, 40));
        c6 c6Var = new c6(qn3Var, context, pp4Var);
        this.b0 = c6Var;
        addView(c6Var, zdf.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(1.0f));
        this.c = getContext().getDrawable(2131232241);
        tl3 tl3Var2 = new tl3(qn3Var, getContext(), (byte) 1);
        this.r = tl3Var2;
        getContext();
        tl3Var2.setLayoutManager(new ug6(0, false));
        tl3Var2.i(new bt1((byte) 1));
        ?? pg3Var2 = new pg3();
        this.d = pg3Var2;
        pg3Var2.C = false;
        pg3Var2.m = false;
        tl3Var2.setItemAnimator(pg3Var2);
        tl3Var2.setAdapter(vl3Var2);
        tl3Var2.setClipChildren(false);
        addView(tl3Var2, zdf.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(j6c.u8);
        }
        return f(j6c.J8);
    }

    private int getTextLogoColor() {
        return f(j6c.Pl);
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        int i;
        this.R = 1.0f - cm.U1(1.0f - this.g0, 1.0f, 1.0f - this.h0);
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
                cm.f3(new ol3(this, (byte) 0));
            }
            int i2 = this.S;
            tl3 tl3Var = this.r;
            tl3 tl3Var2 = this.h;
            if (i2 == 0) {
                cm.e0(tl3Var2, new ao0((byte) 7));
                tl3Var.setVisibility(4);
                tl3Var2.setVisibility(0);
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
                        if (((wl3) arrayList2.get(i4)).c != ztc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((wl3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    tl3Var.setVisibility(4);
                    tl3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    tl3Var.setVisibility(0);
                    tl3Var2.setVisibility(4);
                    this.W.g1(0, 0);
                    do7 do7Var = ep7.s1(i3).O1().K;
                    cm.r(do7Var);
                    do7Var.run();
                    kx0 kx0Var = this.v0;
                    if (kx0Var != null) {
                        kx0Var.a();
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
        ug6 ug6Var = this.W;
        int M02 = ug6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        vnb vnbVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = ug6Var.M0() + 9) < arrayList.size() && vnbVar.D(0, ((wl3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!vnbVar.z) {
                    return;
                }
            } else if (!vnbVar.p) {
                return;
            }
            vnbVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = dff.a(Math.min(this.R, this.h0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        int i4 = 8;
        ko koVar = this.a0;
        if (koVar != null) {
            koVar.setAlpha(f3);
            if (f3 > 0.0f) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            koVar.setVisibility(i3);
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
        if (i == v18.A5 && this.p0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            cm.f3(new ol3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zl3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final yl3 e(long j) {
        tl3 tl3Var;
        if (this.S == 2) {
            tl3Var = this.r;
        } else {
            tl3Var = this.h;
        }
        for (int i = 0; i < tl3Var.getChildCount(); i++) {
            View childAt = tl3Var.getChildAt(i);
            if (childAt instanceof yl3) {
                yl3 yl3Var = (yl3) childAt;
                if (yl3Var.I == j) {
                    return yl3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        bp3 bp3Var = this.i0;
        if (bp3Var != null && bp3Var.getResourceProvider() != null) {
            return bp3Var.getThemedColor(i);
        }
        return j6c.v0(null, i, false);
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

    public pr5 getPremiumHint() {
        return this.N;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(ztc.h(this.f).n));
        this.i0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, dob.a(this.r), false);
    }

    public final void i(yl3 yl3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.L0) == null || !valueAnimator.isRunning()) && yl3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = yl3Var.J;
            vnb vnbVar = this.s;
            if (z2 && !vnbVar.I()) {
                if (!ep7.s1(this.f).l5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (vnbVar.J(yl3Var.I) || vnbVar.L(yl3Var.I)) {
                TL_stories.PeerStories x = vnbVar.x(yl3Var.I);
                long j = yl3Var.I;
                kx0 kx0Var = this.v0;
                if (kx0Var != null) {
                    kx0Var.a();
                    this.v0 = null;
                }
                ei2 ei2Var = new ei2(this, yl3Var, j, (byte) 21);
                if (z) {
                    ei2Var.run();
                    return;
                }
                kx0 n = mob.n(x, ei2Var);
                yl3Var.e = n;
                this.v0 = n;
                if (n != null) {
                    vnbVar.g0(yl3Var.I, true);
                }
            }
        }
    }

    public final void j(long j) {
        f6c f6cVar;
        yl3 yl3Var;
        zy n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        bp3 bp3Var = this.i0;
        int i2 = this.f;
        if (i == 0 && (n = ep7.s1(i2).O1().n()) != null && n.a(i2, 1)) {
            bp3Var.showDialog(new ig6(n.b(), this.f, null, getContext(), this.i0));
            return;
        }
        int i3 = 0;
        while (true) {
            tl3 tl3Var = this.h;
            f6cVar = null;
            if (i3 < tl3Var.getChildCount()) {
                yl3Var = (yl3) tl3Var.getChildAt(i3);
                if (i == 0) {
                    if (yl3Var.J) {
                        break;
                    }
                    i3++;
                } else if (yl3Var.I == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                yl3Var = null;
                break;
            }
        }
        if (yl3Var == null) {
            return;
        }
        if (i != 0) {
            if (bp3Var != null) {
                f6cVar = bp3Var.getResourceProvider();
            }
            f6c f6cVar2 = f6cVar;
            ee eeVar = new ee(3, f6cVar2, getContext());
            eeVar.r(500L);
            ep7.s1(i2).O1().j(j, new rnc(this, eeVar, j, yl3Var, (byte) 2), true, f6cVar2);
            return;
        }
        qtb.D(bp3Var.getParentActivity(), i2).R(mtb.c(yl3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((wl3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            ug6 ug6Var = this.W;
            if (i < ug6Var.H0()) {
                ug6Var.g1(i, 0);
                return true;
            } else if (i > ug6Var.L0()) {
                ug6Var.h1(i, 0, true);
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
                        public final zl3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            zl3 zl3Var = this.b;
                            switch (b) {
                                case 0:
                                    zl3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zl3Var.b();
                                    return;
                                case 1:
                                    zl3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    zl3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    zl3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zl3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.G0.setInterpolator(i83.h);
                    float f6 = this.g0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.J0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final zl3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            zl3 zl3Var = this.b;
                            switch (b) {
                                case 0:
                                    zl3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zl3Var.b();
                                    return;
                                case 1:
                                    zl3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    zl3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    zl3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zl3Var.invalidate();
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
                            public final zl3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                zl3 zl3Var = this.b;
                                switch (b) {
                                    case 0:
                                        zl3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zl3Var.b();
                                        return;
                                    case 1:
                                        zl3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        zl3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        zl3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zl3Var.invalidate();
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
                            public final zl3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                zl3 zl3Var = this.b;
                                switch (b) {
                                    case 0:
                                        zl3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zl3Var.b();
                                        return;
                                    case 1:
                                        zl3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        zl3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        zl3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zl3Var.invalidate();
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
                cm.e0(this.h, new ao0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = ztc.h(this.f).n;
        vnb vnbVar = this.s;
        if (!vnbVar.K(j)) {
            if (!vnbVar.I() || vnbVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        pr5 pr5Var = this.N;
        if (pr5Var == null) {
            pr5 pr5Var2 = new pr5(getContext(), 1);
            pr5Var2.i(f(j6c.oj));
            pr5Var2.r(true);
            pr5Var2.O = Layout.Alignment.ALIGN_CENTER;
            pr5Var2.p(0.0f, 29.0f);
            this.N = pr5Var2;
            SpannableStringBuilder Q2 = cm.Q2(on6.N0("StoriesPremiumHint2").replace('\n', ' '), j6c.pj, 0, new ol3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) Q2.getSpans(0, Q2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                Q2.setSpan(new wqc(cm.o()), Q2.getSpanStart(clickableSpanArr[0]), Q2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            pr5 pr5Var3 = this.N;
            pr5Var3.h = pr5.a(Q2, pr5Var3.getTextPaint());
            this.N.v(Q2);
            this.N.setPadding(cm.M(8.0f), cm.M(24.0f), cm.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.N, zdf.e(-1, 150, 51));
            }
            pr5Var = this.N;
        }
        if (pr5Var != null) {
            if (pr5Var.c0) {
                uy0.APP_ERROR.a();
            }
            this.N.x();
        }
    }

    public final void o() {
        ac5 ac5Var = mob.b;
        if (ac5Var != null) {
            ac5Var.d(j6c.v0(null, j6c.Uk, false), j6c.v0(null, j6c.Vk, false), 0, 0);
        }
        ac5 ac5Var2 = mob.c;
        if (ac5Var2 != null) {
            ac5Var2.d(j6c.v0(null, j6c.Wk, false), j6c.v0(null, j6c.Xk, false), 0, 0);
        }
        ac5[] ac5VarArr = mob.a;
        ac5 ac5Var3 = ac5VarArr[0];
        if (ac5Var3 != null) {
            ac5Var3.d(j6c.v0(null, j6c.Sk, false), j6c.v0(null, j6c.Tk, false), 0, 0);
        }
        ac5 ac5Var4 = ac5VarArr[1];
        if (ac5Var4 != null) {
            ac5Var4.d(j6c.v0(null, j6c.Qk, false), j6c.v0(null, j6c.Rk, false), 0, 0);
        }
        if (mob.d != null) {
            int v0 = j6c.v0(null, j6c.gk, false);
            int v02 = j6c.v0(null, j6c.k7, false);
            mob.d.d(lq2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.a0.setTextColor(getTextLogoColor());
        c6 c6Var = this.b0;
        if (c6Var != null) {
            c6Var.b();
        }
        this.c0.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        cm.e0(this.h, new pl3(textColor, (byte) 0));
        cm.e0(this.r, new ao0((byte) 9));
        try {
            pm pmVar = this.e0;
            if (pmVar != null) {
                pmVar.k(Integer.valueOf(f(j6c.ii)));
            }
            ImageView imageView = this.d0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        v18.f(this.f).b(this, v18.A5);
        pp4 pp4Var = this.P0;
        pp4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) pp4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.e0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.f).n(this, v18.A5);
        pp4 pp4Var = this.P0;
        pp4Var.a = false;
        ((AnimatorSet) pp4Var.d).cancel();
        kx0 kx0Var = this.v0;
        if (kx0Var != null) {
            kx0Var.a();
            this.v0 = null;
        }
        this.e0.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (!cm.R1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        this.a0.setTextSize(cm.M(f));
        this.Q = cm.M(70.0f);
        cm.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(89.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.S == 2) {
            int size = this.H.size();
            int M = cm.M((size * 26.33f) - (Math.max(0, size - 1) * 16.0f));
            tl3 tl3Var = this.r;
            int x = (int) (tl3Var.getX() + M);
            int y = (int) (tl3Var.getY() + tl3Var.getHeight());
            ed1 ed1Var = this.M;
            ed1Var.getClass();
            RectF rectF = cm.P;
            rectF.set((int) tl3Var.getX(), (int) tl3Var.getY(), x, y);
            ed1Var.i = false;
            ed1Var.c = 0;
            ed1Var.a(rectF);
            if (ed1Var.b(motionEvent)) {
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
        vnb vnbVar = this.s;
        if (i != 1) {
            arrayList4.add(new wl3(ztc.h(i2).e()));
            arrayList = vnbVar.g;
        } else {
            arrayList = vnbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = gl3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != ztc.h(i2).e()) {
                arrayList4.add(new wl3(n));
            }
        }
        int size = arrayList4.size();
        if (!vnbVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(vnbVar.C(z3), size));
        this.j0 = null;
        boolean H = vnbVar.H();
        ko koVar = this.a0;
        if (H) {
            arrayList2 = arrayList4;
            if (vnbVar.L(ztc.h(i2).e())) {
                String M02 = on6.M0(2131743322, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.m0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        rtc rtcVar = new rtc();
                        spannableStringBuilder.setSpan(rtcVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        rtcVar.a = koVar;
                        rtcVar.n = true;
                        this.m0 = spannableStringBuilder;
                    }
                    this.j0 = spannableStringBuilder;
                } else {
                    this.j0 = M02;
                }
            } else {
                if (this.w0 < cm.M(50.0f)) {
                    M0 = null;
                } else {
                    M0 = on6.M0(2131747976, null);
                }
                this.j0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.w0 < cm.M(50.0f)) {
                G = null;
            } else {
                G = on6.G(max, "Stories", new Object[0]);
            }
            this.j0 = G;
        }
        if (!this.k0) {
            CharSequence charSequence = this.j0;
            if (z && !on6.a0) {
                z6 = true;
            } else {
                z6 = false;
            }
            z4 = true;
            koVar.c(charSequence, z6, true);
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
            if (((wl3) arrayList2.get(i4)).c != ztc.h(i2).n || m()) {
                arrayList6.add((wl3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        tl3 tl3Var = this.h;
        tl3 tl3Var2 = this.r;
        if (z) {
            if (this.S == 2) {
                tl3Var2.setItemAnimator(this.d);
                tl3Var.setItemAnimator(null);
            } else {
                tl3Var.setItemAnimator(this.V);
                tl3Var2.setItemAnimator(null);
            }
        } else {
            tl3Var.setItemAnimator(null);
            tl3Var2.setItemAnimator(null);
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
        this.r0 = f / cm.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        pr5 pr5Var = this.N;
        if (pr5Var != null) {
            pr5Var.setTranslationY(f);
        }
    }

    @Override
    public final void z0(float f, int i) {
    }
}
