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
        ma9 ma9Var = chatActivityEnterView.l1;
        if (ma9Var != null && ma9Var.V0 != null) {
            chatActivityEnterView.D5 = new ay1(this, animator, (byte) 3);
            return;
        }
        fx1 fx1Var = chatActivityEnterView.j1;
        if (fx1Var != null) {
            fx1Var.setVisibility(8);
        }
        ma9 ma9Var2 = chatActivityEnterView.l1;
        if (ma9Var2 != null) {
            ma9Var2.setVisibility(8);
        }
        chatActivityEnterView.g5 = 0.0f;
        chatActivityEnterView.e1();
        chatActivityEnterView.U0();
        ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }
}
