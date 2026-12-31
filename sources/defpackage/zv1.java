package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class zv1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final wj5 c;

    public zv1(ChatActivityEnterView chatActivityEnterView, wj5 wj5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = wj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wj5 wj5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                pm.F2(wj5Var);
                if (chatActivityEnterView.I6 == wj5Var) {
                    chatActivityEnterView.I6 = null;
                    return;
                }
                return;
            default:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.removeView(wj5Var);
                return;
        }
    }
}
