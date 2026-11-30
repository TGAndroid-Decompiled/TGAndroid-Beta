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
public final class yc8 extends e {
    public static final kg3 E = new kg3((byte) 2);
    public final qc8 a;
    public final qc8 b;
    public r7 c;
    public vu3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final xc8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public yc8(HashMap hashMap, ArrayList arrayList, int i, boolean z, cv1 cv1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new xc8[2];
        this.a = new qc8(0, null, hashMap, arrayList, i, z, cv1Var, false);
        this.b = new qc8(1, null, hashMap, arrayList, i, z, cv1Var, false);
    }

    public static a b0(yc8 yc8Var) {
        return yc8Var.actionBar;
    }

    public static a c0(yc8 yc8Var) {
        return yc8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        qc8 qc8Var = this.a;
        if (qc8Var != null) {
            qc8Var.addThemeColorKeys(hashSet);
        }
        qc8 qc8Var2 = this.b;
        if (qc8Var2 != null) {
            qc8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        xc8[] xc8VarArr;
        View view;
        vsb.h(xrb.h5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = xrb.j5;
        vsb.l(aVar, 5, i, null);
        boolean z = true;
        vsb.l(this.actionBar, 1, i, null);
        vsb.l(this.actionBar, 3, xrb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(hl.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new co5(this, (byte) 22));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.t().a(0, 2131232505);
        a.N();
        a.I = new q10(this, (byte) 18);
        this.c = a;
        a.setSearchFieldHint(xd6.M0(2131745481, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        vsb.X(searchField, i, null);
        vsb.v(searchField, i, null);
        vsb.D(searchField, xrb.Me, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = xrb.Y9;
        int i3 = xrb.Z9;
        scrollSlidingTextTabStrip2.M = i2;
        scrollSlidingTextTabStrip2.N = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, rwe.e(-1, 44, 83));
        this.h.setDelegate(new h44(this, (byte) 24));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        wc8 wc8Var = new wc8(this, context);
        this.fragmentView = wc8Var;
        wc8Var.setWillNotDraw(false);
        qc8 qc8Var = this.a;
        qc8Var.setParentFragment(this);
        vu3 vu3Var = qc8Var.e0;
        this.d = vu3Var;
        vu3Var.setSizeNotifierLayout(wc8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = qc8Var.d0;
                    } else {
                        view = qc8Var.c0;
                    }
                } else {
                    view = qc8Var.b0;
                }
            } else {
                view = qc8Var.a0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = qc8Var.a0;
        i46 i46Var = qc8Var.b0;
        tb tbVar = qc8Var.c0;
        View view2 = qc8Var.d0;
        vu3 vu3Var2 = qc8Var.e0;
        qc8 qc8Var2 = this.b;
        qc8Var2.a0 = frameLayout;
        qc8Var2.b0 = i46Var;
        qc8Var2.e0 = vu3Var2;
        qc8Var2.c0 = tbVar;
        qc8Var2.d0 = view2;
        qc8Var2.r0 = false;
        qc8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            xc8VarArr = this.n;
            if (i5 >= xc8VarArr.length) {
                break;
            }
            xc8 xc8Var = new xc8(this, context);
            xc8VarArr[i5] = xc8Var;
            float f2 = f;
            wc8Var.addView(xc8Var, rwe.c(-1.0f, -1));
            if (i5 == 0) {
                xc8 xc8Var2 = xc8VarArr[i5];
                xc8Var2.c = qc8Var;
                xc8Var2.f = qc8Var.L;
            } else if (i5 == 1) {
                xc8 xc8Var3 = xc8VarArr[i5];
                xc8Var3.c = qc8Var2;
                xc8Var3.f = qc8Var2.L;
                xc8Var3.setVisibility(8);
            }
            ((ra9) xc8VarArr[i5].f).setScrollingTouchSlop(1);
            xc8 xc8Var4 = xc8VarArr[i5];
            xc8Var4.d = (FrameLayout) ((qc8) xc8Var4.c).getFragmentView();
            ((ra9) xc8VarArr[i5].f).setClipToPadding(false);
            xc8 xc8Var5 = xc8VarArr[i5];
            xc8Var5.e = ((qc8) xc8Var5.c).getActionBar();
            xc8 xc8Var6 = xc8VarArr[i5];
            xc8Var6.addView((FrameLayout) xc8Var6.d, rwe.c(-1.0f, -1));
            xc8 xc8Var7 = xc8VarArr[i5];
            xc8Var7.addView((a) xc8Var7.e, rwe.c(-2.0f, -1));
            ((a) xc8VarArr[i5].e).setVisibility(8);
            ((ra9) xc8VarArr[i5].f).setOnScrollListener(new dj1(this, ((ra9) xc8VarArr[i5].f).getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        wc8Var.addView(this.actionBar, rwe.c(-2.0f, -1));
        wc8Var.addView(qc8Var.a0, rwe.e(-1, 48, 83));
        wc8Var.addView(qc8Var.b0, rwe.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        wc8Var.addView(qc8Var.c0, rwe.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, xd6.M0(2131749016, null), null);
            this.h.a(1, xd6.M0(2131750421, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(hl.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                xc8VarArr[0].b = currentTabId;
            }
            this.h.c();
        }
        n0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (hl.B(xrb.w0(null, xrb.h5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h5));
        arrayList.add(new xsb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Me));
        arrayList.add(new xsb(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.j5));
        int i = xrb.Y9;
        arrayList.add(new xsb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Z9));
        arrayList.add(new xsb(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.I5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (wsb) null, i));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.e;
    }

    public final void l0(String str) {
        this.c.getSearchField().setText(str);
        this.c.getSearchField().setSelection(str.length());
        this.actionBar.D();
    }

    public final void m0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            xc8[] xc8VarArr = this.n;
            if (i < xc8VarArr.length) {
                ((ra9) xc8VarArr[i].f).setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void n0(boolean z) {
        xc8[] xc8VarArr;
        int i = 0;
        while (true) {
            xc8VarArr = this.n;
            if (i >= xc8VarArr.length) {
                break;
            }
            ((ra9) xc8VarArr[i].f).F0();
            i++;
        }
        ((ra9) xc8VarArr[z ? 1 : 0].f).getAdapter();
        ((ra9) xc8VarArr[z ? 1 : 0].f).setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((e76) ((ra9) xc8VarArr[z ? 1 : 0].f).getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        qc8 qc8Var = this.a;
        if (qc8Var != null) {
            qc8Var.onConfigurationChanged(configuration);
        }
        qc8 qc8Var2 = this.b;
        if (qc8Var2 != null) {
            qc8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        qc8 qc8Var = this.a;
        if (qc8Var != null) {
            qc8Var.onFragmentDestroy();
        }
        qc8 qc8Var2 = this.b;
        if (qc8Var2 != null) {
            qc8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        qc8 qc8Var = this.a;
        if (qc8Var != null) {
            qc8Var.onPause();
        }
        qc8 qc8Var2 = this.b;
        if (qc8Var2 != null) {
            qc8Var2.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        r7 r7Var = this.c;
        if (r7Var != null) {
            r7Var.G(true);
            getParentActivity().getWindow().setSoftInputMode(32);
        }
        qc8 qc8Var = this.a;
        if (qc8Var != null) {
            qc8Var.onResume();
        }
        qc8 qc8Var2 = this.b;
        if (qc8Var2 != null) {
            qc8Var2.onResume();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        try {
            super.onThemeColorsChanged();
            r7 r7Var = this.c;
            boolean z = false;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.c.getSearchField().setCursorColor(xrb.w0(null, xrb.j5, false));
            }
            if (this.fragmentView != null) {
                if (hl.B(xrb.w0(null, xrb.h5, false)) >= 0.721f) {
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
            ed4.g(e, true);
        }
        try {
            qc8 qc8Var = this.a;
            if (qc8Var != null && qc8Var.fragmentView != null) {
                qc8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
        try {
            qc8 qc8Var2 = this.b;
            if (qc8Var2 != null && qc8Var2.fragmentView != null) {
                qc8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            ed4.g(e3, true);
        }
    }
}
