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
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements tw7 {
    public p66 a;
    private int autoTranslationPosition;
    public bi9 b;
    public p66 c;
    public a64 d;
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
        hashSet.add(Integer.valueOf(p0c.u6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131748726, null));
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231249);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 1));
        kxa a = this.simpleActionBar.D().a(0, 2131232516);
        a.N();
        a.E0 = new y20(this, (byte) 14);
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        this.a = new p66(this, context, false, (byte) 0);
        this.c = new p66(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a64 a64Var = new a64(context, null);
        this.d = a64Var;
        a64Var.setText(wi6.M0(2131747764, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.z1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new cc6(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        o66 o66Var = new o66(this);
        o66Var.n(400L);
        o66Var.C = false;
        o66Var.o(a73.h);
        this.b.setItemAnimator(o66Var);
        frameLayout.addView(this.b, o6f.c(-1.0f, -1));
        frameLayout.addView(this.d, o6f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new wk4(this, (byte) 9));
        this.b.setOnItemLongClickListener(new c45(this, (byte) 23));
        this.b.setOnScrollListener(new zq2(this, (byte) 24));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.G4 && this.a != null) {
            e0();
            bm.g3(new l66(this, (byte) 1));
        }
    }

    public final void e0() {
        m66 m66Var = new m66(wi6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(wi6.D0().K);
        ArrayList arrayList = wi6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ti6 ti6Var = (ti6) arrayList.get(i);
            if (ti6Var.k != Integer.MAX_VALUE) {
                this.f.add(ti6Var);
            } else {
                this.h.add(ti6Var);
            }
        }
        Collections.sort(this.f, m66Var);
        Collections.sort(this.h, m66Var);
    }

    public final boolean f0() {
        return getMessagesController().l4.u();
    }

    public final boolean g0() {
        return getMessagesController().l4.s();
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.W6));
        arrayList.add(new t1c(this.b, 0, new Class[]{e66.class}, new String[]{"checkImage"}, (Drawable[]) null, (s1c) null, p0c.vi));
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.w(true);
        n0();
    }

    public final void i0(int i, View view) {
        boolean z;
        ti6 ti6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            kxb kxbVar = null;
            if (view instanceof kxb) {
                if (!g0() && !f0()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int i2 = this.manualTranslationPosition;
                int i3 = xw7.F1;
                if (i == i2) {
                    boolean z5 = !g0();
                    bic bicVar = getMessagesController().l4;
                    SharedPreferences.Editor edit = bicVar.n.a4.edit();
                    bicVar.s = Boolean.valueOf(z5);
                    edit.putBoolean("translate_button", z5).apply();
                    ((kxb) view).setChecked(z5);
                    xw7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean f0 = f0();
                    boolean z6 = !f0;
                    if (!f0 && !getUserConfig().p()) {
                        showDialog(new lv8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    bic bicVar2 = getMessagesController().l4;
                    SharedPreferences.Editor edit2 = bicVar2.n.a4.edit();
                    bicVar2.r = Boolean.valueOf(z6);
                    edit2.putBoolean("translate_chat_button", z6).apply();
                    xw7.f(this.currentAccount).k(i3, new Object[0]);
                    ((kxb) view).setChecked(z6);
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
                        if (RecyclerView.U(childAt) == i4 && (childAt instanceof kxb)) {
                            kxbVar = (kxb) childAt;
                        }
                    }
                    if (kxbVar != null) {
                        kxbVar.setDivider(z4);
                    }
                    p66 p66Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        p66Var.i(i6);
                    } else {
                        p66Var.s(i6);
                    }
                }
            } else if (view instanceof fzb) {
                presentFragment(new yo9());
            } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof kyb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    ti6Var = (ti6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    ti6Var = (ti6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    ti6Var = (ti6) this.f.get(i);
                }
                ti6 ti6Var2 = ti6Var;
                if (ti6Var2 != null) {
                    ti6 ti6Var3 = wi6.D0().B;
                    if (ti6Var3 == ti6Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    de deVar = new de(3, null, getParentActivity());
                    if (!z2) {
                        deVar.r(500L);
                    }
                    bic bicVar3 = getMessagesController().l4;
                    bicVar3.c.clear();
                    bicVar3.e.clear();
                    int c = wi6.D0().c(ti6Var2, true, false, false, true, this.currentAccount, new vh7(this, deVar, z2, (byte) 25));
                    if (c != 0) {
                        deVar.setOnCancelListener(new p11(c, (byte) 1));
                    }
                    String str = ti6Var2.f;
                    String str2 = ti6Var3.f;
                    HashSet c0 = yo9.c0();
                    HashSet hashSet = new HashSet(c0);
                    if (c0.contains(str2) && !c0.contains(str)) {
                        Collection.EL.removeIf(hashSet, new n66(str2, (byte) 0));
                    }
                    if (str != null && !"null".equals(str)) {
                        hashSet.add(str);
                    }
                    yo9.f0(hashSet, Boolean.FALSE);
                    pk7.u1(this.currentAccount).l4.g();
                    pk7.u1(this.currentAccount).l4.i();
                    bic.Q = null;
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(ti6 ti6Var) {
        ti6 ti6Var2;
        wi6 D0 = wi6.D0();
        int i = this.currentAccount;
        if (ti6Var.d != null) {
            if (!ti6Var.i() || ti6Var.k == Integer.MAX_VALUE) {
                if (D0.B == ti6Var) {
                    if (D0.z.getLanguage() != null) {
                        ti6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        ti6Var2 = null;
                    }
                    if (ti6Var2 == null) {
                        ti6Var2 = D0.F0(wi6.H0(D0.z));
                    }
                    if (ti6Var2 == null) {
                        ti6Var2 = D0.F0("en");
                    }
                    D0.d(ti6Var2, true, false, i);
                }
                D0.K.remove(ti6Var);
                D0.L.remove(ti6Var);
                D0.M.remove(ti6Var.b());
                D0.O.remove(ti6Var);
                D0.J.remove(ti6Var);
                D0.N.remove(ti6Var.b());
                new File(ti6Var.d).delete();
                D0.a1();
                e0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(ti6Var);
                }
                p66 p66Var = this.a;
                if (p66Var != null) {
                    p66Var.f();
                }
                p66 p66Var2 = this.c;
                if (p66Var2 != null) {
                    p66Var2.f();
                }
            }
        }
    }

    public final boolean k0(int i, View view) {
        boolean z;
        ti6 ti6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof kyb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    ti6Var = (ti6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    ti6Var = (ti6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    ti6Var = (ti6) this.f.get(i);
                }
                if (ti6Var != null && ti6Var.d != null && (!ti6Var.i() || ti6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    de deVar = alertDialog$Builder.a;
                    deVar.S = wi6.M0(2131751487, null);
                    deVar.U = bm.W2(wi6.a0("DeleteLocalizationText", null, 2131751488, ti6Var.a));
                    alertDialog$Builder.j(wi6.M0(2131751554, null), new t64(this, ti6Var, (byte) 11));
                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                    showDialog(deVar);
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        r1c.X(textView, p0c.k7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            zf4.g(e, true);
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
        Utilities.g.b(new ek5(this, str, (byte) 22));
    }

    public final void n0() {
        if (this.simpleActionBar != null) {
            String M0 = wi6.M0(2131748726, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                dxa dxaVar = this.simpleActionBar;
                a73 a73Var = a73.h;
                if (!dxaVar.M()) {
                    dxaVar.setTitle(M0);
                } else {
                    dxaVar.c.f(M0, true, 350L, a73Var);
                }
            }
        }
        p66 p66Var = this.a;
        if (p66Var != null) {
            p66Var.m(0, p66Var.b());
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        wi6 D0 = wi6.D0();
        int i = this.currentAccount;
        l66 l66Var = new l66(this, (byte) 0);
        String j0 = wi6.j0();
        if (pk7.u1(i).n4.I1.f() > 0) {
            SharedPreferences e1 = pk7.e1();
            if (!e1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new mi6(D0, j0, l66Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        e0();
        wi6.D0().V0(this.currentAccount, false);
        xw7.e().b(this, xw7.G4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.e().n(this, xw7.G4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        p66 p66Var = this.a;
        if (p66Var != null) {
            p66Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
