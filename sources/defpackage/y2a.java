package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class y2a extends z2a {
    public final TLRPC.Chat b;

    public y2a(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override
    public final String a() {
        return hi6.M0(2131754814, null);
    }

    @Override
    public final String b() {
        return this.b.title;
    }

    @Override
    public final void c(e eVar) {
        eVar.presentFragment(gw1.da(-this.b.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        ad0 ad0Var = new ad0((yxb) null);
        TLRPC.Chat chat = this.b;
        ad0Var.p(chat);
        imageReceiver.U(chat, ad0Var, null);
    }
}
