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
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements ov7 {
    public b66 a;
    private int autoTranslationPosition;
    public eg9 b;
    public b66 c;
    public c64 d;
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
        hashSet.add(Integer.valueOf(eyb.u6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
        hashSet.add(Integer.valueOf(eyb.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ii6.M0(2131748775, null));
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new oy5(this, (byte) 1));
        jva a = this.simpleActionBar.D().a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 14);
        a.setSearchFieldHint(ii6.M0(2131745476, null));
        this.a = new b66(this, context, false, (byte) 0);
        this.c = new b66(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        c64 c64Var = new c64(context, null);
        this.d = c64Var;
        c64Var.setText(ii6.M0(2131747813, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        eg9 eg9Var = new eg9(context, null);
        this.b = eg9Var;
        eg9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new ob6(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        a66 a66Var = new a66(this);
        a66Var.n(400L);
        a66Var.C = false;
        a66Var.o(f73.h);
        this.b.setItemAnimator(a66Var);
        frameLayout.addView(this.b, j3f.c(-1.0f, -1));
        frameLayout.addView(this.d, j3f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new al4(this, (byte) 9));
        this.b.setOnItemLongClickListener(new a65(this, (byte) 22));
        this.b.setOnScrollListener(new br2(this, (byte) 24));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.D4 && this.a != null) {
            f0();
            bm.f3(new x56(this, (byte) 1));
        }
    }

    public final void f0() {
        y56 y56Var = new y56(ii6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(ii6.D0().K);
        ArrayList arrayList = ii6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            fi6 fi6Var = (fi6) arrayList.get(i);
            if (fi6Var.k != Integer.MAX_VALUE) {
                this.f.add(fi6Var);
            } else {
                this.h.add(fi6Var);
            }
        }
        Collections.sort(this.f, y56Var);
        Collections.sort(this.h, y56Var);
    }

    public final boolean g0() {
        return getMessagesController().l4.u();
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.W6));
        arrayList.add(new izb(this.b, 0, new Class[]{q56.class}, new String[]{"checkImage"}, (Drawable[]) null, (hzb) null, eyb.vi));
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
        fi6 fi6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            cvb cvbVar = null;
            if (view instanceof cvb) {
                if (!h0() && !g0()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int i2 = this.manualTranslationPosition;
                int i3 = sv7.F1;
                if (i == i2) {
                    boolean z5 = !h0();
                    jfc jfcVar = getMessagesController().l4;
                    SharedPreferences.Editor edit = jfcVar.n.a4.edit();
                    jfcVar.s = Boolean.valueOf(z5);
                    edit.putBoolean("translate_button", z5).apply();
                    ((cvb) view).setChecked(z5);
                    sv7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean g0 = g0();
                    boolean z6 = !g0;
                    if (!g0 && !getUserConfig().p()) {
                        showDialog(new st8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    jfc jfcVar2 = getMessagesController().l4;
                    SharedPreferences.Editor edit2 = jfcVar2.n.a4.edit();
                    jfcVar2.r = Boolean.valueOf(z6);
                    edit2.putBoolean("translate_chat_button", z6).apply();
                    sv7.f(this.currentAccount).k(i3, new Object[0]);
                    ((cvb) view).setChecked(z6);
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
                        if (RecyclerView.T(childAt) == i4 && (childAt instanceof cvb)) {
                            cvbVar = (cvb) childAt;
                        }
                    }
                    if (cvbVar != null) {
                        cvbVar.setDivider(z4);
                    }
                    b66 b66Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        b66Var.i(i6);
                    } else {
                        b66Var.s(i6);
                    }
                }
            } else if (view instanceof wwb) {
                presentFragment(new zm9());
            } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof bwb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    fi6Var = (fi6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    fi6Var = (fi6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    fi6Var = (fi6) this.f.get(i);
                }
                fi6 fi6Var2 = fi6Var;
                if (fi6Var2 != null) {
                    fi6 fi6Var3 = ii6.D0().B;
                    if (fi6Var3 == fi6Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    de deVar = new de(3, null, getParentActivity());
                    if (!z2) {
                        deVar.r(500L);
                    }
                    jfc jfcVar3 = getMessagesController().l4;
                    jfcVar3.c.clear();
                    jfcVar3.e.clear();
                    int c = ii6.D0().c(fi6Var2, true, false, false, true, this.currentAccount, new qg7(this, deVar, z2, (byte) 25));
                    if (c != 0) {
                        deVar.setOnCancelListener(new s11(c, (byte) 1));
                    }
                    String str = fi6Var2.f;
                    String str2 = fi6Var3.f;
                    HashSet d0 = zm9.d0();
                    HashSet hashSet = new HashSet(d0);
                    if (d0.contains(str2) && !d0.contains(str)) {
                        Collection.EL.removeIf(hashSet, new z56(str2, (byte) 0));
                    }
                    if (str != null && !"null".equals(str)) {
                        hashSet.add(str);
                    }
                    zm9.g0(hashSet, Boolean.FALSE);
                    mj7.s1(this.currentAccount).l4.g();
                    mj7.s1(this.currentAccount).l4.i();
                    jfc.Q = null;
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void k0(fi6 fi6Var) {
        fi6 fi6Var2;
        ii6 D0 = ii6.D0();
        int i = this.currentAccount;
        if (fi6Var.d != null) {
            if (!fi6Var.i() || fi6Var.k == Integer.MAX_VALUE) {
                if (D0.B == fi6Var) {
                    if (D0.z.getLanguage() != null) {
                        fi6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        fi6Var2 = null;
                    }
                    if (fi6Var2 == null) {
                        fi6Var2 = D0.F0(ii6.H0(D0.z));
                    }
                    if (fi6Var2 == null) {
                        fi6Var2 = D0.F0("en");
                    }
                    D0.d(fi6Var2, true, false, i);
                }
                D0.K.remove(fi6Var);
                D0.L.remove(fi6Var);
                D0.M.remove(fi6Var.b());
                D0.O.remove(fi6Var);
                D0.J.remove(fi6Var);
                D0.N.remove(fi6Var.b());
                new File(fi6Var.d).delete();
                D0.a1();
                f0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(fi6Var);
                }
                b66 b66Var = this.a;
                if (b66Var != null) {
                    b66Var.f();
                }
                b66 b66Var2 = this.c;
                if (b66Var2 != null) {
                    b66Var2.f();
                }
            }
        }
    }

    public final boolean l0(int i, View view) {
        boolean z;
        fi6 fi6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof bwb)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    fi6Var = (fi6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    fi6Var = (fi6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    fi6Var = (fi6) this.f.get(i);
                }
                if (fi6Var != null && fi6Var.d != null && (!fi6Var.i() || fi6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    de deVar = alertDialog$Builder.a;
                    deVar.S = ii6.M0(2131751490, null);
                    deVar.U = bm.V2(ii6.a0("DeleteLocalizationText", null, 2131751491, fi6Var.a));
                    alertDialog$Builder.j(ii6.M0(2131751557, null), new v64(this, fi6Var, (byte) 11));
                    alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                    showDialog(deVar);
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        gzb.X(textView, eyb.k7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            cg4.g(e, true);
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
        Utilities.g.b(new sj5(this, str, (byte) 21));
    }

    public final void o0() {
        if (this.simpleActionBar != null) {
            String M0 = ii6.M0(2131748775, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                cva cvaVar = this.simpleActionBar;
                f73 f73Var = f73.h;
                if (!cvaVar.N()) {
                    cvaVar.setTitle(M0);
                } else {
                    cvaVar.c.f(M0, true, 350L, f73Var);
                }
            }
        }
        b66 b66Var = this.a;
        if (b66Var != null) {
            b66Var.m(0, b66Var.b());
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        ii6 D0 = ii6.D0();
        int i = this.currentAccount;
        x56 x56Var = new x56(this, (byte) 0);
        String j0 = ii6.j0();
        if (mj7.s1(i).n4.C1.f() > 0) {
            SharedPreferences e1 = mj7.e1();
            if (!e1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new yh6(D0, j0, x56Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        f0();
        ii6.D0().V0(this.currentAccount, false);
        sv7.e().b(this, sv7.D4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        sv7.e().n(this, sv7.D4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        b66 b66Var = this.a;
        if (b66Var != null) {
            b66Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
