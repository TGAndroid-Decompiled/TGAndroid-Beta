package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vy9 extends wy9 {
    public final TLRPC.Chat b;

    public vy9(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override
    public final String a() {
        return ue6.M0(2131754814, null);
    }

    @Override
    public final String b() {
        return this.b.title;
    }

    @Override
    public final void c(e eVar) {
        eVar.presentFragment(ov1.ga(-this.b.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        bc0 bc0Var = new bc0((atb) null);
        TLRPC.Chat chat = this.b;
        bc0Var.p(chat);
        imageReceiver.U(chat, bc0Var, null);
    }
}
