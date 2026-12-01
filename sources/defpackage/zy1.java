package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class zy1 implements Runnable {
    public final a87 a;
    public final long b;
    public final TL_keyboard.KeyboardButtonProto c;
    public final a87 d;
    public final TLRPC.User e;
    public final ChatActivityEnterView f;

    public zy1(ChatActivityEnterView chatActivityEnterView, a87 a87Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, a87 a87Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = a87Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = a87Var2;
        this.e = user;
    }

    @Override
    public final void run() {
        int i;
        long i7;
        String E1;
        ChatActivityEnterView chatActivityEnterView = this.f;
        ov1 ov1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.Q() <= gl.M(20.0f) && !chatActivityEnterView.U0()) {
            if (ov1Var != null) {
                int i2 = chatActivityEnterView.R;
                long j = this.a.k.dialog_id;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
                String text = keyboardButtonProto.getText();
                String url = keyboardButtonProto.getUrl();
                boolean c = gmb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
                a87 a87Var = this.d;
                if (a87Var != null) {
                    i = a87Var.k.id;
                } else {
                    i = 0;
                }
                if (ov1Var == null) {
                    i7 = 0;
                } else {
                    i7 = ov1Var.i7();
                }
                x4d b = x4d.b(i2, j, this.b, text, url, c ? 1 : 0, i, i7, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
                    pp0 pp0Var = chatActivityEnterView.m0;
                    if (pp0Var != null) {
                        pp0Var.setOpened(false);
                        return;
                    }
                    return;
                }
                TLRPC.User user = this.e;
                if (user == null) {
                    E1 = null;
                } else {
                    E1 = fg7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
                }
                if (!TextUtils.isEmpty(E1)) {
                    fg7.s1(chatActivityEnterView.R);
                    fg7.f5(E1, ov1Var);
                    return;
                }
                ix0 ix0Var = new ix0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                ix0Var.m0 = chatActivityEnterView.D3;
                ix0Var.x(ov1Var, b);
                ix0Var.show();
                return;
            }
            return;
        }
        chatActivityEnterView.N0(false);
        gl.u1(chatActivityEnterView);
        gl.e3(this, 150L);
    }
}
