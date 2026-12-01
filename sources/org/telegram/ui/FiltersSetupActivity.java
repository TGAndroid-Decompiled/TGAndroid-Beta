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
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements gr7 {
    public eu a;
    public ij4 b;
    public nx5 c;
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
        hashSet.add(Integer.valueOf(zsb.k7));
        hashSet.add(Integer.valueOf(zsb.N6));
        hashSet.add(Integer.valueOf(zsb.o6));
        hashSet.add(Integer.valueOf(zsb.Li));
        hashSet.add(Integer.valueOf(zsb.z6));
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.L6));
        hashSet.add(Integer.valueOf(zsb.d7));
        hashSet.add(Integer.valueOf(zsb.i6));
        hashSet.add(Integer.valueOf(zsb.t8));
        hashSet.add(Integer.valueOf(zsb.A8));
        hashSet.add(Integer.valueOf(zsb.v8));
        hashSet.add(Integer.valueOf(zsb.s8));
    }

    public final void b0(wn5 wn5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().l4.i1.f() && !getUserConfig().p()) || size >= getMessagesController().l4.j1.f()) {
            showDialog(new o76(3, this.currentAccount, null, getParentActivity(), this));
        } else if (wn5Var != null) {
            ((ActionBarLayout) wn5Var).S(new lh4(null, null));
        }
    }

    public final UndoView c0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            ((FrameLayout) this.fragmentView).addView(undoView, rxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ue6.M0(2131750648, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 17));
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        eu euVar = new eu((byte) 21, context, this);
        this.a = euVar;
        euVar.x1();
        this.a.setClipChildren(false);
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        this.a.setItemAnimator(fd3Var);
        this.a.setSectionsDrawBackground(true);
        ((fd3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new a86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        nx5 nx5Var = new nx5(new ei4(this));
        this.c = nx5Var;
        nx5Var.h(this.a);
        frameLayout.addView(this.a, rxe.c(-1.0f, -1));
        eu euVar2 = this.a;
        ij4 ij4Var = new ij4(this, context);
        this.b = ij4Var;
        euVar2.setAdapter(ij4Var);
        this.a.setOnItemClickListener(new c54(this, context, (byte) 2));
        if (this.f) {
            f0(false);
            this.f = false;
            this.a.z0(this.b.b() - 1);
            gl.e3(new cj4(this, (byte) 1), 200L);
        }
        return this.fragmentView;
    }

    public final void d0(Context context, View view, int i) {
        gj4 gj4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size() && (gj4Var = (gj4) arrayList.get(i)) != null) {
                int i2 = gj4Var.a;
                if (i2 == 6) {
                    if (!getUserConfig().p()) {
                        showDialog(new kp8((org.telegram.ui.ActionBar.e) this, 35, true));
                        return;
                    }
                    TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
                    tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().m4;
                    fg7 messagesController = getMessagesController();
                    boolean z = tL_messages_toggleDialogFilterTags.enabled;
                    SharedPreferences.Editor edit = messagesController.Y3.edit();
                    messagesController.m4 = z;
                    edit.putBoolean("folderTags", z).apply();
                    getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new vx3(this, tL_messages_toggleDialogFilterTags, (byte) 4));
                    ((wpb) view).setChecked(getMessagesController().m4);
                    ij4 ij4Var = this.b;
                    int i3 = this.s;
                    ij4Var.l(i3, this.w - i3);
                } else if (i2 == 2) {
                    lf7 lf7Var = gj4Var.d;
                    if (lf7Var != null && !lf7Var.d()) {
                        if (lf7Var.p) {
                            showDialog(new o76(3, this.currentAccount, null, context, this));
                        } else {
                            presentFragment(new lh4(lf7Var, null));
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
        if (i == kr7.N2) {
            f0(true);
        } else if (i == kr7.R2) {
            f0(true);
        }
    }

    public final void e0(cj4 cj4Var) {
        if (!this.e) {
            if (cj4Var != null) {
                cj4Var.run();
                return;
            }
            return;
        }
        this.e = false;
        getNotificationCenter().k(kr7.N2, new Object[0]);
        getMessagesStorage().z1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        for (int i = 0; i < size; i = nf4.g(((lf7) T0.get(i)).a, i, 1, tL_messages_updateDialogFiltersOrder.order)) {
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new xe(cj4Var, (byte) 28));
    }

    public final void f0(boolean z) {
        CharSequence M0;
        this.showTagsRow = -1;
        eu euVar = this.a;
        if (euVar != null) {
            ArrayList arrayList = euVar.L2;
            if (arrayList == null) {
                euVar.L2 = new ArrayList();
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
        arrayList3.add(new ja(1, false));
        if (!arrayList4.isEmpty() && T0.size() < 10) {
            int size = arrayList3.size();
            String M02 = ue6.M0(2131750673, null);
            ?? jaVar = new ja(0, false);
            jaVar.c = M02;
            arrayList3.add(jaVar);
            for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                ?? jaVar2 = new ja(5, false);
                jaVar2.e = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i2);
                arrayList3.add(jaVar2);
            }
            eu euVar2 = this.a;
            if (euVar2 != null) {
                euVar2.L2.add(Long.valueOf(gl.v2(size, arrayList3.size() - 1)));
            }
            ?? jaVar3 = new ja(3, false);
            jaVar3.c = null;
            arrayList3.add(jaVar3);
        }
        if (!T0.isEmpty()) {
            this.s = arrayList3.size();
            String M03 = ue6.M0(2131750648, null);
            ?? jaVar4 = new ja(0, false);
            jaVar4.c = M03;
            arrayList3.add(jaVar4);
            this.r = arrayList3.size();
            for (int i3 = 0; i3 < T0.size(); i3++) {
                ?? jaVar5 = new ja(2, false);
                jaVar5.d = (lf7) T0.get(i3);
                arrayList3.add(jaVar5);
                if (fg7.s1(this.currentAccount).m4 && ((lf7) T0.get(i3)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            eu euVar3 = this.a;
            if (euVar3 != null) {
                ArrayList arrayList5 = euVar3.L2;
                int i4 = this.s;
                int i5 = size2 - 1;
                if (T0.size() >= getMessagesController().l4.j1.f()) {
                    i = 0;
                }
                arrayList5.add(Long.valueOf(gl.v2(i4, i5 + i)));
            }
        } else {
            this.w = -1;
            this.s = -1;
        }
        if (T0.size() < getMessagesController().l4.j1.f()) {
            String M04 = ue6.M0(2131751673, null);
            ?? jaVar6 = new ja(4, false);
            jaVar6.c = M04;
            arrayList3.add(jaVar6);
        }
        ?? jaVar7 = new ja(3, false);
        jaVar7.c = null;
        arrayList3.add(jaVar7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M05 = ue6.M0(2131750577, null);
        ?? jaVar8 = new ja(6, false);
        jaVar8.c = M05;
        arrayList3.add(jaVar8);
        if (!getUserConfig().p()) {
            M0 = gl.O2(ue6.M0(2131750575, null), zsb.L6, 2, new cj4(this, (byte) 0), null);
        } else {
            M0 = ue6.M0(2131750576, null);
        }
        ?? jaVar9 = new ja(3, false);
        jaVar9.c = M0;
        arrayList3.add(jaVar9);
        ij4 ij4Var = this.b;
        if (ij4Var != null) {
            if (z) {
                ij4Var.E(arrayList2, arrayList3);
            } else {
                ij4Var.f();
            }
        }
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ztb(this.a, 16, new Class[]{li5.class, kj4.class, jj4.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.d6));
        arrayList.add(new ztb(this.a, 196608, new Class[]{ej4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (ytb) null, zsb.Mi));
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
        getNotificationCenter().b(this, kr7.N2);
        getNotificationCenter().b(this, kr7.R2);
        if (getMessagesController().M0.isEmpty()) {
            getMessagesController().l3();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, kr7.N2);
        getNotificationCenter().n(this, kr7.R2);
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
        ij4 ij4Var = this.b;
        if (ij4Var != null) {
            ij4Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
