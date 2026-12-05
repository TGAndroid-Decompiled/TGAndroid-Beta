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
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements nt7 {
    public u36 a;
    private int autoTranslationPosition;
    public td9 b;
    public u36 c;
    public f54 d;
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
        hashSet.add(Integer.valueOf(lvb.A6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
        hashSet.add(Integer.valueOf(lvb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ag6.M0(2131748800, null));
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 1));
        usa a = this.simpleActionBar.D().a(0, 2131232510);
        a.N();
        a.E0 = new p20(this, (byte) 14);
        a.setSearchFieldHint(ag6.M0(2131745508, null));
        this.a = new u36(this, context, false, (byte) 0);
        this.c = new u36(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        f54 f54Var = new f54(context, null);
        this.d = f54Var;
        f54Var.setText(ag6.M0(2131747845, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        td9 td9Var = new td9(context, null);
        this.b = td9Var;
        td9Var.x1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new g96(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        t36 t36Var = new t36(this);
        t36Var.n(400L);
        t36Var.C = false;
        t36Var.o(j63.h);
        this.b.setItemAnimator(t36Var);
        frameLayout.addView(this.b, j0f.c(-1.0f, -1));
        frameLayout.addView(this.d, j0f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new fk4(this, (byte) 8));
        this.b.setOnItemLongClickListener(new x35(this, (byte) 22));
        this.b.setOnScrollListener(new hq2(this, (byte) 23));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.D4 && this.a != null) {
            e0();
            pl.e3(new q36(this, (byte) 1));
        }
    }

    public final void e0() {
        r36 r36Var = new r36(ag6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(ag6.D0().K);
        ArrayList arrayList = ag6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            xf6 xf6Var = (xf6) arrayList.get(i);
            if (xf6Var.k != Integer.MAX_VALUE) {
                this.f.add(xf6Var);
            } else {
                this.h.add(xf6Var);
            }
        }
        Collections.sort(this.f, r36Var);
        Collections.sort(this.h, r36Var);
    }

    public final boolean f0() {
        return getMessagesController().l4.u();
    }

    public final boolean g0() {
        return getMessagesController().l4.s();
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.c7));
        arrayList.add(new lwb(this.b, 0, new Class[]{j36.class}, new String[]{"checkImage"}, (Drawable[]) null, (kwb) null, lvb.Di));
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.w(true);
        n0();
    }

    public final void i0(int i, View view) {
        boolean z;
        xf6 xf6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            hsb hsbVar = null;
            if (view instanceof hsb) {
                if (!g0() && !f0()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int i2 = this.manualTranslationPosition;
                int i3 = rt7.F1;
                if (i == i2) {
                    boolean z5 = !g0();
                    ncc nccVar = getMessagesController().l4;
                    SharedPreferences.Editor edit = nccVar.n.a4.edit();
                    nccVar.s = Boolean.valueOf(z5);
                    edit.putBoolean("translate_button", z5).apply();
                    ((hsb) view).setChecked(z5);
                    rt7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean f0 = f0();
                    boolean z6 = !f0;
                    if (!f0 && !getUserConfig().p()) {
                        showDialog(new mr8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    ncc nccVar2 = getMessagesController().l4;
                    SharedPreferences.Editor edit2 = nccVar2.n.a4.edit();
                    nccVar2.r = Boolean.valueOf(z6);
                    edit2.putBoolean("translate_chat_button", z6).apply();
                    rt7.f(this.currentAccount).k(i3, new Object[0]);
                    ((hsb) view).setChecked(z6);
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
                        if (RecyclerView.S(childAt) == i4 && (childAt instanceof hsb)) {
                            hsbVar = (hsb) childAt;
                        }
                    }
                    if (hsbVar != null) {
                        hsbVar.setDivider(z4);
                    }
                    u36 u36Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        u36Var.i(i6);
                    } else {
                        u36Var.s(i6);
                    }
                }
            } else if (view instanceof bub) {
                presentFragment(new vk9());
            } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof gtb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    xf6Var = (xf6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    xf6Var = (xf6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    xf6Var = (xf6) this.f.get(i);
                }
                xf6 xf6Var2 = xf6Var;
                if (xf6Var2 != null) {
                    xf6 xf6Var3 = ag6.D0().B;
                    if (xf6Var3 == xf6Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    qd qdVar = new qd(3, null, getParentActivity());
                    if (!z2) {
                        qdVar.q(500L);
                    }
                    ncc nccVar3 = getMessagesController().l4;
                    nccVar3.c.clear();
                    nccVar3.e.clear();
                    int c = ag6.D0().c(xf6Var2, true, false, false, true, this.currentAccount, new re7(this, qdVar, z2, (byte) 25));
                    if (c != 0) {
                        qdVar.setOnCancelListener(new i11(c, (byte) 1));
                    }
                    String str = xf6Var2.f;
                    String str2 = xf6Var3.f;
                    HashSet c0 = vk9.c0();
                    HashSet hashSet = new HashSet(c0);
                    if (c0.contains(str2) && !c0.contains(str)) {
                        Collection.EL.removeIf(hashSet, new s36(str2, (byte) 0));
                    }
                    if (str != null && !"null".equals(str)) {
                        hashSet.add(str);
                    }
                    vk9.f0(hashSet, Boolean.FALSE);
                    kh7.s1(this.currentAccount).l4.g();
                    kh7.s1(this.currentAccount).l4.i();
                    ncc.Q = null;
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(xf6 xf6Var) {
        xf6 xf6Var2;
        ag6 D0 = ag6.D0();
        int i = this.currentAccount;
        if (xf6Var.d != null) {
            if (!xf6Var.i() || xf6Var.k == Integer.MAX_VALUE) {
                if (D0.B == xf6Var) {
                    if (D0.z.getLanguage() != null) {
                        xf6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        xf6Var2 = null;
                    }
                    if (xf6Var2 == null) {
                        xf6Var2 = D0.F0(ag6.H0(D0.z));
                    }
                    if (xf6Var2 == null) {
                        xf6Var2 = D0.F0("en");
                    }
                    D0.d(xf6Var2, true, false, i);
                }
                D0.K.remove(xf6Var);
                D0.L.remove(xf6Var);
                D0.M.remove(xf6Var.b());
                D0.O.remove(xf6Var);
                D0.J.remove(xf6Var);
                D0.N.remove(xf6Var.b());
                new File(xf6Var.d).delete();
                D0.a1();
                e0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(xf6Var);
                }
                u36 u36Var = this.a;
                if (u36Var != null) {
                    u36Var.f();
                }
                u36 u36Var2 = this.c;
                if (u36Var2 != null) {
                    u36Var2.f();
                }
            }
        }
    }

    public final boolean k0(int i, View view) {
        boolean z;
        xf6 xf6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof gtb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    xf6Var = (xf6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    xf6Var = (xf6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    xf6Var = (xf6) this.f.get(i);
                }
                if (xf6Var != null && xf6Var.d != null && (!xf6Var.i() || xf6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = ag6.M0(2131751488, null);
                    qdVar.U = pl.U2(ag6.a0("DeleteLocalizationText", null, 2131751489, xf6Var.a));
                    alertDialog$Builder.j(ag6.M0(2131751555, null), new y54(this, xf6Var, (byte) 10));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    showDialog(qdVar);
                    TextView textView = (TextView) qdVar.c(-1);
                    if (textView != null) {
                        jwb.X(textView, lvb.q7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            ef4.g(e, true);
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
        Utilities.g.b(new oh5(this, str, (byte) 19));
    }

    public final void n0() {
        if (this.simpleActionBar != null) {
            String M0 = ag6.M0(2131748800, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                nsa nsaVar = this.simpleActionBar;
                j63 j63Var = j63.h;
                if (!nsaVar.N()) {
                    nsaVar.setTitle(M0);
                } else {
                    nsaVar.c.e(M0, true, 350L, j63Var);
                }
            }
        }
        u36 u36Var = this.a;
        if (u36Var != null) {
            u36Var.m(0, u36Var.b());
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        ag6 D0 = ag6.D0();
        int i = this.currentAccount;
        q36 q36Var = new q36(this, (byte) 0);
        String j0 = ag6.j0();
        if (kh7.s1(i).n4.E1.f() > 0) {
            SharedPreferences e1 = kh7.e1();
            if (!e1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new qf6(D0, j0, q36Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        e0();
        ag6.D0().V0(this.currentAccount, false);
        rt7.e().b(this, rt7.D4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.e().n(this, rt7.D4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        u36 u36Var = this.a;
        if (u36Var != null) {
            u36Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
