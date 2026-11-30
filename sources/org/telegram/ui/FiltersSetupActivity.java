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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.UndoView;
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements hq7 {
    public fu a;
    public mi4 b;
    public pw5 c;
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
        hashSet.add(Integer.valueOf(xrb.k7));
        hashSet.add(Integer.valueOf(xrb.N6));
        hashSet.add(Integer.valueOf(xrb.o6));
        hashSet.add(Integer.valueOf(xrb.Li));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    public final void b0(zm5 zm5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().l4.i1.f() && !getUserConfig().p()) || size >= getMessagesController().l4.j1.f()) {
            showDialog(new s66(3, this.currentAccount, null, getParentActivity(), this));
        } else if (zm5Var != null) {
            ((ActionBarLayout) zm5Var).S(new qg4(null, null));
        }
    }

    public final UndoView c0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            ((FrameLayout) this.fragmentView).addView(undoView, rwe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(xd6.M0(2131750648, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ug2(this, (byte) 18));
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        fu fuVar = new fu((byte) 21, context, this);
        this.a = fuVar;
        fuVar.u1();
        this.a.setClipChildren(false);
        lc3 lc3Var = new lc3();
        lc3Var.n(350L);
        lc3Var.o(v43.h);
        lc3Var.C = false;
        lc3Var.m = false;
        this.a.setItemAnimator(lc3Var);
        this.a.setSectionsDrawBackground(true);
        ((lc3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new e76(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        pw5 pw5Var = new pw5(new hh4(this));
        this.c = pw5Var;
        pw5Var.h(this.a);
        frameLayout.addView(this.a, rwe.c(-1.0f, -1));
        fu fuVar2 = this.a;
        mi4 mi4Var = new mi4(this, context);
        this.b = mi4Var;
        fuVar2.setAdapter(mi4Var);
        this.a.setOnItemClickListener(new g44(this, context, (byte) 2));
        if (this.f) {
            f0(false);
            this.f = false;
            this.a.y0(this.b.b() - 1);
            hl.e3(new fi4(this, (byte) 1), 200L);
        }
        return this.fragmentView;
    }

    public final void d0(Context context, View view, int i) {
        ki4 ki4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size() && (ki4Var = (ki4) arrayList.get(i)) != null) {
                int i2 = ki4Var.a;
                if (i2 == 6) {
                    if (!getUserConfig().p()) {
                        showDialog(new io8((org.telegram.ui.ActionBar.e) this, 35, true));
                        return;
                    }
                    TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
                    tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().m4;
                    ef7 messagesController = getMessagesController();
                    boolean z = tL_messages_toggleDialogFilterTags.enabled;
                    SharedPreferences.Editor edit = messagesController.Y3.edit();
                    messagesController.m4 = z;
                    edit.putBoolean("folderTags", z).apply();
                    getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new yw3(this, tL_messages_toggleDialogFilterTags, (byte) 4));
                    ((tob) view).setChecked(getMessagesController().m4);
                    mi4 mi4Var = this.b;
                    int i3 = this.s;
                    mi4Var.l(i3, this.w - i3);
                } else if (i2 == 2) {
                    ke7 ke7Var = ki4Var.d;
                    if (ke7Var != null && !ke7Var.d()) {
                        if (ke7Var.p) {
                            showDialog(new s66(3, this.currentAccount, null, context, this));
                        } else {
                            presentFragment(new qg4(ke7Var, null));
                        }
                    }
                } else if (i2 == 4) {
                    b0(getParentLayout());
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.N2) {
            f0(true);
        } else if (i == lq7.R2) {
            f0(true);
        }
    }

    public final void e0(fi4 fi4Var) {
        if (!this.e) {
            if (fi4Var != null) {
                fi4Var.run();
                return;
            }
            return;
        }
        this.e = false;
        getNotificationCenter().k(lq7.N2, new Object[0]);
        getMessagesStorage().z1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        for (int i = 0; i < size; i = se4.g(((ke7) T0.get(i)).a, i, 1, tL_messages_updateDialogFiltersOrder.order)) {
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new ye(fi4Var, (byte) 28));
    }

    public final void f0(boolean z) {
        CharSequence M0;
        this.showTagsRow = -1;
        fu fuVar = this.a;
        if (fuVar != null) {
            ArrayList arrayList = fuVar.L2;
            if (arrayList == null) {
                fuVar.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
        }
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.n;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        ArrayList arrayList4 = getMessagesController().M0;
        ArrayList T0 = getMessagesController().T0();
        int i = 1;
        arrayList3.add(new ka(1, false));
        if (!arrayList4.isEmpty() && T0.size() < 10) {
            int size = arrayList3.size();
            String M02 = xd6.M0(2131750673, null);
            ?? kaVar = new ka(0, false);
            kaVar.c = M02;
            arrayList3.add(kaVar);
            for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                ?? kaVar2 = new ka(5, false);
                kaVar2.e = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i2);
                arrayList3.add(kaVar2);
            }
            fu fuVar2 = this.a;
            if (fuVar2 != null) {
                fuVar2.L2.add(Long.valueOf(hl.v2(size, arrayList3.size() - 1)));
            }
            ?? kaVar3 = new ka(3, false);
            kaVar3.c = null;
            arrayList3.add(kaVar3);
        }
        if (!T0.isEmpty()) {
            this.s = arrayList3.size();
            String M03 = xd6.M0(2131750648, null);
            ?? kaVar4 = new ka(0, false);
            kaVar4.c = M03;
            arrayList3.add(kaVar4);
            this.r = arrayList3.size();
            for (int i3 = 0; i3 < T0.size(); i3++) {
                ?? kaVar5 = new ka(2, false);
                kaVar5.d = (ke7) T0.get(i3);
                arrayList3.add(kaVar5);
                if (ef7.s1(this.currentAccount).m4 && ((ke7) T0.get(i3)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            fu fuVar3 = this.a;
            if (fuVar3 != null) {
                ArrayList arrayList5 = fuVar3.L2;
                int i4 = this.s;
                int i5 = size2 - 1;
                if (T0.size() >= getMessagesController().l4.j1.f()) {
                    i = 0;
                }
                arrayList5.add(Long.valueOf(hl.v2(i4, i5 + i)));
            }
        } else {
            this.w = -1;
            this.s = -1;
        }
        if (T0.size() < getMessagesController().l4.j1.f()) {
            String M04 = xd6.M0(2131751673, null);
            ?? kaVar6 = new ka(4, false);
            kaVar6.c = M04;
            arrayList3.add(kaVar6);
        }
        ?? kaVar7 = new ka(3, false);
        kaVar7.c = null;
        arrayList3.add(kaVar7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M05 = xd6.M0(2131750577, null);
        ?? kaVar8 = new ka(6, false);
        kaVar8.c = M05;
        arrayList3.add(kaVar8);
        if (!getUserConfig().p()) {
            M0 = hl.O2(xd6.M0(2131750575, null), xrb.L6, 2, new fi4(this, (byte) 0), null);
        } else {
            M0 = xd6.M0(2131750576, null);
        }
        ?? kaVar9 = new ka(3, false);
        kaVar9.c = M0;
        arrayList3.add(kaVar9);
        mi4 mi4Var = this.b;
        if (mi4Var != null) {
            if (z) {
                mi4Var.E(arrayList2, arrayList3);
            } else {
                mi4Var.f();
            }
        }
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.a, 16, new Class[]{oh5.class, oi4.class, ni4.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        arrayList.add(new xsb(this.a, 196608, new Class[]{ii4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (wsb) null, xrb.Mi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        f0(false);
        getMessagesController().k3(true, null);
        getNotificationCenter().b(this, lq7.N2);
        getNotificationCenter().b(this, lq7.R2);
        if (getMessagesController().M0.isEmpty()) {
            getMessagesController().l3();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, lq7.N2);
        getNotificationCenter().n(this, lq7.R2);
        e0(null);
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
        mi4 mi4Var = this.b;
        if (mi4Var != null) {
            mi4Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
