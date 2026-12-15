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
public final class x9c extends ftc implements yk4 {
    public final FrameLayout W;
    public final eg9 a0;
    public final ob6 b0;
    public final w9c c0;
    public apb d0;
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
    public final xcb q0;
    public final if9 r0;
    public boolean s0;
    public final ko0 t0;
    public final lx8 u0;
    public final ArrayList v0;
    public final bac w0;

    public x9c(bac bacVar, Context context) {
        super(context, null);
        this.w0 = bacVar;
        this.e0 = "empty";
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.v0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        this.u0 = new lx8(this, (byte) 25);
        eg9 eg9Var = new eg9(context, null);
        this.a0 = eg9Var;
        w9c w9cVar = new w9c(this);
        this.c0 = w9cVar;
        eg9Var.setAdapter(w9cVar);
        ob6 ob6Var = new ob6();
        this.b0 = ob6Var;
        eg9Var.setLayoutManager(ob6Var);
        eg9Var.setOnItemClickListener(new hc9(this, (byte) 26));
        eg9Var.setOnScrollListener(new o8b(this, (byte) 8));
        ro4 ro4Var = new ro4(context, null);
        ro4Var.setViewType(7);
        ro4Var.x = false;
        ro4Var.setUseHeaderOffset(true);
        xcb xcbVar = new xcb(context, ro4Var, 1, null);
        this.q0 = xcbVar;
        xcbVar.d.setText(ii6.M0(2131747813, null));
        xcbVar.e.setVisibility(8);
        xcbVar.setVisibility(8);
        xcbVar.addView(ro4Var, 0);
        xcbVar.setAnimateLayoutChange(true);
        eg9Var.setEmptyView(xcbVar);
        eg9Var.X1 = true;
        eg9Var.Y1 = false;
        frameLayout.addView(xcbVar);
        frameLayout.addView(eg9Var);
        N();
        if9 if9Var = new if9(eg9Var, true);
        this.r0 = if9Var;
        eg9Var.setItemsEnterAnimator(if9Var);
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
        bac bacVar = this.w0;
        tL_messages_search.peer = bacVar.getMessagesController().j1(-bacVar.a);
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.limit = 20;
        tL_messages_search.q = str;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            tL_messages_search.offset_id = ((bb7) o40.h(1, arrayList)).f1();
        }
        this.s0 = true;
        i = ((e) bacVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_search, new u2b(this, str, (byte) 16));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.e0 = str;
        FrameLayout frameLayout = this.W;
        bac bacVar = this.w0;
        int i2 = 0;
        if (view == frameLayout) {
            apb apbVar = this.d0;
            if (apbVar != null) {
                bm.r(apbVar);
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
                    ArrayList arrayList2 = bacVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((u9c) arrayList2.get(i2)).c != null) {
                            arrayList.add(((u9c) arrayList2.get(i2)).c);
                            ((u9c) arrayList2.get(i2)).c.searchQuery = null;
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
                apb apbVar2 = new apb(this, str, (byte) 14);
                this.d0 = apbVar2;
                bm.g3(apbVar2, 200L);
            }
        } else if (view instanceof zk4) {
            zk4 zk4Var = (zk4) view;
            zk4Var.c.b(0, false);
            zk4Var.h(-bacVar.a, 0L, 0L, 0L, sl4.l3[((v9c) ((ArrayList) this.t0.b).get(i)).b], false, str, z);
        } else if (view instanceof y4a) {
            y4a y4aVar = (y4a) view;
            y4aVar.a.b(0, false);
            y4aVar.L = str;
            y4aVar.d(false);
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
            bb7 bb7Var = (bb7) arrayList.get(i);
            if (bb7Var != null && bb7Var.f1() == rk4Var.b && bb7.B0(bb7Var.k) == rk4Var.a) {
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
    public final void i(bb7 bb7Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.v0;
        if (!arrayList.remove(bb7Var)) {
            arrayList.add(bb7Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.w0).actionBar;
            aVar.B();
        }
    }

    @Override
    public final void p(bb7 bb7Var) {
        int i;
        Bundle bundle = new Bundle();
        long B0 = bb7.B0(bb7Var.k);
        boolean B = si3.B(B0);
        bac bacVar = this.w0;
        if (B) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (!si3.D(B0)) {
            i = ((e) bacVar).currentAccount;
            TLRPC.Chat M0 = mj7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        } else {
            bundle.putLong("user_id", B0);
        }
        bundle.putInt("message_id", bb7Var.f1());
        bacVar.presentFragment(new gw1(bundle));
    }

    @Override
    public final boolean u() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        return aVar.C();
    }
}
