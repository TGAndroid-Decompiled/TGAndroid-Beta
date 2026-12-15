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
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements kv7 {
    public y56 a;
    private int autoTranslationPosition;
    public ag9 b;
    public y56 c;
    public z54 d;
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
        hashSet.add(Integer.valueOf(vxb.u6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
        hashSet.add(Integer.valueOf(vxb.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(fi6.M0(2131748775, null));
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ly5(this, (byte) 1));
        fva a = this.simpleActionBar.D().a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 14);
        a.setSearchFieldHint(fi6.M0(2131745476, null));
        this.a = new y56(this, context, false, (byte) 0);
        this.c = new y56(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        z54 z54Var = new z54(context, null);
        this.d = z54Var;
        z54Var.setText(fi6.M0(2131747813, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        ag9 ag9Var = new ag9(context, null);
        this.b = ag9Var;
        ag9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new lb6(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        x56 x56Var = new x56(this);
        x56Var.n(400L);
        x56Var.C = false;
        x56Var.o(f73.h);
        this.b.setItemAnimator(x56Var);
        frameLayout.addView(this.b, x2f.c(-1.0f, -1));
        frameLayout.addView(this.d, x2f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new xk4(this, (byte) 9));
        this.b.setOnItemLongClickListener(new x55(this, (byte) 22));
        this.b.setOnScrollListener(new br2(this, (byte) 24));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.D4 && this.a != null) {
            f0();
            bm.f3(new u56(this, (byte) 1));
        }
    }

    public final void f0() {
        v56 v56Var = new v56(fi6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(fi6.D0().K);
        ArrayList arrayList = fi6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ci6 ci6Var = (ci6) arrayList.get(i);
            if (ci6Var.k != Integer.MAX_VALUE) {
                this.f.add(ci6Var);
            } else {
                this.h.add(ci6Var);
            }
        }
        Collections.sort(this.f, v56Var);
        Collections.sort(this.h, v56Var);
    }

    public final boolean g0() {
        return getMessagesController().l4.u();
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.W6));
        arrayList.add(new zyb(this.b, 0, new Class[]{n56.class}, new String[]{"checkImage"}, (Drawable[]) null, (yyb) null, vxb.vi));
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
        ci6 ci6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            tub tubVar = null;
            if (view instanceof tub) {
                if (!h0() && !g0()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int i2 = this.manualTranslationPosition;
                int i3 = ov7.F1;
                if (i == i2) {
                    boolean z5 = !h0();
                    afc afcVar = getMessagesController().l4;
                    SharedPreferences.Editor edit = afcVar.n.a4.edit();
                    afcVar.s = Boolean.valueOf(z5);
                    edit.putBoolean("translate_button", z5).apply();
                    ((tub) view).setChecked(z5);
                    ov7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean g0 = g0();
                    boolean z6 = !g0;
                    if (!g0 && !getUserConfig().p()) {
                        showDialog(new ot8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    afc afcVar2 = getMessagesController().l4;
                    SharedPreferences.Editor edit2 = afcVar2.n.a4.edit();
                    afcVar2.r = Boolean.valueOf(z6);
                    edit2.putBoolean("translate_chat_button", z6).apply();
                    ov7.f(this.currentAccount).k(i3, new Object[0]);
                    ((tub) view).setChecked(z6);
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
                        if (RecyclerView.T(childAt) == i4 && (childAt instanceof tub)) {
                            tubVar = (tub) childAt;
                        }
                    }
                    if (tubVar != null) {
                        tubVar.setDivider(z4);
                    }
                    y56 y56Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        y56Var.i(i6);
                    } else {
                        y56Var.s(i6);
                    }
                }
            } else if (view instanceof nwb) {
                presentFragment(new vm9());
            } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof svb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    ci6Var = (ci6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    ci6Var = (ci6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    ci6Var = (ci6) this.f.get(i);
                }
                ci6 ci6Var2 = ci6Var;
                if (ci6Var2 != null) {
                    ci6 ci6Var3 = fi6.D0().B;
                    if (ci6Var3 == ci6Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    de deVar = new de(3, null, getParentActivity());
                    if (!z2) {
                        deVar.r(500L);
                    }
                    afc afcVar3 = getMessagesController().l4;
                    afcVar3.c.clear();
                    afcVar3.e.clear();
                    int c = fi6.D0().c(ci6Var2, true, false, false, true, this.currentAccount, new mg7(this, deVar, z2, (byte) 25));
                    if (c != 0) {
                        deVar.setOnCancelListener(new s11(c, (byte) 1));
                    }
                    String str = ci6Var2.f;
                    String str2 = ci6Var3.f;
                    HashSet d0 = vm9.d0();
                    HashSet hashSet = new HashSet(d0);
                    if (d0.contains(str2) && !d0.contains(str)) {
                        Collection.EL.removeIf(hashSet, new w56(str2, (byte) 0));
                    }
                    if (str != null && !"null".equals(str)) {
                        hashSet.add(str);
                    }
                    vm9.g0(hashSet, Boolean.FALSE);
                    ij7.s1(this.currentAccount).l4.g();
                    ij7.s1(this.currentAccount).l4.i();
                    afc.Q = null;
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void k0(ci6 ci6Var) {
        ci6 ci6Var2;
        fi6 D0 = fi6.D0();
        int i = this.currentAccount;
        if (ci6Var.d != null) {
            if (!ci6Var.i() || ci6Var.k == Integer.MAX_VALUE) {
                if (D0.B == ci6Var) {
                    if (D0.z.getLanguage() != null) {
                        ci6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        ci6Var2 = null;
                    }
                    if (ci6Var2 == null) {
                        ci6Var2 = D0.F0(fi6.H0(D0.z));
                    }
                    if (ci6Var2 == null) {
                        ci6Var2 = D0.F0("en");
                    }
                    D0.d(ci6Var2, true, false, i);
                }
                D0.K.remove(ci6Var);
                D0.L.remove(ci6Var);
                D0.M.remove(ci6Var.b());
                D0.O.remove(ci6Var);
                D0.J.remove(ci6Var);
                D0.N.remove(ci6Var.b());
                new File(ci6Var.d).delete();
                D0.a1();
                f0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(ci6Var);
                }
                y56 y56Var = this.a;
                if (y56Var != null) {
                    y56Var.f();
                }
                y56 y56Var2 = this.c;
                if (y56Var2 != null) {
                    y56Var2.f();
                }
            }
        }
    }

    public final boolean l0(int i, View view) {
        boolean z;
        ci6 ci6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof svb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    ci6Var = (ci6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    ci6Var = (ci6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    ci6Var = (ci6) this.f.get(i);
                }
                if (ci6Var != null && ci6Var.d != null && (!ci6Var.i() || ci6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    de deVar = alertDialog$Builder.a;
                    deVar.S = fi6.M0(2131751490, null);
                    deVar.U = bm.V2(fi6.a0("DeleteLocalizationText", null, 2131751491, ci6Var.a));
                    alertDialog$Builder.j(fi6.M0(2131751557, null), new s64(this, ci6Var, (byte) 11));
                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                    showDialog(deVar);
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        xyb.X(textView, vxb.k7, null);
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
        Utilities.g.b(new pj5(this, str, (byte) 21));
    }

    public final void o0() {
        if (this.simpleActionBar != null) {
            String M0 = fi6.M0(2131748775, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                yua yuaVar = this.simpleActionBar;
                f73 f73Var = f73.h;
                if (!yuaVar.N()) {
                    yuaVar.setTitle(M0);
                } else {
                    yuaVar.c.f(M0, true, 350L, f73Var);
                }
            }
        }
        y56 y56Var = this.a;
        if (y56Var != null) {
            y56Var.m(0, y56Var.b());
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        fi6 D0 = fi6.D0();
        int i = this.currentAccount;
        u56 u56Var = new u56(this, (byte) 0);
        String j0 = fi6.j0();
        if (ij7.s1(i).n4.C1.f() > 0) {
            SharedPreferences e1 = ij7.e1();
            if (!e1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new vh6(D0, j0, u56Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        f0();
        fi6.D0().V0(this.currentAccount, false);
        ov7.e().b(this, ov7.D4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ov7.e().n(this, ov7.D4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        y56 y56Var = this.a;
        if (y56Var != null) {
            y56Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
