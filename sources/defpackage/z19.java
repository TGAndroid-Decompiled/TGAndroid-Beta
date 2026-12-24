package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class z19 extends i01 implements f38 {
    public static final int H1 = 0;
    public int A1;
    public float B1;
    public final x29 C1;
    public int D1;
    public int E1;
    public int F1;
    public p40 G1;
    public final e k1;
    public final q19 l1;
    public final ArrayList m1;
    public float n1;
    public float o1;
    public boolean p1;
    public final v19 q1;
    public final wga r1;
    public int s1;
    public final FrameLayout t1;
    public boolean u1;
    public final q0c v1;
    public final byte w1;
    public final boolean x1;
    public boolean y1;
    public int z1;

    public z19(e eVar, Context context, int i, boolean z, int i2, boolean z2, x29 x29Var, h8c h8cVar) {
        super(1, h8cVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        this.D1 = 255;
        this.k1 = eVar;
        this.C1 = x29Var;
        H(l8c.b5);
        this.w1 = i2;
        this.x1 = z2;
        this.v1 = r0c.h(cn.z2(null, 2131624227));
        if6 if6Var = new if6((byte) 13, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.z0(i, arrayList);
        } else {
            PremiumPreviewFragment.y0(i, arrayList, false);
            PremiumPreviewFragment.y0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new w29(40, 2131231225, xo6.M0(2131750760, null), xo6.M0(2131750759, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.m1.size()) {
                if (((w29) this.m1.get(i3)).a == i2) {
                    break;
                }
                i3++;
            } else {
                i3 = 0;
                break;
            }
        }
        if (z2) {
            this.m1.clear();
            this.m1.add((w29) this.m1.get(i3));
            i3 = 0;
        }
        w29 w29Var = (w29) this.m1.get(i3);
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        c29 c29Var = new c29(l8c.Jk, l8c.Kk, l8c.Lk, -1, null);
        c29Var.o = 1.1f;
        c29Var.p = 1.5f;
        c29Var.q = -0.2f;
        c29Var.m = true;
        wga wgaVar = new wga(this, getContext(), c29Var, (byte) 23);
        this.r1 = wgaVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.t1 = frameLayout;
        frameLayout.setContentDescription(xo6.M0(2131751964, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232111);
        int M = cn.M(12.0f);
        int p = or2.p(-1, 40);
        int p2 = or2.p(-1, 100);
        imageView.setBackground(l8c.h0(M, M, M, M, p, p2, p2));
        frameLayout.addView(imageView, mgf.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final z19 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z19 z19Var = this.b;
                switch (b) {
                    case 0:
                        z19Var.dismiss();
                        return;
                    default:
                        z19Var.dismiss();
                        return;
                }
            }
        });
        if6Var.addView(wgaVar, mgf.t(-1, -2, 1, 0, 16, 0, 0));
        v19 v19Var = new v19(this, getContext());
        this.q1 = v19Var;
        v19Var.setOverScrollMode(2);
        v19Var.setOffscreenPageLimit(0);
        v19Var.setAdapter(new tn5(this, (byte) 2));
        this.z1 = i3;
        v19Var.setCurrentItem(i3);
        if6Var.addView(v19Var, mgf.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        if6Var.addView(frameLayout, mgf.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        uz0 uz0Var = new uz0(getContext(), v19Var, this.m1.size());
        v19Var.b(new w19(this, uz0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(if6Var);
        linearLayout.setOrientation(1);
        int i4 = l8c.P8;
        int i5 = l8c.J9;
        uz0Var.n = i4;
        uz0Var.r = i5;
        if (!z2) {
            linearLayout.addView(uz0Var, mgf.t(this.m1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        q19 q19Var = new q19(h8cVar, getContext(), true);
        this.l1 = q19Var;
        q19Var.y.setOnClickListener(new jc3(this, eVar, z2, w29Var, (byte) 6));
        q19Var.r.setOnClickListener(new View.OnClickListener(this) {
            public final z19 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z19 z19Var = this.b;
                switch (b) {
                    case 0:
                        z19Var.dismiss();
                        return;
                    default:
                        z19Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(q19Var, mgf.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        n9c.h(l8c.b5, h8cVar, frameLayout2);
        linearLayout.addView(frameLayout2, mgf.r(-1, 68, 80));
        if (i2 == 40) {
            q19Var.c(meb.k2(xo6.M0(2131743334, null)), true, false);
        } else if (hwc.h(i).p()) {
            q19Var.c(xo6.M0(2131747393, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.Q = scrollView;
        x57.e0(i).r1();
        A0();
        this.V0 = (byte) 83;
        x19 x19Var = new x19(this, getContext(), scrollView, getContext().getDrawable(2131231246).mutate());
        this.b = x19Var;
        int i6 = this.v0;
        x19Var.setPadding(i6, this.u0 - 1, i6, 0);
    }

    @Override
    public final boolean A() {
        int i = 0;
        while (true) {
            v19 v19Var = this.q1;
            if (i >= v19Var.getChildCount()) {
                return true;
            }
            y19 y19Var = (y19) v19Var.getChildAt(i);
            if (y19Var.a == this.z1) {
                ViewGroup viewGroup = y19Var.f;
                if (viewGroup instanceof hj0) {
                    return !((hj0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        boolean z = this.y1;
        q19 q19Var = this.l1;
        if (z) {
            q19Var.n.setText(xo6.M0(2131754938, null));
        } else if (this.x1) {
            byte b = this.w1;
            if (b == 4) {
                q19Var.n.setText(xo6.M0(2131743305, null));
                q19Var.setIcon(2131624327);
            } else if (b == 10) {
                q19Var.n.setText(xo6.M0(2131743306, null));
                q19Var.setIcon(2131624327);
            } else {
                q19Var.n.setText(xo6.M0(2131754938, null));
            }
        } else {
            q19Var.n.setText(PremiumPreviewFragment.A0(this.a, this.C1));
        }
    }

    public final void B0() {
        this.y1 = true;
        q19 q19Var = this.l1;
        q19Var.w = false;
        q19Var.d(true);
        A0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != j38.s5 && i != j38.p5) {
            if (i == j38.o5) {
                boolean p = hwc.h(this.a).p();
                q19 q19Var = this.l1;
                if (p) {
                    q19Var.c(xo6.M0(2131747393, null), false, true);
                    return;
                }
                q19Var.w = false;
                q19Var.d(true);
                return;
            }
            return;
        }
        A0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        j38.e().n(this, j38.s5);
        j38.f(this.a).n(this, j38.p5);
        j38.f(this.a).n(this, j38.o5);
        j38.e().k(j38.m1, 16);
    }

    @Override
    public final boolean f0() {
        v19 v19Var = this.q1;
        if (v19Var.getChildCount() > 0) {
            y19 y19Var = (y19) v19Var.getChildAt(0);
            ViewGroup viewGroup = y19Var.f;
            if (viewGroup instanceof m19) {
                m19 m19Var = (m19) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(y19Var.getMeasuredWidth(), 0.0f);
                m19Var.setOffset(y19Var.getMeasuredWidth());
                this.u1 = true;
                ofFloat.addUpdateListener(new xg0(m19Var, (byte) 10));
                ofFloat.addListener(new fh8((Object) this, (Object) m19Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(m93.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j38.e().b(this, j38.s5);
        j38.f(this.a).b(this, j38.p5);
        j38.f(this.a).b(this, j38.o5);
        p40 p40Var = new p40((byte) 4, getContext(), this);
        this.G1 = p40Var;
        n9c.h(l8c.b5, this.K0, p40Var);
        n9c.l(this.G1, 5, l8c.A6, this.K0);
        n9c.l(this.G1, 3, l8c.t8, this.K0);
        p40 p40Var2 = this.G1;
        int i = l8c.s8;
        n9c.l(p40Var2, 1, i, this.K0);
        n9c.b(this.G1, i, this.K0, true);
        this.G1.setCastShadows(true);
        this.G1.setExtraHeight(cn.M(2.0f));
        this.G1.setBackButtonImage(2131231249);
        this.G1.setActionBarMenuOnItemClick(new b56(this, (byte) 27));
        this.b.addView(this.G1, mgf.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.G1.getLayoutParams()).topMargin = (-this.u0) - cn.M(2.0f);
        cn.X3(this.G1, false, 1.0f, true, false);
        int i2 = this.z1;
        ArrayList arrayList = this.m1;
        if (((w29) arrayList.get(i2)).a == 14) {
            this.G1.setTitle(xo6.M0(2131743251, null));
            this.G1.requestLayout();
        } else if (((w29) arrayList.get(this.z1)).a == 28) {
            this.G1.setTitle(xo6.M0(2131743698, null));
            this.G1.requestLayout();
        } else {
            byte b = ((w29) arrayList.get(this.z1)).a;
            p40 p40Var3 = this.G1;
            if (b == 40) {
                p40Var3.setTitle(xo6.M0(2131750760, null));
                this.G1.requestLayout();
                return;
            }
            p40Var3.setTitle(xo6.M0(2131751272, null));
            this.G1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        j38.e().k(j38.l1, 16);
    }

    public final void z0() {
        v19 v19Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            v19Var = this.q1;
            if (i4 >= v19Var.getChildCount()) {
                break;
            }
            y19 y19Var = (y19) v19Var.getChildAt(i4);
            int i5 = y19Var.a;
            ViewGroup viewGroup = y19Var.f;
            if (i5 == this.z1 && (viewGroup instanceof hj0) && ((m2 = ((hj0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (y19Var.a == this.A1 && (viewGroup instanceof hj0) && ((m = ((hj0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.E1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.B1;
            i6 = Math.min(i6, (int) rl4.z(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.B1;
            i6 = Math.min(i6, (int) rl4.z(1.0f, f3, this.E1, i3 * f3));
        }
        FrameLayout frameLayout = this.t1;
        frameLayout.setAlpha(1.0f - this.o1);
        if (this.n1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.p1;
        wga wgaVar = this.r1;
        if (z2) {
            i = wgaVar.getMeasuredWidth();
        } else {
            i = -wgaVar.getMeasuredWidth();
        }
        wgaVar.setTranslationX(i * this.o1);
        if (i6 != this.F1) {
            this.F1 = i6;
            for (int i7 = 0; i7 < v19Var.getChildCount(); i7++) {
                if (!((y19) v19Var.getChildAt(i7)).h) {
                    v19Var.getChildAt(i7).setTranslationY(this.F1);
                }
            }
            wgaVar.setTranslationY(this.F1);
            frameLayout.setTranslationY(this.F1);
            this.b.invalidate();
            int i8 = this.F1;
            if (this.w1 == 40) {
                f = 5.0f;
            } else {
                f = 30.0f;
            }
            if (i8 < cn.M(f)) {
                z = true;
            }
            cn.X3(this.G1, z, 1.0f, true, true);
        }
    }

    public z19(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public z19(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public z19(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.x29 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z19.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, x29):void");
    }

    public z19(int i, h8c h8cVar, Context context) {
        this(null, context, hwc.w0, false, i, true, null, h8cVar);
    }
}
