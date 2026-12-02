package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class zw1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final fk5 c;

    public zw1(ChatActivityEnterView chatActivityEnterView, fk5 fk5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = fk5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fk5 fk5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.Y7;
                ol.C2(fk5Var);
                if (chatActivityEnterView.H6 == fk5Var) {
                    chatActivityEnterView.H6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.Y7;
                chatActivityEnterView.removeView(fk5Var);
                return;
        }
    }
}
