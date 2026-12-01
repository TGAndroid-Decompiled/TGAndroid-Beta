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
public abstract class xgc extends yx0 {
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public final qf4 H1;
    public final boolean I1;
    public TextView h1;
    public final FrameLayout i1;
    public final y0a j1;
    public pb9 k1;
    public pb9 l1;
    public final Drawable m1;
    public final View n1;
    public AnimatorSet o1;
    public final w7b p1;
    public final rm4 q1;
    public final wgc r1;
    public final RectF s1;
    public int t1;
    public float u1;
    public int v1;
    public boolean w1;
    public boolean x1;
    public int y1;
    public int z1;

    static {
        new pm("colorProgress", (byte) 20);
    }

    public xgc(int i, vsb vsbVar, Context context) {
        super(1, vsbVar, context, false);
        this.s1 = new RectF();
        this.w1 = true;
        this.x1 = true;
        this.y1 = zsb.zj;
        this.z1 = zsb.i6;
        int i2 = zsb.d6;
        this.A1 = i2;
        this.B1 = i2;
        this.C1 = zsb.G6;
        int i3 = zsb.y6;
        this.D1 = i3;
        this.E1 = i3;
        int i4 = zsb.Q5;
        this.F1 = i4;
        this.G1 = i4;
        this.I1 = true;
        this.H0 = vsbVar;
        F0();
        this.o0 = (byte) 75;
        this.a = i;
        this.m1 = m00.e(context, 2131232747);
        vgc y0 = y0(context);
        this.b = y0;
        y0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i1 = frameLayout;
        wgc wgcVar = new wgc(this, context, vsbVar);
        this.r1 = wgcVar;
        wgcVar.y = true;
        wgcVar.updateColors();
        wgcVar.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        frameLayout.addView(wgcVar, rxe.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        rm4 rm4Var = new rm4(context, null);
        this.q1 = rm4Var;
        rm4Var.setViewType(6);
        rm4Var.x = false;
        rm4Var.setUseHeaderOffset(true);
        w7b w7bVar = new w7b(context, rm4Var, 1, null);
        this.p1 = w7bVar;
        w7bVar.addView(rm4Var, 0, rxe.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = ue6.M0(2131747890, null);
        oua ouaVar = w7bVar.d;
        ouaVar.setText(M0);
        String M02 = ue6.M0(2131745527, null);
        t96 t96Var = w7bVar.e;
        t96Var.setText(M02);
        w7bVar.setVisibility(8);
        w7bVar.setAnimateLayoutChange(true);
        w7bVar.e(true, false);
        int i6 = this.C1;
        int i7 = this.D1;
        int i8 = this.A1;
        ouaVar.setTag(Integer.valueOf(i6));
        vsb vsbVar2 = w7bVar.n;
        xtb.X(ouaVar, i6, vsbVar2);
        t96Var.setTag(Integer.valueOf(i7));
        xtb.X(t96Var, i7, vsbVar2);
        w7bVar.H = i8;
        this.b.addView(w7bVar, rxe.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        y0a y0aVar = new y0a(this, context, vsbVar, (byte) 6);
        this.j1 = y0aVar;
        y0aVar.setOverScrollMode(2);
        y0aVar.setTag(13);
        y0aVar.setPadding(0, 0, 0, gl.M(48.0f));
        y0aVar.setClipToPadding(false);
        y0aVar.setHideIfEmpty(false);
        xtb.l(y0aVar, 20, this.z1, vsbVar);
        getContext();
        qf4 qf4Var = new qf4(gl.M(8.0f), 0, y0aVar);
        this.H1 = qf4Var;
        qf4Var.P = false;
        y0aVar.setLayoutManager(qf4Var);
        y0aVar.setHorizontalScrollBarEnabled(false);
        y0aVar.setVerticalScrollBarEnabled(false);
        this.b.addView(y0aVar, rxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        y0aVar.setOnScrollListener(new t5b(this, (byte) 8));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1(), 51);
        layoutParams.topMargin = gl.M(58.0f);
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, rxe.e(-1, 58, 51));
        C0(0.0f);
        y0aVar.setEmptyView(w7bVar);
        y0aVar.X1 = true;
        y0aVar.Y1 = false;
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
        this.o1.addListener(new z5a((byte) 14, this, z));
        this.o1.start();
    }

    public abstract void B0(String str);

    public final void C0(float f) {
        int i;
        this.u1 = f;
        this.v1 = gl.S0(f, 1.0f, zsb.v0(this.A1, this.H0), zsb.v0(this.B1, this.H0));
        this.m1.setColorFilter(new PorterDuffColorFilter(this.v1, PorterDuff.Mode.MULTIPLY));
        H(this.v1);
        int i2 = this.v1;
        this.F0 = i2;
        y0a y0aVar = this.j1;
        y0aVar.setGlowColor(i2);
        int S0 = gl.S0(f, 1.0f, zsb.w0(null, this.E1, false), zsb.w0(null, this.D1, false));
        int S02 = gl.S0(f, 1.0f, zsb.w0(null, this.G1, false), zsb.w0(null, this.F1, false));
        int childCount = y0aVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = y0aVar.getChildAt(i3);
            if (childAt instanceof te5) {
                ((te5) childAt).a(S0, S0);
            } else if (childAt instanceof ze5) {
                ze5 ze5Var = (ze5) childAt;
                if (this.n1.getTag() != null) {
                    i = this.F1;
                } else {
                    i = this.G1;
                }
                ze5Var.f(i, S02);
            }
        }
        this.b.invalidate();
        y0aVar.invalidate();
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
        this.j1.getViewTreeObserver().addOnPreDrawListener(new ema(this, i, (byte) 1));
    }

    public void G0() {
        int i;
        int i2;
        y0a y0aVar = this.j1;
        if (y0aVar.getChildCount() > 0) {
            vc9 L = y0aVar.L(0);
            if (L != null) {
                i = L.a.getTop() - gl.M(8.0f);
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
        gl.u1(this.r1.L);
        super.dismiss();
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        int i;
        if (this.h1 == null) {
            TextView textView = new TextView(getContext());
            this.h1 = textView;
            xtb.X(textView, zsb.j5, this.H0);
            this.h1.setTextSize(1, 20.0f);
            this.h1.setTypeface(gl.o());
            this.h1.setLines(1);
            this.h1.setMaxLines(1);
            this.h1.setSingleLine(true);
            TextView textView2 = this.h1;
            if (ue6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.h1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.h1;
            FrameLayout.LayoutParams d = rxe.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.i1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.r1.getLayoutParams()).topMargin = gl.M(30.0f);
            frameLayout.getLayoutParams().height = gl.M(94.0f);
        }
        this.h1.setText(charSequence);
    }

    public vgc y0(Context context) {
        return new vgc(this, context);
    }

    public abstract void z0(MotionEvent motionEvent, l7 l7Var);

    public void F0() {
    }
}
