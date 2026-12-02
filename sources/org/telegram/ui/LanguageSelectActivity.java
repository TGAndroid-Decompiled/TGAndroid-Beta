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
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements as7 {
    public k36 a;
    private int autoTranslationPosition;
    public mc9 b;
    public k36 c;
    public e54 d;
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
        hashSet.add(Integer.valueOf(xtb.A6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.b7));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
        hashSet.add(Integer.valueOf(xtb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(pf6.M0(2131748800, null));
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null && ((ActionBarLayout) ro5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new yv5(this, (byte) 1));
        ira a = this.simpleActionBar.E().a(0, 2131232506);
        a.N();
        a.E0 = new o20(this, (byte) 14);
        a.setSearchFieldHint(pf6.M0(2131745551, null));
        this.a = new k36(this, context, false, (byte) 0);
        this.c = new k36(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        e54 e54Var = new e54(context, null);
        this.d = e54Var;
        e54Var.setText(pf6.M0(2131747885, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new v86(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        j36 j36Var = new j36(this);
        j36Var.n(400L);
        j36Var.C = false;
        j36Var.o(j63.h);
        this.b.setItemAnimator(j36Var);
        frameLayout.addView(this.b, tye.c(-1.0f, -1));
        frameLayout.addView(this.d, tye.c(-1.0f, -1));
        this.b.setOnItemClickListener(new vj4(this, (byte) 8));
        this.b.setOnItemLongClickListener(new o35(this, (byte) 22));
        this.b.setOnScrollListener(new gq2(this, (byte) 23));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.B4 && this.a != null) {
            e0();
            ol.d3(new g36(this, (byte) 1));
        }
    }

    public final void e0() {
        h36 h36Var = new h36(pf6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(pf6.D0().K);
        ArrayList arrayList = pf6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            mf6 mf6Var = (mf6) arrayList.get(i);
            if (mf6Var.k != Integer.MAX_VALUE) {
                this.f.add(mf6Var);
            } else {
                this.h.add(mf6Var);
            }
        }
        Collections.sort(this.f, h36Var);
        Collections.sort(this.h, h36Var);
    }

    public final boolean f0() {
        return getMessagesController().j4.t();
    }

    public final boolean g0() {
        return getMessagesController().j4.r();
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.c7));
        arrayList.add(new xub(this.b, 0, new Class[]{z26.class}, new String[]{"checkImage"}, (Drawable[]) null, (wub) null, xtb.Di));
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.w(true);
        n0();
    }

    public final void i0(int i, View view) {
        boolean z;
        mf6 mf6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            uqb uqbVar = null;
            if (view instanceof uqb) {
                if (!g0() && !f0()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int i2 = this.manualTranslationPosition;
                int i3 = es7.D1;
                if (i == i2) {
                    boolean z5 = !g0();
                    zac zacVar = getMessagesController().j4;
                    SharedPreferences.Editor edit = zacVar.n.Y3.edit();
                    zacVar.s = Boolean.valueOf(z5);
                    edit.putBoolean("translate_button", z5).apply();
                    ((uqb) view).setChecked(z5);
                    es7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean f0 = f0();
                    boolean z6 = !f0;
                    if (!f0 && !getUserConfig().p()) {
                        showDialog(new dq8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    zac zacVar2 = getMessagesController().j4;
                    SharedPreferences.Editor edit2 = zacVar2.n.Y3.edit();
                    zacVar2.r = Boolean.valueOf(z6);
                    edit2.putBoolean("translate_chat_button", z6).apply();
                    es7.f(this.currentAccount).k(i3, new Object[0]);
                    ((uqb) view).setChecked(z6);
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
                        if (RecyclerView.S(childAt) == i4 && (childAt instanceof uqb)) {
                            uqbVar = (uqb) childAt;
                        }
                    }
                    if (uqbVar != null) {
                        uqbVar.setDivider(z4);
                    }
                    k36 k36Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        k36Var.i(i6);
                    } else {
                        k36Var.s(i6);
                    }
                }
            } else if (view instanceof osb) {
                presentFragment(new pj9());
            } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof trb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    mf6Var = (mf6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    mf6Var = (mf6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    mf6Var = (mf6) this.f.get(i);
                }
                mf6 mf6Var2 = mf6Var;
                if (mf6Var2 != null) {
                    mf6 mf6Var3 = pf6.D0().B;
                    if (mf6Var3 == mf6Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    pd pdVar = new pd(3, null, getParentActivity());
                    if (!z2) {
                        pdVar.q(500L);
                    }
                    zac zacVar3 = getMessagesController().j4;
                    zacVar3.c.clear();
                    zacVar3.e.clear();
                    int c = pf6.D0().c(mf6Var2, true, false, false, true, this.currentAccount, new de7(this, pdVar, z2, (byte) 25));
                    if (c != 0) {
                        pdVar.setOnCancelListener(new h11(c, (byte) 1));
                    }
                    String str = mf6Var2.f;
                    String str2 = mf6Var3.f;
                    HashSet c0 = pj9.c0();
                    HashSet hashSet = new HashSet(c0);
                    if (c0.contains(str2) && !c0.contains(str)) {
                        Collection.EL.removeIf(hashSet, new i36(str2, (byte) 0));
                    }
                    if (str != null && !"null".equals(str)) {
                        hashSet.add(str);
                    }
                    pj9.f0(hashSet, Boolean.FALSE);
                    zg7.s1(this.currentAccount).j4.f();
                    zg7.s1(this.currentAccount).j4.h();
                    zac.P = null;
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(mf6 mf6Var) {
        mf6 mf6Var2;
        pf6 D0 = pf6.D0();
        int i = this.currentAccount;
        if (mf6Var.d != null) {
            if (!mf6Var.i() || mf6Var.k == Integer.MAX_VALUE) {
                if (D0.B == mf6Var) {
                    if (D0.z.getLanguage() != null) {
                        mf6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        mf6Var2 = null;
                    }
                    if (mf6Var2 == null) {
                        mf6Var2 = D0.F0(pf6.H0(D0.z));
                    }
                    if (mf6Var2 == null) {
                        mf6Var2 = D0.F0("en");
                    }
                    D0.d(mf6Var2, true, false, i);
                }
                D0.K.remove(mf6Var);
                D0.L.remove(mf6Var);
                D0.M.remove(mf6Var.b());
                D0.O.remove(mf6Var);
                D0.J.remove(mf6Var);
                D0.N.remove(mf6Var.b());
                new File(mf6Var.d).delete();
                D0.a1();
                e0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(mf6Var);
                }
                k36 k36Var = this.a;
                if (k36Var != null) {
                    k36Var.f();
                }
                k36 k36Var2 = this.c;
                if (k36Var2 != null) {
                    k36Var2.f();
                }
            }
        }
    }

    public final boolean k0(int i, View view) {
        boolean z;
        mf6 mf6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof trb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    mf6Var = (mf6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    mf6Var = (mf6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    mf6Var = (mf6) this.f.get(i);
                }
                if (mf6Var != null && mf6Var.d != null && (!mf6Var.i() || mf6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = pf6.M0(2131751488, null);
                    pdVar.U = ol.T2(pf6.a0("DeleteLocalizationText", null, 2131751489, mf6Var.a));
                    alertDialog$Builder.j(pf6.M0(2131751555, null), new x54(this, mf6Var, (byte) 10));
                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                    showDialog(pdVar);
                    TextView textView = (TextView) pdVar.c(-1);
                    if (textView != null) {
                        vub.X(textView, xtb.q7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            ve4.g(e, true);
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
        Utilities.g.c(new ok5(this, str, (byte) 17));
    }

    public final void n0() {
        if (this.simpleActionBar != null) {
            String M0 = pf6.M0(2131748800, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                bra braVar = this.simpleActionBar;
                j63 j63Var = j63.h;
                if (!braVar.O()) {
                    braVar.setTitle(M0);
                } else {
                    braVar.c.e(M0, true, 350L, j63Var);
                }
            }
        }
        k36 k36Var = this.a;
        if (k36Var != null) {
            k36Var.m(0, k36Var.b());
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        pf6 D0 = pf6.D0();
        int i = this.currentAccount;
        g36 g36Var = new g36(this, (byte) 0);
        String j0 = pf6.j0();
        if (zg7.s1(i).l4.C1.f() > 0) {
            SharedPreferences e1 = zg7.e1();
            if (!e1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new ff6(D0, j0, g36Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        e0();
        pf6.D0().V0(this.currentAccount, false);
        es7.e().b(this, es7.B4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.e().n(this, es7.B4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        k36 k36Var = this.a;
        if (k36Var != null) {
            k36Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
