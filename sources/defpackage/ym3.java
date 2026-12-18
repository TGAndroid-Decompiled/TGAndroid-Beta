package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class ym3 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final r18 c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public ym3(bp3 bp3Var, ee eeVar, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.c = bp3Var;
        this.d = eeVar;
        this.e = user;
        this.f = chat;
        this.b = j;
        this.g = tL_messages_checkHistoryImportPeer;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        TLObject tLObject2 = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                cm.f3(new nm3((bp3) r18Var, (ee) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLRPC.TL_messages_checkHistoryImportPeer) obj));
                return;
            case 1:
                ep7 ep7Var = (ep7) r18Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = (TLRPC.TL_messages_editChatAdmin) tLObject2;
                qo7 qo7Var = (qo7) obj;
                if (tL_error == null) {
                    cm.g3(new um7(ep7Var, this.b, runnable, (byte) 0), 1000L);
                    return;
                }
                cm.f3(new tl7(ep7Var, tL_error, eVar, tL_messages_editChatAdmin, (byte) 3));
                if (qo7Var != null) {
                    cm.f3(new vm7(qo7Var, tL_error, (byte) 0));
                    return;
                }
                return;
            default:
                pcb pcbVar = (pcb) r18Var;
                pcbVar.getClass();
                cm.f3(new nm3(pcbVar, (k21) obj3, (ee) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                return;
        }
    }

    public ym3(ep7 ep7Var, long j, Runnable runnable, e eVar, TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin, qo7 qo7Var) {
        this.c = ep7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tL_messages_editChatAdmin;
        this.g = qo7Var;
    }

    public ym3(pcb pcbVar, k21 k21Var, ee eeVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = pcbVar;
        this.e = k21Var;
        this.d = eeVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
