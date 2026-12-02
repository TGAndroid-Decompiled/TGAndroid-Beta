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
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements kr7 {
    public p26 a;
    private int autoTranslationPosition;
    public ub9 b;
    public p26 c;
    public j44 d;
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
        hashSet.add(Integer.valueOf(etb.A6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ue6.M0(2131748800, null));
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 1));
        sqa a = this.simpleActionBar.F().a(0, 2131232506);
        a.N();
        a.E0 = new b20(this, (byte) 14);
        a.setSearchFieldHint(ue6.M0(2131745551, null));
        this.a = new p26(this, context, false, (byte) 0);
        this.c = new p26(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.d = j44Var;
        j44Var.setText(ue6.M0(2131747885, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        ub9 ub9Var = new ub9(context, null);
        this.b = ub9Var;
        ub9Var.x1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new a86(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        o26 o26Var = new o26(this);
        o26Var.n(400L);
        o26Var.C = false;
        o26Var.o(q53.h);
        this.b.setItemAnimator(o26Var);
        frameLayout.addView(this.b, vxe.c(-1.0f, -1));
        frameLayout.addView(this.d, vxe.c(-1.0f, -1));
        this.b.setOnItemClickListener(new aj4(this, (byte) 8));
        this.b.setOnItemLongClickListener(new t25(this, (byte) 22));
        this.b.setOnScrollListener(new tp2(this, (byte) 23));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.B4 && this.a != null) {
            e0();
            gl.d3(new l26(this, (byte) 1));
        }
    }

    public final void e0() {
        m26 m26Var = new m26(ue6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(ue6.D0().K);
        ArrayList arrayList = ue6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            re6 re6Var = (re6) arrayList.get(i);
            if (re6Var.k != Integer.MAX_VALUE) {
                this.f.add(re6Var);
            } else {
                this.h.add(re6Var);
            }
        }
        Collections.sort(this.f, m26Var);
        Collections.sort(this.h, m26Var);
    }

    public final boolean f0() {
        return getMessagesController().j4.t();
    }

    public final boolean g0() {
        return getMessagesController().j4.r();
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.c7));
        arrayList.add(new eub(this.b, 0, new Class[]{e26.class}, new String[]{"checkImage"}, (Drawable[]) null, (dub) null, etb.Di));
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.x(true);
        n0();
    }

    public final void i0(int i, View view) {
        boolean z;
        re6 re6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            bqb bqbVar = null;
            if (view instanceof bqb) {
                if (!g0() && !f0()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int i2 = this.manualTranslationPosition;
                int i3 = or7.D1;
                if (i == i2) {
                    boolean z5 = !g0();
                    gac gacVar = getMessagesController().j4;
                    SharedPreferences.Editor edit = gacVar.n.Y3.edit();
                    gacVar.s = Boolean.valueOf(z5);
                    edit.putBoolean("translate_button", z5).apply();
                    ((bqb) view).setChecked(z5);
                    or7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean f0 = f0();
                    boolean z6 = !f0;
                    if (!f0 && !getUserConfig().p()) {
                        showDialog(new op8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    gac gacVar2 = getMessagesController().j4;
                    SharedPreferences.Editor edit2 = gacVar2.n.Y3.edit();
                    gacVar2.r = Boolean.valueOf(z6);
                    edit2.putBoolean("translate_chat_button", z6).apply();
                    or7.f(this.currentAccount).k(i3, new Object[0]);
                    ((bqb) view).setChecked(z6);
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
                        if (RecyclerView.S(childAt) == i4 && (childAt instanceof bqb)) {
                            bqbVar = (bqb) childAt;
                        }
                    }
                    if (bqbVar != null) {
                        bqbVar.setDivider(z4);
                    }
                    p26 p26Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        p26Var.i(i6);
                    } else {
                        p26Var.s(i6);
                    }
                }
            } else if (view instanceof vrb) {
                presentFragment(new zi9());
            } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof arb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    re6Var = (re6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    re6Var = (re6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    re6Var = (re6) this.f.get(i);
                }
                re6 re6Var2 = re6Var;
                if (re6Var2 != null) {
                    re6 re6Var3 = ue6.D0().B;
                    if (re6Var3 == re6Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hd hdVar = new hd(3, null, getParentActivity());
                    if (!z2) {
                        hdVar.q(500L);
                    }
                    gac gacVar3 = getMessagesController().j4;
                    gacVar3.c.clear();
                    gacVar3.e.clear();
                    int c = ue6.D0().c(re6Var2, true, false, false, true, this.currentAccount, new kd7(this, hdVar, z2, (byte) 25));
                    if (c != 0) {
                        hdVar.setOnCancelListener(new v01(c, (byte) 1));
                    }
                    String str = re6Var2.f;
                    String str2 = re6Var3.f;
                    HashSet c0 = zi9.c0();
                    HashSet hashSet = new HashSet(c0);
                    if (c0.contains(str2) && !c0.contains(str)) {
                        Collection.EL.removeIf(hashSet, new n26(str2, (byte) 0));
                    }
                    if (str != null && !"null".equals(str)) {
                        hashSet.add(str);
                    }
                    zi9.f0(hashSet, Boolean.FALSE);
                    fg7.s1(this.currentAccount).j4.f();
                    fg7.s1(this.currentAccount).j4.h();
                    gac.P = null;
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(re6 re6Var) {
        re6 re6Var2;
        ue6 D0 = ue6.D0();
        int i = this.currentAccount;
        if (re6Var.d != null) {
            if (!re6Var.i() || re6Var.k == Integer.MAX_VALUE) {
                if (D0.B == re6Var) {
                    if (D0.z.getLanguage() != null) {
                        re6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        re6Var2 = null;
                    }
                    if (re6Var2 == null) {
                        re6Var2 = D0.F0(ue6.H0(D0.z));
                    }
                    if (re6Var2 == null) {
                        re6Var2 = D0.F0("en");
                    }
                    D0.d(re6Var2, true, false, i);
                }
                D0.K.remove(re6Var);
                D0.L.remove(re6Var);
                D0.M.remove(re6Var.b());
                D0.O.remove(re6Var);
                D0.J.remove(re6Var);
                D0.N.remove(re6Var.b());
                new File(re6Var.d).delete();
                D0.a1();
                e0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(re6Var);
                }
                p26 p26Var = this.a;
                if (p26Var != null) {
                    p26Var.f();
                }
                p26 p26Var2 = this.c;
                if (p26Var2 != null) {
                    p26Var2.f();
                }
            }
        }
    }

    public final boolean k0(int i, View view) {
        boolean z;
        re6 re6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof arb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    re6Var = (re6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    re6Var = (re6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    re6Var = (re6) this.f.get(i);
                }
                if (re6Var != null && re6Var.d != null && (!re6Var.i() || re6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = ue6.M0(2131751488, null);
                    hdVar.U = gl.T2(ue6.a0("DeleteLocalizationText", null, 2131751489, re6Var.a));
                    alertDialog$Builder.j(ue6.M0(2131751555, null), new c54(this, re6Var, (byte) 10));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    showDialog(hdVar);
                    TextView textView = (TextView) hdVar.c(-1);
                    if (textView != null) {
                        cub.X(textView, etb.q7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            zd4.g(e, true);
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
        Utilities.g.c(new tj5(this, str, (byte) 17));
    }

    public final void n0() {
        if (this.simpleActionBar != null) {
            String M0 = ue6.M0(2131748800, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                lqa lqaVar = this.simpleActionBar;
                q53 q53Var = q53.h;
                if (!lqaVar.O()) {
                    lqaVar.setTitle(M0);
                } else {
                    lqaVar.c.e(M0, true, 350L, q53Var);
                }
            }
        }
        p26 p26Var = this.a;
        if (p26Var != null) {
            p26Var.l(0, p26Var.b());
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        ue6 D0 = ue6.D0();
        int i = this.currentAccount;
        l26 l26Var = new l26(this, (byte) 0);
        String j0 = ue6.j0();
        if (fg7.s1(i).l4.C1.f() > 0) {
            SharedPreferences e1 = fg7.e1();
            if (!e1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new ke6(D0, j0, l26Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        e0();
        ue6.D0().V0(this.currentAccount, false);
        or7.e().b(this, or7.B4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.e().n(this, or7.B4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        p26 p26Var = this.a;
        if (p26Var != null) {
            p26Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
