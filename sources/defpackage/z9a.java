package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z9a implements RequestDelegate {
    public final TLRPC.TL_messages_startHistoryImport a;
    public final aaa b;

    public z9a(aaa aaaVar, TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport) {
        this.b = aaaVar;
        this.a = tL_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hm.c3(new cu9(this, tL_error, this.a, (byte) 8));
    }
}
