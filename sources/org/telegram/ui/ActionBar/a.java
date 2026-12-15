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
public class a extends FrameLayout implements qb4, xxb, u87 {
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
    public final ayb K0;
    public boolean L;
    public e6 L0;
    public boolean M;
    public boolean M0;
    public boolean N;
    public final Paint N0;
    public boolean O;
    public final Rect O0;
    public int P;
    public final wl4 P0;
    public AnimatorSet Q;
    public boolean Q0;
    public View[] R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public nxa T;
    public aa2 T0;
    public pn4 U;
    public boolean U0;
    public Paint.FontMetricsInt V;
    public tm0 V0;
    public boolean W;
    public xm0 W0;
    public tm0 X0;
    public k55 Y0;
    public int Z0;
    public rm0 a;
    public Rect a0;
    public lva a1;
    public rm0 b;
    public int b0;
    public t7 b1;
    public rm0 c;
    public boolean c0;
    public final RectF c1;
    public final br5 d;
    public CharSequence d0;
    public boolean d1;
    public ImageView e;
    public om e0;
    public Runnable e1;
    public mf0 f;
    public View.OnClickListener f0;
    public jv9 f1;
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
    public final wva[] n;
    public boolean n0;
    public final rb4 n1;
    public boolean o0;
    public final on0 o1;
    public float p0;
    public final rb4 p1;
    public int q0;
    public final on0 q1;
    public wva r;
    public int r0;
    public int r1;
    public wva s;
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

