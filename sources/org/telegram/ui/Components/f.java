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
        gb9 gb9Var = chatActivityEnterView.i1;
        if (gb9Var != null && gb9Var.S0 != null) {
            chatActivityEnterView.A5 = new gz1(this, animator, (byte) 2);
            return;
        }
        tmc tmcVar = chatActivityEnterView.g1;
        if (tmcVar != null) {
            tmcVar.setVisibility(8);
        }
        gb9 gb9Var2 = chatActivityEnterView.i1;
        if (gb9Var2 != null) {
            gb9Var2.setVisibility(8);
        }
        chatActivityEnterView.d5 = 0.0f;
        chatActivityEnterView.X0();
        chatActivityEnterView.P0();
        ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }
}
