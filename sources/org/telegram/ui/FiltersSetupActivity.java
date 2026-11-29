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
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements kp7 {
    public fv a;
    public ni4 b;
    public hw5 c;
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
        hashSet.add(Integer.valueOf(brb.k7));
        hashSet.add(Integer.valueOf(brb.N6));
        hashSet.add(Integer.valueOf(brb.o6));
        hashSet.add(Integer.valueOf(brb.Li));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    public final void c0(qm5 qm5Var) {
        int size = getMessagesController().U0().size();
        if ((size - 1 >= getMessagesController().m4.h1.f() && !getUserConfig().p()) || size >= getMessagesController().m4.i1.f()) {
            showDialog(new j66(3, this.currentAccount, null, getParentActivity(), this));
        } else if (qm5Var != null) {
            ((ActionBarLayout) qm5Var).S(new rg4(null, null));
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setTitle(nd6.M0(2131750624, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 18));
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231245);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        fv fvVar = new fv((byte) 21, context, this);
        this.a = fvVar;
        fvVar.t1();
        this.a.setClipChildren(false);
        hd3 hd3Var = new hd3();
        hd3Var.n(350L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        hd3Var.m = false;
        this.a.setItemAnimator(hd3Var);
        this.a.setSectionsDrawBackground(true);
        ((hd3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new v66(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        hw5 hw5Var = new hw5(new jh4(this));
        this.c = hw5Var;
        hw5Var.h(this.a);
        frameLayout.addView(this.a, dve.c(-1.0f, -1));
        fv fvVar2 = this.a;
        ni4 ni4Var = new ni4(this, context);
        this.b = ni4Var;
        fvVar2.setAdapter(ni4Var);
        this.a.setOnItemClickListener(new z44(this, context, (byte) 2));
        if (this.f) {
            g0(false);
            this.f = false;
            this.a.x0(this.b.b() - 1);
            hm.d3(new hi4(this, (byte) 1), 200L);
        }
        return this.fragmentView;
    }

    public final UndoView d0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            ((FrameLayout) this.fragmentView).addView(undoView, dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.N2) {
            g0(true);
        } else if (i == op7.R2) {
            g0(true);
        }
    }

    public final void e0(Context context, View view, int i) {
        li4 li4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size() && (li4Var = (li4) arrayList.get(i)) != null) {
                int i2 = li4Var.a;
                if (i2 == 6) {
                    if (!getUserConfig().p()) {
                        showDialog(new jn8((org.telegram.ui.ActionBar.e) this, 35, true));
                        return;
                    }
                    TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
                    tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().n4;
                    ye7 messagesController = getMessagesController();
                    boolean z = tL_messages_toggleDialogFilterTags.enabled;
                    SharedPreferences.Editor edit = messagesController.Y3.edit();
                    messagesController.n4 = z;
                    edit.putBoolean("folderTags", z).apply();
                    getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new sx3(this, tL_messages_toggleDialogFilterTags, (byte) 4));
                    ((xnb) view).setChecked(getMessagesController().n4);
                    ni4 ni4Var = this.b;
                    int i3 = this.s;
                    ni4Var.l(i3, this.w - i3);
                } else if (i2 == 2) {
                    ee7 ee7Var = li4Var.d;
                    if (ee7Var != null && !ee7Var.d()) {
                        if (ee7Var.p) {
                            showDialog(new j66(3, this.currentAccount, null, context, this));
                        } else {
                            presentFragment(new rg4(ee7Var, null));
                        }
                    }
                } else if (i2 == 4) {
                    c0(getParentLayout());
                }
            }
        }
    }

    public final void f0(hi4 hi4Var) {
        if (!this.e) {
            if (hi4Var != null) {
                hi4Var.run();
                return;
            }
            return;
        }
        this.e = false;
        getNotificationCenter().k(op7.N2, new Object[0]);
        getMessagesStorage().z1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList U0 = getMessagesController().U0();
        int size = U0.size();
        for (int i = 0; i < size; i = te4.g(((ee7) U0.get(i)).a, i, 1, tL_messages_updateDialogFiltersOrder.order)) {
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new zf(hi4Var, (byte) 28));
    }

    public final void g0(boolean z) {
        CharSequence M0;
        this.showTagsRow = -1;
        fv fvVar = this.a;
        if (fvVar != null) {
            ArrayList arrayList = fvVar.L2;
            if (arrayList == null) {
                fvVar.L2 = new ArrayList();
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
        ArrayList U0 = getMessagesController().U0();
        int i = 1;
        arrayList3.add(new ka(1, false));
        if (!arrayList4.isEmpty() && U0.size() < 10) {
            int size = arrayList3.size();
            String M02 = nd6.M0(2131750649, null);
            ?? kaVar = new ka(0, false);
            kaVar.c = M02;
            arrayList3.add(kaVar);
            for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                ?? kaVar2 = new ka(5, false);
                kaVar2.e = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i2);
                arrayList3.add(kaVar2);
            }
            fv fvVar2 = this.a;
            if (fvVar2 != null) {
                fvVar2.L2.add(Long.valueOf(hm.u2(size, arrayList3.size() - 1)));
            }
            ?? kaVar3 = new ka(3, false);
            kaVar3.c = null;
            arrayList3.add(kaVar3);
        }
        if (!U0.isEmpty()) {
            this.s = arrayList3.size();
            String M03 = nd6.M0(2131750624, null);
            ?? kaVar4 = new ka(0, false);
            kaVar4.c = M03;
            arrayList3.add(kaVar4);
            this.r = arrayList3.size();
            for (int i3 = 0; i3 < U0.size(); i3++) {
                ?? kaVar5 = new ka(2, false);
                kaVar5.d = (ee7) U0.get(i3);
                arrayList3.add(kaVar5);
                if (ye7.t1(this.currentAccount).n4 && ((ee7) U0.get(i3)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            fv fvVar3 = this.a;
            if (fvVar3 != null) {
                ArrayList arrayList5 = fvVar3.L2;
                int i4 = this.s;
                int i5 = size2 - 1;
                if (U0.size() >= getMessagesController().m4.i1.f()) {
                    i = 0;
                }
                arrayList5.add(Long.valueOf(hm.u2(i4, i5 + i)));
            }
        } else {
            this.w = -1;
            this.s = -1;
        }
        if (U0.size() < getMessagesController().m4.i1.f()) {
            String M04 = nd6.M0(2131751649, null);
            ?? kaVar6 = new ka(4, false);
            kaVar6.c = M04;
            arrayList3.add(kaVar6);
        }
        ?? kaVar7 = new ka(3, false);
        kaVar7.c = null;
        arrayList3.add(kaVar7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M05 = nd6.M0(2131750553, null);
        ?? kaVar8 = new ka(6, false);
        kaVar8.c = M05;
        arrayList3.add(kaVar8);
        if (!getUserConfig().p()) {
            M0 = hm.N2(nd6.M0(2131750551, null), brb.L6, 2, new hi4(this, (byte) 0), null);
        } else {
            M0 = nd6.M0(2131750552, null);
        }
        ?? kaVar9 = new ka(3, false);
        kaVar9.c = M0;
        arrayList3.add(kaVar9);
        ni4 ni4Var = this.b;
        if (ni4Var != null) {
            if (z) {
                ni4Var.E(arrayList2, arrayList3);
            } else {
                ni4Var.f();
            }
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.a, 16, new Class[]{fh5.class, pi4.class, oi4.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        arrayList.add(new csb(this.a, 196608, new Class[]{ji4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (bsb) null, brb.Mi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        g0(false);
        getMessagesController().l3(true, null);
        getNotificationCenter().b(this, op7.N2);
        getNotificationCenter().b(this, op7.R2);
        if (getMessagesController().M0.isEmpty()) {
            getMessagesController().m3();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, op7.N2);
        getNotificationCenter().n(this, op7.R2);
        f0(null);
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
        ni4 ni4Var = this.b;
        if (ni4Var != null) {
            ni4Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
