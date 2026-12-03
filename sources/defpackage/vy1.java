package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class vy1 implements ac9 {
    public final ChatActivityEnterView a;

    public vy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void c(int i, View view) {
        if (view instanceof aq0) {
            String command = ((aq0) view).getCommand();
            if (!TextUtils.isEmpty(command)) {
                ChatActivityEnterView chatActivityEnterView = this.a;
                if (chatActivityEnterView.c()) {
                    rj.I(chatActivityEnterView.D3, chatActivityEnterView.F3, new g11(this, command, (byte) 21), chatActivityEnterView.K4);
                    return;
                }
                cw1 cw1Var = chatActivityEnterView.E3;
                if (cw1Var == null || !cw1Var.q5(view)) {
                    rj.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new uy1(this, command, (byte) 0));
                }
            }
        }
    }
}
