package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class zw1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final ek5 c;

    public zw1(ChatActivityEnterView chatActivityEnterView, ek5 ek5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ek5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ek5 ek5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.Y7;
                ol.C2(ek5Var);
                if (chatActivityEnterView.H6 == ek5Var) {
                    chatActivityEnterView.H6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.Y7;
                chatActivityEnterView.removeView(ek5Var);
                return;
        }
    }
}
