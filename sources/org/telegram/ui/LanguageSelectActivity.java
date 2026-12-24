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
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements f38 {
    public rc6 a;
    private int autoTranslationPosition;
    public uo9 b;
    public rc6 c;
    public ca4 d;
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
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131748693, null));
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 1));
        c5b a = this.simpleActionBar.E().a(0, 2131232517);
        a.N();
        a.H0 = new j40(this, (byte) 14);
        a.setSearchFieldHint(xo6.M0(2131745395, null));
        this.a = new rc6(this, context, false, (byte) 0);
        this.c = new rc6(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ca4 ca4Var = new ca4(context, null);
        this.d = ca4Var;
        ca4Var.setText(xo6.M0(2131747733, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        uo9 uo9Var = new uo9(context, null);
        this.b = uo9Var;
        uo9Var.z1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new di6(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        qc6 qc6Var = new qc6(this);
        qc6Var.n(400L);
        qc6Var.C = false;
        qc6Var.o(m93.h);
        this.b.setItemAnimator(qc6Var);
        frameLayout.addView(this.b, mgf.c(-1.0f, -1));
        frameLayout.addView(this.d, mgf.c(-1.0f, -1));
        this.b.setOnItemClickListener(new ep4(this, (byte) 10));
        this.b.setOnItemLongClickListener(new g75(this, (byte) 25));
        this.b.setOnScrollListener(new bt2(this, (byte) 25));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.H4 && this.a != null) {
            l0();
            cn.g3(new mc6(this, (byte) 1));
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.W6));
        arrayList.add(new p9c(this.b, 0, new Class[]{fc6.class}, new String[]{"checkImage"}, (Drawable[]) null, (o9c) null, l8c.vi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        nc6 nc6Var = new nc6(xo6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(xo6.D0().K);
        ArrayList arrayList = xo6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            uo6 uo6Var = (uo6) arrayList.get(i);
            if (uo6Var.k != Integer.MAX_VALUE) {
                this.f.add(uo6Var);
            } else {
                this.h.add(uo6Var);
            }
        }
        Collections.sort(this.f, nc6Var);
        Collections.sort(this.h, nc6Var);
    }

    public final boolean m0() {
        return getMessagesController().o4.u();
    }

    public final boolean n0() {
        return getMessagesController().o4.s();
    }

    public final void o0() {
        this.simpleActionBar.y(true);
        u0();
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        xo6 D0 = xo6.D0();
        int i = this.currentAccount;
        mc6 mc6Var = new mc6(this, (byte) 0);
        String j0 = xo6.j0();
        if (pq7.v1(i).r4.I1.f() > 0) {
            SharedPreferences f1 = pq7.f1();
            if (!f1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new no6(D0, j0, mc6Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        l0();
        xo6.D0().V0(this.currentAccount, false);
        j38.e().b(this, j38.H4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.e().n(this, j38.H4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        rc6 rc6Var = this.a;
        if (rc6Var != null) {
            rc6Var.f();
        }
    }

    public final void p0(int i, View view) {
        boolean z;
        uo6 uo6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            g5c g5cVar = null;
            if (view instanceof g5c) {
                if (!n0() && !m0()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int i2 = this.manualTranslationPosition;
                int i3 = j38.F1;
                if (i == i2) {
                    boolean z5 = !n0();
                    hqc hqcVar = getMessagesController().o4;
                    SharedPreferences.Editor edit = hqcVar.n.d4.edit();
                    hqcVar.s = Boolean.valueOf(z5);
                    edit.putBoolean("translate_button", z5).apply();
                    ((g5c) view).setChecked(z5);
                    j38.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean m0 = m0();
                    boolean z6 = !m0;
                    if (!m0 && !getUserConfig().p()) {
                        showDialog(new z19((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    hqc hqcVar2 = getMessagesController().o4;
                    SharedPreferences.Editor edit2 = hqcVar2.n.d4.edit();
                    hqcVar2.r = Boolean.valueOf(z6);
                    edit2.putBoolean("translate_chat_button", z6).apply();
                    j38.f(this.currentAccount).k(i3, new Object[0]);
                    ((g5c) view).setChecked(z6);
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
                        if (RecyclerView.U(childAt) == i4 && (childAt instanceof g5c)) {
                            g5cVar = (g5c) childAt;
                        }
                    }
                    if (g5cVar != null) {
                        g5cVar.setDivider(z4);
                    }
                    rc6 rc6Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        rc6Var.i(i6);
                    } else {
                        rc6Var.s(i6);
                    }
                }
            } else if (view instanceof b7c) {
                presentFragment(new rv9());
            } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof g6c)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    uo6Var = (uo6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    uo6Var = (uo6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    uo6Var = (uo6) this.f.get(i);
                }
                uo6 uo6Var2 = uo6Var;
                if (uo6Var2 != null) {
                    uo6 uo6Var3 = xo6.D0().B;
                    if (uo6Var3 == uo6Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ef efVar = new ef(3, null, getParentActivity());
                    if (!z2) {
                        efVar.r(500L);
                    }
                    hqc hqcVar3 = getMessagesController().o4;
                    hqcVar3.c.clear();
                    hqcVar3.e.clear();
                    int c = xo6.D0().c(uo6Var2, true, false, false, true, this.currentAccount, new xn7(this, efVar, z2, (byte) 26));
                    if (c != 0) {
                        efVar.setOnCancelListener(new j31(c, (byte) 1));
                    }
                    String str = uo6Var2.f;
                    String str2 = uo6Var3.f;
                    HashSet j0 = rv9.j0();
                    HashSet hashSet = new HashSet(j0);
                    if (j0.contains(str2) && !j0.contains(str)) {
                        Collection.EL.removeIf(hashSet, new oc6(str2, (byte) 0));
                    }
                    if (str != null && !"null".equals(str)) {
                        hashSet.add(str);
                    }
                    rv9.m0(hashSet, Boolean.FALSE);
                    pq7.v1(this.currentAccount).o4.g();
                    pq7.v1(this.currentAccount).o4.i();
                    hqc.T = null;
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void q0(uo6 uo6Var) {
        uo6 uo6Var2;
        xo6 D0 = xo6.D0();
        int i = this.currentAccount;
        if (uo6Var.d != null) {
            if (!uo6Var.i() || uo6Var.k == Integer.MAX_VALUE) {
                if (D0.B == uo6Var) {
                    if (D0.z.getLanguage() != null) {
                        uo6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        uo6Var2 = null;
                    }
                    if (uo6Var2 == null) {
                        uo6Var2 = D0.F0(xo6.H0(D0.z));
                    }
                    if (uo6Var2 == null) {
                        uo6Var2 = D0.F0("en");
                    }
                    D0.d(uo6Var2, true, false, i);
                }
                D0.K.remove(uo6Var);
                D0.L.remove(uo6Var);
                D0.M.remove(uo6Var.b());
                D0.O.remove(uo6Var);
                D0.J.remove(uo6Var);
                D0.N.remove(uo6Var.b());
                new File(uo6Var.d).delete();
                D0.a1();
                l0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(uo6Var);
                }
                rc6 rc6Var = this.a;
                if (rc6Var != null) {
                    rc6Var.f();
                }
                rc6 rc6Var2 = this.c;
                if (rc6Var2 != null) {
                    rc6Var2.f();
                }
            }
        }
    }

    public final boolean r0(int i, View view) {
        boolean z;
        uo6 uo6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof g6c)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    uo6Var = (uo6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    uo6Var = (uo6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    uo6Var = (uo6) this.f.get(i);
                }
                if (uo6Var != null && uo6Var.d != null && (!uo6Var.i() || uo6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = xo6.M0(2131751454, null);
                    efVar.X = cn.W2(xo6.a0("DeleteLocalizationText", null, 2131751455, uo6Var.a));
                    alertDialog$Builder.j(xo6.M0(2131751521, null), new x44(this, uo6Var, (byte) 13));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                    showDialog(efVar);
                    TextView textView = (TextView) efVar.d(-1);
                    if (textView != null) {
                        n9c.X(textView, l8c.k7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            tk4.g(e, true);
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
        Utilities.g.b(new pc6(this, str, (byte) 0));
    }

    public final void u0() {
        if (this.simpleActionBar != null) {
            String M0 = xo6.M0(2131748693, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                v4b v4bVar = this.simpleActionBar;
                m93 m93Var = m93.h;
                if (!v4bVar.N()) {
                    v4bVar.setTitle(M0);
                } else {
                    v4bVar.c.f(M0, true, 350L, m93Var);
                }
            }
        }
        rc6 rc6Var = this.a;
        if (rc6Var != null) {
            rc6Var.m(0, rc6Var.b());
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
