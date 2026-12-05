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
        oc9 oc9Var = chatActivityEnterView.i1;
        if (oc9Var != null && oc9Var.S0 != null) {
            chatActivityEnterView.A5 = new fz1(this, animator, (byte) 2);
            return;
        }
        ioc iocVar = chatActivityEnterView.g1;
        if (iocVar != null) {
            iocVar.setVisibility(8);
        }
        oc9 oc9Var2 = chatActivityEnterView.i1;
        if (oc9Var2 != null) {
            oc9Var2.setVisibility(8);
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
