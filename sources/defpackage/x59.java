package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class x59 implements RequestDelegate {
    public final byte a;
    public final z59 b;

    public x59(z59 z59Var, byte b) {
        this.a = b;
        this.b = z59Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        z59 z59Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                z59Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new x59(z59Var, (byte) 1));
                return;
            default:
                z59Var.c.getMessagesController().a3(true);
                return;
        }
    }
}
