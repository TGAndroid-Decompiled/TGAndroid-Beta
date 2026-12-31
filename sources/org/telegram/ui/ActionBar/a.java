package org.telegram.ui.ActionBar;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
public class a extends FrameLayout implements ka4, tue, y57 {
    public boolean A0;
    public boolean A1;
    public boolean B0;
    private Path B1;
    public boolean C0;
    public int C1;
    public boolean D0;
    public d6 D1;
    public CharSequence E0;
    public boolean E1;
    public boolean F0;
    public boolean F1;
    public boolean G0;
    public int G1;
    public boolean H;
    public boolean H0;
    public int H1;
    public t6 I;
    public boolean I0;
    public boolean I1;
    public v5 J;
    public c6 J0;
    public float J1;
    public String K;
    public boolean K0;
    public ValueAnimator K1;
    public boolean L;
    public boolean L0;
    public boolean M;
    public View.OnTouchListener M0;
    public boolean N;
    public final wue N0;
    public boolean O;
    public f6 O0;
    public boolean P;
    public boolean P0;
    public boolean Q;
    public final Paint Q0;
    public boolean R;
    public final Rect R0;
    public int S;
    public final gk4 S0;
    public AnimatorSet T;
    public boolean T0;
    public View[] U;
    public boolean U0;
    public boolean V;
    public boolean V0;
    public bra W;
    public o82 W0;
    public boolean X0;
    public en0 Y0;
    public hn0 Z0;
    public cn0 a;
    public xl4 a0;
    public en0 a1;
    public cn0 b;
    public Paint.FontMetricsInt b0;
    public h45 b1;
    public cn0 c;
    public boolean c0;
    public int c1;
    public final ao5 d;
    public Rect d0;
    public yoa d1;
    public ImageView e;
    public int e0;
    public t7 e1;
    public wf0 f;
    public boolean f0;
    public final RectF f1;
    public CharSequence g0;
    public boolean g1;
    public Drawable h;
    public cn h0;
    public Runnable h1;
    public View.OnClickListener i0;
    public jj9 i1;
    public String j0;
    public AnimatorSet j1;
    public final Object[] k0;
    public int k1;
    public Runnable l0;
    public int l1;
    public boolean m0;
    public boolean m1;
    public final kpa[] n;
    public Runnable n0;
    public int n1;
    public boolean o0;
    public boolean o1;
    public int p0;
    public float p1;
    public boolean q0;
    public final la4 q1;
    public kpa r;
    public boolean r0;
    public final zn0 r1;
    public kpa s;
    public float s0;
    public final la4 s1;
    public int t0;
    public final zn0 t1;
    public int u0;
    public int u1;
    public int v0;
    public int v1;
    public View w;
    public int w0;
    public boolean w1;
    public int x;
    public e x0;
    public boolean x1;
    public int y;
    public e6 y0;
    public boolean y1;
    public int z0;
    public boolean z1;

    public a(Context context, wue wueVar) {
        super(context);
        this.d = ao5.a;
        this.n = new kpa[2];
        this.M = true;
        this.O = true;
        this.Q = true;
        this.k0 = new Object[3];
        this.o0 = true;
        this.p0 = 255;
        this.z0 = 0;
        this.Q0 = new Paint();
        this.R0 = new Rect();
        this.S0 = new gk4(this);
        this.f1 = new RectF();
        this.n1 = -1;
        t43 t43Var = t43.h;
        this.q1 = new la4(0, this, t43Var, 380L);
        this.r1 = new zn0(0, this, t43Var, 380L, false);
        this.s1 = new la4(0, this, t43Var, 320L);
        this.t1 = new zn0(0, this, t43Var, 320L, false);
        this.A1 = true;
        this.C1 = 255;
        this.I1 = true;
        this.J1 = 1.0f;
        this.N0 = wueVar;
        setOnClickListener(new t5(this, (byte) 0));
    }

