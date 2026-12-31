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
public final class zn6 extends e implements ss7 {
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
    public st a;
    public boolean a0;
    public rb9 b;
    public int b0;
    public iqb c;
    public Drawable c0;
    public lqb d;
    public Drawable d0;
    public kxb e;
    public Drawable e0;
    public final long f;
    public boolean f0;
    public boolean g0;
    public final boolean h;
    public boolean h0;
    public boolean i0;
    public final int j0;
    public boolean k0;
    public wa9 l0;
    public final ArrayList m0;
    public final long n;
    public final ArrayList n0;
    public final HashMap o0;
    public qw5 p0;
    public final ArrayList q0;
    public int r;
    public long r0;
    public int s;
    public boolean s0;
    public final boolean t0;
    public final bt3 u0;
    public boolean v0;
    public int w;
    public final ej4 w0;
    public int x;
    public final ep x0;
    public int y;

    public zn6(long j, int i, long j2) {
        super(null);
        boolean z;
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new HashMap();
        this.q0 = new ArrayList();
        this.u0 = new bt3(this, (byte) 29);
        boolean z2 = false;
        this.v0 = false;
        this.w0 = new ej4(this, (byte) 14);
        this.x0 = new ep((int[]) null);
        this.n = j;
        this.j0 = i;
        iqb O0 = gg7.w1(this.currentAccount).O0(Long.valueOf(j));
        this.c = O0;
        if (gd2.T(O0) && !this.c.megagroup) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (j2 == 0) {
            j2 = zhf.h(getAccountInstance().a).n;
            this.f = j2;
        } else {
            this.f = j2;
        }
        s8d b2 = getMessagesController().b2(Long.valueOf(j2));
        if (j2 == zhf.h(getAccountInstance().a).n || (b2 != null && !b2.bot)) {
            z2 = true;
        }
        this.t0 = z2;
    }

    public static wue e0(zn6 zn6Var) {
        return zn6Var.resourceProvider;
    }

    public static wue f0(zn6 zn6Var) {
        return zn6Var.resourceProvider;
    }

    public static boolean i0(zn6 zn6Var) {
        return zn6Var.isPaused;
    }

