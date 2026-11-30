package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xaa implements RequestDelegate {
    public final TLRPC.TL_messages_initHistoryImport a;
    public final bba b;

    public xaa(bba bbaVar, TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport) {
        this.b = bbaVar;
        this.a = tL_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hl.d3(new at8((Object) this, tLObject, (Object) this.a, tL_error, (byte) 18));
    }
}
