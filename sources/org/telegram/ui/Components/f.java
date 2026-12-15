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
        ue9 ue9Var = chatActivityEnterView.i1;
        if (ue9Var != null && ue9Var.S0 != null) {
            chatActivityEnterView.A5 = new kz1(this, animator, (byte) 1);
            return;
        }
        sqc sqcVar = chatActivityEnterView.g1;
        if (sqcVar != null) {
            sqcVar.setVisibility(8);
        }
        ue9 ue9Var2 = chatActivityEnterView.i1;
        if (ue9Var2 != null) {
            ue9Var2.setVisibility(8);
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
