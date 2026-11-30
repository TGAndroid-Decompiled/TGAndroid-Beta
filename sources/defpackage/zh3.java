package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class zh3 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final ap7 c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public zh3(dk3 dk3Var, hd hdVar, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.c = dk3Var;
        this.d = hdVar;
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
        ap7 ap7Var = this.c;
        switch (b) {
            case 0:
                gl.d3(new nh3((dk3) ap7Var, (hd) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLRPC.TL_messages_checkHistoryImportPeer) obj));
                return;
            case 1:
                ce7 ce7Var = (ce7) ap7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = (TLRPC.TL_messages_editChatAdmin) tLObject2;
                od7 od7Var = (od7) obj;
                if (tL_error == null) {
                    gl.e3(new sb7(ce7Var, this.b, runnable, (byte) 1), 1000L);
                    return;
                }
                gl.d3(new va7(ce7Var, tL_error, eVar, tL_messages_editChatAdmin, (byte) 3));
                if (od7Var != null) {
                    gl.d3(new vb7(od7Var, tL_error, (byte) 1));
                    return;
                }
                return;
            default:
                kxa kxaVar = (kxa) ap7Var;
                kxaVar.getClass();
                gl.d3(new nh3(kxaVar, (m01) obj3, (hd) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                return;
        }
    }

    public zh3(ce7 ce7Var, long j, Runnable runnable, e eVar, TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin, od7 od7Var) {
        this.c = ce7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tL_messages_editChatAdmin;
        this.g = od7Var;
    }

    public zh3(kxa kxaVar, m01 m01Var, hd hdVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = kxaVar;
        this.e = m01Var;
        this.d = hdVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
