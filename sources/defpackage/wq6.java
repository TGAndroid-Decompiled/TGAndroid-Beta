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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wq6 extends e implements ov7 {
    public int E;
    public int F;
    public int G;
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
    public boolean X;
    public int Y;
    public Drawable Z;
    public vq6 a;
    public Drawable a0;
    public eg9 b;
    public Drawable b0;
    public TLRPC.Chat c;
    public boolean c0;
    public TLRPC.ChatFull d;
    public boolean d0;
    public TLRPC.TL_chatInviteExported e;
    public boolean e0;
    public final long f;
    public boolean f0;
    public final int g0;
    public final boolean h;
    public boolean h0;
    public if9 i0;
    public final ArrayList j0;
    public final ArrayList k0;
    public final HashMap l0;
    public mz5 m0;
    public final long n;
    public final ArrayList n0;
    public long o0;
    public boolean p0;
    public final boolean q0;
    public int r;
    public final mq6 r0;
    public int s;
    public boolean s0;
    public final nq6 t0;
    public final qo u0;
    public int w;
    public int x;
    public int y;

    public wq6(long j, int i, long j2) {
        super(null);
        boolean z;
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.l0 = new HashMap();
        this.n0 = new ArrayList();
        this.r0 = new mq6(this);
        boolean z2 = false;
        this.s0 = false;
        this.t0 = new nq6(this);
        this.u0 = new qo((int[]) null);
        this.n = j;
        this.g0 = i;
        TLRPC.Chat M0 = mj7.s1(this.currentAccount).M0(Long.valueOf(j));
        this.c = M0;
        if (bf2.T(M0) && !this.c.megagroup) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (j2 == 0) {
            j2 = glc.h(getAccountInstance().a).n;
            this.f = j2;
        } else {
            this.f = j2;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        if (j2 == glc.h(getAccountInstance().a).n || (X1 != null && !X1.bot)) {
            z2 = true;
        }
        this.q0 = z2;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.Di));
        hashSet.add(Integer.valueOf(eyb.s6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.i6));
        hashSet.add(Integer.valueOf(eyb.p6));
        hashSet.add(Integer.valueOf(eyb.o6));
        hashSet.add(Integer.valueOf(eyb.P8));
        hashSet.add(Integer.valueOf(eyb.a9));
        hashSet.add(Integer.valueOf(eyb.O7));
        hashSet.add(Integer.valueOf(eyb.N7));
        hashSet.add(Integer.valueOf(eyb.M7));
        hashSet.add(Integer.valueOf(eyb.L7));
        hashSet.add(Integer.valueOf(eyb.K7));
        hashSet.add(Integer.valueOf(eyb.J7));
        hashSet.add(Integer.valueOf(eyb.I7));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
        hashSet.add(Integer.valueOf(eyb.X5));
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ii6.M0(2131748861, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new oy5(this, (byte) 7));
        t86 t86Var = new t86((byte) 3, context, this);
        this.fragmentView = t86Var;
        t86Var.setTag(Integer.valueOf(eyb.U6));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        eg9 eg9Var = new eg9(context, null);
        this.b = eg9Var;
        eg9Var.y1();
        this.b.setSectionsDrawBackground(true);
        ys ysVar = new ys((byte) 8, 1, false);
        this.b.setLayoutManager(ysVar);
        eg9 eg9Var2 = this.b;
        vq6 vq6Var = new vq6(this, context);
        this.a = vq6Var;
        eg9Var2.setAdapter(vq6Var);
        this.b.setOnScrollListener(new ok1(this, ysVar, (byte) 4));
        this.i0 = new if9(this.b, false);
        ve3 ve3Var = new ve3();
        ve3Var.n(420L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.b.setItemAnimator(ve3Var);
        eg9 eg9Var3 = this.b;
        if (ii6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        eg9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, j3f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new l0(this, context, (byte) 15));
        this.b.setOnItemLongClickListener(new kq6(this));
        this.Z = context.getDrawable(2131232215);
        this.a0 = context.getDrawable(2131232216);
        this.b0 = context.getDrawable(2131231616);
        this.Z.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        p0(true);
        this.o0 = getConnectionsManager().getCurrentTime() - (System.currentTimeMillis() / 1000);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.A1 && ((Long) objArr[0]).longValue() == (-this.n)) {
            gr5 gr5Var = this.parentLayout;
            if (gr5Var != null && gr5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    public final void e0() {
        eg9 eg9Var = this.b;
        if (eg9Var != null) {
            int childCount = eg9Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof ac6) {
                    ((ac6) childAt).h();
                }
            }
        }
        mz5 mz5Var = this.m0;
        if (mz5Var != null) {
            mz5Var.updateColors();
        }
    }

    public final void f0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
        tL_messages_deleteExportedChatInvite.link = tL_chatInviteExported.link;
        tL_messages_deleteExportedChatInvite.peer = getMessagesController().j1(-this.n);
        getConnectionsManager().sendRequest(tL_messages_deleteExportedChatInvite, new iq6(this, tL_chatInviteExported, (byte) 2));
    }

    public final void g0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        boolean z = false;
        if (tL_chatInviteExported.expire_date > 0) {
            if (getConnectionsManager().getCurrentTime() >= tL_chatInviteExported.expire_date) {
                z = true;
            }
            tL_chatInviteExported.expired = z;
            return;
        }
        int i = tL_chatInviteExported.usage_limit;
        if (i > 0) {
            if (tL_chatInviteExported.usage >= i) {
                z = true;
            }
            tL_chatInviteExported.expired = z;
        }
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        b20 b20Var = new b20(this, (byte) 10);
        arrayList.add(new izb(this.b, 0, new Class[]{fq6.class}, new String[]{"statusColor"}, (Drawable[]) null, b20Var, eyb.s6));
        arrayList.add(new izb(this.b, 0, new Class[]{fq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, b20Var, eyb.h6));
        arrayList.add(new izb(this.b, 32, new Class[]{y43.class}, new String[]{"imageView"}, (Drawable[]) null, (hzb) null, eyb.H6));
        arrayList.add(new izb(this.b, 0, new Class[]{y43.class}, new String[]{"imageView"}, (Drawable[]) null, (hzb) null, eyb.e7));
        return arrayList;
    }

    public final void h0(org.telegram.tgnet.TLObject r8, org.telegram.tgnet.TLRPC.TL_error r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq6.h0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public final void i0(org.telegram.tgnet.TLRPC.TL_chatInviteExported r10, org.telegram.tgnet.TLRPC.TL_error r11, org.telegram.tgnet.TLObject r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq6.i0(org.telegram.tgnet.TLRPC$TL_chatInviteExported, org.telegram.tgnet.TLRPC$TL_error, org.telegram.tgnet.TLObject, boolean):void");
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        boolean z2 = this.e0;
        long j = this.n;
        if (z2 && !this.f0) {
            this.X = true;
            TLRPC.TL_messages_getAdminsWithInvites tL_messages_getAdminsWithInvites = new TLRPC.TL_messages_getAdminsWithInvites();
            tL_messages_getAdminsWithInvites.peer = getMessagesController().j1(-j);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getAdminsWithInvites, new hq6(this, (byte) 1)), getClassGuid());
        } else {
            TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
            tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-j);
            long e = getUserConfig().e();
            long j2 = this.f;
            if (j2 == e) {
                tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
            } else {
                tL_messages_getExportedChatInvites.admin_id = getMessagesController().o1(j2);
            }
            boolean z3 = this.s0;
            if (z3) {
                tL_messages_getExportedChatInvites.revoked = true;
                ArrayList arrayList = this.k0;
                if (!arrayList.isEmpty()) {
                    tL_messages_getExportedChatInvites.flags |= 4;
                    tL_messages_getExportedChatInvites.offset_link = ((TLRPC.TL_chatInviteExported) o40.h(1, arrayList)).link;
                    tL_messages_getExportedChatInvites.offset_date = ((TLRPC.TL_chatInviteExported) o40.h(1, arrayList)).date;
                }
            } else {
                ArrayList arrayList2 = this.j0;
                if (!arrayList2.isEmpty()) {
                    tL_messages_getExportedChatInvites.flags |= 4;
                    tL_messages_getExportedChatInvites.offset_link = ((TLRPC.TL_chatInviteExported) o40.h(1, arrayList2)).link;
                    tL_messages_getExportedChatInvites.offset_date = ((TLRPC.TL_chatInviteExported) o40.h(1, arrayList2)).date;
                }
            }
            this.X = true;
            if (this.p0) {
                tL_chatInviteExported = null;
            } else {
                tL_chatInviteExported = this.e;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new ik1(this, tL_chatInviteExported, z3, (byte) 5)), getClassGuid());
        }
        if (z) {
            p0(true);
        }
    }

    public final void k0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
        tL_messages_editExportedChatInvite.link = tL_chatInviteExported.link;
        tL_messages_editExportedChatInvite.revoked = true;
        tL_messages_editExportedChatInvite.peer = getMessagesController().j1(-this.n);
        getConnectionsManager().sendRequest(tL_messages_editExportedChatInvite, new iq6(this, tL_chatInviteExported, (byte) 1));
    }

    public final void l0() {
        if (this.f == glc.h(getAccountInstance().a).n) {
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = getMessagesController().j1(-this.n);
            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.e;
            this.e = null;
            this.d.exported_invite = null;
            int sendRequest = getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new iq6(this, tL_chatInviteExported, (byte) 0));
            bm.Y3(this.b);
            getConnectionsManager().bindRequestToGuid(sendRequest, this.classGuid);
            return;
        }
        k0(this.e);
    }

    public final oq6 m0() {
        oq6 oq6Var = new oq6(this);
        oq6Var.e(oq6Var.h);
        oq6Var.b = this.E;
        oq6Var.c = this.F;
        oq6Var.d = this.I;
        oq6Var.e = this.J;
        oq6Var.f = this.V;
        oq6Var.g = this.W;
        oq6Var.a = this.Y;
        oq6Var.j.clear();
        oq6Var.j.addAll(this.j0);
        oq6Var.k.clear();
        oq6Var.k.addAll(this.k0);
        return oq6Var;
    }

    public final void n0(TLRPC.ChatFull chatFull, TLRPC.ExportedChatInvite exportedChatInvite) {
        this.d = chatFull;
        this.e = (TLRPC.TL_chatInviteExported) exportedChatInvite;
        this.p0 = bf2.t0(this.c);
        j0(true);
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(oq6 oq6Var) {
        if (!this.isPaused && this.a != null && this.b != null) {
            p0(false);
            oq6Var.e(oq6Var.i);
            r68.a(oq6Var, true).c(this.a);
            bm.Y3(this.b);
            return;
        }
        p0(true);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, sv7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, sv7.A1);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        vq6 vq6Var = this.a;
        if (vq6Var != null) {
            vq6Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        mz5 mz5Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.h0 = true;
            if (z2 && (mz5Var = this.m0) != null && mz5Var.b2) {
                mz5Var.show();
            }
        }
        this.u0.e();
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.u0.d();
    }

    public final void p0(boolean z) {
        int i;
        vq6 vq6Var;
        TLRPC.Chat M0 = mj7.s1(this.currentAccount).M0(Long.valueOf(this.n));
        this.c = M0;
        if (M0 != null) {
            this.R = -1;
            this.S = -1;
            this.E = -1;
            this.F = -1;
            this.G = -1;
            this.I = -1;
            this.J = -1;
            this.M = -1;
            this.K = -1;
            this.L = -1;
            this.O = -1;
            this.N = -1;
            this.P = -1;
            this.r = -1;
            this.y = -1;
            this.W = -1;
            this.V = -1;
            this.U = -1;
            this.T = -1;
            this.Q = -1;
            this.x = -1;
            this.H = -1;
            boolean z2 = false;
            this.Y = 0;
            if (this.f != glc.h(getAccountInstance().a).n) {
                z2 = true;
            }
            int i2 = this.Y;
            int i3 = i2 + 1;
            if (z2) {
                this.R = i2;
                i = i2 + 2;
                this.Y = i;
                this.S = i3;
            } else {
                this.Y = i3;
                this.r = i2;
                i = i3;
            }
            this.s = i;
            int i4 = i + 2;
            this.Y = i4;
            this.w = i + 1;
            ArrayList arrayList = this.j0;
            if (!z2) {
                this.x = i4;
                this.Y = i + 4;
                this.y = i + 3;
            } else if (!arrayList.isEmpty()) {
                int i5 = this.Y;
                this.x = i5;
                this.Y = i5 + 2;
                this.Q = i5 + 1;
            }
            if (!arrayList.isEmpty()) {
                int i6 = this.Y;
                this.E = i6;
                int size = arrayList.size() + i6;
                this.Y = size;
                this.F = size;
            }
            if (!z2 && arrayList.isEmpty() && this.y >= 0 && (!this.X || this.e0 || this.s0)) {
                int i7 = this.Y;
                this.Y = i7 + 1;
                this.P = i7;
            }
            if (!z2) {
                ArrayList arrayList2 = this.n0;
                if (arrayList2.size() > 0) {
                    if ((!arrayList.isEmpty() || this.y >= 0) && this.P == -1) {
                        int i8 = this.Y;
                        this.Y = i8 + 1;
                        this.U = i8;
                    }
                    int i9 = this.Y;
                    int i10 = i9 + 1;
                    this.Y = i10;
                    this.T = i9;
                    this.V = i10;
                    int size2 = arrayList2.size() + i10;
                    this.Y = size2;
                    this.W = size2;
                }
            }
            ArrayList arrayList3 = this.k0;
            if (!arrayList3.isEmpty()) {
                if (this.V >= 0) {
                    int i11 = this.Y;
                    this.Y = i11 + 1;
                    this.K = i11;
                } else if ((!arrayList.isEmpty() || this.y >= 0) && this.P == -1) {
                    int i12 = this.Y;
                    this.Y = i12 + 1;
                    this.K = i12;
                } else if (z2 && this.E == -1) {
                    int i13 = this.Y;
                    this.Y = i13 + 1;
                    this.K = i13;
                }
                int i14 = this.Y;
                int i15 = i14 + 1;
                this.Y = i15;
                this.M = i14;
                this.I = i15;
                int size3 = arrayList3.size() + i15;
                this.J = size3;
                this.N = size3;
                this.Y = size3 + 2;
                this.O = size3 + 1;
            }
            if (!this.e0 && !this.s0 && ((this.X || this.c0) && !z2)) {
                int i16 = this.Y;
                this.Y = i16 + 1;
                this.G = i16;
            }
            if (!arrayList.isEmpty()) {
                int i17 = this.F;
                int i18 = this.Y;
                if (i17 == i18) {
                    this.Y = i18 + 1;
                    this.H = i18;
                    vq6Var = this.a;
                    if (vq6Var == null && z) {
                        vq6Var.f();
                        return;
                    }
                }
            }
            if (!arrayList.isEmpty() || !arrayList3.isEmpty()) {
                int i19 = this.Y;
                this.Y = i19 + 1;
                this.L = i19;
            }
            vq6Var = this.a;
            if (vq6Var == null) {
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
