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
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements qv7 {
    public cv a;
    public il4 b;
    public b16 c;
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
        hashSet.add(Integer.valueOf(gyb.e7));
        hashSet.add(Integer.valueOf(gyb.H6));
        hashSet.add(Integer.valueOf(gyb.i6));
        hashSet.add(Integer.valueOf(gyb.Di));
        hashSet.add(Integer.valueOf(gyb.t6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.F6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ki6.M0(2131750650, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 18));
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cv cvVar = new cv((byte) 22, context, this);
        this.a = cvVar;
        cvVar.y1();
        this.a.setClipChildren(false);
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.a.setItemAnimator(ve3Var);
        this.a.setSectionsDrawBackground(true);
        ((ve3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new qb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        b16 b16Var = new b16(new fk4(this));
        this.c = b16Var;
        b16Var.h(this.a);
        frameLayout.addView(this.a, l3f.c(-1.0f, -1));
        cv cvVar2 = this.a;
        il4 il4Var = new il4(this, context);
        this.b = il4Var;
        cvVar2.setAdapter(il4Var);
        this.a.setOnItemClickListener(new v64(this, context, (byte) 2));
        if (this.f) {
            h0(false);
            this.f = false;
            this.a.A0(this.b.b() - 1);
            bm.g3(new cl4(this, (byte) 1), 200L);
        }
        return this.fragmentView;
    }

    public final void d0(ir5 ir5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().n4.i1.f() && !getUserConfig().p()) || size >= getMessagesController().n4.j1.f()) {
            showDialog(new eb6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (ir5Var != null) {
            ((ActionBarLayout) ir5Var).R(new nj4(null, null));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.P2) {
            h0(true);
        } else if (i == uv7.T2) {
            h0(true);
        }
    }

    public final UndoView e0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            ((FrameLayout) this.fragmentView).addView(undoView, l3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void f0(Context context, View view, int i) {
        gl4 gl4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size() && (gl4Var = (gl4) arrayList.get(i)) != null) {
                int i2 = gl4Var.a;
                if (i2 == 6) {
                    if (!getUserConfig().p()) {
                        showDialog(new ut8((org.telegram.ui.ActionBar.e) this, 35, true));
                        return;
                    }
                    TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
                    tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().o4;
                    oj7 messagesController = getMessagesController();
                    boolean z = tL_messages_toggleDialogFilterTags.enabled;
                    SharedPreferences.Editor edit = messagesController.a4.edit();
                    messagesController.o4 = z;
                    edit.putBoolean("folderTags", z).apply();
                    getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new oz3(this, tL_messages_toggleDialogFilterTags, (byte) 4));
                    ((evb) view).setChecked(getMessagesController().o4);
                    il4 il4Var = this.b;
                    int i3 = this.s;
                    il4Var.m(i3, this.w - i3);
                } else if (i2 == 2) {
                    ti7 ti7Var = gl4Var.d;
                    if (ti7Var != null && !ti7Var.d()) {
                        if (ti7Var.p) {
                            showDialog(new eb6(3, this.currentAccount, null, context, this));
                        } else {
                            presentFragment(new nj4(ti7Var, null));
                        }
                    }
                } else if (i2 == 4) {
                    d0(getParentLayout());
                }
            }
        }
    }

    public final void g0(cl4 cl4Var) {
        if (!this.e) {
            if (cl4Var != null) {
                cl4Var.run();
                return;
            }
            return;
        }
        this.e = false;
        getNotificationCenter().k(uv7.P2, new Object[0]);
        getMessagesStorage().C1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        for (int i = 0; i < size; i = jo4.g(((ti7) T0.get(i)).a, i, 1, tL_messages_updateDialogFiltersOrder.order)) {
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new tf(cl4Var, (byte) 28));
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.a, 16, new Class[]{yl5.class, kl4.class, jl4.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        arrayList.add(new kzb(this.a, 196608, new Class[]{el4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (jzb) null, gyb.Ei));
        return arrayList;
    }

    public final void h0(boolean z) {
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
            String M02 = ki6.M0(2131750675, null);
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
            String M03 = ki6.M0(2131750650, null);
            ?? naVar4 = new na(0, false);
            naVar4.c = M03;
            arrayList3.add(naVar4);
            this.r = arrayList3.size();
            for (int i3 = 0; i3 < T0.size(); i3++) {
                ?? naVar5 = new na(2, false);
                naVar5.d = (ti7) T0.get(i3);
                arrayList3.add(naVar5);
                if (oj7.s1(this.currentAccount).o4 && ((ti7) T0.get(i3)).m >= 0) {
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
                if (T0.size() >= getMessagesController().n4.j1.f()) {
                    i = 0;
                }
                arrayList5.add(Long.valueOf(bm.x2(i4, i5 + i)));
            }
        } else {
            this.w = -1;
            this.s = -1;
        }
        if (T0.size() < getMessagesController().n4.j1.f()) {
            String M04 = ki6.M0(2131751675, null);
            ?? naVar6 = new na(4, false);
            naVar6.c = M04;
            arrayList3.add(naVar6);
        }
        ?? naVar7 = new na(3, false);
        naVar7.c = null;
        arrayList3.add(naVar7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M05 = ki6.M0(2131750579, null);
        ?? naVar8 = new na(6, false);
        naVar8.c = M05;
        arrayList3.add(naVar8);
        if (!getUserConfig().p()) {
            M0 = bm.Q2(ki6.M0(2131750577, null), gyb.F6, 2, new cl4(this, (byte) 0), null);
        } else {
            M0 = ki6.M0(2131750578, null);
        }
        ?? naVar9 = new na(3, false);
        naVar9.c = M0;
        arrayList3.add(naVar9);
        il4 il4Var = this.b;
        if (il4Var != null) {
            if (z) {
                il4Var.E(arrayList2, arrayList3);
            } else {
                il4Var.f();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        h0(false);
        getMessagesController().k3(true, null);
        getNotificationCenter().b(this, uv7.P2);
        getNotificationCenter().b(this, uv7.T2);
        if (getMessagesController().O0.isEmpty()) {
            getMessagesController().l3();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, uv7.P2);
        getNotificationCenter().n(this, uv7.T2);
        g0(null);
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
        il4 il4Var = this.b;
        if (il4Var != null) {
            il4Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
