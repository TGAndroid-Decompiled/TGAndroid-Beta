package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class zw1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final in5 c;

    public zw1(ChatActivityEnterView chatActivityEnterView, in5 in5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = in5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        in5 in5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.V7;
                bm.F2(in5Var);
                if (chatActivityEnterView.F6 == in5Var) {
                    chatActivityEnterView.F6 = null;
                    return;
                }
                return;
            default:
                int i2 = ChatActivityEnterView.V7;
                chatActivityEnterView.removeView(in5Var);
                return;
        }
    }
}
