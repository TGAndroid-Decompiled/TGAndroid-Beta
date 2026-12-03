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
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements as7 {
    public su a;
    public dk4 b;
    public jy5 c;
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
        hashSet.add(Integer.valueOf(wtb.k7));
        hashSet.add(Integer.valueOf(wtb.N6));
        hashSet.add(Integer.valueOf(wtb.o6));
        hashSet.add(Integer.valueOf(wtb.Li));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    public final void c0(so5 so5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().n4.j1.f() && !getUserConfig().p()) || size >= getMessagesController().n4.k1.f()) {
            showDialog(new k86(3, this.currentAccount, null, getParentActivity(), this));
        } else if (so5Var != null) {
            ((ActionBarLayout) so5Var).S(new hi4(null, null));
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(qf6.M0(2131750648, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 17));
        so5 so5Var = this.parentLayout;
        if (so5Var != null && ((ActionBarLayout) so5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        su suVar = new su((byte) 21, context, this);
        this.a = suVar;
        suVar.y1();
        this.a.setClipChildren(false);
        zd3 zd3Var = new zd3();
        zd3Var.n(350L);
        zd3Var.o(k63.h);
        zd3Var.C = false;
        zd3Var.m = false;
        this.a.setItemAnimator(zd3Var);
        this.a.setSectionsDrawBackground(true);
        ((zd3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new w86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        jy5 jy5Var = new jy5(new zi4(this));
        this.c = jy5Var;
        jy5Var.h(this.a);
        frameLayout.addView(this.a, sye.c(-1.0f, -1));
        su suVar2 = this.a;
        dk4 dk4Var = new dk4(this, context);
        this.b = dk4Var;
        suVar2.setAdapter(dk4Var);
        this.a.setOnItemClickListener(new y54(this, context, (byte) 2));
        if (this.f) {
            g0(false);
            this.f = false;
            this.a.z0(this.b.b() - 1);
            pl.f3(new xj4(this, (byte) 1), 200L);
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
            ((FrameLayout) this.fragmentView).addView(undoView, sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.N2) {
            g0(true);
        } else if (i == es7.R2) {
            g0(true);
        }
    }

    public final void e0(Context context, View view, int i) {
        bk4 bk4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size() && (bk4Var = (bk4) arrayList.get(i)) != null) {
                int i2 = bk4Var.a;
                if (i2 == 6) {
                    if (!getUserConfig().p()) {
                        showDialog(new dq8((org.telegram.ui.ActionBar.e) this, 35, true));
                        return;
                    }
                    TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
                    tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().o4;
                    ah7 messagesController = getMessagesController();
                    boolean z = tL_messages_toggleDialogFilterTags.enabled;
                    SharedPreferences.Editor edit = messagesController.a4.edit();
                    messagesController.o4 = z;
                    edit.putBoolean("folderTags", z).apply();
                    getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new qy3(this, tL_messages_toggleDialogFilterTags, (byte) 4));
                    ((uqb) view).setChecked(getMessagesController().o4);
                    dk4 dk4Var = this.b;
                    int i3 = this.s;
                    dk4Var.m(i3, this.w - i3);
                } else if (i2 == 2) {
                    gg7 gg7Var = bk4Var.d;
                    if (gg7Var != null && !gg7Var.d()) {
                        if (gg7Var.p) {
                            showDialog(new k86(3, this.currentAccount, null, context, this));
                        } else {
                            presentFragment(new hi4(gg7Var, null));
                        }
                    }
                } else if (i2 == 4) {
                    c0(getParentLayout());
                }
            }
        }
    }

    public final void f0(xj4 xj4Var) {
        if (!this.e) {
            if (xj4Var != null) {
                xj4Var.run();
                return;
            }
            return;
        }
        this.e = false;
        getNotificationCenter().k(es7.N2, new Object[0]);
        getMessagesStorage().A1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        for (int i = 0; i < size; i = en4.g(((gg7) T0.get(i)).a, i, 1, tL_messages_updateDialogFiltersOrder.order)) {
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new gf(xj4Var, (byte) 28));
    }

    public final void g0(boolean z) {
        CharSequence M0;
        this.showTagsRow = -1;
        su suVar = this.a;
        if (suVar != null) {
            ArrayList arrayList = suVar.L2;
            if (arrayList == null) {
                suVar.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
        }
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.n;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        ArrayList arrayList4 = getMessagesController().O0;
        ArrayList T0 = getMessagesController().T0();
        int i = 1;
        arrayList3.add(new ka(1, false));
        if (!arrayList4.isEmpty() && T0.size() < 10) {
            int size = arrayList3.size();
            String M02 = qf6.M0(2131750673, null);
            ?? kaVar = new ka(0, false);
            kaVar.c = M02;
            arrayList3.add(kaVar);
            for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                ?? kaVar2 = new ka(5, false);
                kaVar2.e = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i2);
                arrayList3.add(kaVar2);
            }
            su suVar2 = this.a;
            if (suVar2 != null) {
                suVar2.L2.add(Long.valueOf(pl.w2(size, arrayList3.size() - 1)));
            }
            ?? kaVar3 = new ka(3, false);
            kaVar3.c = null;
            arrayList3.add(kaVar3);
        }
        if (!T0.isEmpty()) {
            this.s = arrayList3.size();
            String M03 = qf6.M0(2131750648, null);
            ?? kaVar4 = new ka(0, false);
            kaVar4.c = M03;
            arrayList3.add(kaVar4);
            this.r = arrayList3.size();
            for (int i3 = 0; i3 < T0.size(); i3++) {
                ?? kaVar5 = new ka(2, false);
                kaVar5.d = (gg7) T0.get(i3);
                arrayList3.add(kaVar5);
                if (ah7.s1(this.currentAccount).o4 && ((gg7) T0.get(i3)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            su suVar3 = this.a;
            if (suVar3 != null) {
                ArrayList arrayList5 = suVar3.L2;
                int i4 = this.s;
                int i5 = size2 - 1;
                if (T0.size() >= getMessagesController().n4.k1.f()) {
                    i = 0;
                }
                arrayList5.add(Long.valueOf(pl.w2(i4, i5 + i)));
            }
        } else {
            this.w = -1;
            this.s = -1;
        }
        if (T0.size() < getMessagesController().n4.k1.f()) {
            String M04 = qf6.M0(2131751673, null);
            ?? kaVar6 = new ka(4, false);
            kaVar6.c = M04;
            arrayList3.add(kaVar6);
        }
        ?? kaVar7 = new ka(3, false);
        kaVar7.c = null;
        arrayList3.add(kaVar7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M05 = qf6.M0(2131750577, null);
        ?? kaVar8 = new ka(6, false);
        kaVar8.c = M05;
        arrayList3.add(kaVar8);
        if (!getUserConfig().p()) {
            M0 = pl.P2(qf6.M0(2131750575, null), wtb.L6, 2, new xj4(this, (byte) 0), null);
        } else {
            M0 = qf6.M0(2131750576, null);
        }
        ?? kaVar9 = new ka(3, false);
        kaVar9.c = M0;
        arrayList3.add(kaVar9);
        dk4 dk4Var = this.b;
        if (dk4Var != null) {
            if (z) {
                dk4Var.E(arrayList2, arrayList3);
            } else {
                dk4Var.f();
            }
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.a, 16, new Class[]{hj5.class, fk4.class, ek4.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.a, 196608, new Class[]{zj4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (vub) null, wtb.Mi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        g0(false);
        getMessagesController().k3(true, null);
        getNotificationCenter().b(this, es7.N2);
        getNotificationCenter().b(this, es7.R2);
        if (getMessagesController().O0.isEmpty()) {
            getMessagesController().l3();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, es7.N2);
        getNotificationCenter().n(this, es7.R2);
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
        dk4 dk4Var = this.b;
        if (dk4Var != null) {
            dk4Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
