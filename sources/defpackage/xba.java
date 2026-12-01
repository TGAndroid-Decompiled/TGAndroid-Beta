package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xba implements RequestDelegate {
    public final TLRPC.TL_messages_initHistoryImport a;
    public final bca b;

    public xba(bca bcaVar, TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport) {
        this.b = bcaVar;
        this.a = tL_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new au8((Object) this, tLObject, (Object) this.a, tL_error, (byte) 18));
    }
}
