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
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements ap7 {
    public p06 a;
    private int autoTranslationPosition;
    public l99 b;
    public p06 c;
    public k34 d;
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
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    public final void c0() {
        m06 m06Var = new m06(sc6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(sc6.D0().K);
        ArrayList arrayList = sc6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qc6 qc6Var = (qc6) arrayList.get(i);
            if (qc6Var.k != Integer.MAX_VALUE) {
                this.f.add(qc6Var);
            } else {
                this.h.add(qc6Var);
            }
        }
        Collections.sort(this.f, m06Var);
        Collections.sort(this.h, m06Var);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(sc6.M0(2131748800, null));
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 2));
        doa a = this.simpleActionBar.v().a(0, 2131232505);
        a.N();
        a.C0 = new q10(this, (byte) 14);
        a.setSearchFieldHint(sc6.M0(2131745556, null));
        this.a = new p06(this, context, false, (byte) 0);
        this.c = new p06(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        k34 k34Var = new k34(context, null);
        this.d = k34Var;
        k34Var.setText(sc6.M0(2131747890, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        l99 l99Var = new l99(context, null);
        this.b = l99Var;
        l99Var.u1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new a66(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        o06 o06Var = new o06(this);
        o06Var.n(400L);
        o06Var.C = false;
        o06Var.o(t43.h);
        this.b.setItemAnimator(o06Var);
        frameLayout.addView(this.b, que.c(-1.0f, -1));
        frameLayout.addView(this.d, que.c(-1.0f, -1));
        this.b.setOnItemClickListener(new wh4(this, (byte) 8));
        this.b.setOnItemLongClickListener(new b15(this, (byte) 22));
        this.b.setOnScrollListener(new cp2(this, (byte) 22));
        return this.fragmentView;
    }

    public final boolean d0() {
        return getMessagesController().j4.t();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.B4 && this.a != null) {
            c0();
            gl.d3(new l06(this, (byte) 1));
        }
    }

    public final boolean e0() {
        return getMessagesController().j4.r();
    }

    public final void f0() {
        this.simpleActionBar.o(true);
        l0();
    }

    public final void g0(int i, View view) {
        boolean z;
        qc6 qc6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            lnb lnbVar = null;
            if (view instanceof lnb) {
                if (!e0() && !d0()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int i2 = this.manualTranslationPosition;
                int i3 = ep7.D1;
                if (i == i2) {
                    boolean z5 = !e0();
                    r7c r7cVar = getMessagesController().j4;
                    SharedPreferences.Editor edit = r7cVar.n.Y3.edit();
                    r7cVar.s = Boolean.valueOf(z5);
                    edit.putBoolean("translate_button", z5).apply();
                    ((lnb) view).setChecked(z5);
                    ep7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean d0 = d0();
                    boolean z6 = !d0;
                    if (!d0 && !getUserConfig().p()) {
                        showDialog(new an8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    r7c r7cVar2 = getMessagesController().j4;
                    SharedPreferences.Editor edit2 = r7cVar2.n.Y3.edit();
                    r7cVar2.r = Boolean.valueOf(z6);
                    edit2.putBoolean("translate_chat_button", z6).apply();
                    ep7.f(this.currentAccount).k(i3, new Object[0]);
                    ((lnb) view).setChecked(z6);
                }
                if (!e0() && !d0()) {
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
                        if (RecyclerView.S(childAt) == i4 && (childAt instanceof lnb)) {
                            lnbVar = (lnb) childAt;
                        }
                    }
                    if (lnbVar != null) {
                        lnbVar.setDivider(z4);
                    }
                    p06 p06Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        p06Var.i(i6);
                    } else {
                        p06Var.s(i6);
                    }
                }
            } else if (view instanceof gpb) {
                presentFragment(new og9());
            } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof kob)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    qc6Var = (qc6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    qc6Var = (qc6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    qc6Var = (qc6) this.f.get(i);
                }
                qc6 qc6Var2 = qc6Var;
                if (qc6Var2 != null) {
                    qc6 qc6Var3 = sc6.D0().B;
                    if (qc6Var3 == qc6Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hd hdVar = new hd(3, null, getParentActivity());
                    if (!z2) {
                        hdVar.q(500L);
                    }
                    r7c r7cVar3 = getMessagesController().j4;
                    r7cVar3.c.clear();
                    r7cVar3.e.clear();
                    int c = sc6.D0().c(qc6Var2, true, false, false, true, this.currentAccount, new hb7(this, hdVar, z2, (byte) 25));
                    if (c != 0) {
                        hdVar.setOnCancelListener(new k01(c, (byte) 1));
                    }
                    String str = qc6Var2.f;
                    String str2 = qc6Var3.f;
                    HashSet a0 = og9.a0();
                    HashSet hashSet = new HashSet(a0);
                    if (a0.contains(str2) && !a0.contains(str)) {
                        Collection.EL.removeIf(hashSet, new n06(str2, (byte) 0));
                    }
                    if (str != null && !"null".equals(str)) {
                        hashSet.add(str);
                    }
                    og9.d0(hashSet, Boolean.FALSE);
                    ce7.s1(this.currentAccount).j4.f();
                    ce7.s1(this.currentAccount).j4.h();
                    r7c.P = null;
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
        arrayList.add(new prb(this.b, 0, new Class[]{e06.class}, new String[]{"checkImage"}, (Drawable[]) null, (orb) null, pqb.Di));
        return arrayList;
    }

    public final void h0(qc6 qc6Var) {
        qc6 qc6Var2;
        sc6 D0 = sc6.D0();
        int i = this.currentAccount;
        if (qc6Var.d != null) {
            if (!qc6Var.i() || qc6Var.k == Integer.MAX_VALUE) {
                if (D0.B == qc6Var) {
                    if (D0.z.getLanguage() != null) {
                        qc6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        qc6Var2 = null;
                    }
                    if (qc6Var2 == null) {
                        qc6Var2 = D0.F0(sc6.H0(D0.z));
                    }
                    if (qc6Var2 == null) {
                        qc6Var2 = D0.F0("en");
                    }
                    D0.d(qc6Var2, true, false, i);
                }
                D0.K.remove(qc6Var);
                D0.L.remove(qc6Var);
                D0.M.remove(qc6Var.b());
                D0.O.remove(qc6Var);
                D0.J.remove(qc6Var);
                D0.N.remove(qc6Var.b());
                new File(qc6Var.d).delete();
                D0.a1();
                c0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(qc6Var);
                }
                p06 p06Var = this.a;
                if (p06Var != null) {
                    p06Var.f();
                }
                p06 p06Var2 = this.c;
                if (p06Var2 != null) {
                    p06Var2.f();
                }
            }
        }
    }

    public final boolean i0(int i, View view) {
        boolean z;
        qc6 qc6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof kob)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    qc6Var = (qc6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    qc6Var = (qc6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    qc6Var = (qc6) this.f.get(i);
                }
                if (qc6Var != null && qc6Var.d != null && (!qc6Var.i() || qc6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = sc6.M0(2131751488, null);
                    hdVar.U = gl.T2(sc6.a0("DeleteLocalizationText", null, 2131751489, qc6Var.a));
                    alertDialog$Builder.j(sc6.M0(2131751555, null), new d44(this, qc6Var, (byte) 10));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    showDialog(hdVar);
                    TextView textView = (TextView) hdVar.c(-1);
                    if (textView != null) {
                        nrb.X(textView, pqb.q7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            yc4.g(e, true);
            return true;
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (!this.isPaused) {
            l0();
        }
    }

    public final void k0(String str) {
        if (str == null) {
            this.e = null;
            if (this.b != null) {
                this.d.setVisibility(8);
                this.b.setAdapter(this.a);
                return;
            }
            return;
        }
        Utilities.g.c(new sh5(this, str, (byte) 17));
    }

    public final void l0() {
        if (this.simpleActionBar != null) {
            String M0 = sc6.M0(2131748800, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                this.simpleActionBar.K(M0, true, 350L, t43.h);
            }
        }
        p06 p06Var = this.a;
        if (p06Var != null) {
            p06Var.l(0, p06Var.b());
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        sc6 D0 = sc6.D0();
        int i = this.currentAccount;
        l06 l06Var = new l06(this, (byte) 0);
        String j0 = sc6.j0();
        if (ce7.s1(i).l4.B1.f() > 0) {
            SharedPreferences e1 = ce7.e1();
            if (!e1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new jc6(D0, j0, l06Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        c0();
        sc6.D0().V0(this.currentAccount, false);
        ep7.e().b(this, ep7.B4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.e().n(this, ep7.B4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        p06 p06Var = this.a;
        if (p06Var != null) {
            p06Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
