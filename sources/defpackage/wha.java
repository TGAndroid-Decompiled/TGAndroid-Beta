package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.ui.ActionBar.e;
public final class wha implements Runnable {
    public final byte a;
    public final pia b;
    public final TLRPC.TL_error c;
    public final e d;
    public final TLMethod_messages_editMessage e;

    public wha(pia piaVar, TLRPC.TL_error tL_error, e eVar, TLMethod_messages_editMessage tLMethod_messages_editMessage, byte b) {
        this.a = b;
        this.b = piaVar;
        this.c = tL_error;
        this.d = eVar;
        this.e = tLMethod_messages_editMessage;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLMethod_messages_editMessage tLMethod_messages_editMessage = this.e;
        e eVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                dk.c0(piaVar.currentAccount, tL_error, eVar, tLMethod_messages_editMessage, new Object[0]);
                return;
            default:
                dk.c0(piaVar.currentAccount, tL_error, eVar, tLMethod_messages_editMessage, new Object[0]);
                return;
        }
    }
}
