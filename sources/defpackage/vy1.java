package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class vy1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final ns5 c;

    public vy1(ChatActivityEnterView chatActivityEnterView, ns5 ns5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ns5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ns5 ns5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                an.F2(ns5Var);
                if (chatActivityEnterView.I6 == ns5Var) {
                    chatActivityEnterView.I6 = null;
                    return;
                }
                return;
            default:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.removeView(ns5Var);
                return;
        }
    }
}
