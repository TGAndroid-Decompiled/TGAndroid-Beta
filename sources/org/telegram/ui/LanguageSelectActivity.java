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
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements r28 {
    public oc6 a;
    private int autoTranslationPosition;
    public un9 b;
    public oc6 c;
    public aa4 d;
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
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131748696, null));
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 1));
        c4b a = this.simpleActionBar.F().a(0, 2131232517);
        a.N();
        a.H0 = new j40(this, (byte) 14);
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        this.a = new oc6(this, context, false, (byte) 0);
        this.c = new oc6(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        aa4 aa4Var = new aa4(context, null);
        this.d = aa4Var;
        aa4Var.setText(uo6.M0(2131747736, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new bi6(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        nc6 nc6Var = new nc6(this);
        nc6Var.n(400L);
        nc6Var.C = false;
        nc6Var.o(k93.h);
        this.b.setItemAnimator(nc6Var);
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        frameLayout.addView(this.d, eff.c(-1.0f, -1));
        this.b.setOnItemClickListener(new cp4(this, (byte) 10));
        this.b.setOnItemLongClickListener(new w55(this, (byte) 26));
        this.b.setOnScrollListener(new zs2(this, (byte) 25));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.H4 && this.a != null) {
            l0();
            cn.g3(new jc6(this, (byte) 1));
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
        arrayList.add(new h8c(this.b, 0, new Class[]{cc6.class}, new String[]{"checkImage"}, (Drawable[]) null, (g8c) null, d7c.vi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        kc6 kc6Var = new kc6(uo6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(uo6.D0().K);
        ArrayList arrayList = uo6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ro6 ro6Var = (ro6) arrayList.get(i);
            if (ro6Var.k != Integer.MAX_VALUE) {
                this.f.add(ro6Var);
            } else {
                this.h.add(ro6Var);
            }
        }
        Collections.sort(this.f, kc6Var);
        Collections.sort(this.h, kc6Var);
    }

    public final boolean m0() {
        return getMessagesController().o4.u();
    }

    public final boolean n0() {
        return getMessagesController().o4.s();
    }

    public final void o0() {
        this.simpleActionBar.z(true);
        v0();
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        uo6 D0 = uo6.D0();
        int i = this.currentAccount;
        jc6 jc6Var = new jc6(this, (byte) 0);
        String j0 = uo6.j0();
        if (cq7.w1(i).r4.I1.f() > 0) {
            SharedPreferences g1 = cq7.g1();
            if (!g1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new ko6(D0, j0, jc6Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        l0();
        uo6.D0().V0(this.currentAccount, false);
        v28.e().b(this, v28.H4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.e().n(this, v28.H4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        oc6 oc6Var = this.a;
        if (oc6Var != null) {
            oc6Var.f();
        }
    }

    public final void p0(int i, View view) {
        boolean z;
        ro6 ro6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            a4c a4cVar = null;
            if (view instanceof a4c) {
                if (!n0() && !m0()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int i2 = this.manualTranslationPosition;
                int i3 = v28.F1;
                if (i == i2) {
                    boolean z5 = !n0();
                    yoc yocVar = getMessagesController().o4;
                    SharedPreferences.Editor edit = yocVar.n.d4.edit();
                    yocVar.s = Boolean.valueOf(z5);
                    edit.putBoolean("translate_button", z5).apply();
                    ((a4c) view).setChecked(z5);
                    v28.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean m0 = m0();
                    boolean z6 = !m0;
                    if (!m0 && !getUserConfig().p()) {
                        showDialog(new a19((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    yoc yocVar2 = getMessagesController().o4;
                    SharedPreferences.Editor edit2 = yocVar2.n.d4.edit();
                    yocVar2.r = Boolean.valueOf(z6);
                    edit2.putBoolean("translate_chat_button", z6).apply();
                    v28.f(this.currentAccount).k(i3, new Object[0]);
                    ((a4c) view).setChecked(z6);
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
                        if (RecyclerView.U(childAt) == i4 && (childAt instanceof a4c)) {
                            a4cVar = (a4c) childAt;
                        }
                    }
                    if (a4cVar != null) {
                        a4cVar.setDivider(z4);
                    }
                    oc6 oc6Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        oc6Var.i(i6);
                    } else {
                        oc6Var.s(i6);
                    }
                }
            } else if (view instanceof u5c) {
                presentFragment(new ru9());
            } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof z4c)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    ro6Var = (ro6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    ro6Var = (ro6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    ro6Var = (ro6) this.f.get(i);
                }
                ro6 ro6Var2 = ro6Var;
                if (ro6Var2 != null) {
                    ro6 ro6Var3 = uo6.D0().B;
                    if (ro6Var3 == ro6Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ef efVar = new ef(3, null, getParentActivity());
                    if (!z2) {
                        efVar.r(500L);
                    }
                    yoc yocVar3 = getMessagesController().o4;
                    yocVar3.c.clear();
                    yocVar3.e.clear();
                    int c = uo6.D0().c(ro6Var2, true, false, false, true, this.currentAccount, new jn7(this, efVar, z2, (byte) 26));
                    if (c != 0) {
                        efVar.setOnCancelListener(new h31(c, (byte) 1));
                    }
                    String str = ro6Var2.f;
                    String str2 = ro6Var3.f;
                    HashSet j0 = ru9.j0();
                    HashSet hashSet = new HashSet(j0);
                    if (j0.contains(str2) && !j0.contains(str)) {
                        Collection.EL.removeIf(hashSet, new lc6(str2, (byte) 0));
                    }
                    if (str != null && !"null".equals(str)) {
                        hashSet.add(str);
                    }
                    ru9.m0(hashSet, Boolean.FALSE);
                    cq7.w1(this.currentAccount).o4.g();
                    cq7.w1(this.currentAccount).o4.i();
                    yoc.T = null;
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void q0(ro6 ro6Var) {
        ro6 ro6Var2;
        uo6 D0 = uo6.D0();
        int i = this.currentAccount;
        if (ro6Var.d != null) {
            if (!ro6Var.i() || ro6Var.k == Integer.MAX_VALUE) {
                if (D0.B == ro6Var) {
                    if (D0.z.getLanguage() != null) {
                        ro6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        ro6Var2 = null;
                    }
                    if (ro6Var2 == null) {
                        ro6Var2 = D0.F0(uo6.H0(D0.z));
                    }
                    if (ro6Var2 == null) {
                        ro6Var2 = D0.F0("en");
                    }
                    D0.d(ro6Var2, true, false, i);
                }
                D0.K.remove(ro6Var);
                D0.L.remove(ro6Var);
                D0.M.remove(ro6Var.b());
                D0.O.remove(ro6Var);
                D0.J.remove(ro6Var);
                D0.N.remove(ro6Var.b());
                new File(ro6Var.d).delete();
                D0.a1();
                l0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(ro6Var);
                }
                oc6 oc6Var = this.a;
                if (oc6Var != null) {
                    oc6Var.f();
                }
                oc6 oc6Var2 = this.c;
                if (oc6Var2 != null) {
                    oc6Var2.f();
                }
            }
        }
    }

    public final boolean r0(int i, View view) {
        boolean z;
        ro6 ro6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof z4c)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    ro6Var = (ro6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    ro6Var = (ro6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    ro6Var = (ro6) this.f.get(i);
                }
                if (ro6Var != null && ro6Var.d != null && (!ro6Var.i() || ro6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = uo6.M0(2131751454, null);
                    efVar.X = cn.W2(uo6.a0("DeleteLocalizationText", null, 2131751455, ro6Var.a));
                    alertDialog$Builder.j(uo6.M0(2131751521, null), new v44(this, ro6Var, (byte) 13));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    showDialog(efVar);
                    TextView textView = (TextView) efVar.d(-1);
                    if (textView != null) {
                        f8c.X(textView, d7c.k7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            rk4.g(e, true);
            return true;
        }
    }

    public final void s0() {
        if (!this.isPaused) {
            v0();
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
        Utilities.g.b(new mc6(this, str, (byte) 0));
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        if (this.simpleActionBar != null) {
            String M0 = uo6.M0(2131748696, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                v3b v3bVar = this.simpleActionBar;
                k93 k93Var = k93.h;
                if (!v3bVar.O()) {
                    v3bVar.setTitle(M0);
                } else {
                    v3bVar.c.f(M0, true, 350L, k93Var);
                }
            }
        }
        oc6 oc6Var = this.a;
        if (oc6Var != null) {
            oc6Var.m(0, oc6Var.b());
        }
    }
}
