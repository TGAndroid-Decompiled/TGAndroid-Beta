package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class xi3 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final kp7 c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public xi3(bl3 bl3Var, ie ieVar, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.c = bl3Var;
        this.d = ieVar;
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
        kp7 kp7Var = this.c;
        switch (b) {
            case 0:
                hm.c3(new mi3((bl3) kp7Var, (ie) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLRPC.TL_messages_checkHistoryImportPeer) obj));
                return;
            case 1:
                ye7 ye7Var = (ye7) kp7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = (TLRPC.TL_messages_editChatAdmin) tLObject2;
                ke7 ke7Var = (ke7) obj;
                if (tL_error == null) {
                    hm.d3(new oc7(ye7Var, this.b, runnable, (byte) 1), 1000L);
                    return;
                }
                hm.c3(new rb7(ye7Var, tL_error, eVar, tL_messages_editChatAdmin, (byte) 3));
                if (ke7Var != null) {
                    hm.c3(new rc7(ke7Var, tL_error, (byte) 1));
                    return;
                }
                return;
            default:
                sxa sxaVar = (sxa) kp7Var;
                sxaVar.getClass();
                hm.c3(new mi3(sxaVar, (l11) obj3, (ie) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                return;
        }
    }

    public xi3(ye7 ye7Var, long j, Runnable runnable, e eVar, TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin, ke7 ke7Var) {
        this.c = ye7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tL_messages_editChatAdmin;
        this.g = ke7Var;
    }

    public xi3(sxa sxaVar, l11 l11Var, ie ieVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = sxaVar;
        this.e = l11Var;
        this.d = ieVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
