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
public class a extends FrameLayout implements kc4, tie, s87 {
    public boolean A0;
    public boolean A1;
    public boolean B0;
    private Path B1;
    public boolean C0;
    public int C1;
    public boolean D0;
    public b6 D1;
    public CharSequence E0;
    public boolean E1;
    public boolean F0;
    public boolean F1;
    public boolean G0;
    public int G1;
    public boolean H;
    public boolean H0;
    public int H1;
    public r6 I;
    public boolean I0;
    public boolean I1;
    public t5 J;
    public a6 J0;
    public float J1;
    public String K;
    public boolean K0;
    public ValueAnimator K1;
    public boolean L;
    public boolean L0;
    public boolean M;
    public View.OnTouchListener M0;
    public boolean N;
    public final wie N0;
    public boolean O;
    public d6 O0;
    public boolean P;
    public boolean P0;
    public boolean Q;
    public final Paint Q0;
    public boolean R;
    public final Rect R0;
    public int S;
    public final sm4 S0;
    public AnimatorSet T;
    public boolean T0;
    public View[] U;
    public boolean U0;
    public boolean V;
    public boolean V0;
    public yva W;
    public u92 W0;
    public boolean X0;
    public kn0 Y0;
    public nn0 Z0;
    public in0 a;
    public jo4 a0;
    public kn0 a1;
    public in0 b;
    public Paint.FontMetricsInt b0;
    public a75 b1;
    public in0 c;
    public boolean c0;
    public int c1;
    public final er5 d;
    public Rect d0;
    public vta d1;
    public ImageView e;
    public int e0;
    public r7 e1;
    public cg0 f;
    public boolean f0;
    public final RectF f1;
    public CharSequence g0;
    public boolean g1;
    public Drawable h;
    public an h0;
    public Runnable h1;
    public View.OnClickListener i0;
    public vm9 i1;
    public String j0;
    public AnimatorSet j1;
    public final Object[] k0;
    public int k1;
    public Runnable l0;
    public int l1;
    public boolean m0;
    public boolean m1;
    public final hua[] n;
    public Runnable n0;
    public int n1;
    public boolean o0;
    public boolean o1;
    public int p0;
    public float p1;
    public boolean q0;
    public final lc4 q1;
    public hua r;
    public boolean r0;
    public final fo0 r1;
    public hua s;
    public float s0;
    public final lc4 s1;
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
    public c6 y0;
    public boolean y1;
    public int z0;
    public boolean z1;

    public a(Context context, wie wieVar) {
        super(context);
        this.d = er5.a;
        this.n = new hua[2];
        this.M = true;
        this.O = true;
        this.Q = true;
        this.k0 = new Object[3];
        this.o0 = true;
        this.p0 = 255;
        this.z0 = 0;
        this.Q0 = new Paint();
        this.R0 = new Rect();
        this.S0 = new sm4(this);
        this.f1 = new RectF();
        this.n1 = -1;
        h63 h63Var = h63.h;
        this.q1 = new lc4(0, this, h63Var, 380L);
        this.r1 = new fo0(0, this, h63Var, 380L, false);
        this.s1 = new lc4(0, this, h63Var, 320L);
        this.t1 = new fo0(0, this, h63Var, 320L, false);
        this.A1 = true;
        this.C1 = 255;
        this.I1 = true;
        this.J1 = 1.0f;
        this.N0 = wieVar;
        setOnClickListener(new r5(this, (byte) 0));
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
        if (nm.S1()) {
            return nm.M(58.0f);
        }
        Point point = nm.q;
        if (point.x > point.y) {
            return nm.M(48.0f);
        }
        return nm.M(56.0f);
    }

    public final void A(int i) {
        int i2;
        View[] viewArr = this.n;
        if (viewArr[i] != null) {
            return;
        }
        hua huaVar = new hua(getContext());
        viewArr[i] = huaVar;
        if (this.L0) {
            i2 = 17;
        } else {
            i2 = 19;
        }
        huaVar.setGravity(i2);
        int i3 = this.z0;
        if (i3 != 0) {
            viewArr[i].setTextColor(i3);
        } else {
            cke.W(viewArr[i], aje.u8, this.N0);
        }
        hua huaVar2 = viewArr[i];
        huaVar2.setEmojiColor(huaVar2.getTextColor());
        viewArr[i].setTypeface(nm.o());
        viewArr[i].setDrawablePadding(nm.M(4.0f));
        viewArr[i].setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        viewArr[i].setRightDrawableTopPadding(-nm.M(1.0f));
        if (this.K0) {
            this.J0.addView(viewArr[i], 0, nqh.e(-2, -2, 51));
        } else {
            addView(viewArr[i], 0, nqh.e(-2, -2, 51));
        }
    }

