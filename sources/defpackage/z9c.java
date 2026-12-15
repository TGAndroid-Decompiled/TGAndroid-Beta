package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class z9c extends htc implements yk4 {
    public final FrameLayout W;
    public final gg9 a0;
    public final qb6 b0;
    public final y9c c0;
    public cpb d0;
    public String e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public boolean o0;
    public boolean p0;
    public final zcb q0;
    public final kf9 r0;
    public boolean s0;
    public final ko0 t0;
    public final nx8 u0;
    public final ArrayList v0;
    public final dac w0;

    public z9c(dac dacVar, Context context) {
        super(context, null);
        this.w0 = dacVar;
        this.e0 = "empty";
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.v0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        this.u0 = new nx8(this, (byte) 25);
        gg9 gg9Var = new gg9(context, null);
        this.a0 = gg9Var;
        y9c y9cVar = new y9c(this);
        this.c0 = y9cVar;
        gg9Var.setAdapter(y9cVar);
        qb6 qb6Var = new qb6();
        this.b0 = qb6Var;
        gg9Var.setLayoutManager(qb6Var);
        gg9Var.setOnItemClickListener(new jc9(this, (byte) 26));
        gg9Var.setOnScrollListener(new r8b(this, (byte) 8));
        ro4 ro4Var = new ro4(context, null);
        ro4Var.setViewType(7);
        ro4Var.x = false;
        ro4Var.setUseHeaderOffset(true);
        zcb zcbVar = new zcb(context, ro4Var, 1, null);
        this.q0 = zcbVar;
        zcbVar.d.setText(ki6.M0(2131747813, null));
        zcbVar.e.setVisibility(8);
        zcbVar.setVisibility(8);
        zcbVar.addView(ro4Var, 0);
        zcbVar.setAnimateLayoutChange(true);
        gg9Var.setEmptyView(zcbVar);
        gg9Var.X1 = true;
        gg9Var.Y1 = false;
        frameLayout.addView(zcbVar);
        frameLayout.addView(gg9Var);
        N();
        kf9 kf9Var = new kf9(gg9Var, true);
        this.r0 = kf9Var;
        gg9Var.setItemsEnterAnimator(kf9Var);
        ko0 ko0Var = new ko0(this);
        this.t0 = ko0Var;
        setAdapter(ko0Var);
    }

    public final void L(String str) {
        int i;
        if (this.s0) {
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        dac dacVar = this.w0;
        tL_messages_search.peer = dacVar.getMessagesController().j1(-dacVar.a);
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.limit = 20;
        tL_messages_search.q = str;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            tL_messages_search.offset_id = ((db7) o40.h(1, arrayList)).f1();
        }
        this.s0 = true;
        i = ((e) dacVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_search, new w2b(this, str, (byte) 16));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.e0 = str;
        FrameLayout frameLayout = this.W;
        dac dacVar = this.w0;
        int i2 = 0;
        if (view == frameLayout) {
            cpb cpbVar = this.d0;
            if (cpbVar != null) {
                bm.r(cpbVar);
                this.d0 = null;
            }
            this.s0 = false;
            this.p0 = false;
            ArrayList arrayList = this.f0;
            arrayList.clear();
            this.g0.clear();
            N();
            if (TextUtils.isEmpty(str)) {
                this.o0 = false;
                arrayList.clear();
                while (true) {
                    ArrayList arrayList2 = dacVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((w9c) arrayList2.get(i2)).c != null) {
                            arrayList.add(((w9c) arrayList2.get(i2)).c);
                            ((w9c) arrayList2.get(i2)).c.searchQuery = null;
                        }
                        i2++;
                    } else {
                        N();
                        return;
                    }
                }
            } else {
                N();
                this.o0 = true;
                this.q0.e(true, true);
                cpb cpbVar2 = new cpb(this, str, (byte) 14);
                this.d0 = cpbVar2;
                bm.g3(cpbVar2, 200L);
            }
        } else if (view instanceof zk4) {
            zk4 zk4Var = (zk4) view;
            zk4Var.c.b(0, false);
            zk4Var.h(-dacVar.a, 0L, 0L, 0L, sl4.l3[((x9c) ((ArrayList) this.t0.b).get(i)).b], false, str, z);
        } else if (view instanceof a5a) {
            a5a a5aVar = (a5a) view;
            a5aVar.a.b(0, false);
            a5aVar.L = str;
            a5aVar.d(false);
        }
    }

    public final void N() {
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = 0;
        ArrayList arrayList = this.f0;
        if (!arrayList.isEmpty()) {
            int i = this.n0;
            int i2 = i + 1;
            this.n0 = i2;
            this.h0 = i;
            this.i0 = i2;
            int size = arrayList.size() + i2;
            this.n0 = size;
            this.j0 = size;
        }
        ArrayList arrayList2 = this.g0;
        if (!arrayList2.isEmpty()) {
            int i3 = this.n0;
            int i4 = i3 + 1;
            this.n0 = i4;
            this.k0 = i3;
            this.l0 = i4;
            int size2 = arrayList2.size() + i4;
            this.n0 = size2;
            this.m0 = size2;
        }
        this.c0.f();
    }

    @Override
    public final boolean b(rk4 rk4Var) {
        if (rk4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.v0;
            if (i >= arrayList.size()) {
                return false;
            }
            db7 db7Var = (db7) arrayList.get(i);
            if (db7Var != null && db7Var.f1() == rk4Var.b && db7.B0(db7Var.k) == rk4Var.a) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final void h() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        aVar.V(null, null);
    }

    @Override
    public final void i(db7 db7Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.v0;
        if (!arrayList.remove(db7Var)) {
            arrayList.add(db7Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.w0).actionBar;
            aVar.B();
        }
    }

    @Override
    public final void p(db7 db7Var) {
        int i;
        Bundle bundle = new Bundle();
        long B0 = db7.B0(db7Var.k);
        boolean B = si3.B(B0);
        dac dacVar = this.w0;
        if (B) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (!si3.D(B0)) {
            i = ((e) dacVar).currentAccount;
            TLRPC.Chat M0 = oj7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        } else {
            bundle.putLong("user_id", B0);
        }
        bundle.putInt("message_id", db7Var.f1());
        dacVar.presentFragment(new gw1(bundle));
    }

    @Override
    public final boolean u() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        return aVar.C();
    }
}
