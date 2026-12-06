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
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements ut7 {
    public xu a;
    public pk4 b;
    public yy5 c;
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
        hashSet.add(Integer.valueOf(svb.k7));
        hashSet.add(Integer.valueOf(svb.N6));
        hashSet.add(Integer.valueOf(svb.o6));
        hashSet.add(Integer.valueOf(svb.Ji));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    public final void c0(fp5 fp5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().n4.k1.f() && !getUserConfig().p()) || size >= getMessagesController().n4.l1.f()) {
            showDialog(new z86(3, this.currentAccount, null, getParentActivity(), this));
        } else if (fp5Var != null) {
            ((ActionBarLayout) fp5Var).S(new vi4(null, null));
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(fg6.M0(2131750649, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 17));
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        xu xuVar = new xu((byte) 21, context, this);
        this.a = xuVar;
        xuVar.y1();
        this.a.setClipChildren(false);
        ee3 ee3Var = new ee3();
        ee3Var.n(350L);
        ee3Var.o(n63.h);
        ee3Var.C = false;
        ee3Var.m = false;
        this.a.setItemAnimator(ee3Var);
        this.a.setSectionsDrawBackground(true);
        ((ee3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new l96(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        yy5 yy5Var = new yy5(new mj4(this));
        this.c = yy5Var;
        yy5Var.h(this.a);
        frameLayout.addView(this.a, n0f.c(-1.0f, -1));
        xu xuVar2 = this.a;
        pk4 pk4Var = new pk4(this, context);
        this.b = pk4Var;
        xuVar2.setAdapter(pk4Var);
        this.a.setOnItemClickListener(new c64(this, context, (byte) 2));
        if (this.f) {
            g0(false);
            this.f = false;
            this.a.z0(this.b.b() - 1);
            ul.f3(new jk4(this, (byte) 1), 200L);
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
            ((FrameLayout) this.fragmentView).addView(undoView, n0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.P2) {
            g0(true);
        } else if (i == yt7.T2) {
            g0(true);
        }
    }

    public final void e0(Context context, View view, int i) {
        nk4 nk4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size() && (nk4Var = (nk4) arrayList.get(i)) != null) {
                int i2 = nk4Var.a;
                if (i2 == 6) {
                    if (!getUserConfig().p()) {
                        showDialog(new tr8((org.telegram.ui.ActionBar.e) this, 35, true));
                        return;
                    }
                    TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
                    tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().o4;
                    qh7 messagesController = getMessagesController();
                    boolean z = tL_messages_toggleDialogFilterTags.enabled;
                    SharedPreferences.Editor edit = messagesController.a4.edit();
                    messagesController.o4 = z;
                    edit.putBoolean("folderTags", z).apply();
                    getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new vy3(this, tL_messages_toggleDialogFilterTags, (byte) 4));
                    ((osb) view).setChecked(getMessagesController().o4);
                    pk4 pk4Var = this.b;
                    int i3 = this.s;
                    pk4Var.m(i3, this.w - i3);
                } else if (i2 == 2) {
                    wg7 wg7Var = nk4Var.d;
                    if (wg7Var != null && !wg7Var.d()) {
                        if (wg7Var.p) {
                            showDialog(new z86(3, this.currentAccount, null, context, this));
                        } else {
                            presentFragment(new vi4(wg7Var, null));
                        }
                    }
                } else if (i2 == 4) {
                    c0(getParentLayout());
                }
            }
        }
    }

    public final void f0(jk4 jk4Var) {
        if (!this.e) {
            if (jk4Var != null) {
                jk4Var.run();
                return;
            }
            return;
        }
        this.e = false;
        getNotificationCenter().k(yt7.P2, new Object[0]);
        getMessagesStorage().A1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        for (int i = 0; i < size; i = xg4.g(((wg7) T0.get(i)).a, i, 1, tL_messages_updateDialogFiltersOrder.order)) {
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new nf(jk4Var, (byte) 28));
    }

    public final void g0(boolean z) {
        CharSequence M0;
        this.showTagsRow = -1;
        xu xuVar = this.a;
        if (xuVar != null) {
            ArrayList arrayList = xuVar.L2;
            if (arrayList == null) {
                xuVar.L2 = new ArrayList();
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
        arrayList3.add(new ma(1, false));
        if (!arrayList4.isEmpty() && T0.size() < 10) {
            int size = arrayList3.size();
            String M02 = fg6.M0(2131750674, null);
            ?? maVar = new ma(0, false);
            maVar.c = M02;
            arrayList3.add(maVar);
            for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                ?? maVar2 = new ma(5, false);
                maVar2.e = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i2);
                arrayList3.add(maVar2);
            }
            xu xuVar2 = this.a;
            if (xuVar2 != null) {
                xuVar2.L2.add(Long.valueOf(ul.w2(size, arrayList3.size() - 1)));
            }
            ?? maVar3 = new ma(3, false);
            maVar3.c = null;
            arrayList3.add(maVar3);
        }
        if (!T0.isEmpty()) {
            this.s = arrayList3.size();
            String M03 = fg6.M0(2131750649, null);
            ?? maVar4 = new ma(0, false);
            maVar4.c = M03;
            arrayList3.add(maVar4);
            this.r = arrayList3.size();
            for (int i3 = 0; i3 < T0.size(); i3++) {
                ?? maVar5 = new ma(2, false);
                maVar5.d = (wg7) T0.get(i3);
                arrayList3.add(maVar5);
                if (qh7.s1(this.currentAccount).o4 && ((wg7) T0.get(i3)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            xu xuVar3 = this.a;
            if (xuVar3 != null) {
                ArrayList arrayList5 = xuVar3.L2;
                int i4 = this.s;
                int i5 = size2 - 1;
                if (T0.size() >= getMessagesController().n4.l1.f()) {
                    i = 0;
                }
                arrayList5.add(Long.valueOf(ul.w2(i4, i5 + i)));
            }
        } else {
            this.w = -1;
            this.s = -1;
        }
        if (T0.size() < getMessagesController().n4.l1.f()) {
            String M04 = fg6.M0(2131751674, null);
            ?? maVar6 = new ma(4, false);
            maVar6.c = M04;
            arrayList3.add(maVar6);
        }
        ?? maVar7 = new ma(3, false);
        maVar7.c = null;
        arrayList3.add(maVar7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M05 = fg6.M0(2131750578, null);
        ?? maVar8 = new ma(6, false);
        maVar8.c = M05;
        arrayList3.add(maVar8);
        if (!getUserConfig().p()) {
            M0 = ul.P2(fg6.M0(2131750576, null), svb.L6, 2, new jk4(this, (byte) 0), null);
        } else {
            M0 = fg6.M0(2131750577, null);
        }
        ?? maVar9 = new ma(3, false);
        maVar9.c = M0;
        arrayList3.add(maVar9);
        pk4 pk4Var = this.b;
        if (pk4Var != null) {
            if (z) {
                pk4Var.E(arrayList2, arrayList3);
            } else {
                pk4Var.f();
            }
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.a, 16, new Class[]{vj5.class, rk4.class, qk4.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        arrayList.add(new swb(this.a, 196608, new Class[]{lk4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (rwb) null, svb.Ki));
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
        getNotificationCenter().b(this, yt7.P2);
        getNotificationCenter().b(this, yt7.T2);
        if (getMessagesController().O0.isEmpty()) {
            getMessagesController().l3();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yt7.P2);
        getNotificationCenter().n(this, yt7.T2);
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
        pk4 pk4Var = this.b;
        if (pk4Var != null) {
            pk4Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
