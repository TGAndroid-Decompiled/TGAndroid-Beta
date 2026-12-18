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
public class a extends FrameLayout implements df4, c6c, me7 {
    public boolean A0;
    public boolean A1;
    public boolean B0;
    private Path B1;
    public boolean C0;
    public int C1;
    public boolean D0;
    public c6 D1;
    public CharSequence E0;
    public boolean E1;
    public boolean F0;
    public boolean F1;
    public boolean G0;
    public int G1;
    public boolean H;
    public boolean H0;
    public int H1;
    public s6 I;
    public boolean I0;
    public boolean I1;
    public u5 J;
    public b6 J0;
    public float J1;
    public String K;
    public boolean K0;
    public ValueAnimator K1;
    public boolean L;
    public boolean L0;
    public boolean M;
    public View.OnTouchListener M0;
    public boolean N;
    public final f6c N0;
    public boolean O;
    public e6 O0;
    public boolean P;
    public boolean P0;
    public boolean Q;
    public final Paint Q0;
    public boolean R;
    public final Rect R0;
    public int S;
    public final pp4 S0;
    public AnimatorSet T;
    public boolean T0;
    public View[] U;
    public boolean U0;
    public boolean V;
    public boolean V0;
    public l5b W;
    public db2 W0;
    public boolean X0;
    public jn0 Y0;
    public nn0 Z0;
    public hn0 a;
    public hr4 a0;
    public jn0 a1;
    public hn0 b;
    public Paint.FontMetricsInt b0;
    public z95 b1;
    public hn0 c;
    public boolean c0;
    public int c1;
    public final vv5 d;
    public Rect d0;
    public i3b d1;
    public ImageView e;
    public int e0;
    public t7 e1;
    public xf0 f;
    public boolean f0;
    public final RectF f1;
    public CharSequence g0;
    public boolean g1;
    public Drawable h;
    public pm h0;
    public Runnable h1;
    public View.OnClickListener i0;
    public w0a i1;
    public String j0;
    public AnimatorSet j1;
    public final Object[] k0;
    public int k1;
    public Runnable l0;
    public int l1;
    public boolean m0;
    public boolean m1;
    public final t3b[] n;
    public Runnable n0;
    public int n1;
    public boolean o0;
    public boolean o1;
    public int p0;
    public float p1;
    public boolean q0;
    public final ef4 q1;
    public t3b r;
    public boolean r0;
    public final fo0 r1;
    public t3b s;
    public float s0;
    public final ef4 s1;
    public int t0;
    public final fo0 t1;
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
    public d6 y0;
    public boolean y1;
    public int z0;
    public boolean z1;

    public a(Context context, f6c f6cVar) {
        super(context);
        this.d = vv5.a;
        this.n = new t3b[2];
        this.M = true;
        this.O = true;
        this.Q = true;
        this.k0 = new Object[3];
        this.o0 = true;
        this.p0 = 255;
        this.z0 = 0;
        this.Q0 = new Paint();
        this.R0 = new Rect();
        this.S0 = new pp4(this);
        this.f1 = new RectF();
        this.n1 = -1;
        i83 i83Var = i83.h;
        this.q1 = new ef4(0, this, i83Var, 380L);
        this.r1 = new fo0(0, this, i83Var, 380L, false);
        this.s1 = new ef4(0, this, i83Var, 320L);
        this.t1 = new fo0(0, this, i83Var, 320L, false);
        this.A1 = true;
        this.C1 = 255;
        this.I1 = true;
        this.J1 = 1.0f;
        this.N0 = f6cVar;
        setOnClickListener(new s5(this, (byte) 0));
    }

