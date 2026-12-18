package defpackage;

import android.graphics.Bitmap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xid implements yvc {
    public final byte a;
    public final Object b;
    public final TLObject c;

    public xid(Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLObject tLObject = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                fjd fjdVar = (fjd) obj2;
                fjdVar.getClass();
                cm.f3(new i4d(fjdVar, (ejd) tLObject, (Bitmap) obj, (byte) 17));
                return;
            default:
                TLRPC.Message message = (TLRPC.Message) tLObject;
                ep7 messagesController = ((jw1) obj2).a.getMessagesController();
                long n = gl3.n(message.peer_id);
                messagesController.t(message.id, -1, n, (String) obj, true);
                return;
        }
    }
}
