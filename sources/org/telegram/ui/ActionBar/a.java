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
public class a extends FrameLayout implements ag4, hrd, qf7 {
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
    public final krd N0;
    public boolean O;
    public e6 O0;
    public boolean P;
    public boolean P0;
    public boolean Q;
    public final Paint Q0;
    public boolean R;
    public final Rect R0;
    public int S;
    public final mq4 S0;
    public AnimatorSet T;
    public boolean T0;
    public View[] U;
    public boolean U0;
    public boolean V;
    public boolean V0;
    public a7b W;
    public wb2 W0;
    public boolean X0;
    public go0 Y0;
    public jo0 Z0;
    public eo0 a;
    public fs4 a0;
    public go0 a1;
    public eo0 b;
    public Paint.FontMetricsInt b0;
    public cb5 b1;
    public eo0 c;
    public boolean c0;
    public int c1;
    public final tw5 d;
    public Rect d0;
    public w4b d1;
    public ImageView e;
    public int e0;
    public t7 e1;
    public vg0 f;
    public boolean f0;
    public final RectF f1;
    public CharSequence g0;
    public boolean g1;
    public Drawable h;
    public nn h0;
    public Runnable h1;
    public View.OnClickListener i0;
    public ay9 i1;
    public String j0;
    public AnimatorSet j1;
    public final Object[] k0;
    public int k1;
    public Runnable l0;
    public int l1;
    public boolean m0;
    public boolean m1;
    public final i5b[] n;
    public Runnable n0;
    public int n1;
    public boolean o0;
    public boolean o1;
    public int p0;
    public float p1;
    public boolean q0;
    public final bg4 q1;
    public i5b r;
    public boolean r0;
    public final bp0 r1;
    public i5b s;
    public float s0;
    public final bg4 s1;
    public int t0;
    public final bp0 t1;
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

    public a(Context context, krd krdVar) {
        super(context);
        this.d = tw5.a;
        this.n = new i5b[2];
        this.M = true;
        this.O = true;
        this.Q = true;
        this.k0 = new Object[3];
        this.o0 = true;
        this.p0 = 255;
        this.z0 = 0;
        this.Q0 = new Paint();
        this.R0 = new Rect();
        this.S0 = new mq4(this);
        this.f1 = new RectF();
        this.n1 = -1;
        d93 d93Var = d93.h;
        this.q1 = new bg4(0, this, d93Var, 380L);
        this.r1 = new bp0(0, this, d93Var, 380L, false);
        this.s1 = new bg4(0, this, d93Var, 320L);
        this.t1 = new bp0(0, this, d93Var, 320L, false);
        this.A1 = true;
        this.C1 = 255;
        this.I1 = true;
        this.J1 = 1.0f;
        this.N0 = krdVar;
        setOnClickListener(new s5(this, (byte) 0));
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
        if (an.S1()) {
            return an.M(58.0f);
        }
        Point point = an.q;
        if (point.x > point.y) {
            return an.M(48.0f);
        }
        return an.M(56.0f);
    }

    public final void A(int i) {
        int i2;
        View[] viewArr = this.n;
        if (viewArr[i] != null) {
            return;
        }
        i5b i5bVar = new i5b(getContext());
        viewArr[i] = i5bVar;
        if (this.L0) {
            i2 = 17;
        } else {
            i2 = 19;
        }
        i5bVar.setGravity(i2);
        int i3 = this.z0;
        if (i3 != 0) {
            viewArr[i].setTextColor(i3);
        } else {
            qsd.W(viewArr[i], ord.u8, this.N0);
        }
        i5b i5bVar2 = viewArr[i];
        i5bVar2.setEmojiColor(i5bVar2.getTextColor());
        viewArr[i].setTypeface(an.o());
        viewArr[i].setDrawablePadding(an.M(4.0f));
        viewArr[i].setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        viewArr[i].setRightDrawableTopPadding(-an.M(1.0f));
        if (this.K0) {
            this.J0.addView(viewArr[i], 0, tzg.e(-2, -2, 51));
        } else {
            addView(viewArr[i], 0, tzg.e(-2, -2, 51));
        }
    }

