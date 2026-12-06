package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class zy1 implements qd9 {
    public final ChatActivityEnterView a;

    public zy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void d(int i, View view) {
        if (view instanceof fq0) {
            String command = ((fq0) view).getCommand();
            if (!TextUtils.isEmpty(command)) {
                ChatActivityEnterView chatActivityEnterView = this.a;
                if (chatActivityEnterView.c()) {
                    xj.I(chatActivityEnterView.D3, chatActivityEnterView.F3, new l11(this, command, (byte) 21), chatActivityEnterView.K4);
                    return;
                }
                gw1 gw1Var = chatActivityEnterView.E3;
                if (gw1Var == null || !gw1Var.q5(view)) {
                    xj.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new yy1(this, command, (byte) 0));
                }
            }
        }
    }
}
