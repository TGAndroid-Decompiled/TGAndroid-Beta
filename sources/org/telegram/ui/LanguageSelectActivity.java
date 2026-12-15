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
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements nv7 {
    public a66 a;
    private int autoTranslationPosition;
    public dg9 b;
    public a66 c;
    public b64 d;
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
        hashSet.add(Integer.valueOf(cyb.u6));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.V6));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
        hashSet.add(Integer.valueOf(cyb.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(hi6.M0(2131748775, null));
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && ((ActionBarLayout) fr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ny5(this, (byte) 1));
        iva a = this.simpleActionBar.D().a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 14);
        a.setSearchFieldHint(hi6.M0(2131745476, null));
        this.a = new a66(this, context, false, (byte) 0);
        this.c = new a66(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        b64 b64Var = new b64(context, null);
        this.d = b64Var;
        b64Var.setText(hi6.M0(2131747813, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        dg9 dg9Var = new dg9(context, null);
        this.b = dg9Var;
        dg9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new nb6(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        z56 z56Var = new z56(this);
        z56Var.n(400L);
        z56Var.C = false;
        z56Var.o(f73.h);
        this.b.setItemAnimator(z56Var);
        frameLayout.addView(this.b, h3f.c(-1.0f, -1));
        frameLayout.addView(this.d, h3f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new zk4(this, (byte) 9));
        this.b.setOnItemLongClickListener(new z55(this, (byte) 22));
        this.b.setOnScrollListener(new br2(this, (byte) 24));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.D4 && this.a != null) {
            f0();
            bm.f3(new w56(this, (byte) 1));
        }
    }

    public final void f0() {
        x56 x56Var = new x56(hi6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(hi6.D0().K);
        ArrayList arrayList = hi6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ei6 ei6Var = (ei6) arrayList.get(i);
            if (ei6Var.k != Integer.MAX_VALUE) {
                this.f.add(ei6Var);
            } else {
                this.h.add(ei6Var);
            }
        }
        Collections.sort(this.f, x56Var);
        Collections.sort(this.h, x56Var);
    }

    public final boolean g0() {
        return getMessagesController().l4.u();
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.W6));
        arrayList.add(new gzb(this.b, 0, new Class[]{p56.class}, new String[]{"checkImage"}, (Drawable[]) null, (fzb) null, cyb.vi));
        return arrayList;
    }

    public final boolean h0() {
        return getMessagesController().l4.s();
    }

    public final void i0() {
        this.simpleActionBar.x(true);
        o0();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i, View view) {
        boolean z;
        ei6 ei6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            avb avbVar = null;
            if (view instanceof avb) {
                if (!h0() && !g0()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int i2 = this.manualTranslationPosition;
                int i3 = rv7.F1;
                if (i == i2) {
                    boolean z5 = !h0();
                    hfc hfcVar = getMessagesController().l4;
                    SharedPreferences.Editor edit = hfcVar.n.a4.edit();
                    hfcVar.s = Boolean.valueOf(z5);
                    edit.putBoolean("translate_button", z5).apply();
                    ((avb) view).setChecked(z5);
                    rv7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean g0 = g0();
                    boolean z6 = !g0;
                    if (!g0 && !getUserConfig().p()) {
                        showDialog(new rt8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    hfc hfcVar2 = getMessagesController().l4;
                    SharedPreferences.Editor edit2 = hfcVar2.n.a4.edit();
                    hfcVar2.r = Boolean.valueOf(z6);
                    edit2.putBoolean("translate_chat_button", z6).apply();
                    rv7.f(this.currentAccount).k(i3, new Object[0]);
                    ((avb) view).setChecked(z6);
                }
                if (!h0() && !g0()) {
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
                        if (RecyclerView.T(childAt) == i4 && (childAt instanceof avb)) {
                            avbVar = (avb) childAt;
                        }
                    }
                    if (avbVar != null) {
                        avbVar.setDivider(z4);
                    }
                    a66 a66Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        a66Var.i(i6);
                    } else {
                        a66Var.s(i6);
                    }
                }
            } else if (view instanceof uwb) {
                presentFragment(new ym9());
            } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof zvb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    ei6Var = (ei6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    ei6Var = (ei6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    ei6Var = (ei6) this.f.get(i);
                }
                ei6 ei6Var2 = ei6Var;
                if (ei6Var2 != null) {
                    ei6 ei6Var3 = hi6.D0().B;
                    if (ei6Var3 == ei6Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    de deVar = new de(3, null, getParentActivity());
                    if (!z2) {
                        deVar.r(500L);
                    }
                    hfc hfcVar3 = getMessagesController().l4;
                    hfcVar3.c.clear();
                    hfcVar3.e.clear();
                    int c = hi6.D0().c(ei6Var2, true, false, false, true, this.currentAccount, new pg7(this, deVar, z2, (byte) 25));
                    if (c != 0) {
                        deVar.setOnCancelListener(new s11(c, (byte) 1));
                    }
                    String str = ei6Var2.f;
                    String str2 = ei6Var3.f;
                    HashSet d0 = ym9.d0();
                    HashSet hashSet = new HashSet(d0);
                    if (d0.contains(str2) && !d0.contains(str)) {
                        Collection.EL.removeIf(hashSet, new y56(str2, (byte) 0));
                    }
                    if (str != null && !"null".equals(str)) {
                        hashSet.add(str);
                    }
                    ym9.g0(hashSet, Boolean.FALSE);
                    lj7.s1(this.currentAccount).l4.g();
                    lj7.s1(this.currentAccount).l4.i();
                    hfc.Q = null;
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void k0(ei6 ei6Var) {
        ei6 ei6Var2;
        hi6 D0 = hi6.D0();
        int i = this.currentAccount;
        if (ei6Var.d != null) {
            if (!ei6Var.i() || ei6Var.k == Integer.MAX_VALUE) {
                if (D0.B == ei6Var) {
                    if (D0.z.getLanguage() != null) {
                        ei6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        ei6Var2 = null;
                    }
                    if (ei6Var2 == null) {
                        ei6Var2 = D0.F0(hi6.H0(D0.z));
                    }
                    if (ei6Var2 == null) {
                        ei6Var2 = D0.F0("en");
                    }
                    D0.d(ei6Var2, true, false, i);
                }
                D0.K.remove(ei6Var);
                D0.L.remove(ei6Var);
                D0.M.remove(ei6Var.b());
                D0.O.remove(ei6Var);
                D0.J.remove(ei6Var);
                D0.N.remove(ei6Var.b());
                new File(ei6Var.d).delete();
                D0.a1();
                f0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(ei6Var);
                }
                a66 a66Var = this.a;
                if (a66Var != null) {
                    a66Var.f();
                }
                a66 a66Var2 = this.c;
                if (a66Var2 != null) {
                    a66Var2.f();
                }
            }
        }
    }

    public final boolean l0(int i, View view) {
        boolean z;
        ei6 ei6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof zvb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    ei6Var = (ei6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    ei6Var = (ei6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    ei6Var = (ei6) this.f.get(i);
                }
                if (ei6Var != null && ei6Var.d != null && (!ei6Var.i() || ei6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    de deVar = alertDialog$Builder.a;
                    deVar.S = hi6.M0(2131751490, null);
                    deVar.U = bm.V2(hi6.a0("DeleteLocalizationText", null, 2131751491, ei6Var.a));
                    alertDialog$Builder.j(hi6.M0(2131751557, null), new u64(this, ei6Var, (byte) 11));
                    alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                    showDialog(deVar);
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        ezb.X(textView, cyb.k7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            bg4.g(e, true);
            return true;
        }
    }

    public final void m0() {
        if (!this.isPaused) {
            o0();
        }
    }

    public final void n0(String str) {
        if (str == null) {
            this.e = null;
            if (this.b != null) {
                this.d.setVisibility(8);
                this.b.setAdapter(this.a);
                return;
            }
            return;
        }
        Utilities.g.b(new rj5(this, str, (byte) 21));
    }

    public final void o0() {
        if (this.simpleActionBar != null) {
            String M0 = hi6.M0(2131748775, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                bva bvaVar = this.simpleActionBar;
                f73 f73Var = f73.h;
                if (!bvaVar.N()) {
                    bvaVar.setTitle(M0);
                } else {
                    bvaVar.c.f(M0, true, 350L, f73Var);
                }
            }
        }
        a66 a66Var = this.a;
        if (a66Var != null) {
            a66Var.m(0, a66Var.b());
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        hi6 D0 = hi6.D0();
        int i = this.currentAccount;
        w56 w56Var = new w56(this, (byte) 0);
        String j0 = hi6.j0();
        if (lj7.s1(i).n4.C1.f() > 0) {
            SharedPreferences e1 = lj7.e1();
            if (!e1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new xh6(D0, j0, w56Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        f0();
        hi6.D0().V0(this.currentAccount, false);
        rv7.e().b(this, rv7.D4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rv7.e().n(this, rv7.D4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        a66 a66Var = this.a;
        if (a66Var != null) {
            a66Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
