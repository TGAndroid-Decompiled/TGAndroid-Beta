package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zqa extends zf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final nsa r;

    public zqa(nsa nsaVar, Context context) {
        this.r = nsaVar;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i != 14 && i != 25) {
            return false;
        }
        return true;
    }

    public final void E(long j) {
        e eVar = this.r.y1;
        if (!this.e) {
            TLRPC.TL_messages_getCommonChats tL_messages_getCommonChats = new TLRPC.TL_messages_getCommonChats();
            TLRPC.InputUser o1 = eVar.getMessagesController().o1(F());
            tL_messages_getCommonChats.user_id = o1;
            if (o1 instanceof TLRPC.TL_inputUserEmpty) {
                return;
            }
            tL_messages_getCommonChats.limit = 100;
            tL_messages_getCommonChats.max_id = j;
            this.e = true;
            f();
            this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new rv9(this, (byte) 3));
            eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
        }
    }

    public final long F() {
        nsa nsaVar = this.r;
        long j = nsaVar.m1;
        if (ri3.B(j)) {
            return nsaVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id;
        }
        return j;
    }

    public final boolean G() {
        TLRPC.User X1;
        if (!this.d.isEmpty() && (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) != null && !X1.bot && !X1.self && !klc.z(X1)) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty() && !this.e) {
            return 1;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty()) {
            if (G()) {
                size++;
            }
            if (!this.h) {
                return size + 1;
            }
            return size;
        }
        return size;
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty() && !this.e) {
            return 15;
        }
        if (G()) {
            if (i == 0) {
                return 25;
            }
            i--;
        }
        if (i < arrayList.size()) {
            return 14;
        }
        return 16;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        boolean z = false;
        if (i2 == 14) {
            if (view instanceof d49) {
                d49 d49Var = (d49) view;
                if (G()) {
                    i--;
                }
                ArrayList arrayList = this.d;
                d49Var.z((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
                if (i != arrayList.size() - 1 || !this.h) {
                    z = true;
                }
                d49Var.M = z;
            }
        } else if (i2 == 25 && (view instanceof zp6)) {
            ((zp6) view).b(2131232186, 5, fi6.a0(null, null, 2131751704, klc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        d49 d49Var;
        nsa nsaVar = this.r;
        rxb rxbVar = nsaVar.I1;
        Context context = this.c;
        if (i != 14) {
            if (i != 15) {
                if (i != 25) {
                    oo4 oo4Var = new oo4(context, rxbVar);
                    oo4Var.setIsSingleCell(true);
                    oo4Var.x = false;
                    oo4Var.setViewType(1);
                    d49Var = oo4Var;
                } else {
                    zp6 zp6Var = new zp6(context, rxbVar);
                    zp6Var.a(vxb.p6, vxb.o6);
                    zp6Var.setTextLeft(bm.C);
                    d49Var = zp6Var;
                }
            } else {
                wi H = nsa.H(6, nsaVar.m1, rxbVar, context);
                H.setLayoutParams(new ng9(-1, -1));
                return new bh9(H);
            }
        } else {
            d49 d49Var2 = new d49(context, rxbVar);
            d49Var2.F0 = true;
            d49Var = d49Var2;
        }
        return a37.h(d49Var, d49Var, -1, -2);
    }
}
