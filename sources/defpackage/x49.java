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
public final class x49 extends FrameLayout implements tw7 {
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final l61 H;
    public ArrayList I;
    public boolean J;
    public final mra a;
    public final int b;
    public final k0c c;
    public boolean d;
    public r8b e;
    public final za f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public x49(mra mraVar, int i, k0c k0cVar) {
        super(mraVar.getContext());
        this.n = bm.q.y;
        Context context = mraVar.getContext();
        this.a = mraVar;
        this.b = i;
        this.c = k0cVar;
        za zaVar = new za(context, i, new ys8(this, (byte) 6), new q49(this), new q49(this), k0cVar, mraVar);
        this.f = zaVar;
        zaVar.g3.r = false;
        zaVar.setSelectorType(9);
        zaVar.setSelectorDrawableColor(0);
        zaVar.setClipToPadding(false);
        zaVar.setClipChildren(false);
        addView(zaVar, n6f.e(-1, -1, 119));
        h();
        zaVar.l(new lk1(this, mraVar, (byte) 8));
        t49 t49Var = new t49(mraVar);
        t49Var.m = false;
        t49Var.C = false;
        t49Var.o(a73.h);
        t49Var.n(350L);
        zaVar.setItemAnimator(t49Var);
        new m16(new u49(this, mraVar)).h(zaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        if (mraVar.d == this.e) {
            this.y = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.E = null;
            this.r = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.s = linearLayout;
            linearLayout.setOrientation(1);
            this.r.addView(this.s, n6f.e(-2, -2, 17));
            mf0 mf0Var = new mf0(getContext());
            mf0Var.setImageDrawable(new cd9(2131624319, bm.M(120.0f), bm.M(120.0f)));
            this.s.addView(mf0Var, n6f.t(120, 120, 1, 0, 0, 0, 0));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 17.0f);
            this.w.setTypeface(bm.o());
            r1c.X(this.w, p0c.A6, k0cVar);
            this.w.setText(wi6.M0(2131746261, null));
            this.s.addView(this.w, n6f.t(-2, -2, 1, 0, 12, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.x = textView2;
            textView2.setTextSize(1, 14.0f);
            TextView textView3 = this.x;
            int i2 = p0c.xi;
            r1c.X(textView3, i2, k0cVar);
            this.x.setText(wi6.M0(2131746262, null));
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final x49 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view3) {
                    byte b = r2;
                    x49 x49Var = this.b;
                    switch (b) {
                        case 0:
                            r8b r8bVar = x49Var.e;
                            if (r8bVar != null) {
                                if (!r8bVar.e || r8bVar.g != 783) {
                                    r8bVar.g = 783;
                                    r8bVar.e = true;
                                    r8bVar.k(true);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            x49Var.a.a();
                            return;
                    }
                }
            });
            this.x.setPadding(bm.M(10.0f), bm.M(4.0f), bm.M(10.0f), bm.M(4.0f));
            r1c.R(this.x, p0c.W(p0c.p1(0.1f, p0c.u0(i2, k0cVar)), 4, 4), null, r1c.K(0.1f, i2), k0cVar);
            bdf.a(this.x);
            this.s.addView(this.x, n6f.t(-2, -2, 1, 0, 8, 0, 0));
            addView(this.r, n6f.e(-1, -1, 119));
            zaVar.setEmptyView(this.r);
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
        this.y.addView(this.E, n6f.e(-2, -2, 17));
        TextView textView4 = new TextView(getContext());
        this.F = textView4;
        textView4.setTextSize(1, 20.0f);
        this.F.setTypeface(bm.o());
        r1c.X(this.F, p0c.A6, k0cVar);
        this.F.setText(wi6.M0(2131750157, null));
        this.E.addView(this.F, n6f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView5 = new TextView(getContext());
        this.G = textView5;
        textView5.setTextSize(1, 14.0f);
        r1c.X(this.G, p0c.s6, k0cVar);
        this.G.setText(wi6.M0(2131750158, null));
        this.E.addView(this.G, n6f.t(-2, -2, 1, 0, 10, 0, 0));
        l61 l61Var = new l61(k0cVar, getContext(), true);
        this.H = l61Var;
        l61Var.i(wi6.M0(2131750159, null), false, true);
        this.E.addView(this.H, n6f.t(200, 44, 1, 0, 19, 0, 12));
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final x49 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                x49 x49Var = this.b;
                switch (b) {
                    case 0:
                        r8b r8bVar = x49Var.e;
                        if (r8bVar != null) {
                            if (!r8bVar.e || r8bVar.g != 783) {
                                r8bVar.g = 783;
                                r8bVar.e = true;
                                r8bVar.k(true);
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        x49Var.a.a();
                        return;
                }
            }
        });
        addView(this.y, n6f.d(-1, -1.0f, 119, 0.0f, -12.0f, 0.0f, 0.0f));
        zaVar.setEmptyView(this.y);
        LinearLayout linearLayout3 = this.E;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(mraVar.e.h() ? 0 : 8);
        }
    }

    public static void a(x49 x49Var, boolean z) {
        x49Var.setReordering(z);
    }

    public void setReordering(boolean z) {
        za zaVar;
        ArrayList arrayList;
        if (this.h != z) {
            this.h = z;
            if (z) {
                r8b r8bVar = this.e;
                if (r8bVar != null) {
                    arrayList = new ArrayList(r8bVar.l);
                } else {
                    arrayList = null;
                }
                this.I = arrayList;
            }
            mra mraVar = this.a;
            boolean h = mraVar.h();
            kua kuaVar = mraVar.b0;
            kuaVar.setReorderSaveShown(h);
            kuaVar.L1(true);
            kuaVar.W0();
            int i = 0;
            while (true) {
                zaVar = this.f;
                if (i >= zaVar.getChildCount()) {
                    break;
                }
                View childAt = zaVar.getChildAt(i);
                if (childAt instanceof u35) {
                    ((u35) childAt).e(z, true);
                }
                i++;
            }
            jmc jmcVar = zaVar.g3;
            if (jmcVar != null) {
                jmcVar.T();
            }
        }
    }

    public final void b() {
        e59 e59Var;
        if (!this.h) {
            return;
        }
        r8b r8bVar = this.e;
        if (r8bVar != null && r8bVar.l(this.I)) {
            r8b r8bVar2 = this.e;
            ArrayList arrayList = this.I;
            ArrayList arrayList2 = r8bVar2.l;
            r8bVar2.q = null;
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
                        } else if (a9b.h(savedStarGift, (TL_stars.SavedStarGift) arrayList3.get(i2))) {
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
            mra mraVar = this.a;
            if (z) {
                mraVar.e.o(this.e.d);
                mraVar.f(true);
            }
            e eVar = mraVar.a;
            if ((eVar instanceof ProfileActivity) && (e59Var = ((ProfileActivity) eVar).w0) != null) {
                e59Var.c();
            }
            jmc jmcVar = this.f.g3;
            if (jmcVar != null) {
                jmcVar.O(true);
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
        if (i == xw7.M3 && objArr[1] == this.e) {
            g(true);
            if (this.e != null && isAttachedToWindow()) {
                za zaVar = this.f;
                if (zaVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < zaVar.getChildCount(); i3++) {
                        if (!(zaVar.getChildAt(i3) instanceof po4)) {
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
        r8b r8bVar = this.e;
        if (r8bVar != null) {
            ArrayList arrayList = this.I;
            r8bVar.q = null;
            if (arrayList == null || r8bVar.l(arrayList)) {
                r8bVar.q();
            }
        }
        this.I = null;
        setReordering(false);
    }

    public final void g(boolean z) {
        jmc jmcVar;
        za zaVar = this.f;
        if (zaVar != null && (jmcVar = zaVar.g3) != null) {
            boolean canScrollVertically = zaVar.canScrollVertically(-1);
            jmcVar.O(z);
            if (!canScrollVertically) {
                zaVar.B0(0);
            }
        }
    }

    public float getTabsHeight() {
        za zaVar = this.f;
        float y = zaVar.getY();
        for (int i = 0; i < zaVar.getChildCount(); i++) {
            View childAt = zaVar.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (childAt instanceof u35) {
                if (U == 0) {
                    return Math.max(0.0f, childAt.getY() + y);
                }
            } else if (U == 0) {
                return Math.max(0.0f, (childAt.getAlpha() * childAt.getHeight()) + childAt.getY() + y);
            }
        }
        return 0.0f;
    }

    public final void h() {
        boolean z;
        mra mraVar = this.a;
        if (mraVar.N == 0) {
            z = true;
        } else {
            z = false;
        }
        setClipChildren(z);
        za zaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -mraVar.N;
        if (i != i2 || marginLayoutParams.bottomMargin != (-mraVar.O)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -mraVar.O;
            zaVar.setLayoutParams(marginLayoutParams);
        }
        zaVar.setPadding(bm.M(9.0f), mraVar.N + mraVar.M, bm.M(9.0f), bm.M(86.0f) + mraVar.O);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.b).b(this, xw7.M3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.b).n(this, xw7.M3);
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
        za zaVar = this.f;
        boolean canScrollVertically = zaVar.canScrollVertically(-1);
        zaVar.g3.O(true);
        if (!canScrollVertically) {
            zaVar.B0(0);
        }
        this.a.s();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(bm.B1(i, bm.M(150.0f), bm.M(220.0f)));
        float V1 = bm.V1(0.6f, 1.0f, l);
        LinearLayout linearLayout = this.s;
        if (linearLayout != null) {
            linearLayout.setAlpha(l);
            this.s.setScaleX(V1);
            this.s.setScaleY(V1);
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            frameLayout.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
        LinearLayout linearLayout2 = this.E;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(l);
            this.E.setScaleX(V1);
            this.E.setScaleY(V1);
        }
        FrameLayout frameLayout2 = this.y;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
    }
}