    public void C() {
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
            i5b[] i5bVarArr = this.n;
            if (!z) {
                i5b i5bVar = i5bVarArr[0];
                if (i5bVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(i5bVar, property, 1.0f));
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
                if (gr2.h(i3) < 0.699999988079071d) {
                    an.p3((Activity) getContext(), false);
                } else {
                    an.p3((Activity) getContext(), true);
                }
            } else {
                e38.e().k(e38.A4, new Object[0]);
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
                i5b i5bVar2 = i5bVarArr[0];
                if (i5bVar2 != null) {
                    i5bVar2.setVisibility(0);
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
                if (drawable instanceof yf0) {
                    ((yf0) drawable).c(true, 0.0f);
                }
                this.e.setBackgroundDrawable(ord.d0(this.t0, 1, -1));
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
            i5b i5bVar = this.n[0];
            if (i5bVar != null) {
                arrayList.add(i5bVar);
            }
            if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                arrayList.add(this.r);
                i5b i5bVar2 = this.r;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                i5bVar2.setVisibility(i);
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
        vg0 vg0Var = this.f;
        if (vg0Var != null) {
            vg0Var.setVisibility(0);
            AnimatorSet animatorSet5 = this.j1;
            vg0 vg0Var2 = this.f;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animatorSet5.playTogether(ObjectAnimator.ofFloat(vg0Var2, property, f2));
        }
        this.D0 = true;
        requestLayout();
        this.j1.addListener(new x5(this, arrayList, z, F));
        this.j1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof jf7) {
                jf7 jf7Var = (jf7) drawable;
                jf7Var.h = true;
                if (z) {
                    f6 = 1.0f;
                }
                jf7Var.a(true, f6);
            }
        }
    }

    public final void H() {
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

    public void I(String str) {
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
        this.G1 = i;
        this.H1 = i2;
        this.F1 = an.S1();
        aj2 aj2Var = new aj2(this, recyclerView, (byte) 19);
        recyclerView.l(new x(aj2Var, (byte) 1));
        if (this.E1) {
            aj2Var.run();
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
                imageView.setBackgroundDrawable(ord.d0(i, 1, -1));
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
            imageView2.setBackgroundDrawable(ord.d0(i, 1, -1));
        }
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.r();
        }
    }

