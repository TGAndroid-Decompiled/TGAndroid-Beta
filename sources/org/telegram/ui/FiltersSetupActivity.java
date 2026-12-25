package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_toggleDialogFilterTags;
import org.telegram.tlgen.TLMethod_messages_updateDialogFiltersOrder;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.UndoView;
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements r28 {
    public ew a;
    public eq4 b;
    public j76 c;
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
        hashSet.add(Integer.valueOf(d7c.e7));
        hashSet.add(Integer.valueOf(d7c.H6));
        hashSet.add(Integer.valueOf(d7c.i6));
        hashSet.add(Integer.valueOf(d7c.Di));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131750614, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 18));
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ew ewVar = new ew((byte) 21, context, this);
        this.a = ewVar;
        ewVar.z1();
        this.a.setClipChildren(false);
        rh3 rh3Var = new rh3();
        rh3Var.n(350L);
        rh3Var.o(k93.h);
        rh3Var.C = false;
        rh3Var.m = false;
        this.a.setItemAnimator(rh3Var);
        this.a.setSectionsDrawBackground(true);
        ((rh3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new bi6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        j76 j76Var = new j76(new zo4(this));
        this.c = j76Var;
        j76Var.h(this.a);
        frameLayout.addView(this.a, eff.c(-1.0f, -1));
        ew ewVar2 = this.a;
        eq4 eq4Var = new eq4(this, context);
        this.b = eq4Var;
        ewVar2.setAdapter(eq4Var);
        this.a.setOnItemClickListener(new v44(this, context, (byte) 3));
        if (this.f) {
            n0(false);
            this.f = false;
            this.a.B0(this.b.b() - 1);
            cn.h3(new yp4(this, (byte) 1), 200L);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.P2) {
            n0(true);
        } else if (i == v28.T2) {
            n0(true);
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.a, 16, new Class[]{tr5.class, gq4.class, fq4.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        arrayList.add(new h8c(this.a, 196608, new Class[]{aq4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (g8c) null, d7c.Ei));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(dx5 dx5Var) {
        int size = getMessagesController().V0().size();
        if ((size - 1 >= getMessagesController().r4.o1.f() && !getUserConfig().p()) || size >= getMessagesController().r4.p1.f()) {
            showDialog(new ph6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (dx5Var != null) {
            ((ActionBarLayout) dx5Var).S(new eo4(null, null));
        }
    }

    public final UndoView k0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            ((FrameLayout) this.fragmentView).addView(undoView, eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void l0(Context context, View view, int i) {
        cq4 cq4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size() && (cq4Var = (cq4) arrayList.get(i)) != null) {
                int i2 = cq4Var.a;
                if (i2 == 6) {
                    if (!getUserConfig().p()) {
                        showDialog(new a19((org.telegram.ui.ActionBar.e) this, 35, true));
                        return;
                    }
                    TLMethod_messages_toggleDialogFilterTags tLMethod_messages_toggleDialogFilterTags = new TLMethod_messages_toggleDialogFilterTags();
                    tLMethod_messages_toggleDialogFilterTags.enabled = !getMessagesController().s4;
                    cq7 messagesController = getMessagesController();
                    boolean z = tLMethod_messages_toggleDialogFilterTags.enabled;
                    SharedPreferences.Editor edit = messagesController.d4.edit();
                    messagesController.s4 = z;
                    edit.putBoolean("folderTags", z).apply();
                    getConnectionsManager().sendRequest(tLMethod_messages_toggleDialogFilterTags, new o34(this, tLMethod_messages_toggleDialogFilterTags, (byte) 5));
                    ((a4c) view).setChecked(getMessagesController().s4);
                    eq4 eq4Var = this.b;
                    int i3 = this.s;
                    eq4Var.m(i3, this.w - i3);
                } else if (i2 == 2) {
                    ip7 ip7Var = cq4Var.d;
                    if (ip7Var != null && !ip7Var.d()) {
                        if (ip7Var.p) {
                            showDialog(new ph6(3, this.currentAccount, null, context, this));
                        } else {
                            presentFragment(new eo4(ip7Var, null));
                        }
                    }
                } else if (i2 == 4) {
                    j0(getParentLayout());
                }
            }
        }
    }

    public final void m0(yp4 yp4Var) {
        if (!this.e) {
            if (yp4Var != null) {
                yp4Var.run();
                return;
            }
            return;
        }
        this.e = false;
        getNotificationCenter().k(v28.P2, new Object[0]);
        getMessagesStorage().C1();
        TLMethod_messages_updateDialogFiltersOrder tLMethod_messages_updateDialogFiltersOrder = new TLMethod_messages_updateDialogFiltersOrder();
        ArrayList V0 = getMessagesController().V0();
        int size = V0.size();
        for (int i = 0; i < size; i = jz6.f(((ip7) V0.get(i)).a, i, 1, tLMethod_messages_updateDialogFiltersOrder.order)) {
        }
        getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFiltersOrder, new ug(yp4Var, (byte) 27));
    }

    public final void n0(boolean z) {
        CharSequence M0;
        this.showTagsRow = -1;
        ew ewVar = this.a;
        if (ewVar != null) {
            ArrayList arrayList = ewVar.O2;
            if (arrayList == null) {
                ewVar.O2 = new ArrayList();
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
            String M02 = uo6.M0(2131750639, null);
            ?? naVar = new na(0, false);
            naVar.c = M02;
            arrayList3.add(naVar);
            for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                ?? naVar2 = new na(5, false);
                naVar2.e = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i2);
                arrayList3.add(naVar2);
            }
            ew ewVar2 = this.a;
            if (ewVar2 != null) {
                ewVar2.O2.add(Long.valueOf(cn.y2(size, arrayList3.size() - 1)));
            }
            ?? naVar3 = new na(3, false);
            naVar3.c = null;
            arrayList3.add(naVar3);
        }
        if (!V0.isEmpty()) {
            this.s = arrayList3.size();
            String M03 = uo6.M0(2131750614, null);
            ?? naVar4 = new na(0, false);
            naVar4.c = M03;
            arrayList3.add(naVar4);
            this.r = arrayList3.size();
            for (int i3 = 0; i3 < V0.size(); i3++) {
                ?? naVar5 = new na(2, false);
                naVar5.d = (ip7) V0.get(i3);
                arrayList3.add(naVar5);
                if (cq7.w1(this.currentAccount).s4 && ((ip7) V0.get(i3)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            ew ewVar3 = this.a;
            if (ewVar3 != null) {
                ArrayList arrayList5 = ewVar3.O2;
                int i4 = this.s;
                int i5 = size2 - 1;
                if (V0.size() >= getMessagesController().r4.p1.f()) {
                    i = 0;
                }
                arrayList5.add(Long.valueOf(cn.y2(i4, i5 + i)));
            }
        } else {
            this.w = -1;
            this.s = -1;
        }
        if (V0.size() < getMessagesController().r4.p1.f()) {
            String M04 = uo6.M0(2131751639, null);
            ?? naVar6 = new na(4, false);
            naVar6.c = M04;
            arrayList3.add(naVar6);
        }
        ?? naVar7 = new na(3, false);
        naVar7.c = null;
        arrayList3.add(naVar7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M05 = uo6.M0(2131750543, null);
        ?? naVar8 = new na(6, false);
        naVar8.c = M05;
        arrayList3.add(naVar8);
        if (!getUserConfig().p()) {
            M0 = cn.R2(uo6.M0(2131750541, null), d7c.F6, 2, new yp4(this, (byte) 0), null);
        } else {
            M0 = uo6.M0(2131750542, null);
        }
        ?? naVar9 = new na(3, false);
        naVar9.c = M0;
        arrayList3.add(naVar9);
        eq4 eq4Var = this.b;
        if (eq4Var != null) {
            if (z) {
                eq4Var.E(arrayList2, arrayList3);
            } else {
                eq4Var.f();
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        n0(false);
        getMessagesController().p3(true, null);
        getNotificationCenter().b(this, v28.P2);
        getNotificationCenter().b(this, v28.T2);
        if (getMessagesController().R0.isEmpty()) {
            getMessagesController().q3();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.P2);
        getNotificationCenter().n(this, v28.T2);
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
        eq4 eq4Var = this.b;
        if (eq4Var != null) {
            eq4Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
