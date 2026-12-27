package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xba extends yba {
    public final TLRPC.Chat b;

    public xba(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override
    public final String a() {
        return qo6.M0(2131754814, null);
    }

    @Override
    public final String b() {
        return this.b.title;
    }

    @Override
    public final void c(e eVar) {
        eVar.presentFragment(rx1.ra(-this.b.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        je0 je0Var = new je0((krd) null);
        TLRPC.Chat chat = this.b;
        je0Var.p(chat);
        imageReceiver.T(chat, je0Var, null);
    }
}
