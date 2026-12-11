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
public class a extends FrameLayout implements za4, bwb, v77 {
    public boolean A0;
    public c6 A1;
    public CharSequence B0;
    public boolean B1;
    public boolean C0;
    public boolean C1;
    public boolean D0;
    public int D1;
    public boolean E;
    public boolean E0;
    public int E1;
    public s6 F;
    public boolean F0;
    public boolean F1;
    public u5 G;
    public b6 G0;
    public float G1;
    public String H;
    public boolean H0;
    public ValueAnimator H1;
    public boolean I;
    public boolean I0;
    public boolean J;
    public View.OnTouchListener J0;
    public boolean K;
    public final ewb K0;
    public boolean L;
    public e6 L0;
    public boolean M;
    public boolean M0;
    public boolean N;
    public final Paint N0;
    public boolean O;
    public final Rect O0;
    public int P;
    public final hl4 P0;
    public AnimatorSet Q;
    public boolean Q0;
    public View[] R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public awa T;
    public aa2 T0;
    public ym4 U;
    public boolean U0;
    public Paint.FontMetricsInt V;
    public tm0 V0;
    public boolean W;
    public xm0 W0;
    public tm0 X0;
    public t45 Y0;
    public int Z0;
    public rm0 a;
    public Rect a0;
    public zta a1;
    public rm0 b;
    public int b0;
    public t7 b1;
    public rm0 c;
    public boolean c0;
    public final RectF c1;
    public final dq5 d;
    public CharSequence d0;
    public boolean d1;
    public ImageView e;
    public nm e0;
    public Runnable e1;
    public lf0 f;
    public View.OnClickListener f0;
    public b59 f1;
    public String g0;
    public AnimatorSet g1;
    public Drawable h;
    public final Object[] h0;
    public int h1;
    public Runnable i0;
    public int i1;
    public boolean j0;
    public boolean j1;
    public Runnable k0;
    public int k1;
    public boolean l0;
    public boolean l1;
    public int m0;
    public float m1;
    public final kua[] n;
    public boolean n0;
    public final ab4 n1;
    public boolean o0;
    public final on0 o1;
    public float p0;
    public final ab4 p1;
    public int q0;
    public final on0 q1;
    public kua r;
    public int r0;
    public int r1;
    public kua s;
    public int s0;
    public int s1;
    public int t0;
    public boolean t1;
    public e u0;
    public boolean u1;
    public d6 v0;
    public boolean v1;
    public View w;
    public int w0;
    public boolean w1;
    public int x;
    public boolean x0;
    public boolean x1;
    public int y;
    public boolean y0;
    private Path y1;
    public boolean z0;
    public int z1;

    public a(Context context, ewb ewbVar) {
        super(context);
        this.d = dq5.a;
        this.n = new kua[2];
        this.J = true;
        this.L = true;
        this.N = true;
        this.h0 = new Object[3];
        this.l0 = true;
        this.m0 = 255;
        this.w0 = 0;
        this.N0 = new Paint();
        this.O0 = new Rect();
        this.P0 = new hl4(this);
        this.c1 = new RectF();
        this.k1 = -1;
        r63 r63Var = r63.h;
        this.n1 = new ab4(0, this, r63Var, 380L);
        this.o1 = new on0(0, this, r63Var, 380L, false);
        this.p1 = new ab4(0, this, r63Var, 320L);
        this.q1 = new on0(0, this, r63Var, 320L, false);
        this.x1 = true;
        this.z1 = 255;
        this.F1 = true;
        this.G1 = 1.0f;
        this.K0 = ewbVar;
        setOnClickListener(new s5(this, (byte) 0));
    }

