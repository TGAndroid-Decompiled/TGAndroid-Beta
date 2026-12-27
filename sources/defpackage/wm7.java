package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wm7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public wm7(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                kq7 kq7Var = (kq7) obj2;
                il7 il7Var = (il7) obj;
                if (tL_error == null) {
                    TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) tLObject;
                    kq7Var.a4(messages_dialogs, null, null, this.b, 0, this.c, 0, false, false, false);
                    if (il7Var != null && messages_dialogs.dialogs.isEmpty()) {
                        an.h3(il7Var);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                p0b p0bVar = (p0b) obj2;
                String str = (String) obj;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i = 0; i < messages_messages.messages.size(); i++) {
                        TLRPC.Message message = messages_messages.messages.get(i);
                        int i2 = this.b;
                        if (i2 == 0 || message.id <= i2) {
                            arrayList.add(new vh7(p0bVar.w.k1.getCurrentAccount(), message, false, true));
                        }
                    }
                }
                an.h3(new ixa(p0bVar, this.c, arrayList, str, (byte) 4));
                return;
            default:
                an.h3(new a21(tLObject, (pu9) obj2, this.b, this.c, (String) obj));
                return;
        }
    }
}
