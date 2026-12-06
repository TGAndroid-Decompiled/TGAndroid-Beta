package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Collection;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements ut7 {
    public z36 a;
    private int autoTranslationPosition;
    public ce9 b;
    public z36 c;
    public j54 d;
    private int doNotTranslatePosition;
    public ArrayList e;
    public ArrayList f;
    public ArrayList h;
    private int manualTranslationPosition;
    public int n;
    public int r;

    public LanguageSelectActivity() {
        super(null);
        this.manualTranslationPosition = -1;
        this.autoTranslationPosition = -1;
        this.doNotTranslatePosition = -1;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(fg6.M0(2131748801, null));
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 1));
        hta a = this.simpleActionBar.D().a(0, 2131232510);
        a.N();
        a.E0 = new u20(this, (byte) 14);
        a.setSearchFieldHint(fg6.M0(2131745509, null));
        this.a = new z36(this, context, false, (byte) 0);
        this.c = new z36(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j54 j54Var = new j54(context, null);
        this.d = j54Var;
        j54Var.setText(fg6.M0(2131747846, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        ce9 ce9Var = new ce9(context, null);
        this.b = ce9Var;
        ce9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new l96(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        y36 y36Var = new y36(this);
        y36Var.n(400L);
        y36Var.C = false;
        y36Var.o(n63.h);
        this.b.setItemAnimator(y36Var);
        frameLayout.addView(this.b, n0f.c(-1.0f, -1));
        frameLayout.addView(this.d, n0f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new hk4(this, (byte) 8));
        this.b.setOnItemLongClickListener(new d45(this, (byte) 22));
        this.b.setOnScrollListener(new lq2(this, (byte) 23));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.D4 && this.a != null) {
            e0();
            ul.e3(new v36(this, (byte) 1));
        }
    }

    public final void e0() {
        w36 w36Var = new w36(fg6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(fg6.D0().K);
        ArrayList arrayList = fg6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            cg6 cg6Var = (cg6) arrayList.get(i);
            if (cg6Var.k != Integer.MAX_VALUE) {
                this.f.add(cg6Var);
            } else {
                this.h.add(cg6Var);
            }
        }
        Collections.sort(this.f, w36Var);
        Collections.sort(this.h, w36Var);
    }

    public final boolean f0() {
        return getMessagesController().l4.u();
    }

    public final boolean g0() {
        return getMessagesController().l4.s();
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.c7));
        arrayList.add(new swb(this.b, 0, new Class[]{o36.class}, new String[]{"checkImage"}, (Drawable[]) null, (rwb) null, svb.Bi));
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.x(true);
        n0();
    }

    public final void i0(int i, View view) {
        boolean z;
        cg6 cg6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            osb osbVar = null;
            if (view instanceof osb) {
                if (!g0() && !f0()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int i2 = this.manualTranslationPosition;
                int i3 = yt7.F1;
                if (i == i2) {
                    boolean z5 = !g0();
                    tcc tccVar = getMessagesController().l4;
                    SharedPreferences.Editor edit = tccVar.n.a4.edit();
                    tccVar.s = Boolean.valueOf(z5);
                    edit.putBoolean("translate_button", z5).apply();
                    ((osb) view).setChecked(z5);
                    yt7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean f0 = f0();
                    boolean z6 = !f0;
                    if (!f0 && !getUserConfig().p()) {
                        showDialog(new tr8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    tcc tccVar2 = getMessagesController().l4;
                    SharedPreferences.Editor edit2 = tccVar2.n.a4.edit();
                    tccVar2.r = Boolean.valueOf(z6);
                    edit2.putBoolean("translate_chat_button", z6).apply();
                    yt7.f(this.currentAccount).k(i3, new Object[0]);
                    ((osb) view).setChecked(z6);
                }
                if (!g0() && !f0()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z4 != z3) {
                    int i4 = this.autoTranslationPosition;
                    if (i4 < 0) {
                        i4 = this.manualTranslationPosition;
                    }
                    for (int i5 = 0; i5 < this.b.getChildCount(); i5++) {
                        View childAt = this.b.getChildAt(i5);
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == i4 && (childAt instanceof osb)) {
                            osbVar = (osb) childAt;
                        }
                    }
                    if (osbVar != null) {
                        osbVar.setDivider(z4);
                    }
                    z36 z36Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        z36Var.i(i6);
                    } else {
                        z36Var.r(i6);
                    }
                }
            } else if (view instanceof iub) {
                presentFragment(new gl9());
            } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof ntb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    cg6Var = (cg6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    cg6Var = (cg6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    cg6Var = (cg6) this.f.get(i);
                }
                cg6 cg6Var2 = cg6Var;
                if (cg6Var2 != null) {
                    cg6 cg6Var3 = fg6.D0().B;
                    if (cg6Var3 == cg6Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    wd wdVar = new wd(3, null, getParentActivity());
                    if (!z2) {
                        wdVar.t(500L);
                    }
                    tcc tccVar3 = getMessagesController().l4;
                    tccVar3.c.clear();
                    tccVar3.e.clear();
                    int c = fg6.D0().c(cg6Var2, true, false, false, true, this.currentAccount, new we7(this, wdVar, z2, (byte) 25));
                    if (c != 0) {
                        wdVar.setOnCancelListener(new n11(c, (byte) 1));
                    }
                    String str = cg6Var2.f;
                    String str2 = cg6Var3.f;
                    HashSet c0 = gl9.c0();
                    HashSet hashSet = new HashSet(c0);
                    if (c0.contains(str2) && !c0.contains(str)) {
                        Collection.EL.removeIf(hashSet, new x36(str2, (byte) 0));
                    }
                    if (str != null && !"null".equals(str)) {
                        hashSet.add(str);
                    }
                    gl9.f0(hashSet, Boolean.FALSE);
                    qh7.s1(this.currentAccount).l4.g();
                    qh7.s1(this.currentAccount).l4.i();
                    tcc.Q = null;
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(cg6 cg6Var) {
        cg6 cg6Var2;
        fg6 D0 = fg6.D0();
        int i = this.currentAccount;
        if (cg6Var.d != null) {
            if (!cg6Var.i() || cg6Var.k == Integer.MAX_VALUE) {
                if (D0.B == cg6Var) {
                    if (D0.z.getLanguage() != null) {
                        cg6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        cg6Var2 = null;
                    }
                    if (cg6Var2 == null) {
                        cg6Var2 = D0.F0(fg6.H0(D0.z));
                    }
                    if (cg6Var2 == null) {
                        cg6Var2 = D0.F0("en");
                    }
                    D0.d(cg6Var2, true, false, i);
                }
                D0.K.remove(cg6Var);
                D0.L.remove(cg6Var);
                D0.M.remove(cg6Var.b());
                D0.O.remove(cg6Var);
                D0.J.remove(cg6Var);
                D0.N.remove(cg6Var.b());
                new File(cg6Var.d).delete();
                D0.a1();
                e0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(cg6Var);
                }
                z36 z36Var = this.a;
                if (z36Var != null) {
                    z36Var.f();
                }
                z36 z36Var2 = this.c;
                if (z36Var2 != null) {
                    z36Var2.f();
                }
            }
        }
    }

    public final boolean k0(int i, View view) {
        boolean z;
        cg6 cg6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof ntb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    cg6Var = (cg6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    cg6Var = (cg6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    cg6Var = (cg6) this.f.get(i);
                }
                if (cg6Var != null && cg6Var.d != null && (!cg6Var.i() || cg6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = fg6.M0(2131751489, null);
                    wdVar.U = ul.U2(fg6.a0("DeleteLocalizationText", null, 2131751490, cg6Var.a));
                    alertDialog$Builder.j(fg6.M0(2131751556, null), new c64(this, cg6Var, (byte) 10));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    showDialog(wdVar);
                    TextView textView = (TextView) wdVar.f(-1);
                    if (textView != null) {
                        qwb.X(textView, svb.q7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            if4.g(e, true);
            return true;
        }
    }

    public final void l0() {
        if (!this.isPaused) {
            n0();
        }
    }

    public final void m0(String str) {
        if (str == null) {
            this.e = null;
            if (this.b != null) {
                this.d.setVisibility(8);
                this.b.setAdapter(this.a);
                return;
            }
            return;
        }
        Utilities.g.b(new uh5(this, str, (byte) 19));
    }

    public final void n0() {
        if (this.simpleActionBar != null) {
            String M0 = fg6.M0(2131748801, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                ata ataVar = this.simpleActionBar;
                n63 n63Var = n63.h;
                if (!ataVar.N()) {
                    ataVar.setTitle(M0);
                } else {
                    ataVar.c.e(M0, true, 350L, n63Var);
                }
            }
        }
        z36 z36Var = this.a;
        if (z36Var != null) {
            z36Var.m(0, z36Var.b());
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        fg6 D0 = fg6.D0();
        int i = this.currentAccount;
        v36 v36Var = new v36(this, (byte) 0);
        String j0 = fg6.j0();
        if (qh7.s1(i).n4.E1.f() > 0) {
            SharedPreferences e1 = qh7.e1();
            if (!e1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new vf6(D0, j0, v36Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        e0();
        fg6.D0().V0(this.currentAccount, false);
        yt7.e().b(this, yt7.D4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.e().n(this, yt7.D4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        z36 z36Var = this.a;
        if (z36Var != null) {
            z36Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
