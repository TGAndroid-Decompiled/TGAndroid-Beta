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
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements zu7 {
    public f56 a;
    private int autoTranslationPosition;
    public hf9 b;
    public f56 c;
    public n54 d;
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
        hashSet.add(Integer.valueOf(nwb.A6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(kh6.M0(2131748792, null));
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 1));
        eua a = this.simpleActionBar.E().a(0, 2131232512);
        a.N();
        a.E0 = new z20(this, (byte) 14);
        a.setSearchFieldHint(kh6.M0(2131745500, null));
        this.a = new f56(this, context, false, (byte) 0);
        this.c = new f56(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n54 n54Var = new n54(context, null);
        this.d = n54Var;
        n54Var.setText(kh6.M0(2131747837, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        hf9 hf9Var = new hf9(context, null);
        this.b = hf9Var;
        hf9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new ra6(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        e56 e56Var = new e56(this);
        e56Var.n(400L);
        e56Var.C = false;
        e56Var.o(t63.h);
        this.b.setItemAnimator(e56Var);
        frameLayout.addView(this.b, k1f.c(-1.0f, -1));
        frameLayout.addView(this.d, k1f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new lk4(this, (byte) 9));
        this.b.setOnItemLongClickListener(new c35(this, (byte) 23));
        this.b.setOnScrollListener(new qq2(this, (byte) 24));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.D4 && this.a != null) {
            e0();
            bm.f3(new b56(this, (byte) 1));
        }
    }

    public final void e0() {
        c56 c56Var = new c56(kh6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(kh6.D0().K);
        ArrayList arrayList = kh6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            hh6 hh6Var = (hh6) arrayList.get(i);
            if (hh6Var.k != Integer.MAX_VALUE) {
                this.f.add(hh6Var);
            } else {
                this.h.add(hh6Var);
            }
        }
        Collections.sort(this.f, c56Var);
        Collections.sort(this.h, c56Var);
    }

    public final boolean f0() {
        return getMessagesController().l4.u();
    }

    public final boolean g0() {
        return getMessagesController().l4.s();
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.c7));
        arrayList.add(new nxb(this.b, 0, new Class[]{u46.class}, new String[]{"checkImage"}, (Drawable[]) null, (mxb) null, nwb.Bi));
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.x(true);
        n0();
    }

    public final void i0(int i, View view) {
        boolean z;
        hh6 hh6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            ktb ktbVar = null;
            if (view instanceof ktb) {
                if (!g0() && !f0()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int i2 = this.manualTranslationPosition;
                int i3 = dv7.F1;
                if (i == i2) {
                    boolean z5 = !g0();
                    ndc ndcVar = getMessagesController().l4;
                    SharedPreferences.Editor edit = ndcVar.n.a4.edit();
                    ndcVar.s = Boolean.valueOf(z5);
                    edit.putBoolean("translate_button", z5).apply();
                    ((ktb) view).setChecked(z5);
                    dv7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean f0 = f0();
                    boolean z6 = !f0;
                    if (!f0 && !getUserConfig().p()) {
                        showDialog(new ys8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    ndc ndcVar2 = getMessagesController().l4;
                    SharedPreferences.Editor edit2 = ndcVar2.n.a4.edit();
                    ndcVar2.r = Boolean.valueOf(z6);
                    edit2.putBoolean("translate_chat_button", z6).apply();
                    dv7.f(this.currentAccount).k(i3, new Object[0]);
                    ((ktb) view).setChecked(z6);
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
                        if (RecyclerView.S(childAt) == i4 && (childAt instanceof ktb)) {
                            ktbVar = (ktb) childAt;
                        }
                    }
                    if (ktbVar != null) {
                        ktbVar.setDivider(z4);
                    }
                    f56 f56Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        f56Var.i(i6);
                    } else {
                        f56Var.s(i6);
                    }
                }
            } else if (view instanceof evb) {
                presentFragment(new am9());
            } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof jub)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    hh6Var = (hh6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    hh6Var = (hh6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    hh6Var = (hh6) this.f.get(i);
                }
                hh6 hh6Var2 = hh6Var;
                if (hh6Var2 != null) {
                    hh6 hh6Var3 = kh6.D0().B;
                    if (hh6Var3 == hh6Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    de deVar = new de(3, null, getParentActivity());
                    if (!z2) {
                        deVar.r(500L);
                    }
                    ndc ndcVar3 = getMessagesController().l4;
                    ndcVar3.c.clear();
                    ndcVar3.e.clear();
                    int c = kh6.D0().c(hh6Var2, true, false, false, true, this.currentAccount, new bg7(this, deVar, z2, (byte) 25));
                    if (c != 0) {
                        deVar.setOnCancelListener(new s11(c, (byte) 1));
                    }
                    String str = hh6Var2.f;
                    String str2 = hh6Var3.f;
                    HashSet c0 = am9.c0();
                    HashSet hashSet = new HashSet(c0);
                    if (c0.contains(str2) && !c0.contains(str)) {
                        Collection.EL.removeIf(hashSet, new d56(str2, (byte) 0));
                    }
                    if (str != null && !"null".equals(str)) {
                        hashSet.add(str);
                    }
                    am9.f0(hashSet, Boolean.FALSE);
                    xi7.s1(this.currentAccount).l4.g();
                    xi7.s1(this.currentAccount).l4.i();
                    ndc.Q = null;
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(hh6 hh6Var) {
        hh6 hh6Var2;
        kh6 D0 = kh6.D0();
        int i = this.currentAccount;
        if (hh6Var.d != null) {
            if (!hh6Var.i() || hh6Var.k == Integer.MAX_VALUE) {
                if (D0.B == hh6Var) {
                    if (D0.z.getLanguage() != null) {
                        hh6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        hh6Var2 = null;
                    }
                    if (hh6Var2 == null) {
                        hh6Var2 = D0.F0(kh6.H0(D0.z));
                    }
                    if (hh6Var2 == null) {
                        hh6Var2 = D0.F0("en");
                    }
                    D0.d(hh6Var2, true, false, i);
                }
                D0.K.remove(hh6Var);
                D0.L.remove(hh6Var);
                D0.M.remove(hh6Var.b());
                D0.O.remove(hh6Var);
                D0.J.remove(hh6Var);
                D0.N.remove(hh6Var.b());
                new File(hh6Var.d).delete();
                D0.a1();
                e0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(hh6Var);
                }
                f56 f56Var = this.a;
                if (f56Var != null) {
                    f56Var.f();
                }
                f56 f56Var2 = this.c;
                if (f56Var2 != null) {
                    f56Var2.f();
                }
            }
        }
    }

    public final boolean k0(int i, View view) {
        boolean z;
        hh6 hh6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof jub)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    hh6Var = (hh6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    hh6Var = (hh6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    hh6Var = (hh6) this.f.get(i);
                }
                if (hh6Var != null && hh6Var.d != null && (!hh6Var.i() || hh6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    de deVar = alertDialog$Builder.a;
                    deVar.S = kh6.M0(2131751489, null);
                    deVar.U = bm.V2(kh6.a0("DeleteLocalizationText", null, 2131751490, hh6Var.a));
                    alertDialog$Builder.j(kh6.M0(2131751556, null), new g64(this, hh6Var, (byte) 10));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    showDialog(deVar);
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        lxb.X(textView, nwb.q7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            mf4.g(e, true);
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
        Utilities.g.b(new ui5(this, str, (byte) 22));
    }

    public final void n0() {
        if (this.simpleActionBar != null) {
            String M0 = kh6.M0(2131748792, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                xta xtaVar = this.simpleActionBar;
                t63 t63Var = t63.h;
                if (!xtaVar.N()) {
                    xtaVar.setTitle(M0);
                } else {
                    xtaVar.c.e(M0, true, 350L, t63Var);
                }
            }
        }
        f56 f56Var = this.a;
        if (f56Var != null) {
            f56Var.m(0, f56Var.b());
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        kh6 D0 = kh6.D0();
        int i = this.currentAccount;
        b56 b56Var = new b56(this, (byte) 0);
        String j0 = kh6.j0();
        if (xi7.s1(i).n4.E1.f() > 0) {
            SharedPreferences e1 = xi7.e1();
            if (!e1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new ah6(D0, j0, b56Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        e0();
        kh6.D0().V0(this.currentAccount, false);
        dv7.e().b(this, dv7.D4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.e().n(this, dv7.D4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        f56 f56Var = this.a;
        if (f56Var != null) {
            f56Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