    public static int j0(zn6 zn6Var) {
        return zn6Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.Di));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.i6));
        hashSet.add(Integer.valueOf(ave.p6));
        hashSet.add(Integer.valueOf(ave.o6));
        hashSet.add(Integer.valueOf(ave.P8));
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
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131748782, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 8));
        ju5 ju5Var = new ju5((byte) 6, context, this);
        this.fragmentView = ju5Var;
        ju5Var.setTag(Integer.valueOf(ave.U6));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        this.b.setSectionsDrawBackground(true);
        nt ntVar = new nt((byte) 8, 1, false);
        this.b.setLayoutManager(ntVar);
        rb9 rb9Var2 = this.b;
        st stVar = new st((byte) 14, context, this);
        this.a = stVar;
        rb9Var2.setAdapter(stVar);
        this.b.setOnScrollListener(new ak1(this, ntVar, (byte) 5));
        this.l0 = new wa9(this.b, false);
        ad3 ad3Var = new ad3();
        ad3Var.n(420L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        this.b.setItemAnimator(ad3Var);
        rb9 rb9Var3 = this.b;
        if (rf6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        rb9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        this.b.setOnItemClickListener(new k0(this, context, (byte) 15));
        this.b.setOnItemLongClickListener(new sn6(this));
        this.c0 = context.getDrawable(2131232220);
        this.d0 = context.getDrawable(2131232221);
        this.e0 = context.getDrawable(2131231619);
        this.c0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        v0(true);
        this.r0 = getConnectionsManager().getCurrentTime() - (System.currentTimeMillis() / 1000);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.A1 && ((Long) objArr[0]).longValue() == (-this.n)) {
            fo5 fo5Var = this.parentLayout;
            if (fo5Var != null && fo5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        q20 q20Var = new q20(this, (byte) 10);
        arrayList.add(new dwe(this.b, 0, new Class[]{nn6.class}, new String[]{"statusColor"}, (Drawable[]) null, q20Var, ave.s6));
        arrayList.add(new dwe(this.b, 0, new Class[]{nn6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, q20Var, ave.h6));
        arrayList.add(new dwe(this.b, 32, new Class[]{n23.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.H6));
        arrayList.add(new dwe(this.b, 0, new Class[]{n23.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.e7));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0() {
        rb9 rb9Var = this.b;
        if (rb9Var != null) {
            int childCount = rb9Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof w86) {
                    ((w86) childAt).h();
                }
            }
        }
        qw5 qw5Var = this.p0;
        if (qw5Var != null) {
            qw5Var.updateColors();
        }
    }

    public final void l0(kxb kxbVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.link = kxbVar.link;
        tLMethod.peer = getMessagesController().n1(-this.n);
        getConnectionsManager().sendRequest(tLMethod, new qn6(this, kxbVar, (byte) 2));
    }

    public final void m0(kxb kxbVar) {
        boolean z = false;
        if (kxbVar.expire_date > 0) {
            if (getConnectionsManager().getCurrentTime() >= kxbVar.expire_date) {
                z = true;
            }
            kxbVar.expired = z;
            return;
        }
        int i = kxbVar.usage_limit;
        if (i > 0) {
            if (kxbVar.usage >= i) {
                z = true;
            }
            kxbVar.expired = z;
        }
    }

    public final void n0(defpackage.jxb r8, org.telegram.tgnet.TLObject r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn6.n0(jxb, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(defpackage.kxb r10, defpackage.jxb r11, org.telegram.tgnet.TLObject r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn6.o0(kxb, jxb, org.telegram.tgnet.TLObject, boolean):void");
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.A1);
        super.onFragmentDestroy();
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
            k0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        qw5 qw5Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.k0 = true;
            if (z2 && (qw5Var = this.p0) != null && qw5Var.e2) {
                qw5Var.show();
            }
        }
        this.x0.e();
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.x0.d();
    }

    public final void p0(boolean z) {
        kxb kxbVar;
        boolean z2 = this.h0;
        long j = this.n;
        if (z2 && !this.i0) {
            this.a0 = true;
            ?? tLMethod = new TLMethod();
            tLMethod.peer = getMessagesController().n1(-j);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new pn6(this, (byte) 1)), getClassGuid());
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
                    tLMethod2.offset_link = ((kxb) c50.g(1, arrayList)).link;
                    tLMethod2.offset_date = ((kxb) c50.g(1, arrayList)).date;
                }
            } else {
                ArrayList arrayList2 = this.m0;
                if (!arrayList2.isEmpty()) {
                    tLMethod2.flags |= 4;
                    tLMethod2.offset_link = ((kxb) c50.g(1, arrayList2)).link;
                    tLMethod2.offset_date = ((kxb) c50.g(1, arrayList2)).date;
                }
            }
            this.a0 = true;
            if (this.s0) {
                kxbVar = null;
            } else {
                kxbVar = this.e;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod2, new vj1(this, kxbVar, z3, (byte) 5)), getClassGuid());
        }
        if (z) {
            v0(true);
        }
    }

    public final void q0(kxb kxbVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.link = kxbVar.link;
        tLMethod.revoked = true;
        tLMethod.peer = getMessagesController().n1(-this.n);
        getConnectionsManager().sendRequest(tLMethod, new qn6(this, kxbVar, (byte) 1));
    }

    public final void r0() {
        if (this.f == zhf.h(getAccountInstance().a).n) {
            ?? tLMethod = new TLMethod();
            tLMethod.peer = getMessagesController().n1(-this.n);
            tLMethod.legacy_revoke_permanent = true;
            kxb kxbVar = this.e;
            this.e = null;
            this.d.exported_invite = null;
            int sendRequest = getConnectionsManager().sendRequest(tLMethod, new qn6(this, kxbVar, (byte) 0));
            pm.a4(this.b);
            getConnectionsManager().bindRequestToGuid(sendRequest, this.classGuid);
            return;
        }
        q0(this.e);
    }

    public final un6 s0() {
        un6 un6Var = new un6(this);
        un6Var.e(un6Var.h);
        un6Var.b = this.H;
        un6Var.c = this.I;
        un6Var.d = this.L;
        un6Var.e = this.M;
        un6Var.f = this.Y;
        un6Var.g = this.Z;
        un6Var.a = this.b0;
        un6Var.j.clear();
        un6Var.j.addAll(this.m0);
        un6Var.k.clear();
        un6Var.k.addAll(this.n0);
        return un6Var;
    }

    public final void t0(lqb lqbVar, kxb kxbVar) {
        this.d = lqbVar;
        this.e = kxbVar;
        this.s0 = gd2.t0(this.c);
        p0(true);
    }

    public final void u0(un6 un6Var) {
        if (!this.isPaused && this.a != null && this.b != null) {
            v0(false);
            un6Var.e(un6Var.i);
            f48.a(un6Var, true).c(this.a);
            pm.a4(this.b);
            return;
        }
        v0(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        int i;
        st stVar;
        iqb O0 = gg7.w1(this.currentAccount).O0(Long.valueOf(this.n));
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
            if (this.f != zhf.h(getAccountInstance().a).n) {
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
                    stVar = this.a;
                    if (stVar == null && z) {
                        stVar.f();
                        return;
                    }
                }
            }
            if (!arrayList.isEmpty() || !arrayList3.isEmpty()) {
                int i19 = this.b0;
                this.b0 = i19 + 1;
                this.O = i19;
            }
            stVar = this.a;
            if (stVar == null) {
            }
        }
    }
}
