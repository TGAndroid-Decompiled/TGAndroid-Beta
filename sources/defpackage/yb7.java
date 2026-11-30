package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yb7 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final ap7 d;
    public final Object e;
    public final Object f;

    public yb7(ce7 ce7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = ce7Var;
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
        ap7 ap7Var = this.d;
        switch (b) {
            case 0:
                ce7 ce7Var = (ce7) ap7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ce7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    rg7 messagesStorage = ce7Var.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.e2(j, arrayList, !this.c, -1, 0, false, null);
                    ce7Var.Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                gl.d3(new n35((zn7) ap7Var, (wn7) obj2, this.b, (String) obj, this.c, tLObject, (byte) 1));
                return;
            default:
                gl.d3(new n35((jb8) ap7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj, (byte) 2));
                return;
        }
    }

    public yb7(zn7 zn7Var, wn7 wn7Var, int i, String str, boolean z) {
        this.d = zn7Var;
        this.e = wn7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public yb7(jb8 jb8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = jb8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
