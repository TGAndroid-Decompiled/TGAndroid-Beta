package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class wa2 extends e implements ss7 {
    public ea2 H;
    public long I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public int V;
    public int W;
    public st a;
    public rb9 b;
    public woa c;
    public j44 d;
    public q32 e;
    public iqb f;
    public lqb h;
    public iqb n;
    public bf r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.p6));
        hashSet.add(Integer.valueOf(ave.o6));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.a9));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.R = false;
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131751312, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 26));
        woa a = this.simpleActionBar.E().a(0, 2131232517);
        a.O();
        a.H0 = new n30(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        this.e = new q32(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.d = j44Var;
        j44Var.b();
        this.d.setText(rf6.M0(2131747703, null));
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new l86(1, false));
        rb9 rb9Var2 = this.b;
        st stVar = new st((byte) 2, context, this);
        this.a = stVar;
        rb9Var2.setAdapter(stVar);
        rb9 rb9Var3 = this.b;
        if (!rf6.a0) {
            i = 2;
        }
        rb9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        frameLayout.addView(this.d, g2i.c(-1.0f, -1));
        this.b.setOnItemClickListener(new t(this, (byte) 11));
        n0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ea2 ea2Var;
        iqb O0;
        iqb iqbVar = null;
        if (i == ws7.V) {
            lqb lqbVar = (lqb) objArr[0];
            long j = lqbVar.id;
            if (j == this.I) {
                this.h = lqbVar;
                l0();
                n0();
                return;
            }
            iqb iqbVar2 = this.n;
            if (iqbVar2 != null && iqbVar2.id == j) {
                try {
                    this.r.dismiss();
                } catch (Throwable unused) {
                }
                this.r = null;
                m0(false, this.n);
                this.n = null;
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = gg7.A5;
            if ((intValue & 8192) != 0 && this.f != null) {
                iqb O02 = getMessagesController().O0(Long.valueOf(this.f.id));
                if (O02 != null) {
                    this.f = O02;
                }
                if (this.w.size() > 0 && (O0 = getMessagesController().O0(Long.valueOf(((iqb) this.w.get(0)).id))) != null) {
                    this.w.set(0, O0);
                }
                if (this.s) {
                    if (this.w.size() > 0) {
                        iqbVar = (iqb) this.w.get(0);
                    }
                } else {
                    iqbVar = this.f;
                }
                if (iqbVar != null && (ea2Var = this.H) != null) {
                    if (!this.T) {
                        ea2Var.setJoinRequest(iqbVar.join_request);
                    }
                    if (!this.S) {
                        this.H.setJoinToSend(iqbVar.join_to_send);
                    }
                }
            }
        } else if (i == ws7.A1) {
            if ((-this.I) == ((Long) objArr[0]).longValue()) {
                fo5 fo5Var = this.parentLayout;
                if (fo5Var != null && fo5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    public final void e0(bf[] bfVarArr) {
        try {
            bfVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        bfVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        ws7 f = ws7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(ws7.V, this.h, 0, bool, bool);
        pm.i3(new qa2(this, (byte) 1), 1000L);
        if (!this.s) {
            finishFragment();
        }
    }

    public final void f0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ra2 ra2Var = new ra2(this, (byte) 0);
        arrayList.add(new dwe(this.b, 0, new Class[]{nn6.class}, new String[]{"statusColor"}, (Drawable[]) null, ra2Var, ave.s6));
        arrayList.add(new dwe(this.b, 0, new Class[]{nn6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ra2Var, ave.h6));
        return arrayList;
    }

    public final void i0(bf[] bfVarArr, iqb iqbVar, qg5 qg5Var) {
        bf bfVar = bfVarArr[0];
        if (bfVar != null) {
            try {
                bfVar.dismiss();
            } catch (Throwable unused) {
            }
            bfVarArr[0] = null;
        }
        this.h.linked_chat_id = iqbVar.id;
        ws7 f = ws7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(ws7.V, this.h, 0, bool, bool);
        pm.i3(new qa2(this, (byte) 0), 1000L);
        if (qg5Var != null) {
            removeSelfFromStack();
            qg5Var.finishFragment();
            return;
        }
        finishFragment();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void k0(iqb iqbVar, qg5 qg5Var) {
        if (iqbVar == null) {
            return;
        }
        if (!gd2.T(iqbVar)) {
            getMessagesController().R(getParentActivity(), iqbVar.id, this, new y72(this, qg5Var, (byte) 3), null);
            return;
        }
        bf bfVar = null;
        if (qg5Var == null) {
            bfVar = new bf(3, null, getParentActivity());
        }
        bf[] bfVarArr = {bfVar};
        ?? tLMethod = new TLMethod();
        tLMethod.broadcast = gg7.k1(this.f);
        tLMethod.group = gg7.k1(iqbVar);
        pm.i3(new oa2(this, bfVarArr, getConnectionsManager().sendRequest(tLMethod, new gv0(this, bfVarArr, iqbVar, qg5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void l0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            iqb O0 = getMessagesController().O0(Long.valueOf(this.h.linked_chat_id));
            if (O0 != null) {
                this.w.add(O0);
            }
            woa woaVar = this.c;
            if (woaVar != null) {
                woaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new ewd((byte) 18), new hg(this, (byte) 13));
        }
    }

    public final void m0(boolean z, iqb iqbVar) {
        int i;
        String a0;
        int i2;
        int i3;
        int i4;
        int i5;
        lqb P0 = getMessagesController().P0(iqbVar.id);
        int i6 = 3;
        if (P0 == null) {
            if (z) {
                getMessagesController().h3(0, iqbVar.id, true);
                this.n = iqbVar;
                this.r = new bf(3, null, getParentActivity());
                pm.i3(new qa2(this, (byte) 2), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        bwe.X(textView, ave.d5, null);
        textView.setTextSize(1, 16.0f);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (!gd2.t0(iqbVar)) {
            a0 = rf6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751299, iqbVar.title, this.f.title);
        } else {
            boolean t0 = gd2.t0(this.f);
            String str = iqbVar.title;
            iqb iqbVar2 = this.f;
            if (!t0) {
                a0 = rf6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751301, str, iqbVar2.title);
            } else {
                a0 = rf6.a0("DiscussionLinkGroupPublicAlert", null, 2131751300, str, iqbVar2.title);
            }
        }
        if (P0.hidden_prehistory) {
            StringBuilder l = c50.l(a0, "\n\n");
            l.append(rf6.M0(2131751302, null));
            a0 = l.toString();
        }
        textView.setText(pm.X2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.s(pm.M(12.0f));
        wf0 wf0Var = new wf0(getParentActivity());
        wf0Var.setRoundRadius(pm.M(20.0f));
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(wf0Var, g2i.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        of4.x(textView2, ave.y8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        if (rf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(iqbVar.title);
        boolean z2 = rf6.a0;
        if (z2) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i7 = i4 | 48;
        int i8 = 76;
        if (z2) {
            i5 = 21;
        } else {
            i5 = 76;
        }
        float f = i5;
        if (!z2) {
            i8 = 21;
        }
        frameLayout.addView(textView2, g2i.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
        if (rf6.a0) {
            i6 = 5;
        }
        frameLayout.addView(textView, g2i.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        nd0Var.o(iqbVar);
        wf0Var.g(iqbVar, nd0Var);
        alertDialog$Builder.j(rf6.M0(2131751303, null), new cg(this, P0, iqbVar, (byte) 28));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        showDialog(alertDialog$Builder.a);
    }

    public final void n0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa2.n0():void");
    }

    public final void o0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.b != null) {
                int v0 = ave.v0(null, ave.s6, false);
                int v02 = ave.v0(null, ave.h6, false);
                if (!this.U || v0 != this.V || v02 != this.W) {
                    this.U = true;
                    this.V = v0;
                    this.W = v02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.b.getChildCount();
                        } else {
                            rb9 rb9Var = this.b;
                            if (i == 1) {
                                attachedScrapChildCount = rb9Var.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = rb9Var.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = rb9Var.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                R = this.b.getChildAt(i2);
                            } else {
                                rb9 rb9Var2 = this.b;
                                if (i == 1) {
                                    R = rb9Var2.Z(i2);
                                } else if (i == 2) {
                                    R = rb9Var2.S(i2);
                                } else {
                                    R = rb9Var2.R(i2);
                                }
                            }
                            if (R instanceof nn6) {
                                nn6 nn6Var = (nn6) R;
                                nn6Var.S = true;
                                nn6Var.L = v0;
                                nn6Var.M = v02;
                                if (i != 0) {
                                    ((nn6) R).d(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, ws7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ws7.A1);
        l0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ws7.A1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        st stVar = this.a;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            o0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
