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
public abstract class zec extends my0 {
    public boolean A1;
    public boolean B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public int H1;
    public int I1;
    public int J1;
    public int K1;
    public final we4 L1;
    public final boolean M1;
    public TextView l1;
    public final FrameLayout m1;
    public final az9 n1;
    public t99 o1;
    public t99 p1;
    public final Drawable q1;
    public final View r1;
    public AnimatorSet s1;
    public final v5b t1;
    public final xl4 u1;
    public final yec v1;
    public final RectF w1;
    public int x1;
    public float y1;
    public int z1;

    static {
        new qn("colorProgress", (byte) 19);
    }

    public zec(int i, wqb wqbVar, Context context) {
        super(1, wqbVar, context, false);
        this.w1 = new RectF();
        this.A1 = true;
        this.B1 = true;
        this.C1 = brb.zj;
        this.D1 = brb.i6;
        int i2 = brb.d6;
        this.E1 = i2;
        this.F1 = i2;
        this.G1 = brb.G6;
        int i3 = brb.y6;
        this.H1 = i3;
        this.I1 = i3;
        int i4 = brb.Q5;
        this.J1 = i4;
        this.K1 = i4;
        this.M1 = true;
        this.J0 = wqbVar;
        L0();
        this.q0 = (byte) 75;
        this.a = i;
        this.q1 = b10.e(context, 2131232745);
        xec E0 = E0(context);
        this.b = E0;
        E0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.u0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m1 = frameLayout;
        yec yecVar = new yec(this, context, wqbVar);
        this.v1 = yecVar;
        yecVar.y = true;
        yecVar.updateColors();
        yecVar.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        frameLayout.addView(yecVar, dve.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        xl4 xl4Var = new xl4(context, null);
        this.u1 = xl4Var;
        xl4Var.setViewType(6);
        xl4Var.x = false;
        xl4Var.setUseHeaderOffset(true);
        v5b v5bVar = new v5b(context, xl4Var, 1, null);
        this.t1 = v5bVar;
        v5bVar.addView(xl4Var, 0, dve.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = nd6.M0(2131747866, null);
        osa osaVar = v5bVar.d;
        osaVar.setText(M0);
        String M02 = nd6.M0(2131745503, null);
        n86 n86Var = v5bVar.e;
        n86Var.setText(M02);
        v5bVar.setVisibility(8);
        v5bVar.setAnimateLayoutChange(true);
        v5bVar.e(true, false);
        int i6 = this.G1;
        int i7 = this.H1;
        int i8 = this.E1;
        osaVar.setTag(Integer.valueOf(i6));
        wqb wqbVar2 = v5bVar.n;
        asb.X(osaVar, i6, wqbVar2);
        n86Var.setTag(Integer.valueOf(i7));
        asb.X(n86Var, i7, wqbVar2);
        v5bVar.H = i8;
        this.b.addView(v5bVar, dve.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        az9 az9Var = new az9(this, context, wqbVar, (byte) 6);
        this.n1 = az9Var;
        az9Var.setOverScrollMode(2);
        az9Var.setTag(13);
        az9Var.setPadding(0, 0, 0, hm.L(48.0f));
        az9Var.setClipToPadding(false);
        az9Var.setHideIfEmpty(false);
        asb.l(az9Var, 20, this.D1, wqbVar);
        getContext();
        we4 we4Var = new we4(hm.L(8.0f), 0, az9Var);
        this.L1 = we4Var;
        we4Var.P = false;
        az9Var.setLayoutManager(we4Var);
        az9Var.setHorizontalScrollBarEnabled(false);
        az9Var.setVerticalScrollBarEnabled(false);
        this.b.addView(az9Var, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        az9Var.setOnScrollListener(new c7b(this, (byte) 7));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, hm.e1(), 51);
        layoutParams.topMargin = hm.L(58.0f);
        View view = new View(context);
        this.r1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, dve.e(-1, 58, 51));
        I0(0.0f);
        az9Var.setEmptyView(v5bVar);
        az9Var.X1 = true;
        az9Var.Y1 = false;
    }

    @Override
    public final boolean D() {
        return false;
    }

    public xec E0(Context context) {
        return new xec(this, context);
    }

    public abstract void F0(MotionEvent motionEvent, l7 l7Var);

    public final void G0(boolean z) {
        Integer num;
        float f;
        View view = this.r1;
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
        AnimatorSet animatorSet = this.s1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.s1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.s1.setDuration(150L);
        this.s1.addListener(new b4a((byte) 14, this, z));
        this.s1.start();
    }

    public abstract void H0(String str);

    public final void I0(float f) {
        int i;
        this.y1 = f;
        this.z1 = hm.R0(f, 1.0f, brb.v0(this.E1, this.J0), brb.v0(this.F1, this.J0));
        this.q1.setColorFilter(new PorterDuffColorFilter(this.z1, PorterDuff.Mode.MULTIPLY));
        K(this.z1);
        int i2 = this.z1;
        this.H0 = i2;
        az9 az9Var = this.n1;
        az9Var.setGlowColor(i2);
        int R0 = hm.R0(f, 1.0f, brb.w0(null, this.I1, false), brb.w0(null, this.H1, false));
        int R02 = hm.R0(f, 1.0f, brb.w0(null, this.K1, false), brb.w0(null, this.J1, false));
        int childCount = az9Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = az9Var.getChildAt(i3);
            if (childAt instanceof nd5) {
                ((nd5) childAt).a(R0, R0);
            } else if (childAt instanceof td5) {
                td5 td5Var = (td5) childAt;
                if (this.r1.getTag() != null) {
                    i = this.J1;
                } else {
                    i = this.K1;
                }
                td5Var.f(i, R02);
            }
        }
        this.b.invalidate();
        az9Var.invalidate();
        this.c.invalidate();
    }

    public void J0(int i) {
        this.n1.setTopGlowOffset(i);
        float f = i;
        this.m1.setTranslationY(f);
        this.t1.setTranslationY(f);
        this.b.invalidate();
    }

    public final void K0(int i) {
        if (!isShowing()) {
            return;
        }
        this.n1.getViewTreeObserver().addOnPreDrawListener(new cka(this, i, (byte) 1));
    }

    public void M0() {
        int i;
        int i2;
        az9 az9Var = this.n1;
        if (az9Var.getChildCount() > 0) {
            xa9 L = az9Var.L(0);
            if (L != null) {
                i = L.a.getTop() - hm.L(8.0f);
            } else {
                i = 0;
            }
            if (i > 0 && L != null && L.b() == 0) {
                i2 = i;
            } else {
                i2 = 0;
            }
            if (i >= 0 && L != null && L.b() == 0) {
                G0(false);
            } else {
                G0(true);
                i = i2;
            }
            if (this.x1 != i) {
                this.x1 = i;
                J0(i);
            }
        }
    }

    @Override
    public void dismiss() {
        hm.t1(this.v1.L);
        super.dismiss();
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        int i;
        if (this.l1 == null) {
            TextView textView = new TextView(getContext());
            this.l1 = textView;
            asb.X(textView, brb.j5, this.J0);
            this.l1.setTextSize(1, 20.0f);
            this.l1.setTypeface(hm.o());
            this.l1.setLines(1);
            this.l1.setMaxLines(1);
            this.l1.setSingleLine(true);
            TextView textView2 = this.l1;
            if (nd6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.l1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.l1;
            FrameLayout.LayoutParams d = dve.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.m1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.v1.getLayoutParams()).topMargin = hm.L(30.0f);
            frameLayout.getLayoutParams().height = hm.L(94.0f);
        }
        this.l1.setText(charSequence);
    }

    public void L0() {
    }
}
