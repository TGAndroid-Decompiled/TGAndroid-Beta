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
    public ru a;
    public dk4 b;
    public iy5 c;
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
        hashSet.add(Integer.valueOf(xtb.k7));
        hashSet.add(Integer.valueOf(xtb.N6));
        hashSet.add(Integer.valueOf(xtb.o6));
        hashSet.add(Integer.valueOf(xtb.Li));
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    public final void c0(ro5 ro5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().l4.i1.f() && !getUserConfig().p()) || size >= getMessagesController().l4.j1.f()) {
            showDialog(new j86(3, this.currentAccount, null, getParentActivity(), this));
        } else if (ro5Var != null) {
            ((ActionBarLayout) ro5Var).S(new hi4(null, null));
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(pf6.M0(2131750648, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 17));
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null && ((ActionBarLayout) ro5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ru ruVar = new ru((byte) 21, context, this);
        this.a = ruVar;
        ruVar.y1();
        this.a.setClipChildren(false);
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.a.setItemAnimator(yd3Var);
        this.a.setSectionsDrawBackground(true);
        ((yd3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new v86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        iy5 iy5Var = new iy5(new zi4(this));
        this.c = iy5Var;
        iy5Var.h(this.a);
        frameLayout.addView(this.a, tye.c(-1.0f, -1));
        ru ruVar2 = this.a;
        dk4 dk4Var = new dk4(this, context);
        this.b = dk4Var;
        ruVar2.setAdapter(dk4Var);
        this.a.setOnItemClickListener(new x54(this, context, (byte) 2));
        if (this.f) {
            g0(false);
            this.f = false;
            this.a.z0(this.b.b() - 1);
            ol.e3(new xj4(this, (byte) 1), 200L);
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
            ((FrameLayout) this.fragmentView).addView(undoView, tye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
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
                    tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().m4;
                    zg7 messagesController = getMessagesController();
                    boolean z = tL_messages_toggleDialogFilterTags.enabled;
                    SharedPreferences.Editor edit = messagesController.Y3.edit();
                    messagesController.m4 = z;
                    edit.putBoolean("folderTags", z).apply();
                    getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new py3(this, tL_messages_toggleDialogFilterTags, (byte) 4));
                    ((uqb) view).setChecked(getMessagesController().m4);
                    dk4 dk4Var = this.b;
                    int i3 = this.s;
                    dk4Var.m(i3, this.w - i3);
                } else if (i2 == 2) {
                    fg7 fg7Var = bk4Var.d;
                    if (fg7Var != null && !fg7Var.d()) {
                        if (fg7Var.p) {
                            showDialog(new j86(3, this.currentAccount, null, context, this));
                        } else {
                            presentFragment(new hi4(fg7Var, null));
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
        getMessagesStorage().z1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        for (int i = 0; i < size; i = jg4.g(((fg7) T0.get(i)).a, i, 1, tL_messages_updateDialogFiltersOrder.order)) {
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new ff(xj4Var, (byte) 28));
    }

    public final void g0(boolean z) {
        CharSequence M0;
        this.showTagsRow = -1;
        ru ruVar = this.a;
        if (ruVar != null) {
            ArrayList arrayList = ruVar.L2;
            if (arrayList == null) {
                ruVar.L2 = new ArrayList();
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
            String M02 = pf6.M0(2131750673, null);
            ?? kaVar = new ka(0, false);
            kaVar.c = M02;
            arrayList3.add(kaVar);
            for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                ?? kaVar2 = new ka(5, false);
                kaVar2.e = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i2);
                arrayList3.add(kaVar2);
            }
            ru ruVar2 = this.a;
            if (ruVar2 != null) {
                ruVar2.L2.add(Long.valueOf(ol.v2(size, arrayList3.size() - 1)));
            }
            ?? kaVar3 = new ka(3, false);
            kaVar3.c = null;
            arrayList3.add(kaVar3);
        }
        if (!T0.isEmpty()) {
            this.s = arrayList3.size();
            String M03 = pf6.M0(2131750648, null);
            ?? kaVar4 = new ka(0, false);
            kaVar4.c = M03;
            arrayList3.add(kaVar4);
            this.r = arrayList3.size();
            for (int i3 = 0; i3 < T0.size(); i3++) {
                ?? kaVar5 = new ka(2, false);
                kaVar5.d = (fg7) T0.get(i3);
                arrayList3.add(kaVar5);
                if (zg7.s1(this.currentAccount).m4 && ((fg7) T0.get(i3)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            ru ruVar3 = this.a;
            if (ruVar3 != null) {
                ArrayList arrayList5 = ruVar3.L2;
                int i4 = this.s;
                int i5 = size2 - 1;
                if (T0.size() >= getMessagesController().l4.j1.f()) {
                    i = 0;
                }
                arrayList5.add(Long.valueOf(ol.v2(i4, i5 + i)));
            }
        } else {
            this.w = -1;
            this.s = -1;
        }
        if (T0.size() < getMessagesController().l4.j1.f()) {
            String M04 = pf6.M0(2131751673, null);
            ?? kaVar6 = new ka(4, false);
            kaVar6.c = M04;
            arrayList3.add(kaVar6);
        }
        ?? kaVar7 = new ka(3, false);
        kaVar7.c = null;
        arrayList3.add(kaVar7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M05 = pf6.M0(2131750577, null);
        ?? kaVar8 = new ka(6, false);
        kaVar8.c = M05;
        arrayList3.add(kaVar8);
        if (!getUserConfig().p()) {
            M0 = ol.O2(pf6.M0(2131750575, null), xtb.L6, 2, new xj4(this, (byte) 0), null);
        } else {
            M0 = pf6.M0(2131750576, null);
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
        arrayList.add(new xub(this.a, 16, new Class[]{gj5.class, fk4.class, ek4.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.d6));
        arrayList.add(new xub(this.a, 196608, new Class[]{zj4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (wub) null, xtb.Mi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        g0(false);
        getMessagesController().j3(true, null);
        getNotificationCenter().b(this, es7.N2);
        getNotificationCenter().b(this, es7.R2);
        if (getMessagesController().M0.isEmpty()) {
            getMessagesController().k3();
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
