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
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements ss7 {
    public d36 a;
    private int autoTranslationPosition;
    public rb9 b;
    public d36 c;
    public j44 d;
    private int doNotTranslatePosition;
    public ArrayList e;
    public ArrayList f;
    public ArrayList h;
    private int manualTranslationPosition;
    public int n;
    public int r;
    public int s;

    public LanguageSelectActivity() {
        super(null);
        this.n = -1;
        this.r = -1;
        this.manualTranslationPosition = -1;
        this.autoTranslationPosition = -1;
        this.doNotTranslatePosition = -1;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131748696, null));
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 1));
        woa a = this.simpleActionBar.E().a(0, 2131232517);
        a.O();
        a.H0 = new n30(this, (byte) 14);
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        this.a = new d36(this, context, false, (byte) 0);
        this.c = new d36(this, context, true, (byte) 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.d = j44Var;
        j44Var.setText(rf6.M0(2131747703, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new l86(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        c36 c36Var = new c36(this);
        c36Var.n(400L);
        c36Var.C = false;
        c36Var.o(t43.h);
        this.b.setItemAnimator(c36Var);
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        frameLayout.addView(this.d, g2i.c(-1.0f, -1));
        this.b.setOnItemClickListener(new si4(this, (byte) 10));
        this.b.setOnItemLongClickListener(new dz4(this, (byte) 28));
        this.b.setOnScrollListener(new qo2(this, (byte) 27));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.H4 && this.a != null) {
            i0();
            pm.h3(new y26(this, (byte) 1));
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.W6));
        arrayList.add(new dwe(this.b, 0, new Class[]{p26.class}, new String[]{"checkImage"}, (Drawable[]) null, (cwe) null, ave.vi));
        return arrayList;
    }

    public final void i0() {
        z26 z26Var = new z26(rf6.D0().B, (byte) 0);
        this.f = new ArrayList();
        this.h = new ArrayList(rf6.D0().K);
        ArrayList arrayList = rf6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            of6 of6Var = (of6) arrayList.get(i);
            if (of6Var.k != Integer.MAX_VALUE) {
                this.f.add(of6Var);
            } else {
                this.h.add(of6Var);
            }
        }
        Collections.sort(this.f, z26Var);
        Collections.sort(this.h, z26Var);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.simpleActionBar.y(true);
        q0();
    }

    public final void k0(int i, View view) {
        boolean z;
        of6 of6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            if (this.b.getAdapter() != this.c && i == this.n) {
                presentFragment(new asa());
            } else if (this.b.getAdapter() != this.c && i == this.r) {
                presentFragment(new ute());
            } else {
                vre vreVar = null;
                if (view instanceof vre) {
                    if (!getMessagesController().o4.w() && !getMessagesController().o4.y()) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    int i2 = this.manualTranslationPosition;
                    int i3 = ws7.F1;
                    if (i == i2) {
                        boolean z5 = !getMessagesController().o4.w();
                        getMessagesController().o4.R(z5);
                        ((vre) view).setChecked(z5);
                        ws7.f(this.currentAccount).k(i3, new Object[0]);
                    } else if (i == this.autoTranslationPosition) {
                        boolean y = getMessagesController().o4.y();
                        boolean z6 = !y;
                        if (!y && !getUserConfig().p()) {
                            showDialog(new gq8((org.telegram.ui.ActionBar.e) this, 13, false));
                            return;
                        }
                        getMessagesController().o4.Q(z6);
                        ws7.f(this.currentAccount).k(i3, new Object[0]);
                        ((vre) view).setChecked(z6);
                    }
                    if (!getMessagesController().o4.w() && !getMessagesController().o4.y()) {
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
                            if (RecyclerView.U(childAt) == i4 && (childAt instanceof vre)) {
                                vreVar = (vre) childAt;
                            }
                        }
                        if (vreVar != null) {
                            vreVar.setDivider(z4);
                        }
                        d36 d36Var = this.a;
                        int i6 = i4 + 1;
                        if (z4) {
                            d36Var.i(i6);
                        } else {
                            d36Var.s(i6);
                        }
                    }
                } else if (view instanceof pte) {
                    presentFragment(new mi9());
                } else if (getParentActivity() != null && this.parentLayout != null && (view instanceof use)) {
                    if (this.b.getAdapter() == this.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        i -= this.s;
                    }
                    if (z) {
                        of6Var = (of6) this.e.get(i);
                    } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                        of6Var = (of6) this.h.get(i);
                    } else {
                        if (!this.h.isEmpty()) {
                            i -= this.h.size() + 1;
                        }
                        of6Var = (of6) this.f.get(i);
                    }
                    of6 of6Var2 = of6Var;
                    if (of6Var2 != null) {
                        of6 of6Var3 = rf6.D0().B;
                        if (of6Var3 == of6Var2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        bf bfVar = new bf(3, null, getParentActivity());
                        if (!z2) {
                            bfVar.r(500L);
                        }
                        ecf ecfVar = getMessagesController().o4;
                        ecfVar.c.clear();
                        ecfVar.e.clear();
                        int c = rf6.D0().c(of6Var2, true, false, false, true, this.currentAccount, new kd7(this, bfVar, z2, (byte) 26));
                        if (c != 0) {
                            bfVar.setOnCancelListener(new r11(c, (byte) 1));
                        }
                        String str = of6Var2.f;
                        String str2 = of6Var3.f;
                        HashSet j0 = mi9.j0();
                        HashSet hashSet = new HashSet(j0);
                        if (j0.contains(str2) && !j0.contains(str)) {
                            Collection.EL.removeIf(hashSet, new a36(str2, (byte) 0));
                        }
                        if (str != null && !"null".equals(str)) {
                            hashSet.add(str);
                        }
                        mi9.m0(hashSet, Boolean.FALSE);
                        gg7.w1(this.currentAccount).o4.i();
                        gg7.w1(this.currentAccount).o4.k();
                        ecf.Y = null;
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void l0(of6 of6Var) {
        of6 of6Var2;
        rf6 D0 = rf6.D0();
        int i = this.currentAccount;
        if (of6Var.d != null) {
            if (!of6Var.i() || of6Var.k == Integer.MAX_VALUE) {
                if (D0.B == of6Var) {
                    if (D0.z.getLanguage() != null) {
                        of6Var2 = D0.F0(D0.z.getLanguage());
                    } else {
                        of6Var2 = null;
                    }
                    if (of6Var2 == null) {
                        of6Var2 = D0.F0(rf6.H0(D0.z));
                    }
                    if (of6Var2 == null) {
                        of6Var2 = D0.F0("en");
                    }
                    D0.d(of6Var2, true, false, i);
                }
                D0.K.remove(of6Var);
                D0.L.remove(of6Var);
                D0.M.remove(of6Var.b());
                D0.O.remove(of6Var);
                D0.J.remove(of6Var);
                D0.N.remove(of6Var.b());
                new File(of6Var.d).delete();
                D0.a1();
                i0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(of6Var);
                }
                d36 d36Var = this.a;
                if (d36Var != null) {
                    d36Var.f();
                }
                d36 d36Var2 = this.c;
                if (d36Var2 != null) {
                    d36Var2.f();
                }
            }
        }
    }

    public final boolean m0(int i, View view) {
        boolean z;
        of6 of6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof use)) {
                if (this.b.getAdapter() == this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i -= this.s;
                }
                if (z) {
                    of6Var = (of6) this.e.get(i);
                } else if (!this.h.isEmpty() && i >= 0 && i < this.h.size()) {
                    of6Var = (of6) this.h.get(i);
                } else {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    of6Var = (of6) this.f.get(i);
                }
                if (of6Var != null && of6Var.d != null && (!of6Var.i() || of6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = rf6.M0(2131751454, null);
                    bfVar.X = pm.X2(rf6.a0("DeleteLocalizationText", null, 2131751455, of6Var.a));
                    alertDialog$Builder.j(rf6.M0(2131751521, null), new sv3(this, of6Var, (byte) 14));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    showDialog(bfVar);
                    TextView textView = (TextView) bfVar.d(-1);
                    if (textView != null) {
                        bwe.X(textView, ave.k7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            qe4.g(e, true);
            return true;
        }
    }

    public final void n0() {
        if (!this.isPaused) {
            q0();
        }
    }

    public final void o0(String str) {
        if (str == null) {
            this.e = null;
            if (this.b != null) {
                this.d.setVisibility(8);
                this.b.setAdapter(this.a);
                return;
            }
            return;
        }
        Utilities.g.b(new b36(this, str, (byte) 0));
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        rf6 D0 = rf6.D0();
        int i = this.currentAccount;
        y26 y26Var = new y26(this, (byte) 0);
        String j0 = rf6.j0();
        if (gg7.w1(i).r4.L1.f() > 0) {
            SharedPreferences g1 = gg7.g1();
            if (!g1.getBoolean("langpack_patched" + j0, false) && !D0.Q) {
                D0.Q = true;
                D0.Z0(i, null, true, new hf6(D0, j0, y26Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        i0();
        rf6.D0().V0(this.currentAccount, false);
        ws7.e().b(this, ws7.H4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.e().n(this, ws7.H4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        d36 d36Var = this.a;
        if (d36Var != null) {
            d36Var.f();
        }
    }

    public final boolean p0() {
        if ("disabled".equals((String) getMessagesController().r4.b3.g) && "disabled".equals((String) getMessagesController().r4.c3.g) && !LocalTranslate.h()) {
            return false;
        }
        return true;
    }

    public final void q0() {
        if (this.simpleActionBar != null) {
            String M0 = rf6.M0(2131748696, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                poa poaVar = this.simpleActionBar;
                t43 t43Var = t43.h;
                if (!poaVar.N()) {
                    poaVar.setTitle(M0);
                } else {
                    poaVar.c.f(M0, true, 350L, t43Var);
                }
            }
        }
        d36 d36Var = this.a;
        if (d36Var != null) {
            d36Var.m(0, d36Var.b());
        }
    }

    public final void r0() {
        int i;
        int i2;
        if (DictationAsr.Z()) {
            i = 0;
        } else {
            i = -1;
        }
        this.n = i;
        if (p0()) {
            i2 = this.n + 1;
        } else {
            i2 = -1;
        }
        this.r = i2;
        this.doNotTranslatePosition = -1;
        this.autoTranslationPosition = -1;
        this.manualTranslationPosition = -1;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
