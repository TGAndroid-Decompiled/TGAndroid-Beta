package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vu8 implements RequestDelegate {
    public final byte a;
    public final xu8 b;

    public vu8(xu8 xu8Var, byte b) {
        this.a = b;
        this.b = xu8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        xu8 xu8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                xu8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new vu8(xu8Var, (byte) 1));
                return;
            default:
                xu8Var.c.getMessagesController().a3(true);
                return;
        }
    }
}
