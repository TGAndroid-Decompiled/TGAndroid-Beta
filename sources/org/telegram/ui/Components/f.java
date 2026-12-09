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
        be9 be9Var = chatActivityEnterView.i1;
        if (be9Var != null && be9Var.S0 != null) {
            chatActivityEnterView.A5 = new kz1(this, animator, (byte) 3);
            return;
        }
        jpc jpcVar = chatActivityEnterView.g1;
        if (jpcVar != null) {
            jpcVar.setVisibility(8);
        }
        be9 be9Var2 = chatActivityEnterView.i1;
        if (be9Var2 != null) {
            be9Var2.setVisibility(8);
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
