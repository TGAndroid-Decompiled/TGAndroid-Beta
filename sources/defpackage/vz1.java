package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class vz1 implements Runnable {
    public final pa7 a;
    public final long b;
    public final TL_keyboard.KeyboardButtonProto c;
    public final pa7 d;
    public final TLRPC.User e;
    public final ChatActivityEnterView f;

    public vz1(ChatActivityEnterView chatActivityEnterView, pa7 pa7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, pa7 pa7Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = pa7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = pa7Var2;
        this.e = user;
    }

    @Override
    public final void run() {
        int i;
        long j7;
        String E1;
        ChatActivityEnterView chatActivityEnterView = this.f;
        kw1 kw1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.J() <= bm.M(20.0f) && !chatActivityEnterView.T0()) {
            if (kw1Var != null) {
                int i2 = chatActivityEnterView.R;
                long j = this.a.k.dialog_id;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
                String text = keyboardButtonProto.getText();
                String url = keyboardButtonProto.getUrl();
                boolean c = rpb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
                pa7 pa7Var = this.d;
                if (pa7Var != null) {
                    i = pa7Var.k.id;
                } else {
                    i = 0;
                }
                if (kw1Var == null) {
                    j7 = 0;
                } else {
                    j7 = kw1Var.j7();
                }
                n8d b = n8d.b(i2, j, this.b, text, url, c ? 1 : 0, i, j7, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
                    mq0 mq0Var = chatActivityEnterView.m0;
                    if (mq0Var != null) {
                        mq0Var.setOpened(false);
                        return;
                    }
                    return;
                }
                TLRPC.User user = this.e;
                if (user == null) {
                    E1 = null;
                } else {
                    E1 = xi7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
                }
                if (!TextUtils.isEmpty(E1)) {
                    xi7.s1(chatActivityEnterView.R);
                    xi7.g5(E1, kw1Var);
                    return;
                }
                fy0 fy0Var = new fy0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                fy0Var.m0 = chatActivityEnterView.D3;
                fy0Var.x(kw1Var, b);
                fy0Var.show();
                return;
            }
            return;
        }
        chatActivityEnterView.M0(false);
        bm.w1(chatActivityEnterView);
        bm.g3(this, 150L);
    }
}
