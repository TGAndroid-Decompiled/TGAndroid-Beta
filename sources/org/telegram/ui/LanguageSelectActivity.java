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
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements qv7 {
    public d66 a;
    private int autoTranslationPosition;
    public gg9 b;
    public d66 c;
    public c64 d;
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
        hashSet.add(Integer.valueOf(gyb.u6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.V6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
        hashSet.add(Integer.valueOf(gyb.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ki6.M0(2131748775, null));
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new qy5(this, (byte) 1));
        lva a = this.simpleActionBar.D().a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 14);
        a.setSearchFieldHint(ki6.M0(2131745476, null));
        this.a = new d66(this, context, false, (byte) 0);
        this.c = new d66(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        c64 c64Var = new c64(context, null);
        this.d = c64Var;
        c64Var.setText(ki6.M0(2131747813, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        gg9 gg9Var = new gg9(context, null);
        this.b = gg9Var;
        gg9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new qb6(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        c66 c66Var = new c66(this);
        c66Var.n(400L);
        c66Var.C = false;
        c66Var.o(f73.h);
        this.b.setItemAnimator(c66Var);
        frameLayout.addView(this.b, l3f.c(-1.0f, -1));
        frameLayout.addView(this.d, l3f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new al4(this, (byte) 9));
        this.b.setOnItemLongClickListener(new c65(this, (byte) 22));
        this.b.setOnScrollListener(new br2(this, (byte) 24));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.D4 && this.a != null) {
            f0();
            bm.f3(new z56(this, (byte) 1));
        }
    }

    public final void f0() {
        a66 a66Var = new a66(ki6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(ki6.D0().K);
        ArrayList arrayList = ki6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            hi6 hi6Var = (hi6) arrayList.get(i);
            if (hi6Var.k != Integer.MAX_VALUE) {
                this.f.add(hi6Var);
            } else {
                this.h.add(hi6Var);
            }
        }
        Collections.sort(this.f, a66Var);
        Collections.sort(this.h, a66Var);
    }

    public final boolean g0() {
        return getMessagesController().l4.u();
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.W6));
        arrayList.add(new kzb(this.b, 0, new Class[]{s56.class}, new String[]{"checkImage"}, (Drawable[]) null, (jzb) null, gyb.vi));
        return arrayList;
    }

    public final boolean h0() {
        return getMessagesController().l4.s();
    }

    public final void i0() {
        this.simpleActionBar.x(true);
        o0();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i, View view) {
        boolean z;
        hi6 hi6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            evb evbVar = null;
            if (view instanceof evb) {
                if (!h0() && !g0()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int i2 = this.manualTranslationPosition;
                int i3 = uv7.F1;
                if (i == i2) {
                    boolean z5 = !h0();
                    lfc lfcVar = getMessagesController().l4;
                    SharedPreferences.Editor edit = lfcVar.n.a4.edit();
                    lfcVar.s = Boolean.valueOf(z5);
                    edit.putBoolean("translate_button", z5).apply();
                    ((evb) view).setChecked(z5);
                    uv7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean g0 = g0();
                    boolean z6 = !g0;
                    if (!g0 && !getUserConfig().p()) {
                        showDialog(new ut8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    lfc lfcVar2 = getMessagesController().l4;
                    SharedPreferences.Editor edit2 = lfcVar2.n.a4.edit();
                    lfcVar2.r = Boolean.valueOf(z6);
                    edit2.putBoolean("translate_chat_button", z6).apply();
                    uv7.f(this.currentAccount).k(i3, new Object[0]);
                    ((evb) view).setChecked(z6);
                }
                if (!h0() && !g0()) {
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
                        if (RecyclerView.T(childAt) == i4 && (childAt instanceof evb)) {
                            evbVar = (evb) childAt;
                        }
                    }
                    if (evbVar != null) {
                        evbVar.setDivider(z4);
                    }
                    d66 d66Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        d66Var.i(i6);
                    } else {
                        d66Var.s(i6);
                    }
                }
            } else if (view instanceof ywb) {
                presentFragment(new bn9());
            } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof dwb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    hi6Var = (hi6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    hi6Var = (hi6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    hi6Var = (hi6) this.f.get(i);
                }
                hi6 hi6Var2 = hi6Var;
                if (hi6Var2 != null) {
                    hi6 hi6Var3 = ki6.D0().B;
                    if (hi6Var3 == hi6Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    de deVar = new de(3, null, getParentActivity());
                    if (!z2) {
                        deVar.r(500L);
                    }
                    lfc lfcVar3 = getMessagesController().l4;
                    lfcVar3.c.clear();
                    lfcVar3.e.clear();
                    int c = ki6.D0().c(hi6Var2, true, false, false, true, this.currentAccount, new sg7(this, deVar, z2, (byte) 25));
                    if (c != 0) {
                        deVar.setOnCancelListener(new s11(c, (byte) 1));
                    }
                    String str = hi6Var2.f;
                    String str2 = hi6Var3.f;
                    HashSet d0 = bn9.d0();
                    HashSet hashSet = new HashSet(d0);
                    if (d0.contains(str2) && !d0.contains(str)) {
                        Collection.EL.removeIf(hashSet, new b66(str2, (byte) 0));
                    }
                    if (str != null && !"null".equals(str)) {
                        hashSet.add(str);
                    }
                    bn9.g0(hashSet, Boolean.FALSE);
                    oj7.s1(this.currentAccount).l4.g();
                    oj7.s1(this.currentAccount).l4.i();
                    lfc.Q = null;
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void k0(hi6 hi6Var) {
        hi6 hi6Var2;
        ki6 D0 = ki6.D0();
        int i = this.currentAccount;
        if (hi6Var.d != null) {
            if (!hi6Var.i() || hi6Var.k == Integer.MAX_VALUE) {
                if (D0.B == hi6Var) {
                    if (D0.z.getLanguage() != null) {
                        hi6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        hi6Var2 = null;
                    }
                    if (hi6Var2 == null) {
                        hi6Var2 = D0.F0(ki6.H0(D0.z));
                    }
                    if (hi6Var2 == null) {
                        hi6Var2 = D0.F0("en");
                    }
                    D0.d(hi6Var2, true, false, i);
                }
                D0.K.remove(hi6Var);
                D0.L.remove(hi6Var);
                D0.M.remove(hi6Var.b());
                D0.O.remove(hi6Var);
                D0.J.remove(hi6Var);
                D0.N.remove(hi6Var.b());
                new File(hi6Var.d).delete();
                D0.a1();
                f0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(hi6Var);
                }
                d66 d66Var = this.a;
                if (d66Var != null) {
                    d66Var.f();
                }
                d66 d66Var2 = this.c;
                if (d66Var2 != null) {
                    d66Var2.f();
                }
            }
        }
    }

    public final boolean l0(int i, View view) {
        boolean z;
        hi6 hi6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof dwb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    hi6Var = (hi6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    hi6Var = (hi6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    hi6Var = (hi6) this.f.get(i);
                }
                if (hi6Var != null && hi6Var.d != null && (!hi6Var.i() || hi6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    de deVar = alertDialog$Builder.a;
                    deVar.S = ki6.M0(2131751490, null);
                    deVar.U = bm.V2(ki6.a0("DeleteLocalizationText", null, 2131751491, hi6Var.a));
                    alertDialog$Builder.j(ki6.M0(2131751557, null), new v64(this, hi6Var, (byte) 11));
                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                    showDialog(deVar);
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        izb.X(textView, gyb.k7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            cg4.g(e, true);
            return true;
        }
    }

    public final void m0() {
        if (!this.isPaused) {
            o0();
        }
    }

    public final void n0(String str) {
        if (str == null) {
            this.e = null;
            if (this.b != null) {
                this.d.setVisibility(8);
                this.b.setAdapter(this.a);
                return;
            }
            return;
        }
        Utilities.g.b(new uj5(this, str, (byte) 21));
    }

    public final void o0() {
        if (this.simpleActionBar != null) {
            String M0 = ki6.M0(2131748775, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                eva evaVar = this.simpleActionBar;
                f73 f73Var = f73.h;
                if (!evaVar.N()) {
                    evaVar.setTitle(M0);
                } else {
                    evaVar.c.f(M0, true, 350L, f73Var);
                }
            }
        }
        d66 d66Var = this.a;
        if (d66Var != null) {
            d66Var.m(0, d66Var.b());
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        ki6 D0 = ki6.D0();
        int i = this.currentAccount;
        z56 z56Var = new z56(this, (byte) 0);
        String j0 = ki6.j0();
        if (oj7.s1(i).n4.C1.f() > 0) {
            SharedPreferences e1 = oj7.e1();
            if (!e1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new ai6(D0, j0, z56Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        f0();
        ki6.D0().V0(this.currentAccount, false);
        uv7.e().b(this, uv7.D4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        uv7.e().n(this, uv7.D4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        d66 d66Var = this.a;
        if (d66Var != null) {
            d66Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
