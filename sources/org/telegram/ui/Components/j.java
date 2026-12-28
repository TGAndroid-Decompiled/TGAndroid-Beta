package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class j extends AnimatorListenerAdapter {
    public final byte a;
    public final ChatActivityEnterView b;

    public j(ChatActivityEnterView chatActivityEnterView, int i) {
        this.b = chatActivityEnterView;
        this.a = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        if (animator.equals(chatActivityEnterView.l3)) {
            byte b = this.a;
            if (b != 3 && chatActivityEnterView.I0 != null && !nm.E1()) {
                chatActivityEnterView.I0.requestFocus();
            }
            chatActivityEnterView.H();
            if (b != 3) {
                l lVar = chatActivityEnterView.G2;
                if (lVar != null) {
                    lVar.setVisibility(8);
                }
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.i();
                }
            }
        }
    }
}