    public static int getCurrentActionBarHeight() {
        if (cm.R1()) {
            return cm.M(58.0f);
        }
        Point point = cm.q;
        if (point.x > point.y) {
            return cm.M(48.0f);
        }
        return cm.M(56.0f);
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

    public void A() {
        u5 u5Var = this.J;
        if (u5Var != null && this.N) {
            int childCount = u5Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = u5Var.getChildAt(i);
                if (childAt instanceof t7) {
                    ((t7) childAt).p();
                }
            }
            this.N = false;
            q();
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
            t3b[] t3bVarArr = this.n;
            if (!z) {
                t3b t3bVar = t3bVarArr[0];
                if (t3bVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(t3bVar, property, 1.0f));
                }
                if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                    arrayList.add(ObjectAnimator.ofFloat(this.r, property, 1.0f));
                }
            }
            s6 s6Var = this.I;
            if (s6Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(s6Var, property, 1.0f));
            }
            int i3 = this.y;
            if (i3 != 0 && !this.T0) {
                if (lq2.h(i3) < 0.699999988079071d) {
                    cm.n3((Activity) getContext(), false);
                } else {
                    cm.n3((Activity) getContext(), true);
                }
            } else {
                v18.e().k(v18.w4, new Object[0]);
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
                ofFloat.addUpdateListener(new r5(this, (byte) 0));
                this.T.playTogether(ofFloat);
            }
            this.T.setDuration(200L);
            this.T.addListener(new w5(this, (byte) 0));
            this.T.start();
            if (!this.r0) {
                t3b t3bVar2 = t3bVarArr[0];
                if (t3bVar2 != null) {
                    t3bVar2.setVisibility(0);
                }
                if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                    this.r.setVisibility(0);
                }
            }
            s6 s6Var2 = this.I;
            if (s6Var2 != null) {
                s6Var2.setVisibility(0);
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof af0) {
                    ((af0) drawable).c(true, 0.0f);
                }
                this.e.setBackgroundDrawable(j6c.c0(this.t0, 1, -1));
            }
        }
    }

    public final boolean B() {
        if (this.J != null && this.N) {
            return true;
        }
        return false;
    }

    public final boolean C(String str) {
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

    public boolean D() {
        return false;
    }

    public void E(boolean z) {
        float f;
        Property property;
        float f2;
        float f3;
        float f4;
        int i;
        this.r0 = z;
        q();
        AnimatorSet animatorSet = this.j1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.j1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        boolean D = D();
        if (!D) {
            t3b t3bVar = this.n[0];
            if (t3bVar != null) {
                arrayList.add(t3bVar);
            }
            if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                arrayList.add(this.r);
                t3b t3bVar2 = this.r;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                t3bVar2.setVisibility(i);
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
        ofFloat.addUpdateListener(new r5(this, (byte) 2));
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
        xf0 xf0Var = this.f;
        if (xf0Var != null) {
            xf0Var.setVisibility(0);
            AnimatorSet animatorSet5 = this.j1;
            xf0 xf0Var2 = this.f;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animatorSet5.playTogether(ObjectAnimator.ofFloat(xf0Var2, property, f2));
        }
        this.D0 = true;
        requestLayout();
        this.j1.addListener(new x5(this, arrayList, z, D));
        this.j1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof fe7) {
                fe7 fe7Var = (fe7) drawable;
                fe7Var.h = true;
                if (z) {
                    f6 = 1.0f;
                }
                fe7Var.a(true, f6);
            }
        }
    }

    public final void F() {
        s6 s6Var = this.I;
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

    public void G(String str) {
        s6 s6Var = this.I;
        if (s6Var != null) {
            boolean z = this.r0;
            boolean z2 = !z;
            int childCount = s6Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = s6Var.getChildAt(i);
                if (childAt instanceof t7) {
                    t7 t7Var = (t7) childAt;
                    if (t7Var.v()) {
                        if (!z) {
                            s6Var.b.E(t7Var.T(z2));
                        }
                        t7Var.P("", false);
                        t7Var.getSearchField().setSelection(0);
                        return;
                    }
                }
            }
        }
    }

    public final void H(RecyclerView recyclerView, int i, int i2) {
        float f;
        this.G1 = i;
        this.H1 = i2;
        this.F1 = cm.R1();
        fi2 fi2Var = new fi2(this, recyclerView, (byte) 19);
        recyclerView.l(new x(fi2Var, (byte) 1));
        if (this.E1) {
            fi2Var.run();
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
        m();
    }

    public final void I(int i, boolean z) {
        ImageView imageView;
        if (z) {
            this.u0 = i;
            if (this.N && (imageView = this.e) != null) {
                imageView.setBackgroundDrawable(j6c.c0(i, 1, -1));
            }
            u5 u5Var = this.J;
            if (u5Var != null) {
                u5Var.r();
                return;
            }
            return;
        }
        this.t0 = i;
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setBackgroundDrawable(j6c.c0(i, 1, -1));
        }
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.r();
        }
    }

    public void J(int i, boolean z) {
        if (z) {
            this.w0 = i;
            u5 u5Var = this.J;
            if (u5Var != null) {
                u5Var.s();
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof af0) {
                    ((af0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.v0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof af0) {
                    ((af0) drawable2).a(i);
                } else if (drawable2 instanceof fe7) {
                    ((fe7) drawable2).j = i;
                } else if ((drawable2 instanceof BitmapDrawable) || (drawable2 instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
            s6 s6Var = this.I;
            if (s6Var != null) {
                s6Var.s();
            }
        }
        ImageView imageView3 = this.e;
        if (imageView3 != null && this.g1) {
            imageView3.setColorFilter(new PorterDuffColorFilter(this.v0, PorterDuff.Mode.SRC_IN));
        }
    }

    public final void K(int i, boolean z) {
        int i2 = 0;
        if (z) {
            u5 u5Var = this.J;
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
        s6 s6Var = this.I;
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

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        invalidate();
    }

    public final void M(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (z2) {
            u5 u5Var = this.J;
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
        s6 s6Var = this.I;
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

    public final void N(int i, boolean z) {
        if (z) {
            u5 u5Var = this.J;
            if (u5Var != null) {
                u5Var.setPopupItemsSelectorColor(i);
                return;
            }
            return;
        }
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.setPopupItemsSelectorColor(i);
        }
    }

    public final void O(int i, boolean z) {
        s6 s6Var = this.I;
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

    public final void P(CharSequence charSequence, pm pmVar) {
        int i;
        t3b[] t3bVarArr = this.n;
        if (charSequence != null && t3bVarArr[0] == null) {
            y(0);
        }
        t3b t3bVar = t3bVarArr[0];
        if (t3bVar != null) {
            if (charSequence != null && !this.r0) {
                i = 0;
            } else {
                i = 4;
            }
            t3bVar.setVisibility(i);
            t3b t3bVar2 = t3bVarArr[0];
            this.g0 = charSequence;
            t3bVar2.k(charSequence);
            if (this.G0) {
                pm pmVar2 = this.h0;
                if (wz8.B(pmVar2)) {
                    pmVar2.l(null);
                }
            }
            t3b t3bVar3 = t3bVarArr[0];
            this.h0 = pmVar;
            t3bVar3.i(pmVar);
            if (this.G0) {
                pm pmVar3 = this.h0;
                if (wz8.B(pmVar3)) {
                    pmVar3.l(t3bVarArr[0]);
                }
            }
            t3bVarArr[0].setRightDrawableOnClick(this.i0);
        }
        this.C0 = false;
    }

    public final void Q(CharSequence charSequence, boolean z, long j, i83 i83Var) {
        boolean z2;
        float f;
        t3b[] t3bVarArr = this.n;
        if (t3bVarArr[0] != null && charSequence != null) {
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
                wz8.t(animate, f, 220L);
            }
            t3b t3bVar = t3bVarArr[1];
            if (t3bVar != null) {
                if (t3bVar.getParent() != null) {
                    ((ViewGroup) t3bVarArr[1].getParent()).removeView(t3bVarArr[1]);
                }
                t3bVarArr[1] = null;
            }
            t3bVarArr[1] = t3bVarArr[0];
            t3bVarArr[0] = null;
            setTitle(charSequence);
            this.C0 = z;
            t3bVarArr[0].setAlpha(0.0f);
            if (!z2) {
                t3b t3bVar2 = t3bVarArr[0];
                int M = cm.M(20.0f);
                if (!z) {
                    M = -M;
                }
                t3bVar2.setTranslationY(M);
            }
            ViewPropertyAnimator duration = t3bVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
            if (i83Var != null) {
                duration.setInterpolator(i83Var);
            }
            duration.start();
            this.B0 = true;
            ViewPropertyAnimator alpha = t3bVarArr[1].animate().alpha(0.0f);
            if (!z2) {
                int M2 = cm.M(20.0f);
                if (z) {
                    M2 = -M2;
                }
                alpha.translationY(M2);
            }
            if (i83Var != null) {
                alpha.setInterpolator(i83Var);
            }
            alpha.setDuration(j).setListener(new y5(this, z2, z, (byte) 0)).start();
            requestLayout();
            return;
        }
        setTitle(charSequence);
    }

    public final void R(String str, int i, Runnable runnable) {
        String str2;
        boolean z;
        SpannableString spannableString;
        boolean z2;
        t3b t3bVar;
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
                pm pmVar = null;
                if (this.D1 != null) {
                    if (i == 2131751764) {
                        spannableStringBuilder = cm.H2(on6.M0(2131743633, null), true, cm.M(2.6666667f), cm.M(2.0f));
                    } else {
                        spannableStringBuilder = null;
                    }
                    this.D1.a(spannableStringBuilder, true);
                }
                if (str != null) {
                    str2 = on6.M0(i, str);
                } else {
                    CharSequence charSequence = this.g0;
                    pmVar = this.h0;
                    str2 = charSequence;
                }
                pp4 pp4Var = this.S0;
                if (str != null && (indexOf = TextUtils.indexOf(str2, "...")) >= 0) {
                    SpannableString valueOf = SpannableString.valueOf(str2);
                    pp4Var.K(valueOf, indexOf);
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
                t3b[] t3bVarArr = this.n;
                if ((spannableString == null || t3bVarArr[0] != null) && getMeasuredWidth() != 0 && ((t3bVar = t3bVarArr[0]) == null || t3bVar.getVisibility() == 0)) {
                    t3b t3bVar2 = t3bVarArr[0];
                    if (t3bVar2 != null) {
                        t3bVar2.animate().cancel();
                        t3b t3bVar3 = t3bVarArr[1];
                        if (t3bVar3 != null) {
                            t3bVar3.animate().cancel();
                        }
                        if (t3bVarArr[1] == null) {
                            y(1);
                        }
                        t3bVarArr[1].k(spannableString);
                        t3bVarArr[1].setDrawablePadding(cm.M(4.0f));
                        t3bVarArr[1].i(pmVar);
                        t3bVarArr[1].setRightDrawableOnClick(this.i0);
                        if (wz8.B(pmVar)) {
                            pmVar.l(t3bVarArr[1]);
                        }
                        if (z) {
                            pp4Var.c(t3bVarArr[1]);
                        }
                        this.m1 = true;
                        float alpha = t3bVarArr[0].getAlpha();
                        t3b t3bVar4 = t3bVarArr[1];
                        t3bVarArr[1] = t3bVarArr[0];
                        t3bVarArr[0] = t3bVar4;
                        t3bVar4.setAlpha(0.0f);
                        t3bVarArr[0].setTranslationY(-cm.M(20.0f));
                        t3bVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                        ViewPropertyAnimator alpha2 = t3bVarArr[1].animate().alpha(0.0f);
                        if (this.r == null) {
                            alpha2.translationY(cm.M(20.0f));
                        } else {
                            alpha2.scaleY(0.7f).scaleX(0.7f);
                        }
                        requestLayout();
                        this.D0 = true;
                        alpha2.setDuration(220L).setListener(new w5(this, (byte) 1)).start();
                    }
                } else {
                    y(0);
                    if (this.V) {
                        t3bVarArr[0].invalidate();
                        invalidate();
                    }
                    t3bVarArr[0].k(spannableString);
                    t3bVarArr[0].setDrawablePadding(cm.M(4.0f));
                    t3bVarArr[0].i(pmVar);
                    t3bVarArr[0].setRightDrawableOnClick(this.i0);
                    if (wz8.B(pmVar)) {
                        pmVar.l(t3bVarArr[0]);
                    }
                    if (z) {
                        pp4Var.c(t3bVarArr[0]);
                    } else {
                        pp4Var.C(t3bVarArr[0]);
                    }
                }
                if (runnable == null) {
                    runnable = this.l0;
                }
                this.n0 = runnable;
            }
        }
    }

    public final void S(jn0 jn0Var, nn0 nn0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.T0 = true;
        this.V0 = z;
        this.Y0 = jn0Var;
        this.Z0 = nn0Var;
        hn0 c = jn0Var.c(this, null, false);
        c.q(nn0Var);
        c.r(cm.M(6.0f));
        this.a = c;
        if (z) {
            c.t(cm.M(18.33f), cm.M(23.0f), cm.M(23.0f), cm.M(18.33f));
        } else {
            c.s(cm.M(23.0f));
        }
        hn0 c2 = jn0Var.c(this, null, false);
        c2.q(nn0Var);
        wz8.s(c2, cm.M(23.0f), 6.0f);
        this.b = c2;
        hn0 c3 = jn0Var.c(this, null, false);
        c3.q(nn0Var);
        wz8.s(c3, cm.M(23.0f), 6.0f);
        this.c = c3;
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.setTranslationX(-cm.M(10.0f));
            this.I.setGlassMode(true);
        }
        u5 u5Var = this.J;
        if (u5Var != null) {
            u5Var.setTranslationX(-cm.M(10.0f));
            this.J.setGlassMode(true);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setTranslationX(cm.M(2.0f));
        }
    }

    public boolean T(View view) {
        if (this.P) {
            t3b[] t3bVarArr = this.n;
            if (view == t3bVarArr[0] || view == t3bVarArr[1] || view == this.r || view == this.I || view == this.e || view == this.s || view == this.J0) {
                return true;
            }
        }
        return false;
    }

    public void U(View[] viewArr, boolean[] zArr) {
        if (this.J != null && !this.N) {
            this.N = true;
            q();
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
                    t3b t3bVar = this.n[0];
                    if (t3bVar != null) {
                        arrayList.add(ObjectAnimator.ofFloat(t3bVar, property, 0.0f));
                    }
                    if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                        arrayList.add(ObjectAnimator.ofFloat(this.r, property, 0.0f));
                    }
                }
                s6 s6Var = this.I;
                if (s6Var != null) {
                    arrayList.add(ObjectAnimator.ofFloat(s6Var, property, 0.0f));
                }
            }
            int i = this.x;
            if (i == 0) {
                i = this.y;
            }
            if (i != 0 && !this.T0) {
                if (lq2.h(i) < 0.699999988079071d) {
                    cm.n3((Activity) getContext(), false);
                } else {
                    cm.n3((Activity) getContext(), true);
                }
            } else {
                v18.e().k(v18.w4, new Object[0]);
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
                ofFloat.addUpdateListener(new r5(this, (byte) 1));
                this.T.playTogether(ofFloat);
            }
            this.T.setDuration(200L);
            this.T.addListener(new v5(this, zArr, (byte) 0));
            this.T.start();
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof af0) {
                    ((af0) drawable).c(true, 1.0f);
                }
                this.e.setBackgroundDrawable(j6c.c0(this.u0, 1, -1));
            }
        }
    }

    public final void V() {
        boolean z;
        if (this.G0 && this.H0) {
            z = true;
        } else {
            z = false;
        }
        if (this.I0 != z) {
            this.I0 = z;
            pp4 pp4Var = this.S0;
            if (z) {
                pp4Var.a = true;
                AnimatorSet animatorSet = (AnimatorSet) pp4Var.d;
                if (!animatorSet.isRunning()) {
                    animatorSet.start();
                    return;
                }
                return;
            }
            pp4Var.a = false;
            ((AnimatorSet) pp4Var.d).cancel();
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
    public final void b(i3b i3bVar, t7 t7Var) {
        this.d1 = i3bVar;
        this.e1 = t7Var;
        invalidate();
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        int M;
        int M2 = cm.M(6.0f);
        float f = 0.0f;
        if (t7Var.getParent() == this.I && this.c != null && !this.z1 && !this.U0 && this.p1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
            rectF.set(this.c.getBounds());
            float f2 = M2;
            rectF.inset(f2, f2);
            return true;
        }
        float M3 = cm.M(46.0f) / 2.0f;
        View view = (View) t7Var.getParent();
        if (view != null) {
            f = view.getX();
        }
        float width = (t7Var.getWidth() / 2.0f) + t7Var.getX() + f;
        float height = ((getHeight() - this.S) - ((getCurrentActionBarHeight() + M) / 2.0f)) + M3;
        rectF.set(width - M3, height - M3, width + M3, height + M3);
        return false;
    }

    public final boolean d(String str) {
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
    public void dispatchDraw(Canvas canvas) {
        int i;
        boolean z;
        int i2;
        t7 t7Var;
        int i3;
        int i4;
        float f;
        int i5;
        db2 db2Var;
        t3b[] t3bVarArr;
        t3b t3bVar;
        int M = cm.M(6.0f);
        int M2 = cm.M(46.0f);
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
        hn0 hn0Var = this.a;
        fo0 fo0Var = this.t1;
        if (hn0Var != null && !this.U0 && this.A1) {
            if (this.L0 && (t3bVar = (t3bVarArr = this.n)[0]) != null && t3bVar.getVisibility() == 0) {
                i2 = 0;
                int M3 = cm.M(48.0f) + ((int) Math.ceil(t3bVarArr[0].getTextWidth())) + i6;
                int round = Math.round(t3bVarArr[0].getTranslationX()) + ((getWidth() - M3) / 2);
                this.a.setBounds(round, height, M3 + round, i7);
                if (!this.X0) {
                    this.a.draw(canvas);
                }
            } else {
                i2 = 0;
                if (!this.w1 && !this.x1) {
                    i4 = (int) (M * fo0Var.e);
                } else if (i > 0) {
                    i4 = M;
                } else {
                    i4 = 0;
                }
                int i8 = i4 + i;
                int i9 = M + M2;
                int max = Math.max(i8, i9);
                db2 db2Var2 = this.W0;
                fo0 fo0Var2 = this.r1;
                float f2 = 0.0f;
                if (db2Var2 == null) {
                    f = 0.0f;
                } else {
                    f = 1.0f - fo0Var2.e;
                }
                int X1 = cm.X1(f, i8, max);
                if (z) {
                    i5 = i9;
                } else {
                    i5 = 0;
                }
                if (this.W0 != null) {
                    f2 = 1.0f - fo0Var2.e;
                }
                int X12 = cm.X1(f2, i5, i9);
                int width = getWidth() - X1;
                int i10 = width - X12;
                if (this.W0 != null) {
                    int X13 = cm.X1(Math.max(this.p1, actionModeFactor), Math.min(i10, ((int) this.q1.f) + i6), i10);
                    X12 = ((width + X12) - X13) / 2;
                    width = X12 + X13;
                    float M4 = cm.M(3.0f) + ((X12 - ((ViewGroup.MarginLayoutParams) this.W0.getLayoutParams()).leftMargin) - this.W0.getLeftPadding()) + M;
                    this.W0.setTranslationX(M4);
                    this.W0.setPivotX((db2Var.getMeasuredWidth() / 2.0f) - M4);
                }
                this.a.setBounds(X12, height, width, i7);
                if (!this.X0) {
                    this.a.draw(canvas);
                }
            }
        } else {
            i2 = 0;
        }
        hn0 hn0Var2 = this.b;
        if (hn0Var2 != null && z) {
            hn0Var2.setBounds(i2, height, M2 + i6, i7);
            this.b.draw(canvas);
        }
        if (this.c != null && i > 0 && !this.U0 && !this.z1 && ((t7Var = this.e1) == null || t7Var.getParent() != this.I || !c(this.e1, this.f1))) {
            this.c.setBounds((getWidth() - Math.max(M2, i)) - i6, height, getWidth(), i7);
            hn0 hn0Var3 = this.c;
            if (this.w1) {
                i3 = 255;
            } else {
                i3 = (int) (fo0Var.e * 255.0f);
            }
            hn0Var3.setAlpha(i3);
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
            this.O0.i(canvas, getY(), rect, paint);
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
            View z3 = z(this, f, f2, this.W0);
            if (z3 == null) {
                z3 = z(this, f, f2, null);
            }
            hn0 hn0Var = this.a;
            boolean z4 = true;
            if (hn0Var != null && hn0Var.getBounds().contains(x, y)) {
                z = true;
            } else {
                z = false;
            }
            if (z3 != null && z3 != this.W0) {
                hn0 hn0Var2 = this.b;
                if (hn0Var2 != null && hn0Var2.getBounds().contains(x, y)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z5 = z | z2;
                hn0 hn0Var3 = this.c;
                if (hn0Var3 == null || !hn0Var3.getBounds().contains(x, y)) {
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
        return this.y0;
    }

    public s6 getActionMode() {
        return this.J;
    }

    public float getActionModeFactor() {
        u5 u5Var = this.J;
        if (u5Var != null) {
            return u5Var.getAlpha();
        }
        return 0.0f;
    }

    public FrameLayout getAdditionalSubTitleOverlayContainer() {
        return this.D1;
    }

    public t3b getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public vv5 getBackButtonState() {
        return this.d;
    }

    public int getBackgroundColor() {
        return this.y;
    }

    @Override
    public int getButtonsGlassBackgroundColor() {
        nn0 nn0Var = this.Z0;
        if (nn0Var != null) {
            return nn0Var.a(nn0Var.e);
        }
        return 0;
    }

    @Override
    public zm0 getButtonsGlassColorProvider() {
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
    public zm0 getMenuGlassColorProvider() {
        return this.Z0;
    }

    @Override
    public int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public f6c getMenuResourcesProvider() {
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
    public i3b getOpenMenuOverlay() {
        return this.d1;
    }

    public xf0 getSearchAvatarImageView() {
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
        return cm.m;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r != null && (charSequence = this.E0) != null) {
            return charSequence.toString();
        }
        return null;
    }

    public int getSubtitleColorInternal() {
        t3b t3bVar = this.r;
        if (t3bVar != null) {
            return t3bVar.getTextColor();
        }
        return 0;
    }

    public t3b getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        t3b t3bVar = this.n[0];
        if (t3bVar == null) {
            return null;
        }
        return t3bVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.z0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        float f;
        t3b t3bVar = this.n[0];
        if (t3bVar == null) {
            TextPaint textPaint = new TextPaint(1);
            if (!cm.R1() && getResources().getConfiguration().orientation == 2) {
                f = 18.0f;
            } else {
                f = 20.0f;
            }
            textPaint.setTextSize(cm.M(f));
            return textPaint.getFontMetricsInt();
        }
        return t3bVar.getPaint().getFontMetricsInt();
    }

    public t3b getTitleTextView() {
        return this.n[0];
    }

    public t3b getTitleTextView2() {
        return this.n[1];
    }

    public FrameLayout getTitlesContainer() {
        return this.J0;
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
    public final hn0 k(i3b i3bVar) {
        jn0 jn0Var = this.a1;
        if (jn0Var == null) {
            jn0Var = this.Y0;
        }
        if (jn0Var == null) {
            return null;
        }
        hn0 c = jn0Var.c(i3bVar, null, false);
        c.q(this.Z0);
        wz8.s(c, cm.M(23.0f), 6.0f);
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
        if (this.E1) {
            if (this.F1) {
                f = 1.0f;
            } else {
                f = this.J1;
            }
            int i = this.H1;
            f6c f6cVar = this.N0;
            if (i == -1) {
                u0 = 0;
            } else {
                u0 = j6c.u0(i, f6cVar);
            }
            int i2 = this.G1;
            if (i2 == -1) {
                u02 = 0;
            } else {
                u02 = j6c.u0(i2, f6cVar);
            }
            if (u02 == 0) {
                u02 = lq2.o(u0, 0);
            }
            if (u0 == 0) {
                u0 = lq2.o(u02, 0);
            }
            setBackgroundColor(lq2.f(f, u0, u02));
            setShadowAlpha((int) ((1.0f - f) * 255.0f));
            if (this.P0) {
                invalidate();
            }
        }
    }

    public final void n() {
        if (!on6.a0) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.setOrdering(0);
            transitionSet.addTransition(new Fade());
            transitionSet.addTransition(new a6((byte) 0));
            this.D0 = false;
            transitionSet.setDuration(220L);
            transitionSet.setInterpolator((TimeInterpolator) i83.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
    }

    public final void o(boolean z) {
        boolean z2;
        float f;
        db2 db2Var = this.W0;
        if (db2Var == null) {
            return;
        }
        za2 za2Var = db2Var.e;
        if (za2Var != null && za2Var.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int min = Math.min(getMeasuredWidth() - cm.M(116.0f), this.W0.getVisualWidth());
        ef4 ef4Var = this.q1;
        if (z) {
            if (ef4Var.h) {
                f = ef4Var.g;
            } else {
                f = ef4Var.f;
            }
            float f2 = min;
            if (f != f2) {
                ef4Var.a(f2);
            }
        } else {
            ef4Var.c(min);
        }
        this.r1.a(z2, z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G0 = true;
        V();
        if (this.N) {
            int i = this.x;
            if (i == 0) {
                i = this.y;
            }
            if (i != 0 && !this.T0) {
                if (lq2.h(i) < 0.699999988079071d) {
                    cm.n3((Activity) getContext(), false);
                } else {
                    cm.n3((Activity) getContext(), true);
                }
            } else {
                v18.e().k(v18.w4, new Object[0]);
            }
        }
        pm pmVar = this.h0;
        if (wz8.B(pmVar)) {
            pmVar.l(this.n[0]);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G0 = false;
        V();
        if (this.N) {
            int i = this.y;
            if (i != 0 && this.x != 0 && !this.T0) {
                if (lq2.h(i) < 0.699999988079071d) {
                    cm.n3((Activity) getContext(), false);
                } else {
                    cm.n3((Activity) getContext(), true);
                }
            } else {
                v18.e().k(v18.w4, new Object[0]);
            }
        }
        pm pmVar = this.h0;
        if (wz8.B(pmVar)) {
            pmVar.l(null);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable y0;
        if (this.V && !this.m0 && !on6.a0 && motionEvent.getAction() == 0 && (y0 = j6c.y0()) != null && y0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.c0 = true;
            l5b l5bVar = this.W;
            t3b[] t3bVarArr = this.n;
            if (l5bVar == null) {
                this.a0 = null;
                this.W = new l5b(0);
                t3bVarArr[0].invalidate();
                invalidate();
            } else {
                this.W = null;
                ?? obj = new Object();
                obj.c = new ArrayList();
                obj.d = new ArrayList();
                Paint paint = new Paint(1);
                obj.b = paint;
                paint.setStrokeWidth(cm.M(1.5f));
                paint.setColor(j6c.v0(null, j6c.u8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) obj.d).add(new gr4(obj));
                }
                this.a0 = obj;
                t3bVarArr[0].invalidate();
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
        int i;
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (!(drawable instanceof af0) && !(drawable instanceof fe7)) {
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
        s6 s6Var = this.I;
        boolean z = false;
        if (s6Var != null) {
            i = (s6Var.getItemsWidth() - cm.M(1.0f)) - cm.M(1.0f);
        } else {
            i = 0;
        }
        int max = Math.max(0, i);
        u5 u5Var = this.J;
        if (u5Var != null) {
            i2 = (u5Var.getItemsWidth() - cm.M(1.0f)) - cm.M(1.0f);
        } else {
            i2 = 0;
        }
        int max2 = Math.max(0, i2);
        Typeface typeface = cm.a;
        if (this.N) {
            max = max2;
        }
        if (max > 0) {
            z = true;
        }
        this.t1.a(z, this.y1);
        ef4 ef4Var = this.s1;
        if (ef4Var.h) {
            f = ef4Var.g;
        } else {
            f = ef4Var.f;
        }
        float f2 = max;
        if (f != f2) {
            if (this.y1) {
                ef4Var.a(f2);
            } else {
                ef4Var.c(f2);
            }
        }
    }

    public void r(boolean z) {
        s6 s6Var;
        if (this.r0 && (s6Var = this.I) != null) {
            s6Var.h(z);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.L) {
            return;
        }
        super.requestLayout();
    }

    public final s6 s() {
        return t(null);
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.y0 = d6Var;
    }

    public void setActionModeColor(int i) {
        u5 u5Var = this.J;
        if (u5Var != null) {
            l7c l7cVar = m7c.a;
            u5Var.setTag(2131296711, null);
            this.J.setBackgroundColor(i);
        }
    }

    public void setActionModeOverrideColor(int i) {
        this.x = i;
    }

    public void setActionModeTopColor(int i) {
        View view = this.w;
        if (view != null) {
            m7c.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(cfa cfaVar) {
        float f;
        int i = j6c.U6;
        int i2 = j6c.m8;
        this.G1 = i;
        this.H1 = i2;
        this.F1 = cm.R1();
        m();
        fi2 fi2Var = new fi2(this, cfaVar, (byte) 18);
        cfaVar.P.add(fi2Var);
        if (this.E1) {
            fi2Var.run();
            return;
        }
        this.E1 = true;
        boolean canScrollVertically = cfaVar.canScrollVertically(-1);
        this.I1 = !canScrollVertically;
        if (!canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.J1 = f;
        m();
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
        if (drawable instanceof af0) {
            af0 af0Var = (af0) drawable;
            if (B()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            af0Var.c(false, f);
            af0Var.b(this.w0);
            af0Var.a(this.v0);
        } else if (drawable instanceof fe7) {
            fe7 fe7Var = (fe7) drawable;
            fe7Var.k = this.y;
            fe7Var.j = this.v0;
        } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
            this.e.setColorFilter(new PorterDuffColorFilter(this.v0, PorterDuff.Mode.SRC_IN));
        }
        if (this.g1) {
            this.e.setColorFilter(new PorterDuffColorFilter(this.v0, PorterDuff.Mode.SRC_IN));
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
        this.e.setColorFilter(new PorterDuffColorFilter(this.v0, PorterDuff.Mode.SRC_IN));
        p();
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
            if (drawable instanceof fe7) {
                ((fe7) drawable).k = i;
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
        t3b[] t3bVarArr = this.n;
        int length = t3bVarArr.length;
        int i2 = 0;
        while (true) {
            i = 19;
            if (i2 >= length) {
                break;
            }
            t3b t3bVar = t3bVarArr[i2];
            if (t3bVar != null) {
                if (z) {
                    i = 17;
                }
                t3bVar.setGravity(i);
            }
            i2++;
        }
        t3b t3bVar2 = this.r;
        if (t3bVar2 != null) {
            if (z) {
                i = 17;
            }
            t3bVar2.setGravity(i);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(db2 db2Var) {
        this.W0 = db2Var;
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

    public void setDrawBlurBackground(e6 e6Var) {
        this.P0 = true;
        this.O0 = e6Var;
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
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.setEnabled(z);
        }
        u5 u5Var = this.J;
        if (u5Var != null) {
            u5Var.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        this.S = i;
        u5 u5Var = this.J;
        if (u5Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u5Var.getLayoutParams();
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
        hn0 hn0Var = this.a;
        if (hn0Var != null && hn0Var.c != i) {
            hn0Var.setAlpha(i);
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
        z95 z95Var = this.b1;
        if (z95Var != null) {
            z95Var.j(f);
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
        u5 u5Var = this.J;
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
        this.h1 = runnable;
    }

    public void setOverlayTitleAnimation(boolean z) {
        this.A0 = z;
    }

    public void setRightDrawableOnClick(View.OnClickListener onClickListener) {
        this.i0 = onClickListener;
        t3b[] t3bVarArr = this.n;
        t3b t3bVar = t3bVarArr[0];
        if (t3bVar != null) {
            t3bVar.setRightDrawableOnClick(onClickListener);
        }
        t3b t3bVar2 = t3bVarArr[1];
        if (t3bVar2 != null) {
            t3bVar2.setRightDrawableOnClick(this.i0);
        }
    }

    public void setSearchAvatarImageView(xf0 xf0Var) {
        xf0 xf0Var2 = this.f;
        if (xf0Var2 != xf0Var) {
            if (xf0Var2 != null) {
                removeView(xf0Var2);
            }
            this.f = xf0Var;
            if (xf0Var != null) {
                addView(xf0Var);
            }
        }
    }

    public void setSearchCursorColor(int i) {
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.setSearchCursorColor(i);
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

    public void setSearchFilter(hp4 hp4Var) {
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.setFilter(hp4Var);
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
            u5 u5Var = this.J;
            if (u5Var != null) {
                if (this.M) {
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
            t3b t3bVar = this.r;
            if (!isEmpty && !this.r0) {
                i = 0;
            } else {
                i = 8;
            }
            t3bVar.setVisibility(i);
            this.r.setAlpha(1.0f);
            if (!isEmpty) {
                this.r.l(charSequence, false);
            }
            this.E0 = charSequence;
        }
    }

    public void setSubtitleColor(int i) {
        if (this.r == null) {
            x();
        }
        m7c.q(this.r);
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
        P(charSequence, null);
    }

    public void setTitleActionRunnable(Runnable runnable) {
        this.n0 = runnable;
        this.l0 = runnable;
    }

    public void setTitleColor(int i) {
        t3b[] t3bVarArr = this.n;
        if (t3bVarArr[0] == null) {
            y(0);
        }
        this.z0 = i;
        m7c.q(t3bVarArr[0]);
        t3bVarArr[0].setTextColor(i);
        t3bVarArr[0].setEmojiColor(i);
        t3b t3bVar = t3bVarArr[1];
        if (t3bVar != null) {
            m7c.q(t3bVar);
            t3bVarArr[1].setTextColor(i);
            t3bVarArr[1].setEmojiColor(i);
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

    public final s6 t(String str) {
        float f;
        int i;
        boolean d = d(str);
        u5 u5Var = this.J;
        if (d) {
            return u5Var;
        }
        if (u5Var != null) {
            removeView(u5Var);
            this.J = null;
        }
        this.K = str;
        u5 u5Var2 = new u5(this, getContext(), this);
        this.J = u5Var2;
        if (this.T0) {
            f = -cm.M(10.0f);
        } else {
            f = 0.0f;
        }
        u5Var2.setTranslationX(f);
        this.J.setGlassMode(this.T0);
        u5 u5Var3 = this.J;
        u5Var3.c = true;
        u5Var3.setClickable(true);
        if (!this.T0) {
            m7c.h(j6c.q8, this.N0, this.J);
        }
        addView(this.J, indexOfChild(this.e));
        u5 u5Var4 = this.J;
        if (this.M) {
            i = getStatusBarInset();
        } else {
            i = 0;
        }
        u5Var4.setPadding(0, i, 0, 0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.J.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.bottomMargin = this.S;
        layoutParams.gravity = 5;
        this.J.setLayoutParams(layoutParams);
        this.J.setVisibility(4);
        return this.J;
    }

    public final void u() {
        if (this.s != null) {
            return;
        }
        t3b t3bVar = new t3b(getContext());
        this.s = t3bVar;
        t3bVar.setGravity(3);
        this.s.setVisibility(8);
        m7c.W(this.s, j6c.v8, this.N0);
        addView(this.s, 0, zdf.e(-2, -2, 51));
    }

    @Override
    public final void updateColors() {
        m();
        hn0 hn0Var = this.a;
        if (hn0Var != null) {
            hn0Var.updateColors();
        }
        hn0 hn0Var2 = this.c;
        if (hn0Var2 != null) {
            hn0Var2.updateColors();
        }
        hn0 hn0Var3 = this.b;
        if (hn0Var3 != null) {
            hn0Var3.updateColors();
        }
        c6 c6Var = this.D1;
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
        this.e.setBackgroundDrawable(j6c.c0(this.t0, 1, -1));
        this.e.setPadding(cm.M(1.0f), 0, 0, 0);
        addView(this.e, zdf.e(54, 54, 51));
        this.e.setOnClickListener(new s5(this, (byte) 1));
        this.e.setContentDescription(on6.M0(2131754874, null));
    }

    public final s6 w() {
        s6 s6Var = this.I;
        if (s6Var != null) {
            return s6Var;
        }
        s6 s6Var2 = new s6(getContext(), this);
        this.I = s6Var2;
        addView(s6Var2, 0, zdf.e(-2, -1, 5));
        return this.I;
    }

    public final void x() {
        if (this.r != null) {
            return;
        }
        t3b t3bVar = new t3b(getContext());
        this.r = t3bVar;
        t3bVar.setGravity(3);
        this.r.setVisibility(8);
        m7c.W(this.r, j6c.v8, this.N0);
        addView(this.r, 0, zdf.e(-2, -2, 51));
    }

    public final void y(int i) {
        int i2;
        View[] viewArr = this.n;
        if (viewArr[i] != null) {
            return;
        }
        t3b t3bVar = new t3b(getContext());
        viewArr[i] = t3bVar;
        if (this.L0) {
            i2 = 17;
        } else {
            i2 = 19;
        }
        t3bVar.setGravity(i2);
        int i3 = this.z0;
        if (i3 != 0) {
            viewArr[i].setTextColor(i3);
        } else {
            m7c.W(viewArr[i], j6c.u8, this.N0);
        }
        t3b t3bVar2 = viewArr[i];
        t3bVar2.setEmojiColor(t3bVar2.getTextColor());
        viewArr[i].setTypeface(cm.o());
        viewArr[i].setDrawablePadding(cm.M(4.0f));
        viewArr[i].setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        viewArr[i].setRightDrawableTopPadding(-cm.M(1.0f));
        if (this.K0) {
            this.J0.addView(viewArr[i], 0, zdf.e(-2, -2, 51));
        } else {
            addView(viewArr[i], 0, zdf.e(-2, -2, 51));
        }
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void z0(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        H(recyclerView, j6c.U6, j6c.m8);
    }
}
