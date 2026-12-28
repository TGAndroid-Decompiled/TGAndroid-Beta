package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class xq6 extends e implements uv7 {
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
    public int Z;
    public m82 a;
    public boolean a0;
    public kf9 b;
    public int b0;
    public tub c;
    public Drawable c0;
    public vub d;
    public Drawable d0;
    public xzb e;
    public Drawable e0;
    public final long f;
    public boolean f0;
    public boolean g0;
    public final boolean h;
    public boolean h0;
    public boolean i0;
    public final int j0;
    public boolean k0;
    public pe9 l0;
    public final ArrayList m0;
    public final long n;
    public final ArrayList n0;
    public final HashMap o0;
    public b06 p0;
    public final ArrayList q0;
    public int r;
    public long r0;
    public int s;
    public boolean s0;
    public final boolean t0;
    public final qu3 u0;
    public boolean v0;
    public int w;
    public final mk4 w0;
    public int x;
    public final cp x0;
    public int y;

    public xq6(long j, int i, long j2) {
        super(null);
        boolean z;
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new HashMap();
        this.q0 = new ArrayList();
        this.u0 = new qu3(this, (byte) 29);
        boolean z2 = false;
        this.v0 = false;
        this.w0 = new mk4(this);
        this.x0 = new cp((int[]) null);
        this.n = j;
        this.j0 = i;
        tub O0 = gj7.w1(this.currentAccount).O0(Long.valueOf(j));
        this.c = O0;
        if (pe2.T(O0) && !this.c.megagroup) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (j2 == 0) {
            j2 = b6f.h(getAccountInstance().a).n;
            this.f = j2;
        } else {
            this.f = j2;
        }
        qzc b2 = getMessagesController().b2(Long.valueOf(j2));
        if (j2 == b6f.h(getAccountInstance().a).n || (b2 != null && !b2.bot)) {
            z2 = true;
        }
        this.t0 = z2;
    }

    public static wie h0(xq6 xq6Var) {
        return xq6Var.resourceProvider;
    }

    public static wie i0(xq6 xq6Var) {
        return xq6Var.resourceProvider;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.Di));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.i6));
        hashSet.add(Integer.valueOf(aje.p6));
        hashSet.add(Integer.valueOf(aje.o6));
        hashSet.add(Integer.valueOf(aje.P8));
        hashSet.add(Integer.valueOf(aje.a9));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(ki6.M0(2131748782, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 7));
        sx5 sx5Var = new sx5((byte) 6, context, this);
        this.fragmentView = sx5Var;
        sx5Var.setTag(Integer.valueOf(aje.U6));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        this.b.setSectionsDrawBackground(true);
        lt ltVar = new lt((byte) 8, 1, false);
        this.b.setLayoutManager(ltVar);
        kf9 kf9Var2 = this.b;
        m82 m82Var = new m82(this, context, (byte) 11);
        this.a = m82Var;
        kf9Var2.setAdapter(m82Var);
        this.b.setOnScrollListener(new rk1(this, ltVar, (byte) 5));
        this.l0 = new pe9(this.b, false);
        qe3 qe3Var = new qe3();
        qe3Var.n(420L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.b.setItemAnimator(qe3Var);
        kf9 kf9Var3 = this.b;
        if (ki6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        kf9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, nqh.c(-1.0f, -1));
        this.b.setOnItemClickListener(new k0(this, context, (byte) 15));
        this.b.setOnItemLongClickListener(new pq6(this));
        this.c0 = context.getDrawable(2131232220);
        this.d0 = context.getDrawable(2131232221);
        this.e0 = context.getDrawable(2131231619);
        this.c0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        w0(true);
        this.r0 = getConnectionsManager().getCurrentTime() - (System.currentTimeMillis() / 1000);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.A1 && ((Long) objArr[0]).longValue() == (-this.n)) {
            jr5 jr5Var = this.parentLayout;
            if (jr5Var != null && jr5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        v20 v20Var = new v20(this, (byte) 10);
        arrayList.add(new eke(this.b, 0, new Class[]{kq6.class}, new String[]{"statusColor"}, (Drawable[]) null, v20Var, aje.s6));
        arrayList.add(new eke(this.b, 0, new Class[]{kq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, v20Var, aje.h6));
        arrayList.add(new eke(this.b, 32, new Class[]{a43.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.H6));
        arrayList.add(new eke(this.b, 0, new Class[]{a43.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.e7));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        kf9 kf9Var = this.b;
        if (kf9Var != null) {
            int childCount = kf9Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof fc6) {
                    ((fc6) childAt).h();
                }
            }
        }
        b06 b06Var = this.p0;
        if (b06Var != null) {
            b06Var.updateColors();
        }
    }

    public final void m0(xzb xzbVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.link = xzbVar.link;
        tLMethod.peer = getMessagesController().n1(-this.n);
        getConnectionsManager().sendRequest(tLMethod, new nq6(this, xzbVar, (byte) 2));
    }

    public final void n0(xzb xzbVar) {
        boolean z = false;
        if (xzbVar.expire_date > 0) {
            if (getConnectionsManager().getCurrentTime() >= xzbVar.expire_date) {
                z = true;
            }
            xzbVar.expired = z;
            return;
        }
        int i = xzbVar.usage_limit;
        if (i > 0) {
            if (xzbVar.usage >= i) {
                z = true;
            }
            xzbVar.expired = z;
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(org.telegram.tgnet.TLObject r8, org.telegram.tgnet.TLRPC.TL_error r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq6.o0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yv7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.A1);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        m82 m82Var = this.a;
        if (m82Var != null) {
            m82Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        b06 b06Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.k0 = true;
            if (z2 && (b06Var = this.p0) != null && b06Var.e2) {
                b06Var.show();
            }
        }
        this.x0.e();
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.x0.d();
    }

    public final void p0(defpackage.xzb r10, org.telegram.tgnet.TLRPC.TL_error r11, org.telegram.tgnet.TLObject r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq6.p0(xzb, org.telegram.tgnet.TLRPC$TL_error, org.telegram.tgnet.TLObject, boolean):void");
    }

    public final void q0(boolean z) {
        xzb xzbVar;
        boolean z2 = this.h0;
        long j = this.n;
        if (z2 && !this.i0) {
            this.a0 = true;
            ?? tLMethod = new TLMethod();
            tLMethod.peer = getMessagesController().n1(-j);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new lq6(this, (byte) 1)), getClassGuid());
        } else {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.peer = getMessagesController().n1(-j);
            long e = getUserConfig().e();
            long j2 = this.f;
            if (j2 == e) {
                tLMethod2.admin_id = getMessagesController().u1(getUserConfig().f());
            } else {
                tLMethod2.admin_id = getMessagesController().s1(j2);
            }
            boolean z3 = this.v0;
            if (z3) {
                tLMethod2.revoked = true;
                ArrayList arrayList = this.n0;
                if (!arrayList.isEmpty()) {
                    tLMethod2.flags |= 4;
                    tLMethod2.offset_link = ((xzb) h50.g(1, arrayList)).link;
                    tLMethod2.offset_date = ((xzb) h50.g(1, arrayList)).date;
                }
            } else {
                ArrayList arrayList2 = this.m0;
                if (!arrayList2.isEmpty()) {
                    tLMethod2.flags |= 4;
                    tLMethod2.offset_link = ((xzb) h50.g(1, arrayList2)).link;
                    tLMethod2.offset_date = ((xzb) h50.g(1, arrayList2)).date;
                }
            }
            this.a0 = true;
            if (this.s0) {
                xzbVar = null;
            } else {
                xzbVar = this.e;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod2, new lk1(this, xzbVar, z3, (byte) 5)), getClassGuid());
        }
        if (z) {
            w0(true);
        }
    }

    public final void r0(xzb xzbVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.link = xzbVar.link;
        tLMethod.revoked = true;
        tLMethod.peer = getMessagesController().n1(-this.n);
        getConnectionsManager().sendRequest(tLMethod, new nq6(this, xzbVar, (byte) 1));
    }

    public final void s0() {
        if (this.f == b6f.h(getAccountInstance().a).n) {
            ?? tLMethod = new TLMethod();
            tLMethod.peer = getMessagesController().n1(-this.n);
            tLMethod.legacy_revoke_permanent = true;
            xzb xzbVar = this.e;
            this.e = null;
            this.d.exported_invite = null;
            int sendRequest = getConnectionsManager().sendRequest(tLMethod, new nq6(this, xzbVar, (byte) 0));
            nm.a4(this.b);
            getConnectionsManager().bindRequestToGuid(sendRequest, this.classGuid);
            return;
        }
        r0(this.e);
    }

    public final rq6 t0() {
        rq6 rq6Var = new rq6(this);
        rq6Var.e(rq6Var.h);
        rq6Var.b = this.H;
        rq6Var.c = this.I;
        rq6Var.d = this.L;
        rq6Var.e = this.M;
        rq6Var.f = this.Y;
        rq6Var.g = this.Z;
        rq6Var.a = this.b0;
        rq6Var.j.clear();
        rq6Var.j.addAll(this.m0);
        rq6Var.k.clear();
        rq6Var.k.addAll(this.n0);
        return rq6Var;
    }

    public final void u0(vub vubVar, xzb xzbVar) {
        this.d = vubVar;
        this.e = xzbVar;
        this.s0 = pe2.t0(this.c);
        q0(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(rq6 rq6Var) {
        if (!this.isPaused && this.a != null && this.b != null) {
            w0(false);
            rq6Var.e(rq6Var.i);
            s2f.b(rq6Var, true).c(this.a);
            nm.a4(this.b);
            return;
        }
        w0(true);
    }

    public final void w0(boolean z) {
        int i;
        m82 m82Var;
        tub O0 = gj7.w1(this.currentAccount).O0(Long.valueOf(this.n));
        this.c = O0;
        if (O0 != null) {
            this.U = -1;
            this.V = -1;
            this.H = -1;
            this.I = -1;
            this.J = -1;
            this.L = -1;
            this.M = -1;
            this.P = -1;
            this.N = -1;
            this.O = -1;
            this.R = -1;
            this.Q = -1;
            this.S = -1;
            this.r = -1;
            this.y = -1;
            this.Z = -1;
            this.Y = -1;
            this.X = -1;
            this.W = -1;
            this.T = -1;
            this.x = -1;
            this.K = -1;
            boolean z2 = false;
            this.b0 = 0;
            if (this.f != b6f.h(getAccountInstance().a).n) {
                z2 = true;
            }
            int i2 = this.b0;
            int i3 = i2 + 1;
            if (z2) {
                this.U = i2;
                i = i2 + 2;
                this.b0 = i;
                this.V = i3;
            } else {
                this.b0 = i3;
                this.r = i2;
                i = i3;
            }
            this.s = i;
            int i4 = i + 2;
            this.b0 = i4;
            this.w = i + 1;
            ArrayList arrayList = this.m0;
            if (!z2) {
                this.x = i4;
                this.b0 = i + 4;
                this.y = i + 3;
            } else if (!arrayList.isEmpty()) {
                int i5 = this.b0;
                this.x = i5;
                this.b0 = i5 + 2;
                this.T = i5 + 1;
            }
            if (!arrayList.isEmpty()) {
                int i6 = this.b0;
                this.H = i6;
                int size = arrayList.size() + i6;
                this.b0 = size;
                this.I = size;
            }
            if (!z2 && arrayList.isEmpty() && this.y >= 0 && (!this.a0 || this.h0 || this.v0)) {
                int i7 = this.b0;
                this.b0 = i7 + 1;
                this.S = i7;
            }
            if (!z2) {
                ArrayList arrayList2 = this.q0;
                if (arrayList2.size() > 0) {
                    if ((!arrayList.isEmpty() || this.y >= 0) && this.S == -1) {
                        int i8 = this.b0;
                        this.b0 = i8 + 1;
                        this.X = i8;
                    }
                    int i9 = this.b0;
                    int i10 = i9 + 1;
                    this.b0 = i10;
                    this.W = i9;
                    this.Y = i10;
                    int size2 = arrayList2.size() + i10;
                    this.b0 = size2;
                    this.Z = size2;
                }
            }
            ArrayList arrayList3 = this.n0;
            if (!arrayList3.isEmpty()) {
                if (this.Y >= 0) {
                    int i11 = this.b0;
                    this.b0 = i11 + 1;
                    this.N = i11;
                } else if ((!arrayList.isEmpty() || this.y >= 0) && this.S == -1) {
                    int i12 = this.b0;
                    this.b0 = i12 + 1;
                    this.N = i12;
                } else if (z2 && this.H == -1) {
                    int i13 = this.b0;
                    this.b0 = i13 + 1;
                    this.N = i13;
                }
                int i14 = this.b0;
                int i15 = i14 + 1;
                this.b0 = i15;
                this.P = i14;
                this.L = i15;
                int size3 = arrayList3.size() + i15;
                this.M = size3;
                this.Q = size3;
                this.b0 = size3 + 2;
                this.R = size3 + 1;
            }
            if (!this.h0 && !this.v0 && ((this.a0 || this.f0) && !z2)) {
                int i16 = this.b0;
                this.b0 = i16 + 1;
                this.J = i16;
            }
            if (!arrayList.isEmpty()) {
                int i17 = this.I;
                int i18 = this.b0;
                if (i17 == i18) {
                    this.b0 = i18 + 1;
                    this.K = i18;
                    m82Var = this.a;
                    if (m82Var == null && z) {
                        m82Var.f();
                        return;
                    }
                }
            }
            if (!arrayList.isEmpty() || !arrayList3.isEmpty()) {
                int i19 = this.b0;
                this.b0 = i19 + 1;
                this.O = i19;
            }
            m82Var = this.a;
            if (m82Var == null) {
            }
        }
    }
}
