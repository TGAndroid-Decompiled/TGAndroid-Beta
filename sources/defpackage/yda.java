package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yda implements RequestDelegate {
    public final TLRPC.TL_messages_initHistoryImport a;
    public final bea b;

    public yda(bea beaVar, TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport) {
        this.b = beaVar;
        this.a = tL_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new bw8(this, tLObject, this.a, tL_error, (byte) 18));
    }
}