    public static View B(a aVar, float f, float f2, View view) {
        for (int childCount = aVar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = aVar.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && childAt != view && f >= childAt.getX() && f <= childAt.getX() + childAt.getWidth() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public static int getCurrentActionBarHeight() {
        if (pm.S1()) {
            return pm.M(58.0f);
        }
        Point point = pm.q;
        if (point.x > point.y) {
            return pm.M(48.0f);
        }
        return pm.M(56.0f);
    }

    public final void A(int i) {
        int i2;
        View[] viewArr = this.n;
        if (viewArr[i] != null) {
            return;
        }
        kpa kpaVar = new kpa(getContext());
        viewArr[i] = kpaVar;
        if (this.L0) {
            i2 = 17;
        } else {
            i2 = 19;
        }
        kpaVar.setGravity(i2);
        int i3 = this.z0;
        if (i3 != 0) {
            viewArr[i].setTextColor(i3);
        } else {
            bwe.W(viewArr[i], ave.u8, this.N0);
        }
        kpa kpaVar2 = viewArr[i];
        kpaVar2.setEmojiColor(kpaVar2.getTextColor());
        viewArr[i].setTypeface(pm.o());
        viewArr[i].setDrawablePadding(pm.M(4.0f));
        viewArr[i].setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        viewArr[i].setRightDrawableTopPadding(-pm.M(1.0f));
        if (this.K0) {
            this.J0.addView(viewArr[i], 0, g2i.e(-2, -2, 51));
        } else {
            addView(viewArr[i], 0, g2i.e(-2, -2, 51));
        }
    }

    public void C() {
        v5 v5Var = this.J;
        if (v5Var != null && this.N) {
            int childCount = v5Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = v5Var.getChildAt(i);
                if (childAt instanceof t7) {
                    ((t7) childAt).p();
                }
            }
            this.N = false;
            s();
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(this.J, property, 0.0f));
            if (this.U != null) {
                int i2 = 0;
                while (true) {
                    View[] viewArr = this.U;
                    if (i2 >= viewArr.length) {
                        break;
                    }
                    View view = viewArr[i2];
                    if (view != null) {
                        view.setVisibility(0);
                        arrayList.add(ObjectAnimator.ofFloat(this.U[i2], property, 1.0f));
                    }
                    i2++;
                }
            }
            boolean z = this.r0;
            kpa[] kpaVarArr = this.n;
            if (!z) {
                kpa kpaVar = kpaVarArr[0];
                if (kpaVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(kpaVar, property, 1.0f));
                }
                if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                    arrayList.add(ObjectAnimator.ofFloat(this.r, property, 1.0f));
                }
            }
            t6 t6Var = this.I;
            if (t6Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(t6Var, property, 1.0f));
            }
            int i3 = this.y;
            if (i3 != 0 && !this.T0) {
                if (en2.h(i3) < 0.699999988079071d) {
                    pm.p3((Activity) getContext(), false);
                } else {
                    pm.p3((Activity) getContext(), true);
                }
            } else {
                ws7.e().k(ws7.A4, new Object[0]);
            }
            AnimatorSet animatorSet = this.T;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.T = animatorSet2;
            animatorSet2.playTogether(arrayList);
            if (this.i1 != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new s5(this, (byte) 0));
                this.T.playTogether(ofFloat);
            }
            this.T.setDuration(200L);
            this.T.addListener(new x5(this, (byte) 0));
            this.T.start();
            if (!this.r0) {
                kpa kpaVar2 = kpaVarArr[0];
                if (kpaVar2 != null) {
                    kpaVar2.setVisibility(0);
                }
                if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                    this.r.setVisibility(0);
                }
            }
            t6 t6Var2 = this.I;
            if (t6Var2 != null) {
                t6Var2.setVisibility(0);
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof ze0) {
                    ((ze0) drawable).c(true, 0.0f);
                }
                this.e.setBackgroundDrawable(ave.d0(this.t0, 1, -1));
            }
        }
    }

    public final boolean D() {
        if (this.J != null && this.N) {
            return true;
        }
        return false;
    }

    public final boolean E(String str) {
        if (this.J != null && this.N) {
            String str2 = this.K;
            if (str2 == null) {
                if (str == null) {
                    return true;
                }
                return false;
            } else if (str2.equals(str)) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public boolean F() {
        return false;
    }

    public void G(boolean z) {
        float f;
        Property property;
        float f2;
        float f3;
        float f4;
        int i;
        this.r0 = z;
        s();
        AnimatorSet animatorSet = this.j1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.j1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        boolean F = F();
        if (!F) {
            kpa kpaVar = this.n[0];
            if (kpaVar != null) {
                arrayList.add(kpaVar);
            }
            if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                arrayList.add(this.r);
                kpa kpaVar2 = this.r;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                kpaVar2.setVisibility(i);
            }
        }
        float f5 = this.s0;
        float f6 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
        ofFloat.addUpdateListener(new s5(this, (byte) 2));
        this.j1.playTogether(ofFloat);
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            property = View.ALPHA;
            if (i2 >= size) {
                break;
            }
            View view = (View) arrayList.get(i2);
            float f7 = 0.95f;
            if (!z) {
                view.setVisibility(0);
                view.setAlpha(0.0f);
                view.setScaleX(0.95f);
                view.setScaleY(0.95f);
            }
            AnimatorSet animatorSet2 = this.j1;
            if (z) {
                f3 = 0.0f;
            } else {
                f3 = 1.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f3));
            AnimatorSet animatorSet3 = this.j1;
            if (z) {
                f4 = 0.95f;
            } else {
                f4 = 1.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(view, View.SCALE_Y, f4));
            AnimatorSet animatorSet4 = this.j1;
            if (!z) {
                f7 = 1.0f;
            }
            animatorSet4.playTogether(ObjectAnimator.ofFloat(view, View.SCALE_X, f7));
            i2++;
        }
        wf0 wf0Var = this.f;
        if (wf0Var != null) {
            wf0Var.setVisibility(0);
            AnimatorSet animatorSet5 = this.j1;
            wf0 wf0Var2 = this.f;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animatorSet5.playTogether(ObjectAnimator.ofFloat(wf0Var2, property, f2));
        }
        this.D0 = true;
        requestLayout();
        this.j1.addListener(new y5(this, arrayList, z, F));
        this.j1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof r57) {
                r57 r57Var = (r57) drawable;
                r57Var.h = true;
                if (z) {
                    f6 = 1.0f;
                }
                r57Var.a(true, f6);
            }
        }
    }

    public final void H() {
        t6 t6Var = this.I;
        int childCount = t6Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = t6Var.getChildAt(i);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.v()) {
                    t7Var.G();
                }
            }
        }
    }

    public void I(String str) {
        t6 t6Var = this.I;
        if (t6Var != null) {
            boolean z = this.r0;
            boolean z2 = !z;
            int childCount = t6Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = t6Var.getChildAt(i);
                if (childAt instanceof t7) {
                    t7 t7Var = (t7) childAt;
                    if (t7Var.v()) {
                        if (!z) {
                            t6Var.b.G(t7Var.U(z2));
                        }
                        t7Var.Q("", false);
                        t7Var.getSearchField().setSelection(0);
                        return;
                    }
                }
            }
        }
    }

    public final void J(RecyclerView recyclerView, int i, int i2) {
        float f;
        this.G1 = i;
        this.H1 = i2;
        this.F1 = pm.S1();
        cf2 cf2Var = new cf2(this, recyclerView, (byte) 19);
        recyclerView.l(new x(cf2Var, (byte) 1));
        if (this.E1) {
            cf2Var.run();
            return;
        }
        this.E1 = true;
        boolean canScrollVertically = recyclerView.canScrollVertically(-1);
        this.I1 = !canScrollVertically;
        if (!canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.J1 = f;
        o();
    }

    public final void K(int i, boolean z) {
        ImageView imageView;
        if (z) {
            this.u0 = i;
            if (this.N && (imageView = this.e) != null) {
                imageView.setBackgroundDrawable(ave.d0(i, 1, -1));
            }
            v5 v5Var = this.J;
            if (v5Var != null) {
                v5Var.r();
                return;
            }
            return;
        }
        this.t0 = i;
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setBackgroundDrawable(ave.d0(i, 1, -1));
        }
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.r();
        }
    }

    public void L(int i, boolean z) {
        if (z) {
            this.w0 = i;
            v5 v5Var = this.J;
            if (v5Var != null) {
                v5Var.s();
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof ze0) {
                    ((ze0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.v0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof ze0) {
                    ((ze0) drawable2).a(i);
                } else if (drawable2 instanceof r57) {
                    ((r57) drawable2).j = i;
                } else if ((drawable2 instanceof BitmapDrawable) || (drawable2 instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
            t6 t6Var = this.I;
            if (t6Var != null) {
                t6Var.s();
            }
        }
        ImageView imageView3 = this.e;
        if (imageView3 != null && this.g1) {
            imageView3.setColorFilter(new PorterDuffColorFilter(this.v0, PorterDuff.Mode.SRC_IN));
        }
    }

    public final void M(int i, boolean z) {
        int i2 = 0;
        if (z) {
            v5 v5Var = this.J;
            if (v5Var != null) {
                int childCount = v5Var.getChildCount();
                while (i2 < childCount) {
                    View childAt = v5Var.getChildAt(i2);
                    if (childAt instanceof t7) {
                        ((t7) childAt).J(i);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        t6 t6Var = this.I;
        if (t6Var != null) {
            int childCount2 = t6Var.getChildCount();
            while (i2 < childCount2) {
                View childAt2 = t6Var.getChildAt(i2);
                if (childAt2 instanceof t7) {
                    ((t7) childAt2).J(i);
                }
                i2++;
            }
        }
    }

    public final void N(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (z2) {
            v5 v5Var = this.J;
            if (v5Var != null) {
                int childCount = v5Var.getChildCount();
                while (i2 < childCount) {
                    View childAt = v5Var.getChildAt(i2);
                    if (childAt instanceof t7) {
                        ((t7) childAt).P(i, z);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        t6 t6Var = this.I;
        if (t6Var != null) {
            int childCount2 = t6Var.getChildCount();
            while (i2 < childCount2) {
                View childAt2 = t6Var.getChildAt(i2);
                if (childAt2 instanceof t7) {
                    ((t7) childAt2).P(i, z);
                }
                i2++;
            }
        }
    }

    public final void O(int i, boolean z) {
        if (z) {
            v5 v5Var = this.J;
            if (v5Var != null) {
                v5Var.setPopupItemsSelectorColor(i);
                return;
            }
            return;
        }
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.setPopupItemsSelectorColor(i);
        }
    }

    public final void P(int i, boolean z) {
        t6 t6Var = this.I;
        if (t6Var != null) {
            int childCount = t6Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = t6Var.getChildAt(i2);
                if (childAt instanceof t7) {
                    t7 t7Var = (t7) childAt;
                    if (t7Var.v()) {
                        if (z) {
                            t7Var.getSearchField().setHintTextColor(i);
                            return;
                        } else {
                            t7Var.getSearchField().setTextColor(i);
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        invalidate();
    }

    public final void R(CharSequence charSequence, cn cnVar) {
        int i;
        kpa[] kpaVarArr = this.n;
        if (charSequence != null && kpaVarArr[0] == null) {
            A(0);
        }
        kpa kpaVar = kpaVarArr[0];
        if (kpaVar != null) {
            if (charSequence != null && !this.r0) {
                i = 0;
            } else {
                i = 4;
            }
            kpaVar.setVisibility(i);
            kpa kpaVar2 = kpaVarArr[0];
            this.g0 = charSequence;
            kpaVar2.k(charSequence);
            if (this.G0) {
                cn cnVar2 = this.h0;
                if (qp8.B(cnVar2)) {
                    cnVar2.l(null);
                }
            }
            kpa kpaVar3 = kpaVarArr[0];
            this.h0 = cnVar;
            kpaVar3.i(cnVar);
            if (this.G0) {
                cn cnVar3 = this.h0;
                if (qp8.B(cnVar3)) {
                    cnVar3.l(kpaVarArr[0]);
                }
            }
            kpaVarArr[0].setRightDrawableOnClick(this.i0);
        }
        this.C0 = false;
    }

    public final void S(CharSequence charSequence, boolean z, long j, t43 t43Var) {
        boolean z2;
        float f;
        kpa[] kpaVarArr = this.n;
        if (kpaVarArr[0] != null && charSequence != null) {
            if (this.A0 && !TextUtils.isEmpty(this.E0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (this.r.getVisibility() != 0) {
                    this.r.setVisibility(0);
                    this.r.setAlpha(0.0f);
                }
                ViewPropertyAnimator animate = this.r.animate();
                if (z) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                qp8.t(animate, f, 220L);
            }
            kpa kpaVar = kpaVarArr[1];
            if (kpaVar != null) {
                if (kpaVar.getParent() != null) {
                    ((ViewGroup) kpaVarArr[1].getParent()).removeView(kpaVarArr[1]);
                }
                kpaVarArr[1] = null;
            }
            kpaVarArr[1] = kpaVarArr[0];
            kpaVarArr[0] = null;
            setTitle(charSequence);
            this.C0 = z;
            kpaVarArr[0].setAlpha(0.0f);
            if (!z2) {
                kpa kpaVar2 = kpaVarArr[0];
                int M = pm.M(20.0f);
                if (!z) {
                    M = -M;
                }
                kpaVar2.setTranslationY(M);
            }
            ViewPropertyAnimator duration = kpaVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
            if (t43Var != null) {
                duration.setInterpolator(t43Var);
            }
            duration.start();
            this.B0 = true;
            ViewPropertyAnimator alpha = kpaVarArr[1].animate().alpha(0.0f);
            if (!z2) {
                int M2 = pm.M(20.0f);
                if (z) {
                    M2 = -M2;
                }
                alpha.translationY(M2);
            }
            if (t43Var != null) {
                alpha.setInterpolator(t43Var);
            }
            alpha.setDuration(j).setListener(new z5(this, z2, z, (byte) 0)).start();
            requestLayout();
            return;
        }
        setTitle(charSequence);
    }

    public final void T(String str, int i, Runnable runnable) {
        String str2;
        boolean z;
        SpannableString spannableString;
        boolean z2;
        kpa kpaVar;
        int indexOf;
        SpannableStringBuilder spannableStringBuilder;
        if (this.f0 && this.x0.parentLayout != null) {
            Object[] objArr = this.k0;
            objArr[0] = str;
            objArr[1] = Integer.valueOf(i);
            objArr[2] = runnable;
            if (!this.m1) {
                String str3 = this.j0;
                if (str3 == null) {
                    if (str == null) {
                        return;
                    }
                } else if (str3.equals(str)) {
                    return;
                }
                this.j0 = str;
                cn cnVar = null;
                if (this.D1 != null) {
                    if (i == 2131751728) {
                        spannableStringBuilder = pm.J2(rf6.M0(2131743524, null), true, pm.M(2.6666667f), pm.M(2.0f));
                    } else {
                        spannableStringBuilder = null;
                    }
                    this.D1.b(spannableStringBuilder, true);
                }
                if (str != null) {
                    str2 = rf6.M0(i, str);
                } else {
                    CharSequence charSequence = this.g0;
                    cnVar = this.h0;
                    str2 = charSequence;
                }
                gk4 gk4Var = this.S0;
                if (str != null && (indexOf = TextUtils.indexOf(str2, "...")) >= 0) {
                    SpannableString valueOf = SpannableString.valueOf(str2);
                    gk4Var.a0(valueOf, indexOf);
                    z = true;
                    spannableString = valueOf;
                } else {
                    z = false;
                    spannableString = str2;
                }
                if (str != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.m0 = z2;
                kpa[] kpaVarArr = this.n;
                if ((spannableString == null || kpaVarArr[0] != null) && getMeasuredWidth() != 0 && ((kpaVar = kpaVarArr[0]) == null || kpaVar.getVisibility() == 0)) {
                    kpa kpaVar2 = kpaVarArr[0];
                    if (kpaVar2 != null) {
                        kpaVar2.animate().cancel();
                        kpa kpaVar3 = kpaVarArr[1];
                        if (kpaVar3 != null) {
                            kpaVar3.animate().cancel();
                        }
                        if (kpaVarArr[1] == null) {
                            A(1);
                        }
                        kpaVarArr[1].k(spannableString);
                        kpaVarArr[1].setDrawablePadding(pm.M(4.0f));
                        kpaVarArr[1].i(cnVar);
                        kpaVarArr[1].setRightDrawableOnClick(this.i0);
                        if (qp8.B(cnVar)) {
                            cnVar.l(kpaVarArr[1]);
                        }
                        if (z) {
                            gk4Var.c(kpaVarArr[1]);
                        }
                        this.m1 = true;
                        float alpha = kpaVarArr[0].getAlpha();
                        kpa kpaVar4 = kpaVarArr[1];
                        kpaVarArr[1] = kpaVarArr[0];
                        kpaVarArr[0] = kpaVar4;
                        kpaVar4.setAlpha(0.0f);
                        kpaVarArr[0].setTranslationY(-pm.M(20.0f));
                        kpaVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                        ViewPropertyAnimator alpha2 = kpaVarArr[1].animate().alpha(0.0f);
                        if (this.r == null) {
                            alpha2.translationY(pm.M(20.0f));
                        } else {
                            alpha2.scaleY(0.7f).scaleX(0.7f);
                        }
                        requestLayout();
                        this.D0 = true;
                        alpha2.setDuration(220L).setListener(new x5(this, (byte) 1)).start();
                    }
                } else {
                    A(0);
                    if (this.V) {
                        kpaVarArr[0].invalidate();
                        invalidate();
                    }
                    kpaVarArr[0].k(spannableString);
                    kpaVarArr[0].setDrawablePadding(pm.M(4.0f));
                    kpaVarArr[0].i(cnVar);
                    kpaVarArr[0].setRightDrawableOnClick(this.i0);
                    if (qp8.B(cnVar)) {
                        cnVar.l(kpaVarArr[0]);
                    }
                    if (z) {
                        gk4Var.c(kpaVarArr[0]);
                    } else {
                        gk4Var.Q(kpaVarArr[0]);
                    }
                }
                if (runnable == null) {
                    runnable = this.l0;
                }
                this.n0 = runnable;
            }
        }
    }

    public final void U(en0 en0Var, hn0 hn0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.T0 = true;
        this.V0 = z;
        this.Y0 = en0Var;
        this.Z0 = hn0Var;
        cn0 c = en0Var.c(this, null, false);
        c.q(hn0Var);
        c.r(pm.M(6.0f));
        this.a = c;
        if (z) {
            c.t(pm.M(18.33f), pm.M(23.0f), pm.M(23.0f), pm.M(18.33f));
        } else {
            c.s(pm.M(23.0f));
        }
        cn0 c2 = en0Var.c(this, null, false);
        c2.q(hn0Var);
        qp8.s(c2, pm.M(23.0f), 6.0f);
        this.b = c2;
        cn0 c3 = en0Var.c(this, null, false);
        c3.q(hn0Var);
        qp8.s(c3, pm.M(23.0f), 6.0f);
        this.c = c3;
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.setTranslationX(-pm.M(10.0f));
            this.I.setGlassMode(true);
        }
        v5 v5Var = this.J;
        if (v5Var != null) {
            v5Var.setTranslationX(-pm.M(10.0f));
            this.J.setGlassMode(true);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setTranslationX(pm.M(2.0f));
        }
    }

    public boolean V(View view) {
        if (this.P) {
            kpa[] kpaVarArr = this.n;
            if (view == kpaVarArr[0] || view == kpaVarArr[1] || view == this.r || view == this.I || view == this.e || view == this.s || view == this.J0) {
                return true;
            }
        }
        return false;
    }

    public void W(View[] viewArr, boolean[] zArr) {
        if (this.J != null && !this.N) {
            this.N = true;
            s();
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(this.J, property, 0.0f, 1.0f));
            if (viewArr != null) {
                for (View view : viewArr) {
                    if (view != null) {
                        arrayList.add(ObjectAnimator.ofFloat(view, property, 1.0f, 0.0f));
                    }
                }
            }
            this.U = viewArr;
            if (this.x == 0) {
                if (!this.r0) {
                    kpa kpaVar = this.n[0];
                    if (kpaVar != null) {
                        arrayList.add(ObjectAnimator.ofFloat(kpaVar, property, 0.0f));
                    }
                    if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                        arrayList.add(ObjectAnimator.ofFloat(this.r, property, 0.0f));
                    }
                }
                t6 t6Var = this.I;
                if (t6Var != null) {
                    arrayList.add(ObjectAnimator.ofFloat(t6Var, property, 0.0f));
                }
            }
            int i = this.x;
            if (i == 0) {
                i = this.y;
            }
            if (i != 0 && !this.T0) {
                if (en2.h(i) < 0.699999988079071d) {
                    pm.p3((Activity) getContext(), false);
                } else {
                    pm.p3((Activity) getContext(), true);
                }
            } else {
                ws7.e().k(ws7.A4, new Object[0]);
            }
            AnimatorSet animatorSet = this.T;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.T = animatorSet2;
            animatorSet2.playTogether(arrayList);
            if (this.i1 != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new s5(this, (byte) 1));
                this.T.playTogether(ofFloat);
            }
            this.T.setDuration(200L);
            this.T.addListener(new w5(this, zArr, (byte) 0));
            this.T.start();
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof ze0) {
                    ((ze0) drawable).c(true, 1.0f);
                }
                this.e.setBackgroundDrawable(ave.d0(this.u0, 1, -1));
            }
        }
    }

    public final void X() {
        boolean z;
        if (this.G0 && this.H0) {
            z = true;
        } else {
            z = false;
        }
        if (this.I0 != z) {
            this.I0 = z;
            gk4 gk4Var = this.S0;
            if (z) {
                gk4Var.b = true;
                AnimatorSet animatorSet = (AnimatorSet) gk4Var.e;
                if (!animatorSet.isRunning()) {
                    animatorSet.start();
                    return;
                }
                return;
            }
            gk4Var.b = false;
            ((AnimatorSet) gk4Var.e).cancel();
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.H1));
        hashSet.add(Integer.valueOf(this.G1));
    }

    @Override
    public final void b(yoa yoaVar, t7 t7Var) {
        this.d1 = yoaVar;
        this.e1 = t7Var;
        invalidate();
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        int M;
        int M2 = pm.M(6.0f);
        float f = 0.0f;
        if (t7Var.getParent() == this.I && this.c != null && !this.z1 && !this.U0 && this.p1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
            rectF.set(this.c.getBounds());
            float f2 = M2;
            rectF.inset(f2, f2);
            return true;
        }
        float M3 = pm.M(46.0f) / 2.0f;
        View view = (View) t7Var.getParent();
        if (view != null) {
            f = view.getX();
        }
        float width = (t7Var.getWidth() / 2.0f) + t7Var.getX() + f;
        float height = ((getHeight() - this.S) - ((getCurrentActionBarHeight() + M) / 2.0f)) + M3;
        rectF.set(width - M3, height - M3, width + M3, height + M3);
        return false;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        boolean z;
        int i2;
        t7 t7Var;
        int i3;
        int i4;
        float f;
        int i5;
        o82 o82Var;
        kpa[] kpaVarArr;
        kpa kpaVar;
        int M = pm.M(6.0f);
        int M2 = pm.M(46.0f);
        float actionModeFactor = getActionModeFactor();
        if (this.w1) {
            i = this.u1;
        } else {
            i = (int) this.s1.f;
        }
        if (this.x1) {
            i = Math.max((int) ((1.0f - this.p1) * this.v1), i);
        }
        ImageView imageView = this.e;
        if (imageView != null && imageView.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        int height = ((getHeight() - this.S) - ((getCurrentActionBarHeight() + M2) / 2)) - M;
        int i6 = M << 1;
        int i7 = height + M2 + i6;
        cn0 cn0Var = this.a;
        zn0 zn0Var = this.t1;
        if (cn0Var != null && !this.U0 && this.A1) {
            if (this.L0 && (kpaVar = (kpaVarArr = this.n)[0]) != null && kpaVar.getVisibility() == 0) {
                i2 = 0;
                int M3 = pm.M(48.0f) + ((int) Math.ceil(kpaVarArr[0].getTextWidth())) + i6;
                int round = Math.round(kpaVarArr[0].getTranslationX()) + ((getWidth() - M3) / 2);
                this.a.setBounds(round, height, M3 + round, i7);
                if (!this.X0) {
                    this.a.draw(canvas);
                }
            } else {
                i2 = 0;
                if (!this.w1 && !this.x1) {
                    i4 = (int) (M * zn0Var.e);
                } else if (i > 0) {
                    i4 = M;
                } else {
                    i4 = 0;
                }
                int i8 = i4 + i;
                int i9 = M + M2;
                int max = Math.max(i8, i9);
                o82 o82Var2 = this.W0;
                zn0 zn0Var2 = this.r1;
                float f2 = 0.0f;
                if (o82Var2 == null) {
                    f = 0.0f;
                } else {
                    f = 1.0f - zn0Var2.e;
                }
                int Y1 = pm.Y1(f, i8, max);
                if (z) {
                    i5 = i9;
                } else {
                    i5 = 0;
                }
                if (this.W0 != null) {
                    f2 = 1.0f - zn0Var2.e;
                }
                int Y12 = pm.Y1(f2, i5, i9);
                int width = getWidth() - Y1;
                int i10 = width - Y12;
                if (this.W0 != null) {
                    int Y13 = pm.Y1(Math.max(this.p1, actionModeFactor), Math.min(i10, ((int) this.q1.f) + i6), i10);
                    Y12 = ((width + Y12) - Y13) / 2;
                    width = Y12 + Y13;
                    float M4 = pm.M(3.0f) + ((Y12 - ((ViewGroup.MarginLayoutParams) this.W0.getLayoutParams()).leftMargin) - this.W0.getLeftPadding()) + M;
                    this.W0.setTranslationX(M4);
                    this.W0.setPivotX((o82Var.getMeasuredWidth() / 2.0f) - M4);
                }
                this.a.setBounds(Y12, height, width, i7);
                if (!this.X0) {
                    this.a.draw(canvas);
                }
            }
        } else {
            i2 = 0;
        }
        cn0 cn0Var2 = this.b;
        if (cn0Var2 != null && z) {
            cn0Var2.setBounds(i2, height, M2 + i6, i7);
            this.b.draw(canvas);
        }
        if (this.c != null && i > 0 && !this.U0 && !this.z1 && ((t7Var = this.e1) == null || t7Var.getParent() != this.I || !c(this.e1, this.f1))) {
            this.c.setBounds((getWidth() - Math.max(M2, i)) - i6, height, getWidth(), i7);
            cn0 cn0Var3 = this.c;
            if (this.w1) {
                i3 = 255;
            } else {
                i3 = (int) (zn0Var.e * 255.0f);
            }
            cn0Var3.setAlpha(i3);
            this.c.draw(canvas);
        }
        if (this.P0 && this.y != 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            Rect rect = this.R0;
            rect.set(0, 0, measuredWidth, measuredHeight);
            int i11 = this.y;
            Paint paint = this.Q0;
            paint.setColor(i11);
            this.O0.b(canvas, getY(), rect, paint);
        }
        this.y1 = true;
        if (this.o1) {
            ImageView imageView2 = this.e;
            if (imageView2 != null && imageView2.getVisibility() == 0) {
                drawChild(canvas, this.e, getDrawingTime());
                return;
            }
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (this.W0 != null && this.T0 && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            float f = x;
            float f2 = y;
            View B = B(this, f, f2, this.W0);
            if (B == null) {
                B = B(this, f, f2, null);
            }
            cn0 cn0Var = this.a;
            boolean z3 = true;
            if (cn0Var != null && cn0Var.getBounds().contains(x, y)) {
                z = true;
            } else {
                z = false;
            }
            if (B != null && B != this.W0) {
                cn0 cn0Var2 = this.b;
                if (cn0Var2 != null && cn0Var2.getBounds().contains(x, y)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z4 = z | z2;
                cn0 cn0Var3 = this.c;
                if (cn0Var3 == null || !cn0Var3.getBounds().contains(x, y)) {
                    z3 = false;
                }
                z = z4 | z3;
            }
            if (!z) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r21, android.view.View r22, long r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ActionBar.a.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean e(String str) {
        if (this.J != null) {
            String str2 = this.K;
            if (str2 == null) {
                if (str == null) {
                    return true;
                }
                return false;
            } else if (str2.equals(str)) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean g(t7 t7Var) {
        return false;
    }

    public e6 getActionBarMenuOnItemClick() {
        return this.y0;
    }

    public t6 getActionMode() {
        return this.J;
    }

    public float getActionModeFactor() {
        v5 v5Var = this.J;
        if (v5Var != null) {
            return v5Var.getAlpha();
        }
        return 0.0f;
    }

    public FrameLayout getAdditionalSubTitleOverlayContainer() {
        return this.D1;
    }

    public kpa getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public ao5 getBackButtonState() {
        return this.d;
    }

    public int getBackgroundColor() {
        return this.y;
    }

    @Override
    public int getButtonsGlassBackgroundColor() {
        hn0 hn0Var = this.Z0;
        if (hn0Var != null) {
            return hn0Var.a(hn0Var.e);
        }
        return 0;
    }

    @Override
    public um0 getButtonsGlassColorProvider() {
        return this.Z0;
    }

    public boolean getCastShadows() {
        return this.o0;
    }

    public int getExtraHeight() {
        return this.S;
    }

    public int getMeasuredHeightNoExtra() {
        return getMeasuredHeight() - this.S;
    }

    @Override
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public um0 getMenuGlassColorProvider() {
        return this.Z0;
    }

    @Override
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override
    public View getMenuLiftedView() {
        return null;
    }

    @Override
    public int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public wue getMenuResourcesProvider() {
        return this.N0;
    }

    @Override
    public int getMenuRise() {
        return this.c1;
    }

    @Override
    public int getMenuShiftX() {
        return 0;
    }

    @Override
    public int getMenuShiftY() {
        return 0;
    }

    @Override
    public View getMenuView() {
        return this.I;
    }

    public boolean getOccupyStatusBar() {
        return this.M;
    }

    @Override
    public yoa getOpenMenuOverlay() {
        return this.d1;
    }

    public wf0 getSearchAvatarImageView() {
        return this.f;
    }

    public int getShadowAlpha() {
        return this.p0;
    }

    public int getStatusBarInset() {
        int i = this.n1;
        if (i >= 0) {
            return i;
        }
        return pm.m;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r != null && (charSequence = this.E0) != null) {
            return charSequence.toString();
        }
        return null;
    }

    public int getSubtitleColorInternal() {
        kpa kpaVar = this.r;
        if (kpaVar != null) {
            return kpaVar.getTextColor();
        }
        return 0;
    }

    public kpa getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        kpa kpaVar = this.n[0];
        if (kpaVar == null) {
            return null;
        }
        return kpaVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.z0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        float f;
        kpa kpaVar = this.n[0];
        if (kpaVar == null) {
            TextPaint textPaint = new TextPaint(1);
            if (!pm.S1() && getResources().getConfiguration().orientation == 2) {
                f = 18.0f;
            } else {
                f = 20.0f;
            }
            textPaint.setTextSize(pm.M(f));
            return textPaint.getFontMetricsInt();
        }
        return kpaVar.getPaint().getFontMetricsInt();
    }

    public kpa getTitleTextView() {
        return this.n[0];
    }

    public kpa getTitleTextView2() {
        return this.n[1];
    }

    public FrameLayout getTitlesContainer() {
        return this.J0;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final float j(RectF rectF) {
        zo6.b(this, rectF);
        return 0.0f;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override
    public final cn0 m(yoa yoaVar) {
        en0 en0Var = this.a1;
        if (en0Var == null) {
            en0Var = this.Y0;
        }
        if (en0Var == null) {
            return null;
        }
        cn0 c = en0Var.c(yoaVar, null, false);
        c.q(this.Z0);
        qp8.s(c, pm.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    public final void o() {
        float f;
        int u0;
        int u02;
        if (this.E1) {
            if (this.F1) {
                f = 1.0f;
            } else {
                f = this.J1;
            }
            int i = this.H1;
            wue wueVar = this.N0;
            if (i == -1) {
                u0 = 0;
            } else {
                u0 = ave.u0(i, wueVar);
            }
            int i2 = this.G1;
            if (i2 == -1) {
                u02 = 0;
            } else {
                u02 = ave.u0(i2, wueVar);
            }
            if (u02 == 0) {
                u02 = en2.p(u0, 0);
            }
            if (u0 == 0) {
                u0 = en2.p(u02, 0);
            }
            setBackgroundColor(en2.f(f, u0, u02));
            setShadowAlpha((int) ((1.0f - f) * 255.0f));
            if (this.P0) {
                invalidate();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G0 = true;
        X();
        if (this.N) {
            int i = this.x;
            if (i == 0) {
                i = this.y;
            }
            if (i != 0 && !this.T0) {
                if (en2.h(i) < 0.699999988079071d) {
                    pm.p3((Activity) getContext(), false);
                } else {
                    pm.p3((Activity) getContext(), true);
                }
            } else {
                ws7.e().k(ws7.A4, new Object[0]);
            }
        }
        cn cnVar = this.h0;
        if (qp8.B(cnVar)) {
            cnVar.l(this.n[0]);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G0 = false;
        X();
        if (this.N) {
            int i = this.y;
            if (i != 0 && this.x != 0 && !this.T0) {
                if (en2.h(i) < 0.699999988079071d) {
                    pm.p3((Activity) getContext(), false);
                } else {
                    pm.p3((Activity) getContext(), true);
                }
            } else {
                ws7.e().k(ws7.A4, new Object[0]);
            }
        }
        cn cnVar = this.h0;
        if (qp8.B(cnVar)) {
            cnVar.l(null);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable z0;
        if (this.V && !this.m0 && !rf6.a0 && motionEvent.getAction() == 0 && (z0 = ave.z0()) != null && z0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.c0 = true;
            bra braVar = this.W;
            kpa[] kpaVarArr = this.n;
            if (braVar == null) {
                this.a0 = null;
                this.W = new bra(0);
                kpaVarArr[0].invalidate();
                invalidate();
            } else {
                this.W = null;
                ?? obj = new Object();
                obj.c = new ArrayList();
                obj.d = new ArrayList();
                Paint paint = new Paint(1);
                obj.b = paint;
                paint.setStrokeWidth(pm.M(1.5f));
                paint.setColor(ave.v0(null, ave.u8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) obj.d).add(new wl4(obj));
                }
                this.a0 = obj;
                kpaVarArr[0].invalidate();
                invalidate();
            }
        }
        View.OnTouchListener onTouchListener = this.M0;
        if ((onTouchListener != null && onTouchListener.onTouch(this, motionEvent)) || super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public void onLayout(boolean r14, int r15, int r16, int r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ActionBar.a.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ActionBar.a.onMeasure(int, int):void");
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.R) {
            return false;
        }
        if (!super.onTouchEvent(motionEvent) && !this.Q) {
            return false;
        }
        return true;
    }

    public final void p() {
        if (!rf6.a0) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.setOrdering(0);
            transitionSet.addTransition(new Fade());
            transitionSet.addTransition(new b6((byte) 0));
            this.D0 = false;
            transitionSet.setDuration(220L);
            transitionSet.setInterpolator((TimeInterpolator) t43.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
    }

    public final void q(boolean z) {
        boolean z2;
        float f;
        o82 o82Var = this.W0;
        if (o82Var == null) {
            return;
        }
        l82 l82Var = o82Var.e;
        if (l82Var != null && l82Var.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int min = Math.min(getMeasuredWidth() - pm.M(116.0f), this.W0.getVisualWidth());
        la4 la4Var = this.q1;
        if (z) {
            if (la4Var.h) {
                f = la4Var.g;
            } else {
                f = la4Var.f;
            }
            float f2 = min;
            if (f != f2) {
                la4Var.a(f2);
            }
        } else {
            la4Var.c(min);
        }
        this.r1.a(z2, z);
    }

    public final void r() {
        int i;
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (!(drawable instanceof ze0) && !(drawable instanceof r57)) {
                i = 0;
            } else {
                i = 2;
            }
            if (this.e.getLayerType() != i) {
                this.e.setLayerType(i, null);
                this.e.invalidate();
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.L) {
            return;
        }
        super.requestLayout();
    }

    public final void s() {
        int i;
        int i2;
        float f;
        t6 t6Var = this.I;
        boolean z = false;
        if (t6Var != null) {
            i = (t6Var.getItemsWidth() - pm.M(1.0f)) - pm.M(1.0f);
        } else {
            i = 0;
        }
        int max = Math.max(0, i);
        v5 v5Var = this.J;
        if (v5Var != null) {
            i2 = (v5Var.getItemsWidth() - pm.M(1.0f)) - pm.M(1.0f);
        } else {
            i2 = 0;
        }
        int max2 = Math.max(0, i2);
        Typeface typeface = pm.a;
        if (this.N) {
            max = max2;
        }
        if (max > 0) {
            z = true;
        }
        this.t1.a(z, this.y1);
        la4 la4Var = this.s1;
        if (la4Var.h) {
            f = la4Var.g;
        } else {
            f = la4Var.f;
        }
        float f2 = max;
        if (f != f2) {
            if (this.y1) {
                la4Var.a(f2);
            } else {
                la4Var.c(f2);
            }
        }
    }

    public void setActionBarMenuOnItemClick(e6 e6Var) {
        this.y0 = e6Var;
    }

    public void setActionModeColor(int i) {
        v5 v5Var = this.J;
        if (v5Var != null) {
            awe aweVar = bwe.a;
            v5Var.setTag(2131296711, null);
            this.J.setBackgroundColor(i);
        }
    }

    public void setActionModeOverrideColor(int i) {
        this.x = i;
    }

    public void setActionModeTopColor(int i) {
        View view = this.w;
        if (view != null) {
            bwe.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(l2a l2aVar) {
        float f;
        int i = ave.U6;
        int i2 = ave.m8;
        this.G1 = i;
        this.H1 = i2;
        this.F1 = pm.S1();
        o();
        cf2 cf2Var = new cf2(this, l2aVar, (byte) 18);
        l2aVar.P.add(cf2Var);
        if (this.E1) {
            cf2Var.run();
            return;
        }
        this.E1 = true;
        boolean canScrollVertically = l2aVar.canScrollVertically(-1);
        this.I1 = !canScrollVertically;
        if (!canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.J1 = f;
        o();
    }

    public void setAddToContainer(boolean z) {
        this.O = z;
    }

    public void setAdditionalTextLeft(int i) {
        this.k1 = i;
    }

    public void setAllowOverlayTitle(boolean z) {
        this.f0 = z;
    }

    public void setBackButtonContentDescription(CharSequence charSequence) {
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setBackButtonDrawable(Drawable drawable) {
        int i;
        float f;
        if (this.e == null) {
            x();
        }
        ImageView imageView = this.e;
        if (drawable == null) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        ImageView imageView2 = this.e;
        this.h = drawable;
        imageView2.setImageDrawable(drawable);
        if (drawable instanceof ze0) {
            ze0 ze0Var = (ze0) drawable;
            if (D()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ze0Var.c(false, f);
            ze0Var.b(this.w0);
            ze0Var.a(this.v0);
        } else if (drawable instanceof r57) {
            r57 r57Var = (r57) drawable;
            r57Var.k = this.y;
            r57Var.j = this.v0;
        } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
            this.e.setColorFilter(new PorterDuffColorFilter(this.v0, PorterDuff.Mode.SRC_IN));
        }
        if (this.g1) {
            this.e.setColorFilter(new PorterDuffColorFilter(this.v0, PorterDuff.Mode.SRC_IN));
        }
        r();
    }

    public void setBackButtonImage(int i) {
        int i2;
        if (this.e == null) {
            x();
        }
        ImageView imageView = this.e;
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        imageView.setVisibility(i2);
        this.e.setImageResource(i);
        this.e.setColorFilter(new PorterDuffColorFilter(this.v0, PorterDuff.Mode.SRC_IN));
        r();
    }

    @Override
    public void setBackgroundColor(int i) {
        this.y = i;
        if (!this.P0) {
            super.setBackgroundColor(i);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof r57) {
                ((r57) drawable).k = i;
            }
        }
    }

    public void setCastShadows(boolean z) {
        if (this.o0 != z && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
            invalidate();
        }
        this.o0 = z;
    }

    public void setCenterTitleAndGlass(boolean z) {
        int i;
        if (this.L0 == z) {
            return;
        }
        this.L0 = z;
        kpa[] kpaVarArr = this.n;
        int length = kpaVarArr.length;
        int i2 = 0;
        while (true) {
            i = 19;
            if (i2 >= length) {
                break;
            }
            kpa kpaVar = kpaVarArr[i2];
            if (kpaVar != null) {
                if (z) {
                    i = 17;
                }
                kpaVar.setGravity(i);
            }
            i2++;
        }
        kpa kpaVar2 = this.r;
        if (kpaVar2 != null) {
            if (z) {
                i = 17;
            }
            kpaVar2.setGravity(i);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(o82 o82Var) {
        this.W0 = o82Var;
    }

    public void setClipContent(boolean z) {
        this.P = z;
    }

    public void setDrawBackButton(boolean z) {
        this.F0 = z;
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.invalidate();
        }
    }

    public void setDrawBlurBackground(f6 f6Var) {
        this.P0 = true;
        this.O0 = f6Var;
        setBackground(null);
    }

    public void setDrawGlassTitle(boolean z) {
        if (this.A1 != z) {
            this.A1 = z;
            invalidate();
        }
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setEnabled(z);
        }
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.setEnabled(z);
        }
        v5 v5Var = this.J;
        if (v5Var != null) {
            v5Var.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        this.S = i;
        v5 v5Var = this.J;
        if (v5Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) v5Var.getLayoutParams();
            layoutParams.bottomMargin = this.S;
            this.J.setLayoutParams(layoutParams);
        }
    }

    public void setForceSkipTouches(boolean z) {
        this.R = z;
    }

    public void setForcedMenuMinWidth(int i) {
        this.x1 = true;
        if (this.v1 != i) {
            this.v1 = i;
            invalidate();
        }
    }

    public void setForcedMenuWidth(int i) {
        this.w1 = true;
        if (this.u1 != i) {
            this.u1 = i;
            invalidate();
        }
    }

    public void setGlassCenterAlpha(int i) {
        if (this.C1 != i) {
            this.C1 = i;
            invalidate();
        }
        cn0 cn0Var = this.a;
        if (cn0Var != null && cn0Var.c != i) {
            cn0Var.setAlpha(i);
            invalidate();
        }
    }

    public void setInterceptTouchEventListener(View.OnTouchListener onTouchListener) {
        this.M0 = onTouchListener;
    }

    public void setInterceptTouches(boolean z) {
        this.Q = z;
    }

    @Override
    public void setMenuGlassFrostedProgress(float f) {
        h45 h45Var = this.b1;
        if (h45Var != null) {
            h45Var.l(f);
        }
    }

    public void setMenuOffsetSuppressed(boolean z) {
        this.H = z;
    }

    public void setMenuRise(int i) {
        this.c1 = i;
    }

    public void setOccupyStatusBar(boolean z) {
        int i;
        this.M = z;
        v5 v5Var = this.J;
        if (v5Var != null) {
            if (z) {
                i = getStatusBarInset();
            } else {
                i = 0;
            }
            v5Var.setPadding(0, i, 0, 0);
        }
    }

    public void setOnActionModeFactorChangeListener(Runnable runnable) {
        this.h1 = runnable;
    }

    public void setOverlayTitleAnimation(boolean z) {
        this.A0 = z;
    }

    public void setRightDrawableOnClick(View.OnClickListener onClickListener) {
        this.i0 = onClickListener;
        kpa[] kpaVarArr = this.n;
        kpa kpaVar = kpaVarArr[0];
        if (kpaVar != null) {
            kpaVar.setRightDrawableOnClick(onClickListener);
        }
        kpa kpaVar2 = kpaVarArr[1];
        if (kpaVar2 != null) {
            kpaVar2.setRightDrawableOnClick(this.i0);
        }
    }

    public void setSearchAvatarImageView(wf0 wf0Var) {
        wf0 wf0Var2 = this.f;
        if (wf0Var2 != wf0Var) {
            if (wf0Var2 != null) {
                removeView(wf0Var2);
            }
            this.f = wf0Var;
            if (wf0Var != null) {
                addView(wf0Var);
            }
        }
    }

    public void setSearchCursorColor(int i) {
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.setSearchCursorColor(i);
        }
    }

    public void setSearchFactor(float f) {
        if (this.p1 != f) {
            this.p1 = f;
            invalidate();
        }
    }

    public void setSearchFieldText(String str) {
        this.I.setSearchFieldText(str);
    }

    public void setSearchFilter(yj4 yj4Var) {
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.setFilter(yj4Var);
        }
    }

    public void setShadowAlpha(int i) {
        if (this.p0 == i) {
            return;
        }
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
            invalidate();
        }
        this.p0 = i;
    }

    public void setSkipDrawChild(boolean z) {
        if (this.o1 != z) {
            this.o1 = z;
            invalidate();
        }
    }

    public void setStatusBarInsetOverride(int i) {
        int i2;
        if (this.n1 != i) {
            this.n1 = i;
            v5 v5Var = this.J;
            if (v5Var != null) {
                if (this.M) {
                    i2 = getStatusBarInset();
                } else {
                    i2 = 0;
                }
                v5Var.setPadding(0, i2, 0, 0);
            }
            requestLayout();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        int i;
        if (charSequence != null && this.r == null) {
            z();
        }
        if (this.r != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            kpa kpaVar = this.r;
            if (!isEmpty && !this.r0) {
                i = 0;
            } else {
                i = 8;
            }
            kpaVar.setVisibility(i);
            this.r.setAlpha(1.0f);
            if (!isEmpty) {
                this.r.l(charSequence, false);
            }
            this.E0 = charSequence;
        }
    }

    public void setSubtitleColor(int i) {
        if (this.r == null) {
            z();
        }
        bwe.q(this.r);
        this.r.setTextColor(i);
    }

    public void setSupportsHolidayImage(boolean z) {
        this.V = z;
        if (z) {
            this.b0 = new Paint.FontMetricsInt();
            this.d0 = new Rect();
        }
        invalidate();
    }

    public void setTitle(CharSequence charSequence) {
        R(charSequence, null);
    }

    public void setTitleActionRunnable(Runnable runnable) {
        this.n0 = runnable;
        this.l0 = runnable;
    }

    public void setTitleColor(int i) {
        kpa[] kpaVarArr = this.n;
        if (kpaVarArr[0] == null) {
            A(0);
        }
        this.z0 = i;
        bwe.q(kpaVarArr[0]);
        kpaVarArr[0].setTextColor(i);
        kpaVarArr[0].setEmojiColor(i);
        kpa kpaVar = kpaVarArr[1];
        if (kpaVar != null) {
            bwe.q(kpaVar);
            kpaVarArr[1].setTextColor(i);
            kpaVarArr[1].setEmojiColor(i);
        }
    }

    public void setTitleRightMargin(int i) {
        this.e0 = i;
    }

    public void setTitleScrollNonFitText(boolean z) {
        this.n[0].setScrollNonFitText(z);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        if (this.P) {
            invalidate();
        }
    }

    public void t(boolean z) {
        t6 t6Var;
        if (this.r0 && (t6Var = this.I) != null) {
            t6Var.h(z);
        }
    }

    public final t6 u() {
        return v(null);
    }

    @Override
    public final void updateColors() {
        o();
        cn0 cn0Var = this.a;
        if (cn0Var != null) {
            cn0Var.updateColors();
        }
        cn0 cn0Var2 = this.c;
        if (cn0Var2 != null) {
            cn0Var2.updateColors();
        }
        cn0 cn0Var3 = this.b;
        if (cn0Var3 != null) {
            cn0Var3.updateColors();
        }
        d6 d6Var = this.D1;
        if (d6Var != null) {
            d6Var.c();
        }
    }

    public final t6 v(String str) {
        float f;
        int i;
        boolean e = e(str);
        v5 v5Var = this.J;
        if (e) {
            return v5Var;
        }
        if (v5Var != null) {
            removeView(v5Var);
            this.J = null;
        }
        this.K = str;
        v5 v5Var2 = new v5(this, getContext(), this);
        this.J = v5Var2;
        if (this.T0) {
            f = -pm.M(10.0f);
        } else {
            f = 0.0f;
        }
        v5Var2.setTranslationX(f);
        this.J.setGlassMode(this.T0);
        v5 v5Var3 = this.J;
        v5Var3.c = true;
        v5Var3.setClickable(true);
        if (!this.T0) {
            bwe.h(ave.q8, this.N0, this.J);
        }
        addView(this.J, indexOfChild(this.e));
        v5 v5Var4 = this.J;
        if (this.M) {
            i = getStatusBarInset();
        } else {
            i = 0;
        }
        v5Var4.setPadding(0, i, 0, 0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.J.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.bottomMargin = this.S;
        layoutParams.gravity = 5;
        this.J.setLayoutParams(layoutParams);
        this.J.setVisibility(4);
        return this.J;
    }

    public final void w() {
        if (this.s != null) {
            return;
        }
        kpa kpaVar = new kpa(getContext());
        this.s = kpaVar;
        kpaVar.setGravity(3);
        this.s.setVisibility(8);
        bwe.W(this.s, ave.v8, this.N0);
        addView(this.s, 0, g2i.e(-2, -2, 51));
    }

    public final void x() {
        if (this.e != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setBackgroundDrawable(ave.d0(this.t0, 1, -1));
        this.e.setPadding(pm.M(1.0f), 0, 0, 0);
        addView(this.e, g2i.e(54, 54, 51));
        this.e.setOnClickListener(new t5(this, (byte) 1));
        this.e.setContentDescription(rf6.M0(2131754874, null));
    }

    public final t6 y() {
        t6 t6Var = this.I;
        if (t6Var != null) {
            return t6Var;
        }
        t6 t6Var2 = new t6(getContext(), this);
        this.I = t6Var2;
        addView(t6Var2, 0, g2i.e(-2, -1, 5));
        return this.I;
    }

    public final void z() {
        if (this.r != null) {
            return;
        }
        kpa kpaVar = new kpa(getContext());
        this.r = kpaVar;
        kpaVar.setGravity(3);
        this.r.setVisibility(8);
        bwe.W(this.r, ave.v8, this.N0);
        addView(this.r, 0, g2i.e(-2, -2, 51));
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void G0(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        J(recyclerView, ave.U6, ave.m8);
    }
}