    public void L(int i, boolean z) {
        if (z) {
            this.w0 = i;
            u5 u5Var = this.J;
            if (u5Var != null) {
                u5Var.s();
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof yf0) {
                    ((yf0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.v0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof yf0) {
                    ((yf0) drawable2).a(i);
                } else if (drawable2 instanceof jf7) {
                    ((jf7) drawable2).j = i;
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

    public final void M(int i, boolean z) {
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

    public final void N(int i, boolean z, boolean z2) {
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

    public final void O(int i, boolean z) {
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

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        invalidate();
    }

    public final void Q(int i, boolean z) {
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

    public final void R(CharSequence charSequence, nn nnVar) {
        int i;
        i5b[] i5bVarArr = this.n;
        if (charSequence != null && i5bVarArr[0] == null) {
            A(0);
        }
        i5b i5bVar = i5bVarArr[0];
        if (i5bVar != null) {
            if (charSequence != null && !this.r0) {
                i = 0;
            } else {
                i = 4;
            }
            i5bVar.setVisibility(i);
            i5b i5bVar2 = i5bVarArr[0];
            this.g0 = charSequence;
            i5bVar2.k(charSequence);
            if (this.G0) {
                nn nnVar2 = this.h0;
                if (g19.B(nnVar2)) {
                    nnVar2.l(null);
                }
            }
            i5b i5bVar3 = i5bVarArr[0];
            this.h0 = nnVar;
            i5bVar3.i(nnVar);
            if (this.G0) {
                nn nnVar3 = this.h0;
                if (g19.B(nnVar3)) {
                    nnVar3.l(i5bVarArr[0]);
                }
            }
            i5bVarArr[0].setRightDrawableOnClick(this.i0);
        }
        this.C0 = false;
    }

    public final void S(CharSequence charSequence, boolean z, long j, d93 d93Var) {
        boolean z2;
        float f;
        i5b[] i5bVarArr = this.n;
        if (i5bVarArr[0] != null && charSequence != null) {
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
                g19.t(animate, f, 220L);
            }
            i5b i5bVar = i5bVarArr[1];
            if (i5bVar != null) {
                if (i5bVar.getParent() != null) {
                    ((ViewGroup) i5bVarArr[1].getParent()).removeView(i5bVarArr[1]);
                }
                i5bVarArr[1] = null;
            }
            i5bVarArr[1] = i5bVarArr[0];
            i5bVarArr[0] = null;
            setTitle(charSequence);
            this.C0 = z;
            i5bVarArr[0].setAlpha(0.0f);
            if (!z2) {
                i5b i5bVar2 = i5bVarArr[0];
                int M = an.M(20.0f);
                if (!z) {
                    M = -M;
                }
                i5bVar2.setTranslationY(M);
            }
            ViewPropertyAnimator duration = i5bVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
            if (d93Var != null) {
                duration.setInterpolator(d93Var);
            }
            duration.start();
            this.B0 = true;
            ViewPropertyAnimator alpha = i5bVarArr[1].animate().alpha(0.0f);
            if (!z2) {
                int M2 = an.M(20.0f);
                if (z) {
                    M2 = -M2;
                }
                alpha.translationY(M2);
            }
            if (d93Var != null) {
                alpha.setInterpolator(d93Var);
            }
            alpha.setDuration(j).setListener(new y5(this, z2, z, (byte) 0)).start();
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
        i5b i5bVar;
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
                nn nnVar = null;
                if (this.D1 != null) {
                    if (i == 2131751728) {
                        spannableStringBuilder = an.J2(qo6.M0(2131743560, null), true, an.M(2.6666667f), an.M(2.0f));
                    } else {
                        spannableStringBuilder = null;
                    }
                    this.D1.b(spannableStringBuilder, true);
                }
                if (str != null) {
                    str2 = qo6.M0(i, str);
                } else {
                    CharSequence charSequence = this.g0;
                    nnVar = this.h0;
                    str2 = charSequence;
                }
                mq4 mq4Var = this.S0;
                if (str != null && (indexOf = TextUtils.indexOf(str2, "...")) >= 0) {
                    SpannableString valueOf = SpannableString.valueOf(str2);
                    mq4Var.K(valueOf, indexOf);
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
                i5b[] i5bVarArr = this.n;
                if ((spannableString == null || i5bVarArr[0] != null) && getMeasuredWidth() != 0 && ((i5bVar = i5bVarArr[0]) == null || i5bVar.getVisibility() == 0)) {
                    i5b i5bVar2 = i5bVarArr[0];
                    if (i5bVar2 != null) {
                        i5bVar2.animate().cancel();
                        i5b i5bVar3 = i5bVarArr[1];
                        if (i5bVar3 != null) {
                            i5bVar3.animate().cancel();
                        }
                        if (i5bVarArr[1] == null) {
                            A(1);
                        }
                        i5bVarArr[1].k(spannableString);
                        i5bVarArr[1].setDrawablePadding(an.M(4.0f));
                        i5bVarArr[1].i(nnVar);
                        i5bVarArr[1].setRightDrawableOnClick(this.i0);
                        if (g19.B(nnVar)) {
                            nnVar.l(i5bVarArr[1]);
                        }
                        if (z) {
                            mq4Var.c(i5bVarArr[1]);
                        }
                        this.m1 = true;
                        float alpha = i5bVarArr[0].getAlpha();
                        i5b i5bVar4 = i5bVarArr[1];
                        i5bVarArr[1] = i5bVarArr[0];
                        i5bVarArr[0] = i5bVar4;
                        i5bVar4.setAlpha(0.0f);
                        i5bVarArr[0].setTranslationY(-an.M(20.0f));
                        i5bVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                        ViewPropertyAnimator alpha2 = i5bVarArr[1].animate().alpha(0.0f);
                        if (this.r == null) {
                            alpha2.translationY(an.M(20.0f));
                        } else {
                            alpha2.scaleY(0.7f).scaleX(0.7f);
                        }
                        requestLayout();
                        this.D0 = true;
                        alpha2.setDuration(220L).setListener(new w5(this, (byte) 1)).start();
                    }
                } else {
                    A(0);
                    if (this.V) {
                        i5bVarArr[0].invalidate();
                        invalidate();
                    }
                    i5bVarArr[0].k(spannableString);
                    i5bVarArr[0].setDrawablePadding(an.M(4.0f));
                    i5bVarArr[0].i(nnVar);
                    i5bVarArr[0].setRightDrawableOnClick(this.i0);
                    if (g19.B(nnVar)) {
                        nnVar.l(i5bVarArr[0]);
                    }
                    if (z) {
                        mq4Var.c(i5bVarArr[0]);
                    } else {
                        mq4Var.D(i5bVarArr[0]);
                    }
                }
                if (runnable == null) {
                    runnable = this.l0;
                }
                this.n0 = runnable;
            }
        }
    }

    public final void U(go0 go0Var, jo0 jo0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.T0 = true;
        this.V0 = z;
        this.Y0 = go0Var;
        this.Z0 = jo0Var;
        eo0 c = go0Var.c(this, null, false);
        c.q(jo0Var);
        c.r(an.M(6.0f));
        this.a = c;
        if (z) {
            c.t(an.M(18.33f), an.M(23.0f), an.M(23.0f), an.M(18.33f));
        } else {
            c.s(an.M(23.0f));
        }
        eo0 c2 = go0Var.c(this, null, false);
        c2.q(jo0Var);
        g19.s(c2, an.M(23.0f), 6.0f);
        this.b = c2;
        eo0 c3 = go0Var.c(this, null, false);
        c3.q(jo0Var);
        g19.s(c3, an.M(23.0f), 6.0f);
        this.c = c3;
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.setTranslationX(-an.M(10.0f));
            this.I.setGlassMode(true);
        }
        u5 u5Var = this.J;
        if (u5Var != null) {
            u5Var.setTranslationX(-an.M(10.0f));
            this.J.setGlassMode(true);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setTranslationX(an.M(2.0f));
        }
    }

    public boolean V(View view) {
        if (this.P) {
            i5b[] i5bVarArr = this.n;
            if (view == i5bVarArr[0] || view == i5bVarArr[1] || view == this.r || view == this.I || view == this.e || view == this.s || view == this.J0) {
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
                    i5b i5bVar = this.n[0];
                    if (i5bVar != null) {
                        arrayList.add(ObjectAnimator.ofFloat(i5bVar, property, 0.0f));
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
                if (gr2.h(i) < 0.699999988079071d) {
                    an.p3((Activity) getContext(), false);
                } else {
                    an.p3((Activity) getContext(), true);
                }
            } else {
                e38.e().k(e38.A4, new Object[0]);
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
                if (drawable instanceof yf0) {
                    ((yf0) drawable).c(true, 1.0f);
                }
                this.e.setBackgroundDrawable(ord.d0(this.u0, 1, -1));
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
            mq4 mq4Var = this.S0;
            if (z) {
                mq4Var.a = true;
                AnimatorSet animatorSet = (AnimatorSet) mq4Var.d;
                if (!animatorSet.isRunning()) {
                    animatorSet.start();
                    return;
                }
                return;
            }
            mq4Var.a = false;
            ((AnimatorSet) mq4Var.d).cancel();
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
    public final void b(w4b w4bVar, t7 t7Var) {
        this.d1 = w4bVar;
        this.e1 = t7Var;
        invalidate();
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        int M;
        int M2 = an.M(6.0f);
        float f = 0.0f;
        if (t7Var.getParent() == this.I && this.c != null && !this.z1 && !this.U0 && this.p1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
            rectF.set(this.c.getBounds());
            float f2 = M2;
            rectF.inset(f2, f2);
            return true;
        }
        float M3 = an.M(46.0f) / 2.0f;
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
        wb2 wb2Var;
        i5b[] i5bVarArr;
        i5b i5bVar;
        int M = an.M(6.0f);
        int M2 = an.M(46.0f);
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
        eo0 eo0Var = this.a;
        bp0 bp0Var = this.t1;
        if (eo0Var != null && !this.U0 && this.A1) {
            if (this.L0 && (i5bVar = (i5bVarArr = this.n)[0]) != null && i5bVar.getVisibility() == 0) {
                i2 = 0;
                int M3 = an.M(48.0f) + ((int) Math.ceil(i5bVarArr[0].getTextWidth())) + i6;
                int round = Math.round(i5bVarArr[0].getTranslationX()) + ((getWidth() - M3) / 2);
                this.a.setBounds(round, height, M3 + round, i7);
                if (!this.X0) {
                    this.a.draw(canvas);
                }
            } else {
                i2 = 0;
                if (!this.w1 && !this.x1) {
                    i4 = (int) (M * bp0Var.e);
                } else if (i > 0) {
                    i4 = M;
                } else {
                    i4 = 0;
                }
                int i8 = i4 + i;
                int i9 = M + M2;
                int max = Math.max(i8, i9);
                wb2 wb2Var2 = this.W0;
                bp0 bp0Var2 = this.r1;
                float f2 = 0.0f;
                if (wb2Var2 == null) {
                    f = 0.0f;
                } else {
                    f = 1.0f - bp0Var2.e;
                }
                int Y1 = an.Y1(f, i8, max);
                if (z) {
                    i5 = i9;
                } else {
                    i5 = 0;
                }
                if (this.W0 != null) {
                    f2 = 1.0f - bp0Var2.e;
                }
                int Y12 = an.Y1(f2, i5, i9);
                int width = getWidth() - Y1;
                int i10 = width - Y12;
                if (this.W0 != null) {
                    int Y13 = an.Y1(Math.max(this.p1, actionModeFactor), Math.min(i10, ((int) this.q1.f) + i6), i10);
                    Y12 = ((width + Y12) - Y13) / 2;
                    width = Y12 + Y13;
                    float M4 = an.M(3.0f) + ((Y12 - ((ViewGroup.MarginLayoutParams) this.W0.getLayoutParams()).leftMargin) - this.W0.getLeftPadding()) + M;
                    this.W0.setTranslationX(M4);
                    this.W0.setPivotX((wb2Var.getMeasuredWidth() / 2.0f) - M4);
                }
                this.a.setBounds(Y12, height, width, i7);
                if (!this.X0) {
                    this.a.draw(canvas);
                }
            }
        } else {
            i2 = 0;
        }
        eo0 eo0Var2 = this.b;
        if (eo0Var2 != null && z) {
            eo0Var2.setBounds(i2, height, M2 + i6, i7);
            this.b.draw(canvas);
        }
        if (this.c != null && i > 0 && !this.U0 && !this.z1 && ((t7Var = this.e1) == null || t7Var.getParent() != this.I || !c(this.e1, this.f1))) {
            this.c.setBounds((getWidth() - Math.max(M2, i)) - i6, height, getWidth(), i7);
            eo0 eo0Var3 = this.c;
            if (this.w1) {
                i3 = 255;
            } else {
                i3 = (int) (bp0Var.e * 255.0f);
            }
            eo0Var3.setAlpha(i3);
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
            View B = B(this, f, f2, this.W0);
            if (B == null) {
                B = B(this, f, f2, null);
            }
            eo0 eo0Var = this.a;
            boolean z3 = true;
            if (eo0Var != null && eo0Var.getBounds().contains(x, y)) {
                z = true;
            } else {
                z = false;
            }
            if (B != null && B != this.W0) {
                eo0 eo0Var2 = this.b;
                if (eo0Var2 != null && eo0Var2.getBounds().contains(x, y)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z4 = z | z2;
                eo0 eo0Var3 = this.c;
                if (eo0Var3 == null || !eo0Var3.getBounds().contains(x, y)) {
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

    public i5b getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public tw5 getBackButtonState() {
        return this.d;
    }

    public int getBackgroundColor() {
        return this.y;
    }

    @Override
    public int getButtonsGlassBackgroundColor() {
        jo0 jo0Var = this.Z0;
        if (jo0Var != null) {
            return jo0Var.a(jo0Var.e);
        }
        return 0;
    }

    @Override
    public wn0 getButtonsGlassColorProvider() {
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
    public wn0 getMenuGlassColorProvider() {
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
    public krd getMenuResourcesProvider() {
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
    public w4b getOpenMenuOverlay() {
        return this.d1;
    }

    public vg0 getSearchAvatarImageView() {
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
        return an.m;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r != null && (charSequence = this.E0) != null) {
            return charSequence.toString();
        }
        return null;
    }

    public int getSubtitleColorInternal() {
        i5b i5bVar = this.r;
        if (i5bVar != null) {
            return i5bVar.getTextColor();
        }
        return 0;
    }

    public i5b getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        i5b i5bVar = this.n[0];
        if (i5bVar == null) {
            return null;
        }
        return i5bVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.z0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        float f;
        i5b i5bVar = this.n[0];
        if (i5bVar == null) {
            TextPaint textPaint = new TextPaint(1);
            if (!an.S1() && getResources().getConfiguration().orientation == 2) {
                f = 18.0f;
            } else {
                f = 20.0f;
            }
            textPaint.setTextSize(an.M(f));
            return textPaint.getFontMetricsInt();
        }
        return i5bVar.getPaint().getFontMetricsInt();
    }

    public i5b getTitleTextView() {
        return this.n[0];
    }

    public i5b getTitleTextView2() {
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
        qz6.a(this, rectF);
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
    public final eo0 m(w4b w4bVar) {
        go0 go0Var = this.a1;
        if (go0Var == null) {
            go0Var = this.Y0;
        }
        if (go0Var == null) {
            return null;
        }
        eo0 c = go0Var.c(w4bVar, null, false);
        c.q(this.Z0);
        g19.s(c, an.M(23.0f), 6.0f);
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
            krd krdVar = this.N0;
            if (i == -1) {
                u0 = 0;
            } else {
                u0 = ord.u0(i, krdVar);
            }
            int i2 = this.G1;
            if (i2 == -1) {
                u02 = 0;
            } else {
                u02 = ord.u0(i2, krdVar);
            }
            if (u02 == 0) {
                u02 = gr2.p(u0, 0);
            }
            if (u0 == 0) {
                u0 = gr2.p(u02, 0);
            }
            setBackgroundColor(gr2.f(f, u0, u02));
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
                if (gr2.h(i) < 0.699999988079071d) {
                    an.p3((Activity) getContext(), false);
                } else {
                    an.p3((Activity) getContext(), true);
                }
            } else {
                e38.e().k(e38.A4, new Object[0]);
            }
        }
        nn nnVar = this.h0;
        if (g19.B(nnVar)) {
            nnVar.l(this.n[0]);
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
                if (gr2.h(i) < 0.699999988079071d) {
                    an.p3((Activity) getContext(), false);
                } else {
                    an.p3((Activity) getContext(), true);
                }
            } else {
                e38.e().k(e38.A4, new Object[0]);
            }
        }
        nn nnVar = this.h0;
        if (g19.B(nnVar)) {
            nnVar.l(null);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable z0;
        if (this.V && !this.m0 && !qo6.a0 && motionEvent.getAction() == 0 && (z0 = ord.z0()) != null && z0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.c0 = true;
            a7b a7bVar = this.W;
            i5b[] i5bVarArr = this.n;
            if (a7bVar == null) {
                this.a0 = null;
                this.W = new a7b(0);
                i5bVarArr[0].invalidate();
                invalidate();
            } else {
                this.W = null;
                ?? obj = new Object();
                obj.c = new ArrayList();
                obj.d = new ArrayList();
                Paint paint = new Paint(1);
                obj.b = paint;
                paint.setStrokeWidth(an.M(1.5f));
                paint.setColor(ord.v0(null, ord.u8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) obj.d).add(new es4(obj));
                }
                this.a0 = obj;
                i5bVarArr[0].invalidate();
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
        if (!qo6.a0) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.setOrdering(0);
            transitionSet.addTransition(new Fade());
            transitionSet.addTransition(new a6((byte) 0));
            this.D0 = false;
            transitionSet.setDuration(220L);
            transitionSet.setInterpolator((TimeInterpolator) d93.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
    }

    public final void q(boolean z) {
        boolean z2;
        float f;
        wb2 wb2Var = this.W0;
        if (wb2Var == null) {
            return;
        }
        sb2 sb2Var = wb2Var.e;
        if (sb2Var != null && sb2Var.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int min = Math.min(getMeasuredWidth() - an.M(116.0f), this.W0.getVisualWidth());
        bg4 bg4Var = this.q1;
        if (z) {
            if (bg4Var.h) {
                f = bg4Var.g;
            } else {
                f = bg4Var.f;
            }
            float f2 = min;
            if (f != f2) {
                bg4Var.a(f2);
            }
        } else {
            bg4Var.c(min);
        }
        this.r1.a(z2, z);
    }

    public final void r() {
        int i;
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (!(drawable instanceof yf0) && !(drawable instanceof jf7)) {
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
        s6 s6Var = this.I;
        boolean z = false;
        if (s6Var != null) {
            i = (s6Var.getItemsWidth() - an.M(1.0f)) - an.M(1.0f);
        } else {
            i = 0;
        }
        int max = Math.max(0, i);
        u5 u5Var = this.J;
        if (u5Var != null) {
            i2 = (u5Var.getItemsWidth() - an.M(1.0f)) - an.M(1.0f);
        } else {
            i2 = 0;
        }
        int max2 = Math.max(0, i2);
        Typeface typeface = an.a;
        if (this.N) {
            max = max2;
        }
        if (max > 0) {
            z = true;
        }
        this.t1.a(z, this.y1);
        bg4 bg4Var = this.s1;
        if (bg4Var.h) {
            f = bg4Var.g;
        } else {
            f = bg4Var.f;
        }
        float f2 = max;
        if (f != f2) {
            if (this.y1) {
                bg4Var.a(f2);
            } else {
                bg4Var.c(f2);
            }
        }
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.y0 = d6Var;
    }

    public void setActionModeColor(int i) {
        u5 u5Var = this.J;
        if (u5Var != null) {
            psd psdVar = qsd.a;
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
            qsd.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(lga lgaVar) {
        float f;
        int i = ord.U6;
        int i2 = ord.m8;
        this.G1 = i;
        this.H1 = i2;
        this.F1 = an.S1();
        o();
        aj2 aj2Var = new aj2(this, lgaVar, (byte) 18);
        lgaVar.P.add(aj2Var);
        if (this.E1) {
            aj2Var.run();
            return;
        }
        this.E1 = true;
        boolean canScrollVertically = lgaVar.canScrollVertically(-1);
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
        if (drawable instanceof yf0) {
            yf0 yf0Var = (yf0) drawable;
            if (D()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            yf0Var.c(false, f);
            yf0Var.b(this.w0);
            yf0Var.a(this.v0);
        } else if (drawable instanceof jf7) {
            jf7 jf7Var = (jf7) drawable;
            jf7Var.k = this.y;
            jf7Var.j = this.v0;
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
            if (drawable instanceof jf7) {
                ((jf7) drawable).k = i;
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
        i5b[] i5bVarArr = this.n;
        int length = i5bVarArr.length;
        int i2 = 0;
        while (true) {
            i = 19;
            if (i2 >= length) {
                break;
            }
            i5b i5bVar = i5bVarArr[i2];
            if (i5bVar != null) {
                if (z) {
                    i = 17;
                }
                i5bVar.setGravity(i);
            }
            i2++;
        }
        i5b i5bVar2 = this.r;
        if (i5bVar2 != null) {
            if (z) {
                i = 17;
            }
            i5bVar2.setGravity(i);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(wb2 wb2Var) {
        this.W0 = wb2Var;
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
        eo0 eo0Var = this.a;
        if (eo0Var != null && eo0Var.c != i) {
            eo0Var.setAlpha(i);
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
        cb5 cb5Var = this.b1;
        if (cb5Var != null) {
            cb5Var.l(f);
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
        i5b[] i5bVarArr = this.n;
        i5b i5bVar = i5bVarArr[0];
        if (i5bVar != null) {
            i5bVar.setRightDrawableOnClick(onClickListener);
        }
        i5b i5bVar2 = i5bVarArr[1];
        if (i5bVar2 != null) {
            i5bVar2.setRightDrawableOnClick(this.i0);
        }
    }

    public void setSearchAvatarImageView(vg0 vg0Var) {
        vg0 vg0Var2 = this.f;
        if (vg0Var2 != vg0Var) {
            if (vg0Var2 != null) {
                removeView(vg0Var2);
            }
            this.f = vg0Var;
            if (vg0Var != null) {
                addView(vg0Var);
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

    public void setSearchFilter(eq4 eq4Var) {
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.setFilter(eq4Var);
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
            z();
        }
        if (this.r != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            i5b i5bVar = this.r;
            if (!isEmpty && !this.r0) {
                i = 0;
            } else {
                i = 8;
            }
            i5bVar.setVisibility(i);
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
        qsd.q(this.r);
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
        i5b[] i5bVarArr = this.n;
        if (i5bVarArr[0] == null) {
            A(0);
        }
        this.z0 = i;
        qsd.q(i5bVarArr[0]);
        i5bVarArr[0].setTextColor(i);
        i5bVarArr[0].setEmojiColor(i);
        i5b i5bVar = i5bVarArr[1];
        if (i5bVar != null) {
            qsd.q(i5bVar);
            i5bVarArr[1].setTextColor(i);
            i5bVarArr[1].setEmojiColor(i);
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
        s6 s6Var;
        if (this.r0 && (s6Var = this.I) != null) {
            s6Var.h(z);
        }
    }

    public final s6 u() {
        return v(null);
    }

    @Override
    public final void updateColors() {
        o();
        eo0 eo0Var = this.a;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        eo0 eo0Var2 = this.c;
        if (eo0Var2 != null) {
            eo0Var2.updateColors();
        }
        eo0 eo0Var3 = this.b;
        if (eo0Var3 != null) {
            eo0Var3.updateColors();
        }
        c6 c6Var = this.D1;
        if (c6Var != null) {
            c6Var.c();
        }
    }

    public final s6 v(String str) {
        float f;
        int i;
        boolean e = e(str);
        u5 u5Var = this.J;
        if (e) {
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
            f = -an.M(10.0f);
        } else {
            f = 0.0f;
        }
        u5Var2.setTranslationX(f);
        this.J.setGlassMode(this.T0);
        u5 u5Var3 = this.J;
        u5Var3.c = true;
        u5Var3.setClickable(true);
        if (!this.T0) {
            qsd.h(ord.q8, this.N0, this.J);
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

    public final void w() {
        if (this.s != null) {
            return;
        }
        i5b i5bVar = new i5b(getContext());
        this.s = i5bVar;
        i5bVar.setGravity(3);
        this.s.setVisibility(8);
        qsd.W(this.s, ord.v8, this.N0);
        addView(this.s, 0, tzg.e(-2, -2, 51));
    }

    public final void x() {
        if (this.e != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setBackgroundDrawable(ord.d0(this.t0, 1, -1));
        this.e.setPadding(an.M(1.0f), 0, 0, 0);
        addView(this.e, tzg.e(54, 54, 51));
        this.e.setOnClickListener(new s5(this, (byte) 1));
        this.e.setContentDescription(qo6.M0(2131754874, null));
    }

    public final s6 y() {
        s6 s6Var = this.I;
        if (s6Var != null) {
            return s6Var;
        }
        s6 s6Var2 = new s6(getContext(), this);
        this.I = s6Var2;
        addView(s6Var2, 0, tzg.e(-2, -1, 5));
        return this.I;
    }

    public final void z() {
        if (this.r != null) {
            return;
        }
        i5b i5bVar = new i5b(getContext());
        this.r = i5bVar;
        i5bVar.setGravity(3);
        this.r.setVisibility(8);
        qsd.W(this.r, ord.v8, this.N0);
        addView(this.r, 0, tzg.e(-2, -2, 51));
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void e0(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        J(recyclerView, ord.U6, ord.m8);
    }
}
