package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.ContactsActivity;
public final class wi3 extends e {
    public static final ti3 y = new ti3((byte) 0);
    public nm3 a;
    public ContactsActivity b;
    public t7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public vi3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    public static a f0(wi3 wi3Var) {
        return wi3Var.actionBar;
    }

    public static a g0(wi3 wi3Var) {
        return wi3Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
        hashSet.add(Integer.valueOf(vxb.X5));
        nm3 nm3Var = this.a;
        if (nm3Var != null) {
            nm3Var.addThemeColorKeys(hashSet);
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        float f;
        FrameLayout simpleActionBar;
        ag9 ag9Var;
        tc9 tc9Var;
        ContactsActivity contactsActivity = this.b;
        nm3 nm3Var = this.a;
        vi3[] vi3VarArr = this.f;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setTitle(fi6.M0(2131753673, null));
        dr5 dr5Var = this.parentLayout;
        boolean z = false;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(bm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 12));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new y20(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(fi6.M0(2131745476, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, x2f.e(-1, 44, 83));
        this.e.setDelegate(new ui9(this));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        ui3 ui3Var = new ui3(this, context);
        this.fragmentView = ui3Var;
        ui3Var.setWillNotDraw(false);
        nm3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < vi3VarArr.length) {
            vi3 vi3Var = new vi3(this, context);
            vi3VarArr[i] = vi3Var;
            ui3Var.addView(vi3Var, x2f.c(-1.0f, -1));
            if (i == 0) {
                vi3 vi3Var2 = vi3VarArr[i];
                vi3Var2.a = nm3Var;
                f = f2;
                vi3Var2.d = nm3Var.f0[0].a;
                nm3Var.i3();
                ul3 ul3Var = nm3Var.D0;
                if (ul3Var != null) {
                    tc9Var = ul3Var.b0;
                } else {
                    tc9Var = null;
                }
                vi3Var2.e = tc9Var;
            } else {
                f = f2;
                if (i == 1) {
                    vi3 vi3Var3 = vi3VarArr[i];
                    vi3Var3.a = contactsActivity;
                    vi3Var3.d = contactsActivity.d;
                    vi3Var3.setVisibility(8);
                }
            }
            vi3VarArr[i].d.setScrollingTouchSlop(1);
            vi3 vi3Var4 = vi3VarArr[i];
            vi3Var4.b = (FrameLayout) vi3Var4.a.getFragmentView();
            vi3 vi3Var5 = vi3VarArr[i];
            if (vi3Var5.a.getActionBar() != null) {
                simpleActionBar = vi3VarArr[i].a.getActionBar();
            } else {
                simpleActionBar = vi3VarArr[i].a.getSimpleActionBar();
            }
            vi3Var5.c = simpleActionBar;
            vi3 vi3Var6 = vi3VarArr[i];
            vi3Var6.addView(vi3Var6.b, x2f.c(-1.0f, -1));
            bm.E2(vi3VarArr[i].c);
            vi3 vi3Var7 = vi3VarArr[i];
            vi3Var7.addView(vi3Var7.c, x2f.c(-2.0f, -1));
            vi3VarArr[i].c.setVisibility(8);
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    ag9Var = vi3VarArr[i].d;
                } else {
                    ag9Var = vi3VarArr[i].e;
                }
                if (ag9Var != null) {
                    ag9Var.setClipToPadding(false);
                    ag9Var.setOnScrollListener(new ok1(this, ag9Var.getOnScrollListener(), (byte) 3));
                }
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        ui3Var.addView(this.actionBar, x2f.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, fi6.M0(2131753676, null), null);
            this.e.a(1, fi6.M0(2131753675, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(bm.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                vi3VarArr[0].f = currentTabId;
            }
            this.e.c();
        }
        s0(false);
        if (this.e.getCurrentTabId() == this.e.getFirstTabId()) {
            z = true;
        }
        this.x = z;
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.C8));
        arrayList.add(new zyb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.D8));
        arrayList.add(new zyb(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.E8));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (yyb) null, vxb.F8));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.x;
    }

    @Override
    public final void onFragmentDestroy() {
        nm3 nm3Var = this.a;
        if (nm3Var != null) {
            nm3Var.onFragmentDestroy();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        nm3 nm3Var = this.a;
        if (nm3Var != null) {
            nm3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        nm3 nm3Var = this.a;
        if (nm3Var != null) {
            nm3Var.onResume();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onResume();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            nm3 nm3Var = this.a;
            if (nm3Var != null && nm3Var.fragmentView != null) {
                nm3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity != null && contactsActivity.fragmentView != null) {
                contactsActivity.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    public final void p0(TLRPC.User user) {
        if (ij7.K2(user)) {
            dk.t0(fi6.M0(2131751064, null), this);
        } else {
            ij7.s1(this.currentAccount).u(user.id);
            dk.t0(fi6.M0(2131743319, null), this);
        }
        finishFragment();
    }

    public final void q0(float f) {
        vi3[] vi3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < vi3VarArr.length; i++) {
            int i2 = (int) f;
            vi3VarArr[i].d.setPinnedSectionOffsetY(i2);
            tc9 tc9Var = vi3VarArr[i].e;
            if (tc9Var != null) {
                tc9Var.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void r0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fi6.M0(2131753678, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.V2(fi6.a0("AreYouSureBlockContact2", null, 2131754104, by2.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(fi6.M0(2131753679, null), new l92(this, user, (byte) 23));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                xyb.X(textView, vxb.k7, null);
            }
        }
    }

    public final void s0(boolean z) {
        ag9 ag9Var;
        vi3[] vi3VarArr = this.f;
        for (int i = 0; i < vi3VarArr.length; i++) {
            vi3VarArr[i].d.H0();
            tc9 tc9Var = vi3VarArr[i].e;
            if (tc9Var != null) {
                tc9Var.H0();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                ag9Var = vi3VarArr[z ? 1 : 0].d;
            } else {
                ag9Var = vi3VarArr[z ? 1 : 0].e;
            }
            if (ag9Var != null) {
                ag9Var.getAdapter();
                ag9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((lb6) ag9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
        }
    }
}
