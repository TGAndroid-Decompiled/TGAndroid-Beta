package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getCommonChats;
import org.telegram.ui.ActionBar.e;
public final class zsa extends ai9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final kua r;

    public zsa(kua kuaVar, Context context) {
        this.r = kuaVar;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i != 14 && i != 25) {
            return false;
        }
        return true;
    }

    public final void E(long j) {
        e eVar = this.r.h1;
        if (!this.e) {
            TLMethod_messages_getCommonChats tLMethod_messages_getCommonChats = new TLMethod_messages_getCommonChats();
            TLRPC.InputUser q1 = eVar.getMessagesController().q1(F());
            tLMethod_messages_getCommonChats.user_id = q1;
            if (q1 instanceof TLRPC.TL_inputUserEmpty) {
                return;
            }
            tLMethod_messages_getCommonChats.limit = 100;
            tLMethod_messages_getCommonChats.max_id = j;
            this.e = true;
            f();
            this.n = eVar.getConnectionsManager().sendRequest(tLMethod_messages_getCommonChats, new mca(this, (byte) 1));
            eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
        }
    }

    public final long F() {
        kua kuaVar = this.r;
        long j = kuaVar.Z0;
        if (qi3.B(j)) {
            return kuaVar.h1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id;
        }
        return j;
    }

    public final boolean G() {
        TLRPC.User Z1;
        if (!this.d.isEmpty() && (Z1 = this.r.h1.getMessagesController().Z1(Long.valueOf(F()))) != null && !Z1.bot && !Z1.self && !moc.z(Z1)) {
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
    public final void t(cj9 cj9Var, int i) {
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        boolean z = false;
        if (i2 == 14) {
            if (view instanceof d69) {
                d69 d69Var = (d69) view;
                if (G()) {
                    i--;
                }
                ArrayList arrayList = this.d;
                d69Var.x((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
                if (i != arrayList.size() - 1 || !this.h) {
                    z = true;
                }
                d69Var.M = z;
            }
        } else if (i2 == 25 && (view instanceof uq6)) {
            ((uq6) view).b(2131232190, 5, wi6.a0(null, null, 2131751701, moc.k(this.r.h1.getMessagesController().Z1(Long.valueOf(F())), true)), true);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        d69 d69Var;
        kua kuaVar = this.r;
        k0c k0cVar = kuaVar.r1;
        Context context = this.c;
        if (i != 14) {
            if (i != 15) {
                if (i != 25) {
                    po4 po4Var = new po4(context, k0cVar);
                    po4Var.setIsSingleCell(true);
                    po4Var.x = false;
                    po4Var.setViewType(1);
                    d69Var = po4Var;
                } else {
                    uq6 uq6Var = new uq6(context, k0cVar);
                    uq6Var.a(p0c.p6, p0c.o6);
                    uq6Var.setTextLeft(bm.C);
                    d69Var = uq6Var;
                }
            } else {
                wi G = kua.G(6, kuaVar.Z0, k0cVar, context);
                G.setLayoutParams(new oi9(-1, -1));
                return new cj9(G);
            }
        } else {
            d69 d69Var2 = new d69(context, k0cVar);
            d69Var2.F0 = true;
            d69Var = d69Var2;
        }
        return j47.h(d69Var, d69Var, -1, -2);
    }
}
