package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class xj3 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final nu7 c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public xj3(am3 am3Var, ce ceVar, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.c = am3Var;
        this.d = ceVar;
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
        nu7 nu7Var = this.c;
        switch (b) {
            case 0:
                am.f3(new mj3((am3) nu7Var, (ce) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLRPC.TL_messages_checkHistoryImportPeer) obj));
                return;
            case 1:
                li7 li7Var = (li7) nu7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = (TLRPC.TL_messages_editChatAdmin) tLObject2;
                wh7 wh7Var = (wh7) obj;
                if (tL_error == null) {
                    am.g3(new cg7(li7Var, this.b, runnable, (byte) 0), 1000L);
                    return;
                }
                am.f3(new bf7(li7Var, tL_error, eVar, tL_messages_editChatAdmin, (byte) 3));
                if (wh7Var != null) {
                    am.f3(new dg7(wh7Var, tL_error, (byte) 0));
                    return;
                }
                return;
            default:
                d3b d3bVar = (d3b) nu7Var;
                d3bVar.getClass();
                am.f3(new mj3(d3bVar, (u11) obj3, (ce) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                return;
        }
    }

    public xj3(li7 li7Var, long j, Runnable runnable, e eVar, TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin, wh7 wh7Var) {
        this.c = li7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tL_messages_editChatAdmin;
        this.g = wh7Var;
    }

    public xj3(d3b d3bVar, u11 u11Var, ce ceVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = d3bVar;
        this.e = u11Var;
        this.d = ceVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
