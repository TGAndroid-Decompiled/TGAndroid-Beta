package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
public final class wv0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public wv0(df dfVar, long j, k5 k5Var, rs7 rs7Var) {
        this.a = (byte) 2;
        this.d = dfVar;
        this.b = j;
        this.c = k5Var;
        this.e = rs7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                an.h3(new un7((bw0) this.c, (df) this.d, tLObject, this.b, (qhe) this.e));
                return;
            case 1:
                an.h3(new ip1((e) this.c, tLObject, (qp7) this.d, tL_error, (bp4) this.e, this.b, (byte) 2));
                return;
            case 2:
                an.h3(new un7((df) this.d, tLObject, this.b, (k5) this.c, (rs7) this.e, (byte) 8));
                return;
            case 3:
                ux6 ux6Var = (ux6) this.c;
                long j = this.b;
                sx6 sx6Var = (sx6) this.d;
                byte[] bArr = (byte[]) this.e;
                synchronized (ux6Var) {
                    if (tLObject instanceof Vector) {
                        ux6Var.a(((Vector) tLObject).objects);
                    }
                    if (ux6Var.p.containsKey(Long.valueOf(j))) {
                        ux6.q.postRunnable(new rx6(ux6Var, sx6Var, bArr, (byte) 0));
                    } else {
                        ux6Var.k = false;
                        ux6Var.d(sx6Var, "RETRY_NO_CDN_HASH");
                    }
                }
                return;
            case 4:
                an.h3(new un7((kq7) this.c, tLObject, this.b, (TLRPC.messages_SavedReactionTags) this.d, (b8d) this.e, (byte) 10));
                return;
            case 5:
                kq7 kq7Var = (kq7) this.c;
                long j2 = this.b;
                int[] iArr = (int[]) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.e;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    if (tL_messages_affectedHistory.offset > 0) {
                        kq7Var.h0(j2, iArr[0], inputPeer);
                    }
                    kq7Var.d4(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    at7 messagesStorage = kq7Var.getMessagesStorage();
                    messagesStorage.a.b(new bs7(messagesStorage, j2, (byte) 4));
                    return;
                }
                return;
            case 6:
                an.h3(new ip1((geb) this.c, tLObject, (String) this.d, (t4c) this.e, tL_error, this.b, (byte) 4));
                return;
            case 7:
                an.h3(new un7((sgb) this.c, tLObject, (vh7) this.d, this.b, (Runnable) this.e, (byte) 17));
                return;
            default:
                u2e u2eVar = (u2e) this.c;
                e eVar = (e) this.d;
                long j3 = this.b;
                ArrayList arrayList = (ArrayList) this.e;
                u2eVar.getClass();
                if (tL_error != null) {
                    if ("PINNED_TOO_MUCH".equals(tL_error.text)) {
                        if (eVar != null) {
                            u2eVar.a(j3, arrayList, true);
                            an.h3(new aj2(u2eVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    } else if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                        an.h3(new ot2((Object) u2eVar, j3, false, (byte) 6));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public wv0(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }

    public wv0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public wv0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
