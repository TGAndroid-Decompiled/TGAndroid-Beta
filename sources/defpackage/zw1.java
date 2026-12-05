package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class zw1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final ok5 c;

    public zw1(ChatActivityEnterView chatActivityEnterView, ok5 ok5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ok5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ok5 ok5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.Y7;
                pl.D2(ok5Var);
                if (chatActivityEnterView.H6 == ok5Var) {
                    chatActivityEnterView.H6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.Y7;
                chatActivityEnterView.removeView(ok5Var);
                return;
        }
    }
}
