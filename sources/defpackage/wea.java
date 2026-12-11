package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wea implements RequestDelegate {
    public final TLRPC.TL_messages_initHistoryImport a;
    public final zea b;

    public wea(zea zeaVar, TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport) {
        this.b = zeaVar;
        this.a = tL_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        am.f3(new ex8(this, tLObject, this.a, tL_error, (byte) 18));
    }
}
