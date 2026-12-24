package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_dismissSuggestion;
public final class xb3 implements RequestDelegate {
    public final byte a;
    public final ac3 b;

    public xb3(ac3 ac3Var, byte b) {
        this.a = b;
        this.b = ac3Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ac3 ac3Var = this.b;
        switch (b) {
            case 0:
                TLMethod_help_dismissSuggestion tLMethod_help_dismissSuggestion = new TLMethod_help_dismissSuggestion();
                tLMethod_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tLMethod_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                ac3Var.getConnectionsManager().sendRequest(tLMethod_help_dismissSuggestion, new xb3(ac3Var, (byte) 1));
                return;
            default:
                ac3Var.getMessagesController().b3(true);
                return;
        }
    }
}
