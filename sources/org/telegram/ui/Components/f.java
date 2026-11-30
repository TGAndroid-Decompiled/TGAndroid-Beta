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
        f89 f89Var = chatActivityEnterView.i1;
        if (f89Var != null && f89Var.S0 != null) {
            chatActivityEnterView.A5 = new gy1(this, animator, (byte) 2);
            return;
        }
        hjc hjcVar = chatActivityEnterView.g1;
        if (hjcVar != null) {
            hjcVar.setVisibility(8);
        }
        f89 f89Var2 = chatActivityEnterView.i1;
        if (f89Var2 != null) {
            f89Var2.setVisibility(8);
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
