package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class yhc extends ky0 {
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public final mg4 H1;
    public final boolean I1;
    public TextView h1;
    public final FrameLayout i1;
    public final s1a j1;
    public lc9 k1;
    public lc9 l1;
    public final Drawable m1;
    public final View n1;
    public AnimatorSet o1;
    public final t8b p1;
    public final ln4 q1;
    public final xhc r1;
    public final RectF s1;
    public int t1;
    public float u1;
    public int v1;
    public boolean w1;
    public boolean x1;
    public int y1;
    public int z1;

    static {
        new cn("colorProgress", (byte) 20);
    }

    public yhc(int i, stb stbVar, Context context) {
        super(1, stbVar, context, false);
        this.s1 = new RectF();
        this.w1 = true;
        this.x1 = true;
        this.y1 = xtb.zj;
        this.z1 = xtb.i6;
        int i2 = xtb.d6;
        this.A1 = i2;
        this.B1 = i2;
        this.C1 = xtb.G6;
        int i3 = xtb.y6;
        this.D1 = i3;
        this.E1 = i3;
        int i4 = xtb.Q5;
        this.F1 = i4;
        this.G1 = i4;
        this.I1 = true;
        this.H0 = stbVar;
        F0();
        this.o0 = (byte) 75;
        this.a = i;
        this.m1 = z00.e(context, 2131232748);
        whc y0 = y0(context);
        this.b = y0;
        y0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i1 = frameLayout;
        xhc xhcVar = new xhc(this, context, stbVar);
        this.r1 = xhcVar;
        xhcVar.y = true;
        xhcVar.updateColors();
        xhcVar.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        frameLayout.addView(xhcVar, tye.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        ln4 ln4Var = new ln4(context, null);
        this.q1 = ln4Var;
        ln4Var.setViewType(6);
        ln4Var.x = false;
        ln4Var.setUseHeaderOffset(true);
        t8b t8bVar = new t8b(context, ln4Var, 1, null);
        this.p1 = t8bVar;
        t8bVar.addView(ln4Var, 0, tye.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = pf6.M0(2131747885, null);
        lva lvaVar = t8bVar.d;
        lvaVar.setText(M0);
        String M02 = pf6.M0(2131745522, null);
        na6 na6Var = t8bVar.e;
        na6Var.setText(M02);
        t8bVar.setVisibility(8);
        t8bVar.setAnimateLayoutChange(true);
        t8bVar.e(true, false);
        int i6 = this.C1;
        int i7 = this.D1;
        int i8 = this.A1;
        lvaVar.setTag(Integer.valueOf(i6));
        stb stbVar2 = t8bVar.n;
        vub.X(lvaVar, i6, stbVar2);
        na6Var.setTag(Integer.valueOf(i7));
        vub.X(na6Var, i7, stbVar2);
        t8bVar.H = i8;
        this.b.addView(t8bVar, tye.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        s1a s1aVar = new s1a(this, context, stbVar, (byte) 6);
        this.j1 = s1aVar;
        s1aVar.setOverScrollMode(2);
        s1aVar.setTag(13);
        s1aVar.setPadding(0, 0, 0, ol.M(48.0f));
        s1aVar.setClipToPadding(false);
        s1aVar.setHideIfEmpty(false);
        vub.l(s1aVar, 20, this.z1, stbVar);
        getContext();
        mg4 mg4Var = new mg4(ol.M(8.0f), 0, s1aVar);
        this.H1 = mg4Var;
        mg4Var.P = false;
        s1aVar.setLayoutManager(mg4Var);
        s1aVar.setHorizontalScrollBarEnabled(false);
        s1aVar.setVerticalScrollBarEnabled(false);
        this.b.addView(s1aVar, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        s1aVar.setOnScrollListener(new q6b(this, (byte) 8));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ol.f1(), 51);
        layoutParams.topMargin = ol.M(58.0f);
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, tye.e(-1, 58, 51));
        C0(0.0f);
        s1aVar.setEmptyView(t8bVar);
        s1aVar.X1 = true;
        s1aVar.Y1 = false;
    }

    public final void A0(boolean z) {
        Integer num;
        float f;
        View view = this.n1;
        Object tag = view.getTag();
        if (z) {
            if (tag != null) {
                num = null;
            } else {
                return;
            }
        } else if (tag == null) {
            num = 1;
        } else {
            return;
        }
        view.setTag(num);
        if (z) {
            view.setVisibility(0);
        }
        AnimatorSet animatorSet = this.o1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.o1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.o1.setDuration(150L);
        this.o1.addListener(new t6a((byte) 14, this, z));
        this.o1.start();
    }

    public abstract void B0(String str);

    public final void C0(float f) {
        int i;
        this.u1 = f;
        this.v1 = ol.S0(f, 1.0f, xtb.v0(this.A1, this.H0), xtb.v0(this.B1, this.H0));
        this.m1.setColorFilter(new PorterDuffColorFilter(this.v1, PorterDuff.Mode.MULTIPLY));
        H(this.v1);
        int i2 = this.v1;
        this.F0 = i2;
        s1a s1aVar = this.j1;
        s1aVar.setGlowColor(i2);
        int S0 = ol.S0(f, 1.0f, xtb.w0(null, this.E1, false), xtb.w0(null, this.D1, false));
        int S02 = ol.S0(f, 1.0f, xtb.w0(null, this.G1, false), xtb.w0(null, this.F1, false));
        int childCount = s1aVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = s1aVar.getChildAt(i3);
            if (childAt instanceof of5) {
                ((of5) childAt).a(S0, S0);
            } else if (childAt instanceof uf5) {
                uf5 uf5Var = (uf5) childAt;
                if (this.n1.getTag() != null) {
                    i = this.F1;
                } else {
                    i = this.G1;
                }
                uf5Var.f(i, S02);
            }
        }
        this.b.invalidate();
        s1aVar.invalidate();
        this.c.invalidate();
    }

    public void D0(int i) {
        this.j1.setTopGlowOffset(i);
        float f = i;
        this.i1.setTranslationY(f);
        this.p1.setTranslationY(f);
        this.b.invalidate();
    }

    public final void E0(int i) {
        if (!isShowing()) {
            return;
        }
        this.j1.getViewTreeObserver().addOnPreDrawListener(new wma(this, i, (byte) 1));
    }

    public void G0() {
        int i;
        int i2;
        s1a s1aVar = this.j1;
        if (s1aVar.getChildCount() > 0) {
            pd9 L = s1aVar.L(0);
            if (L != null) {
                i = L.a.getTop() - ol.M(8.0f);
            } else {
                i = 0;
            }
            if (i > 0 && L != null && L.b() == 0) {
                i2 = i;
            } else {
                i2 = 0;
            }
            if (i >= 0 && L != null && L.b() == 0) {
                A0(false);
            } else {
                A0(true);
                i = i2;
            }
            if (this.t1 != i) {
                this.t1 = i;
                D0(i);
            }
        }
    }

    @Override
    public void dismiss() {
        ol.u1(this.r1.L);
        super.dismiss();
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        int i;
        if (this.h1 == null) {
            TextView textView = new TextView(getContext());
            this.h1 = textView;
            vub.X(textView, xtb.j5, this.H0);
            this.h1.setTextSize(1, 20.0f);
            this.h1.setTypeface(ol.o());
            this.h1.setLines(1);
            this.h1.setMaxLines(1);
            this.h1.setSingleLine(true);
            TextView textView2 = this.h1;
            if (pf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.h1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.h1;
            FrameLayout.LayoutParams d = tye.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.i1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.r1.getLayoutParams()).topMargin = ol.M(30.0f);
            frameLayout.getLayoutParams().height = ol.M(94.0f);
        }
        this.h1.setText(charSequence);
    }

    public whc y0(Context context) {
        return new whc(this, context);
    }

    @Override
    public final boolean z() {
        return false;
    }

    public abstract void z0(MotionEvent motionEvent, l7 l7Var);

    public void F0() {
    }
}
