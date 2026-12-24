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
        vg9 vg9Var = chatActivityEnterView.i1;
        if (vg9Var != null && vg9Var.S0 != null) {
            chatActivityEnterView.A5 = new dz1(this, animator, (byte) 1);
            return;
        }
        luc lucVar = chatActivityEnterView.g1;
        if (lucVar != null) {
            lucVar.setVisibility(8);
        }
        vg9 vg9Var2 = chatActivityEnterView.i1;
        if (vg9Var2 != null) {
            vg9Var2.setVisibility(8);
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
