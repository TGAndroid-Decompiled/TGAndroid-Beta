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
public final class zh3 extends e {
    public static final wh3 y = new wh3((byte) 0);
    public rl3 a;
    public ContactsActivity b;
    public r7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public yh3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    public static a e0(zh3 zh3Var) {
        return zh3Var.actionBar;
    }

    public static a f0(zh3 zh3Var) {
        return zh3Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
        hashSet.add(Integer.valueOf(xtb.d6));
        rl3 rl3Var = this.a;
        if (rl3Var != null) {
            rl3Var.addThemeColorKeys(hashSet);
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        float f;
        mc9 mc9Var;
        s1a s1aVar;
        ContactsActivity contactsActivity = this.b;
        rl3 rl3Var = this.a;
        yh3[] yh3VarArr = this.f;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setTitle(pf6.M0(2131753672, null));
        ro5 ro5Var = this.parentLayout;
        boolean z = false;
        if (ro5Var != null && ((ActionBarLayout) ro5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(ol.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 11));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.w().a(0, 2131232506);
        a.N();
        a.I = new o20(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(pf6.M0(2131745551, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, tye.e(-1, 44, 83));
        this.e.setDelegate(new uu2(this));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        xh3 xh3Var = new xh3(this, context);
        this.fragmentView = xh3Var;
        xh3Var.setWillNotDraw(false);
        rl3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < yh3VarArr.length) {
            yh3 yh3Var = new yh3(this, context);
            yh3VarArr[i] = yh3Var;
            xh3Var.addView(yh3Var, tye.c(-1.0f, -1));
            if (i == 0) {
                yh3 yh3Var2 = yh3VarArr[i];
                yh3Var2.a = rl3Var;
                f = f2;
                yh3Var2.d = rl3Var.f0[0].a;
                rl3Var.i3();
                yk3 yk3Var = rl3Var.D0;
                if (yk3Var != null) {
                    s1aVar = yk3Var.b0;
                } else {
                    s1aVar = null;
                }
                yh3Var2.e = s1aVar;
            } else {
                f = f2;
                if (i == 1) {
                    yh3 yh3Var3 = yh3VarArr[i];
                    yh3Var3.a = contactsActivity;
                    yh3Var3.d = contactsActivity.d;
                    yh3Var3.setVisibility(8);
                }
            }
            yh3VarArr[i].d.setScrollingTouchSlop(1);
            yh3 yh3Var4 = yh3VarArr[i];
            yh3Var4.b = (FrameLayout) yh3Var4.a.getFragmentView();
            yh3 yh3Var5 = yh3VarArr[i];
            yh3Var5.c = yh3Var5.a.getActionBar();
            yh3 yh3Var6 = yh3VarArr[i];
            yh3Var6.addView(yh3Var6.b, tye.c(-1.0f, -1));
            ol.C2(yh3VarArr[i].c);
            yh3 yh3Var7 = yh3VarArr[i];
            yh3Var7.addView(yh3Var7.c, tye.c(-2.0f, -1));
            yh3VarArr[i].c.setVisibility(8);
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    mc9Var = yh3VarArr[i].d;
                } else {
                    mc9Var = yh3VarArr[i].e;
                }
                if (mc9Var != null) {
                    mc9Var.setClipToPadding(false);
                    mc9Var.setOnScrollListener(new ck1(this, mc9Var.getOnScrollListener(), (byte) 3));
                }
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        xh3Var.addView(this.actionBar, tye.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, pf6.M0(2131753675, null), null);
            this.e.a(1, pf6.M0(2131753674, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(ol.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                yh3VarArr[0].f = currentTabId;
            }
            this.e.c();
        }
        r0(false);
        if (this.e.getCurrentTabId() == this.e.getFirstTabId()) {
            z = true;
        }
        this.x = z;
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.I8));
        arrayList.add(new xub(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.J8));
        arrayList.add(new xub(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.K8));
        arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (wub) null, xtb.L8));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.x;
    }

    public final void o0(TLRPC.User user) {
        if (zg7.J2(user)) {
            qj.t0(pf6.M0(2131751062, null), this);
        } else {
            zg7.s1(this.currentAccount).u(user.id);
            qj.t0(pf6.M0(2131743402, null), this);
        }
        finishFragment();
    }

    @Override
    public final void onFragmentDestroy() {
        rl3 rl3Var = this.a;
        if (rl3Var != null) {
            rl3Var.onFragmentDestroy();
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
        rl3 rl3Var = this.a;
        if (rl3Var != null) {
            rl3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        rl3 rl3Var = this.a;
        if (rl3Var != null) {
            rl3Var.onResume();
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
            rl3 rl3Var = this.a;
            if (rl3Var != null && rl3Var.fragmentView != null) {
                rl3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity != null && contactsActivity.fragmentView != null) {
                contactsActivity.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    public final void p0(float f) {
        yh3[] yh3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < yh3VarArr.length; i++) {
            int i2 = (int) f;
            yh3VarArr[i].d.setPinnedSectionOffsetY(i2);
            s1a s1aVar = yh3VarArr[i].e;
            if (s1aVar != null) {
                s1aVar.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void q0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = pf6.M0(2131753677, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = ol.T2(pf6.a0("AreYouSureBlockContact2", null, 2131754104, ix2.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(pf6.M0(2131753678, null), new e92(this, user, (byte) 23));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            showDialog(pdVar);
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                vub.X(textView, xtb.q7, null);
            }
        }
    }

    public final void r0(boolean z) {
        mc9 mc9Var;
        yh3[] yh3VarArr = this.f;
        for (int i = 0; i < yh3VarArr.length; i++) {
            yh3VarArr[i].d.G0();
            s1a s1aVar = yh3VarArr[i].e;
            if (s1aVar != null) {
                s1aVar.G0();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                mc9Var = yh3VarArr[z ? 1 : 0].d;
            } else {
                mc9Var = yh3VarArr[z ? 1 : 0].e;
            }
            if (mc9Var != null) {
                mc9Var.getAdapter();
                mc9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((v86) mc9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
        }
    }
}
