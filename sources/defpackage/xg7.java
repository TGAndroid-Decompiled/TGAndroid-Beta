package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xg7 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final kv7 d;
    public final Object e;
    public final Object f;

    public xg7(ij7 ij7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = ij7Var;
        this.b = i;
        this.e = chat;
        this.f = user;
        this.c = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        kv7 kv7Var = this.d;
        switch (b) {
            case 0:
                ij7 ij7Var = (ij7) kv7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ij7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    wl7 messagesStorage = ij7Var.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.h2(j, arrayList, !this.c, -1, 0, false, null);
                    ij7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                bm.f3(new k85((jt7) kv7Var, tLObject, (ft7) obj2, this.b, (String) obj, this.c));
                return;
            default:
                bm.f3(new k85((wh8) kv7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj));
                return;
        }
    }

    public xg7(jt7 jt7Var, ft7 ft7Var, int i, String str, boolean z) {
        this.d = jt7Var;
        this.e = ft7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public xg7(wh8 wh8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = wh8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
