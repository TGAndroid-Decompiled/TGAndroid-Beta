package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class xx1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final boolean c;

    public xx1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = z;
    }

    @Override
    public final void run() {
        ui7 ui7Var;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.j9;
                chatActivityEnterView.g2(z);
                return;
            case 1:
                float f2 = ChatActivityEnterView.j9;
                if (!z) {
                    chatActivityEnterView.l2.setVisibility(8);
                    return;
                }
                return;
            case 2:
                float f3 = ChatActivityEnterView.j9;
                if (!z) {
                    chatActivityEnterView.m2.setVisibility(8);
                    return;
                }
                return;
            default:
                float f4 = ChatActivityEnterView.j9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                ox1 ox1Var = chatActivityEnterView2.r6;
                chatActivityEnterView2.Q0 = System.currentTimeMillis();
                boolean H1 = chatActivityEnterView2.H1(false, 0, 0, 0L, true);
                if (!z && (ui7Var = chatActivityEnterView2.P0) != null) {
                    ui7Var.f(!H1);
                    chatActivityEnterView2.P0 = null;
                    return;
                }
                chatActivityEnterView2.q6 = !H1;
                cm.r(ox1Var);
                cm.g3(ox1Var, 500L);
                return;
        }
    }
}
