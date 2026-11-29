package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class vw1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final boolean c;

    public vw1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = z;
    }

    @Override
    public final void run() {
        r87 r87Var;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.f8;
                chatActivityEnterView.g2(z);
                return;
            case 1:
                int i2 = ChatActivityEnterView.f8;
                if (!z) {
                    chatActivityEnterView.i2.setVisibility(8);
                    return;
                }
                return;
            case 2:
                int i3 = ChatActivityEnterView.f8;
                if (!z) {
                    chatActivityEnterView.j2.setVisibility(8);
                    return;
                }
                return;
            default:
                int i4 = ChatActivityEnterView.f8;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                ow1 ow1Var = chatActivityEnterView2.p6;
                chatActivityEnterView2.N0 = System.currentTimeMillis();
                boolean H1 = chatActivityEnterView2.H1(false, 0, 0, 0L, true);
                if (!z && (r87Var = chatActivityEnterView2.M0) != null) {
                    r87Var.f(!H1);
                    chatActivityEnterView2.M0 = null;
                    return;
                }
                chatActivityEnterView2.o6 = !H1;
                hm.r(ow1Var);
                hm.d3(ow1Var, 500L);
                return;
        }
    }
}
