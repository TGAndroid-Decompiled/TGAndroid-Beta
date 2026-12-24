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
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements f38 {
    public ew a;
    public gq4 b;
    public m76 c;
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
        hashSet.add(Integer.valueOf(l8c.e7));
        hashSet.add(Integer.valueOf(l8c.H6));
        hashSet.add(Integer.valueOf(l8c.i6));
        hashSet.add(Integer.valueOf(l8c.Di));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131750614, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 18));
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ew ewVar = new ew((byte) 21, context, this);
        this.a = ewVar;
        ewVar.z1();
        this.a.setClipChildren(false);
        th3 th3Var = new th3();
        th3Var.n(350L);
        th3Var.o(m93.h);
        th3Var.C = false;
        th3Var.m = false;
        this.a.setItemAnimator(th3Var);
        this.a.setSectionsDrawBackground(true);
        ((th3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new di6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        m76 m76Var = new m76(new ap4(this));
        this.c = m76Var;
        m76Var.h(this.a);
        frameLayout.addView(this.a, mgf.c(-1.0f, -1));
        ew ewVar2 = this.a;
        gq4 gq4Var = new gq4(this, context);
        this.b = gq4Var;
        ewVar2.setAdapter(gq4Var);
        this.a.setOnItemClickListener(new x44(this, context, (byte) 3));
        if (this.f) {
            n0(false);
            this.f = false;
            this.a.B0(this.b.b() - 1);
            cn.h3(new aq4(this, (byte) 1), 200L);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.P2) {
            n0(true);
        } else if (i == j38.T2) {
            n0(true);
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.a, 16, new Class[]{xr5.class, iq4.class, hq4.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        arrayList.add(new p9c(this.a, 196608, new Class[]{cq4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (o9c) null, l8c.Ei));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(hx5 hx5Var) {
        int size = getMessagesController().U0().size();
        if ((size - 1 >= getMessagesController().r4.o1.f() && !getUserConfig().p()) || size >= getMessagesController().r4.p1.f()) {
            showDialog(new rh6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (hx5Var != null) {
            ((ActionBarLayout) hx5Var).S(new go4(null, null));
        }
    }

    public final UndoView k0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            ((FrameLayout) this.fragmentView).addView(undoView, mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void l0(Context context, View view, int i) {
        eq4 eq4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size() && (eq4Var = (eq4) arrayList.get(i)) != null) {
                int i2 = eq4Var.a;
                if (i2 == 6) {
                    if (!getUserConfig().p()) {
                        showDialog(new z19((org.telegram.ui.ActionBar.e) this, 35, true));
                        return;
                    }
                    TLMethod_messages_toggleDialogFilterTags tLMethod_messages_toggleDialogFilterTags = new TLMethod_messages_toggleDialogFilterTags();
                    tLMethod_messages_toggleDialogFilterTags.enabled = !getMessagesController().s4;
                    pq7 messagesController = getMessagesController();
                    boolean z = tLMethod_messages_toggleDialogFilterTags.enabled;
                    SharedPreferences.Editor edit = messagesController.d4.edit();
                    messagesController.s4 = z;
                    edit.putBoolean("folderTags", z).apply();
                    getConnectionsManager().sendRequest(tLMethod_messages_toggleDialogFilterTags, new q34(this, tLMethod_messages_toggleDialogFilterTags, (byte) 5));
                    ((g5c) view).setChecked(getMessagesController().s4);
                    gq4 gq4Var = this.b;
                    int i3 = this.s;
                    gq4Var.m(i3, this.w - i3);
                } else if (i2 == 2) {
                    vp7 vp7Var = eq4Var.d;
                    if (vp7Var != null && !vp7Var.d()) {
                        if (vp7Var.p) {
                            showDialog(new rh6(3, this.currentAccount, null, context, this));
                        } else {
                            presentFragment(new go4(vp7Var, null));
                        }
                    }
                } else if (i2 == 4) {
                    j0(getParentLayout());
                }
            }
        }
    }

    public final void m0(aq4 aq4Var) {
        if (!this.e) {
            if (aq4Var != null) {
                aq4Var.run();
                return;
            }
            return;
        }
        this.e = false;
        getNotificationCenter().k(j38.P2, new Object[0]);
        getMessagesStorage().C1();
        TLMethod_messages_updateDialogFiltersOrder tLMethod_messages_updateDialogFiltersOrder = new TLMethod_messages_updateDialogFiltersOrder();
        ArrayList U0 = getMessagesController().U0();
        int size = U0.size();
        for (int i = 0; i < size; i = yz6.e(((vp7) U0.get(i)).a, i, 1, tLMethod_messages_updateDialogFiltersOrder.order)) {
        }
        getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFiltersOrder, new ug(aq4Var, (byte) 27));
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
        ArrayList U0 = getMessagesController().U0();
        int i = 1;
        arrayList3.add(new na(1, false));
        if (!arrayList4.isEmpty() && U0.size() < 10) {
            int size = arrayList3.size();
            String M02 = xo6.M0(2131750639, null);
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
        if (!U0.isEmpty()) {
            this.s = arrayList3.size();
            String M03 = xo6.M0(2131750614, null);
            ?? naVar4 = new na(0, false);
            naVar4.c = M03;
            arrayList3.add(naVar4);
            this.r = arrayList3.size();
            for (int i3 = 0; i3 < U0.size(); i3++) {
                ?? naVar5 = new na(2, false);
                naVar5.d = (vp7) U0.get(i3);
                arrayList3.add(naVar5);
                if (pq7.v1(this.currentAccount).s4 && ((vp7) U0.get(i3)).m >= 0) {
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
                if (U0.size() >= getMessagesController().r4.p1.f()) {
                    i = 0;
                }
                arrayList5.add(Long.valueOf(cn.y2(i4, i5 + i)));
            }
        } else {
            this.w = -1;
            this.s = -1;
        }
        if (U0.size() < getMessagesController().r4.p1.f()) {
            String M04 = xo6.M0(2131751639, null);
            ?? naVar6 = new na(4, false);
            naVar6.c = M04;
            arrayList3.add(naVar6);
        }
        ?? naVar7 = new na(3, false);
        naVar7.c = null;
        arrayList3.add(naVar7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M05 = xo6.M0(2131750543, null);
        ?? naVar8 = new na(6, false);
        naVar8.c = M05;
        arrayList3.add(naVar8);
        if (!getUserConfig().p()) {
            M0 = cn.R2(xo6.M0(2131750541, null), l8c.F6, 2, new aq4(this, (byte) 0), null);
        } else {
            M0 = xo6.M0(2131750542, null);
        }
        ?? naVar9 = new na(3, false);
        naVar9.c = M0;
        arrayList3.add(naVar9);
        gq4 gq4Var = this.b;
        if (gq4Var != null) {
            if (z) {
                gq4Var.E(arrayList2, arrayList3);
            } else {
                gq4Var.f();
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        n0(false);
        getMessagesController().o3(true, null);
        getNotificationCenter().b(this, j38.P2);
        getNotificationCenter().b(this, j38.T2);
        if (getMessagesController().R0.isEmpty()) {
            getMessagesController().p3();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.P2);
        getNotificationCenter().n(this, j38.T2);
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
        gq4 gq4Var = this.b;
        if (gq4Var != null) {
            gq4Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
