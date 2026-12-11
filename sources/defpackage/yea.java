package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yea implements RequestDelegate {
    public final TLRPC.TL_messages_startHistoryImport a;
    public final zea b;

    public yea(zea zeaVar, TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport) {
        this.b = zeaVar;
        this.a = tL_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        am.f3(new ep9(this, tL_error, this.a, (byte) 16));
    }
}
