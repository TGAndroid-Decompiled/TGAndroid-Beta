package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xw1 implements View.OnLongClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public xw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.X7;
                return chatActivityEnterView.k1(view);
            default:
                int i2 = ChatActivityEnterView.X7;
                iy1 iy1Var = chatActivityEnterView.F0;
                if (iy1Var != null && iy1Var.length() > 0) {
                    return chatActivityEnterView.k1(view);
                }
                return false;
        }
    }
}
