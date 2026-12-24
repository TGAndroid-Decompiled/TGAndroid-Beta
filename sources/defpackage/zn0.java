package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class zn0 implements Runnable {
    public final byte a = 1;
    public final TLRPC.Chat b;

    public zn0(o6b o6bVar, TLRPC.Chat chat) {
        this.b = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    LaunchActivity.R().showAsSheet(new sp0(-chat.id), obj);
                    return;
                }
                return;
            default:
                o6b.h2(pdb.e0(chat, true));
                return;
        }
    }

    public zn0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