    public a(Context context, ayb aybVar) {
        super(context);
        this.d = br5.a;
        this.n = new wva[2];
        this.J = true;
        this.L = true;
        this.N = true;
        this.h0 = new Object[3];
        this.l0 = true;
        this.m0 = 255;
        this.w0 = 0;
        this.N0 = new Paint();
        this.O0 = new Rect();
        this.P0 = new wl4(this);
        this.c1 = new RectF();
        this.k1 = -1;
        f73 f73Var = f73.h;
        this.n1 = new rb4(0, this, f73Var, 380L);
        this.o1 = new on0(0, this, f73Var, 380L, false);
        this.p1 = new rb4(0, this, f73Var, 320L);
        this.q1 = new on0(0, this, f73Var, 320L, false);
        this.x1 = true;
        this.z1 = 255;
        this.F1 = true;
        this.G1 = 1.0f;
        this.K0 = aybVar;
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
        if (bm.R1()) {
            return bm.M(58.0f);
        }
        Point point = bm.q;
        if (point.x > point.y) {
            return bm.M(48.0f);
        }
        return bm.M(56.0f);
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
            q();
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
            wva[] wvaVarArr = this.n;
            if (!z) {
                wva wvaVar = wvaVarArr[0];
                if (wvaVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(wvaVar, property, 1.0f));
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
                if (hp2.h(i3) < 0.699999988079071d) {
                    bm.n3((Activity) getContext(), false);
                } else {
                    bm.n3((Activity) getContext(), true);
                }
            } else {
                sv7.e().k(sv7.w4, new Object[0]);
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
                wva wvaVar2 = wvaVarArr[0];
                if (wvaVar2 != null) {
                    wvaVar2.setVisibility(0);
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
                if (drawable instanceof pe0) {
                    ((pe0) drawable).c(true, 0.0f);
                }
                this.e.setBackgroundDrawable(eyb.c0(this.q0, 1, -1));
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
        this.o0 = z;
        q();
        AnimatorSet animatorSet = this.g1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.g1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        boolean F = F();
        if (!F) {
            wva wvaVar = this.n[0];
            if (wvaVar != null) {
                arrayList.add(wvaVar);
            }
            if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                arrayList.add(this.r);
                wva wvaVar2 = this.r;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                wvaVar2.setVisibility(i);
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
        mf0 mf0Var = this.f;
        if (mf0Var != null) {
            mf0Var.setVisibility(0);
            AnimatorSet animatorSet5 = this.g1;
            mf0 mf0Var2 = this.f;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animatorSet5.playTogether(ObjectAnimator.ofFloat(mf0Var2, property, f2));
        }
        this.A0 = true;
        requestLayout();
        this.g1.addListener(new x5(this, arrayList, z, F));
        this.g1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof n87) {
                n87 n87Var = (n87) drawable;
                n87Var.h = true;
                if (z) {
                    f6 = 1.0f;
                }
                n87Var.a(true, f6);
            }
        }
    }

    public final void H() {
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

    public void I(String str) {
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
                            s6Var.b.G(t7Var.T(z2));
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
        this.C1 = bm.R1();
        ch2 ch2Var = new ch2(this, recyclerView, (byte) 19);
        recyclerView.k(new y(ch2Var, (byte) 1));
        if (this.B1) {
            ch2Var.run();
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
                imageView.setBackgroundDrawable(eyb.c0(i, 1, -1));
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
            imageView2.setBackgroundDrawable(eyb.c0(i, 1, -1));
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
                if (drawable instanceof pe0) {
                    ((pe0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.s0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof pe0) {
                    ((pe0) drawable2).a(i);
                } else if (drawable2 instanceof n87) {
                    ((n87) drawable2).j = i;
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

    public final void Q(CharSequence charSequence, om omVar) {
        int i;
        wva[] wvaVarArr = this.n;
        if (charSequence != null && wvaVarArr[0] == null) {
            z(0);
        }
        wva wvaVar = wvaVarArr[0];
        if (wvaVar != null) {
            if (charSequence != null && !this.o0) {
                i = 0;
            } else {
                i = 4;
            }
            wvaVar.setVisibility(i);
            wva wvaVar2 = wvaVarArr[0];
            this.d0 = charSequence;
            wvaVar2.k(charSequence);
            if (this.D0) {
                om omVar2 = this.e0;
                if (dt8.B(omVar2)) {
                    omVar2.l(null);
                }
            }
            wva wvaVar3 = wvaVarArr[0];
            this.e0 = omVar;
            wvaVar3.i(omVar);
            if (this.D0) {
                om omVar3 = this.e0;
                if (dt8.B(omVar3)) {
                    omVar3.l(wvaVarArr[0]);
                }
            }
            wvaVarArr[0].setRightDrawableOnClick(this.f0);
        }
        this.z0 = false;
    }

    public final void R(CharSequence charSequence, boolean z, long j, f73 f73Var) {
        boolean z2;
        float f;
        wva[] wvaVarArr = this.n;
        if (wvaVarArr[0] != null && charSequence != null) {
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
                dt8.t(animate, f, 220L);
            }
            wva wvaVar = wvaVarArr[1];
            if (wvaVar != null) {
                if (wvaVar.getParent() != null) {
                    ((ViewGroup) wvaVarArr[1].getParent()).removeView(wvaVarArr[1]);
                }
                wvaVarArr[1] = null;
            }
            wvaVarArr[1] = wvaVarArr[0];
            wvaVarArr[0] = null;
            setTitle(charSequence);
            this.z0 = z;
            wvaVarArr[0].setAlpha(0.0f);
            if (!z2) {
                wva wvaVar2 = wvaVarArr[0];
                int M = bm.M(20.0f);
                if (!z) {
                    M = -M;
                }
                wvaVar2.setTranslationY(M);
            }
            ViewPropertyAnimator duration = wvaVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
            if (f73Var != null) {
                duration.setInterpolator(f73Var);
            }
            duration.start();
            this.y0 = true;
            ViewPropertyAnimator alpha = wvaVarArr[1].animate().alpha(0.0f);
            if (!z2) {
                int M2 = bm.M(20.0f);
                if (z) {
                    M2 = -M2;
                }
                alpha.translationY(M2);
            }
            if (f73Var != null) {
                alpha.setInterpolator(f73Var);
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
        wva wvaVar;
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
                om omVar = null;
                if (this.A1 != null) {
                    if (i == 2131751764) {
                        spannableStringBuilder = bm.H2(ii6.M0(2131743669, null), true, bm.M(2.6666667f), bm.M(2.0f));
                    } else {
                        spannableStringBuilder = null;
                    }
                    this.A1.a(spannableStringBuilder, true);
                }
                if (str != null) {
                    str2 = ii6.M0(i, str);
                } else {
                    CharSequence charSequence = this.d0;
                    omVar = this.e0;
                    str2 = charSequence;
                }
                wl4 wl4Var = this.P0;
                if (str != null && (indexOf = TextUtils.indexOf(str2, "...")) >= 0) {
                    SpannableString valueOf = SpannableString.valueOf(str2);
                    wl4Var.M(valueOf, indexOf);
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
                wva[] wvaVarArr = this.n;
                if ((spannableString == null || wvaVarArr[0] != null) && getMeasuredWidth() != 0 && ((wvaVar = wvaVarArr[0]) == null || wvaVar.getVisibility() == 0)) {
                    wva wvaVar2 = wvaVarArr[0];
                    if (wvaVar2 != null) {
                        wvaVar2.animate().cancel();
                        wva wvaVar3 = wvaVarArr[1];
                        if (wvaVar3 != null) {
                            wvaVar3.animate().cancel();
                        }
                        if (wvaVarArr[1] == null) {
                            z(1);
                        }
                        wvaVarArr[1].k(spannableString);
                        wvaVarArr[1].setDrawablePadding(bm.M(4.0f));
                        wvaVarArr[1].i(omVar);
                        wvaVarArr[1].setRightDrawableOnClick(this.f0);
                        if (dt8.B(omVar)) {
                            omVar.l(wvaVarArr[1]);
                        }
                        if (z) {
                            wl4Var.c(wvaVarArr[1]);
                        }
                        this.j1 = true;
                        float alpha = wvaVarArr[0].getAlpha();
                        wva wvaVar4 = wvaVarArr[1];
                        wvaVarArr[1] = wvaVarArr[0];
                        wvaVarArr[0] = wvaVar4;
                        wvaVar4.setAlpha(0.0f);
                        wvaVarArr[0].setTranslationY(-bm.M(20.0f));
                        wvaVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                        ViewPropertyAnimator alpha2 = wvaVarArr[1].animate().alpha(0.0f);
                        if (this.r == null) {
                            alpha2.translationY(bm.M(20.0f));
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
                        wvaVarArr[0].invalidate();
                        invalidate();
                    }
                    wvaVarArr[0].k(spannableString);
                    wvaVarArr[0].setDrawablePadding(bm.M(4.0f));
                    wvaVarArr[0].i(omVar);
                    wvaVarArr[0].setRightDrawableOnClick(this.f0);
                    if (dt8.B(omVar)) {
                        omVar.l(wvaVarArr[0]);
                    }
                    if (z) {
                        wl4Var.c(wvaVarArr[0]);
                    } else {
                        wl4Var.F(wvaVarArr[0]);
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
        c.r(bm.M(6.0f));
        this.a = c;
        if (z) {
            c.t(bm.M(18.33f), bm.M(23.0f), bm.M(23.0f), bm.M(18.33f));
        } else {
            c.s(bm.M(23.0f));
        }
        rm0 c2 = tm0Var.c(this, null, false);
        c2.q(xm0Var);
        dt8.s(c2, bm.M(23.0f), 6.0f);
        this.b = c2;
        rm0 c3 = tm0Var.c(this, null, false);
        c3.q(xm0Var);
        dt8.s(c3, bm.M(23.0f), 6.0f);
        this.c = c3;
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.setTranslationX(-bm.M(10.0f));
            this.F.setGlassMode(true);
        }
        u5 u5Var = this.G;
        if (u5Var != null) {
            u5Var.setTranslationX(-bm.M(10.0f));
            this.G.setGlassMode(true);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setTranslationX(bm.M(2.0f));
        }
    }

    public boolean U(View view) {
        if (this.M) {
            wva[] wvaVarArr = this.n;
            if (view == wvaVarArr[0] || view == wvaVarArr[1] || view == this.r || view == this.F || view == this.e || view == this.s || view == this.G0) {
                return true;
            }
        }
        return false;
    }

    public void V(View[] viewArr, boolean[] zArr) {
        if (this.G != null && !this.K) {
            this.K = true;
            q();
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
                    wva wvaVar = this.n[0];
                    if (wvaVar != null) {
                        arrayList.add(ObjectAnimator.ofFloat(wvaVar, property, 0.0f));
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
                if (hp2.h(i) < 0.699999988079071d) {
                    bm.n3((Activity) getContext(), false);
                } else {
                    bm.n3((Activity) getContext(), true);
                }
            } else {
                sv7.e().k(sv7.w4, new Object[0]);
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
                if (drawable instanceof pe0) {
                    ((pe0) drawable).c(true, 1.0f);
                }
                this.e.setBackgroundDrawable(eyb.c0(this.r0, 1, -1));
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
            wl4 wl4Var = this.P0;
            if (z) {
                wl4Var.a = true;
                AnimatorSet animatorSet = (AnimatorSet) wl4Var.d;
                if (!animatorSet.isRunning()) {
                    animatorSet.start();
                    return;
                }
                return;
            }
            wl4Var.a = false;
            ((AnimatorSet) wl4Var.d).cancel();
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
    public final void b(lva lvaVar, t7 t7Var) {
        this.a1 = lvaVar;
        this.b1 = t7Var;
        invalidate();
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        int M;
        int M2 = bm.M(6.0f);
        float f = 0.0f;
        if (t7Var.getParent() == this.F && this.c != null && !this.w1 && !this.R0 && this.m1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
            rectF.set(this.c.getBounds());
            float f2 = M2;
            rectF.inset(f2, f2);
            return true;
        }
        float M3 = bm.M(46.0f) / 2.0f;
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
        wva[] wvaVarArr;
        wva wvaVar;
        int M = bm.M(6.0f);
        int M2 = bm.M(46.0f);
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
            if (this.I0 && (wvaVar = (wvaVarArr = this.n)[0]) != null && wvaVar.getVisibility() == 0) {
                i2 = 0;
                int M3 = bm.M(48.0f) + ((int) Math.ceil(wvaVarArr[0].getTextWidth())) + i6;
                int round = Math.round(wvaVarArr[0].getTranslationX()) + ((getWidth() - M3) / 2);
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
                int X1 = bm.X1(f, i8, max);
                if (z) {
                    i5 = i9;
                } else {
                    i5 = 0;
                }
                if (this.T0 != null) {
                    f2 = 1.0f - on0Var2.e;
                }
                int X12 = bm.X1(f2, i5, i9);
                int width = getWidth() - X1;
                int i10 = width - X12;
                if (this.T0 != null) {
                    int X13 = bm.X1(Math.max(this.m1, actionModeFactor), Math.min(i10, ((int) this.n1.f) + i6), i10);
                    X12 = ((width + X12) - X13) / 2;
                    width = X12 + X13;
                    float M4 = bm.M(3.0f) + ((X12 - ((ViewGroup.MarginLayoutParams) this.T0.getLayoutParams()).leftMargin) - this.T0.getLeftPadding()) + M;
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
            this.L0.i(canvas, getY(), rect, paint);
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

    public wva getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public br5 getBackButtonState() {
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
    public ayb getMenuResourcesProvider() {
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
    public lva getOpenMenuOverlay() {
        return this.a1;
    }

    public mf0 getSearchAvatarImageView() {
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
        return bm.m;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r != null && (charSequence = this.B0) != null) {
            return charSequence.toString();
        }
        return null;
    }

    public int getSubtitleColorInternal() {
        wva wvaVar = this.r;
        if (wvaVar != null) {
            return wvaVar.getTextColor();
        }
        return 0;
    }

    public wva getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        wva wvaVar = this.n[0];
        if (wvaVar == null) {
            return null;
        }
        return wvaVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.w0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        float f;
        wva wvaVar = this.n[0];
        if (wvaVar == null) {
            TextPaint textPaint = new TextPaint(1);
            if (!bm.R1() && getResources().getConfiguration().orientation == 2) {
                f = 18.0f;
            } else {
                f = 20.0f;
            }
            textPaint.setTextSize(bm.M(f));
            return textPaint.getFontMetricsInt();
        }
        return wvaVar.getPaint().getFontMetricsInt();
    }

    public wva getTitleTextView() {
        return this.n[0];
    }

    public wva getTitleTextView2() {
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
    public final rm0 k(lva lvaVar) {
        tm0 tm0Var = this.X0;
        if (tm0Var == null) {
            tm0Var = this.V0;
        }
        if (tm0Var == null) {
            return null;
        }
        rm0 c = tm0Var.c(lvaVar, null, false);
        c.q(this.W0);
        dt8.s(c, bm.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        float f;
        int u0;
        int u02;
        if (this.B1) {
            if (this.C1) {
                f = 1.0f;
            } else {
                f = this.G1;
            }
            int i = this.E1;
            ayb aybVar = this.K0;
            if (i == -1) {
                u0 = 0;
            } else {
                u0 = eyb.u0(i, aybVar);
            }
            int i2 = this.D1;
            if (i2 == -1) {
                u02 = 0;
            } else {
                u02 = eyb.u0(i2, aybVar);
            }
            if (u02 == 0) {
                u02 = hp2.o(u0, 0);
            }
            if (u0 == 0) {
                u0 = hp2.o(u02, 0);
            }
            setBackgroundColor(hp2.f(f, u0, u02));
            setShadowAlpha((int) ((1.0f - f) * 255.0f));
            if (this.M0) {
                invalidate();
            }
        }
    }

    public final void n() {
        if (!ii6.a0) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.setOrdering(0);
            transitionSet.addTransition(new Fade());
            transitionSet.addTransition(new a6((byte) 0));
            this.A0 = false;
            transitionSet.setDuration(220L);
            transitionSet.setInterpolator((TimeInterpolator) f73.f);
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
        int min = Math.min(getMeasuredWidth() - bm.M(116.0f), this.T0.getVisualWidth());
        rb4 rb4Var = this.n1;
        if (z) {
            if (rb4Var.h) {
                f = rb4Var.g;
            } else {
                f = rb4Var.f;
            }
            float f2 = min;
            if (f != f2) {
                rb4Var.a(f2);
            }
        } else {
            rb4Var.c(min);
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
                if (hp2.h(i) < 0.699999988079071d) {
                    bm.n3((Activity) getContext(), false);
                } else {
                    bm.n3((Activity) getContext(), true);
                }
            } else {
                sv7.e().k(sv7.w4, new Object[0]);
            }
        }
        om omVar = this.e0;
        if (dt8.B(omVar)) {
            omVar.l(this.n[0]);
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
                if (hp2.h(i) < 0.699999988079071d) {
                    bm.n3((Activity) getContext(), false);
                } else {
                    bm.n3((Activity) getContext(), true);
                }
            } else {
                sv7.e().k(sv7.w4, new Object[0]);
            }
        }
        om omVar = this.e0;
        if (dt8.B(omVar)) {
            omVar.l(null);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable y0;
        if (this.S && !this.j0 && !ii6.a0 && motionEvent.getAction() == 0 && (y0 = eyb.y0()) != null && y0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.W = true;
            nxa nxaVar = this.T;
            wva[] wvaVarArr = this.n;
            if (nxaVar == null) {
                this.U = null;
                this.T = new nxa(0);
                wvaVarArr[0].invalidate();
                invalidate();
            } else {
                this.T = null;
                ?? obj = new Object();
                obj.c = new ArrayList();
                obj.d = new ArrayList();
                Paint paint = new Paint(1);
                obj.b = paint;
                paint.setStrokeWidth(bm.M(1.5f));
                paint.setColor(eyb.v0(null, eyb.u8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) obj.d).add(new on4(obj));
                }
                this.U = obj;
                wvaVarArr[0].invalidate();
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
            if (!(drawable instanceof pe0) && !(drawable instanceof n87)) {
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

    public final void q() {
        int i;
        int i2;
        float f;
        s6 s6Var = this.F;
        boolean z = false;
        if (s6Var != null) {
            i = (s6Var.getItemsWidth() - bm.M(1.0f)) - bm.M(1.0f);
        } else {
            i = 0;
        }
        int max = Math.max(0, i);
        u5 u5Var = this.G;
        if (u5Var != null) {
            i2 = (u5Var.getItemsWidth() - bm.M(1.0f)) - bm.M(1.0f);
        } else {
            i2 = 0;
        }
        int max2 = Math.max(0, i2);
        Typeface typeface = bm.a;
        if (this.K) {
            max = max2;
        }
        if (max > 0) {
            z = true;
        }
        this.q1.a(z, this.v1);
        rb4 rb4Var = this.p1;
        if (rb4Var.h) {
            f = rb4Var.g;
        } else {
            f = rb4Var.f;
        }
        float f2 = max;
        if (f != f2) {
            if (this.v1) {
                rb4Var.a(f2);
            } else {
                rb4Var.c(f2);
            }
        }
    }

    public void r(boolean z) {
        s6 s6Var;
        if (this.o0 && (s6Var = this.F) != null) {
            s6Var.h(z);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public final s6 s() {
        return t(null);
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.v0 = d6Var;
    }

    public void setActionModeColor(int i) {
        u5 u5Var = this.G;
        if (u5Var != null) {
            fzb fzbVar = gzb.a;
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
            gzb.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(k7a k7aVar) {
        float f;
        int i = eyb.U6;
        int i2 = eyb.m8;
        this.D1 = i;
        this.E1 = i2;
        this.C1 = bm.R1();
        m();
        ch2 ch2Var = new ch2(this, k7aVar, (byte) 18);
        k7aVar.M.add(ch2Var);
        if (this.B1) {
            ch2Var.run();
            return;
        }
        this.B1 = true;
        boolean canScrollVertically = k7aVar.canScrollVertically(-1);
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
        if (drawable instanceof pe0) {
            pe0 pe0Var = (pe0) drawable;
            if (C()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            pe0Var.c(false, f);
            pe0Var.b(this.t0);
            pe0Var.a(this.s0);
        } else if (drawable instanceof n87) {
            n87 n87Var = (n87) drawable;
            n87Var.k = this.y;
            n87Var.j = this.s0;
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
            if (drawable instanceof n87) {
                ((n87) drawable).k = i;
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
        wva[] wvaVarArr = this.n;
        int length = wvaVarArr.length;
        int i2 = 0;
        while (true) {
            i = 19;
            if (i2 >= length) {
                break;
            }
            wva wvaVar = wvaVarArr[i2];
            if (wvaVar != null) {
                if (z) {
                    i = 17;
                }
                wvaVar.setGravity(i);
            }
            i2++;
        }
        wva wvaVar2 = this.r;
        if (wvaVar2 != null) {
            if (z) {
                i = 17;
            }
            wvaVar2.setGravity(i);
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
        k55 k55Var = this.Y0;
        if (k55Var != null) {
            k55Var.j(f);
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
        wva[] wvaVarArr = this.n;
        wva wvaVar = wvaVarArr[0];
        if (wvaVar != null) {
            wvaVar.setRightDrawableOnClick(onClickListener);
        }
        wva wvaVar2 = wvaVarArr[1];
        if (wvaVar2 != null) {
            wvaVar2.setRightDrawableOnClick(this.f0);
        }
    }

    public void setSearchAvatarImageView(mf0 mf0Var) {
        mf0 mf0Var2 = this.f;
        if (mf0Var2 != mf0Var) {
            if (mf0Var2 != null) {
                removeView(mf0Var2);
            }
            this.f = mf0Var;
            if (mf0Var != null) {
                addView(mf0Var);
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

    public void setSearchFilter(ql4 ql4Var) {
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.setFilter(ql4Var);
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
            wva wvaVar = this.r;
            if (!isEmpty && !this.o0) {
                i = 0;
            } else {
                i = 8;
            }
            wvaVar.setVisibility(i);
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
        gzb.q(this.r);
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
        wva[] wvaVarArr = this.n;
        if (wvaVarArr[0] == null) {
            z(0);
        }
        this.w0 = i;
        gzb.q(wvaVarArr[0]);
        wvaVarArr[0].setTextColor(i);
        wvaVarArr[0].setEmojiColor(i);
        wva wvaVar = wvaVarArr[1];
        if (wvaVar != null) {
            gzb.q(wvaVar);
            wvaVarArr[1].setTextColor(i);
            wvaVarArr[1].setEmojiColor(i);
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

    public final s6 t(String str) {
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
            f = -bm.M(10.0f);
        } else {
            f = 0.0f;
        }
        u5Var2.setTranslationX(f);
        this.G.setGlassMode(this.Q0);
        u5 u5Var3 = this.G;
        u5Var3.c = true;
        u5Var3.setClickable(true);
        if (!this.Q0) {
            gzb.h(eyb.q8, this.K0, this.G);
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
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        invalidate();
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
            c6Var.b();
        }
    }

    public final void v() {
        if (this.s != null) {
            return;
        }
        wva wvaVar = new wva(getContext());
        this.s = wvaVar;
        wvaVar.setGravity(3);
        this.s.setVisibility(8);
        gzb.W(this.s, eyb.v8, this.K0);
        addView(this.s, 0, j3f.e(-2, -2, 51));
    }

    public final void w() {
        if (this.e != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setBackgroundDrawable(eyb.c0(this.q0, 1, -1));
        this.e.setPadding(bm.M(1.0f), 0, 0, 0);
        addView(this.e, j3f.e(54, 54, 51));
        this.e.setOnClickListener(new s5(this, (byte) 1));
        this.e.setContentDescription(ii6.M0(2131754874, null));
    }

    public final s6 x() {
        s6 s6Var = this.F;
        if (s6Var != null) {
            return s6Var;
        }
        s6 s6Var2 = new s6(getContext(), this);
        this.F = s6Var2;
        addView(s6Var2, 0, j3f.e(-2, -1, 5));
        return this.F;
    }

    public final void y() {
        if (this.r != null) {
            return;
        }
        wva wvaVar = new wva(getContext());
        this.r = wvaVar;
        wvaVar.setGravity(3);
        this.r.setVisibility(8);
        gzb.W(this.r, eyb.v8, this.K0);
        addView(this.r, 0, j3f.e(-2, -2, 51));
    }

    public final void z(int i) {
        int i2;
        View[] viewArr = this.n;
        if (viewArr[i] != null) {
            return;
        }
        wva wvaVar = new wva(getContext());
        viewArr[i] = wvaVar;
        if (this.I0) {
            i2 = 17;
        } else {
            i2 = 19;
        }
        wvaVar.setGravity(i2);
        int i3 = this.w0;
        if (i3 != 0) {
            viewArr[i].setTextColor(i3);
        } else {
            gzb.W(viewArr[i], eyb.u8, this.K0);
        }
        wva wvaVar2 = viewArr[i];
        wvaVar2.setEmojiColor(wvaVar2.getTextColor());
        viewArr[i].setTypeface(bm.o());
        viewArr[i].setDrawablePadding(bm.M(4.0f));
        viewArr[i].setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        viewArr[i].setRightDrawableTopPadding(-bm.M(1.0f));
        if (this.H0) {
            this.G0.addView(viewArr[i], 0, j3f.e(-2, -2, 51));
        } else {
            addView(viewArr[i], 0, j3f.e(-2, -2, 51));
        }
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void E(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        J(recyclerView, eyb.U6, eyb.m8);
    }
}
