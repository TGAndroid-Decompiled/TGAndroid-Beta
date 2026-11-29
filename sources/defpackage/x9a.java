package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class x9a implements RequestDelegate {
    public final TLRPC.TL_messages_initHistoryImport a;
    public final aaa b;

    public x9a(aaa aaaVar, TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport) {
        this.b = aaaVar;
        this.a = tL_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hm.c3(new as8((Object) this, tLObject, (Object) this.a, tL_error, (byte) 17));
    }
}
