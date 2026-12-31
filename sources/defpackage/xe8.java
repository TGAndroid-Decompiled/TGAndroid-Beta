package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class xe8 extends e {
    public static final rh3 H = new rh3((byte) 2);
    public final pe8 a;
    public final pe8 b;
    public t7 c;
    public jw3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final we8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public xe8(HashMap hashMap, ArrayList arrayList, int i, boolean z, wu1 wu1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new we8[2];
        this.a = new pe8(0, null, hashMap, arrayList, i, z, wu1Var, false);
        this.b = new pe8(1, null, hashMap, arrayList, i, z, wu1Var, false);
    }

    public static a j0(xe8 xe8Var) {
        return xe8Var.actionBar;
    }

    public static a k0(xe8 xe8Var) {
        return xe8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        pe8 pe8Var = this.a;
        if (pe8Var != null) {
            pe8Var.addThemeColorKeys(hashSet);
        }
        pe8 pe8Var2 = this.b;
        if (pe8Var2 != null) {
            pe8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        we8[] we8VarArr;
        View view;
        bwe.h(ave.b5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = ave.d5;
        bwe.l(aVar, 5, i, null);
        boolean z = true;
        bwe.l(this.actionBar, 1, i, null);
        bwe.l(this.actionBar, 3, ave.C5, null);
        this.actionBar.setBackButtonImage(2131231249);
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(pm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 26));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.y().a(0, 2131232517);
        a.O();
        a.L = new n30(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(rf6.M0(2131745290, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        bwe.X(searchField, i, null);
        bwe.v(searchField, i, null);
        bwe.D(searchField, ave.Ge, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = ave.S9;
        int i3 = ave.T9;
        scrollSlidingTextTabStrip2.P = i2;
        scrollSlidingTextTabStrip2.Q = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, g2i.e(-1, 44, 83));
        this.h.setDelegate(new ej4(this, (byte) 24));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        ve8 ve8Var = new ve8(this, context);
        this.fragmentView = ve8Var;
        ve8Var.setWillNotDraw(false);
        pe8 pe8Var = this.a;
        pe8Var.setParentFragment(this);
        jw3 jw3Var = pe8Var.h0;
        this.d = jw3Var;
        jw3Var.setSizeNotifierLayout(ve8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = pe8Var.g0;
                    } else {
                        view = pe8Var.f0;
                    }
                } else {
                    view = pe8Var.e0;
                }
            } else {
                view = pe8Var.d0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = pe8Var.d0;
        ju5 ju5Var = pe8Var.e0;
        wb wbVar = pe8Var.f0;
        View view2 = pe8Var.g0;
        jw3 jw3Var2 = pe8Var.h0;
        pe8 pe8Var2 = this.b;
        pe8Var2.d0 = frameLayout;
        pe8Var2.e0 = ju5Var;
        pe8Var2.h0 = jw3Var2;
        pe8Var2.f0 = wbVar;
        pe8Var2.g0 = view2;
        pe8Var2.u0 = false;
        pe8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            we8VarArr = this.n;
            if (i5 >= we8VarArr.length) {
                break;
            }
            we8 we8Var = new we8(this, context);
            we8VarArr[i5] = we8Var;
            float f2 = f;
            ve8Var.addView(we8Var, g2i.c(-1.0f, -1));
            if (i5 == 0) {
                we8 we8Var2 = we8VarArr[i5];
                we8Var2.a = pe8Var;
                we8Var2.d = pe8Var.O;
            } else if (i5 == 1) {
                we8 we8Var3 = we8VarArr[i5];
                we8Var3.a = pe8Var2;
                we8Var3.d = pe8Var2.O;
                we8Var3.setVisibility(8);
            }
            we8VarArr[i5].d.setScrollingTouchSlop(1);
            we8 we8Var4 = we8VarArr[i5];
            we8Var4.b = (FrameLayout) we8Var4.a.getFragmentView();
            we8VarArr[i5].d.setClipToPadding(false);
            we8 we8Var5 = we8VarArr[i5];
            we8Var5.c = we8Var5.a.getActionBar();
            we8 we8Var6 = we8VarArr[i5];
            we8Var6.addView(we8Var6.b, g2i.c(-1.0f, -1));
            we8 we8Var7 = we8VarArr[i5];
            we8Var7.addView(we8Var7.c, g2i.c(-2.0f, -1));
            we8VarArr[i5].c.setVisibility(8);
            we8VarArr[i5].d.setOnScrollListener(new ak1(this, we8VarArr[i5].d.getOnScrollListener(), (byte) 7));
            i5++;
            f = f2;
        }
        float f3 = f;
        ve8Var.addView(this.actionBar, g2i.c(-2.0f, -1));
        ve8Var.addView(pe8Var.d0, g2i.e(-1, 48, 83));
        ve8Var.addView(pe8Var.e0, g2i.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        ve8Var.addView(pe8Var.f0, g2i.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, rf6.M0(2131748912, null), null);
            this.h.a(1, rf6.M0(2131750348, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(pm.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                we8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        v0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (pm.B(ave.v0(null, ave.b5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b5));
        arrayList.add(new dwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ge));
        arrayList.add(new dwe(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.d5));
        int i = ave.S9;
        arrayList.add(new dwe(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.T9));
        arrayList.add(new dwe(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.C5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (cwe) null, i));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.e;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        pe8 pe8Var = this.a;
        if (pe8Var != null) {
            pe8Var.onConfigurationChanged(configuration);
        }
        pe8 pe8Var2 = this.b;
        if (pe8Var2 != null) {
            pe8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        pe8 pe8Var = this.a;
        if (pe8Var != null) {
            pe8Var.onFragmentDestroy();
        }
        pe8 pe8Var2 = this.b;
        if (pe8Var2 != null) {
            pe8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        pe8 pe8Var = this.a;
        if (pe8Var != null) {
            pe8Var.onPause();
        }
        pe8 pe8Var2 = this.b;
        if (pe8Var2 != null) {
            pe8Var2.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        t7 t7Var = this.c;
        if (t7Var != null) {
            t7Var.H(true);
            getParentActivity().getWindow().setSoftInputMode(32);
        }
        pe8 pe8Var = this.a;
        if (pe8Var != null) {
            pe8Var.onResume();
        }
        pe8 pe8Var2 = this.b;
        if (pe8Var2 != null) {
            pe8Var2.onResume();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        try {
            super.onThemeColorsChanged();
            t7 t7Var = this.c;
            boolean z = false;
            if (t7Var != null && t7Var.getSearchField() != null) {
                this.c.getSearchField().setCursorColor(ave.v0(null, ave.d5, false));
            }
            if (this.fragmentView != null) {
                if (pm.B(ave.v0(null, ave.b5, false)) >= 0.721f) {
                    z = true;
                }
                int systemUiVisibility = this.fragmentView.getSystemUiVisibility();
                if (z) {
                    i = systemUiVisibility | 8192;
                } else {
                    i = systemUiVisibility & (-8193);
                }
                if (i != systemUiVisibility) {
                    this.fragmentView.setSystemUiVisibility(i);
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            pe8 pe8Var = this.a;
            if (pe8Var != null && pe8Var.fragmentView != null) {
                pe8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        try {
            pe8 pe8Var2 = this.b;
            if (pe8Var2 != null && pe8Var2.fragmentView != null) {
                pe8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            qe4.g(e3, true);
        }
    }

    public final void t0(String str) {
        this.c.getSearchField().setText(str);
        this.c.getSearchField().setSelection(str.length());
        this.actionBar.H();
    }

    public final void u0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            we8[] we8VarArr = this.n;
            if (i < we8VarArr.length) {
                we8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void v0(boolean z) {
        we8[] we8VarArr;
        int i = 0;
        while (true) {
            we8VarArr = this.n;
            if (i >= we8VarArr.length) {
                break;
            }
            we8VarArr[i].d.I0();
            i++;
        }
        we8VarArr[z ? 1 : 0].d.getAdapter();
        we8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((l86) we8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }
}
