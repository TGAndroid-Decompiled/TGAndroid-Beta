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
        pn9 pn9Var = chatActivityEnterView.l1;
        if (pn9Var != null && pn9Var.V0 != null) {
            chatActivityEnterView.D5 = new c12(this, animator, (byte) 3);
            return;
        }
        h02 h02Var = chatActivityEnterView.j1;
        if (h02Var != null) {
            h02Var.setVisibility(8);
        }
        pn9 pn9Var2 = chatActivityEnterView.l1;
        if (pn9Var2 != null) {
            pn9Var2.setVisibility(8);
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
