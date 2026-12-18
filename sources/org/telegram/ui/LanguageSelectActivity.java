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
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements r18 {
    public ib6 a;
    private int autoTranslationPosition;
    public bn9 b;
    public ib6 c;
    public v84 d;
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
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131748739, null));
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231249);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 1));
        g3b a = this.simpleActionBar.C().a(0, 2131232516);
        a.N();
        a.H0 = new i30(this, (byte) 14);
        a.setSearchFieldHint(on6.M0(2131745440, null));
        this.a = new ib6(this, context, false, (byte) 0);
        this.c = new ib6(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        v84 v84Var = new v84(context, null);
        this.d = v84Var;
        v84Var.setText(on6.M0(2131747777, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new ug6(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        hb6 hb6Var = new hb6(this);
        hb6Var.n(400L);
        hb6Var.C = false;
        hb6Var.o(i83.h);
        this.b.setItemAnimator(hb6Var);
        frameLayout.addView(this.b, zdf.c(-1.0f, -1));
        frameLayout.addView(this.d, zdf.c(-1.0f, -1));
        this.b.setOnItemClickListener(new qo4(this, (byte) 9));
        this.b.setOnItemLongClickListener(new qa5(this, (byte) 22));
        this.b.setOnScrollListener(new gs2(this, (byte) 24));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.D4 && this.a != null) {
            l0();
            cm.f3(new eb6(this, (byte) 1));
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.W6));
        arrayList.add(new o7c(this.b, 0, new Class[]{xa6.class}, new String[]{"checkImage"}, (Drawable[]) null, (n7c) null, j6c.vi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        fb6 fb6Var = new fb6(on6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(on6.D0().K);
        ArrayList arrayList = on6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ln6 ln6Var = (ln6) arrayList.get(i);
            if (ln6Var.k != Integer.MAX_VALUE) {
                this.f.add(ln6Var);
            } else {
                this.h.add(ln6Var);
            }
        }
        Collections.sort(this.f, fb6Var);
        Collections.sort(this.h, fb6Var);
    }

    public final boolean m0() {
        return getMessagesController().o4.u();
    }

    public final boolean n0() {
        return getMessagesController().o4.s();
    }

    public final void o0() {
        this.simpleActionBar.w(true);
        u0();
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        on6 D0 = on6.D0();
        int i = this.currentAccount;
        eb6 eb6Var = new eb6(this, (byte) 0);
        String j0 = on6.j0();
        if (ep7.s1(i).q4.D1.f() > 0) {
            SharedPreferences e1 = ep7.e1();
            if (!e1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new en6(D0, j0, eb6Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        l0();
        on6.D0().V0(this.currentAccount, false);
        v18.e().b(this, v18.D4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.e().n(this, v18.D4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ib6 ib6Var = this.a;
        if (ib6Var != null) {
            ib6Var.f();
        }
    }

    public final void p0(int i, View view) {
        boolean z;
        ln6 ln6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            f3c f3cVar = null;
            if (view instanceof f3c) {
                if (!n0() && !m0()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int i2 = this.manualTranslationPosition;
                int i3 = v18.F1;
                if (i == i2) {
                    boolean z5 = !n0();
                    boc bocVar = getMessagesController().o4;
                    SharedPreferences.Editor edit = bocVar.n.d4.edit();
                    bocVar.s = Boolean.valueOf(z5);
                    edit.putBoolean("translate_button", z5).apply();
                    ((f3c) view).setChecked(z5);
                    v18.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean m0 = m0();
                    boolean z6 = !m0;
                    if (!m0 && !getUserConfig().p()) {
                        showDialog(new m09((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    boc bocVar2 = getMessagesController().o4;
                    SharedPreferences.Editor edit2 = bocVar2.n.d4.edit();
                    bocVar2.r = Boolean.valueOf(z6);
                    edit2.putBoolean("translate_chat_button", z6).apply();
                    v18.f(this.currentAccount).k(i3, new Object[0]);
                    ((f3c) view).setChecked(z6);
                }
                if (!n0() && !m0()) {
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
                        if (RecyclerView.U(childAt) == i4 && (childAt instanceof f3c)) {
                            f3cVar = (f3c) childAt;
                        }
                    }
                    if (f3cVar != null) {
                        f3cVar.setDivider(z4);
                    }
                    ib6 ib6Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        ib6Var.i(i6);
                    } else {
                        ib6Var.s(i6);
                    }
                }
            } else if (view instanceof z4c) {
                presentFragment(new au9());
            } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof e4c)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    ln6Var = (ln6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    ln6Var = (ln6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    ln6Var = (ln6) this.f.get(i);
                }
                ln6 ln6Var2 = ln6Var;
                if (ln6Var2 != null) {
                    ln6 ln6Var3 = on6.D0().B;
                    if (ln6Var3 == ln6Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ee eeVar = new ee(3, null, getParentActivity());
                    if (!z2) {
                        eeVar.r(500L);
                    }
                    boc bocVar3 = getMessagesController().o4;
                    bocVar3.c.clear();
                    bocVar3.e.clear();
                    int c = on6.D0().c(ln6Var2, true, false, false, true, this.currentAccount, new hm7(this, eeVar, z2, (byte) 26));
                    if (c != 0) {
                        eeVar.setOnCancelListener(new i21(c, (byte) 1));
                    }
                    String str = ln6Var2.f;
                    String str2 = ln6Var3.f;
                    HashSet j0 = au9.j0();
                    HashSet hashSet = new HashSet(j0);
                    if (j0.contains(str2) && !j0.contains(str)) {
                        Collection.EL.removeIf(hashSet, new gb6(str2, (byte) 0));
                    }
                    if (str != null && !"null".equals(str)) {
                        hashSet.add(str);
                    }
                    au9.m0(hashSet, Boolean.FALSE);
                    ep7.s1(this.currentAccount).o4.g();
                    ep7.s1(this.currentAccount).o4.i();
                    boc.T = null;
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void q0(ln6 ln6Var) {
        ln6 ln6Var2;
        on6 D0 = on6.D0();
        int i = this.currentAccount;
        if (ln6Var.d != null) {
            if (!ln6Var.i() || ln6Var.k == Integer.MAX_VALUE) {
                if (D0.B == ln6Var) {
                    if (D0.z.getLanguage() != null) {
                        ln6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        ln6Var2 = null;
                    }
                    if (ln6Var2 == null) {
                        ln6Var2 = D0.F0(on6.H0(D0.z));
                    }
                    if (ln6Var2 == null) {
                        ln6Var2 = D0.F0("en");
                    }
                    D0.d(ln6Var2, true, false, i);
                }
                D0.K.remove(ln6Var);
                D0.L.remove(ln6Var);
                D0.M.remove(ln6Var.b());
                D0.O.remove(ln6Var);
                D0.J.remove(ln6Var);
                D0.N.remove(ln6Var.b());
                new File(ln6Var.d).delete();
                D0.a1();
                l0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(ln6Var);
                }
                ib6 ib6Var = this.a;
                if (ib6Var != null) {
                    ib6Var.f();
                }
                ib6 ib6Var2 = this.c;
                if (ib6Var2 != null) {
                    ib6Var2.f();
                }
            }
        }
    }

    public final boolean r0(int i, View view) {
        boolean z;
        ln6 ln6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof e4c)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    ln6Var = (ln6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    ln6Var = (ln6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    ln6Var = (ln6) this.f.get(i);
                }
                if (ln6Var != null && ln6Var.d != null && (!ln6Var.i() || ln6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = on6.M0(2131751490, null);
                    eeVar.X = cm.V2(on6.a0("DeleteLocalizationText", null, 2131751491, ln6Var.a));
                    alertDialog$Builder.j(on6.M0(2131751557, null), new p34(this, ln6Var, (byte) 13));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    showDialog(eeVar);
                    TextView textView = (TextView) eeVar.d(-1);
                    if (textView != null) {
                        m7c.X(textView, j6c.k7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            pj4.g(e, true);
            return true;
        }
    }

    public final void s0() {
        if (!this.isPaused) {
            u0();
        }
    }

    public final void t0(String str) {
        if (str == null) {
            this.e = null;
            if (this.b != null) {
                this.d.setVisibility(8);
                this.b.setAdapter(this.a);
                return;
            }
            return;
        }
        Utilities.g.b(new dg5(this, str, (byte) 28));
    }

    public final void u0() {
        if (this.simpleActionBar != null) {
            String M0 = on6.M0(2131748739, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                z2b z2bVar = this.simpleActionBar;
                i83 i83Var = i83.h;
                if (!z2bVar.M()) {
                    z2bVar.setTitle(M0);
                } else {
                    z2bVar.c.f(M0, true, 350L, i83Var);
                }
            }
        }
        ib6 ib6Var = this.a;
        if (ib6Var != null) {
            ib6Var.m(0, ib6Var.b());
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
