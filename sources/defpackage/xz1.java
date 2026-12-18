package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xz1 implements pm9 {
    public final ChatActivityEnterView a;

    public xz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void d(int i, View view) {
        if (view instanceof br0) {
            String command = ((br0) view).getCommand();
            if (!TextUtils.isEmpty(command)) {
                ChatActivityEnterView chatActivityEnterView = this.a;
                if (chatActivityEnterView.d()) {
                    ek.I(chatActivityEnterView.G3, chatActivityEnterView.I3, new g21(this, command, (byte) 21), chatActivityEnterView.N4);
                    return;
                }
                zw1 zw1Var = chatActivityEnterView.H3;
                if (zw1Var == null || !zw1Var.w5(view)) {
                    ek.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new py1(this, command, (byte) 1));
                }
            }
        }
    }
}
