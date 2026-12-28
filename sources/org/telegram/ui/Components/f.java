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
        fe9 fe9Var = chatActivityEnterView.l1;
        if (fe9Var != null && fe9Var.V0 != null) {
            chatActivityEnterView.D5 = new az1(this, animator, (byte) 3);
            return;
        }
        fy1 fy1Var = chatActivityEnterView.j1;
        if (fy1Var != null) {
            fy1Var.setVisibility(8);
        }
        fe9 fe9Var2 = chatActivityEnterView.l1;
        if (fe9Var2 != null) {
            fe9Var2.setVisibility(8);
        }
        chatActivityEnterView.g5 = 0.0f;
        chatActivityEnterView.d1();
        chatActivityEnterView.T0();
        ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }
}
