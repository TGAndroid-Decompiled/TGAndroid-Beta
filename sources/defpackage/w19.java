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
public final class w19 extends d01 implements a38 {
    public static final int H1 = 0;
    public int A1;
    public float B1;
    public final t29 C1;
    public int D1;
    public int E1;
    public int F1;
    public n40 G1;
    public final e k1;
    public final n19 l1;
    public final ArrayList m1;
    public float n1;
    public float o1;
    public boolean p1;
    public final s19 q1;
    public final pga r1;
    public int s1;
    public final FrameLayout t1;
    public boolean u1;
    public final j0c v1;
    public final byte w1;
    public final boolean x1;
    public boolean y1;
    public int z1;

    public w19(e eVar, Context context, int i, boolean z, int i2, boolean z2, t29 t29Var, krd krdVar) {
        super(1, krdVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        this.D1 = 255;
        this.k1 = eVar;
        this.C1 = t29Var;
        G(ord.b5);
        this.w1 = i2;
        this.x1 = z2;
        this.v1 = k0c.h(an.z2(null, 2131624227));
        af6 af6Var = new af6((byte) 13, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.z0(i, arrayList);
        } else {
            PremiumPreviewFragment.y0(i, arrayList, false);
            PremiumPreviewFragment.y0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new s29(40, 2131231225, qo6.M0(2131750760, null), qo6.M0(2131750759, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.m1.size()) {
                if (((s29) this.m1.get(i3)).a == i2) {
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
            this.m1.add((s29) this.m1.get(i3));
            i3 = 0;
        }
        s29 s29Var = (s29) this.m1.get(i3);
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        z19 z19Var = new z19(ord.Jk, ord.Kk, ord.Lk, -1, null);
        z19Var.o = 1.1f;
        z19Var.p = 1.5f;
        z19Var.q = -0.2f;
        z19Var.m = true;
        pga pgaVar = new pga(this, getContext(), z19Var, (byte) 23);
        this.r1 = pgaVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.t1 = frameLayout;
        frameLayout.setContentDescription(qo6.M0(2131751964, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232111);
        int M = an.M(12.0f);
        int p = gr2.p(-1, 40);
        int p2 = gr2.p(-1, 100);
        imageView.setBackground(ord.h0(M, M, M, M, p, p2, p2));
        frameLayout.addView(imageView, tzg.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final w19 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                w19 w19Var = this.b;
                switch (b) {
                    case 0:
                        w19Var.dismiss();
                        return;
                    default:
                        w19Var.dismiss();
                        return;
                }
            }
        });
        af6Var.addView(pgaVar, tzg.t(-1, -2, 1, 0, 16, 0, 0));
        s19 s19Var = new s19(this, getContext());
        this.q1 = s19Var;
        s19Var.setOverScrollMode(2);
        s19Var.setOffscreenPageLimit(0);
        s19Var.setAdapter(new kn5(this, (byte) 2));
        this.z1 = i3;
        s19Var.setCurrentItem(i3);
        af6Var.addView(s19Var, tzg.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        af6Var.addView(frameLayout, tzg.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        pz0 pz0Var = new pz0(getContext(), s19Var, this.m1.size());
        s19Var.b(new t19(this, pz0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(af6Var);
        linearLayout.setOrientation(1);
        int i4 = ord.P8;
        int i5 = ord.J9;
        pz0Var.n = i4;
        pz0Var.r = i5;
        if (!z2) {
            linearLayout.addView(pz0Var, tzg.t(this.m1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        n19 n19Var = new n19(krdVar, getContext(), true);
        this.l1 = n19Var;
        n19Var.y.setOnClickListener(new bc3(this, eVar, z2, s29Var, (byte) 6));
        n19Var.r.setOnClickListener(new View.OnClickListener(this) {
            public final w19 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                w19 w19Var = this.b;
                switch (b) {
                    case 0:
                        w19Var.dismiss();
                        return;
                    default:
                        w19Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(n19Var, tzg.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        qsd.h(ord.b5, krdVar, frameLayout2);
        linearLayout.addView(frameLayout2, tzg.r(-1, 68, 80));
        if (i2 == 40) {
            n19Var.c(geb.k2(qo6.M0(2131743337, null)), true, false);
        } else if (mfe.h(i).p()) {
            n19Var.c(qo6.M0(2131747396, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.Q = scrollView;
        q57.e0(i).r1();
        A0();
        this.V0 = (byte) 83;
        u19 u19Var = new u19(this, getContext(), scrollView, getContext().getDrawable(2131231246).mutate());
        this.b = u19Var;
        int i6 = this.v0;
        u19Var.setPadding(i6, this.u0 - 1, i6, 0);
    }

    public final void A0() {
        boolean z = this.y1;
        n19 n19Var = this.l1;
        if (z) {
            n19Var.n.setText(qo6.M0(2131754938, null));
        } else if (this.x1) {
            byte b = this.w1;
            if (b == 4) {
                n19Var.n.setText(qo6.M0(2131743308, null));
                n19Var.setIcon(2131624327);
            } else if (b == 10) {
                n19Var.n.setText(qo6.M0(2131743309, null));
                n19Var.setIcon(2131624327);
            } else {
                n19Var.n.setText(qo6.M0(2131754938, null));
            }
        } else {
            n19Var.n.setText(PremiumPreviewFragment.A0(this.a, this.C1));
        }
    }

    public final void B0() {
        this.y1 = true;
        n19 n19Var = this.l1;
        n19Var.w = false;
        n19Var.d(true);
        A0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != e38.s5 && i != e38.p5) {
            if (i == e38.o5) {
                boolean p = mfe.h(this.a).p();
                n19 n19Var = this.l1;
                if (p) {
                    n19Var.c(qo6.M0(2131747396, null), false, true);
                    return;
                }
                n19Var.w = false;
                n19Var.d(true);
                return;
            }
            return;
        }
        A0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        e38.e().n(this, e38.s5);
        e38.f(this.a).n(this, e38.p5);
        e38.f(this.a).n(this, e38.o5);
        e38.e().k(e38.m1, 16);
    }

    @Override
    public final boolean g0() {
        s19 s19Var = this.q1;
        if (s19Var.getChildCount() > 0) {
            v19 v19Var = (v19) s19Var.getChildAt(0);
            ViewGroup viewGroup = v19Var.f;
            if (viewGroup instanceof j19) {
                j19 j19Var = (j19) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(v19Var.getMeasuredWidth(), 0.0f);
                j19Var.setOffset(v19Var.getMeasuredWidth());
                this.u1 = true;
                ofFloat.addUpdateListener(new ug0(j19Var, (byte) 10));
                ofFloat.addListener(new ah8((Object) this, (Object) j19Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(d93.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e38.e().b(this, e38.s5);
        e38.f(this.a).b(this, e38.p5);
        e38.f(this.a).b(this, e38.o5);
        n40 n40Var = new n40((byte) 4, getContext(), this);
        this.G1 = n40Var;
        qsd.h(ord.b5, this.K0, n40Var);
        qsd.l(this.G1, 5, ord.A6, this.K0);
        qsd.l(this.G1, 3, ord.t8, this.K0);
        n40 n40Var2 = this.G1;
        int i = ord.s8;
        qsd.l(n40Var2, 1, i, this.K0);
        qsd.b(this.G1, i, this.K0, true);
        this.G1.setCastShadows(true);
        this.G1.setExtraHeight(an.M(2.0f));
        this.G1.setBackButtonImage(2131231249);
        this.G1.setActionBarMenuOnItemClick(new t46(this, (byte) 27));
        this.b.addView(this.G1, tzg.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.G1.getLayoutParams()).topMargin = (-this.u0) - an.M(2.0f);
        an.Y3(this.G1, false, 1.0f, true, false);
        int i2 = this.z1;
        ArrayList arrayList = this.m1;
        if (((s29) arrayList.get(i2)).a == 14) {
            this.G1.setTitle(qo6.M0(2131743254, null));
            this.G1.requestLayout();
        } else if (((s29) arrayList.get(this.z1)).a == 28) {
            this.G1.setTitle(qo6.M0(2131743701, null));
            this.G1.requestLayout();
        } else {
            byte b = ((s29) arrayList.get(this.z1)).a;
            n40 n40Var3 = this.G1;
            if (b == 40) {
                n40Var3.setTitle(qo6.M0(2131750760, null));
                this.G1.requestLayout();
                return;
            }
            n40Var3.setTitle(qo6.M0(2131751272, null));
            this.G1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        e38.e().k(e38.l1, 16);
    }

    @Override
    public final boolean z() {
        int i = 0;
        while (true) {
            s19 s19Var = this.q1;
            if (i >= s19Var.getChildCount()) {
                return true;
            }
            v19 v19Var = (v19) s19Var.getChildAt(i);
            if (v19Var.a == this.z1) {
                ViewGroup viewGroup = v19Var.f;
                if (viewGroup instanceof ej0) {
                    return !((ej0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void z0() {
        s19 s19Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            s19Var = this.q1;
            if (i4 >= s19Var.getChildCount()) {
                break;
            }
            v19 v19Var = (v19) s19Var.getChildAt(i4);
            int i5 = v19Var.a;
            ViewGroup viewGroup = v19Var.f;
            if (i5 == this.z1 && (viewGroup instanceof ej0) && ((m2 = ((ej0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (v19Var.a == this.A1 && (viewGroup instanceof ej0) && ((m = ((ej0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.E1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.B1;
            i6 = Math.min(i6, (int) kl4.z(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.B1;
            i6 = Math.min(i6, (int) kl4.z(1.0f, f3, this.E1, i3 * f3));
        }
        FrameLayout frameLayout = this.t1;
        frameLayout.setAlpha(1.0f - this.o1);
        if (this.n1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.p1;
        pga pgaVar = this.r1;
        if (z2) {
            i = pgaVar.getMeasuredWidth();
        } else {
            i = -pgaVar.getMeasuredWidth();
        }
        pgaVar.setTranslationX(i * this.o1);
        if (i6 != this.F1) {
            this.F1 = i6;
            for (int i7 = 0; i7 < s19Var.getChildCount(); i7++) {
                if (!((v19) s19Var.getChildAt(i7)).h) {
                    s19Var.getChildAt(i7).setTranslationY(this.F1);
                }
            }
            pgaVar.setTranslationY(this.F1);
            frameLayout.setTranslationY(this.F1);
            this.b.invalidate();
            int i8 = this.F1;
            if (this.w1 == 40) {
                f = 5.0f;
            } else {
                f = 30.0f;
            }
            if (i8 < an.M(f)) {
                z = true;
            }
            an.Y3(this.G1, z, 1.0f, true, true);
        }
    }

    public w19(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public w19(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public w19(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.t29 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w19.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, t29):void");
    }

    public w19(int i, krd krdVar, Context context) {
        this(null, context, mfe.w0, false, i, true, null, krdVar);
    }
}
