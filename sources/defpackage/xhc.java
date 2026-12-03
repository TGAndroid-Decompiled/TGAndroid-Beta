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
public abstract class xhc extends ky0 {
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public final lg4 H1;
    public final boolean I1;
    public TextView h1;
    public final FrameLayout i1;
    public final r1a j1;
    public kc9 k1;
    public kc9 l1;
    public final Drawable m1;
    public final View n1;
    public AnimatorSet o1;
    public final s8b p1;
    public final kn4 q1;
    public final whc r1;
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

    public xhc(int i, rtb rtbVar, Context context) {
        super(1, rtbVar, context, false);
        this.s1 = new RectF();
        this.w1 = true;
        this.x1 = true;
        this.y1 = wtb.zj;
        this.z1 = wtb.i6;
        int i2 = wtb.d6;
        this.A1 = i2;
        this.B1 = i2;
        this.C1 = wtb.G6;
        int i3 = wtb.y6;
        this.D1 = i3;
        this.E1 = i3;
        int i4 = wtb.Q5;
        this.F1 = i4;
        this.G1 = i4;
        this.I1 = true;
        this.H0 = rtbVar;
        F0();
        this.o0 = (byte) 75;
        this.a = i;
        this.m1 = z00.e(context, 2131232748);
        vhc y0 = y0(context);
        this.b = y0;
        y0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i1 = frameLayout;
        whc whcVar = new whc(this, context, rtbVar);
        this.r1 = whcVar;
        whcVar.y = true;
        whcVar.updateColors();
        whcVar.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        frameLayout.addView(whcVar, sye.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        kn4 kn4Var = new kn4(context, null);
        this.q1 = kn4Var;
        kn4Var.setViewType(6);
        kn4Var.x = false;
        kn4Var.setUseHeaderOffset(true);
        s8b s8bVar = new s8b(context, kn4Var, 1, null);
        this.p1 = s8bVar;
        s8bVar.addView(kn4Var, 0, sye.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = of6.M0(2131747885, null);
        kva kvaVar = s8bVar.d;
        kvaVar.setText(M0);
        String M02 = of6.M0(2131745522, null);
        ma6 ma6Var = s8bVar.e;
        ma6Var.setText(M02);
        s8bVar.setVisibility(8);
        s8bVar.setAnimateLayoutChange(true);
        s8bVar.e(true, false);
        int i6 = this.C1;
        int i7 = this.D1;
        int i8 = this.A1;
        kvaVar.setTag(Integer.valueOf(i6));
        rtb rtbVar2 = s8bVar.n;
        uub.X(kvaVar, i6, rtbVar2);
        ma6Var.setTag(Integer.valueOf(i7));
        uub.X(ma6Var, i7, rtbVar2);
        s8bVar.H = i8;
        this.b.addView(s8bVar, sye.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        r1a r1aVar = new r1a(this, context, rtbVar, (byte) 6);
        this.j1 = r1aVar;
        r1aVar.setOverScrollMode(2);
        r1aVar.setTag(13);
        r1aVar.setPadding(0, 0, 0, ol.M(48.0f));
        r1aVar.setClipToPadding(false);
        r1aVar.setHideIfEmpty(false);
        uub.l(r1aVar, 20, this.z1, rtbVar);
        getContext();
        lg4 lg4Var = new lg4(ol.M(8.0f), 0, r1aVar);
        this.H1 = lg4Var;
        lg4Var.P = false;
        r1aVar.setLayoutManager(lg4Var);
        r1aVar.setHorizontalScrollBarEnabled(false);
        r1aVar.setVerticalScrollBarEnabled(false);
        this.b.addView(r1aVar, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        r1aVar.setOnScrollListener(new p6b(this, (byte) 8));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ol.f1(), 51);
        layoutParams.topMargin = ol.M(58.0f);
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, sye.e(-1, 58, 51));
        C0(0.0f);
        r1aVar.setEmptyView(s8bVar);
        r1aVar.X1 = true;
        r1aVar.Y1 = false;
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
        this.o1.addListener(new s6a((byte) 14, this, z));
        this.o1.start();
    }

    public abstract void B0(String str);

    public final void C0(float f) {
        int i;
        this.u1 = f;
        this.v1 = ol.S0(f, 1.0f, wtb.v0(this.A1, this.H0), wtb.v0(this.B1, this.H0));
        this.m1.setColorFilter(new PorterDuffColorFilter(this.v1, PorterDuff.Mode.MULTIPLY));
        H(this.v1);
        int i2 = this.v1;
        this.F0 = i2;
        r1a r1aVar = this.j1;
        r1aVar.setGlowColor(i2);
        int S0 = ol.S0(f, 1.0f, wtb.w0(null, this.E1, false), wtb.w0(null, this.D1, false));
        int S02 = ol.S0(f, 1.0f, wtb.w0(null, this.G1, false), wtb.w0(null, this.F1, false));
        int childCount = r1aVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = r1aVar.getChildAt(i3);
            if (childAt instanceof nf5) {
                ((nf5) childAt).a(S0, S0);
            } else if (childAt instanceof tf5) {
                tf5 tf5Var = (tf5) childAt;
                if (this.n1.getTag() != null) {
                    i = this.F1;
                } else {
                    i = this.G1;
                }
                tf5Var.f(i, S02);
            }
        }
        this.b.invalidate();
        r1aVar.invalidate();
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
        this.j1.getViewTreeObserver().addOnPreDrawListener(new vma(this, i, (byte) 1));
    }

    public void G0() {
        int i;
        int i2;
        r1a r1aVar = this.j1;
        if (r1aVar.getChildCount() > 0) {
            od9 L = r1aVar.L(0);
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
            uub.X(textView, wtb.j5, this.H0);
            this.h1.setTextSize(1, 20.0f);
            this.h1.setTypeface(ol.o());
            this.h1.setLines(1);
            this.h1.setMaxLines(1);
            this.h1.setSingleLine(true);
            TextView textView2 = this.h1;
            if (of6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.h1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.h1;
            FrameLayout.LayoutParams d = sye.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.i1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.r1.getLayoutParams()).topMargin = ol.M(30.0f);
            frameLayout.getLayoutParams().height = ol.M(94.0f);
        }
        this.h1.setText(charSequence);
    }

    public vhc y0(Context context) {
        return new vhc(this, context);
    }

    @Override
    public final boolean z() {
        return false;
    }

    public abstract void z0(MotionEvent motionEvent, l7 l7Var);

    public void F0() {
    }
}
