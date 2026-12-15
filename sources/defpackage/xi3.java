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
public final class xi3 extends e {
    public static final ui3 y = new ui3((byte) 0);
    public om3 a;
    public ContactsActivity b;
    public t7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public wi3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    public static a f0(xi3 xi3Var) {
        return xi3Var.actionBar;
    }

    public static a g0(xi3 xi3Var) {
        return xi3Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
        hashSet.add(Integer.valueOf(eyb.X5));
        om3 om3Var = this.a;
        if (om3Var != null) {
            om3Var.addThemeColorKeys(hashSet);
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
        eg9 eg9Var;
        xc9 xc9Var;
        ContactsActivity contactsActivity = this.b;
        om3 om3Var = this.a;
        wi3[] wi3VarArr = this.f;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setTitle(ii6.M0(2131753673, null));
        gr5 gr5Var = this.parentLayout;
        boolean z = false;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).T0) {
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
        a.setSearchFieldHint(ii6.M0(2131745476, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, j3f.e(-1, 44, 83));
        this.e.setDelegate(new yi9(this));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        vi3 vi3Var = new vi3(this, context);
        this.fragmentView = vi3Var;
        vi3Var.setWillNotDraw(false);
        om3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < wi3VarArr.length) {
            wi3 wi3Var = new wi3(this, context);
            wi3VarArr[i] = wi3Var;
            vi3Var.addView(wi3Var, j3f.c(-1.0f, -1));
            if (i == 0) {
                wi3 wi3Var2 = wi3VarArr[i];
                wi3Var2.a = om3Var;
                f = f2;
                wi3Var2.d = om3Var.f0[0].a;
                om3Var.i3();
                vl3 vl3Var = om3Var.D0;
                if (vl3Var != null) {
                    xc9Var = vl3Var.b0;
                } else {
                    xc9Var = null;
                }
                wi3Var2.e = xc9Var;
            } else {
                f = f2;
                if (i == 1) {
                    wi3 wi3Var3 = wi3VarArr[i];
                    wi3Var3.a = contactsActivity;
                    wi3Var3.d = contactsActivity.d;
                    wi3Var3.setVisibility(8);
                }
            }
            wi3VarArr[i].d.setScrollingTouchSlop(1);
            wi3 wi3Var4 = wi3VarArr[i];
            wi3Var4.b = (FrameLayout) wi3Var4.a.getFragmentView();
            wi3 wi3Var5 = wi3VarArr[i];
            if (wi3Var5.a.getActionBar() != null) {
                simpleActionBar = wi3VarArr[i].a.getActionBar();
            } else {
                simpleActionBar = wi3VarArr[i].a.getSimpleActionBar();
            }
            wi3Var5.c = simpleActionBar;
            wi3 wi3Var6 = wi3VarArr[i];
            wi3Var6.addView(wi3Var6.b, j3f.c(-1.0f, -1));
            bm.E2(wi3VarArr[i].c);
            wi3 wi3Var7 = wi3VarArr[i];
            wi3Var7.addView(wi3Var7.c, j3f.c(-2.0f, -1));
            wi3VarArr[i].c.setVisibility(8);
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    eg9Var = wi3VarArr[i].d;
                } else {
                    eg9Var = wi3VarArr[i].e;
                }
                if (eg9Var != null) {
                    eg9Var.setClipToPadding(false);
                    eg9Var.setOnScrollListener(new ok1(this, eg9Var.getOnScrollListener(), (byte) 3));
                }
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        vi3Var.addView(this.actionBar, j3f.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, ii6.M0(2131753676, null), null);
            this.e.a(1, ii6.M0(2131753675, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(bm.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                wi3VarArr[0].f = currentTabId;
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
        arrayList.add(new izb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.C8));
        arrayList.add(new izb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.D8));
        arrayList.add(new izb(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.E8));
        arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (hzb) null, eyb.F8));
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
        om3 om3Var = this.a;
        if (om3Var != null) {
            om3Var.onFragmentDestroy();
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
        om3 om3Var = this.a;
        if (om3Var != null) {
            om3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        om3 om3Var = this.a;
        if (om3Var != null) {
            om3Var.onResume();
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
            om3 om3Var = this.a;
            if (om3Var != null && om3Var.fragmentView != null) {
                om3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity != null && contactsActivity.fragmentView != null) {
                contactsActivity.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    public final void p0(TLRPC.User user) {
        if (mj7.K2(user)) {
            dk.t0(ii6.M0(2131751064, null), this);
        } else {
            mj7.s1(this.currentAccount).u(user.id);
            dk.t0(ii6.M0(2131743319, null), this);
        }
        finishFragment();
    }

    public final void q0(float f) {
        wi3[] wi3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < wi3VarArr.length; i++) {
            int i2 = (int) f;
            wi3VarArr[i].d.setPinnedSectionOffsetY(i2);
            xc9 xc9Var = wi3VarArr[i].e;
            if (xc9Var != null) {
                xc9Var.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void r0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ii6.M0(2131753678, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.V2(ii6.a0("AreYouSureBlockContact2", null, 2131754104, by2.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(ii6.M0(2131753679, null), new l92(this, user, (byte) 23));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                gzb.X(textView, eyb.k7, null);
            }
        }
    }

    public final void s0(boolean z) {
        eg9 eg9Var;
        wi3[] wi3VarArr = this.f;
        for (int i = 0; i < wi3VarArr.length; i++) {
            wi3VarArr[i].d.H0();
            xc9 xc9Var = wi3VarArr[i].e;
            if (xc9Var != null) {
                xc9Var.H0();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                eg9Var = wi3VarArr[z ? 1 : 0].d;
            } else {
                eg9Var = wi3VarArr[z ? 1 : 0].e;
            }
            if (eg9Var != null) {
                eg9Var.getAdapter();
                eg9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((ob6) eg9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
        }
    }
}
