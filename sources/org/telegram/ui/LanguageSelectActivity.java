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
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements hq7 {
    public s16 a;
    private int autoTranslationPosition;
    public ra9 b;
    public s16 c;
    public n34 d;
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
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(xd6.M0(2131748800, null));
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new co5(this, (byte) 2));
        kpa a = this.simpleActionBar.u().a(0, 2131232505);
        a.N();
        a.C0 = new q10(this, (byte) 14);
        a.setSearchFieldHint(xd6.M0(2131745556, null));
        this.a = new s16(this, context, false, (byte) 0);
        this.c = new s16(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n34 n34Var = new n34(context, null);
        this.d = n34Var;
        n34Var.setText(xd6.M0(2131747890, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        ra9 ra9Var = new ra9(context, null);
        this.b = ra9Var;
        ra9Var.u1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new e76(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        r16 r16Var = new r16(this);
        r16Var.n(400L);
        r16Var.C = false;
        r16Var.o(v43.h);
        this.b.setItemAnimator(r16Var);
        frameLayout.addView(this.b, rwe.c(-1.0f, -1));
        frameLayout.addView(this.d, rwe.c(-1.0f, -1));
        this.b.setOnItemClickListener(new di4(this, (byte) 8));
        this.b.setOnItemLongClickListener(new n25(this, (byte) 21));
        this.b.setOnScrollListener(new dp2(this, (byte) 22));
        return this.fragmentView;
    }

    public final void d0() {
        p16 p16Var = new p16(xd6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(xd6.D0().K);
        ArrayList arrayList = xd6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ud6 ud6Var = (ud6) arrayList.get(i);
            if (ud6Var.k != Integer.MAX_VALUE) {
                this.f.add(ud6Var);
            } else {
                this.h.add(ud6Var);
            }
        }
        Collections.sort(this.f, p16Var);
        Collections.sort(this.h, p16Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.B4 && this.a != null) {
            d0();
            hl.d3(new o16(this, (byte) 1));
        }
    }

    public final boolean e0() {
        return getMessagesController().j4.t();
    }

    public final boolean f0() {
        return getMessagesController().j4.r();
    }

    public final void g0() {
        this.simpleActionBar.o(true);
        m0();
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.c7));
        arrayList.add(new xsb(this.b, 0, new Class[]{h16.class}, new String[]{"checkImage"}, (Drawable[]) null, (wsb) null, xrb.Di));
        return arrayList;
    }

    public final void h0(int i, View view) {
        boolean z;
        ud6 ud6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            tob tobVar = null;
            if (view instanceof tob) {
                if (!f0() && !e0()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int i2 = this.manualTranslationPosition;
                int i3 = lq7.D1;
                if (i == i2) {
                    boolean z5 = !f0();
                    y8c y8cVar = getMessagesController().j4;
                    SharedPreferences.Editor edit = y8cVar.n.Y3.edit();
                    y8cVar.s = Boolean.valueOf(z5);
                    edit.putBoolean("translate_button", z5).apply();
                    ((tob) view).setChecked(z5);
                    lq7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean e0 = e0();
                    boolean z6 = !e0;
                    if (!e0 && !getUserConfig().p()) {
                        showDialog(new io8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    y8c y8cVar2 = getMessagesController().j4;
                    SharedPreferences.Editor edit2 = y8cVar2.n.Y3.edit();
                    y8cVar2.r = Boolean.valueOf(z6);
                    edit2.putBoolean("translate_chat_button", z6).apply();
                    lq7.f(this.currentAccount).k(i3, new Object[0]);
                    ((tob) view).setChecked(z6);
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
                        if (RecyclerView.S(childAt) == i4 && (childAt instanceof tob)) {
                            tobVar = (tob) childAt;
                        }
                    }
                    if (tobVar != null) {
                        tobVar.setDivider(z4);
                    }
                    s16 s16Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        s16Var.i(i6);
                    } else {
                        s16Var.s(i6);
                    }
                }
            } else if (view instanceof oqb) {
                presentFragment(new vh9());
            } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof spb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    ud6Var = (ud6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    ud6Var = (ud6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    ud6Var = (ud6) this.f.get(i);
                }
                ud6 ud6Var2 = ud6Var;
                if (ud6Var2 != null) {
                    ud6 ud6Var3 = xd6.D0().B;
                    if (ud6Var3 == ud6Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    id idVar = new id(3, null, getParentActivity());
                    if (!z2) {
                        idVar.q(500L);
                    }
                    y8c y8cVar3 = getMessagesController().j4;
                    y8cVar3.c.clear();
                    y8cVar3.e.clear();
                    int c = xd6.D0().c(ud6Var2, true, false, false, true, this.currentAccount, new jc7(this, idVar, z2, (byte) 25));
                    if (c != 0) {
                        idVar.setOnCancelListener(new k01(c, (byte) 1));
                    }
                    String str = ud6Var2.f;
                    String str2 = ud6Var3.f;
                    HashSet b0 = vh9.b0();
                    HashSet hashSet = new HashSet(b0);
                    if (b0.contains(str2) && !b0.contains(str)) {
                        Collection.EL.removeIf(hashSet, new q16(str2, (byte) 0));
                    }
                    if (str != null && !"null".equals(str)) {
                        hashSet.add(str);
                    }
                    vh9.e0(hashSet, Boolean.FALSE);
                    ef7.s1(this.currentAccount).j4.f();
                    ef7.s1(this.currentAccount).j4.h();
                    y8c.P = null;
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void i0(ud6 ud6Var) {
        ud6 ud6Var2;
        xd6 D0 = xd6.D0();
        int i = this.currentAccount;
        if (ud6Var.d != null) {
            if (!ud6Var.i() || ud6Var.k == Integer.MAX_VALUE) {
                if (D0.B == ud6Var) {
                    if (D0.z.getLanguage() != null) {
                        ud6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        ud6Var2 = null;
                    }
                    if (ud6Var2 == null) {
                        ud6Var2 = D0.F0(xd6.H0(D0.z));
                    }
                    if (ud6Var2 == null) {
                        ud6Var2 = D0.F0("en");
                    }
                    D0.d(ud6Var2, true, false, i);
                }
                D0.K.remove(ud6Var);
                D0.L.remove(ud6Var);
                D0.M.remove(ud6Var.b());
                D0.O.remove(ud6Var);
                D0.J.remove(ud6Var);
                D0.N.remove(ud6Var.b());
                new File(ud6Var.d).delete();
                D0.a1();
                d0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(ud6Var);
                }
                s16 s16Var = this.a;
                if (s16Var != null) {
                    s16Var.f();
                }
                s16 s16Var2 = this.c;
                if (s16Var2 != null) {
                    s16Var2.f();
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
        ud6 ud6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof spb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    ud6Var = (ud6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    ud6Var = (ud6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    ud6Var = (ud6) this.f.get(i);
                }
                if (ud6Var != null && ud6Var.d != null && (!ud6Var.i() || ud6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    id idVar = alertDialog$Builder.a;
                    idVar.S = xd6.M0(2131751488, null);
                    idVar.U = hl.T2(xd6.a0("DeleteLocalizationText", null, 2131751489, ud6Var.a));
                    alertDialog$Builder.j(xd6.M0(2131751555, null), new g44(this, ud6Var, (byte) 10));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    showDialog(idVar);
                    TextView textView = (TextView) idVar.c(-1);
                    if (textView != null) {
                        vsb.X(textView, xrb.q7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            ed4.g(e, true);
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
        Utilities.g.c(new qi5(this, str, (byte) 18));
    }

    public final void m0() {
        if (this.simpleActionBar != null) {
            String M0 = xd6.M0(2131748800, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                this.simpleActionBar.K(M0, true, 350L, v43.h);
            }
        }
        s16 s16Var = this.a;
        if (s16Var != null) {
            s16Var.l(0, s16Var.b());
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        xd6 D0 = xd6.D0();
        int i = this.currentAccount;
        o16 o16Var = new o16(this, (byte) 0);
        String j0 = xd6.j0();
        if (ef7.s1(i).l4.C1.f() > 0) {
            SharedPreferences e1 = ef7.e1();
            if (!e1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new nd6(D0, j0, o16Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        d0();
        xd6.D0().V0(this.currentAccount, false);
        lq7.e().b(this, lq7.B4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.e().n(this, lq7.B4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        s16 s16Var = this.a;
        if (s16Var != null) {
            s16Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
