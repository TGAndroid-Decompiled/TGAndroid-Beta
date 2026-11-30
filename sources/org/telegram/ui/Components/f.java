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
        l99 l99Var = chatActivityEnterView.i1;
        if (l99Var != null && l99Var.S0 != null) {
            chatActivityEnterView.A5 = new gy1(this, animator, (byte) 2);
            return;
        }
        pkc pkcVar = chatActivityEnterView.g1;
        if (pkcVar != null) {
            pkcVar.setVisibility(8);
        }
        l99 l99Var2 = chatActivityEnterView.i1;
        if (l99Var2 != null) {
            l99Var2.setVisibility(8);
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
