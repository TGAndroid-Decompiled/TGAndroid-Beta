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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements ax7 {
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
    public n82 a;
    public boolean a0;
    public le8 b;
    public vx8 b0;
    public h64 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public isb h;
    public boolean n;
    public tka r;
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
        hashSet.add(Integer.valueOf(yle.qj));
        hashSet.add(Integer.valueOf(yle.j7));
        hashSet.add(Integer.valueOf(yle.oj));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        new lp4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        gva gvaVar = this.simpleActionBar;
        boolean z = this.w;
        if (!z) {
            gvaVar.setTitle(fj6.M0(2131751378, null));
        } else {
            gvaVar.setTitle(fj6.M0(2131742222, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 17));
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.a = new n82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        h64 h64Var = new h64(context, null);
        this.c = h64Var;
        h64Var.b();
        le8 le8Var = new le8((byte) 5, context, this);
        this.b = le8Var;
        le8Var.z1();
        this.b.setLayoutManager(new lt((byte) 16, 1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        le8 le8Var2 = this.b;
        le8Var2.a2 = true;
        le8Var2.b2 = false;
        frameLayout.addView(le8Var2, euh.c(-1.0f, -1));
        frameLayout.addView(this.c, euh.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63.h);
        re3Var.C = false;
        this.b.setItemAnimator(re3Var);
        this.b.setOnItemClickListener(new c99(this, (byte) 9));
        if (!z) {
            tka tkaVar = new tka(this, context);
            this.r = tkaVar;
            frameLayout.addView(tkaVar, euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        z0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.w0) {
            x0(true);
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.b, 16, new Class[]{nke.class, bm5.class, gja.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b6));
        int i = yle.j7;
        arrayList.add(new cne(this.b, 262148, new Class[]{nke.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.b, 262148, new Class[]{nke.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.k6));
        arrayList.add(new cne(this.b, 262144, new Class[]{gja.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (bne) null, yle.C6));
        arrayList.add(new cne(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (bne) null, i));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        tka tkaVar = this.r;
        if (tkaVar != null) {
            tkaVar.d(0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        x0(false);
        if (!this.w) {
            q51.a(this.currentAccount).c(new mka(this, (byte) 0));
        }
        ex7.f(this.currentAccount).b(this, ex7.w0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.w0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        tka tkaVar = this.r;
        if (tkaVar != null) {
            tkaVar.setTranslationY(-i4);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        tka tkaVar = this.r;
        if (tkaVar != null) {
            tkaVar.d(0, true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                cc1.r0(getParentActivity(), 2, new xka(this));
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.X = nm.X2(fj6.M0(2131746034, null));
            alertDialog$Builder.j(fj6.M0(2131746832, null), new rka(this, (byte) 0));
            alertDialog$Builder.g(fj6.M0(2131751695, null), null);
            int i2 = yle.F5;
            alertDialog$Builder.l(2131624137, 72, yle.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.f();
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.a0 = true;
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof zka) {
                    ((zka) childAt).b.invalidate();
                }
            }
        }
    }

    public final int q0() {
        ArrayList arrayList = this.d;
        if (arrayList.size() == 0 && this.n) {
            return 0;
        }
        return arrayList.size() + (!this.w ? 1 : 0);
    }

    public final void r0() {
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new oka(this, (byte) 2));
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new oka(this, (byte) 3));
    }

    public final void s0(int i, boolean[] zArr) {
        isb isbVar;
        if (getParentActivity() != null) {
            ze zeVar = new ze(3, null, getParentActivity());
            zeVar.m0 = false;
            zeVar.show();
            int i2 = this.N;
            ArrayList arrayList = this.d;
            if (!this.w) {
                if (i >= i2 && i < this.O) {
                    isbVar = (isb) arrayList.get(i - i2);
                } else {
                    isbVar = (isb) this.e.get(i - this.J);
                }
                ?? tLMethod = new TLMethod();
                tLMethod.hash = isbVar.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new pc8(this, zeVar, isbVar, (byte) 15));
                return;
            }
            y4d y4dVar = (y4d) arrayList.get(i - i2);
            ?? tLMethod2 = new TLMethod();
            tLMethod2.hash = y4dVar.hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new pc8(this, zeVar, y4dVar, (byte) 16));
            if (zArr[0]) {
                mk7.w1(this.currentAccount).u(y4dVar.bot_id);
            }
        }
    }

    public final void t0(int r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.SessionsActivity.t0(int):void");
    }

    public final void u0() {
        q51.a(this.currentAccount).b();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(Boolean bool) {
        ArrayList arrayList;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            ?? tLMethod = new TLMethod();
            tLMethod.bot = mk7.w1(this.currentAccount).s1(((xzb) this.f.get(0)).bot_id);
            tLMethod.deleted = true;
            tLMethod.recipients = new t4c();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new oka(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new oka(this, (byte) 1));
    }

    public final void w0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            n7d n7dVar = (n7d) tLObject;
            mk7.w1(this.currentAccount).o4(n7dVar.users, false);
            arrayList.addAll(n7dVar.authorizations);
            z0();
        }
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.f();
        }
        vx8 vx8Var = this.b0;
        if (vx8Var != null) {
            vx8Var.a();
        }
        int i = this.Y;
        if (i > 0) {
            int i2 = i - 1;
            this.Y = i2;
            if (i2 > 0) {
                nm.i3(new pka(this, z, (byte) 0), 2500L);
            }
        }
    }

    public final void x0(final boolean z) {
        if (this.n) {
            return;
        }
        if (!z) {
            this.n = true;
        }
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new cnd((byte) 2), new RequestDelegate(this) {
                public final SessionsActivity b;

                {
                    this.b = this;
                }

                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (r3) {
                        case 0:
                            final SessionsActivity sessionsActivity = this.b;
                            final boolean z2 = z;
                            nm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r5;
                                    boolean z3 = z2;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    SessionsActivity sessionsActivity2 = sessionsActivity;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = sessionsActivity2.e;
                                            ArrayList arrayList2 = sessionsActivity2.d;
                                            sessionsActivity2.n = false;
                                            if (tL_error2 == null) {
                                                arrayList2.clear();
                                                arrayList.clear();
                                                s5d s5dVar = (s5d) tLObject2;
                                                int size = s5dVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    isb isbVar = s5dVar.authorizations.get(i);
                                                    if ((isbVar.flags & 1) != 0) {
                                                        sessionsActivity2.h = isbVar;
                                                    } else if (isbVar.password_pending) {
                                                        arrayList.add(isbVar);
                                                    } else {
                                                        arrayList2.add(isbVar);
                                                    }
                                                }
                                                sessionsActivity2.s = s5dVar.authorization_ttl_days;
                                                sessionsActivity2.z0();
                                                vx8 vx8Var = sessionsActivity2.b0;
                                                if (vx8Var != null) {
                                                    vx8Var.a();
                                                }
                                            }
                                            n82 n82Var = sessionsActivity2.a;
                                            if (n82Var != null) {
                                                n82Var.f();
                                            }
                                            vx8 vx8Var2 = sessionsActivity2.b0;
                                            if (vx8Var2 != null) {
                                                vx8Var2.a();
                                            }
                                            int i2 = sessionsActivity2.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.Y = i3;
                                                if (i3 > 0) {
                                                    nm.i3(new pka(sessionsActivity2, z3, (byte) 1), 2500L);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            sessionsActivity2.w0(tLObject2, tL_error2, z3);
                                            return;
                                    }
                                }
                            });
                            return;
                        default:
                            final SessionsActivity sessionsActivity2 = this.b;
                            final boolean z3 = z;
                            nm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r5;
                                    boolean z32 = z3;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    SessionsActivity sessionsActivity22 = sessionsActivity2;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = sessionsActivity22.e;
                                            ArrayList arrayList2 = sessionsActivity22.d;
                                            sessionsActivity22.n = false;
                                            if (tL_error2 == null) {
                                                arrayList2.clear();
                                                arrayList.clear();
                                                s5d s5dVar = (s5d) tLObject2;
                                                int size = s5dVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    isb isbVar = s5dVar.authorizations.get(i);
                                                    if ((isbVar.flags & 1) != 0) {
                                                        sessionsActivity22.h = isbVar;
                                                    } else if (isbVar.password_pending) {
                                                        arrayList.add(isbVar);
                                                    } else {
                                                        arrayList2.add(isbVar);
                                                    }
                                                }
                                                sessionsActivity22.s = s5dVar.authorization_ttl_days;
                                                sessionsActivity22.z0();
                                                vx8 vx8Var = sessionsActivity22.b0;
                                                if (vx8Var != null) {
                                                    vx8Var.a();
                                                }
                                            }
                                            n82 n82Var = sessionsActivity22.a;
                                            if (n82Var != null) {
                                                n82Var.f();
                                            }
                                            vx8 vx8Var2 = sessionsActivity22.b0;
                                            if (vx8Var2 != null) {
                                                vx8Var2.a();
                                            }
                                            int i2 = sessionsActivity22.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.Y = i3;
                                                if (i3 > 0) {
                                                    nm.i3(new pka(sessionsActivity22, z32, (byte) 1), 2500L);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            sessionsActivity22.w0(tLObject2, tL_error2, z32);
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
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new cnd((byte) 11), new RequestDelegate(this) {
            public final SessionsActivity b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                switch (r3) {
                    case 0:
                        final SessionsActivity sessionsActivity = this.b;
                        final boolean z2 = z;
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r5;
                                boolean z32 = z2;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                SessionsActivity sessionsActivity22 = sessionsActivity;
                                switch (b) {
                                    case 0:
                                        ArrayList arrayList = sessionsActivity22.e;
                                        ArrayList arrayList2 = sessionsActivity22.d;
                                        sessionsActivity22.n = false;
                                        if (tL_error2 == null) {
                                            arrayList2.clear();
                                            arrayList.clear();
                                            s5d s5dVar = (s5d) tLObject2;
                                            int size = s5dVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                isb isbVar = s5dVar.authorizations.get(i);
                                                if ((isbVar.flags & 1) != 0) {
                                                    sessionsActivity22.h = isbVar;
                                                } else if (isbVar.password_pending) {
                                                    arrayList.add(isbVar);
                                                } else {
                                                    arrayList2.add(isbVar);
                                                }
                                            }
                                            sessionsActivity22.s = s5dVar.authorization_ttl_days;
                                            sessionsActivity22.z0();
                                            vx8 vx8Var = sessionsActivity22.b0;
                                            if (vx8Var != null) {
                                                vx8Var.a();
                                            }
                                        }
                                        n82 n82Var = sessionsActivity22.a;
                                        if (n82Var != null) {
                                            n82Var.f();
                                        }
                                        vx8 vx8Var2 = sessionsActivity22.b0;
                                        if (vx8Var2 != null) {
                                            vx8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                nm.i3(new pka(sessionsActivity22, z32, (byte) 1), 2500L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        sessionsActivity22.w0(tLObject2, tL_error2, z32);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        final SessionsActivity sessionsActivity2 = this.b;
                        final boolean z3 = z;
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r5;
                                boolean z32 = z3;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                SessionsActivity sessionsActivity22 = sessionsActivity2;
                                switch (b) {
                                    case 0:
                                        ArrayList arrayList = sessionsActivity22.e;
                                        ArrayList arrayList2 = sessionsActivity22.d;
                                        sessionsActivity22.n = false;
                                        if (tL_error2 == null) {
                                            arrayList2.clear();
                                            arrayList.clear();
                                            s5d s5dVar = (s5d) tLObject2;
                                            int size = s5dVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                isb isbVar = s5dVar.authorizations.get(i);
                                                if ((isbVar.flags & 1) != 0) {
                                                    sessionsActivity22.h = isbVar;
                                                } else if (isbVar.password_pending) {
                                                    arrayList.add(isbVar);
                                                } else {
                                                    arrayList2.add(isbVar);
                                                }
                                            }
                                            sessionsActivity22.s = s5dVar.authorization_ttl_days;
                                            sessionsActivity22.z0();
                                            vx8 vx8Var = sessionsActivity22.b0;
                                            if (vx8Var != null) {
                                                vx8Var.a();
                                            }
                                        }
                                        n82 n82Var = sessionsActivity22.a;
                                        if (n82Var != null) {
                                            n82Var.f();
                                        }
                                        vx8 vx8Var2 = sessionsActivity22.b0;
                                        if (vx8Var2 != null) {
                                            vx8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                nm.i3(new pka(sessionsActivity22, z32, (byte) 1), 2500L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        sessionsActivity22.w0(tLObject2, tL_error2, z32);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        }), this.classGuid);
    }

    public final void y0() {
        this.Z = true;
    }

    public final void z0() {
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
