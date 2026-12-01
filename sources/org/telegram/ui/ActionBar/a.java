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
public class a extends FrameLayout implements y94, xsb, s57 {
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
    public final atb K0;
    public boolean L;
    public wra L0;
    public boolean M;
    public boolean M0;
    public boolean N;
    public final Paint N0;
    public boolean O;
    public final Rect O0;
    public int P;
    public final wj4 P0;
    public AnimatorSet Q;
    public boolean Q0;
    public View[] R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public wsa T;
    public g92 T0;
    public pl4 U;
    public boolean U0;
    public Paint.FontMetricsInt V;
    public wl0 V0;
    public boolean W;
    public zl0 W0;
    public wl0 X0;
    public e25 Y0;
    public int Z0;
    public ul0 a;
    public Rect a0;
    public uqa a1;
    public ul0 b;
    public int b0;
    public r7 b1;
    public ul0 c;
    public boolean c0;
    public final RectF c1;
    public final rn5 d;
    public CharSequence d0;
    public boolean d1;
    public ImageView e;
    public tl e0;
    public Runnable e1;
    public ne0 f;
    public View.OnClickListener f0;
    public v89 f1;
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
    public final era[] n;
    public boolean n0;
    public final z94 n1;
    public boolean o0;
    public final qm0 o1;
    public float p0;
    public final z94 p1;
    public int q0;
    public final qm0 q1;
    public era r;
    public int r0;
    public int r1;
    public era s;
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

    public a(Context context, atb atbVar) {
        super(context);
        this.d = rn5.a;
        this.n = new era[2];
        this.J = true;
        this.L = true;
        this.N = true;
        this.h0 = new Object[3];
        this.l0 = true;
        this.m0 = 255;
        this.w0 = 0;
        this.N0 = new Paint();
        this.O0 = new Rect();
        this.P0 = new wj4(this);
        this.c1 = new RectF();
        this.k1 = -1;
        q53 q53Var = q53.h;
        this.n1 = new z94(0, this, q53Var, 380L);
        this.o1 = new qm0(0, this, q53Var, 380L, false);
        this.p1 = new z94(0, this, q53Var, 320L);
        this.q1 = new qm0(0, this, q53Var, 320L, false);
        this.x1 = true;
        this.z1 = 255;
        this.F1 = true;
        this.G1 = 1.0f;
        this.K0 = atbVar;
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
        if (gl.P1()) {
            return gl.M(58.0f);
        }
        Point point = gl.q;
        if (point.x > point.y) {
            return gl.M(48.0f);
        }
        return gl.M(56.0f);
    }

    public void B() {
        u5 u5Var = this.G;
        if (u5Var != null && this.K) {
            int childCount = u5Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = u5Var.getChildAt(i);
                if (childAt instanceof r7) {
                    ((r7) childAt).p();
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
            era[] eraVarArr = this.n;
            if (!z) {
                era eraVar = eraVarArr[0];
                if (eraVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(eraVar, property, 1.0f));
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
                if (yn2.h(i3) < 0.699999988079071d) {
                    gl.l3((Activity) getContext(), false);
                } else {
                    gl.l3((Activity) getContext(), true);
                }
            } else {
                or7.e().k(or7.u4, new Object[0]);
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
                era eraVar2 = eraVarArr[0];
                if (eraVar2 != null) {
                    eraVar2.setVisibility(0);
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
                if (drawable instanceof qd0) {
                    ((qd0) drawable).c(true, 0.0f);
                }
                this.e.setBackgroundDrawable(etb.f0(this.q0, 1, -1));
            }
        }
    }

    public final boolean C() {
        if (this.G != null && this.K) {
            return true;
        }
        return false;
    }

    public final boolean E(String str) {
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
            era eraVar = this.n[0];
            if (eraVar != null) {
                arrayList.add(eraVar);
            }
            if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                arrayList.add(this.r);
                era eraVar2 = this.r;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                eraVar2.setVisibility(i);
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
        ne0 ne0Var = this.f;
        if (ne0Var != null) {
            ne0Var.setVisibility(0);
            AnimatorSet animatorSet5 = this.g1;
            ne0 ne0Var2 = this.f;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animatorSet5.playTogether(ObjectAnimator.ofFloat(ne0Var2, property, f2));
        }
        this.A0 = true;
        requestLayout();
        this.g1.addListener(new x5(this, arrayList, z, F));
        this.g1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof l57) {
                l57 l57Var = (l57) drawable;
                l57Var.h = true;
                if (z) {
                    f6 = 1.0f;
                }
                l57Var.a(true, f6);
            }
        }
    }

