package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wu0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public wu0(ze zeVar, long j, j5 j5Var, ol7 ol7Var) {
        this.a = (byte) 2;
        this.d = zeVar;
        this.b = j;
        this.c = j5Var;
        this.e = ol7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                nm.h3(new mg7((bv0) obj3, (ze) obj2, tLObject, this.b, (d8f) obj));
                return;
            case 1:
                nm.h3(new xn1((e) obj3, tLObject, (ni7) obj2, tL_error, (zk4) obj, this.b, (byte) 2));
                return;
            case 2:
                nm.h3(new mg7((ze) obj2, tLObject, this.b, (j5) obj3, (ol7) obj, (byte) 8));
                return;
            case 3:
                nm.h3(new mg7((gj7) obj3, tLObject, this.b, (odd) obj2, (zzd) obj, (byte) 11));
                return;
            case 4:
                gj7 gj7Var = (gj7) obj3;
                int[] iArr = (int[]) obj2;
                p5c p5cVar = (p5c) obj;
                if (tL_error == null) {
                    w9d w9dVar = (w9d) tLObject;
                    int i = w9dVar.offset;
                    long j = this.b;
                    if (i > 0) {
                        gj7Var.h0(j, iArr[0], p5cVar);
                    }
                    gj7Var.d4(w9dVar.pts, -1, w9dVar.pts_count);
                    xl7 messagesStorage = gj7Var.getMessagesStorage();
                    messagesStorage.a.b(new wk7(messagesStorage, j, (byte) 4));
                    return;
                }
                return;
            case 5:
                nm.h3(new xn1((c3b) obj3, tLObject, (String) obj2, (f7c) obj, tL_error, this.b, (byte) 4));
                return;
            case 6:
                nm.h3(new mg7((o5b) obj3, tLObject, (xa7) obj2, this.b, (Runnable) obj, (byte) 17));
                return;
            default:
                tte tteVar = (tte) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                tteVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (equals) {
                        if (eVar != null) {
                            tteVar.a(j2, arrayList, true);
                            nm.h3(new og2(tteVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    } else if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                        nm.h3(new zq2((Object) tteVar, j2, false, (byte) 6));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public wu0(gj7 gj7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = gj7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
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