    public static View A(a aVar, float f, float f2, View view) {
        for (int childCount = aVar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = aVar.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && childAt != view && f >= childAt.getX() && f <= childAt.getX() + childAt.getWidth() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public static int getCurrentActionBarHeight() {
        if (am.R1()) {
            return am.M(58.0f);
        }
        Point point = am.q;
        if (point.x > point.y) {
            return am.M(48.0f);
        }
        return am.M(56.0f);
    }

    public void B() {
        u5 u5Var = this.G;
        if (u5Var != null && this.K) {
            int childCount = u5Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = u5Var.getChildAt(i);
                if (childAt instanceof t7) {
                    ((t7) childAt).p();
                }
            }
            this.K = false;
            r();
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(this.G, property, 0.0f));
            if (this.R != null) {
                int i2 = 0;
                while (true) {
                    View[] viewArr = this.R;
                    if (i2 >= viewArr.length) {
                        break;
                    }
                    View view = viewArr[i2];
                    if (view != null) {
                        view.setVisibility(0);
                        arrayList.add(ObjectAnimator.ofFloat(this.R[i2], property, 1.0f));
                    }
                    i2++;
                }
            }
            boolean z = this.o0;
            kua[] kuaVarArr = this.n;
            if (!z) {
                kua kuaVar = kuaVarArr[0];
                if (kuaVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(kuaVar, property, 1.0f));
                }
                if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                    arrayList.add(ObjectAnimator.ofFloat(this.r, property, 1.0f));
                }
            }
            s6 s6Var = this.F;
            if (s6Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(s6Var, property, 1.0f));
            }
            int i3 = this.y;
            if (i3 != 0 && !this.Q0) {
                if (vo2.h(i3) < 0.699999988079071d) {
                    am.n3((Activity) getContext(), false);
                } else {
                    am.n3((Activity) getContext(), true);
                }
            } else {
                ru7.e().k(ru7.w4, new Object[0]);
            }
            AnimatorSet animatorSet = this.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.Q = animatorSet2;
            animatorSet2.playTogether(arrayList);
            if (this.f1 != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new r5(this, (byte) 0));
                this.Q.playTogether(ofFloat);
            }
            this.Q.setDuration(200L);
            this.Q.addListener(new w5(this, (byte) 0));
            this.Q.start();
            if (!this.o0) {
                kua kuaVar2 = kuaVarArr[0];
                if (kuaVar2 != null) {
                    kuaVar2.setVisibility(0);
                }
                if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                    this.r.setVisibility(0);
                }
            }
            s6 s6Var2 = this.F;
            if (s6Var2 != null) {
                s6Var2.setVisibility(0);
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof oe0) {
                    ((oe0) drawable).c(true, 0.0f);
                }
                this.e.setBackgroundDrawable(jwb.f0(this.q0, 1, -1));
            }
        }
    }

    public final boolean C() {
        if (this.G != null && this.K) {
            return true;
        }
        return false;
    }

    public final boolean D(String str) {
        if (this.G != null && this.K) {
            String str2 = this.H;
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

    public boolean E() {
        return false;
    }

    public void F(boolean z) {
        float f;
        Property property;
        float f2;
        float f3;
        float f4;
        int i;
        this.o0 = z;
        r();
        AnimatorSet animatorSet = this.g1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.g1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        boolean E = E();
        if (!E) {
            kua kuaVar = this.n[0];
            if (kuaVar != null) {
                arrayList.add(kuaVar);
            }
            if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                arrayList.add(this.r);
                kua kuaVar2 = this.r;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                kuaVar2.setVisibility(i);
            }
        }
        float f5 = this.p0;
        float f6 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
        ofFloat.addUpdateListener(new r5(this, (byte) 2));
        this.g1.playTogether(ofFloat);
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
            AnimatorSet animatorSet2 = this.g1;
            if (z) {
                f3 = 0.0f;
            } else {
                f3 = 1.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f3));
            AnimatorSet animatorSet3 = this.g1;
            if (z) {
                f4 = 0.95f;
            } else {
                f4 = 1.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(view, View.SCALE_Y, f4));
            AnimatorSet animatorSet4 = this.g1;
            if (!z) {
                f7 = 1.0f;
            }
            animatorSet4.playTogether(ObjectAnimator.ofFloat(view, View.SCALE_X, f7));
            i2++;
        }
        lf0 lf0Var = this.f;
        if (lf0Var != null) {
            lf0Var.setVisibility(0);
            AnimatorSet animatorSet5 = this.g1;
            lf0 lf0Var2 = this.f;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animatorSet5.playTogether(ObjectAnimator.ofFloat(lf0Var2, property, f2));
        }
        this.A0 = true;
        requestLayout();
        this.g1.addListener(new x5(this, arrayList, z, E));
        this.g1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof o77) {
                o77 o77Var = (o77) drawable;
                o77Var.h = true;
                if (z) {
                    f6 = 1.0f;
                }
                o77Var.a(true, f6);
            }
        }
    }

    public final void G() {
        s6 s6Var = this.F;
        int childCount = s6Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = s6Var.getChildAt(i);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.v()) {
                    t7Var.F();
                }
            }
        }
    }

    public void H(String str) {
        s6 s6Var = this.F;
        if (s6Var != null) {
            boolean z = this.o0;
            boolean z2 = !z;
            int childCount = s6Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = s6Var.getChildAt(i);
                if (childAt instanceof t7) {
                    t7 t7Var = (t7) childAt;
                    if (t7Var.v()) {
                        if (!z) {
                            s6Var.b.F(t7Var.T(z2));
                        }
                        t7Var.P("", false);
                        t7Var.getSearchField().setSelection(0);
                        return;
                    }
                }
            }
        }
    }

    public final void J(RecyclerView recyclerView, int i, int i2) {
        float f;
        this.D1 = i;
        this.E1 = i2;
        this.C1 = am.R1();
        tg2 tg2Var = new tg2(this, recyclerView, (byte) 19);
        recyclerView.j(new y(tg2Var, (byte) 1));
        if (this.B1) {
            tg2Var.run();
            return;
        }
        this.B1 = true;
        boolean canScrollVertically = recyclerView.canScrollVertically(-1);
        this.F1 = !canScrollVertically;
        if (!canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.G1 = f;
        m();
    }

    public final void K(int i, boolean z) {
        ImageView imageView;
        if (z) {
            this.r0 = i;
            if (this.K && (imageView = this.e) != null) {
                imageView.setBackgroundDrawable(jwb.f0(i, 1, -1));
            }
            u5 u5Var = this.G;
            if (u5Var != null) {
                u5Var.r();
                return;
            }
            return;
        }
        this.q0 = i;
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setBackgroundDrawable(jwb.f0(i, 1, -1));
        }
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.r();
        }
    }

    public void L(int i, boolean z) {
        if (z) {
            this.t0 = i;
            u5 u5Var = this.G;
            if (u5Var != null) {
                u5Var.s();
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof oe0) {
                    ((oe0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.s0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof oe0) {
                    ((oe0) drawable2).a(i);
                } else if (drawable2 instanceof o77) {
                    ((o77) drawable2).j = i;
                } else if ((drawable2 instanceof BitmapDrawable) || (drawable2 instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
            s6 s6Var = this.F;
            if (s6Var != null) {
                s6Var.s();
            }
        }
        ImageView imageView3 = this.e;
        if (imageView3 != null && this.d1) {
            imageView3.setColorFilter(new PorterDuffColorFilter(this.s0, PorterDuff.Mode.SRC_IN));
        }
    }

    public final void M(int i, boolean z) {
        int i2 = 0;
        if (z) {
            u5 u5Var = this.G;
            if (u5Var != null) {
                int childCount = u5Var.getChildCount();
                while (i2 < childCount) {
                    View childAt = u5Var.getChildAt(i2);
                    if (childAt instanceof t7) {
                        ((t7) childAt).I(i);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        s6 s6Var = this.F;
        if (s6Var != null) {
            int childCount2 = s6Var.getChildCount();
            while (i2 < childCount2) {
                View childAt2 = s6Var.getChildAt(i2);
                if (childAt2 instanceof t7) {
                    ((t7) childAt2).I(i);
                }
                i2++;
            }
        }
    }

    public final void N(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (z2) {
            u5 u5Var = this.G;
            if (u5Var != null) {
                int childCount = u5Var.getChildCount();
                while (i2 < childCount) {
                    View childAt = u5Var.getChildAt(i2);
                    if (childAt instanceof t7) {
                        ((t7) childAt).O(i, z);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        s6 s6Var = this.F;
        if (s6Var != null) {
            int childCount2 = s6Var.getChildCount();
            while (i2 < childCount2) {
                View childAt2 = s6Var.getChildAt(i2);
                if (childAt2 instanceof t7) {
                    ((t7) childAt2).O(i, z);
                }
                i2++;
            }
        }
    }

    public final void O(int i, boolean z) {
        if (z) {
            u5 u5Var = this.G;
            if (u5Var != null) {
                u5Var.setPopupItemsSelectorColor(i);
                return;
            }
            return;
        }
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.setPopupItemsSelectorColor(i);
        }
    }

    public final void P(int i, boolean z) {
        s6 s6Var = this.F;
        if (s6Var != null) {
            int childCount = s6Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = s6Var.getChildAt(i2);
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

    public final void Q(CharSequence charSequence, nm nmVar) {
        int i;
        kua[] kuaVarArr = this.n;
        if (charSequence != null && kuaVarArr[0] == null) {
            z(0);
        }
        kua kuaVar = kuaVarArr[0];
        if (kuaVar != null) {
            if (charSequence != null && !this.o0) {
                i = 0;
            } else {
                i = 4;
            }
            kuaVar.setVisibility(i);
            kua kuaVar2 = kuaVarArr[0];
            this.d0 = charSequence;
            kuaVar2.k(charSequence);
            if (this.D0) {
                nm nmVar2 = this.e0;
                if (zr8.A(nmVar2)) {
                    nmVar2.l(null);
                }
            }
            kua kuaVar3 = kuaVarArr[0];
            this.e0 = nmVar;
            kuaVar3.i(nmVar);
            if (this.D0) {
                nm nmVar3 = this.e0;
                if (zr8.A(nmVar3)) {
                    nmVar3.l(kuaVarArr[0]);
                }
            }
            kuaVarArr[0].setRightDrawableOnClick(this.f0);
        }
        this.z0 = false;
    }

    public final void R(CharSequence charSequence, boolean z, long j, r63 r63Var) {
        boolean z2;
        float f;
        kua[] kuaVarArr = this.n;
        if (kuaVarArr[0] != null && charSequence != null) {
            if (this.x0 && !TextUtils.isEmpty(this.B0)) {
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
                zr8.s(animate, f, 220L);
            }
            kua kuaVar = kuaVarArr[1];
            if (kuaVar != null) {
                if (kuaVar.getParent() != null) {
                    ((ViewGroup) kuaVarArr[1].getParent()).removeView(kuaVarArr[1]);
                }
                kuaVarArr[1] = null;
            }
            kuaVarArr[1] = kuaVarArr[0];
            kuaVarArr[0] = null;
            setTitle(charSequence);
            this.z0 = z;
            kuaVarArr[0].setAlpha(0.0f);
            if (!z2) {
                kua kuaVar2 = kuaVarArr[0];
                int M = am.M(20.0f);
                if (!z) {
                    M = -M;
                }
                kuaVar2.setTranslationY(M);
            }
            ViewPropertyAnimator duration = kuaVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
            if (r63Var != null) {
                duration.setInterpolator(r63Var);
            }
            duration.start();
            this.y0 = true;
            ViewPropertyAnimator alpha = kuaVarArr[1].animate().alpha(0.0f);
            if (!z2) {
                int M2 = am.M(20.0f);
                if (z) {
                    M2 = -M2;
                }
                alpha.translationY(M2);
            }
            if (r63Var != null) {
                alpha.setInterpolator(r63Var);
            }
            alpha.setDuration(j).setListener(new y5(this, z2, z, (byte) 0)).start();
            requestLayout();
            return;
        }
        setTitle(charSequence);
    }

    public final void S(String str, int i, Runnable runnable) {
        String str2;
        boolean z;
        SpannableString spannableString;
        boolean z2;
        kua kuaVar;
        int indexOf;
        SpannableStringBuilder spannableStringBuilder;
        if (this.c0 && this.u0.parentLayout != null) {
            Object[] objArr = this.h0;
            objArr[0] = str;
            objArr[1] = Integer.valueOf(i);
            objArr[2] = runnable;
            if (!this.j1) {
                String str3 = this.g0;
                if (str3 == null) {
                    if (str == null) {
                        return;
                    }
                } else if (str3.equals(str)) {
                    return;
                }
                this.g0 = str;
                nm nmVar = null;
                if (this.A1 != null) {
                    if (i == 2131751764) {
                        spannableStringBuilder = am.H2(jh6.M0(2131743685, null), true, am.M(2.6666667f), am.M(2.0f));
                    } else {
                        spannableStringBuilder = null;
                    }
                    this.A1.b(spannableStringBuilder, true);
                }
                if (str != null) {
                    str2 = jh6.M0(i, str);
                } else {
                    CharSequence charSequence = this.d0;
                    nmVar = this.e0;
                    str2 = charSequence;
                }
                hl4 hl4Var = this.P0;
                if (str != null && (indexOf = TextUtils.indexOf(str2, "...")) >= 0) {
                    SpannableString valueOf = SpannableString.valueOf(str2);
                    hl4Var.L(valueOf, indexOf);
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
                this.j0 = z2;
                kua[] kuaVarArr = this.n;
                if ((spannableString == null || kuaVarArr[0] != null) && getMeasuredWidth() != 0 && ((kuaVar = kuaVarArr[0]) == null || kuaVar.getVisibility() == 0)) {
                    kua kuaVar2 = kuaVarArr[0];
                    if (kuaVar2 != null) {
                        kuaVar2.animate().cancel();
                        kua kuaVar3 = kuaVarArr[1];
                        if (kuaVar3 != null) {
                            kuaVar3.animate().cancel();
                        }
                        if (kuaVarArr[1] == null) {
                            z(1);
                        }
                        kuaVarArr[1].k(spannableString);
                        kuaVarArr[1].setDrawablePadding(am.M(4.0f));
                        kuaVarArr[1].i(nmVar);
                        kuaVarArr[1].setRightDrawableOnClick(this.f0);
                        if (zr8.A(nmVar)) {
                            nmVar.l(kuaVarArr[1]);
                        }
                        if (z) {
                            hl4Var.c(kuaVarArr[1]);
                        }
                        this.j1 = true;
                        float alpha = kuaVarArr[0].getAlpha();
                        kua kuaVar4 = kuaVarArr[1];
                        kuaVarArr[1] = kuaVarArr[0];
                        kuaVarArr[0] = kuaVar4;
                        kuaVar4.setAlpha(0.0f);
                        kuaVarArr[0].setTranslationY(-am.M(20.0f));
                        kuaVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                        ViewPropertyAnimator alpha2 = kuaVarArr[1].animate().alpha(0.0f);
                        if (this.r == null) {
                            alpha2.translationY(am.M(20.0f));
                        } else {
                            alpha2.scaleY(0.7f).scaleX(0.7f);
                        }
                        requestLayout();
                        this.A0 = true;
                        alpha2.setDuration(220L).setListener(new w5(this, (byte) 1)).start();
                    }
                } else {
                    z(0);
                    if (this.S) {
                        kuaVarArr[0].invalidate();
                        invalidate();
                    }
                    kuaVarArr[0].k(spannableString);
                    kuaVarArr[0].setDrawablePadding(am.M(4.0f));
                    kuaVarArr[0].i(nmVar);
                    kuaVarArr[0].setRightDrawableOnClick(this.f0);
                    if (zr8.A(nmVar)) {
                        nmVar.l(kuaVarArr[0]);
                    }
                    if (z) {
                        hl4Var.c(kuaVarArr[0]);
                    } else {
                        hl4Var.F(kuaVarArr[0]);
                    }
                }
                if (runnable == null) {
                    runnable = this.i0;
                }
                this.k0 = runnable;
            }
        }
    }

    public final void T(tm0 tm0Var, xm0 xm0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.Q0 = true;
        this.S0 = z;
        this.V0 = tm0Var;
        this.W0 = xm0Var;
        rm0 c = tm0Var.c(this, null, false);
        c.q(xm0Var);
        c.r(am.M(6.0f));
        this.a = c;
        if (z) {
            c.t(am.M(18.33f), am.M(23.0f), am.M(23.0f), am.M(18.33f));
        } else {
            c.s(am.M(23.0f));
        }
        rm0 c2 = tm0Var.c(this, null, false);
        c2.q(xm0Var);
        zr8.r(c2, am.M(23.0f), 6.0f);
        this.b = c2;
        rm0 c3 = tm0Var.c(this, null, false);
        c3.q(xm0Var);
        zr8.r(c3, am.M(23.0f), 6.0f);
        this.c = c3;
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.setTranslationX(-am.M(10.0f));
            this.F.setGlassMode(true);
        }
        u5 u5Var = this.G;
        if (u5Var != null) {
            u5Var.setTranslationX(-am.M(10.0f));
            this.G.setGlassMode(true);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setTranslationX(am.M(2.0f));
        }
    }

    public boolean U(View view) {
        if (this.M) {
            kua[] kuaVarArr = this.n;
            if (view == kuaVarArr[0] || view == kuaVarArr[1] || view == this.r || view == this.F || view == this.e || view == this.s || view == this.G0) {
                return true;
            }
        }
        return false;
    }

    public void V(View[] viewArr, boolean[] zArr) {
        if (this.G != null && !this.K) {
            this.K = true;
            r();
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(this.G, property, 0.0f, 1.0f));
            if (viewArr != null) {
                for (View view : viewArr) {
                    if (view != null) {
                        arrayList.add(ObjectAnimator.ofFloat(view, property, 1.0f, 0.0f));
                    }
                }
            }
            this.R = viewArr;
            if (this.x == 0) {
                if (!this.o0) {
                    kua kuaVar = this.n[0];
                    if (kuaVar != null) {
                        arrayList.add(ObjectAnimator.ofFloat(kuaVar, property, 0.0f));
                    }
                    if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                        arrayList.add(ObjectAnimator.ofFloat(this.r, property, 0.0f));
                    }
                }
                s6 s6Var = this.F;
                if (s6Var != null) {
                    arrayList.add(ObjectAnimator.ofFloat(s6Var, property, 0.0f));
                }
            }
            int i = this.x;
            if (i == 0) {
                i = this.y;
            }
            if (i != 0 && !this.Q0) {
                if (vo2.h(i) < 0.699999988079071d) {
                    am.n3((Activity) getContext(), false);
                } else {
                    am.n3((Activity) getContext(), true);
                }
            } else {
                ru7.e().k(ru7.w4, new Object[0]);
            }
            AnimatorSet animatorSet = this.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.Q = animatorSet2;
            animatorSet2.playTogether(arrayList);
            if (this.f1 != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new r5(this, (byte) 1));
                this.Q.playTogether(ofFloat);
            }
            this.Q.setDuration(200L);
            this.Q.addListener(new v5(this, zArr, (byte) 0));
            this.Q.start();
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof oe0) {
                    ((oe0) drawable).c(true, 1.0f);
                }
                this.e.setBackgroundDrawable(jwb.f0(this.r0, 1, -1));
            }
        }
    }

    public final void W() {
        boolean z;
        if (this.D0 && this.E0) {
            z = true;
        } else {
            z = false;
        }
        if (this.F0 != z) {
            this.F0 = z;
            hl4 hl4Var = this.P0;
            if (z) {
                hl4Var.a = true;
                AnimatorSet animatorSet = (AnimatorSet) hl4Var.d;
                if (!animatorSet.isRunning()) {
                    animatorSet.start();
                    return;
                }
                return;
            }
            hl4Var.a = false;
            ((AnimatorSet) hl4Var.d).cancel();
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.E1));
        hashSet.add(Integer.valueOf(this.D1));
    }

    @Override
    public final void b(zta ztaVar, t7 t7Var) {
        this.a1 = ztaVar;
        this.b1 = t7Var;
        invalidate();
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        int M;
        int M2 = am.M(6.0f);
        float f = 0.0f;
        if (t7Var.getParent() == this.F && this.c != null && !this.w1 && !this.R0 && this.m1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
            rectF.set(this.c.getBounds());
            float f2 = M2;
            rectF.inset(f2, f2);
            return true;
        }
        float M3 = am.M(46.0f) / 2.0f;
        View view = (View) t7Var.getParent();
        if (view != null) {
            f = view.getX();
        }
        float width = (t7Var.getWidth() / 2.0f) + t7Var.getX() + f;
        float height = ((getHeight() - this.P) - ((getCurrentActionBarHeight() + M) / 2.0f)) + M3;
        rectF.set(width - M3, height - M3, width + M3, height + M3);
        return false;
    }

    public final boolean d(String str) {
        if (this.G != null) {
            String str2 = this.H;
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
    public void dispatchDraw(Canvas canvas) {
        int i;
        boolean z;
        int i2;
        t7 t7Var;
        int i3;
        int i4;
        float f;
        int i5;
        aa2 aa2Var;
        kua[] kuaVarArr;
        kua kuaVar;
        int M = am.M(6.0f);
        int M2 = am.M(46.0f);
        float actionModeFactor = getActionModeFactor();
        if (this.t1) {
            i = this.r1;
        } else {
            i = (int) this.p1.f;
        }
        if (this.u1) {
            i = Math.max((int) ((1.0f - this.m1) * this.s1), i);
        }
        ImageView imageView = this.e;
        if (imageView != null && imageView.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        int height = ((getHeight() - this.P) - ((getCurrentActionBarHeight() + M2) / 2)) - M;
        int i6 = M << 1;
        int i7 = height + M2 + i6;
        rm0 rm0Var = this.a;
        on0 on0Var = this.q1;
        if (rm0Var != null && !this.R0 && this.x1) {
            if (this.I0 && (kuaVar = (kuaVarArr = this.n)[0]) != null && kuaVar.getVisibility() == 0) {
                i2 = 0;
                int M3 = am.M(48.0f) + ((int) Math.ceil(kuaVarArr[0].getTextWidth())) + i6;
                int round = Math.round(kuaVarArr[0].getTranslationX()) + ((getWidth() - M3) / 2);
                this.a.setBounds(round, height, M3 + round, i7);
                if (!this.U0) {
                    this.a.draw(canvas);
                }
            } else {
                i2 = 0;
                if (!this.t1 && !this.u1) {
                    i4 = (int) (M * on0Var.e);
                } else if (i > 0) {
                    i4 = M;
                } else {
                    i4 = 0;
                }
                int i8 = i4 + i;
                int i9 = M + M2;
                int max = Math.max(i8, i9);
                aa2 aa2Var2 = this.T0;
                on0 on0Var2 = this.o1;
                float f2 = 0.0f;
                if (aa2Var2 == null) {
                    f = 0.0f;
                } else {
                    f = 1.0f - on0Var2.e;
                }
                int X1 = am.X1(f, i8, max);
                if (z) {
                    i5 = i9;
                } else {
                    i5 = 0;
                }
                if (this.T0 != null) {
                    f2 = 1.0f - on0Var2.e;
                }
                int X12 = am.X1(f2, i5, i9);
                int width = getWidth() - X1;
                int i10 = width - X12;
                if (this.T0 != null) {
                    int X13 = am.X1(Math.max(this.m1, actionModeFactor), Math.min(i10, ((int) this.n1.f) + i6), i10);
                    X12 = ((width + X12) - X13) / 2;
                    width = X12 + X13;
                    float M4 = am.M(3.0f) + ((X12 - ((ViewGroup.MarginLayoutParams) this.T0.getLayoutParams()).leftMargin) - this.T0.getLeftPadding()) + M;
                    this.T0.setTranslationX(M4);
                    this.T0.setPivotX((aa2Var.getMeasuredWidth() / 2.0f) - M4);
                }
                this.a.setBounds(X12, height, width, i7);
                if (!this.U0) {
                    this.a.draw(canvas);
                }
            }
        } else {
            i2 = 0;
        }
        rm0 rm0Var2 = this.b;
        if (rm0Var2 != null && z) {
            rm0Var2.setBounds(i2, height, M2 + i6, i7);
            this.b.draw(canvas);
        }
        if (this.c != null && i > 0 && !this.R0 && !this.w1 && ((t7Var = this.b1) == null || t7Var.getParent() != this.F || !c(this.b1, this.c1))) {
            this.c.setBounds((getWidth() - Math.max(M2, i)) - i6, height, getWidth(), i7);
            rm0 rm0Var3 = this.c;
            if (this.t1) {
                i3 = 255;
            } else {
                i3 = (int) (on0Var.e * 255.0f);
            }
            rm0Var3.setAlpha(i3);
            this.c.draw(canvas);
        }
        if (this.M0 && this.y != 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            Rect rect = this.O0;
            rect.set(0, 0, measuredWidth, measuredHeight);
            int i11 = this.y;
            Paint paint = this.N0;
            paint.setColor(i11);
            this.L0.j(canvas, getY(), rect, paint);
        }
        this.v1 = true;
        if (this.l1) {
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
        if (this.T0 != null && this.Q0 && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            float f = x;
            float f2 = y;
            View A = A(this, f, f2, this.T0);
            if (A == null) {
                A = A(this, f, f2, null);
            }
            rm0 rm0Var = this.a;
            boolean z3 = true;
            if (rm0Var != null && rm0Var.getBounds().contains(x, y)) {
                z = true;
            } else {
                z = false;
            }
            if (A != null && A != this.T0) {
                rm0 rm0Var2 = this.b;
                if (rm0Var2 != null && rm0Var2.getBounds().contains(x, y)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z4 = z | z2;
                rm0 rm0Var3 = this.c;
                if (rm0Var3 == null || !rm0Var3.getBounds().contains(x, y)) {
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

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override
    public final boolean g() {
        return true;
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.v0;
    }

    public s6 getActionMode() {
        return this.G;
    }

    public float getActionModeFactor() {
        u5 u5Var = this.G;
        if (u5Var != null) {
            return u5Var.getAlpha();
        }
        return 0.0f;
    }

    public FrameLayout getAdditionalSubTitleOverlayContainer() {
        return this.A1;
    }

    public kua getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public dq5 getBackButtonState() {
        return this.d;
    }

    public int getBackgroundColor() {
        return this.y;
    }

    @Override
    public int getButtonsGlassBackgroundColor() {
        xm0 xm0Var = this.W0;
        if (xm0Var != null) {
            return xm0Var.a(xm0Var.e);
        }
        return 0;
    }

    @Override
    public jm0 getButtonsGlassColorProvider() {
        return this.W0;
    }

    public boolean getCastShadows() {
        return this.l0;
    }

    public int getExtraHeight() {
        return this.P;
    }

    public int getMeasuredHeightNoExtra() {
        return getMeasuredHeight() - this.P;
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
    public jm0 getMenuGlassColorProvider() {
        return this.W0;
    }

    @Override
    public int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public ewb getMenuResourcesProvider() {
        return this.K0;
    }

    @Override
    public int getMenuRise() {
        return this.Z0;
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
        return this.F;
    }

    public boolean getOccupyStatusBar() {
        return this.J;
    }

    @Override
    public zta getOpenMenuOverlay() {
        return this.a1;
    }

    public lf0 getSearchAvatarImageView() {
        return this.f;
    }

    public int getShadowAlpha() {
        return this.m0;
    }

    public int getStatusBarInset() {
        int i = this.k1;
        if (i >= 0) {
            return i;
        }
        return am.m;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r != null && (charSequence = this.B0) != null) {
            return charSequence.toString();
        }
        return null;
    }

    public int getSubtitleColorInternal() {
        kua kuaVar = this.r;
        if (kuaVar != null) {
            return kuaVar.getTextColor();
        }
        return 0;
    }

    public kua getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        kua kuaVar = this.n[0];
        if (kuaVar == null) {
            return null;
        }
        return kuaVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.w0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        float f;
        kua kuaVar = this.n[0];
        if (kuaVar == null) {
            TextPaint textPaint = new TextPaint(1);
            if (!am.R1() && getResources().getConfiguration().orientation == 2) {
                f = 18.0f;
            } else {
                f = 20.0f;
            }
            textPaint.setTextSize(am.M(f));
            return textPaint.getFontMetricsInt();
        }
        return kuaVar.getPaint().getFontMetricsInt();
    }

    public kua getTitleTextView() {
        return this.n[0];
    }

    public kua getTitleTextView2() {
        return this.n[1];
    }

    public FrameLayout getTitlesContainer() {
        return this.G0;
    }

    @Override
    public final boolean h() {
        return false;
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
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override
    public final rm0 k(zta ztaVar) {
        tm0 tm0Var = this.X0;
        if (tm0Var == null) {
            tm0Var = this.V0;
        }
        if (tm0Var == null) {
            return null;
        }
        rm0 c = tm0Var.c(ztaVar, null, false);
        c.q(this.W0);
        zr8.r(c, am.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        float f;
        int w0;
        int w02;
        if (this.B1) {
            if (this.C1) {
                f = 1.0f;
            } else {
                f = this.G1;
            }
            int i = this.E1;
            ewb ewbVar = this.K0;
            if (i == -1) {
                w0 = 0;
            } else {
                w0 = jwb.w0(i, ewbVar);
            }
            int i2 = this.D1;
            if (i2 == -1) {
                w02 = 0;
            } else {
                w02 = jwb.w0(i2, ewbVar);
            }
            if (w02 == 0) {
                w02 = vo2.o(w0, 0);
            }
            if (w0 == 0) {
                w0 = vo2.o(w02, 0);
            }
            setBackgroundColor(vo2.f(f, w0, w02));
            setShadowAlpha((int) ((1.0f - f) * 255.0f));
            if (this.M0) {
                invalidate();
            }
        }
    }

    public final void n() {
        if (!jh6.a0) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.setOrdering(0);
            transitionSet.addTransition(new Fade());
            transitionSet.addTransition(new a6((byte) 0));
            this.A0 = false;
            transitionSet.setDuration(220L);
            transitionSet.setInterpolator((TimeInterpolator) r63.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
    }

    public final void o(boolean z) {
        boolean z2;
        float f;
        aa2 aa2Var = this.T0;
        if (aa2Var == null) {
            return;
        }
        w92 w92Var = aa2Var.e;
        if (w92Var != null && w92Var.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int min = Math.min(getMeasuredWidth() - am.M(116.0f), this.T0.getVisualWidth());
        ab4 ab4Var = this.n1;
        if (z) {
            if (ab4Var.h) {
                f = ab4Var.g;
            } else {
                f = ab4Var.f;
            }
            float f2 = min;
            if (f != f2) {
                ab4Var.a(f2);
            }
        } else {
            ab4Var.c(min);
        }
        this.o1.a(z2, z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.D0 = true;
        W();
        if (this.K) {
            int i = this.x;
            if (i == 0) {
                i = this.y;
            }
            if (i != 0 && !this.Q0) {
                if (vo2.h(i) < 0.699999988079071d) {
                    am.n3((Activity) getContext(), false);
                } else {
                    am.n3((Activity) getContext(), true);
                }
            } else {
                ru7.e().k(ru7.w4, new Object[0]);
            }
        }
        nm nmVar = this.e0;
        if (zr8.A(nmVar)) {
            nmVar.l(this.n[0]);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.D0 = false;
        W();
        if (this.K) {
            int i = this.y;
            if (i != 0 && this.x != 0 && !this.Q0) {
                if (vo2.h(i) < 0.699999988079071d) {
                    am.n3((Activity) getContext(), false);
                } else {
                    am.n3((Activity) getContext(), true);
                }
            } else {
                ru7.e().k(ru7.w4, new Object[0]);
            }
        }
        nm nmVar = this.e0;
        if (zr8.A(nmVar)) {
            nmVar.l(null);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable A0;
        if (this.S && !this.j0 && !jh6.a0 && motionEvent.getAction() == 0 && (A0 = jwb.A0()) != null && A0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.W = true;
            awa awaVar = this.T;
            kua[] kuaVarArr = this.n;
            if (awaVar == null) {
                this.U = null;
                this.T = new awa(0);
                kuaVarArr[0].invalidate();
                invalidate();
            } else {
                this.T = null;
                ?? obj = new Object();
                obj.c = new ArrayList();
                obj.d = new ArrayList();
                Paint paint = new Paint(1);
                obj.b = paint;
                paint.setStrokeWidth(am.M(1.5f));
                paint.setColor(jwb.x0(null, jwb.A8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) obj.d).add(new xm4(obj));
                }
                this.U = obj;
                kuaVarArr[0].invalidate();
                invalidate();
            }
        }
        View.OnTouchListener onTouchListener = this.J0;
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
        if (this.O) {
            return false;
        }
        if (!super.onTouchEvent(motionEvent) && !this.N) {
            return false;
        }
        return true;
    }

    public final void p() {
        int i;
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (!(drawable instanceof oe0) && !(drawable instanceof o77)) {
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
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        invalidate();
    }

    public final void r() {
        int i;
        int i2;
        float f;
        s6 s6Var = this.F;
        boolean z = false;
        if (s6Var != null) {
            i = (s6Var.getItemsWidth() - am.M(1.0f)) - am.M(1.0f);
        } else {
            i = 0;
        }
        int max = Math.max(0, i);
        u5 u5Var = this.G;
        if (u5Var != null) {
            i2 = (u5Var.getItemsWidth() - am.M(1.0f)) - am.M(1.0f);
        } else {
            i2 = 0;
        }
        int max2 = Math.max(0, i2);
        Typeface typeface = am.a;
        if (this.K) {
            max = max2;
        }
        if (max > 0) {
            z = true;
        }
        this.q1.a(z, this.v1);
        ab4 ab4Var = this.p1;
        if (ab4Var.h) {
            f = ab4Var.g;
        } else {
            f = ab4Var.f;
        }
        float f2 = max;
        if (f != f2) {
            if (this.v1) {
                ab4Var.a(f2);
            } else {
                ab4Var.c(f2);
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public void s(boolean z) {
        s6 s6Var;
        if (this.o0 && (s6Var = this.F) != null) {
            s6Var.h(z);
        }
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.v0 = d6Var;
    }

    public void setActionModeColor(int i) {
        u5 u5Var = this.G;
        if (u5Var != null) {
            gxb gxbVar = hxb.a;
            u5Var.setTag(2131296711, null);
            this.G.setBackgroundColor(i);
        }
    }

    public void setActionModeOverrideColor(int i) {
        this.x = i;
    }

    public void setActionModeTopColor(int i) {
        View view = this.w;
        if (view != null) {
            hxb.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(c6a c6aVar) {
        float f;
        int i = jwb.a7;
        int i2 = jwb.s8;
        this.D1 = i;
        this.E1 = i2;
        this.C1 = am.R1();
        m();
        tg2 tg2Var = new tg2(this, c6aVar, (byte) 18);
        c6aVar.M.add(tg2Var);
        if (this.B1) {
            tg2Var.run();
            return;
        }
        this.B1 = true;
        boolean canScrollVertically = c6aVar.canScrollVertically(-1);
        this.F1 = !canScrollVertically;
        if (!canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.G1 = f;
        m();
    }

    public void setAddToContainer(boolean z) {
        this.L = z;
    }

    public void setAdditionalTextLeft(int i) {
        this.h1 = i;
    }

    public void setAllowOverlayTitle(boolean z) {
        this.c0 = z;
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
            w();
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
        if (drawable instanceof oe0) {
            oe0 oe0Var = (oe0) drawable;
            if (C()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            oe0Var.c(false, f);
            oe0Var.b(this.t0);
            oe0Var.a(this.s0);
        } else if (drawable instanceof o77) {
            o77 o77Var = (o77) drawable;
            o77Var.k = this.y;
            o77Var.j = this.s0;
        } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
            this.e.setColorFilter(new PorterDuffColorFilter(this.s0, PorterDuff.Mode.SRC_IN));
        }
        if (this.d1) {
            this.e.setColorFilter(new PorterDuffColorFilter(this.s0, PorterDuff.Mode.SRC_IN));
        }
        p();
    }

    public void setBackButtonImage(int i) {
        int i2;
        if (this.e == null) {
            w();
        }
        ImageView imageView = this.e;
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        imageView.setVisibility(i2);
        this.e.setImageResource(i);
        this.e.setColorFilter(new PorterDuffColorFilter(this.s0, PorterDuff.Mode.SRC_IN));
        p();
    }

    @Override
    public void setBackgroundColor(int i) {
        this.y = i;
        if (!this.M0) {
            super.setBackgroundColor(i);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof o77) {
                ((o77) drawable).k = i;
            }
        }
    }

    public void setCastShadows(boolean z) {
        if (this.l0 != z && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
            invalidate();
        }
        this.l0 = z;
    }

    public void setCenterTitleAndGlass(boolean z) {
        int i;
        if (this.I0 == z) {
            return;
        }
        this.I0 = z;
        kua[] kuaVarArr = this.n;
        int length = kuaVarArr.length;
        int i2 = 0;
        while (true) {
            i = 19;
            if (i2 >= length) {
                break;
            }
            kua kuaVar = kuaVarArr[i2];
            if (kuaVar != null) {
                if (z) {
                    i = 17;
                }
                kuaVar.setGravity(i);
            }
            i2++;
        }
        kua kuaVar2 = this.r;
        if (kuaVar2 != null) {
            if (z) {
                i = 17;
            }
            kuaVar2.setGravity(i);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(aa2 aa2Var) {
        this.T0 = aa2Var;
    }

    public void setClipContent(boolean z) {
        this.M = z;
    }

    public void setDrawBackButton(boolean z) {
        this.C0 = z;
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.invalidate();
        }
    }

    public void setDrawBlurBackground(e6 e6Var) {
        this.M0 = true;
        this.L0 = e6Var;
        setBackground(null);
    }

    public void setDrawGlassTitle(boolean z) {
        if (this.x1 != z) {
            this.x1 = z;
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
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.setEnabled(z);
        }
        u5 u5Var = this.G;
        if (u5Var != null) {
            u5Var.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        this.P = i;
        u5 u5Var = this.G;
        if (u5Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u5Var.getLayoutParams();
            layoutParams.bottomMargin = this.P;
            this.G.setLayoutParams(layoutParams);
        }
    }

    public void setForceSkipTouches(boolean z) {
        this.O = z;
    }

    public void setForcedMenuMinWidth(int i) {
        this.u1 = true;
        if (this.s1 != i) {
            this.s1 = i;
            invalidate();
        }
    }

    public void setForcedMenuWidth(int i) {
        this.t1 = true;
        if (this.r1 != i) {
            this.r1 = i;
            invalidate();
        }
    }

    public void setGlassCenterAlpha(int i) {
        if (this.z1 != i) {
            this.z1 = i;
            invalidate();
        }
        rm0 rm0Var = this.a;
        if (rm0Var != null && rm0Var.c != i) {
            rm0Var.setAlpha(i);
            invalidate();
        }
    }

    public void setInterceptTouchEventListener(View.OnTouchListener onTouchListener) {
        this.J0 = onTouchListener;
    }

    public void setInterceptTouches(boolean z) {
        this.N = z;
    }

    @Override
    public void setMenuGlassFrostedProgress(float f) {
        t45 t45Var = this.Y0;
        if (t45Var != null) {
            t45Var.j(f);
        }
    }

    public void setMenuOffsetSuppressed(boolean z) {
        this.E = z;
    }

    public void setMenuRise(int i) {
        this.Z0 = i;
    }

    public void setOccupyStatusBar(boolean z) {
        int i;
        this.J = z;
        u5 u5Var = this.G;
        if (u5Var != null) {
            if (z) {
                i = getStatusBarInset();
            } else {
                i = 0;
            }
            u5Var.setPadding(0, i, 0, 0);
        }
    }

    public void setOnActionModeFactorChangeListener(Runnable runnable) {
        this.e1 = runnable;
    }

    public void setOverlayTitleAnimation(boolean z) {
        this.x0 = z;
    }

    public void setRightDrawableOnClick(View.OnClickListener onClickListener) {
        this.f0 = onClickListener;
        kua[] kuaVarArr = this.n;
        kua kuaVar = kuaVarArr[0];
        if (kuaVar != null) {
            kuaVar.setRightDrawableOnClick(onClickListener);
        }
        kua kuaVar2 = kuaVarArr[1];
        if (kuaVar2 != null) {
            kuaVar2.setRightDrawableOnClick(this.f0);
        }
    }

    public void setSearchAvatarImageView(lf0 lf0Var) {
        lf0 lf0Var2 = this.f;
        if (lf0Var2 != lf0Var) {
            if (lf0Var2 != null) {
                removeView(lf0Var2);
            }
            this.f = lf0Var;
            if (lf0Var != null) {
                addView(lf0Var);
            }
        }
    }

    public void setSearchCursorColor(int i) {
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.setSearchCursorColor(i);
        }
    }

    public void setSearchFactor(float f) {
        if (this.m1 != f) {
            this.m1 = f;
            invalidate();
        }
    }

    public void setSearchFieldText(String str) {
        this.F.setSearchFieldText(str);
    }

    public void setSearchFilter(bl4 bl4Var) {
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.setFilter(bl4Var);
        }
    }

    public void setShadowAlpha(int i) {
        if (this.m0 == i) {
            return;
        }
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
            invalidate();
        }
        this.m0 = i;
    }

    public void setSkipDrawChild(boolean z) {
        if (this.l1 != z) {
            this.l1 = z;
            invalidate();
        }
    }

    public void setStatusBarInsetOverride(int i) {
        int i2;
        if (this.k1 != i) {
            this.k1 = i;
            u5 u5Var = this.G;
            if (u5Var != null) {
                if (this.J) {
                    i2 = getStatusBarInset();
                } else {
                    i2 = 0;
                }
                u5Var.setPadding(0, i2, 0, 0);
            }
            requestLayout();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        int i;
        if (charSequence != null && this.r == null) {
            y();
        }
        if (this.r != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            kua kuaVar = this.r;
            if (!isEmpty && !this.o0) {
                i = 0;
            } else {
                i = 8;
            }
            kuaVar.setVisibility(i);
            this.r.setAlpha(1.0f);
            if (!isEmpty) {
                this.r.l(charSequence, false);
            }
            this.B0 = charSequence;
        }
    }

    public void setSubtitleColor(int i) {
        if (this.r == null) {
            y();
        }
        hxb.q(this.r);
        this.r.setTextColor(i);
    }

    public void setSupportsHolidayImage(boolean z) {
        this.S = z;
        if (z) {
            this.V = new Paint.FontMetricsInt();
            this.a0 = new Rect();
        }
        invalidate();
    }

    public void setTitle(CharSequence charSequence) {
        Q(charSequence, null);
    }

    public void setTitleActionRunnable(Runnable runnable) {
        this.k0 = runnable;
        this.i0 = runnable;
    }

    public void setTitleColor(int i) {
        kua[] kuaVarArr = this.n;
        if (kuaVarArr[0] == null) {
            z(0);
        }
        this.w0 = i;
        hxb.q(kuaVarArr[0]);
        kuaVarArr[0].setTextColor(i);
        kuaVarArr[0].setEmojiColor(i);
        kua kuaVar = kuaVarArr[1];
        if (kuaVar != null) {
            hxb.q(kuaVar);
            kuaVarArr[1].setTextColor(i);
            kuaVarArr[1].setEmojiColor(i);
        }
    }

    public void setTitleRightMargin(int i) {
        this.b0 = i;
    }

    public void setTitleScrollNonFitText(boolean z) {
        this.n[0].setScrollNonFitText(z);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        if (this.M) {
            invalidate();
        }
    }

    public final s6 t() {
        return u(null);
    }

    public final s6 u(String str) {
        float f;
        int i;
        boolean d = d(str);
        u5 u5Var = this.G;
        if (d) {
            return u5Var;
        }
        if (u5Var != null) {
            removeView(u5Var);
            this.G = null;
        }
        this.H = str;
        u5 u5Var2 = new u5(this, getContext(), this);
        this.G = u5Var2;
        if (this.Q0) {
            f = -am.M(10.0f);
        } else {
            f = 0.0f;
        }
        u5Var2.setTranslationX(f);
        this.G.setGlassMode(this.Q0);
        u5 u5Var3 = this.G;
        u5Var3.c = true;
        u5Var3.setClickable(true);
        if (!this.Q0) {
            hxb.h(jwb.w8, this.K0, this.G);
        }
        addView(this.G, indexOfChild(this.e));
        u5 u5Var4 = this.G;
        if (this.J) {
            i = getStatusBarInset();
        } else {
            i = 0;
        }
        u5Var4.setPadding(0, i, 0, 0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.G.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.bottomMargin = this.P;
        layoutParams.gravity = 5;
        this.G.setLayoutParams(layoutParams);
        this.G.setVisibility(4);
        return this.G;
    }

    @Override
    public final void updateColors() {
        m();
        rm0 rm0Var = this.a;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        rm0 rm0Var2 = this.c;
        if (rm0Var2 != null) {
            rm0Var2.updateColors();
        }
        rm0 rm0Var3 = this.b;
        if (rm0Var3 != null) {
            rm0Var3.updateColors();
        }
        c6 c6Var = this.A1;
        if (c6Var != null) {
            c6Var.c();
        }
    }

    public final void v() {
        if (this.s != null) {
            return;
        }
        kua kuaVar = new kua(getContext());
        this.s = kuaVar;
        kuaVar.setGravity(3);
        this.s.setVisibility(8);
        hxb.W(this.s, jwb.B8, this.K0);
        addView(this.s, 0, b1f.e(-2, -2, 51));
    }

    public final void w() {
        if (this.e != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setBackgroundDrawable(jwb.f0(this.q0, 1, -1));
        this.e.setPadding(am.M(1.0f), 0, 0, 0);
        addView(this.e, b1f.e(54, 54, 51));
        this.e.setOnClickListener(new s5(this, (byte) 1));
        this.e.setContentDescription(jh6.M0(2131754874, null));
    }

    public final s6 x() {
        s6 s6Var = this.F;
        if (s6Var != null) {
            return s6Var;
        }
        s6 s6Var2 = new s6(getContext(), this);
        this.F = s6Var2;
        addView(s6Var2, 0, b1f.e(-2, -1, 5));
        return this.F;
    }

    public final void y() {
        if (this.r != null) {
            return;
        }
        kua kuaVar = new kua(getContext());
        this.r = kuaVar;
        kuaVar.setGravity(3);
        this.r.setVisibility(8);
        hxb.W(this.r, jwb.B8, this.K0);
        addView(this.r, 0, b1f.e(-2, -2, 51));
    }

    public final void z(int i) {
        int i2;
        View[] viewArr = this.n;
        if (viewArr[i] != null) {
            return;
        }
        kua kuaVar = new kua(getContext());
        viewArr[i] = kuaVar;
        if (this.I0) {
            i2 = 17;
        } else {
            i2 = 19;
        }
        kuaVar.setGravity(i2);
        int i3 = this.w0;
        if (i3 != 0) {
            viewArr[i].setTextColor(i3);
        } else {
            hxb.W(viewArr[i], jwb.A8, this.K0);
        }
        kua kuaVar2 = viewArr[i];
        kuaVar2.setEmojiColor(kuaVar2.getTextColor());
        viewArr[i].setTypeface(am.o());
        viewArr[i].setDrawablePadding(am.M(4.0f));
        viewArr[i].setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        viewArr[i].setRightDrawableTopPadding(-am.M(1.0f));
        if (this.H0) {
            this.G0.addView(viewArr[i], 0, b1f.e(-2, -2, 51));
        } else {
            addView(viewArr[i], 0, b1f.e(-2, -2, 51));
        }
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void I(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        J(recyclerView, jwb.a7, jwb.s8);
    }
}
