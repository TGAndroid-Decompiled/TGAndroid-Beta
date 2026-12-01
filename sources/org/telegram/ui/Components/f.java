package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class f extends AnimatorListenerAdapter {
    public final ChatActivityEnterView a;

    public f(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        oa9 oa9Var = chatActivityEnterView.i1;
        if (oa9Var != null && oa9Var.S0 != null) {
            chatActivityEnterView.A5 = new sy1(this, animator, (byte) 2);
            return;
        }
        ylc ylcVar = chatActivityEnterView.g1;
        if (ylcVar != null) {
            ylcVar.setVisibility(8);
        }
        oa9 oa9Var2 = chatActivityEnterView.i1;
        if (oa9Var2 != null) {
            oa9Var2.setVisibility(8);
        }
        chatActivityEnterView.d5 = 0.0f;
        chatActivityEnterView.Y0();
        chatActivityEnterView.Q0();
        ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }
}
