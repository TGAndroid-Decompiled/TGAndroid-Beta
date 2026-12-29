package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
public final class wu0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public wu0(ze zeVar, long j, j5 j5Var, tm7 tm7Var) {
        this.a = (byte) 2;
        this.d = zeVar;
        this.b = j;
        this.c = j5Var;
        this.e = tm7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                nm.h3(new sh7((bv0) this.c, (ze) this.d, tLObject, this.b, (ubf) this.e));
                return;
            case 1:
                nm.h3(new yn1((e) this.c, tLObject, (sj7) this.d, tL_error, (al4) this.e, this.b, (byte) 2));
                return;
            case 2:
                nm.h3(new sh7((ze) this.d, tLObject, this.b, (j5) this.c, (tm7) this.e, (byte) 8));
                return;
            case 3:
                ds6 ds6Var = (ds6) this.c;
                long j = this.b;
                bs6 bs6Var = (bs6) this.d;
                byte[] bArr = (byte[]) this.e;
                synchronized (ds6Var) {
                    if (tLObject instanceof Vector) {
                        ds6Var.a(((Vector) tLObject).objects);
                    }
                    if (ds6Var.p.containsKey(Long.valueOf(j))) {
                        ds6.q.postRunnable(new as6(ds6Var, bs6Var, bArr, (byte) 0));
                    } else {
                        ds6Var.k = false;
                        ds6Var.d(bs6Var, "RETRY_NO_CDN_HASH");
                    }
                }
                return;
            case 4:
                nm.h3(new sh7((mk7) this.c, tLObject, this.b, (igd) this.d, (w2e) this.e, (byte) 11));
                return;
            case 5:
                mk7 mk7Var = (mk7) this.c;
                long j2 = this.b;
                int[] iArr = (int[]) this.d;
                g8c g8cVar = (g8c) this.e;
                if (tL_error == null) {
                    qcd qcdVar = (qcd) tLObject;
                    if (qcdVar.offset > 0) {
                        mk7Var.h0(j2, iArr[0], g8cVar);
                    }
                    mk7Var.b4(qcdVar.pts, -1, qcdVar.pts_count);
                    cn7 messagesStorage = mk7Var.getMessagesStorage();
                    messagesStorage.a.b(new cm7(messagesStorage, j2, (byte) 4));
                    return;
                }
                return;
            case 6:
                nm.h3(new yn1((v4b) this.c, tLObject, (String) this.d, (w9c) this.e, tL_error, this.b, (byte) 4));
                return;
            case 7:
                nm.h3(new sh7((h7b) this.c, tLObject, (dc7) this.d, this.b, (Runnable) this.e, (byte) 17));
                return;
            default:
                wwe wweVar = (wwe) this.c;
                e eVar = (e) this.d;
                long j3 = this.b;
                ArrayList arrayList = (ArrayList) this.e;
                wweVar.getClass();
                if (tL_error != null) {
                    if ("PINNED_TOO_MUCH".equals(tL_error.text)) {
                        if (eVar != null) {
                            wweVar.a(j3, arrayList, true);
                            nm.h3(new pg2(wweVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    } else if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                        nm.h3(new ar2((Object) wweVar, j3, false, (byte) 6));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public wu0(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }

    public wu0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public wu0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
