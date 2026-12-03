package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class yw1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;
    public final boolean c;

    public yw1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = z;
    }

    @Override
    public final void run() {
        ua7 ua7Var;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.Y7;
                chatActivityEnterView.d2(z);
                return;
            case 1:
                int i2 = ChatActivityEnterView.Y7;
                if (!z) {
                    chatActivityEnterView.i2.setVisibility(8);
                    return;
                }
                return;
            case 2:
                int i3 = ChatActivityEnterView.Y7;
                if (!z) {
                    chatActivityEnterView.j2.setVisibility(8);
                    return;
                }
                return;
            default:
                int i4 = ChatActivityEnterView.Y7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                pw1 pw1Var = chatActivityEnterView2.q6;
                chatActivityEnterView2.N0 = System.currentTimeMillis();
                boolean E1 = chatActivityEnterView2.E1(false, 0, 0, 0L, true);
                if (!z && (ua7Var = chatActivityEnterView2.M0) != null) {
                    ua7Var.f(!E1);
                    chatActivityEnterView2.M0 = null;
                    return;
                }
                chatActivityEnterView2.p6 = !E1;
                pl.r(pw1Var);
                pl.f3(pw1Var, 500L);
                return;
        }
    }
}
