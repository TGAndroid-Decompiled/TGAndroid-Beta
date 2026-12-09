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
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements zu7 {
    public cv a;
    public uk4 b;
    public c06 c;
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
        hashSet.add(Integer.valueOf(nwb.k7));
        hashSet.add(Integer.valueOf(nwb.N6));
        hashSet.add(Integer.valueOf(nwb.o6));
        hashSet.add(Integer.valueOf(nwb.Ji));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    public final void c0(jq5 jq5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().n4.k1.f() && !getUserConfig().p()) || size >= getMessagesController().n4.l1.f()) {
            showDialog(new fa6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (jq5Var != null) {
            ((ActionBarLayout) jq5Var).S(new zi4(null, null));
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(kh6.M0(2131750649, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 17));
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cv cvVar = new cv((byte) 21, context, this);
        this.a = cvVar;
        cvVar.y1();
        this.a.setClipChildren(false);
        je3 je3Var = new je3();
        je3Var.n(350L);
        je3Var.o(t63.h);
        je3Var.C = false;
        je3Var.m = false;
        this.a.setItemAnimator(je3Var);
        this.a.setSectionsDrawBackground(true);
        ((je3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new ra6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        c06 c06Var = new c06(new qj4(this));
        this.c = c06Var;
        c06Var.h(this.a);
        frameLayout.addView(this.a, k1f.c(-1.0f, -1));
        cv cvVar2 = this.a;
        uk4 uk4Var = new uk4(this, context);
        this.b = uk4Var;
        cvVar2.setAdapter(uk4Var);
        this.a.setOnItemClickListener(new g64(this, context, (byte) 2));
        if (this.f) {
            g0(false);
            this.f = false;
            this.a.z0(this.b.b() - 1);
            bm.g3(new nk4(this, (byte) 1), 200L);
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
            ((FrameLayout) this.fragmentView).addView(undoView, k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.P2) {
            g0(true);
        } else if (i == dv7.T2) {
            g0(true);
        }
    }

    public final void e0(Context context, View view, int i) {
        sk4 sk4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size() && (sk4Var = (sk4) arrayList.get(i)) != null) {
                int i2 = sk4Var.a;
                if (i2 == 6) {
                    if (!getUserConfig().p()) {
                        showDialog(new ys8((org.telegram.ui.ActionBar.e) this, 35, true));
                        return;
                    }
                    TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
                    tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().o4;
                    xi7 messagesController = getMessagesController();
                    boolean z = tL_messages_toggleDialogFilterTags.enabled;
                    SharedPreferences.Editor edit = messagesController.a4.edit();
                    messagesController.o4 = z;
                    edit.putBoolean("folderTags", z).apply();
                    getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new zy3(this, tL_messages_toggleDialogFilterTags, (byte) 4));
                    ((ktb) view).setChecked(getMessagesController().o4);
                    uk4 uk4Var = this.b;
                    int i3 = this.s;
                    uk4Var.m(i3, this.w - i3);
                } else if (i2 == 2) {
                    di7 di7Var = sk4Var.d;
                    if (di7Var != null && !di7Var.d()) {
                        if (di7Var.p) {
                            showDialog(new fa6(3, this.currentAccount, null, context, this));
                        } else {
                            presentFragment(new zi4(di7Var, null));
                        }
                    }
                } else if (i2 == 4) {
                    c0(getParentLayout());
                }
            }
        }
    }

    public final void f0(nk4 nk4Var) {
        if (!this.e) {
            if (nk4Var != null) {
                nk4Var.run();
                return;
            }
            return;
        }
        this.e = false;
        getNotificationCenter().k(dv7.P2, new Object[0]);
        getMessagesStorage().A1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        for (int i = 0; i < size; i = bh4.g(((di7) T0.get(i)).a, i, 1, tL_messages_updateDialogFiltersOrder.order)) {
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new tf(nk4Var, (byte) 28));
    }

    public final void g0(boolean z) {
        CharSequence M0;
        this.showTagsRow = -1;
        cv cvVar = this.a;
        if (cvVar != null) {
            ArrayList arrayList = cvVar.L2;
            if (arrayList == null) {
                cvVar.L2 = new ArrayList();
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
        arrayList3.add(new na(1, false));
        if (!arrayList4.isEmpty() && T0.size() < 10) {
            int size = arrayList3.size();
            String M02 = kh6.M0(2131750674, null);
            ?? naVar = new na(0, false);
            naVar.c = M02;
            arrayList3.add(naVar);
            for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                ?? naVar2 = new na(5, false);
                naVar2.e = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i2);
                arrayList3.add(naVar2);
            }
            cv cvVar2 = this.a;
            if (cvVar2 != null) {
                cvVar2.L2.add(Long.valueOf(bm.x2(size, arrayList3.size() - 1)));
            }
            ?? naVar3 = new na(3, false);
            naVar3.c = null;
            arrayList3.add(naVar3);
        }
        if (!T0.isEmpty()) {
            this.s = arrayList3.size();
            String M03 = kh6.M0(2131750649, null);
            ?? naVar4 = new na(0, false);
            naVar4.c = M03;
            arrayList3.add(naVar4);
            this.r = arrayList3.size();
            for (int i3 = 0; i3 < T0.size(); i3++) {
                ?? naVar5 = new na(2, false);
                naVar5.d = (di7) T0.get(i3);
                arrayList3.add(naVar5);
                if (xi7.s1(this.currentAccount).o4 && ((di7) T0.get(i3)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            cv cvVar3 = this.a;
            if (cvVar3 != null) {
                ArrayList arrayList5 = cvVar3.L2;
                int i4 = this.s;
                int i5 = size2 - 1;
                if (T0.size() >= getMessagesController().n4.l1.f()) {
                    i = 0;
                }
                arrayList5.add(Long.valueOf(bm.x2(i4, i5 + i)));
            }
        } else {
            this.w = -1;
            this.s = -1;
        }
        if (T0.size() < getMessagesController().n4.l1.f()) {
            String M04 = kh6.M0(2131751674, null);
            ?? naVar6 = new na(4, false);
            naVar6.c = M04;
            arrayList3.add(naVar6);
        }
        ?? naVar7 = new na(3, false);
        naVar7.c = null;
        arrayList3.add(naVar7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M05 = kh6.M0(2131750578, null);
        ?? naVar8 = new na(6, false);
        naVar8.c = M05;
        arrayList3.add(naVar8);
        if (!getUserConfig().p()) {
            M0 = bm.Q2(kh6.M0(2131750576, null), nwb.L6, 2, new nk4(this, (byte) 0), null);
        } else {
            M0 = kh6.M0(2131750577, null);
        }
        ?? naVar9 = new na(3, false);
        naVar9.c = M0;
        arrayList3.add(naVar9);
        uk4 uk4Var = this.b;
        if (uk4Var != null) {
            if (z) {
                uk4Var.E(arrayList2, arrayList3);
            } else {
                uk4Var.f();
            }
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.a, 16, new Class[]{zk5.class, wk4.class, vk4.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        arrayList.add(new nxb(this.a, 196608, new Class[]{qk4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (mxb) null, nwb.Ki));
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
        getNotificationCenter().b(this, dv7.P2);
        getNotificationCenter().b(this, dv7.T2);
        if (getMessagesController().O0.isEmpty()) {
            getMessagesController().l3();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.P2);
        getNotificationCenter().n(this, dv7.T2);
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
        uk4 uk4Var = this.b;
        if (uk4Var != null) {
            uk4Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