    public void C() {
        t5 t5Var = this.J;
        if (t5Var != null && this.N) {
            int childCount = t5Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = t5Var.getChildAt(i);
                if (childAt instanceof r7) {
                    ((r7) childAt).p();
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
            hua[] huaVarArr = this.n;
            if (!z) {
                hua huaVar = huaVarArr[0];
                if (huaVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(huaVar, property, 1.0f));
                }
                if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                    arrayList.add(ObjectAnimator.ofFloat(this.r, property, 1.0f));
                }
            }
            r6 r6Var = this.I;
            if (r6Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(r6Var, property, 1.0f));
            }
            int i3 = this.y;
            if (i3 != 0 && !this.T0) {
                if (ro2.h(i3) < 0.699999988079071d) {
                    nm.p3((Activity) getContext(), false);
                } else {
                    nm.p3((Activity) getContext(), true);
                }
            } else {
                yv7.e().k(yv7.A4, new Object[0]);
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
                ofFloat.addUpdateListener(new q5(this, (byte) 0));
                this.T.playTogether(ofFloat);
            }
            this.T.setDuration(200L);
            this.T.addListener(new v5(this, (byte) 0));
            this.T.start();
            if (!this.r0) {
                hua huaVar2 = huaVarArr[0];
                if (huaVar2 != null) {
                    huaVar2.setVisibility(0);
                }
                if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                    this.r.setVisibility(0);
                }
            }
            r6 r6Var2 = this.I;
            if (r6Var2 != null) {
                r6Var2.setVisibility(0);
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof ff0) {
                    ((ff0) drawable).c(true, 0.0f);
                }
                this.e.setBackgroundDrawable(aje.d0(this.t0, 1, -1));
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

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        invalidate();
    }

    public void H(boolean z) {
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
            hua huaVar = this.n[0];
            if (huaVar != null) {
                arrayList.add(huaVar);
            }
            if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                arrayList.add(this.r);
                hua huaVar2 = this.r;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                huaVar2.setVisibility(i);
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
        ofFloat.addUpdateListener(new q5(this, (byte) 2));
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
        cg0 cg0Var = this.f;
        if (cg0Var != null) {
            cg0Var.setVisibility(0);
            AnimatorSet animatorSet5 = this.j1;
            cg0 cg0Var2 = this.f;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animatorSet5.playTogether(ObjectAnimator.ofFloat(cg0Var2, property, f2));
        }
        this.D0 = true;
        requestLayout();
        this.j1.addListener(new w5(this, arrayList, z, F));
        this.j1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof l87) {
                l87 l87Var = (l87) drawable;
                l87Var.h = true;
                if (z) {
                    f6 = 1.0f;
                }
                l87Var.a(true, f6);
            }
        }
    }

    public final void I() {
        r6 r6Var = this.I;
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

    public void J(String str) {
        r6 r6Var = this.I;
        if (r6Var != null) {
            boolean z = this.r0;
            boolean z2 = !z;
            int childCount = r6Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = r6Var.getChildAt(i);
                if (childAt instanceof r7) {
                    r7 r7Var = (r7) childAt;
                    if (r7Var.v()) {
                        if (!z) {
                            r6Var.b.H(r7Var.T(z2));
                        }
                        r7Var.P("", false);
                        r7Var.getSearchField().setSelection(0);
                        return;
                    }
                }
            }
        }
    }

    public final void K(RecyclerView recyclerView, int i, int i2) {
        float f;
        this.G1 = i;
        this.H1 = i2;
        this.F1 = nm.S1();
        og2 og2Var = new og2(this, recyclerView, (byte) 19);
        recyclerView.l(new x(og2Var, (byte) 1));
        if (this.E1) {
            og2Var.run();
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

    public final void L(int i, boolean z) {
        ImageView imageView;
        if (z) {
            this.u0 = i;
            if (this.N && (imageView = this.e) != null) {
                imageView.setBackgroundDrawable(aje.d0(i, 1, -1));
            }
            t5 t5Var = this.J;
            if (t5Var != null) {
                t5Var.r();
                return;
            }
            return;
        }
        this.t0 = i;
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setBackgroundDrawable(aje.d0(i, 1, -1));
        }
        r6 r6Var = this.I;
        if (r6Var != null) {
            r6Var.r();
        }
    }

    public void M(int i, boolean z) {
        if (z) {
            this.w0 = i;
            t5 t5Var = this.J;
            if (t5Var != null) {
                t5Var.s();
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof ff0) {
                    ((ff0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.v0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof ff0) {
                    ((ff0) drawable2).a(i);
                } else if (drawable2 instanceof l87) {
                    ((l87) drawable2).j = i;
                } else if ((drawable2 instanceof BitmapDrawable) || (drawable2 instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
            r6 r6Var = this.I;
            if (r6Var != null) {
                r6Var.s();
            }
        }
        ImageView imageView3 = this.e;
        if (imageView3 != null && this.g1) {
            imageView3.setColorFilter(new PorterDuffColorFilter(this.v0, PorterDuff.Mode.SRC_IN));
        }
    }

    public final void N(int i, boolean z) {
        int i2 = 0;
        if (z) {
            t5 t5Var = this.J;
            if (t5Var != null) {
                int childCount = t5Var.getChildCount();
                while (i2 < childCount) {
                    View childAt = t5Var.getChildAt(i2);
                    if (childAt instanceof r7) {
                        ((r7) childAt).I(i);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        r6 r6Var = this.I;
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

    public final void O(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (z2) {
            t5 t5Var = this.J;
            if (t5Var != null) {
                int childCount = t5Var.getChildCount();
                while (i2 < childCount) {
                    View childAt = t5Var.getChildAt(i2);
                    if (childAt instanceof r7) {
                        ((r7) childAt).O(i, z);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        r6 r6Var = this.I;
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

    public final void P(int i, boolean z) {
        if (z) {
            t5 t5Var = this.J;
            if (t5Var != null) {
                t5Var.setPopupItemsSelectorColor(i);
                return;
            }
            return;
        }
        r6 r6Var = this.I;
        if (r6Var != null) {
            r6Var.setPopupItemsSelectorColor(i);
        }
    }

    public final void Q(int i, boolean z) {
        r6 r6Var = this.I;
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

    public final void R(CharSequence charSequence, an anVar) {
        int i;
        hua[] huaVarArr = this.n;
        if (charSequence != null && huaVarArr[0] == null) {
            A(0);
        }
        hua huaVar = huaVarArr[0];
        if (huaVar != null) {
            if (charSequence != null && !this.r0) {
                i = 0;
            } else {
                i = 4;
            }
            huaVar.setVisibility(i);
            hua huaVar2 = huaVarArr[0];
            this.g0 = charSequence;
            huaVar2.k(charSequence);
            if (this.G0) {
                an anVar2 = this.h0;
                if (vs8.B(anVar2)) {
                    anVar2.l(null);
                }
            }
            hua huaVar3 = huaVarArr[0];
            this.h0 = anVar;
            huaVar3.i(anVar);
            if (this.G0) {
                an anVar3 = this.h0;
                if (vs8.B(anVar3)) {
                    anVar3.l(huaVarArr[0]);
                }
            }
            huaVarArr[0].setRightDrawableOnClick(this.i0);
        }
        this.C0 = false;
    }

    public final void S(CharSequence charSequence, boolean z, long j, h63 h63Var) {
        boolean z2;
        float f;
        hua[] huaVarArr = this.n;
        if (huaVarArr[0] != null && charSequence != null) {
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
                vs8.t(animate, f, 220L);
            }
            hua huaVar = huaVarArr[1];
            if (huaVar != null) {
                if (huaVar.getParent() != null) {
                    ((ViewGroup) huaVarArr[1].getParent()).removeView(huaVarArr[1]);
                }
                huaVarArr[1] = null;
            }
            huaVarArr[1] = huaVarArr[0];
            huaVarArr[0] = null;
            setTitle(charSequence);
            this.C0 = z;
            huaVarArr[0].setAlpha(0.0f);
            if (!z2) {
                hua huaVar2 = huaVarArr[0];
                int M = nm.M(20.0f);
                if (!z) {
                    M = -M;
                }
                huaVar2.setTranslationY(M);
            }
            ViewPropertyAnimator duration = huaVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
            if (h63Var != null) {
                duration.setInterpolator(h63Var);
            }
            duration.start();
            this.B0 = true;
            ViewPropertyAnimator alpha = huaVarArr[1].animate().alpha(0.0f);
            if (!z2) {
                int M2 = nm.M(20.0f);
                if (z) {
                    M2 = -M2;
                }
                alpha.translationY(M2);
            }
            if (h63Var != null) {
                alpha.setInterpolator(h63Var);
            }
            alpha.setDuration(j).setListener(new x5(this, z2, z, (byte) 0)).start();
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
        hua huaVar;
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
                an anVar = null;
                if (this.D1 != null) {
                    if (i == 2131751728) {
                        spannableStringBuilder = nm.J2(ki6.M0(2131743560, null), true, nm.M(2.6666667f), nm.M(2.0f));
                    } else {
                        spannableStringBuilder = null;
                    }
                    this.D1.a(spannableStringBuilder, true);
                }
                if (str != null) {
                    str2 = ki6.M0(i, str);
                } else {
                    CharSequence charSequence = this.g0;
                    anVar = this.h0;
                    str2 = charSequence;
                }
                sm4 sm4Var = this.S0;
                if (str != null && (indexOf = TextUtils.indexOf(str2, "...")) >= 0) {
                    SpannableString valueOf = SpannableString.valueOf(str2);
                    sm4Var.S(valueOf, indexOf);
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
                hua[] huaVarArr = this.n;
                if ((spannableString == null || huaVarArr[0] != null) && getMeasuredWidth() != 0 && ((huaVar = huaVarArr[0]) == null || huaVar.getVisibility() == 0)) {
                    hua huaVar2 = huaVarArr[0];
                    if (huaVar2 != null) {
                        huaVar2.animate().cancel();
                        hua huaVar3 = huaVarArr[1];
                        if (huaVar3 != null) {
                            huaVar3.animate().cancel();
                        }
                        if (huaVarArr[1] == null) {
                            A(1);
                        }
                        huaVarArr[1].k(spannableString);
                        huaVarArr[1].setDrawablePadding(nm.M(4.0f));
                        huaVarArr[1].i(anVar);
                        huaVarArr[1].setRightDrawableOnClick(this.i0);
                        if (vs8.B(anVar)) {
                            anVar.l(huaVarArr[1]);
                        }
                        if (z) {
                            sm4Var.c(huaVarArr[1]);
                        }
                        this.m1 = true;
                        float alpha = huaVarArr[0].getAlpha();
                        hua huaVar4 = huaVarArr[1];
                        huaVarArr[1] = huaVarArr[0];
                        huaVarArr[0] = huaVar4;
                        huaVar4.setAlpha(0.0f);
                        huaVarArr[0].setTranslationY(-nm.M(20.0f));
                        huaVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                        ViewPropertyAnimator alpha2 = huaVarArr[1].animate().alpha(0.0f);
                        if (this.r == null) {
                            alpha2.translationY(nm.M(20.0f));
                        } else {
                            alpha2.scaleY(0.7f).scaleX(0.7f);
                        }
                        requestLayout();
                        this.D0 = true;
                        alpha2.setDuration(220L).setListener(new v5(this, (byte) 1)).start();
                    }
                } else {
                    A(0);
                    if (this.V) {
                        huaVarArr[0].invalidate();
                        invalidate();
                    }
                    huaVarArr[0].k(spannableString);
                    huaVarArr[0].setDrawablePadding(nm.M(4.0f));
                    huaVarArr[0].i(anVar);
                    huaVarArr[0].setRightDrawableOnClick(this.i0);
                    if (vs8.B(anVar)) {
                        anVar.l(huaVarArr[0]);
                    }
                    if (z) {
                        sm4Var.c(huaVarArr[0]);
                    } else {
                        sm4Var.J(huaVarArr[0]);
                    }
                }
                if (runnable == null) {
                    runnable = this.l0;
                }
                this.n0 = runnable;
            }
        }
    }

    public final void U(kn0 kn0Var, nn0 nn0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.T0 = true;
        this.V0 = z;
        this.Y0 = kn0Var;
        this.Z0 = nn0Var;
        in0 c = kn0Var.c(this, null, false);
        c.q(nn0Var);
        c.r(nm.M(6.0f));
        this.a = c;
        if (z) {
            c.t(nm.M(18.33f), nm.M(23.0f), nm.M(23.0f), nm.M(18.33f));
        } else {
            c.s(nm.M(23.0f));
        }
        in0 c2 = kn0Var.c(this, null, false);
        c2.q(nn0Var);
        vs8.s(c2, nm.M(23.0f), 6.0f);
        this.b = c2;
        in0 c3 = kn0Var.c(this, null, false);
        c3.q(nn0Var);
        vs8.s(c3, nm.M(23.0f), 6.0f);
        this.c = c3;
        r6 r6Var = this.I;
        if (r6Var != null) {
            r6Var.setTranslationX(-nm.M(10.0f));
            this.I.setGlassMode(true);
        }
        t5 t5Var = this.J;
        if (t5Var != null) {
            t5Var.setTranslationX(-nm.M(10.0f));
            this.J.setGlassMode(true);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setTranslationX(nm.M(2.0f));
        }
    }

    public boolean V(View view) {
        if (this.P) {
            hua[] huaVarArr = this.n;
            if (view == huaVarArr[0] || view == huaVarArr[1] || view == this.r || view == this.I || view == this.e || view == this.s || view == this.J0) {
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
                    hua huaVar = this.n[0];
                    if (huaVar != null) {
                        arrayList.add(ObjectAnimator.ofFloat(huaVar, property, 0.0f));
                    }
                    if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                        arrayList.add(ObjectAnimator.ofFloat(this.r, property, 0.0f));
                    }
                }
                r6 r6Var = this.I;
                if (r6Var != null) {
                    arrayList.add(ObjectAnimator.ofFloat(r6Var, property, 0.0f));
                }
            }
            int i = this.x;
            if (i == 0) {
                i = this.y;
            }
            if (i != 0 && !this.T0) {
                if (ro2.h(i) < 0.699999988079071d) {
                    nm.p3((Activity) getContext(), false);
                } else {
                    nm.p3((Activity) getContext(), true);
                }
            } else {
                yv7.e().k(yv7.A4, new Object[0]);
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
                ofFloat.addUpdateListener(new q5(this, (byte) 1));
                this.T.playTogether(ofFloat);
            }
            this.T.setDuration(200L);
            this.T.addListener(new u5(this, zArr, (byte) 0));
            this.T.start();
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof ff0) {
                    ((ff0) drawable).c(true, 1.0f);
                }
                this.e.setBackgroundDrawable(aje.d0(this.u0, 1, -1));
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
            sm4 sm4Var = this.S0;
            if (z) {
                sm4Var.b = true;
                AnimatorSet animatorSet = (AnimatorSet) sm4Var.e;
                if (!animatorSet.isRunning()) {
                    animatorSet.start();
                    return;
                }
                return;
            }
            sm4Var.b = false;
            ((AnimatorSet) sm4Var.e).cancel();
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
    public final void b(vta vtaVar, r7 r7Var) {
        this.d1 = vtaVar;
        this.e1 = r7Var;
        invalidate();
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        int M;
        int M2 = nm.M(6.0f);
        float f = 0.0f;
        if (r7Var.getParent() == this.I && this.c != null && !this.z1 && !this.U0 && this.p1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
            rectF.set(this.c.getBounds());
            float f2 = M2;
            rectF.inset(f2, f2);
            return true;
        }
        float M3 = nm.M(46.0f) / 2.0f;
        View view = (View) r7Var.getParent();
        if (view != null) {
            f = view.getX();
        }
        float width = (r7Var.getWidth() / 2.0f) + r7Var.getX() + f;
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
        r7 r7Var;
        int i3;
        int i4;
        float f;
        int i5;
        u92 u92Var;
        hua[] huaVarArr;
        hua huaVar;
        int M = nm.M(6.0f);
        int M2 = nm.M(46.0f);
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
        in0 in0Var = this.a;
        fo0 fo0Var = this.t1;
        if (in0Var != null && !this.U0 && this.A1) {
            if (this.L0 && (huaVar = (huaVarArr = this.n)[0]) != null && huaVar.getVisibility() == 0) {
                i2 = 0;
                int M3 = nm.M(48.0f) + ((int) Math.ceil(huaVarArr[0].getTextWidth())) + i6;
                int round = Math.round(huaVarArr[0].getTranslationX()) + ((getWidth() - M3) / 2);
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
                u92 u92Var2 = this.W0;
                fo0 fo0Var2 = this.r1;
                float f2 = 0.0f;
                if (u92Var2 == null) {
                    f = 0.0f;
                } else {
                    f = 1.0f - fo0Var2.e;
                }
                int Y1 = nm.Y1(f, i8, max);
                if (z) {
                    i5 = i9;
                } else {
                    i5 = 0;
                }
                if (this.W0 != null) {
                    f2 = 1.0f - fo0Var2.e;
                }
                int Y12 = nm.Y1(f2, i5, i9);
                int width = getWidth() - Y1;
                int i10 = width - Y12;
                if (this.W0 != null) {
                    int Y13 = nm.Y1(Math.max(this.p1, actionModeFactor), Math.min(i10, ((int) this.q1.f) + i6), i10);
                    Y12 = ((width + Y12) - Y13) / 2;
                    width = Y12 + Y13;
                    float M4 = nm.M(3.0f) + ((Y12 - ((ViewGroup.MarginLayoutParams) this.W0.getLayoutParams()).leftMargin) - this.W0.getLeftPadding()) + M;
                    this.W0.setTranslationX(M4);
                    this.W0.setPivotX((u92Var.getMeasuredWidth() / 2.0f) - M4);
                }
                this.a.setBounds(Y12, height, width, i7);
                if (!this.X0) {
                    this.a.draw(canvas);
                }
            }
        } else {
            i2 = 0;
        }
        in0 in0Var2 = this.b;
        if (in0Var2 != null && z) {
            in0Var2.setBounds(i2, height, M2 + i6, i7);
            this.b.draw(canvas);
        }
        if (this.c != null && i > 0 && !this.U0 && !this.z1 && ((r7Var = this.e1) == null || r7Var.getParent() != this.I || !c(this.e1, this.f1))) {
            this.c.setBounds((getWidth() - Math.max(M2, i)) - i6, height, getWidth(), i7);
            in0 in0Var3 = this.c;
            if (this.w1) {
                i3 = 255;
            } else {
                i3 = (int) (fo0Var.e * 255.0f);
            }
            in0Var3.setAlpha(i3);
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
            this.O0.l(canvas, getY(), rect, paint);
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
            in0 in0Var = this.a;
            boolean z3 = true;
            if (in0Var != null && in0Var.getBounds().contains(x, y)) {
                z = true;
            } else {
                z = false;
            }
            if (B != null && B != this.W0) {
                in0 in0Var2 = this.b;
                if (in0Var2 != null && in0Var2.getBounds().contains(x, y)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z4 = z | z2;
                in0 in0Var3 = this.c;
                if (in0Var3 == null || !in0Var3.getBounds().contains(x, y)) {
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
    public final boolean g(r7 r7Var) {
        return false;
    }

    public c6 getActionBarMenuOnItemClick() {
        return this.y0;
    }

    public r6 getActionMode() {
        return this.J;
    }

    public float getActionModeFactor() {
        t5 t5Var = this.J;
        if (t5Var != null) {
            return t5Var.getAlpha();
        }
        return 0.0f;
    }

    public FrameLayout getAdditionalSubTitleOverlayContainer() {
        return this.D1;
    }

    public hua getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public er5 getBackButtonState() {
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
    public an0 getButtonsGlassColorProvider() {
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
    public an0 getMenuGlassColorProvider() {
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
    public wie getMenuResourcesProvider() {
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
    public vta getOpenMenuOverlay() {
        return this.d1;
    }

    public cg0 getSearchAvatarImageView() {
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
        return nm.m;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r != null && (charSequence = this.E0) != null) {
            return charSequence.toString();
        }
        return null;
    }

    public int getSubtitleColorInternal() {
        hua huaVar = this.r;
        if (huaVar != null) {
            return huaVar.getTextColor();
        }
        return 0;
    }

    public hua getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        hua huaVar = this.n[0];
        if (huaVar == null) {
            return null;
        }
        return huaVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.z0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        float f;
        hua huaVar = this.n[0];
        if (huaVar == null) {
            TextPaint textPaint = new TextPaint(1);
            if (!nm.S1() && getResources().getConfiguration().orientation == 2) {
                f = 18.0f;
            } else {
                f = 20.0f;
            }
            textPaint.setTextSize(nm.M(f));
            return textPaint.getFontMetricsInt();
        }
        return huaVar.getPaint().getFontMetricsInt();
    }

    public hua getTitleTextView() {
        return this.n[0];
    }

    public hua getTitleTextView2() {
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
        ss6.a(this, rectF);
        return 0.0f;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l(r7 r7Var) {
        return true;
    }

    @Override
    public final in0 m(vta vtaVar) {
        kn0 kn0Var = this.a1;
        if (kn0Var == null) {
            kn0Var = this.Y0;
        }
        if (kn0Var == null) {
            return null;
        }
        in0 c = kn0Var.c(vtaVar, null, false);
        c.q(this.Z0);
        vs8.s(c, nm.M(23.0f), 6.0f);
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
            wie wieVar = this.N0;
            if (i == -1) {
                u0 = 0;
            } else {
                u0 = aje.u0(i, wieVar);
            }
            int i2 = this.G1;
            if (i2 == -1) {
                u02 = 0;
            } else {
                u02 = aje.u0(i2, wieVar);
            }
            if (u02 == 0) {
                u02 = ro2.p(u0, 0);
            }
            if (u0 == 0) {
                u0 = ro2.p(u02, 0);
            }
            setBackgroundColor(ro2.f(f, u0, u02));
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
                if (ro2.h(i) < 0.699999988079071d) {
                    nm.p3((Activity) getContext(), false);
                } else {
                    nm.p3((Activity) getContext(), true);
                }
            } else {
                yv7.e().k(yv7.A4, new Object[0]);
            }
        }
        an anVar = this.h0;
        if (vs8.B(anVar)) {
            anVar.l(this.n[0]);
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
                if (ro2.h(i) < 0.699999988079071d) {
                    nm.p3((Activity) getContext(), false);
                } else {
                    nm.p3((Activity) getContext(), true);
                }
            } else {
                yv7.e().k(yv7.A4, new Object[0]);
            }
        }
        an anVar = this.h0;
        if (vs8.B(anVar)) {
            anVar.l(null);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable z0;
        if (this.V && !this.m0 && !ki6.a0 && motionEvent.getAction() == 0 && (z0 = aje.z0()) != null && z0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.c0 = true;
            yva yvaVar = this.W;
            hua[] huaVarArr = this.n;
            if (yvaVar == null) {
                this.a0 = null;
                this.W = new yva(0);
                huaVarArr[0].invalidate();
                invalidate();
            } else {
                this.W = null;
                ?? obj = new Object();
                obj.c = new ArrayList();
                obj.d = new ArrayList();
                Paint paint = new Paint(1);
                obj.b = paint;
                paint.setStrokeWidth(nm.M(1.5f));
                paint.setColor(aje.v0(null, aje.u8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) obj.d).add(new io4(obj));
                }
                this.a0 = obj;
                huaVarArr[0].invalidate();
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
        if (!ki6.a0) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.setOrdering(0);
            transitionSet.addTransition(new Fade());
            transitionSet.addTransition(new z5((byte) 0));
            this.D0 = false;
            transitionSet.setDuration(220L);
            transitionSet.setInterpolator((TimeInterpolator) h63.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
    }

    public final void q(boolean z) {
        boolean z2;
        float f;
        u92 u92Var = this.W0;
        if (u92Var == null) {
            return;
        }
        r92 r92Var = u92Var.e;
        if (r92Var != null && r92Var.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int min = Math.min(getMeasuredWidth() - nm.M(116.0f), this.W0.getVisualWidth());
        lc4 lc4Var = this.q1;
        if (z) {
            if (lc4Var.h) {
                f = lc4Var.g;
            } else {
                f = lc4Var.f;
            }
            float f2 = min;
            if (f != f2) {
                lc4Var.a(f2);
            }
        } else {
            lc4Var.c(min);
        }
        this.r1.a(z2, z);
    }

    public final void r() {
        int i;
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (!(drawable instanceof ff0) && !(drawable instanceof l87)) {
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
        r6 r6Var = this.I;
        boolean z = false;
        if (r6Var != null) {
            i = (r6Var.getItemsWidth() - nm.M(1.0f)) - nm.M(1.0f);
        } else {
            i = 0;
        }
        int max = Math.max(0, i);
        t5 t5Var = this.J;
        if (t5Var != null) {
            i2 = (t5Var.getItemsWidth() - nm.M(1.0f)) - nm.M(1.0f);
        } else {
            i2 = 0;
        }
        int max2 = Math.max(0, i2);
        Typeface typeface = nm.a;
        if (this.N) {
            max = max2;
        }
        if (max > 0) {
            z = true;
        }
        this.t1.a(z, this.y1);
        lc4 lc4Var = this.s1;
        if (lc4Var.h) {
            f = lc4Var.g;
        } else {
            f = lc4Var.f;
        }
        float f2 = max;
        if (f != f2) {
            if (this.y1) {
                lc4Var.a(f2);
            } else {
                lc4Var.c(f2);
            }
        }
    }

    public void setActionBarMenuOnItemClick(c6 c6Var) {
        this.y0 = c6Var;
    }

    public void setActionModeColor(int i) {
        t5 t5Var = this.J;
        if (t5Var != null) {
            bke bkeVar = cke.a;
            t5Var.setTag(2131296711, null);
            this.J.setBackgroundColor(i);
        }
    }

    public void setActionModeOverrideColor(int i) {
        this.x = i;
    }

    public void setActionModeTopColor(int i) {
        View view = this.w;
        if (view != null) {
            cke.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(q6a q6aVar) {
        float f;
        int i = aje.U6;
        int i2 = aje.m8;
        this.G1 = i;
        this.H1 = i2;
        this.F1 = nm.S1();
        o();
        og2 og2Var = new og2(this, q6aVar, (byte) 18);
        q6aVar.P.add(og2Var);
        if (this.E1) {
            og2Var.run();
            return;
        }
        this.E1 = true;
        boolean canScrollVertically = q6aVar.canScrollVertically(-1);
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
        if (drawable instanceof ff0) {
            ff0 ff0Var = (ff0) drawable;
            if (D()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ff0Var.c(false, f);
            ff0Var.b(this.w0);
            ff0Var.a(this.v0);
        } else if (drawable instanceof l87) {
            l87 l87Var = (l87) drawable;
            l87Var.k = this.y;
            l87Var.j = this.v0;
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
            if (drawable instanceof l87) {
                ((l87) drawable).k = i;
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
        hua[] huaVarArr = this.n;
        int length = huaVarArr.length;
        int i2 = 0;
        while (true) {
            i = 19;
            if (i2 >= length) {
                break;
            }
            hua huaVar = huaVarArr[i2];
            if (huaVar != null) {
                if (z) {
                    i = 17;
                }
                huaVar.setGravity(i);
            }
            i2++;
        }
        hua huaVar2 = this.r;
        if (huaVar2 != null) {
            if (z) {
                i = 17;
            }
            huaVar2.setGravity(i);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(u92 u92Var) {
        this.W0 = u92Var;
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

    public void setDrawBlurBackground(d6 d6Var) {
        this.P0 = true;
        this.O0 = d6Var;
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
        r6 r6Var = this.I;
        if (r6Var != null) {
            r6Var.setEnabled(z);
        }
        t5 t5Var = this.J;
        if (t5Var != null) {
            t5Var.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        this.S = i;
        t5 t5Var = this.J;
        if (t5Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t5Var.getLayoutParams();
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
        in0 in0Var = this.a;
        if (in0Var != null && in0Var.c != i) {
            in0Var.setAlpha(i);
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
        a75 a75Var = this.b1;
        if (a75Var != null) {
            a75Var.k(f);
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
        t5 t5Var = this.J;
        if (t5Var != null) {
            if (z) {
                i = getStatusBarInset();
            } else {
                i = 0;
            }
            t5Var.setPadding(0, i, 0, 0);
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
        hua[] huaVarArr = this.n;
        hua huaVar = huaVarArr[0];
        if (huaVar != null) {
            huaVar.setRightDrawableOnClick(onClickListener);
        }
        hua huaVar2 = huaVarArr[1];
        if (huaVar2 != null) {
            huaVar2.setRightDrawableOnClick(this.i0);
        }
    }

    public void setSearchAvatarImageView(cg0 cg0Var) {
        cg0 cg0Var2 = this.f;
        if (cg0Var2 != cg0Var) {
            if (cg0Var2 != null) {
                removeView(cg0Var2);
            }
            this.f = cg0Var;
            if (cg0Var != null) {
                addView(cg0Var);
            }
        }
    }

    public void setSearchCursorColor(int i) {
        r6 r6Var = this.I;
        if (r6Var != null) {
            r6Var.setSearchCursorColor(i);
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

    public void setSearchFilter(km4 km4Var) {
        r6 r6Var = this.I;
        if (r6Var != null) {
            r6Var.setFilter(km4Var);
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
            t5 t5Var = this.J;
            if (t5Var != null) {
                if (this.M) {
                    i2 = getStatusBarInset();
                } else {
                    i2 = 0;
                }
                t5Var.setPadding(0, i2, 0, 0);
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
            hua huaVar = this.r;
            if (!isEmpty && !this.r0) {
                i = 0;
            } else {
                i = 8;
            }
            huaVar.setVisibility(i);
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
        cke.q(this.r);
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
        hua[] huaVarArr = this.n;
        if (huaVarArr[0] == null) {
            A(0);
        }
        this.z0 = i;
        cke.q(huaVarArr[0]);
        huaVarArr[0].setTextColor(i);
        huaVarArr[0].setEmojiColor(i);
        hua huaVar = huaVarArr[1];
        if (huaVar != null) {
            cke.q(huaVar);
            huaVarArr[1].setTextColor(i);
            huaVarArr[1].setEmojiColor(i);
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
        r6 r6Var;
        if (this.r0 && (r6Var = this.I) != null) {
            r6Var.h(z);
        }
    }

    public final r6 u() {
        return v(null);
    }

    @Override
    public final void updateColors() {
        o();
        in0 in0Var = this.a;
        if (in0Var != null) {
            in0Var.updateColors();
        }
        in0 in0Var2 = this.c;
        if (in0Var2 != null) {
            in0Var2.updateColors();
        }
        in0 in0Var3 = this.b;
        if (in0Var3 != null) {
            in0Var3.updateColors();
        }
        b6 b6Var = this.D1;
        if (b6Var != null) {
            b6Var.c();
        }
    }

    public final r6 v(String str) {
        float f;
        int i;
        boolean e = e(str);
        t5 t5Var = this.J;
        if (e) {
            return t5Var;
        }
        if (t5Var != null) {
            removeView(t5Var);
            this.J = null;
        }
        this.K = str;
        t5 t5Var2 = new t5(this, getContext(), this);
        this.J = t5Var2;
        if (this.T0) {
            f = -nm.M(10.0f);
        } else {
            f = 0.0f;
        }
        t5Var2.setTranslationX(f);
        this.J.setGlassMode(this.T0);
        t5 t5Var3 = this.J;
        t5Var3.c = true;
        t5Var3.setClickable(true);
        if (!this.T0) {
            cke.h(aje.q8, this.N0, this.J);
        }
        addView(this.J, indexOfChild(this.e));
        t5 t5Var4 = this.J;
        if (this.M) {
            i = getStatusBarInset();
        } else {
            i = 0;
        }
        t5Var4.setPadding(0, i, 0, 0);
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
        hua huaVar = new hua(getContext());
        this.s = huaVar;
        huaVar.setGravity(3);
        this.s.setVisibility(8);
        cke.W(this.s, aje.v8, this.N0);
        addView(this.s, 0, nqh.e(-2, -2, 51));
    }

    public final void x() {
        if (this.e != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setBackgroundDrawable(aje.d0(this.t0, 1, -1));
        this.e.setPadding(nm.M(1.0f), 0, 0, 0);
        addView(this.e, nqh.e(54, 54, 51));
        this.e.setOnClickListener(new r5(this, (byte) 1));
        this.e.setContentDescription(ki6.M0(2131754874, null));
    }

    public final r6 y() {
        r6 r6Var = this.I;
        if (r6Var != null) {
            return r6Var;
        }
        r6 r6Var2 = new r6(getContext(), this);
        this.I = r6Var2;
        addView(r6Var2, 0, nqh.e(-2, -1, 5));
        return this.I;
    }

    public final void z() {
        if (this.r != null) {
            return;
        }
        hua huaVar = new hua(getContext());
        this.r = huaVar;
        huaVar.setGravity(3);
        this.r.setVisibility(8);
        cke.W(this.r, aje.v8, this.N0);
        addView(this.r, 0, nqh.e(-2, -2, 51));
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void a0(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        K(recyclerView, aje.U6, aje.m8);
    }
}
