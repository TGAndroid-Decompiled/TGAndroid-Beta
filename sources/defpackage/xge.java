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
public abstract class xge extends d01 {
    public boolean A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public int H1;
    public int I1;
    public int J1;
    public final fm4 K1;
    public final boolean L1;
    public TextView k1;
    public final FrameLayout l1;
    public final tda m1;
    public no9 n1;
    public no9 o1;
    public final Drawable p1;
    public final View q1;
    public AnimatorSet r1;
    public final hmb s1;
    public final it4 t1;
    public final wge u1;
    public final RectF v1;
    public int w1;
    public float x1;
    public int y1;
    public boolean z1;

    static {
        new po("colorProgress", (byte) 20);
    }

    public xge(int i, krd krdVar, Context context) {
        super(1, krdVar, context, false);
        this.v1 = new RectF();
        this.z1 = true;
        this.A1 = true;
        this.B1 = ord.rj;
        this.C1 = ord.c6;
        int i2 = ord.X5;
        this.D1 = i2;
        this.E1 = i2;
        this.F1 = ord.A6;
        int i3 = ord.s6;
        this.G1 = i3;
        this.H1 = i3;
        int i4 = ord.K5;
        this.I1 = i4;
        this.J1 = i4;
        this.L1 = true;
        this.K0 = krdVar;
        G0();
        this.r0 = (byte) 75;
        this.a = i;
        this.p1 = w50.e(context, 2131232760);
        vge z0 = z0(context);
        this.b = z0;
        z0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.l1 = frameLayout;
        wge wgeVar = new wge(this, context, krdVar);
        this.u1 = wgeVar;
        wgeVar.y = true;
        wgeVar.updateColors();
        wgeVar.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        frameLayout.addView(wgeVar, tzg.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        it4 it4Var = new it4(context, null);
        this.t1 = it4Var;
        it4Var.setViewType(6);
        it4Var.x = false;
        it4Var.setUseHeaderOffset(true);
        hmb hmbVar = new hmb(context, it4Var, 1, null);
        this.s1 = hmbVar;
        hmbVar.addView(it4Var, 0, tzg.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = qo6.M0(2131747736, null);
        x8b x8bVar = hmbVar.d;
        x8bVar.setText(M0);
        String M02 = qo6.M0(2131745369, null);
        pj6 pj6Var = hmbVar.e;
        pj6Var.setText(M02);
        hmbVar.setVisibility(8);
        hmbVar.setAnimateLayoutChange(true);
        hmbVar.e(true, false);
        int i6 = this.F1;
        int i7 = this.G1;
        int i8 = this.D1;
        x8bVar.setTag(Integer.valueOf(i6));
        krd krdVar2 = hmbVar.n;
        qsd.X(x8bVar, i6, krdVar2);
        pj6Var.setTag(Integer.valueOf(i7));
        qsd.X(pj6Var, i7, krdVar2);
        hmbVar.K = i8;
        this.b.addView(hmbVar, tzg.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        tda tdaVar = new tda(this, context, krdVar, (byte) 7);
        this.m1 = tdaVar;
        tdaVar.setOverScrollMode(2);
        tdaVar.setTag(13);
        tdaVar.setPadding(0, 0, 0, an.M(48.0f));
        tdaVar.setClipToPadding(false);
        tdaVar.setHideIfEmpty(false);
        qsd.l(tdaVar, 20, this.C1, krdVar);
        getContext();
        fm4 fm4Var = new fm4(an.M(8.0f), 0, tdaVar);
        this.K1 = fm4Var;
        fm4Var.P = false;
        tdaVar.setLayoutManager(fm4Var);
        tdaVar.setHorizontalScrollBarEnabled(false);
        tdaVar.setVerticalScrollBarEnabled(false);
        this.b.addView(tdaVar, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        tdaVar.setOnScrollListener(new ncb(this, (byte) 13));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, an.i1(), 51);
        layoutParams.topMargin = an.M(58.0f);
        View view = new View(context);
        this.q1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, tzg.e(-1, 58, 51));
        D0(0.0f);
        tdaVar.setEmptyView(hmbVar);
        tdaVar.a2 = true;
        tdaVar.b2 = false;
    }

    public abstract void A0(MotionEvent motionEvent, n7 n7Var);

    public final void B0(boolean z) {
        Integer num;
        float f;
        View view = this.q1;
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
        AnimatorSet animatorSet = this.r1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.r1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.r1.setDuration(150L);
        this.r1.addListener(new sza((byte) 11, this, z));
        this.r1.start();
    }

    public abstract void C0(String str);

    public final void D0(float f) {
        int i;
        this.x1 = f;
        this.y1 = an.U0(f, 1.0f, ord.u0(this.D1, this.K0), ord.u0(this.E1, this.K0));
        this.p1.setColorFilter(new PorterDuffColorFilter(this.y1, PorterDuff.Mode.MULTIPLY));
        E(this.y1);
        int i2 = this.y1;
        this.I0 = i2;
        tda tdaVar = this.m1;
        tdaVar.setGlowColor(i2);
        int U0 = an.U0(f, 1.0f, ord.v0(null, this.H1, false), ord.v0(null, this.G1, false));
        int U02 = an.U0(f, 1.0f, ord.v0(null, this.J1, false), ord.v0(null, this.I1, false));
        int childCount = tdaVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = tdaVar.getChildAt(i3);
            if (childAt instanceof xn5) {
                ((xn5) childAt).a(U0, U0);
            } else if (childAt instanceof do5) {
                do5 do5Var = (do5) childAt;
                if (this.q1.getTag() != null) {
                    i = this.I1;
                } else {
                    i = this.J1;
                }
                do5Var.f(i, U02);
            }
        }
        this.b.invalidate();
        tdaVar.invalidate();
        this.c.invalidate();
    }

    public void E0(int i) {
        this.m1.setTopGlowOffset(i);
        float f = i;
        this.l1.setTranslationY(f);
        this.s1.setTranslationY(f);
        this.b.invalidate();
    }

    public final void F0(int i) {
        if (!isShowing()) {
            return;
        }
        this.m1.getViewTreeObserver().addOnPreDrawListener(new vza(this, i, (byte) 1));
    }

    public void H0() {
        int i;
        int i2;
        tda tdaVar = this.m1;
        if (tdaVar.getChildCount() > 0) {
            pp9 N = tdaVar.N(0);
            if (N != null) {
                i = N.a.getTop() - an.M(8.0f);
            } else {
                i = 0;
            }
            if (i > 0 && N != null && N.b() == 0) {
                i2 = i;
            } else {
                i2 = 0;
            }
            if (i >= 0 && N != null && N.b() == 0) {
                B0(false);
            } else {
                B0(true);
                i = i2;
            }
            if (this.w1 != i) {
                this.w1 = i;
                E0(i);
            }
        }
    }

    @Override
    public void dismiss() {
        an.x1(this.u1.O);
        super.dismiss();
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        int i;
        if (this.k1 == null) {
            TextView textView = new TextView(getContext());
            this.k1 = textView;
            qsd.X(textView, ord.d5, this.K0);
            this.k1.setTextSize(1, 20.0f);
            this.k1.setTypeface(an.o());
            this.k1.setLines(1);
            this.k1.setMaxLines(1);
            this.k1.setSingleLine(true);
            TextView textView2 = this.k1;
            if (qo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.k1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.k1;
            FrameLayout.LayoutParams d = tzg.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.l1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.u1.getLayoutParams()).topMargin = an.M(30.0f);
            frameLayout.getLayoutParams().height = an.M(94.0f);
        }
        this.k1.setText(charSequence);
    }

    @Override
    public final boolean z() {
        return false;
    }

    public vge z0(Context context) {
        return new vge(this, context);
    }

    public void G0() {
    }
}
