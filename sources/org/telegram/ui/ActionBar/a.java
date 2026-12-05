package org.telegram.ui.ActionBar;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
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
public class a extends FrameLayout implements sa4, evb, x67 {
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
    public r6 F;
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
    public final hvb K0;
    public boolean L;
    public bua L0;
    public boolean M;
    public boolean M0;
    public boolean N;
    public final Paint N0;
    public boolean O;
    public final Rect O0;
    public int P;
    public final bl4 P0;
    public AnimatorSet Q;
    public boolean Q0;
    public View[] R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public cva T;
    public t92 T0;
    public tm4 U;
    public boolean U0;
    public Paint.FontMetricsInt V;
    public jm0 V0;
    public boolean W;
    public mm0 W0;
    public jm0 X0;
    public i35 Y0;
    public int Z0;
    public hm0 a;
    public Rect a0;
    public wsa a1;
    public hm0 b;
    public int b0;
    public s7 b1;
    public hm0 c;
    public boolean c0;
    public final RectF c1;
    public final uo5 d;
    public CharSequence d0;
    public boolean d1;
    public ImageView e;
    public cm e0;
    public Runnable e1;
    public bf0 f;
    public View.OnClickListener f0;
    public l79 f1;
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
    public final gta[] n;
    public boolean n0;
    public final ta4 n1;
    public boolean o0;
    public final dn0 o1;
    public float p0;
    public final ta4 p1;
    public int q0;
    public final dn0 q1;
    public gta r;
    public int r0;
    public int r1;
    public gta s;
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

    public a(Context context, hvb hvbVar) {
        super(context);
        this.d = uo5.a;
        this.n = new gta[2];
        this.J = true;
        this.L = true;
        this.N = true;
        this.h0 = new Object[3];
        this.l0 = true;
        this.m0 = 255;
        this.w0 = 0;
        this.N0 = new Paint();
        this.O0 = new Rect();
        this.P0 = new bl4(this);
        this.c1 = new RectF();
        this.k1 = -1;
        j63 j63Var = j63.h;
        this.n1 = new ta4(0, this, j63Var, 380L);
        this.o1 = new dn0(0, this, j63Var, 380L, false);
        this.p1 = new ta4(0, this, j63Var, 320L);
        this.q1 = new dn0(0, this, j63Var, 320L, false);
        this.x1 = true;
        this.z1 = 255;
        this.F1 = true;
        this.G1 = 1.0f;
        this.K0 = hvbVar;
        setOnClickListener(new s5(this, (byte) 0));
    }

    public static int getCurrentActionBarHeight() {
        if (pl.Q1()) {
            return pl.M(58.0f);
        }
        Point point = pl.q;
        if (point.x > point.y) {
            return pl.M(48.0f);
        }
        return pl.M(56.0f);
    }

