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
public final class zj8 extends e {
    public static final si3 E = new si3((byte) 2);
    public final rj8 a;
    public final rj8 b;
    public t7 c;
    public nx3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final yj8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public zj8(HashMap hashMap, ArrayList arrayList, int i, boolean z, zv1 zv1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new yj8[2];
        this.a = new rj8(0, null, hashMap, arrayList, i, z, zv1Var, false);
        this.b = new rj8(1, null, hashMap, arrayList, i, z, zv1Var, false);
    }

    public static a c0(zj8 zj8Var) {
        return zj8Var.actionBar;
    }

    public static a d0(zj8 zj8Var) {
        return zj8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        rj8 rj8Var = this.a;
        if (rj8Var != null) {
            rj8Var.addThemeColorKeys(hashSet);
        }
        rj8 rj8Var2 = this.b;
        if (rj8Var2 != null) {
            rj8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        yj8[] yj8VarArr;
        View view;
        r1c.h(p0c.b5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = p0c.d5;
        r1c.l(aVar, 5, i, null);
        boolean z = true;
        r1c.l(this.actionBar, 1, i, null);
        r1c.l(this.actionBar, 3, p0c.C5, null);
        this.actionBar.setBackButtonImage(2131231248);
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(bm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 22));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.w().a(0, 2131232516);
        a.N();
        a.I = new y20(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(wi6.M0(2131745351, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        r1c.X(searchField, i, null);
        r1c.v(searchField, i, null);
        r1c.D(searchField, p0c.Ge, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = p0c.S9;
        int i3 = p0c.T9;
        scrollSlidingTextTabStrip2.M = i2;
        scrollSlidingTextTabStrip2.N = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, n6f.e(-1, 44, 83));
        this.h.setDelegate(new en4(this, (byte) 21));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        xj8 xj8Var = new xj8(this, context);
        this.fragmentView = xj8Var;
        xj8Var.setWillNotDraw(false);
        rj8 rj8Var = this.a;
        rj8Var.setParentFragment(this);
        nx3 nx3Var = rj8Var.e0;
        this.d = nx3Var;
        nx3Var.setSizeNotifierLayout(xj8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = rj8Var.d0;
                    } else {
                        view = rj8Var.c0;
                    }
                } else {
                    view = rj8Var.b0;
                }
            } else {
                view = rj8Var.a0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = rj8Var.a0;
        bm6 bm6Var = rj8Var.b0;
        wb wbVar = rj8Var.c0;
        View view2 = rj8Var.d0;
        nx3 nx3Var2 = rj8Var.e0;
        rj8 rj8Var2 = this.b;
        rj8Var2.a0 = frameLayout;
        rj8Var2.b0 = bm6Var;
        rj8Var2.e0 = nx3Var2;
        rj8Var2.c0 = wbVar;
        rj8Var2.d0 = view2;
        rj8Var2.r0 = false;
        rj8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            yj8VarArr = this.n;
            if (i5 >= yj8VarArr.length) {
                break;
            }
            yj8 yj8Var = new yj8(this, context);
            yj8VarArr[i5] = yj8Var;
            float f2 = f;
            xj8Var.addView(yj8Var, n6f.c(-1.0f, -1));
            if (i5 == 0) {
                yj8 yj8Var2 = yj8VarArr[i5];
                yj8Var2.a = rj8Var;
                yj8Var2.d = rj8Var.L;
            } else if (i5 == 1) {
                yj8 yj8Var3 = yj8VarArr[i5];
                yj8Var3.a = rj8Var2;
                yj8Var3.d = rj8Var2.L;
                yj8Var3.setVisibility(8);
            }
            yj8VarArr[i5].d.setScrollingTouchSlop(1);
            yj8 yj8Var4 = yj8VarArr[i5];
            yj8Var4.b = (FrameLayout) yj8Var4.a.getFragmentView();
            yj8VarArr[i5].d.setClipToPadding(false);
            yj8 yj8Var5 = yj8VarArr[i5];
            yj8Var5.c = yj8Var5.a.getActionBar();
            yj8 yj8Var6 = yj8VarArr[i5];
            yj8Var6.addView(yj8Var6.b, n6f.c(-1.0f, -1));
            yj8 yj8Var7 = yj8VarArr[i5];
            yj8Var7.addView(yj8Var7.c, n6f.c(-2.0f, -1));
            yj8VarArr[i5].c.setVisibility(8);
            yj8VarArr[i5].d.setOnScrollListener(new lk1(this, yj8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        xj8Var.addView(this.actionBar, n6f.c(-2.0f, -1));
        xj8Var.addView(rj8Var.a0, n6f.e(-1, 48, 83));
        xj8Var.addView(rj8Var.b0, n6f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        xj8Var.addView(rj8Var.c0, n6f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, wi6.M0(2131748942, null), null);
            this.h.a(1, wi6.M0(2131750382, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(bm.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                yj8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        p0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (bm.B(p0c.v0(null, p0c.b5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b5));
        arrayList.add(new t1c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ge));
        arrayList.add(new t1c(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.d5));
        int i = p0c.S9;
        arrayList.add(new t1c(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.T9));
        arrayList.add(new t1c(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.C5));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (s1c) null, i));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.e;
    }

    public final void m0(String str) {
        this.c.getSearchField().setText(str);
        this.c.getSearchField().setSelection(str.length());
        this.actionBar.G();
    }

    public final void n0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            yj8[] yj8VarArr = this.n;
            if (i < yj8VarArr.length) {
                yj8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        rj8 rj8Var = this.a;
        if (rj8Var != null) {
            rj8Var.onConfigurationChanged(configuration);
        }
        rj8 rj8Var2 = this.b;
        if (rj8Var2 != null) {
            rj8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        rj8 rj8Var = this.a;
        if (rj8Var != null) {
            rj8Var.onFragmentDestroy();
        }
        rj8 rj8Var2 = this.b;
        if (rj8Var2 != null) {
            rj8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        rj8 rj8Var = this.a;
        if (rj8Var != null) {
            rj8Var.onPause();
        }
        rj8 rj8Var2 = this.b;
        if (rj8Var2 != null) {
            rj8Var2.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        t7 t7Var = this.c;
        if (t7Var != null) {
            t7Var.G(true);
            getParentActivity().getWindow().setSoftInputMode(32);
        }
        rj8 rj8Var = this.a;
        if (rj8Var != null) {
            rj8Var.onResume();
        }
        rj8 rj8Var2 = this.b;
        if (rj8Var2 != null) {
            rj8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(p0c.v0(null, p0c.d5, false));
            }
            if (this.fragmentView != null) {
                if (bm.B(p0c.v0(null, p0c.b5, false)) >= 0.721f) {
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
            zf4.g(e, true);
        }
        try {
            rj8 rj8Var = this.a;
            if (rj8Var != null && rj8Var.fragmentView != null) {
                rj8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
        try {
            rj8 rj8Var2 = this.b;
            if (rj8Var2 != null && rj8Var2.fragmentView != null) {
                rj8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            zf4.g(e3, true);
        }
    }

    public final void p0(boolean z) {
        yj8[] yj8VarArr;
        int i = 0;
        while (true) {
            yj8VarArr = this.n;
            if (i >= yj8VarArr.length) {
                break;
            }
            yj8VarArr[i].d.I0();
            i++;
        }
        yj8VarArr[z ? 1 : 0].d.getAdapter();
        yj8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((cc6) yj8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }
}
