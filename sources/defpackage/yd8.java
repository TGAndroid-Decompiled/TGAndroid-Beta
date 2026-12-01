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
public final class yd8 extends e {
    public static final dh3 E = new dh3((byte) 2);
    public final qd8 a;
    public final qd8 b;
    public r7 c;
    public tv3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final xd8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public yd8(HashMap hashMap, ArrayList arrayList, int i, boolean z, ov1 ov1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new xd8[2];
        this.a = new qd8(0, null, hashMap, arrayList, i, z, ov1Var, false);
        this.b = new qd8(1, null, hashMap, arrayList, i, z, ov1Var, false);
    }

    public static a b0(yd8 yd8Var) {
        return yd8Var.actionBar;
    }

    public static a c0(yd8 yd8Var) {
        return yd8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        qd8 qd8Var = this.a;
        if (qd8Var != null) {
            qd8Var.addThemeColorKeys(hashSet);
        }
        qd8 qd8Var2 = this.b;
        if (qd8Var2 != null) {
            qd8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        xd8[] xd8VarArr;
        View view;
        xtb.h(zsb.h5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = zsb.j5;
        xtb.l(aVar, 5, i, null);
        boolean z = true;
        xtb.l(this.actionBar, 1, i, null);
        xtb.l(this.actionBar, 3, zsb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(gl.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 21));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.x().a(0, 2131232505);
        a.N();
        a.I = new b20(this, (byte) 18);
        this.c = a;
        a.setSearchFieldHint(ue6.M0(2131745481, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        xtb.X(searchField, i, null);
        xtb.v(searchField, i, null);
        xtb.D(searchField, zsb.Me, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = zsb.Y9;
        int i3 = zsb.Z9;
        scrollSlidingTextTabStrip2.M = i2;
        scrollSlidingTextTabStrip2.N = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, rxe.e(-1, 44, 83));
        this.h.setDelegate(new eo3(this, (byte) 25));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        wd8 wd8Var = new wd8(this, context);
        this.fragmentView = wd8Var;
        wd8Var.setWillNotDraw(false);
        qd8 qd8Var = this.a;
        qd8Var.setParentFragment(this);
        tv3 tv3Var = qd8Var.e0;
        this.d = tv3Var;
        tv3Var.setSizeNotifierLayout(wd8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = qd8Var.d0;
                    } else {
                        view = qd8Var.c0;
                    }
                } else {
                    view = qd8Var.b0;
                }
            } else {
                view = qd8Var.a0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = qd8Var.a0;
        f56 f56Var = qd8Var.b0;
        sb sbVar = qd8Var.c0;
        View view2 = qd8Var.d0;
        tv3 tv3Var2 = qd8Var.e0;
        qd8 qd8Var2 = this.b;
        qd8Var2.a0 = frameLayout;
        qd8Var2.b0 = f56Var;
        qd8Var2.e0 = tv3Var2;
        qd8Var2.c0 = sbVar;
        qd8Var2.d0 = view2;
        qd8Var2.r0 = false;
        qd8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            xd8VarArr = this.n;
            if (i5 >= xd8VarArr.length) {
                break;
            }
            xd8 xd8Var = new xd8(this, context);
            xd8VarArr[i5] = xd8Var;
            float f2 = f;
            wd8Var.addView(xd8Var, rxe.c(-1.0f, -1));
            if (i5 == 0) {
                xd8 xd8Var2 = xd8VarArr[i5];
                xd8Var2.a = qd8Var;
                xd8Var2.d = qd8Var.L;
            } else if (i5 == 1) {
                xd8 xd8Var3 = xd8VarArr[i5];
                xd8Var3.a = qd8Var2;
                xd8Var3.d = qd8Var2.L;
                xd8Var3.setVisibility(8);
            }
            xd8VarArr[i5].d.setScrollingTouchSlop(1);
            xd8 xd8Var4 = xd8VarArr[i5];
            xd8Var4.b = (FrameLayout) xd8Var4.a.getFragmentView();
            xd8VarArr[i5].d.setClipToPadding(false);
            xd8 xd8Var5 = xd8VarArr[i5];
            xd8Var5.c = xd8Var5.a.getActionBar();
            xd8 xd8Var6 = xd8VarArr[i5];
            xd8Var6.addView(xd8Var6.b, rxe.c(-1.0f, -1));
            xd8 xd8Var7 = xd8VarArr[i5];
            xd8Var7.addView(xd8Var7.c, rxe.c(-2.0f, -1));
            xd8VarArr[i5].c.setVisibility(8);
            xd8VarArr[i5].d.setOnScrollListener(new pj1(this, xd8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        wd8Var.addView(this.actionBar, rxe.c(-2.0f, -1));
        wd8Var.addView(qd8Var.a0, rxe.e(-1, 48, 83));
        wd8Var.addView(qd8Var.b0, rxe.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        wd8Var.addView(qd8Var.c0, rxe.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, ue6.M0(2131749016, null), null);
            this.h.a(1, ue6.M0(2131750421, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(gl.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                xd8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        n0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (gl.B(zsb.w0(null, zsb.h5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ztb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.h5));
        arrayList.add(new ztb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Me));
        arrayList.add(new ztb(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.j5));
        int i = zsb.Y9;
        arrayList.add(new ztb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ytb) null, i));
        arrayList.add(new ztb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Z9));
        arrayList.add(new ztb(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.I5));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (ytb) null, i));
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
        this.actionBar.H();
    }

    public final void m0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            xd8[] xd8VarArr = this.n;
            if (i < xd8VarArr.length) {
                xd8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void n0(boolean z) {
        xd8[] xd8VarArr;
        int i = 0;
        while (true) {
            xd8VarArr = this.n;
            if (i >= xd8VarArr.length) {
                break;
            }
            xd8VarArr[i].d.G0();
            i++;
        }
        xd8VarArr[z ? 1 : 0].d.getAdapter();
        xd8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((a86) xd8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        qd8 qd8Var = this.a;
        if (qd8Var != null) {
            qd8Var.onConfigurationChanged(configuration);
        }
        qd8 qd8Var2 = this.b;
        if (qd8Var2 != null) {
            qd8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        qd8 qd8Var = this.a;
        if (qd8Var != null) {
            qd8Var.onFragmentDestroy();
        }
        qd8 qd8Var2 = this.b;
        if (qd8Var2 != null) {
            qd8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        qd8 qd8Var = this.a;
        if (qd8Var != null) {
            qd8Var.onPause();
        }
        qd8 qd8Var2 = this.b;
        if (qd8Var2 != null) {
            qd8Var2.onPause();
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
        qd8 qd8Var = this.a;
        if (qd8Var != null) {
            qd8Var.onResume();
        }
        qd8 qd8Var2 = this.b;
        if (qd8Var2 != null) {
            qd8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(zsb.w0(null, zsb.j5, false));
            }
            if (this.fragmentView != null) {
                if (gl.B(zsb.w0(null, zsb.h5, false)) >= 0.721f) {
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
            zd4.g(e, true);
        }
        try {
            qd8 qd8Var = this.a;
            if (qd8Var != null && qd8Var.fragmentView != null) {
                qd8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
        try {
            qd8 qd8Var2 = this.b;
            if (qd8Var2 != null && qd8Var2.fragmentView != null) {
                qd8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            zd4.g(e3, true);
        }
    }
}
