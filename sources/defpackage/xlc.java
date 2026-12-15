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
public abstract class xlc extends vy0 {
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public final qh4 H1;
    public final boolean I1;
    public TextView h1;
    public final FrameLayout i1;
    public final tc9 j1;
    public zf9 k1;
    public zf9 l1;
    public final Drawable m1;
    public final View n1;
    public AnimatorSet o1;
    public final tcb p1;
    public final oo4 q1;
    public final wlc r1;
    public final RectF s1;
    public int t1;
    public float u1;
    public int v1;
    public boolean w1;
    public boolean x1;
    public int y1;
    public int z1;

    static {
        new pn("colorProgress", (byte) 20);
    }

    public xlc(int i, rxb rxbVar, Context context) {
        super(1, rxbVar, context, false);
        this.s1 = new RectF();
        this.w1 = true;
        this.x1 = true;
        this.y1 = vxb.rj;
        this.z1 = vxb.c6;
        int i2 = vxb.X5;
        this.A1 = i2;
        this.B1 = i2;
        this.C1 = vxb.A6;
        int i3 = vxb.s6;
        this.D1 = i3;
        this.E1 = i3;
        int i4 = vxb.K5;
        this.F1 = i4;
        this.G1 = i4;
        this.I1 = true;
        this.H0 = rxbVar;
        F0();
        this.o0 = (byte) 75;
        this.a = i;
        this.m1 = o40.e(context, 2131232755);
        ulc y0 = y0(context);
        this.b = y0;
        y0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i1 = frameLayout;
        wlc wlcVar = new wlc(this, context, rxbVar);
        this.r1 = wlcVar;
        wlcVar.y = true;
        wlcVar.updateColors();
        wlcVar.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        frameLayout.addView(wlcVar, x2f.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        oo4 oo4Var = new oo4(context, null);
        this.q1 = oo4Var;
        oo4Var.setViewType(6);
        oo4Var.x = false;
        oo4Var.setUseHeaderOffset(true);
        tcb tcbVar = new tcb(context, oo4Var, 1, null);
        this.p1 = tcbVar;
        tcbVar.addView(oo4Var, 0, x2f.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = fi6.M0(2131747813, null);
        hza hzaVar = tcbVar.d;
        hzaVar.setText(M0);
        String M02 = fi6.M0(2131745447, null);
        dd6 dd6Var = tcbVar.e;
        dd6Var.setText(M02);
        tcbVar.setVisibility(8);
        tcbVar.setAnimateLayoutChange(true);
        tcbVar.e(true, false);
        int i6 = this.C1;
        int i7 = this.D1;
        int i8 = this.A1;
        hzaVar.setTag(Integer.valueOf(i6));
        rxb rxbVar2 = tcbVar.n;
        xyb.X(hzaVar, i6, rxbVar2);
        dd6Var.setTag(Integer.valueOf(i7));
        xyb.X(dd6Var, i7, rxbVar2);
        tcbVar.H = i8;
        this.b.addView(tcbVar, x2f.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        tc9 tc9Var = new tc9(this, context, rxbVar, (byte) 8);
        this.j1 = tc9Var;
        tc9Var.setOverScrollMode(2);
        tc9Var.setTag(13);
        tc9Var.setPadding(0, 0, 0, bm.M(48.0f));
        tc9Var.setClipToPadding(false);
        tc9Var.setHideIfEmpty(false);
        xyb.l(tc9Var, 20, this.z1, rxbVar);
        getContext();
        qh4 qh4Var = new qh4(bm.M(8.0f), 0, tc9Var);
        this.H1 = qh4Var;
        qh4Var.P = false;
        tc9Var.setLayoutManager(qh4Var);
        tc9Var.setHorizontalScrollBarEnabled(false);
        tc9Var.setVerticalScrollBarEnabled(false);
        this.b.addView(tc9Var, x2f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        tc9Var.setOnScrollListener(new k8b(this, (byte) 10));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.h1(), 51);
        layoutParams.topMargin = bm.M(58.0f);
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, x2f.e(-1, 58, 51));
        C0(0.0f);
        tc9Var.setEmptyView(tcbVar);
        tc9Var.X1 = true;
        tc9Var.Y1 = false;
    }

    @Override
    public final boolean A() {
        return false;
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
        this.o1.addListener(new eaa((byte) 13, this, z));
        this.o1.start();
    }

    public abstract void B0(String str);

    public final void C0(float f) {
        int i;
        this.u1 = f;
        this.v1 = bm.T0(f, 1.0f, vxb.u0(this.A1, this.H0), vxb.u0(this.B1, this.H0));
        this.m1.setColorFilter(new PorterDuffColorFilter(this.v1, PorterDuff.Mode.MULTIPLY));
        H(this.v1);
        int i2 = this.v1;
        this.F0 = i2;
        tc9 tc9Var = this.j1;
        tc9Var.setGlowColor(i2);
        int T0 = bm.T0(f, 1.0f, vxb.v0(null, this.E1, false), vxb.v0(null, this.D1, false));
        int T02 = bm.T0(f, 1.0f, vxb.v0(null, this.G1, false), vxb.v0(null, this.F1, false));
        int childCount = tc9Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = tc9Var.getChildAt(i3);
            if (childAt instanceof bi5) {
                ((bi5) childAt).a(T0, T0);
            } else if (childAt instanceof hi5) {
                hi5 hi5Var = (hi5) childAt;
                if (this.n1.getTag() != null) {
                    i = this.F1;
                } else {
                    i = this.G1;
                }
                hi5Var.f(i, T02);
            }
        }
        this.b.invalidate();
        tc9Var.invalidate();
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
        this.j1.getViewTreeObserver().addOnPreDrawListener(new oqa(this, i, (byte) 1));
    }

    public void G0() {
        int i;
        int i2;
        tc9 tc9Var = this.j1;
        if (tc9Var.getChildCount() > 0) {
            bh9 M = tc9Var.M(0);
            if (M != null) {
                i = M.a.getTop() - bm.M(8.0f);
            } else {
                i = 0;
            }
            if (i > 0 && M != null && M.b() == 0) {
                i2 = i;
            } else {
                i2 = 0;
            }
            if (i >= 0 && M != null && M.b() == 0) {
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
        bm.w1(this.r1.L);
        super.dismiss();
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        int i;
        if (this.h1 == null) {
            TextView textView = new TextView(getContext());
            this.h1 = textView;
            xyb.X(textView, vxb.d5, this.H0);
            this.h1.setTextSize(1, 20.0f);
            this.h1.setTypeface(bm.o());
            this.h1.setLines(1);
            this.h1.setMaxLines(1);
            this.h1.setSingleLine(true);
            TextView textView2 = this.h1;
            if (fi6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.h1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.h1;
            FrameLayout.LayoutParams d = x2f.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.i1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.r1.getLayoutParams()).topMargin = bm.M(30.0f);
            frameLayout.getLayoutParams().height = bm.M(94.0f);
        }
        this.h1.setText(charSequence);
    }

    public ulc y0(Context context) {
        return new ulc(this, context);
    }

    public abstract void z0(MotionEvent motionEvent, n7 n7Var);

    public void F0() {
    }
}
