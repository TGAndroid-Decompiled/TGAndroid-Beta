package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class vx1 implements kb9 {
    public final ChatActivityEnterView a;

    public vx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean c(int i, View view) {
        if (view instanceof np0) {
            ChatActivityEnterView chatActivityEnterView = this.a;
            chatActivityEnterView.setFieldText(((np0) view).getCommand() + " ");
            chatActivityEnterView.n0.c();
            return true;
        }
        return false;
    }
}