    public final void H() {
        r6 r6Var = this.F;
        int childCount = r6Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = r6Var.getChildAt(i);
            if (childAt instanceof r7) {
                r7 r7Var = (r7) childAt;
                if (r7Var.v()) {
                    r7Var.F();
                }
            }
        }
    }

    public final void I() {
        r6 r6Var = this.F;
        if (r6Var != null) {
            boolean z = this.o0;
            boolean z2 = !z;
            int childCount = r6Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = r6Var.getChildAt(i);
                if (childAt instanceof r7) {
                    r7 r7Var = (r7) childAt;
                    if (r7Var.v()) {
                        if (!z) {
                            r6Var.b.G(r7Var.T(z2));
                        }
                        r7Var.P("", false);
                        r7Var.getSearchField().setSelection(0);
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
        this.C1 = gl.P1();
        yf2 yf2Var = new yf2(this, recyclerView, (byte) 19);
        recyclerView.j(new y(yf2Var, (byte) 1));
        if (this.B1) {
            yf2Var.run();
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
                imageView.setBackgroundDrawable(etb.f0(i, 1, -1));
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
            imageView2.setBackgroundDrawable(etb.f0(i, 1, -1));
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
                if (drawable instanceof qd0) {
                    ((qd0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.s0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof qd0) {
                    ((qd0) drawable2).a(i);
                } else if (drawable2 instanceof l57) {
                    ((l57) drawable2).j = i;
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
                    if (childAt instanceof r7) {
                        ((r7) childAt).I(i);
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
                if (childAt2 instanceof r7) {
                    ((r7) childAt2).I(i);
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
                    if (childAt instanceof r7) {
                        ((r7) childAt).O(i, z);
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
                if (childAt2 instanceof r7) {
                    ((r7) childAt2).O(i, z);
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
                if (childAt instanceof r7) {
                    r7 r7Var = (r7) childAt;
                    if (r7Var.v()) {
                        if (z) {
                            r7Var.getSearchField().setHintTextColor(i);
                            return;
                        } else {
                            r7Var.getSearchField().setTextColor(i);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void Q(CharSequence charSequence, tl tlVar) {
        int i;
        era[] eraVarArr = this.n;
        if (charSequence != null && eraVarArr[0] == null) {
            z(0);
        }
        era eraVar = eraVarArr[0];
        if (eraVar != null) {
            if (charSequence != null && !this.o0) {
                i = 0;
            } else {
                i = 4;
            }
            eraVar.setVisibility(i);
            era eraVar2 = eraVarArr[0];
            this.d0 = charSequence;
            eraVar2.k(charSequence);
            if (this.D0) {
                tl tlVar2 = this.e0;
                if (zo8.A(tlVar2)) {
                    tlVar2.l(null);
                }
            }
            era eraVar3 = eraVarArr[0];
            this.e0 = tlVar;
            eraVar3.i(tlVar);
            if (this.D0) {
                tl tlVar3 = this.e0;
                if (zo8.A(tlVar3)) {
                    tlVar3.l(eraVarArr[0]);
                }
            }
            eraVarArr[0].setRightDrawableOnClick(this.f0);
        }
        this.z0 = false;
    }

    public final void R(CharSequence charSequence, boolean z, long j, q53 q53Var) {
        boolean z2;
        float f;
        era[] eraVarArr = this.n;
        if (eraVarArr[0] != null && charSequence != null) {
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
                zo8.s(animate, f, 220L);
            }
            era eraVar = eraVarArr[1];
            if (eraVar != null) {
                if (eraVar.getParent() != null) {
                    ((ViewGroup) eraVarArr[1].getParent()).removeView(eraVarArr[1]);
                }
                eraVarArr[1] = null;
            }
            eraVarArr[1] = eraVarArr[0];
            eraVarArr[0] = null;
            setTitle(charSequence);
            this.z0 = z;
            eraVarArr[0].setAlpha(0.0f);
            if (!z2) {
                era eraVar2 = eraVarArr[0];
                int M = gl.M(20.0f);
                if (!z) {
                    M = -M;
                }
                eraVar2.setTranslationY(M);
            }
            ViewPropertyAnimator duration = eraVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
            if (q53Var != null) {
                duration.setInterpolator(q53Var);
            }
            duration.start();
            this.y0 = true;
            ViewPropertyAnimator alpha = eraVarArr[1].animate().alpha(0.0f);
            if (!z2) {
                int M2 = gl.M(20.0f);
                if (z) {
                    M2 = -M2;
                }
                alpha.translationY(M2);
            }
            if (q53Var != null) {
                alpha.setInterpolator(q53Var);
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
        era eraVar;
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
                tl tlVar = null;
                if (this.A1 != null) {
                    if (i == 2131751762) {
                        spannableStringBuilder = gl.F2(ue6.M0(2131743756, null), true, gl.M(2.6666667f), gl.M(2.0f));
                    } else {
                        spannableStringBuilder = null;
                    }
                    this.A1.a(spannableStringBuilder, true);
                }
                if (str != null) {
                    str2 = ue6.M0(i, str);
                } else {
                    CharSequence charSequence = this.d0;
                    tlVar = this.e0;
                    str2 = charSequence;
                }
                wj4 wj4Var = this.P0;
                if (str != null && (indexOf = TextUtils.indexOf(str2, "...")) >= 0) {
                    SpannableString valueOf = SpannableString.valueOf(str2);
                    wj4Var.M(valueOf, indexOf);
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
                era[] eraVarArr = this.n;
                if ((spannableString == null || eraVarArr[0] != null) && getMeasuredWidth() != 0 && ((eraVar = eraVarArr[0]) == null || eraVar.getVisibility() == 0)) {
                    era eraVar2 = eraVarArr[0];
                    if (eraVar2 != null) {
                        eraVar2.animate().cancel();
                        era eraVar3 = eraVarArr[1];
                        if (eraVar3 != null) {
                            eraVar3.animate().cancel();
                        }
                        if (eraVarArr[1] == null) {
                            z(1);
                        }
                        eraVarArr[1].k(spannableString);
                        eraVarArr[1].setDrawablePadding(gl.M(4.0f));
                        eraVarArr[1].i(tlVar);
                        eraVarArr[1].setRightDrawableOnClick(this.f0);
                        if (zo8.A(tlVar)) {
                            tlVar.l(eraVarArr[1]);
                        }
                        if (z) {
                            wj4Var.e(eraVarArr[1]);
                        }
                        this.j1 = true;
                        float alpha = eraVarArr[0].getAlpha();
                        era eraVar4 = eraVarArr[1];
                        eraVarArr[1] = eraVarArr[0];
                        eraVarArr[0] = eraVar4;
                        eraVar4.setAlpha(0.0f);
                        eraVarArr[0].setTranslationY(-gl.M(20.0f));
                        eraVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                        ViewPropertyAnimator alpha2 = eraVarArr[1].animate().alpha(0.0f);
                        if (this.r == null) {
                            alpha2.translationY(gl.M(20.0f));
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
                        eraVarArr[0].invalidate();
                        invalidate();
                    }
                    eraVarArr[0].k(spannableString);
                    eraVarArr[0].setDrawablePadding(gl.M(4.0f));
                    eraVarArr[0].i(tlVar);
                    eraVarArr[0].setRightDrawableOnClick(this.f0);
                    if (zo8.A(tlVar)) {
                        tlVar.l(eraVarArr[0]);
                    }
                    if (z) {
                        wj4Var.e(eraVarArr[0]);
                    } else {
                        wj4Var.F(eraVarArr[0]);
                    }
                }
                if (runnable == null) {
                    runnable = this.i0;
                }
                this.k0 = runnable;
            }
        }
    }

    public final void T(wl0 wl0Var, zl0 zl0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.Q0 = true;
        this.S0 = z;
        this.V0 = wl0Var;
        this.W0 = zl0Var;
        ul0 c = wl0Var.c(this, null, false);
        c.q(zl0Var);
        c.r(gl.M(6.0f));
        this.a = c;
        if (z) {
            c.t(gl.M(18.33f), gl.M(23.0f), gl.M(23.0f), gl.M(18.33f));
        } else {
            c.s(gl.M(23.0f));
        }
        ul0 c2 = wl0Var.c(this, null, false);
        c2.q(zl0Var);
        zo8.r(c2, gl.M(23.0f), 6.0f);
        this.b = c2;
        ul0 c3 = wl0Var.c(this, null, false);
        c3.q(zl0Var);
        zo8.r(c3, gl.M(23.0f), 6.0f);
        this.c = c3;
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.setTranslationX(-gl.M(10.0f));
            this.F.setGlassMode(true);
        }
        u5 u5Var = this.G;
        if (u5Var != null) {
            u5Var.setTranslationX(-gl.M(10.0f));
            this.G.setGlassMode(true);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setTranslationX(gl.M(2.0f));
        }
    }

    public boolean U(View view) {
        if (this.M) {
            era[] eraVarArr = this.n;
            if (view == eraVarArr[0] || view == eraVarArr[1] || view == this.r || view == this.F || view == this.e || view == this.s || view == this.G0) {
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
                    era eraVar = this.n[0];
                    if (eraVar != null) {
                        arrayList.add(ObjectAnimator.ofFloat(eraVar, property, 0.0f));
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
                if (yn2.h(i) < 0.699999988079071d) {
                    gl.l3((Activity) getContext(), false);
                } else {
                    gl.l3((Activity) getContext(), true);
                }
            } else {
                or7.e().k(or7.u4, new Object[0]);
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
                if (drawable instanceof qd0) {
                    ((qd0) drawable).c(true, 1.0f);
                }
                this.e.setBackgroundDrawable(etb.f0(this.r0, 1, -1));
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
            wj4 wj4Var = this.P0;
            if (z) {
                wj4Var.a = true;
                AnimatorSet animatorSet = (AnimatorSet) wj4Var.d;
                if (!animatorSet.isRunning()) {
                    animatorSet.start();
                    return;
                }
                return;
            }
            wj4Var.a = false;
            ((AnimatorSet) wj4Var.d).cancel();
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
    public final void b(uqa uqaVar, r7 r7Var) {
        this.a1 = uqaVar;
        this.b1 = r7Var;
        invalidate();
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        int M;
        int M2 = gl.M(6.0f);
        float f = 0.0f;
        if (r7Var.getParent() == this.F && this.c != null && !this.w1 && !this.R0 && this.m1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
            rectF.set(this.c.getBounds());
            float f2 = M2;
            rectF.inset(f2, f2);
            return true;
        }
        float M3 = gl.M(46.0f) / 2.0f;
        View view = (View) r7Var.getParent();
        if (view != null) {
            f = view.getX();
        }
        float width = (r7Var.getWidth() / 2.0f) + r7Var.getX() + f;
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
            View A = A(this, f, f2, this.T0);
            if (A == null) {
                A = A(this, f, f2, null);
            }
            ul0 ul0Var = this.a;
            boolean z3 = true;
            if (ul0Var != null && ul0Var.getBounds().contains(x, y)) {
                z = true;
            } else {
                z = false;
            }
            if (A != null && A != this.T0) {
                ul0 ul0Var2 = this.b;
                if (ul0Var2 != null && ul0Var2.getBounds().contains(x, y)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z4 = z | z2;
                ul0 ul0Var3 = this.c;
                if (ul0Var3 == null || !ul0Var3.getBounds().contains(x, y)) {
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
    public final boolean e(r7 r7Var) {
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

    public era getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public rn5 getBackButtonState() {
        return this.d;
    }

    public int getBackgroundColor() {
        return this.y;
    }

    @Override
    public int getButtonsGlassBackgroundColor() {
        zl0 zl0Var = this.W0;
        if (zl0Var != null) {
            return zl0Var.a(zl0Var.e);
        }
        return 0;
    }

    @Override
    public ml0 getButtonsGlassColorProvider() {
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
    public ml0 getMenuGlassColorProvider() {
        return this.W0;
    }

    @Override
    public int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public atb getMenuResourcesProvider() {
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
    public uqa getOpenMenuOverlay() {
        return this.a1;
    }

    public ne0 getSearchAvatarImageView() {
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
        return gl.m;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r != null && (charSequence = this.B0) != null) {
            return charSequence.toString();
        }
        return null;
    }

    public int getSubtitleColorInternal() {
        era eraVar = this.r;
        if (eraVar != null) {
            return eraVar.getTextColor();
        }
        return 0;
    }

    public era getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        era eraVar = this.n[0];
        if (eraVar == null) {
            return null;
        }
        return eraVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.w0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        float f;
        era eraVar = this.n[0];
        if (eraVar == null) {
            TextPaint textPaint = new TextPaint(1);
            if (!gl.P1() && getResources().getConfiguration().orientation == 2) {
                f = 18.0f;
            } else {
                f = 20.0f;
            }
            textPaint.setTextSize(gl.M(f));
            return textPaint.getFontMetricsInt();
        }
        return eraVar.getPaint().getFontMetricsInt();
    }

    public era getTitleTextView() {
        return this.n[0];
    }

    public era getTitleTextView2() {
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
    public final boolean j(r7 r7Var) {
        return true;
    }

    @Override
    public final ul0 k(uqa uqaVar) {
        wl0 wl0Var = this.X0;
        if (wl0Var == null) {
            wl0Var = this.V0;
        }
        if (wl0Var == null) {
            return null;
        }
        ul0 c = wl0Var.c(uqaVar, null, false);
        c.q(this.W0);
        zo8.r(c, gl.M(23.0f), 6.0f);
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
            atb atbVar = this.K0;
            if (i == -1) {
                v0 = 0;
            } else {
                v0 = etb.v0(i, atbVar);
            }
            int i2 = this.D1;
            if (i2 == -1) {
                v02 = 0;
            } else {
                v02 = etb.v0(i2, atbVar);
            }
            if (v02 == 0) {
                v02 = yn2.o(v0, 0);
            }
            if (v0 == 0) {
                v0 = yn2.o(v02, 0);
            }
            setBackgroundColor(yn2.f(f, v0, v02));
            setShadowAlpha((int) ((1.0f - f) * 255.0f));
            if (this.M0) {
                invalidate();
            }
        }
    }

    public final void n() {
        if (!ue6.a0) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.setOrdering(0);
            transitionSet.addTransition(new Fade());
            transitionSet.addTransition(new a6((byte) 0));
            this.A0 = false;
            transitionSet.setDuration(220L);
            transitionSet.setInterpolator((TimeInterpolator) q53.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
    }

    public final void o(boolean z) {
        boolean z2;
        float f;
        g92 g92Var = this.T0;
        if (g92Var == null) {
            return;
        }
        c92 c92Var = g92Var.e;
        if (c92Var != null && c92Var.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int min = Math.min(getMeasuredWidth() - gl.M(116.0f), this.T0.getVisualWidth());
        z94 z94Var = this.n1;
        if (z) {
            if (z94Var.h) {
                f = z94Var.g;
            } else {
                f = z94Var.f;
            }
            float f2 = min;
            if (f != f2) {
                z94Var.a(f2);
            }
        } else {
            z94Var.c(min);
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
                if (yn2.h(i) < 0.699999988079071d) {
                    gl.l3((Activity) getContext(), false);
                } else {
                    gl.l3((Activity) getContext(), true);
                }
            } else {
                or7.e().k(or7.u4, new Object[0]);
            }
        }
        tl tlVar = this.e0;
        if (zo8.A(tlVar)) {
            tlVar.l(this.n[0]);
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
                if (yn2.h(i) < 0.699999988079071d) {
                    gl.l3((Activity) getContext(), false);
                } else {
                    gl.l3((Activity) getContext(), true);
                }
            } else {
                or7.e().k(or7.u4, new Object[0]);
            }
        }
        tl tlVar = this.e0;
        if (zo8.A(tlVar)) {
            tlVar.l(null);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable z0;
        if (this.S && !this.j0 && !ue6.a0 && motionEvent.getAction() == 0 && (z0 = etb.z0()) != null && z0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.W = true;
            wsa wsaVar = this.T;
            era[] eraVarArr = this.n;
            if (wsaVar == null) {
                this.U = null;
                this.T = new wsa(0);
                eraVarArr[0].invalidate();
                invalidate();
            } else {
                this.T = null;
                ?? obj = new Object();
                obj.c = new ArrayList();
                obj.d = new ArrayList();
                Paint paint = new Paint(1);
                obj.b = paint;
                paint.setStrokeWidth(gl.M(1.5f));
                paint.setColor(etb.w0(null, etb.A8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) obj.d).add(new ol4(obj));
                }
                this.U = obj;
                eraVarArr[0].invalidate();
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
            if (!(drawable instanceof qd0) && !(drawable instanceof l57)) {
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
            i = (r6Var.getItemsWidth() - gl.M(1.0f)) - gl.M(1.0f);
        } else {
            i = 0;
        }
        int max = Math.max(0, i);
        u5 u5Var = this.G;
        if (u5Var != null) {
            i2 = (u5Var.getItemsWidth() - gl.M(1.0f)) - gl.M(1.0f);
        } else {
            i2 = 0;
        }
        int max2 = Math.max(0, i2);
        Typeface typeface = gl.a;
        if (this.K) {
            max = max2;
        }
        if (max > 0) {
            z = true;
        }
        this.q1.a(z, this.v1);
        z94 z94Var = this.p1;
        if (z94Var.h) {
            f = z94Var.g;
        } else {
            f = z94Var.f;
        }
        float f2 = max;
        if (f != f2) {
            if (this.v1) {
                z94Var.a(f2);
            } else {
                z94Var.c(f2);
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
            bub bubVar = cub.a;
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
            cub.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(i3a i3aVar) {
        float f;
        int i = etb.a7;
        int i2 = etb.s8;
        this.D1 = i;
        this.E1 = i2;
        this.C1 = gl.P1();
        m();
        yf2 yf2Var = new yf2(this, i3aVar, (byte) 18);
        i3aVar.M.add(yf2Var);
        if (this.B1) {
            yf2Var.run();
            return;
        }
        this.B1 = true;
        boolean canScrollVertically = i3aVar.canScrollVertically(-1);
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
        if (drawable instanceof qd0) {
            qd0 qd0Var = (qd0) drawable;
            if (C()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            qd0Var.c(false, f);
            qd0Var.b(this.t0);
            qd0Var.a(this.s0);
        } else if (drawable instanceof l57) {
            l57 l57Var = (l57) drawable;
            l57Var.k = this.y;
            l57Var.j = this.s0;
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
            if (drawable instanceof l57) {
                ((l57) drawable).k = i;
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
        era[] eraVarArr = this.n;
        int length = eraVarArr.length;
        int i2 = 0;
        while (true) {
            i = 19;
            if (i2 >= length) {
                break;
            }
            era eraVar = eraVarArr[i2];
            if (eraVar != null) {
                if (z) {
                    i = 17;
                }
                eraVar.setGravity(i);
            }
            i2++;
        }
        era eraVar2 = this.r;
        if (eraVar2 != null) {
            if (z) {
                i = 17;
            }
            eraVar2.setGravity(i);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(g92 g92Var) {
        this.T0 = g92Var;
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

    public void setDrawBlurBackground(wra wraVar) {
        this.M0 = true;
        this.L0 = wraVar;
        wraVar.P.add(this);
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
        ul0 ul0Var = this.a;
        if (ul0Var != null && ul0Var.c != i) {
            ul0Var.setAlpha(i);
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
        e25 e25Var = this.Y0;
        if (e25Var != null) {
            e25Var.k(f);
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
        era[] eraVarArr = this.n;
        era eraVar = eraVarArr[0];
        if (eraVar != null) {
            eraVar.setRightDrawableOnClick(onClickListener);
        }
        era eraVar2 = eraVarArr[1];
        if (eraVar2 != null) {
            eraVar2.setRightDrawableOnClick(this.f0);
        }
    }

    public void setSearchAvatarImageView(ne0 ne0Var) {
        ne0 ne0Var2 = this.f;
        if (ne0Var2 != ne0Var) {
            if (ne0Var2 != null) {
                removeView(ne0Var2);
            }
            this.f = ne0Var;
            if (ne0Var != null) {
                addView(ne0Var);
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

    public void setSearchFilter(qj4 qj4Var) {
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.setFilter(qj4Var);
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
            era eraVar = this.r;
            if (!isEmpty && !this.o0) {
                i = 0;
            } else {
                i = 8;
            }
            eraVar.setVisibility(i);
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
        cub.q(this.r);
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
        era[] eraVarArr = this.n;
        if (eraVarArr[0] == null) {
            z(0);
        }
        this.w0 = i;
        cub.q(eraVarArr[0]);
        eraVarArr[0].setTextColor(i);
        eraVarArr[0].setEmojiColor(i);
        era eraVar = eraVarArr[1];
        if (eraVar != null) {
            cub.q(eraVar);
            eraVarArr[1].setTextColor(i);
            eraVarArr[1].setEmojiColor(i);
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
            f = -gl.M(10.0f);
        } else {
            f = 0.0f;
        }
        u5Var2.setTranslationX(f);
        this.G.setGlassMode(this.Q0);
        u5 u5Var3 = this.G;
        u5Var3.c = true;
        u5Var3.setClickable(true);
        if (!this.Q0) {
            cub.h(etb.w8, this.K0, this.G);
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
        era eraVar = new era(getContext());
        this.s = eraVar;
        eraVar.setGravity(3);
        this.s.setVisibility(8);
        cub.W(this.s, etb.B8, this.K0);
        addView(this.s, 0, vxe.e(-2, -2, 51));
    }

    @Override
    public final void updateColors() {
        m();
        ul0 ul0Var = this.a;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        ul0 ul0Var2 = this.c;
        if (ul0Var2 != null) {
            ul0Var2.updateColors();
        }
        ul0 ul0Var3 = this.b;
        if (ul0Var3 != null) {
            ul0Var3.updateColors();
        }
        c6 c6Var = this.A1;
        if (c6Var != null) {
            c6Var.b();
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        invalidate();
    }

    public final void w() {
        if (this.e != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setBackgroundDrawable(etb.f0(this.q0, 1, -1));
        this.e.setPadding(gl.M(1.0f), 0, 0, 0);
        addView(this.e, vxe.e(54, 54, 51));
        this.e.setOnClickListener(new s5(this, (byte) 1));
        this.e.setContentDescription(ue6.M0(2131754874, null));
    }

    public final r6 x() {
        r6 r6Var = this.F;
        if (r6Var != null) {
            return r6Var;
        }
        r6 r6Var2 = new r6(getContext(), this);
        this.F = r6Var2;
        addView(r6Var2, 0, vxe.e(-2, -1, 5));
        return this.F;
    }

    public final void y() {
        if (this.r != null) {
            return;
        }
        era eraVar = new era(getContext());
        this.r = eraVar;
        eraVar.setGravity(3);
        this.r.setVisibility(8);
        cub.W(this.r, etb.B8, this.K0);
        addView(this.r, 0, vxe.e(-2, -2, 51));
    }

    public final void z(int i) {
        int i2;
        View[] viewArr = this.n;
        if (viewArr[i] != null) {
            return;
        }
        era eraVar = new era(getContext());
        viewArr[i] = eraVar;
        if (this.I0) {
            i2 = 17;
        } else {
            i2 = 19;
        }
        eraVar.setGravity(i2);
        int i3 = this.w0;
        if (i3 != 0) {
            viewArr[i].setTextColor(i3);
        } else {
            cub.W(viewArr[i], etb.A8, this.K0);
        }
        era eraVar2 = viewArr[i];
        eraVar2.setEmojiColor(eraVar2.getTextColor());
        viewArr[i].setTypeface(gl.o());
        viewArr[i].setDrawablePadding(gl.M(4.0f));
        viewArr[i].setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        viewArr[i].setRightDrawableTopPadding(-gl.M(1.0f));
        if (this.H0) {
            this.G0.addView(viewArr[i], 0, vxe.e(-2, -2, 51));
        } else {
            addView(viewArr[i], 0, vxe.e(-2, -2, 51));
        }
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void D(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        J(recyclerView, etb.a7, etb.s8);
    }
}