    public static View z(a aVar, float f, float f2, View view) {
        for (int childCount = aVar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = aVar.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && childAt != view && f >= childAt.getX() && f <= childAt.getX() + childAt.getWidth() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        invalidate();
    }

    public void B() {
        u5 u5Var = this.G;
        if (u5Var != null && this.K) {
            int childCount = u5Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = u5Var.getChildAt(i);
                if (childAt instanceof s7) {
                    ((s7) childAt).p();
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
            gta[] gtaVarArr = this.n;
            if (!z) {
                gta gtaVar = gtaVarArr[0];
                if (gtaVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(gtaVar, property, 1.0f));
                }
                if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                    arrayList.add(ObjectAnimator.ofFloat(this.r, property, 1.0f));
                }
            }
            r6 r6Var = this.F;
            if (r6Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(r6Var, property, 1.0f));
            }
            int i3 = this.y;
            if (i3 != 0 && !this.Q0) {
                if (mo2.h(i3) < 0.699999988079071d) {
                    pl.m3((Activity) getContext(), false);
                } else {
                    pl.m3((Activity) getContext(), true);
                }
            } else {
                rt7.e().k(rt7.w4, new Object[0]);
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
                gta gtaVar2 = gtaVarArr[0];
                if (gtaVar2 != null) {
                    gtaVar2.setVisibility(0);
                }
                if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                    this.r.setVisibility(0);
                }
            }
            r6 r6Var2 = this.F;
            if (r6Var2 != null) {
                r6Var2.setVisibility(0);
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof ee0) {
                    ((ee0) drawable).c(true, 0.0f);
                }
                this.e.setBackgroundDrawable(lvb.f0(this.q0, 1, -1));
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
        q();
        AnimatorSet animatorSet = this.g1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.g1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        boolean E = E();
        if (!E) {
            gta gtaVar = this.n[0];
            if (gtaVar != null) {
                arrayList.add(gtaVar);
            }
            if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                arrayList.add(this.r);
                gta gtaVar2 = this.r;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                gtaVar2.setVisibility(i);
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
        bf0 bf0Var = this.f;
        if (bf0Var != null) {
            bf0Var.setVisibility(0);
            AnimatorSet animatorSet5 = this.g1;
            bf0 bf0Var2 = this.f;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animatorSet5.playTogether(ObjectAnimator.ofFloat(bf0Var2, property, f2));
        }
        this.A0 = true;
        requestLayout();
        this.g1.addListener(new x5(this, arrayList, z, E));
        this.g1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof q67) {
                q67 q67Var = (q67) drawable;
                q67Var.h = true;
                if (z) {
                    f6 = 1.0f;
                }
                q67Var.a(true, f6);
            }
        }
    }

    public final void G() {
        r6 r6Var = this.F;
        int childCount = r6Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = r6Var.getChildAt(i);
            if (childAt instanceof s7) {
                s7 s7Var = (s7) childAt;
                if (s7Var.v()) {
                    s7Var.F();
                }
            }
        }
    }

    public void H(String str) {
        r6 r6Var = this.F;
        if (r6Var != null) {
            boolean z = this.o0;
            boolean z2 = !z;
            int childCount = r6Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = r6Var.getChildAt(i);
                if (childAt instanceof s7) {
                    s7 s7Var = (s7) childAt;
                    if (s7Var.v()) {
                        if (!z) {
                            r6Var.b.F(s7Var.T(z2));
                        }
                        s7Var.P("", false);
                        s7Var.getSearchField().setSelection(0);
                        return;
                    }
                }
            }
        }
    }

    public final void I(RecyclerView recyclerView, int i, int i2) {
        float f;
        this.D1 = i;
        this.E1 = i2;
        this.C1 = pl.Q1();
        lg2 lg2Var = new lg2(this, recyclerView, (byte) 19);
        recyclerView.j(new y(lg2Var, (byte) 1));
        if (this.B1) {
            lg2Var.run();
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
                imageView.setBackgroundDrawable(lvb.f0(i, 1, -1));
            }
            u5 u5Var = this.G;
            if (u5Var != null) {
                u5Var.s();
                return;
            }
            return;
        }
        this.q0 = i;
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setBackgroundDrawable(lvb.f0(i, 1, -1));
        }
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.s();
        }
    }

    public void L(int i, boolean z) {
        if (z) {
            this.t0 = i;
            u5 u5Var = this.G;
            if (u5Var != null) {
                u5Var.t();
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof ee0) {
                    ((ee0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.s0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof ee0) {
                    ((ee0) drawable2).a(i);
                } else if (drawable2 instanceof q67) {
                    ((q67) drawable2).j = i;
                } else if ((drawable2 instanceof BitmapDrawable) || (drawable2 instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
            r6 r6Var = this.F;
            if (r6Var != null) {
                r6Var.t();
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
                    if (childAt instanceof s7) {
                        ((s7) childAt).I(i);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        r6 r6Var = this.F;
        if (r6Var != null) {
            int childCount2 = r6Var.getChildCount();
            while (i2 < childCount2) {
                View childAt2 = r6Var.getChildAt(i2);
                if (childAt2 instanceof s7) {
                    ((s7) childAt2).I(i);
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
                    if (childAt instanceof s7) {
                        ((s7) childAt).O(i, z);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        r6 r6Var = this.F;
        if (r6Var != null) {
            int childCount2 = r6Var.getChildCount();
            while (i2 < childCount2) {
                View childAt2 = r6Var.getChildAt(i2);
                if (childAt2 instanceof s7) {
                    ((s7) childAt2).O(i, z);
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
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.setPopupItemsSelectorColor(i);
        }
    }

    public final void P(int i, boolean z) {
        r6 r6Var = this.F;
        if (r6Var != null) {
            int childCount = r6Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = r6Var.getChildAt(i2);
                if (childAt instanceof s7) {
                    s7 s7Var = (s7) childAt;
                    if (s7Var.v()) {
                        if (z) {
                            s7Var.getSearchField().setHintTextColor(i);
                            return;
                        } else {
                            s7Var.getSearchField().setTextColor(i);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void Q(CharSequence charSequence, cm cmVar) {
        int i;
        gta[] gtaVarArr = this.n;
        if (charSequence != null && gtaVarArr[0] == null) {
            y(0);
        }
        gta gtaVar = gtaVarArr[0];
        if (gtaVar != null) {
            if (charSequence != null && !this.o0) {
                i = 0;
            } else {
                i = 4;
            }
            gtaVar.setVisibility(i);
            gta gtaVar2 = gtaVarArr[0];
            this.d0 = charSequence;
            gtaVar2.k(charSequence);
            if (this.D0) {
                cm cmVar2 = this.e0;
                if (xq8.A(cmVar2)) {
                    cmVar2.l(null);
                }
            }
            gta gtaVar3 = gtaVarArr[0];
            this.e0 = cmVar;
            gtaVar3.i(cmVar);
            if (this.D0) {
                cm cmVar3 = this.e0;
                if (xq8.A(cmVar3)) {
                    cmVar3.l(gtaVarArr[0]);
                }
            }
            gtaVarArr[0].setRightDrawableOnClick(this.f0);
        }
        this.z0 = false;
    }

    public final void R(CharSequence charSequence, boolean z, long j, j63 j63Var) {
        boolean z2;
        float f;
        gta[] gtaVarArr = this.n;
        if (gtaVarArr[0] != null && charSequence != null) {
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
                xq8.s(animate, f, 220L);
            }
            gta gtaVar = gtaVarArr[1];
            if (gtaVar != null) {
                if (gtaVar.getParent() != null) {
                    ((ViewGroup) gtaVarArr[1].getParent()).removeView(gtaVarArr[1]);
                }
                gtaVarArr[1] = null;
            }
            gtaVarArr[1] = gtaVarArr[0];
            gtaVarArr[0] = null;
            setTitle(charSequence);
            this.z0 = z;
            gtaVarArr[0].setAlpha(0.0f);
            if (!z2) {
                gta gtaVar2 = gtaVarArr[0];
                int M = pl.M(20.0f);
                if (!z) {
                    M = -M;
                }
                gtaVar2.setTranslationY(M);
            }
            ViewPropertyAnimator duration = gtaVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
            if (j63Var != null) {
                duration.setInterpolator(j63Var);
            }
            duration.start();
            this.y0 = true;
            ViewPropertyAnimator alpha = gtaVarArr[1].animate().alpha(0.0f);
            if (!z2) {
                int M2 = pl.M(20.0f);
                if (z) {
                    M2 = -M2;
                }
                alpha.translationY(M2);
            }
            if (j63Var != null) {
                alpha.setInterpolator(j63Var);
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
        gta gtaVar;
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
                cm cmVar = null;
                if (this.A1 != null) {
                    if (i == 2131751762) {
                        spannableStringBuilder = pl.G2(ag6.M0(2131743707, null), true, pl.M(2.6666667f), pl.M(2.0f));
                    } else {
                        spannableStringBuilder = null;
                    }
                    this.A1.a(spannableStringBuilder, true);
                }
                if (str != null) {
                    str2 = ag6.M0(i, str);
                } else {
                    CharSequence charSequence = this.d0;
                    cmVar = this.e0;
                    str2 = charSequence;
                }
                bl4 bl4Var = this.P0;
                if (str != null && (indexOf = TextUtils.indexOf(str2, "...")) >= 0) {
                    SpannableString valueOf = SpannableString.valueOf(str2);
                    bl4Var.M(valueOf, indexOf);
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
                gta[] gtaVarArr = this.n;
                if ((spannableString == null || gtaVarArr[0] != null) && getMeasuredWidth() != 0 && ((gtaVar = gtaVarArr[0]) == null || gtaVar.getVisibility() == 0)) {
                    gta gtaVar2 = gtaVarArr[0];
                    if (gtaVar2 != null) {
                        gtaVar2.animate().cancel();
                        gta gtaVar3 = gtaVarArr[1];
                        if (gtaVar3 != null) {
                            gtaVar3.animate().cancel();
                        }
                        if (gtaVarArr[1] == null) {
                            y(1);
                        }
                        gtaVarArr[1].k(spannableString);
                        gtaVarArr[1].setDrawablePadding(pl.M(4.0f));
                        gtaVarArr[1].i(cmVar);
                        gtaVarArr[1].setRightDrawableOnClick(this.f0);
                        if (xq8.A(cmVar)) {
                            cmVar.l(gtaVarArr[1]);
                        }
                        if (z) {
                            bl4Var.c(gtaVarArr[1]);
                        }
                        this.j1 = true;
                        float alpha = gtaVarArr[0].getAlpha();
                        gta gtaVar4 = gtaVarArr[1];
                        gtaVarArr[1] = gtaVarArr[0];
                        gtaVarArr[0] = gtaVar4;
                        gtaVar4.setAlpha(0.0f);
                        gtaVarArr[0].setTranslationY(-pl.M(20.0f));
                        gtaVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                        ViewPropertyAnimator alpha2 = gtaVarArr[1].animate().alpha(0.0f);
                        if (this.r == null) {
                            alpha2.translationY(pl.M(20.0f));
                        } else {
                            alpha2.scaleY(0.7f).scaleX(0.7f);
                        }
                        requestLayout();
                        this.A0 = true;
                        alpha2.setDuration(220L).setListener(new w5(this, (byte) 1)).start();
                    }
                } else {
                    y(0);
                    if (this.S) {
                        gtaVarArr[0].invalidate();
                        invalidate();
                    }
                    gtaVarArr[0].k(spannableString);
                    gtaVarArr[0].setDrawablePadding(pl.M(4.0f));
                    gtaVarArr[0].i(cmVar);
                    gtaVarArr[0].setRightDrawableOnClick(this.f0);
                    if (xq8.A(cmVar)) {
                        cmVar.l(gtaVarArr[0]);
                    }
                    if (z) {
                        bl4Var.c(gtaVarArr[0]);
                    } else {
                        bl4Var.F(gtaVarArr[0]);
                    }
                }
                if (runnable == null) {
                    runnable = this.i0;
                }
                this.k0 = runnable;
            }
        }
    }

    public final void T(jm0 jm0Var, mm0 mm0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.Q0 = true;
        this.S0 = z;
        this.V0 = jm0Var;
        this.W0 = mm0Var;
        hm0 c = jm0Var.c(this, null, false);
        c.q(mm0Var);
        c.r(pl.M(6.0f));
        this.a = c;
        if (z) {
            c.t(pl.M(18.33f), pl.M(23.0f), pl.M(23.0f), pl.M(18.33f));
        } else {
            c.s(pl.M(23.0f));
        }
        hm0 c2 = jm0Var.c(this, null, false);
        c2.q(mm0Var);
        xq8.r(c2, pl.M(23.0f), 6.0f);
        this.b = c2;
        hm0 c3 = jm0Var.c(this, null, false);
        c3.q(mm0Var);
        xq8.r(c3, pl.M(23.0f), 6.0f);
        this.c = c3;
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.setTranslationX(-pl.M(10.0f));
            this.F.setGlassMode(true);
        }
        u5 u5Var = this.G;
        if (u5Var != null) {
            u5Var.setTranslationX(-pl.M(10.0f));
            this.G.setGlassMode(true);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setTranslationX(pl.M(2.0f));
        }
    }

    public boolean U(View view) {
        if (this.M) {
            gta[] gtaVarArr = this.n;
            if (view == gtaVarArr[0] || view == gtaVarArr[1] || view == this.r || view == this.F || view == this.e || view == this.s || view == this.G0) {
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
                    gta gtaVar = this.n[0];
                    if (gtaVar != null) {
                        arrayList.add(ObjectAnimator.ofFloat(gtaVar, property, 0.0f));
                    }
                    if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                        arrayList.add(ObjectAnimator.ofFloat(this.r, property, 0.0f));
                    }
                }
                r6 r6Var = this.F;
                if (r6Var != null) {
                    arrayList.add(ObjectAnimator.ofFloat(r6Var, property, 0.0f));
                }
            }
            int i = this.x;
            if (i == 0) {
                i = this.y;
            }
            if (i != 0 && !this.Q0) {
                if (mo2.h(i) < 0.699999988079071d) {
                    pl.m3((Activity) getContext(), false);
                } else {
                    pl.m3((Activity) getContext(), true);
                }
            } else {
                rt7.e().k(rt7.w4, new Object[0]);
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
                if (drawable instanceof ee0) {
                    ((ee0) drawable).c(true, 1.0f);
                }
                this.e.setBackgroundDrawable(lvb.f0(this.r0, 1, -1));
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
            bl4 bl4Var = this.P0;
            if (z) {
                bl4Var.a = true;
                AnimatorSet animatorSet = (AnimatorSet) bl4Var.d;
                if (!animatorSet.isRunning()) {
                    animatorSet.start();
                    return;
                }
                return;
            }
            bl4Var.a = false;
            ((AnimatorSet) bl4Var.d).cancel();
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
    public final void b(wsa wsaVar, s7 s7Var) {
        this.a1 = wsaVar;
        this.b1 = s7Var;
        invalidate();
    }

    @Override
    public final boolean c(s7 s7Var, RectF rectF) {
        int M;
        int M2 = pl.M(6.0f);
        float f = 0.0f;
        if (s7Var.getParent() == this.F && this.c != null && !this.w1 && !this.R0 && this.m1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
            rectF.set(this.c.getBounds());
            float f2 = M2;
            rectF.inset(f2, f2);
            return true;
        }
        float M3 = pl.M(46.0f) / 2.0f;
        View view = (View) s7Var.getParent();
        if (view != null) {
            f = view.getX();
        }
        float width = (s7Var.getWidth() / 2.0f) + s7Var.getX() + f;
        float height = ((getHeight() - this.P) - ((getCurrentActionBarHeight() + M) / 2.0f)) + M3;
        rectF.set(width - M3, height - M3, width + M3, height + M3);
        return false;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public void dispatchDraw(android.graphics.Canvas r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ActionBar.a.dispatchDraw(android.graphics.Canvas):void");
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
            View z3 = z(this, f, f2, this.T0);
            if (z3 == null) {
                z3 = z(this, f, f2, null);
            }
            hm0 hm0Var = this.a;
            boolean z4 = true;
            if (hm0Var != null && hm0Var.getBounds().contains(x, y)) {
                z = true;
            } else {
                z = false;
            }
            if (z3 != null && z3 != this.T0) {
                hm0 hm0Var2 = this.b;
                if (hm0Var2 != null && hm0Var2.getBounds().contains(x, y)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z5 = z | z2;
                hm0 hm0Var3 = this.c;
                if (hm0Var3 == null || !hm0Var3.getBounds().contains(x, y)) {
                    z4 = false;
                }
                z = z5 | z4;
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
    public final boolean e(s7 s7Var) {
        return false;
    }

    public final boolean f(String str) {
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
    public final boolean g() {
        return true;
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.v0;
    }

    public r6 getActionMode() {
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

    public gta getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public uo5 getBackButtonState() {
        return this.d;
    }

    public int getBackgroundColor() {
        return this.y;
    }

    @Override
    public int getButtonsGlassBackgroundColor() {
        mm0 mm0Var = this.W0;
        if (mm0Var != null) {
            return mm0Var.a(mm0Var.e);
        }
        return 0;
    }

    @Override
    public zl0 getButtonsGlassColorProvider() {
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
    public zl0 getMenuGlassColorProvider() {
        return this.W0;
    }

    @Override
    public int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public hvb getMenuResourcesProvider() {
        return this.K0;
    }

    @Override
    public int getMenuRise() {
        return this.Z0;
    }

    @Override
    public View getMenuView() {
        return this.F;
    }

    public boolean getOccupyStatusBar() {
        return this.J;
    }

    @Override
    public wsa getOpenMenuOverlay() {
        return this.a1;
    }

    public bf0 getSearchAvatarImageView() {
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
        return pl.m;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r != null && (charSequence = this.B0) != null) {
            return charSequence.toString();
        }
        return null;
    }

    public int getSubtitleColorInternal() {
        gta gtaVar = this.r;
        if (gtaVar != null) {
            return gtaVar.getTextColor();
        }
        return 0;
    }

    public gta getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        gta gtaVar = this.n[0];
        if (gtaVar == null) {
            return null;
        }
        return gtaVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.w0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        float f;
        gta gtaVar = this.n[0];
        if (gtaVar == null) {
            TextPaint textPaint = new TextPaint(1);
            if (!pl.Q1() && getResources().getConfiguration().orientation == 2) {
                f = 18.0f;
            } else {
                f = 20.0f;
            }
            textPaint.setTextSize(pl.M(f));
            return textPaint.getFontMetricsInt();
        }
        return gtaVar.getPaint().getFontMetricsInt();
    }

    public gta getTitleTextView() {
        return this.n[0];
    }

    public gta getTitleTextView2() {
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
    public final boolean j(s7 s7Var) {
        return true;
    }

    @Override
    public final hm0 k(wsa wsaVar) {
        jm0 jm0Var = this.X0;
        if (jm0Var == null) {
            jm0Var = this.V0;
        }
        if (jm0Var == null) {
            return null;
        }
        hm0 c = jm0Var.c(wsaVar, null, false);
        c.q(this.W0);
        xq8.r(c, pl.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        float f;
        int v0;
        int v02;
        if (this.B1) {
            if (this.C1) {
                f = 1.0f;
            } else {
                f = this.G1;
            }
            int i = this.E1;
            hvb hvbVar = this.K0;
            if (i == -1) {
                v0 = 0;
            } else {
                v0 = lvb.v0(i, hvbVar);
            }
            int i2 = this.D1;
            if (i2 == -1) {
                v02 = 0;
            } else {
                v02 = lvb.v0(i2, hvbVar);
            }
            if (v02 == 0) {
                v02 = mo2.o(v0, 0);
            }
            if (v0 == 0) {
                v0 = mo2.o(v02, 0);
            }
            setBackgroundColor(mo2.f(f, v0, v02));
            setShadowAlpha((int) ((1.0f - f) * 255.0f));
            if (this.M0) {
                invalidate();
            }
        }
    }

    public final void n() {
        if (!ag6.a0) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.setOrdering(0);
            transitionSet.addTransition(new Fade());
            transitionSet.addTransition(new a6((byte) 0));
            this.A0 = false;
            transitionSet.setDuration(220L);
            transitionSet.setInterpolator((TimeInterpolator) j63.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
    }

    public final void o(boolean z) {
        boolean z2;
        float f;
        t92 t92Var = this.T0;
        if (t92Var == null) {
            return;
        }
        p92 p92Var = t92Var.e;
        if (p92Var != null && p92Var.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int min = Math.min(getMeasuredWidth() - pl.M(116.0f), this.T0.getVisualWidth());
        ta4 ta4Var = this.n1;
        if (z) {
            if (ta4Var.h) {
                f = ta4Var.g;
            } else {
                f = ta4Var.f;
            }
            float f2 = min;
            if (f != f2) {
                ta4Var.a(f2);
            }
        } else {
            ta4Var.c(min);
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
                if (mo2.h(i) < 0.699999988079071d) {
                    pl.m3((Activity) getContext(), false);
                } else {
                    pl.m3((Activity) getContext(), true);
                }
            } else {
                rt7.e().k(rt7.w4, new Object[0]);
            }
        }
        cm cmVar = this.e0;
        if (xq8.A(cmVar)) {
            cmVar.l(this.n[0]);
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
                if (mo2.h(i) < 0.699999988079071d) {
                    pl.m3((Activity) getContext(), false);
                } else {
                    pl.m3((Activity) getContext(), true);
                }
            } else {
                rt7.e().k(rt7.w4, new Object[0]);
            }
        }
        cm cmVar = this.e0;
        if (xq8.A(cmVar)) {
            cmVar.l(null);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable z0;
        if (this.S && !this.j0 && !ag6.a0 && motionEvent.getAction() == 0 && (z0 = lvb.z0()) != null && z0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.W = true;
            cva cvaVar = this.T;
            gta[] gtaVarArr = this.n;
            if (cvaVar == null) {
                this.U = null;
                this.T = new cva(0);
                gtaVarArr[0].invalidate();
                invalidate();
            } else {
                this.T = null;
                ?? obj = new Object();
                obj.c = new ArrayList();
                obj.d = new ArrayList();
                Paint paint = new Paint(1);
                obj.b = paint;
                paint.setStrokeWidth(pl.M(1.5f));
                paint.setColor(lvb.w0(null, lvb.A8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) obj.d).add(new sm4(obj));
                }
                this.U = obj;
                gtaVarArr[0].invalidate();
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
            if (!(drawable instanceof ee0) && !(drawable instanceof q67)) {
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
        r6 r6Var = this.F;
        boolean z = false;
        if (r6Var != null) {
            i = (r6Var.getItemsWidth() - pl.M(1.0f)) - pl.M(1.0f);
        } else {
            i = 0;
        }
        int max = Math.max(0, i);
        u5 u5Var = this.G;
        if (u5Var != null) {
            i2 = (u5Var.getItemsWidth() - pl.M(1.0f)) - pl.M(1.0f);
        } else {
            i2 = 0;
        }
        int max2 = Math.max(0, i2);
        Typeface typeface = pl.a;
        if (this.K) {
            max = max2;
        }
        if (max > 0) {
            z = true;
        }
        this.q1.a(z, this.v1);
        ta4 ta4Var = this.p1;
        if (ta4Var.h) {
            f = ta4Var.g;
        } else {
            f = ta4Var.f;
        }
        float f2 = max;
        if (f != f2) {
            if (this.v1) {
                ta4Var.a(f2);
            } else {
                ta4Var.c(f2);
            }
        }
    }

    public void r(boolean z) {
        r6 r6Var;
        if (this.o0 && (r6Var = this.F) != null) {
            r6Var.i(z);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public final r6 s() {
        return t(null);
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.v0 = d6Var;
    }

    public void setActionModeColor(int i) {
        u5 u5Var = this.G;
        if (u5Var != null) {
            iwb iwbVar = jwb.a;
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
            jwb.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(g5a g5aVar) {
        float f;
        int i = lvb.a7;
        int i2 = lvb.s8;
        this.D1 = i;
        this.E1 = i2;
        this.C1 = pl.Q1();
        m();
        lg2 lg2Var = new lg2(this, g5aVar, (byte) 18);
        g5aVar.M.add(lg2Var);
        if (this.B1) {
            lg2Var.run();
            return;
        }
        this.B1 = true;
        boolean canScrollVertically = g5aVar.canScrollVertically(-1);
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
            v();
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
        if (drawable instanceof ee0) {
            ee0 ee0Var = (ee0) drawable;
            if (C()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ee0Var.c(false, f);
            ee0Var.b(this.t0);
            ee0Var.a(this.s0);
        } else if (drawable instanceof q67) {
            q67 q67Var = (q67) drawable;
            q67Var.k = this.y;
            q67Var.j = this.s0;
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
            v();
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
            if (drawable instanceof q67) {
                ((q67) drawable).k = i;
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
        gta[] gtaVarArr = this.n;
        int length = gtaVarArr.length;
        int i2 = 0;
        while (true) {
            i = 19;
            if (i2 >= length) {
                break;
            }
            gta gtaVar = gtaVarArr[i2];
            if (gtaVar != null) {
                if (z) {
                    i = 17;
                }
                gtaVar.setGravity(i);
            }
            i2++;
        }
        gta gtaVar2 = this.r;
        if (gtaVar2 != null) {
            if (z) {
                i = 17;
            }
            gtaVar2.setGravity(i);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(t92 t92Var) {
        this.T0 = t92Var;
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

    public void setDrawBlurBackground(bua buaVar) {
        this.M0 = true;
        this.L0 = buaVar;
        buaVar.R.add(this);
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
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.setEnabled(z);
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
        hm0 hm0Var = this.a;
        if (hm0Var != null && hm0Var.c != i) {
            hm0Var.setAlpha(i);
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
        i35 i35Var = this.Y0;
        if (i35Var != null) {
            i35Var.k(f);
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
        gta[] gtaVarArr = this.n;
        gta gtaVar = gtaVarArr[0];
        if (gtaVar != null) {
            gtaVar.setRightDrawableOnClick(onClickListener);
        }
        gta gtaVar2 = gtaVarArr[1];
        if (gtaVar2 != null) {
            gtaVar2.setRightDrawableOnClick(this.f0);
        }
    }

    public void setSearchAvatarImageView(bf0 bf0Var) {
        bf0 bf0Var2 = this.f;
        if (bf0Var2 != bf0Var) {
            if (bf0Var2 != null) {
                removeView(bf0Var2);
            }
            this.f = bf0Var;
            if (bf0Var != null) {
                addView(bf0Var);
            }
        }
    }

    public void setSearchCursorColor(int i) {
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.setSearchCursorColor(i);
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

    public void setSearchFilter(vk4 vk4Var) {
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.setFilter(vk4Var);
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
            x();
        }
        if (this.r != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            gta gtaVar = this.r;
            if (!isEmpty && !this.o0) {
                i = 0;
            } else {
                i = 8;
            }
            gtaVar.setVisibility(i);
            this.r.setAlpha(1.0f);
            if (!isEmpty) {
                this.r.l(charSequence, false);
            }
            this.B0 = charSequence;
        }
    }

    public void setSubtitleColor(int i) {
        if (this.r == null) {
            x();
        }
        jwb.q(this.r);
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
        gta[] gtaVarArr = this.n;
        if (gtaVarArr[0] == null) {
            y(0);
        }
        this.w0 = i;
        jwb.q(gtaVarArr[0]);
        gtaVarArr[0].setTextColor(i);
        gtaVarArr[0].setEmojiColor(i);
        gta gtaVar = gtaVarArr[1];
        if (gtaVar != null) {
            jwb.q(gtaVar);
            gtaVarArr[1].setTextColor(i);
            gtaVarArr[1].setEmojiColor(i);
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

    public final r6 t(String str) {
        float f;
        int i;
        boolean f2 = f(str);
        u5 u5Var = this.G;
        if (f2) {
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
            f = -pl.M(10.0f);
        } else {
            f = 0.0f;
        }
        u5Var2.setTranslationX(f);
        this.G.setGlassMode(this.Q0);
        u5 u5Var3 = this.G;
        u5Var3.c = true;
        u5Var3.setClickable(true);
        if (!this.Q0) {
            jwb.h(lvb.w8, this.K0, this.G);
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

    public final void u() {
        if (this.s != null) {
            return;
        }
        gta gtaVar = new gta(getContext());
        this.s = gtaVar;
        gtaVar.setGravity(3);
        this.s.setVisibility(8);
        jwb.W(this.s, lvb.B8, this.K0);
        addView(this.s, 0, j0f.e(-2, -2, 51));
    }

    @Override
    public final void updateColors() {
        m();
        hm0 hm0Var = this.a;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        hm0 hm0Var2 = this.c;
        if (hm0Var2 != null) {
            hm0Var2.updateColors();
        }
        hm0 hm0Var3 = this.b;
        if (hm0Var3 != null) {
            hm0Var3.updateColors();
        }
        c6 c6Var = this.A1;
        if (c6Var != null) {
            c6Var.b();
        }
    }

    public final void v() {
        if (this.e != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setBackgroundDrawable(lvb.f0(this.q0, 1, -1));
        this.e.setPadding(pl.M(1.0f), 0, 0, 0);
        addView(this.e, j0f.e(54, 54, 51));
        this.e.setOnClickListener(new s5(this, (byte) 1));
        this.e.setContentDescription(ag6.M0(2131754874, null));
    }

    public final r6 w() {
        r6 r6Var = this.F;
        if (r6Var != null) {
            return r6Var;
        }
        r6 r6Var2 = new r6(getContext(), this);
        this.F = r6Var2;
        addView(r6Var2, 0, j0f.e(-2, -1, 5));
        return this.F;
    }

    public final void x() {
        if (this.r != null) {
            return;
        }
        gta gtaVar = new gta(getContext());
        this.r = gtaVar;
        gtaVar.setGravity(3);
        this.r.setVisibility(8);
        jwb.W(this.r, lvb.B8, this.K0);
        addView(this.r, 0, j0f.e(-2, -2, 51));
    }

    public final void y(int i) {
        int i2;
        View[] viewArr = this.n;
        if (viewArr[i] != null) {
            return;
        }
        gta gtaVar = new gta(getContext());
        viewArr[i] = gtaVar;
        if (this.I0) {
            i2 = 17;
        } else {
            i2 = 19;
        }
        gtaVar.setGravity(i2);
        int i3 = this.w0;
        if (i3 != 0) {
            viewArr[i].setTextColor(i3);
        } else {
            jwb.W(viewArr[i], lvb.A8, this.K0);
        }
        gta gtaVar2 = viewArr[i];
        gtaVar2.setEmojiColor(gtaVar2.getTextColor());
        viewArr[i].setTypeface(pl.o());
        viewArr[i].setDrawablePadding(pl.M(4.0f));
        viewArr[i].setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        viewArr[i].setRightDrawableTopPadding(-pl.M(1.0f));
        if (this.H0) {
            this.G0.addView(viewArr[i], 0, j0f.e(-2, -2, 51));
        } else {
            addView(viewArr[i], 0, j0f.e(-2, -2, 51));
        }
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void J(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        I(recyclerView, lvb.a7, lvb.s8);
    }
}
