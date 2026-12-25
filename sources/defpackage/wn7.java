package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wn7 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final TLRPC.User d;
    public final r28 e;
    public final Object f;

    public wn7(cq7 cq7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.e = cq7Var;
        this.b = i;
        this.f = chat;
        this.d = user;
        this.c = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        byte b = this.a;
        Object obj = this.f;
        r28 r28Var = this.e;
        switch (b) {
            case 0:
                cq7 cq7Var = (cq7) r28Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                cq7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    qs7 messagesStorage = cq7Var.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = this.d.id;
                    }
                    messagesStorage.i2(j, arrayList, !this.c, -1, 0, false, null);
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                cn.g3(new ie5((gp8) r28Var, (String) obj, this.b, tLObject, this.c, this.d));
                return;
        }
    }

    public wn7(gp8 gp8Var, String str, int i, boolean z, TLRPC.User user) {
        this.e = gp8Var;
        this.f = str;
        this.b = i;
        this.c = z;
        this.d = user;
    }
}
