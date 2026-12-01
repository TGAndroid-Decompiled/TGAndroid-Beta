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
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements jr7 {
    public eu a;
    public jj4 b;
    public ox5 c;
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
        hashSet.add(Integer.valueOf(ctb.k7));
        hashSet.add(Integer.valueOf(ctb.N6));
        hashSet.add(Integer.valueOf(ctb.o6));
        hashSet.add(Integer.valueOf(ctb.Li));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    public final void b0(xn5 xn5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().l4.i1.f() && !getUserConfig().p()) || size >= getMessagesController().l4.j1.f()) {
            showDialog(new p76(3, this.currentAccount, null, getParentActivity(), this));
        } else if (xn5Var != null) {
            ((ActionBarLayout) xn5Var).S(new mh4(null, null));
        }
    }

    public final UndoView c0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            ((FrameLayout) this.fragmentView).addView(undoView, uxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ve6.M0(2131750648, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 17));
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).U0) {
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
        this.a.setLayoutManager(new b86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        ox5 ox5Var = new ox5(new fi4(this));
        this.c = ox5Var;
        ox5Var.h(this.a);
        frameLayout.addView(this.a, uxe.c(-1.0f, -1));
        eu euVar2 = this.a;
        jj4 jj4Var = new jj4(this, context);
        this.b = jj4Var;
        euVar2.setAdapter(jj4Var);
        this.a.setOnItemClickListener(new d54(this, context, (byte) 2));
        if (this.f) {
            f0(false);
            this.f = false;
            this.a.z0(this.b.b() - 1);
            gl.e3(new dj4(this, (byte) 1), 200L);
        }
        return this.fragmentView;
    }

    public final void d0(Context context, View view, int i) {
        hj4 hj4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size() && (hj4Var = (hj4) arrayList.get(i)) != null) {
                int i2 = hj4Var.a;
                if (i2 == 6) {
                    if (!getUserConfig().p()) {
                        showDialog(new np8((org.telegram.ui.ActionBar.e) this, 35, true));
                        return;
                    }
                    TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
                    tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().m4;
                    fg7 messagesController = getMessagesController();
                    boolean z = tL_messages_toggleDialogFilterTags.enabled;
                    SharedPreferences.Editor edit = messagesController.Y3.edit();
                    messagesController.m4 = z;
                    edit.putBoolean("folderTags", z).apply();
                    getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new wx3(this, tL_messages_toggleDialogFilterTags, (byte) 4));
                    ((zpb) view).setChecked(getMessagesController().m4);
                    jj4 jj4Var = this.b;
                    int i3 = this.s;
                    jj4Var.l(i3, this.w - i3);
                } else if (i2 == 2) {
                    lf7 lf7Var = hj4Var.d;
                    if (lf7Var != null && !lf7Var.d()) {
                        if (lf7Var.p) {
                            showDialog(new p76(3, this.currentAccount, null, context, this));
                        } else {
                            presentFragment(new mh4(lf7Var, null));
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
        if (i == nr7.N2) {
            f0(true);
        } else if (i == nr7.R2) {
            f0(true);
        }
    }

    public final void e0(dj4 dj4Var) {
        if (!this.e) {
            if (dj4Var != null) {
                dj4Var.run();
                return;
            }
            return;
        }
        this.e = false;
        getNotificationCenter().k(nr7.N2, new Object[0]);
        getMessagesStorage().z1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        for (int i = 0; i < size; i = of4.g(((lf7) T0.get(i)).a, i, 1, tL_messages_updateDialogFiltersOrder.order)) {
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new xe(dj4Var, (byte) 28));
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
            String M02 = ve6.M0(2131750673, null);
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
            String M03 = ve6.M0(2131750648, null);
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
            String M04 = ve6.M0(2131751673, null);
            ?? jaVar6 = new ja(4, false);
            jaVar6.c = M04;
            arrayList3.add(jaVar6);
        }
        ?? jaVar7 = new ja(3, false);
        jaVar7.c = null;
        arrayList3.add(jaVar7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M05 = ve6.M0(2131750577, null);
        ?? jaVar8 = new ja(6, false);
        jaVar8.c = M05;
        arrayList3.add(jaVar8);
        if (!getUserConfig().p()) {
            M0 = gl.O2(ve6.M0(2131750575, null), ctb.L6, 2, new dj4(this, (byte) 0), null);
        } else {
            M0 = ve6.M0(2131750576, null);
        }
        ?? jaVar9 = new ja(3, false);
        jaVar9.c = M0;
        arrayList3.add(jaVar9);
        jj4 jj4Var = this.b;
        if (jj4Var != null) {
            if (z) {
                jj4Var.E(arrayList2, arrayList3);
            } else {
                jj4Var.f();
            }
        }
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.a, 16, new Class[]{mi5.class, lj4.class, kj4.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        arrayList.add(new cub(this.a, 196608, new Class[]{fj4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (bub) null, ctb.Mi));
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
        getNotificationCenter().b(this, nr7.N2);
        getNotificationCenter().b(this, nr7.R2);
        if (getMessagesController().M0.isEmpty()) {
            getMessagesController().l3();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, nr7.N2);
        getNotificationCenter().n(this, nr7.R2);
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
        jj4 jj4Var = this.b;
        if (jj4Var != null) {
            jj4Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
