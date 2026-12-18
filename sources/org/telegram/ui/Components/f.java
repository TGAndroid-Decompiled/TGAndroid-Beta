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
        vl9 vl9Var = chatActivityEnterView.l1;
        if (vl9Var != null && vl9Var.V0 != null) {
            chatActivityEnterView.D5 = new e02(this, animator, (byte) 2);
            return;
        }
        jz1 jz1Var = chatActivityEnterView.j1;
        if (jz1Var != null) {
            jz1Var.setVisibility(8);
        }
        vl9 vl9Var2 = chatActivityEnterView.l1;
        if (vl9Var2 != null) {
            vl9Var2.setVisibility(8);
        }
        chatActivityEnterView.g5 = 0.0f;
        chatActivityEnterView.a1();
        chatActivityEnterView.S0();
        ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }
}
