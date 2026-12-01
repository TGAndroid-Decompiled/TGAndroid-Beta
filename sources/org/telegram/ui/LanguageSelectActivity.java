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
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements jr7 {
    public q26 a;
    private int autoTranslationPosition;
    public tb9 b;
    public q26 c;
    public k44 d;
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
        hashSet.add(Integer.valueOf(ctb.A6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ve6.M0(2131748800, null));
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ev5(this, (byte) 1));
        rqa a = this.simpleActionBar.F().a(0, 2131232505);
        a.N();
        a.E0 = new b20(this, (byte) 14);
        a.setSearchFieldHint(ve6.M0(2131745556, null));
        this.a = new q26(this, context, false, (byte) 0);
        this.c = new q26(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        k44 k44Var = new k44(context, null);
        this.d = k44Var;
        k44Var.setText(ve6.M0(2131747890, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        tb9 tb9Var = new tb9(context, null);
        this.b = tb9Var;
        tb9Var.x1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new b86(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        p26 p26Var = new p26(this);
        p26Var.n(400L);
        p26Var.C = false;
        p26Var.o(q53.h);
        this.b.setItemAnimator(p26Var);
        frameLayout.addView(this.b, uxe.c(-1.0f, -1));
        frameLayout.addView(this.d, uxe.c(-1.0f, -1));
        this.b.setOnItemClickListener(new bj4(this, (byte) 8));
        this.b.setOnItemLongClickListener(new u25(this, (byte) 22));
        this.b.setOnScrollListener(new tp2(this, (byte) 23));
        return this.fragmentView;
    }

    public final void d0() {
        n26 n26Var = new n26(ve6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(ve6.D0().K);
        ArrayList arrayList = ve6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            se6 se6Var = (se6) arrayList.get(i);
            if (se6Var.k != Integer.MAX_VALUE) {
                this.f.add(se6Var);
            } else {
                this.h.add(se6Var);
            }
        }
        Collections.sort(this.f, n26Var);
        Collections.sort(this.h, n26Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.B4 && this.a != null) {
            d0();
            gl.d3(new m26(this, (byte) 1));
        }
    }

    public final boolean e0() {
        return getMessagesController().j4.t();
    }

    public final boolean f0() {
        return getMessagesController().j4.r();
    }

    public final void g0() {
        this.simpleActionBar.x(true);
        m0();
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.c7));
        arrayList.add(new cub(this.b, 0, new Class[]{f26.class}, new String[]{"checkImage"}, (Drawable[]) null, (bub) null, ctb.Di));
        return arrayList;
    }

    public final void h0(int i, View view) {
        boolean z;
        se6 se6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            zpb zpbVar = null;
            if (view instanceof zpb) {
                if (!f0() && !e0()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int i2 = this.manualTranslationPosition;
                int i3 = nr7.D1;
                if (i == i2) {
                    boolean z5 = !f0();
                    dac dacVar = getMessagesController().j4;
                    SharedPreferences.Editor edit = dacVar.n.Y3.edit();
                    dacVar.s = Boolean.valueOf(z5);
                    edit.putBoolean("translate_button", z5).apply();
                    ((zpb) view).setChecked(z5);
                    nr7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean e0 = e0();
                    boolean z6 = !e0;
                    if (!e0 && !getUserConfig().p()) {
                        showDialog(new np8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    dac dacVar2 = getMessagesController().j4;
                    SharedPreferences.Editor edit2 = dacVar2.n.Y3.edit();
                    dacVar2.r = Boolean.valueOf(z6);
                    edit2.putBoolean("translate_chat_button", z6).apply();
                    nr7.f(this.currentAccount).k(i3, new Object[0]);
                    ((zpb) view).setChecked(z6);
                }
                if (!f0() && !e0()) {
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
                        if (RecyclerView.S(childAt) == i4 && (childAt instanceof zpb)) {
                            zpbVar = (zpb) childAt;
                        }
                    }
                    if (zpbVar != null) {
                        zpbVar.setDivider(z4);
                    }
                    q26 q26Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        q26Var.i(i6);
                    } else {
                        q26Var.s(i6);
                    }
                }
            } else if (view instanceof trb) {
                presentFragment(new zi9());
            } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof yqb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    se6Var = (se6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    se6Var = (se6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    se6Var = (se6) this.f.get(i);
                }
                se6 se6Var2 = se6Var;
                if (se6Var2 != null) {
                    se6 se6Var3 = ve6.D0().B;
                    if (se6Var3 == se6Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hd hdVar = new hd(3, null, getParentActivity());
                    if (!z2) {
                        hdVar.q(500L);
                    }
                    dac dacVar3 = getMessagesController().j4;
                    dacVar3.c.clear();
                    dacVar3.e.clear();
                    int c = ve6.D0().c(se6Var2, true, false, false, true, this.currentAccount, new kd7(this, hdVar, z2, (byte) 25));
                    if (c != 0) {
                        hdVar.setOnCancelListener(new v01(c, (byte) 1));
                    }
                    String str = se6Var2.f;
                    String str2 = se6Var3.f;
                    HashSet b0 = zi9.b0();
                    HashSet hashSet = new HashSet(b0);
                    if (b0.contains(str2) && !b0.contains(str)) {
                        Collection.EL.removeIf(hashSet, new o26(str2, (byte) 0));
                    }
                    if (str != null && !"null".equals(str)) {
                        hashSet.add(str);
                    }
                    zi9.e0(hashSet, Boolean.FALSE);
                    fg7.s1(this.currentAccount).j4.f();
                    fg7.s1(this.currentAccount).j4.h();
                    dac.P = null;
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void i0(se6 se6Var) {
        se6 se6Var2;
        ve6 D0 = ve6.D0();
        int i = this.currentAccount;
        if (se6Var.d != null) {
            if (!se6Var.i() || se6Var.k == Integer.MAX_VALUE) {
                if (D0.B == se6Var) {
                    if (D0.z.getLanguage() != null) {
                        se6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        se6Var2 = null;
                    }
                    if (se6Var2 == null) {
                        se6Var2 = D0.F0(ve6.H0(D0.z));
                    }
                    if (se6Var2 == null) {
                        se6Var2 = D0.F0("en");
                    }
                    D0.d(se6Var2, true, false, i);
                }
                D0.K.remove(se6Var);
                D0.L.remove(se6Var);
                D0.M.remove(se6Var.b());
                D0.O.remove(se6Var);
                D0.J.remove(se6Var);
                D0.N.remove(se6Var.b());
                new File(se6Var.d).delete();
                D0.a1();
                d0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(se6Var);
                }
                q26 q26Var = this.a;
                if (q26Var != null) {
                    q26Var.f();
                }
                q26 q26Var2 = this.c;
                if (q26Var2 != null) {
                    q26Var2.f();
                }
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(int i, View view) {
        boolean z;
        se6 se6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof yqb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    se6Var = (se6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    se6Var = (se6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    se6Var = (se6) this.f.get(i);
                }
                if (se6Var != null && se6Var.d != null && (!se6Var.i() || se6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = ve6.M0(2131751488, null);
                    hdVar.U = gl.T2(ve6.a0("DeleteLocalizationText", null, 2131751489, se6Var.a));
                    alertDialog$Builder.j(ve6.M0(2131751555, null), new d54(this, se6Var, (byte) 10));
                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                    showDialog(hdVar);
                    TextView textView = (TextView) hdVar.c(-1);
                    if (textView != null) {
                        aub.X(textView, ctb.q7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            ae4.g(e, true);
            return true;
        }
    }

    public final void k0() {
        if (!this.isPaused) {
            m0();
        }
    }

    public final void l0(String str) {
        if (str == null) {
            this.e = null;
            if (this.b != null) {
                this.d.setVisibility(8);
                this.b.setAdapter(this.a);
                return;
            }
            return;
        }
        Utilities.g.c(new uj5(this, str, (byte) 17));
    }

    public final void m0() {
        if (this.simpleActionBar != null) {
            String M0 = ve6.M0(2131748800, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                kqa kqaVar = this.simpleActionBar;
                q53 q53Var = q53.h;
                if (!kqaVar.O()) {
                    kqaVar.setTitle(M0);
                } else {
                    kqaVar.c.e(M0, true, 350L, q53Var);
                }
            }
        }
        q26 q26Var = this.a;
        if (q26Var != null) {
            q26Var.l(0, q26Var.b());
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        ve6 D0 = ve6.D0();
        int i = this.currentAccount;
        m26 m26Var = new m26(this, (byte) 0);
        String j0 = ve6.j0();
        if (fg7.s1(i).l4.C1.f() > 0) {
            SharedPreferences e1 = fg7.e1();
            if (!e1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new le6(D0, j0, m26Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        d0();
        ve6.D0().V0(this.currentAccount, false);
        nr7.e().b(this, nr7.B4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nr7.e().n(this, nr7.B4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        q26 q26Var = this.a;
        if (q26Var != null) {
            q26Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
