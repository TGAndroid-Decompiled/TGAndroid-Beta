package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zya extends an9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final m0b r;

    public zya(m0b m0bVar, Context context) {
        this.r = m0bVar;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        if (i != 14 && i != 25) {
            return false;
        }
        return true;
    }

    public final void E(long j) {
        e eVar = this.r.i1;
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
            this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new u2a(this, (byte) 3));
            eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
        }
    }

    public final long F() {
        m0b m0bVar = this.r;
        long j = m0bVar.a1;
        if (gl3.B(j)) {
            return m0bVar.i1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id;
        }
        return j;
    }

    public final boolean G() {
        TLRPC.User X1;
        if (!this.d.isEmpty() && (X1 = this.r.i1.getMessagesController().X1(Long.valueOf(F()))) != null && !X1.bot && !X1.self && !muc.z(X1)) {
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
    public final void t(co9 co9Var, int i) {
        int i2 = co9Var.f;
        View view = co9Var.a;
        boolean z = false;
        if (i2 == 14) {
            if (view instanceof cb9) {
                cb9 cb9Var = (cb9) view;
                if (G()) {
                    i--;
                }
                ArrayList arrayList = this.d;
                cb9Var.x((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
                if (i != arrayList.size() - 1 || !this.h) {
                    z = true;
                }
                cb9Var.P = z;
            }
        } else if (i2 == 25 && (view instanceof lv6)) {
            ((lv6) view).b(2131232190, 5, on6.a0(null, null, 2131751704, muc.k(this.r.i1.getMessagesController().X1(Long.valueOf(F())), true)), true);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        cb9 cb9Var;
        m0b m0bVar = this.r;
        f6c f6cVar = m0bVar.s1;
        Context context = this.c;
        if (i != 14) {
            if (i != 15) {
                if (i != 25) {
                    js4 js4Var = new js4(context, f6cVar);
                    js4Var.setIsSingleCell(true);
                    js4Var.x = false;
                    js4Var.setViewType(1);
                    cb9Var = js4Var;
                } else {
                    lv6 lv6Var = new lv6(context, f6cVar);
                    lv6Var.a(j6c.p6, j6c.o6);
                    lv6Var.setTextLeft(cm.C);
                    cb9Var = lv6Var;
                }
            } else {
                xi G = m0b.G(6, m0bVar.a1, f6cVar, context);
                G.setLayoutParams(new on9(-1, -1));
                return new co9(G);
            }
        } else {
            cb9 cb9Var2 = new cb9(context, f6cVar);
            cb9Var2.I0 = true;
            cb9Var = cb9Var2;
        }
        return ny6.g(cb9Var, cb9Var, -1, -2);
    }
}
