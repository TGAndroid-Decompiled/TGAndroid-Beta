package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.UndoView;
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements uv7 {
    public ov a;
    public dm4 b;
    public m16 c;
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
        hashSet.add(Integer.valueOf(aje.e7));
        hashSet.add(Integer.valueOf(aje.H6));
        hashSet.add(Integer.valueOf(aje.i6));
        hashSet.add(Integer.valueOf(aje.Di));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(ki6.M0(2131750614, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 18));
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ov ovVar = new ov((byte) 21, context, this);
        this.a = ovVar;
        ovVar.z1();
        this.a.setClipChildren(false);
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.a.setItemAnimator(qe3Var);
        this.a.setSectionsDrawBackground(true);
        ((qe3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new tb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        m16 m16Var = new m16(new al4(this));
        this.c = m16Var;
        m16Var.h(this.a);
        frameLayout.addView(this.a, nqh.c(-1.0f, -1));
        ov ovVar2 = this.a;
        dm4 dm4Var = new dm4(this, context);
        this.b = dm4Var;
        ovVar2.setAdapter(dm4Var);
        this.a.setOnItemClickListener(new ix3(this, context, (byte) 4));
        if (this.f) {
            o0(false);
            this.f = false;
            this.a.B0(this.b.b() - 1);
            nm.i3(new xl4(this, (byte) 1), 200L);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.P2) {
            o0(true);
        } else if (i == yv7.T2) {
            o0(true);
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.a, 16, new Class[]{zl5.class, fm4.class, em4.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.a, 196608, new Class[]{zl4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (dke) null, aje.Ei));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(jr5 jr5Var) {
        int size = getMessagesController().V0().size();
        if ((size - 1 >= getMessagesController().r4.p1.f() && !getUserConfig().p()) || size >= getMessagesController().r4.q1.f()) {
            showDialog(new gb6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (jr5Var != null) {
            ((ActionBarLayout) jr5Var).S(new hk4(null, null));
        }
    }

    public final UndoView l0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            ((FrameLayout) this.fragmentView).addView(undoView, nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void m0(Context context, View view, int i) {
        bm4 bm4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size() && (bm4Var = (bm4) arrayList.get(i)) != null) {
                int i2 = bm4Var.a;
                if (i2 == 6) {
                    if (!getUserConfig().p()) {
                        showDialog(new lt8((org.telegram.ui.ActionBar.e) this, 35, true));
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.enabled = !getMessagesController().s4;
                    gj7 messagesController = getMessagesController();
                    boolean z = tLMethod.enabled;
                    SharedPreferences.Editor edit = messagesController.d4.edit();
                    messagesController.s4 = z;
                    edit.putBoolean("folderTags", z).apply();
                    getConnectionsManager().sendRequest(tLMethod, new i04(this, tLMethod, (byte) 5));
                    ((xfe) view).setChecked(getMessagesController().s4);
                    dm4 dm4Var = this.b;
                    int i3 = this.s;
                    dm4Var.m(i3, this.w - i3);
                } else if (i2 == 2) {
                    ni7 ni7Var = bm4Var.d;
                    if (ni7Var != null && !ni7Var.d()) {
                        if (ni7Var.p) {
                            showDialog(new gb6(3, this.currentAccount, null, context, this));
                        } else {
                            presentFragment(new hk4(ni7Var, null));
                        }
                    }
                } else if (i2 == 4) {
                    k0(getParentLayout());
                }
            }
        }
    }

    public final void n0(xl4 xl4Var) {
        if (!this.e) {
            if (xl4Var != null) {
                xl4Var.run();
                return;
            }
            return;
        }
        this.e = false;
        getNotificationCenter().k(yv7.P2, new Object[0]);
        getMessagesStorage().D1();
        g4e g4eVar = new g4e();
        ArrayList V0 = getMessagesController().V0();
        int size = V0.size();
        for (int i = 0; i < size; i = ss6.g(((ni7) V0.get(i)).a, i, 1, g4eVar.order)) {
        }
        getConnectionsManager().sendRequest(g4eVar, new fg(xl4Var, (byte) 26));
    }

    public final void o0(boolean z) {
        CharSequence M0;
        this.showTagsRow = -1;
        ov ovVar = this.a;
        if (ovVar != null) {
            ArrayList arrayList = ovVar.O2;
            if (arrayList == null) {
                ovVar.O2 = new ArrayList();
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
        ArrayList V0 = getMessagesController().V0();
        int i = 1;
        arrayList3.add(new la(1, false));
        if (!arrayList4.isEmpty() && V0.size() < 10) {
            int size = arrayList3.size();
            String M02 = ki6.M0(2131750639, null);
            ?? laVar = new la(0, false);
            laVar.c = M02;
            arrayList3.add(laVar);
            for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                ?? laVar2 = new la(5, false);
                laVar2.e = (ayb) arrayList4.get(i2);
                arrayList3.add(laVar2);
            }
            ov ovVar2 = this.a;
            if (ovVar2 != null) {
                ovVar2.O2.add(Long.valueOf(nm.y2(size, arrayList3.size() - 1)));
            }
            ?? laVar3 = new la(3, false);
            laVar3.c = null;
            arrayList3.add(laVar3);
        }
        if (!V0.isEmpty()) {
            this.s = arrayList3.size();
            String M03 = ki6.M0(2131750614, null);
            ?? laVar4 = new la(0, false);
            laVar4.c = M03;
            arrayList3.add(laVar4);
            this.r = arrayList3.size();
            for (int i3 = 0; i3 < V0.size(); i3++) {
                ?? laVar5 = new la(2, false);
                laVar5.d = (ni7) V0.get(i3);
                arrayList3.add(laVar5);
                if (gj7.w1(this.currentAccount).s4 && ((ni7) V0.get(i3)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            ov ovVar3 = this.a;
            if (ovVar3 != null) {
                ArrayList arrayList5 = ovVar3.O2;
                int i4 = this.s;
                int i5 = size2 - 1;
                if (V0.size() >= getMessagesController().r4.q1.f()) {
                    i = 0;
                }
                arrayList5.add(Long.valueOf(nm.y2(i4, i5 + i)));
            }
        } else {
            this.w = -1;
            this.s = -1;
        }
        if (V0.size() < getMessagesController().r4.q1.f()) {
            String M04 = ki6.M0(2131751639, null);
            ?? laVar6 = new la(4, false);
            laVar6.c = M04;
            arrayList3.add(laVar6);
        }
        ?? laVar7 = new la(3, false);
        laVar7.c = null;
        arrayList3.add(laVar7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M05 = ki6.M0(2131750543, null);
        ?? laVar8 = new la(6, false);
        laVar8.c = M05;
        arrayList3.add(laVar8);
        if (!getUserConfig().p()) {
            M0 = nm.S2(ki6.M0(2131750541, null), aje.F6, 2, new xl4(this, (byte) 0), null);
        } else {
            M0 = ki6.M0(2131750542, null);
        }
        ?? laVar9 = new la(3, false);
        laVar9.c = M0;
        arrayList3.add(laVar9);
        dm4 dm4Var = this.b;
        if (dm4Var != null) {
            if (z) {
                dm4Var.E(arrayList2, arrayList3);
            } else {
                dm4Var.f();
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        o0(false);
        getMessagesController().p3(true, null);
        getNotificationCenter().b(this, yv7.P2);
        getNotificationCenter().b(this, yv7.T2);
        if (getMessagesController().R0.isEmpty()) {
            getMessagesController().q3();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.P2);
        getNotificationCenter().n(this, yv7.T2);
        n0(null);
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
        dm4 dm4Var = this.b;
        if (dm4Var != null) {
            dm4Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
