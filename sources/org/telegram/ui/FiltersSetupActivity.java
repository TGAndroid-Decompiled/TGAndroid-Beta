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
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements nu7 {
    public bv a;
    public tk4 b;
    public a06 c;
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
        hashSet.add(Integer.valueOf(jwb.k7));
        hashSet.add(Integer.valueOf(jwb.N6));
        hashSet.add(Integer.valueOf(jwb.o6));
        hashSet.add(Integer.valueOf(jwb.Ji));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(jh6.M0(2131750650, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 18));
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bv bvVar = new bv((byte) 21, context, this);
        this.a = bvVar;
        bvVar.y1();
        this.a.setClipChildren(false);
        he3 he3Var = new he3();
        he3Var.n(350L);
        he3Var.o(r63.h);
        he3Var.C = false;
        he3Var.m = false;
        this.a.setItemAnimator(he3Var);
        this.a.setSectionsDrawBackground(true);
        ((he3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new pa6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        a06 a06Var = new a06(new qj4(this));
        this.c = a06Var;
        a06Var.h(this.a);
        frameLayout.addView(this.a, b1f.c(-1.0f, -1));
        bv bvVar2 = this.a;
        tk4 tk4Var = new tk4(this, context);
        this.b = tk4Var;
        bvVar2.setAdapter(tk4Var);
        this.a.setOnItemClickListener(new e64(this, context, (byte) 2));
        if (this.f) {
            h0(false);
            this.f = false;
            this.a.z0(this.b.b() - 1);
            am.g3(new nk4(this, (byte) 1), 200L);
        }
        return this.fragmentView;
    }

    public final void d0(iq5 iq5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().n4.j1.f() && !getUserConfig().p()) || size >= getMessagesController().n4.k1.f()) {
            showDialog(new da6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (iq5Var != null) {
            ((ActionBarLayout) iq5Var).R(new yi4(null, null));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.P2) {
            h0(true);
        } else if (i == ru7.T2) {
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
            ((FrameLayout) this.fragmentView).addView(undoView, b1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void f0(Context context, View view, int i) {
        rk4 rk4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size() && (rk4Var = (rk4) arrayList.get(i)) != null) {
                int i2 = rk4Var.a;
                if (i2 == 6) {
                    if (!getUserConfig().p()) {
                        showDialog(new os8((org.telegram.ui.ActionBar.e) this, 35, true));
                        return;
                    }
                    TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
                    tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().o4;
                    li7 messagesController = getMessagesController();
                    boolean z = tL_messages_toggleDialogFilterTags.enabled;
                    SharedPreferences.Editor edit = messagesController.a4.edit();
                    messagesController.o4 = z;
                    edit.putBoolean("folderTags", z).apply();
                    getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new xy3(this, tL_messages_toggleDialogFilterTags, (byte) 4));
                    ((ftb) view).setChecked(getMessagesController().o4);
                    tk4 tk4Var = this.b;
                    int i3 = this.s;
                    tk4Var.m(i3, this.w - i3);
                } else if (i2 == 2) {
                    qh7 qh7Var = rk4Var.d;
                    if (qh7Var != null && !qh7Var.d()) {
                        if (qh7Var.p) {
                            showDialog(new da6(3, this.currentAccount, null, context, this));
                        } else {
                            presentFragment(new yi4(qh7Var, null));
                        }
                    }
                } else if (i2 == 4) {
                    d0(getParentLayout());
                }
            }
        }
    }

    public final void g0(nk4 nk4Var) {
        if (!this.e) {
            if (nk4Var != null) {
                nk4Var.run();
                return;
            }
            return;
        }
        this.e = false;
        getNotificationCenter().k(ru7.P2, new Object[0]);
        getMessagesStorage().A1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        for (int i = 0; i < size; i = ah4.g(((qh7) T0.get(i)).a, i, 1, tL_messages_updateDialogFiltersOrder.order)) {
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new sf(nk4Var, (byte) 28));
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.a, 16, new Class[]{yk5.class, vk4.class, uk4.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        arrayList.add(new jxb(this.a, 196608, new Class[]{pk4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (ixb) null, jwb.Ki));
        return arrayList;
    }

    public final void h0(boolean z) {
        CharSequence M0;
        this.showTagsRow = -1;
        bv bvVar = this.a;
        if (bvVar != null) {
            ArrayList arrayList = bvVar.L2;
            if (arrayList == null) {
                bvVar.L2 = new ArrayList();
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
            String M02 = jh6.M0(2131750675, null);
            ?? maVar = new ma(0, false);
            maVar.c = M02;
            arrayList3.add(maVar);
            for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                ?? maVar2 = new ma(5, false);
                maVar2.e = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i2);
                arrayList3.add(maVar2);
            }
            bv bvVar2 = this.a;
            if (bvVar2 != null) {
                bvVar2.L2.add(Long.valueOf(am.x2(size, arrayList3.size() - 1)));
            }
            ?? maVar3 = new ma(3, false);
            maVar3.c = null;
            arrayList3.add(maVar3);
        }
        if (!T0.isEmpty()) {
            this.s = arrayList3.size();
            String M03 = jh6.M0(2131750650, null);
            ?? maVar4 = new ma(0, false);
            maVar4.c = M03;
            arrayList3.add(maVar4);
            this.r = arrayList3.size();
            for (int i3 = 0; i3 < T0.size(); i3++) {
                ?? maVar5 = new ma(2, false);
                maVar5.d = (qh7) T0.get(i3);
                arrayList3.add(maVar5);
                if (li7.s1(this.currentAccount).o4 && ((qh7) T0.get(i3)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            bv bvVar3 = this.a;
            if (bvVar3 != null) {
                ArrayList arrayList5 = bvVar3.L2;
                int i4 = this.s;
                int i5 = size2 - 1;
                if (T0.size() >= getMessagesController().n4.k1.f()) {
                    i = 0;
                }
                arrayList5.add(Long.valueOf(am.x2(i4, i5 + i)));
            }
        } else {
            this.w = -1;
            this.s = -1;
        }
        if (T0.size() < getMessagesController().n4.k1.f()) {
            String M04 = jh6.M0(2131751675, null);
            ?? maVar6 = new ma(4, false);
            maVar6.c = M04;
            arrayList3.add(maVar6);
        }
        ?? maVar7 = new ma(3, false);
        maVar7.c = null;
        arrayList3.add(maVar7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M05 = jh6.M0(2131750579, null);
        ?? maVar8 = new ma(6, false);
        maVar8.c = M05;
        arrayList3.add(maVar8);
        if (!getUserConfig().p()) {
            M0 = am.Q2(jh6.M0(2131750577, null), jwb.L6, 2, new nk4(this, (byte) 0), null);
        } else {
            M0 = jh6.M0(2131750578, null);
        }
        ?? maVar9 = new ma(3, false);
        maVar9.c = M0;
        arrayList3.add(maVar9);
        tk4 tk4Var = this.b;
        if (tk4Var != null) {
            if (z) {
                tk4Var.E(arrayList2, arrayList3);
            } else {
                tk4Var.f();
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
        getNotificationCenter().b(this, ru7.P2);
        getNotificationCenter().b(this, ru7.T2);
        if (getMessagesController().O0.isEmpty()) {
            getMessagesController().l3();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ru7.P2);
        getNotificationCenter().n(this, ru7.T2);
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
        tk4 tk4Var = this.b;
        if (tk4Var != null) {
            tk4Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
