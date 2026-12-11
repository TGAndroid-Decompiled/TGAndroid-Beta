package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class z19 extends FrameLayout implements nu7 {
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final l61 H;
    public ArrayList I;
    public boolean J;
    public final aoa a;
    public final int b;
    public final ewb c;
    public boolean d;
    public f5b e;
    public final ya f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public z19(aoa aoaVar, int i, ewb ewbVar) {
        super(aoaVar.getContext());
        this.n = am.q.y;
        Context context = aoaVar.getContext();
        this.a = aoaVar;
        this.b = i;
        this.c = ewbVar;
        ya yaVar = new ya(context, i, new cq8(this, (byte) 6), new s19(this), new s19(this), ewbVar, aoaVar);
        this.f = yaVar;
        yaVar.h3.r = false;
        yaVar.setSelectorType(9);
        yaVar.setSelectorDrawableColor(0);
        yaVar.setClipToPadding(false);
        yaVar.setClipChildren(false);
        addView(yaVar, b1f.e(-1, -1, 119));
        h();
        yaVar.j(new lk1(this, aoaVar, (byte) 8));
        v19 v19Var = new v19(aoaVar);
        v19Var.m = false;
        v19Var.C = false;
        v19Var.o(r63.h);
        v19Var.n(350L);
        yaVar.setItemAnimator(v19Var);
        new a06(new w19(this, aoaVar)).h(yaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        if (aoaVar.d == this.e) {
            this.y = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.E = null;
            this.r = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.s = linearLayout;
            linearLayout.setOrientation(1);
            this.r.addView(this.s, b1f.e(-2, -2, 17));
            lf0 lf0Var = new lf0(getContext());
            lf0Var.setImageDrawable(new z99(2131624318, am.M(120.0f), am.M(120.0f)));
            this.s.addView(lf0Var, b1f.t(120, 120, 1, 0, 0, 0, 0));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 17.0f);
            this.w.setTypeface(am.o());
            hxb.X(this.w, jwb.G6, ewbVar);
            this.w.setText(jh6.M0(2131746327, null));
            this.s.addView(this.w, b1f.t(-2, -2, 1, 0, 12, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.x = textView2;
            textView2.setTextSize(1, 14.0f);
            TextView textView3 = this.x;
            int i2 = jwb.Di;
            hxb.X(textView3, i2, ewbVar);
            this.x.setText(jh6.M0(2131746328, null));
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final z19 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view3) {
                    byte b = r2;
                    z19 z19Var = this.b;
                    switch (b) {
                        case 0:
                            f5b f5bVar = z19Var.e;
                            if (f5bVar != null) {
                                if (!f5bVar.e || f5bVar.g != 783) {
                                    f5bVar.g = 783;
                                    f5bVar.e = true;
                                    f5bVar.k(true);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            z19Var.a.a();
                            return;
                    }
                }
            });
            this.x.setPadding(am.M(10.0f), am.M(4.0f), am.M(10.0f), am.M(4.0f));
            hxb.R(this.x, jwb.Y(jwb.r1(0.1f, jwb.w0(i2, ewbVar)), 4, 4), null, hxb.K(0.1f, i2), ewbVar);
            n7f.a(this.x);
            this.s.addView(this.x, b1f.t(-2, -2, 1, 0, 8, 0, 0));
            addView(this.r, b1f.e(-1, -1, 119));
            yaVar.setEmptyView(this.r);
            return;
        }
        this.r = null;
        this.w = null;
        this.x = null;
        this.s = null;
        this.y = new FrameLayout(getContext());
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.y.addView(this.E, b1f.e(-2, -2, 17));
        TextView textView4 = new TextView(getContext());
        this.F = textView4;
        textView4.setTextSize(1, 20.0f);
        this.F.setTypeface(am.o());
        hxb.X(this.F, jwb.G6, ewbVar);
        this.F.setText(jh6.M0(2131750198, null));
        this.E.addView(this.F, b1f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView5 = new TextView(getContext());
        this.G = textView5;
        textView5.setTextSize(1, 14.0f);
        hxb.X(this.G, jwb.y6, ewbVar);
        this.G.setText(jh6.M0(2131750199, null));
        this.E.addView(this.G, b1f.t(-2, -2, 1, 0, 10, 0, 0));
        l61 l61Var = new l61(ewbVar, getContext(), true);
        this.H = l61Var;
        l61Var.i(jh6.M0(2131750200, null), false, true);
        this.E.addView(this.H, b1f.t(200, 44, 1, 0, 19, 0, 12));
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final z19 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                z19 z19Var = this.b;
                switch (b) {
                    case 0:
                        f5b f5bVar = z19Var.e;
                        if (f5bVar != null) {
                            if (!f5bVar.e || f5bVar.g != 783) {
                                f5bVar.g = 783;
                                f5bVar.e = true;
                                f5bVar.k(true);
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        z19Var.a.a();
                        return;
                }
            }
        });
        addView(this.y, b1f.d(-1, -1.0f, 119, 0.0f, -12.0f, 0.0f, 0.0f));
        yaVar.setEmptyView(this.y);
        LinearLayout linearLayout3 = this.E;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(aoaVar.e.h() ? 0 : 8);
        }
    }

    public static void a(z19 z19Var, boolean z) {
        z19Var.setReordering(z);
    }

    public void setReordering(boolean z) {
        ya yaVar;
        ArrayList arrayList;
        if (this.h != z) {
            this.h = z;
            if (z) {
                f5b f5bVar = this.e;
                if (f5bVar != null) {
                    arrayList = new ArrayList(f5bVar.l);
                } else {
                    arrayList = null;
                }
                this.I = arrayList;
            }
            aoa aoaVar = this.a;
            boolean h = aoaVar.h();
            era eraVar = aoaVar.b0;
            eraVar.setReorderSaveShown(h);
            eraVar.L1(true);
            eraVar.U0();
            int i = 0;
            while (true) {
                yaVar = this.f;
                if (i >= yaVar.getChildCount()) {
                    break;
                }
                View childAt = yaVar.getChildAt(i);
                if (childAt instanceof u25) {
                    ((u25) childAt).e(z, true);
                }
                i++;
            }
            rhc rhcVar = yaVar.h3;
            if (rhcVar != null) {
                rhcVar.T();
            }
        }
    }

    public final void b() {
        f29 f29Var;
        if (!this.h) {
            return;
        }
        f5b f5bVar = this.e;
        if (f5bVar != null && f5bVar.l(this.I)) {
            f5b f5bVar2 = this.e;
            ArrayList arrayList = this.I;
            ArrayList arrayList2 = f5bVar2.l;
            f5bVar2.q = null;
            if (arrayList != null) {
                ArrayList arrayList3 = new ArrayList(arrayList2);
                ArrayList arrayList4 = new ArrayList(arrayList2.size());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList3.size()) {
                            break;
                        } else if (o5b.h(savedStarGift, (TL_stars.SavedStarGift) arrayList3.get(i2))) {
                            arrayList4.add((TL_stars.SavedStarGift) arrayList3.remove(i2));
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                arrayList4.addAll(arrayList3);
                arrayList2.clear();
                arrayList2.addAll(arrayList4);
            }
            boolean z = this.d;
            aoa aoaVar = this.a;
            if (z) {
                aoaVar.e.o(this.e.d);
                aoaVar.f(true);
            }
            e eVar = aoaVar.a;
            if ((eVar instanceof ProfileActivity) && (f29Var = ((ProfileActivity) eVar).w0) != null) {
                f29Var.c();
            }
            rhc rhcVar = this.f.h3;
            if (rhcVar != null) {
                rhcVar.O(true);
            }
        }
        this.I = null;
        setReordering(false);
    }

    public final void c() {
        setReordering(true);
    }

    public final void d() {
        setReordering(true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.J3 && objArr[1] == this.e) {
            g(true);
            if (this.e != null && isAttachedToWindow()) {
                ya yaVar = this.f;
                if (yaVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < yaVar.getChildCount(); i3++) {
                        if (!(yaVar.getChildAt(i3) instanceof ao4)) {
                        }
                    }
                    return;
                }
                this.e.a();
            }
        }
    }

    public final void e() {
        setReordering(true);
    }

    public final void f() {
        if (!this.h) {
            return;
        }
        f5b f5bVar = this.e;
        if (f5bVar != null) {
            ArrayList arrayList = this.I;
            f5bVar.q = null;
            if (arrayList == null || f5bVar.l(arrayList)) {
                f5bVar.q();
            }
        }
        this.I = null;
        setReordering(false);
    }

    public final void g(boolean z) {
        rhc rhcVar;
        ya yaVar = this.f;
        if (yaVar != null && (rhcVar = yaVar.h3) != null) {
            boolean canScrollVertically = yaVar.canScrollVertically(-1);
            rhcVar.O(z);
            if (!canScrollVertically) {
                yaVar.z0(0);
            }
        }
    }

    public float getTabsHeight() {
        ya yaVar = this.f;
        float y = yaVar.getY();
        for (int i = 0; i < yaVar.getChildCount(); i++) {
            View childAt = yaVar.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (childAt instanceof u25) {
                if (S == 0) {
                    return Math.max(0.0f, childAt.getY() + y);
                }
            } else if (S == 0) {
                return Math.max(0.0f, (childAt.getAlpha() * childAt.getHeight()) + childAt.getY() + y);
            }
        }
        return 0.0f;
    }

    public final void h() {
        boolean z;
        aoa aoaVar = this.a;
        if (aoaVar.N == 0) {
            z = true;
        } else {
            z = false;
        }
        setClipChildren(z);
        ya yaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) yaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -aoaVar.N;
        if (i != i2 || marginLayoutParams.bottomMargin != (-aoaVar.O)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -aoaVar.O;
            yaVar.setLayoutParams(marginLayoutParams);
        }
        yaVar.setPadding(am.M(9.0f), aoaVar.N + aoaVar.M, am.M(9.0f), am.M(86.0f) + aoaVar.O);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.b).b(this, ru7.J3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.b).n(this, ru7.J3);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setVisibleHeight(this.n);
    }

    public void setHasTabs(boolean z) {
        if (this.J == z) {
            return;
        }
        this.J = z;
        ya yaVar = this.f;
        boolean canScrollVertically = yaVar.canScrollVertically(-1);
        yaVar.h3.O(true);
        if (!canScrollVertically) {
            yaVar.z0(0);
        }
        this.a.s();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(am.A1(i, am.M(150.0f), am.M(220.0f)));
        float U1 = am.U1(0.6f, 1.0f, l);
        LinearLayout linearLayout = this.s;
        if (linearLayout != null) {
            linearLayout.setAlpha(l);
            this.s.setScaleX(U1);
            this.s.setScaleY(U1);
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            frameLayout.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
        LinearLayout linearLayout2 = this.E;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(l);
            this.E.setScaleX(U1);
            this.E.setScaleY(U1);
        }
        FrameLayout frameLayout2 = this.y;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
    }
}
