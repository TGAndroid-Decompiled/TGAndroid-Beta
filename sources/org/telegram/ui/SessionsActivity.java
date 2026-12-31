package org.telegram.ui;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements ss7 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public boolean Z;
    public st a;
    public boolean a0;
    public u98 b;
    public vs8 b0;
    public j44 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public ykb h;
    public boolean n;
    public rs1 r;
    public int s;
    private int terminateAllSessionsRow;
    private int ttlRow;
    public final boolean w;
    public int x;
    public int y;

    public SessionsActivity(int i) {
        super(null);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.Y = 0;
        this.w = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.qj));
        hashSet.add(Integer.valueOf(ave.j7));
        hashSet.add(Integer.valueOf(ave.oj));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.F6));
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
        setHasOwnBackground(true);
        new zm4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        poa poaVar = this.simpleActionBar;
        boolean z = this.w;
        if (!z) {
            poaVar.setTitle(rf6.M0(2131751378, null));
        } else {
            poaVar.setTitle(rf6.M0(2131742220, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 19));
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.a = new st(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.c = j44Var;
        j44Var.b();
        u98 u98Var = new u98((byte) 6, context, this);
        this.b = u98Var;
        u98Var.z1();
        this.b.setLayoutManager(new nt((byte) 16, 1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        u98 u98Var2 = this.b;
        u98Var2.a2 = true;
        u98Var2.b2 = false;
        frameLayout.addView(u98Var2, g2i.c(-1.0f, -1));
        frameLayout.addView(this.c, g2i.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        this.b.setItemAnimator(ad3Var);
        this.b.setOnItemClickListener(new t39(this, (byte) 9));
        if (!z) {
            rs1 rs1Var = new rs1((byte) 4, context, this);
            this.r = rs1Var;
            frameLayout.addView(rs1Var, g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        y0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.w0) {
            w0(true);
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 16, new Class[]{pte.class, xi5.class, yca.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b6));
        int i = ave.j7;
        arrayList.add(new dwe(this.b, 262148, new Class[]{pte.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.b, 262148, new Class[]{pte.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.k6));
        arrayList.add(new dwe(this.b, 262144, new Class[]{yca.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (cwe) null, ave.C6));
        arrayList.add(new dwe(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (cwe) null, i));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        rs1 rs1Var = this.r;
        if (rs1Var != null) {
            rs1Var.d(true, 0);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        y0();
        w0(false);
        if (!this.w) {
            e51.a(this.currentAccount).c(new eea(this, (byte) 0));
        }
        ws7.f(this.currentAccount).b(this, ws7.w0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.w0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        rs1 rs1Var = this.r;
        if (rs1Var != null) {
            rs1Var.setTranslationY(-i4);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        rs1 rs1Var = this.r;
        if (rs1Var != null) {
            rs1Var.d(true, 0);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                nb1.q0(getParentActivity(), 2, new c27(this));
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.X = pm.X2(rf6.M0(2131746034, null));
            alertDialog$Builder.j(rf6.M0(2131746832, null), new jea(this, (byte) 0));
            alertDialog$Builder.g(rf6.M0(2131751695, null), null);
            int i2 = ave.F5;
            alertDialog$Builder.l(2131624137, 72, ave.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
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
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.a0 = true;
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof oea) {
                    ((oea) childAt).b.invalidate();
                }
            }
        }
    }

    public final int p0() {
        ArrayList arrayList = this.d;
        if (arrayList.size() == 0 && this.n) {
            return 0;
        }
        return arrayList.size() + (!this.w ? 1 : 0);
    }

    public final void q0() {
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new gea(this, (byte) 2));
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new gea(this, (byte) 3));
    }

    public final void r0(int i, boolean[] zArr) {
        ykb ykbVar;
        if (getParentActivity() != null) {
            bf bfVar = new bf(3, null, getParentActivity());
            bfVar.m0 = false;
            bfVar.show();
            int i2 = this.N;
            ArrayList arrayList = this.d;
            if (!this.w) {
                if (i >= i2 && i < this.O) {
                    ykbVar = (ykb) arrayList.get(i - i2);
                } else {
                    ykbVar = (ykb) this.e.get(i - this.J);
                }
                ?? tLMethod = new TLMethod();
                tLMethod.hash = ykbVar.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new z78(this, bfVar, ykbVar, (byte) 15));
                return;
            }
            ncd ncdVar = (ncd) arrayList.get(i - i2);
            ?? tLMethod2 = new TLMethod();
            tLMethod2.hash = ncdVar.hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new z78(this, bfVar, ncdVar, (byte) 16));
            if (zArr[0]) {
                gg7.w1(this.currentAccount).u(ncdVar.bot_id);
            }
        }
    }

    public final void s0(int r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.SessionsActivity.s0(int):void");
    }

    public final void t0() {
        e51.a(this.currentAccount).b();
    }

    public final void u0(Boolean bool) {
        ArrayList arrayList;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            ?? tLMethod = new TLMethod();
            tLMethod.bot = gg7.w1(this.currentAccount).s1(((hub) this.f.get(0)).bot_id);
            tLMethod.deleted = true;
            tLMethod.recipients = new xzb();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new gea(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new gea(this, (byte) 1));
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(TLObject tLObject, jxb jxbVar, boolean z) {
        this.n = false;
        if (jxbVar == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            pfd pfdVar = (pfd) tLObject;
            gg7.w1(this.currentAccount).o4(pfdVar.users, false);
            arrayList.addAll(pfdVar.authorizations);
            y0();
        }
        st stVar = this.a;
        if (stVar != null) {
            stVar.f();
        }
        vs8 vs8Var = this.b0;
        if (vs8Var != null) {
            vs8Var.a();
        }
        int i = this.Y;
        if (i > 0) {
            int i2 = i - 1;
            this.Y = i2;
            if (i2 > 0) {
                pm.i3(new hea(this, z, (byte) 1), 2500L);
            }
        }
    }

    public final void w0(final boolean z) {
        if (this.n) {
            return;
        }
        if (!z) {
            this.n = true;
        }
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ewd((byte) 2), new RequestDelegate(this) {
                public final SessionsActivity b;

                {
                    this.b = this;
                }

                @Override
                public final void run(final TLObject tLObject, final jxb jxbVar) {
                    switch (r3) {
                        case 0:
                            final SessionsActivity sessionsActivity = this.b;
                            final boolean z2 = z;
                            pm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r5;
                                    boolean z3 = z2;
                                    TLObject tLObject2 = tLObject;
                                    jxb jxbVar2 = jxbVar;
                                    SessionsActivity sessionsActivity2 = sessionsActivity;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = sessionsActivity2.e;
                                            ArrayList arrayList2 = sessionsActivity2.d;
                                            sessionsActivity2.n = false;
                                            if (jxbVar2 == null) {
                                                arrayList2.clear();
                                                arrayList.clear();
                                                udd uddVar = (udd) tLObject2;
                                                int size = uddVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    ykb ykbVar = uddVar.authorizations.get(i);
                                                    if ((ykbVar.flags & 1) != 0) {
                                                        sessionsActivity2.h = ykbVar;
                                                    } else if (ykbVar.password_pending) {
                                                        arrayList.add(ykbVar);
                                                    } else {
                                                        arrayList2.add(ykbVar);
                                                    }
                                                }
                                                sessionsActivity2.s = uddVar.authorization_ttl_days;
                                                sessionsActivity2.y0();
                                                vs8 vs8Var = sessionsActivity2.b0;
                                                if (vs8Var != null) {
                                                    vs8Var.a();
                                                }
                                            }
                                            st stVar = sessionsActivity2.a;
                                            if (stVar != null) {
                                                stVar.f();
                                            }
                                            vs8 vs8Var2 = sessionsActivity2.b0;
                                            if (vs8Var2 != null) {
                                                vs8Var2.a();
                                            }
                                            int i2 = sessionsActivity2.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.Y = i3;
                                                if (i3 > 0) {
                                                    pm.i3(new hea(sessionsActivity2, z3, (byte) 0), 2500L);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            sessionsActivity2.v0(tLObject2, jxbVar2, z3);
                                            return;
                                    }
                                }
                            });
                            return;
                        default:
                            final SessionsActivity sessionsActivity2 = this.b;
                            final boolean z3 = z;
                            pm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r5;
                                    boolean z32 = z3;
                                    TLObject tLObject2 = tLObject;
                                    jxb jxbVar2 = jxbVar;
                                    SessionsActivity sessionsActivity22 = sessionsActivity2;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = sessionsActivity22.e;
                                            ArrayList arrayList2 = sessionsActivity22.d;
                                            sessionsActivity22.n = false;
                                            if (jxbVar2 == null) {
                                                arrayList2.clear();
                                                arrayList.clear();
                                                udd uddVar = (udd) tLObject2;
                                                int size = uddVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    ykb ykbVar = uddVar.authorizations.get(i);
                                                    if ((ykbVar.flags & 1) != 0) {
                                                        sessionsActivity22.h = ykbVar;
                                                    } else if (ykbVar.password_pending) {
                                                        arrayList.add(ykbVar);
                                                    } else {
                                                        arrayList2.add(ykbVar);
                                                    }
                                                }
                                                sessionsActivity22.s = uddVar.authorization_ttl_days;
                                                sessionsActivity22.y0();
                                                vs8 vs8Var = sessionsActivity22.b0;
                                                if (vs8Var != null) {
                                                    vs8Var.a();
                                                }
                                            }
                                            st stVar = sessionsActivity22.a;
                                            if (stVar != null) {
                                                stVar.f();
                                            }
                                            vs8 vs8Var2 = sessionsActivity22.b0;
                                            if (vs8Var2 != null) {
                                                vs8Var2.a();
                                            }
                                            int i2 = sessionsActivity22.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.Y = i3;
                                                if (i3 > 0) {
                                                    pm.i3(new hea(sessionsActivity22, z32, (byte) 0), 2500L);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            sessionsActivity22.v0(tLObject2, jxbVar2, z32);
                                            return;
                                    }
                                }
                            });
                            return;
                    }
                }
            }), this.classGuid);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ewd((byte) 11), new RequestDelegate(this) {
            public final SessionsActivity b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, final jxb jxbVar) {
                switch (r3) {
                    case 0:
                        final SessionsActivity sessionsActivity = this.b;
                        final boolean z2 = z;
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r5;
                                boolean z32 = z2;
                                TLObject tLObject2 = tLObject;
                                jxb jxbVar2 = jxbVar;
                                SessionsActivity sessionsActivity22 = sessionsActivity;
                                switch (b) {
                                    case 0:
                                        ArrayList arrayList = sessionsActivity22.e;
                                        ArrayList arrayList2 = sessionsActivity22.d;
                                        sessionsActivity22.n = false;
                                        if (jxbVar2 == null) {
                                            arrayList2.clear();
                                            arrayList.clear();
                                            udd uddVar = (udd) tLObject2;
                                            int size = uddVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                ykb ykbVar = uddVar.authorizations.get(i);
                                                if ((ykbVar.flags & 1) != 0) {
                                                    sessionsActivity22.h = ykbVar;
                                                } else if (ykbVar.password_pending) {
                                                    arrayList.add(ykbVar);
                                                } else {
                                                    arrayList2.add(ykbVar);
                                                }
                                            }
                                            sessionsActivity22.s = uddVar.authorization_ttl_days;
                                            sessionsActivity22.y0();
                                            vs8 vs8Var = sessionsActivity22.b0;
                                            if (vs8Var != null) {
                                                vs8Var.a();
                                            }
                                        }
                                        st stVar = sessionsActivity22.a;
                                        if (stVar != null) {
                                            stVar.f();
                                        }
                                        vs8 vs8Var2 = sessionsActivity22.b0;
                                        if (vs8Var2 != null) {
                                            vs8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                pm.i3(new hea(sessionsActivity22, z32, (byte) 0), 2500L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        sessionsActivity22.v0(tLObject2, jxbVar2, z32);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        final SessionsActivity sessionsActivity2 = this.b;
                        final boolean z3 = z;
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r5;
                                boolean z32 = z3;
                                TLObject tLObject2 = tLObject;
                                jxb jxbVar2 = jxbVar;
                                SessionsActivity sessionsActivity22 = sessionsActivity2;
                                switch (b) {
                                    case 0:
                                        ArrayList arrayList = sessionsActivity22.e;
                                        ArrayList arrayList2 = sessionsActivity22.d;
                                        sessionsActivity22.n = false;
                                        if (jxbVar2 == null) {
                                            arrayList2.clear();
                                            arrayList.clear();
                                            udd uddVar = (udd) tLObject2;
                                            int size = uddVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                ykb ykbVar = uddVar.authorizations.get(i);
                                                if ((ykbVar.flags & 1) != 0) {
                                                    sessionsActivity22.h = ykbVar;
                                                } else if (ykbVar.password_pending) {
                                                    arrayList.add(ykbVar);
                                                } else {
                                                    arrayList2.add(ykbVar);
                                                }
                                            }
                                            sessionsActivity22.s = uddVar.authorization_ttl_days;
                                            sessionsActivity22.y0();
                                            vs8 vs8Var = sessionsActivity22.b0;
                                            if (vs8Var != null) {
                                                vs8Var.a();
                                            }
                                        }
                                        st stVar = sessionsActivity22.a;
                                        if (stVar != null) {
                                            stVar.f();
                                        }
                                        vs8 vs8Var2 = sessionsActivity22.b0;
                                        if (vs8Var2 != null) {
                                            vs8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                pm.i3(new hea(sessionsActivity22, z32, (byte) 0), 2500L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        sessionsActivity22.v0(tLObject2, jxbVar2, z32);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        }), this.classGuid);
    }

    public final void x0() {
        this.Z = true;
    }

    public final void y0() {
        this.V = 0;
        this.x = -1;
        this.y = -1;
        this.terminateAllSessionsRow = -1;
        this.H = -1;
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.W = -1;
        this.ttlRow = -1;
        this.X = -1;
        if (!this.w && getMessagesController().r4.b1.f) {
            int i = this.V;
            this.T = i;
            this.V = i + 2;
            this.U = i + 1;
        }
        if (this.n) {
            if (!this.w) {
                int i2 = this.V;
                this.x = i2;
                this.V = i2 + 2;
                this.y = i2 + 1;
                return;
            }
            return;
        }
        if (this.h != null) {
            int i3 = this.V;
            this.x = i3;
            this.V = i3 + 2;
            this.y = i3 + 1;
        }
        if (this.e.isEmpty() && this.d.isEmpty()) {
            this.terminateAllSessionsRow = -1;
            this.H = -1;
            if (!this.w && this.h == null) {
                this.S = -1;
            } else {
                int i4 = this.V;
                this.V = i4 + 1;
                this.S = i4;
            }
        } else {
            int i5 = this.V;
            this.terminateAllSessionsRow = i5;
            this.V = i5 + 2;
            this.H = i5 + 1;
            this.S = -1;
        }
        if (!this.e.isEmpty()) {
            int i6 = this.V;
            int i7 = i6 + 1;
            this.V = i7;
            this.I = i6;
            this.J = i7;
            int size = this.e.size() + i7;
            this.K = size;
            this.V = size + 1;
            this.L = size;
        }
        if (!this.d.isEmpty()) {
            int i8 = this.V;
            this.V = i8 + 1;
            this.M = i8;
            ArrayList arrayList = this.f;
            if (arrayList != null && !arrayList.isEmpty()) {
                int i9 = this.V;
                this.P = i9;
                int size2 = this.f.size() + i9;
                this.V = size2;
                this.Q = size2;
            }
            int i10 = this.V;
            this.N = i10;
            this.O = this.d.size() + i10;
            int size3 = this.d.size() + this.V;
            this.V = size3 + 1;
            this.R = size3;
        } else {
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                int i11 = this.V;
                int i12 = i11 + 1;
                this.V = i12;
                this.M = i11;
                this.P = i12;
                int size4 = this.f.size() + i12;
                this.Q = size4;
                this.V = size4 + 1;
                this.R = size4;
            }
        }
        if (this.s > 0) {
            int i13 = this.V;
            this.W = i13;
            this.ttlRow = i13 + 1;
            this.V = i13 + 3;
            this.X = i13 + 2;
        }
    }
}
