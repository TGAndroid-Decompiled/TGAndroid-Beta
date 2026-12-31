package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.UndoView;
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements ss7 {
    public pv a;
    public rj4 b;
    public cy5 c;
    public UndoView d;
    public boolean e;
    public boolean f;
    public final ArrayList h;
    public final ArrayList n;
    public int r;
    public int s;
    private int showTagsRow;
    public int w;
    public int x;
    public boolean y;

    public FiltersSetupActivity() {
        super(null);
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.w = -1;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.e7));
        hashSet.add(Integer.valueOf(ave.H6));
        hashSet.add(Integer.valueOf(ave.i6));
        hashSet.add(Integer.valueOf(ave.Di));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131750614, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 18));
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        pv pvVar = new pv((byte) 21, context, this);
        this.a = pvVar;
        pvVar.z1();
        this.a.setClipChildren(false);
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        this.a.setItemAnimator(ad3Var);
        this.a.setSectionsDrawBackground(true);
        ((ad3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new l86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        cy5 cy5Var = new cy5(new pi4(this));
        this.c = cy5Var;
        cy5Var.h(this.a);
        frameLayout.addView(this.a, g2i.c(-1.0f, -1));
        pv pvVar2 = this.a;
        rj4 rj4Var = new rj4(this, context);
        this.b = rj4Var;
        pvVar2.setAdapter(rj4Var);
        this.a.setOnItemClickListener(new sv3(this, context, (byte) 4));
        if (this.f) {
            n0(false);
            this.f = false;
            this.a.B0(this.b.b() - 1);
            pm.i3(new kj4(this, (byte) 1), 200L);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.P2) {
            n0(true);
        } else if (i == ws7.T2) {
            n0(true);
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.a, 16, new Class[]{xi5.class, tj4.class, sj4.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.a, 196608, new Class[]{nj4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (cwe) null, ave.Ei));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(fo5 fo5Var) {
        int size = getMessagesController().V0().size();
        if ((size - 1 >= getMessagesController().r4.r1.f() && !getUserConfig().p()) || size >= getMessagesController().r4.s1.f()) {
            showDialog(new z76(3, this.currentAccount, null, getParentActivity(), this));
        } else if (fo5Var != null) {
            ((ActionBarLayout) fo5Var).S(new yh4(null, null));
        }
    }

    public final UndoView k0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            ((FrameLayout) this.fragmentView).addView(undoView, g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void l0(Context context, View view, int i) {
        pj4 pj4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size() && (pj4Var = (pj4) arrayList.get(i)) != null) {
                int i2 = pj4Var.a;
                if (i2 == 6) {
                    if (!getUserConfig().p()) {
                        showDialog(new gq8((org.telegram.ui.ActionBar.e) this, 35, true));
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.enabled = !getMessagesController().s4;
                    gg7 messagesController = getMessagesController();
                    boolean z = tLMethod.enabled;
                    SharedPreferences.Editor edit = messagesController.d4.edit();
                    messagesController.s4 = z;
                    edit.putBoolean("folderTags", z).apply();
                    getConnectionsManager().sendRequest(tLMethod, new sy3(this, tLMethod, (byte) 5));
                    ((vre) view).setChecked(getMessagesController().s4);
                    rj4 rj4Var = this.b;
                    int i3 = this.s;
                    rj4Var.m(i3, this.w - i3);
                } else if (i2 == 2) {
                    mf7 mf7Var = pj4Var.d;
                    if (mf7Var != null && !mf7Var.d()) {
                        if (mf7Var.p) {
                            showDialog(new z76(3, this.currentAccount, null, context, this));
                        } else {
                            presentFragment(new yh4(mf7Var, null));
                        }
                    }
                } else if (i2 == 4) {
                    j0(getParentLayout());
                }
            }
        }
    }

    public final void m0(kj4 kj4Var) {
        if (!this.e) {
            if (kj4Var != null) {
                kj4Var.run();
                return;
            }
            return;
        }
        this.e = false;
        getNotificationCenter().k(ws7.P2, new Object[0]);
        getMessagesStorage().E1();
        ege egeVar = new ege();
        ArrayList V0 = getMessagesController().V0();
        int size = V0.size();
        for (int i = 0; i < size; i = zo6.h(((mf7) V0.get(i)).a, i, 1, egeVar.order)) {
        }
        getConnectionsManager().sendRequest(egeVar, new hg(kj4Var, (byte) 26));
    }

    public final void n0(boolean z) {
        CharSequence M0;
        this.showTagsRow = -1;
        pv pvVar = this.a;
        if (pvVar != null) {
            ArrayList arrayList = pvVar.O2;
            if (arrayList == null) {
                pvVar.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
        }
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.n;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        ArrayList arrayList4 = getMessagesController().R0;
        ArrayList V0 = getMessagesController().V0();
        int i = 1;
        arrayList3.add(new na(1, false));
        if (!arrayList4.isEmpty() && V0.size() < 10) {
            int size = arrayList3.size();
            String M02 = rf6.M0(2131750639, null);
            ?? naVar = new na(0, false);
            naVar.c = M02;
            arrayList3.add(naVar);
            for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                ?? naVar2 = new na(5, false);
                naVar2.e = (sub) arrayList4.get(i2);
                arrayList3.add(naVar2);
            }
            pv pvVar2 = this.a;
            if (pvVar2 != null) {
                pvVar2.O2.add(Long.valueOf(pm.y2(size, arrayList3.size() - 1)));
            }
            ?? naVar3 = new na(3, false);
            naVar3.c = null;
            arrayList3.add(naVar3);
        }
        if (!V0.isEmpty()) {
            this.s = arrayList3.size();
            String M03 = rf6.M0(2131750614, null);
            ?? naVar4 = new na(0, false);
            naVar4.c = M03;
            arrayList3.add(naVar4);
            this.r = arrayList3.size();
            for (int i3 = 0; i3 < V0.size(); i3++) {
                ?? naVar5 = new na(2, false);
                naVar5.d = (mf7) V0.get(i3);
                arrayList3.add(naVar5);
                if (gg7.w1(this.currentAccount).s4 && ((mf7) V0.get(i3)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            pv pvVar3 = this.a;
            if (pvVar3 != null) {
                ArrayList arrayList5 = pvVar3.O2;
                int i4 = this.s;
                int i5 = size2 - 1;
                if (V0.size() >= getMessagesController().r4.s1.f()) {
                    i = 0;
                }
                arrayList5.add(Long.valueOf(pm.y2(i4, i5 + i)));
            }
        } else {
            this.w = -1;
            this.s = -1;
        }
        if (V0.size() < getMessagesController().r4.s1.f()) {
            String M04 = rf6.M0(2131751639, null);
            ?? naVar6 = new na(4, false);
            naVar6.c = M04;
            arrayList3.add(naVar6);
        }
        ?? naVar7 = new na(3, false);
        naVar7.c = null;
        arrayList3.add(naVar7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M05 = rf6.M0(2131750543, null);
        ?? naVar8 = new na(6, false);
        naVar8.c = M05;
        arrayList3.add(naVar8);
        if (!getUserConfig().p()) {
            M0 = pm.S2(rf6.M0(2131750541, null), ave.F6, 2, new kj4(this, (byte) 0), null);
        } else {
            M0 = rf6.M0(2131750542, null);
        }
        ?? naVar9 = new na(3, false);
        naVar9.c = M0;
        arrayList3.add(naVar9);
        rj4 rj4Var = this.b;
        if (rj4Var != null) {
            if (z) {
                rj4Var.E(arrayList2, arrayList3);
            } else {
                rj4Var.f();
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        n0(false);
        getMessagesController().n3(true, null);
        getNotificationCenter().b(this, ws7.P2);
        getNotificationCenter().b(this, ws7.T2);
        if (getMessagesController().R0.isEmpty()) {
            getMessagesController().o3();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.P2);
        getNotificationCenter().n(this, ws7.T2);
        m0(null);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        UndoView undoView = this.d;
        if (undoView != null) {
            undoView.setTranslationY(-i4);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        rj4 rj4Var = this.b;
        if (rj4Var != null) {
            rj4Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
