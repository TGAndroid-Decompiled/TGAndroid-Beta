package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class y1a extends z1a {
    public final TLRPC.Chat b;

    public y1a(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override
    public final String a() {
        return kh6.M0(2131754814, null);
    }

    @Override
    public final String b() {
        return this.b.title;
    }

    @Override
    public final void c(e eVar) {
        eVar.presentFragment(kw1.ga(-this.b.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        zc0 zc0Var = new zc0((iwb) null);
        TLRPC.Chat chat = this.b;
        zc0Var.p(chat);
        imageReceiver.U(chat, zc0Var, null);
    }
}
