package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xy8 implements RequestDelegate {
    public final byte a;
    public final zy8 b;

    public xy8(zy8 zy8Var, byte b) {
        this.a = b;
        this.b = zy8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zy8 zy8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                zy8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new xy8(zy8Var, (byte) 1));
                return;
            default:
                zy8Var.c.getMessagesController().a3(true);
                return;
        }
    }
}
