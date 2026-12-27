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
        jn9 jn9Var = chatActivityEnterView.l1;
        if (jn9Var != null && jn9Var.V0 != null) {
            chatActivityEnterView.D5 = new v02(this, animator, (byte) 3);
            return;
        }
        a02 a02Var = chatActivityEnterView.j1;
        if (a02Var != null) {
            a02Var.setVisibility(8);
        }
        jn9 jn9Var2 = chatActivityEnterView.l1;
        if (jn9Var2 != null) {
            jn9Var2.setVisibility(8);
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
