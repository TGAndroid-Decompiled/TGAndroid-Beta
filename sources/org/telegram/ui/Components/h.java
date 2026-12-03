package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h extends AnimatorListenerAdapter {
    public final boolean a;
    public final ChatActivityEnterView b;

    public h(ChatActivityEnterView chatActivityEnterView, boolean z) {
        this.b = chatActivityEnterView;
        this.a = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        if (animator.equals(chatActivityEnterView.i3)) {
            chatActivityEnterView.i3 = null;
        }
        chatActivityEnterView.X0();
        float f = 1.0f;
        chatActivityEnterView.Z1.setAlpha(1.0f);
        chatActivityEnterView.Z1.setTranslationX(0.0f);
        l lVar = chatActivityEnterView.D2;
        if (lVar != null && mka.M < 3) {
            ChatActivityEnterView chatActivityEnterView2 = lVar.W0;
            chatActivityEnterView2.S4 = true;
            chatActivityEnterView2.T4 = System.currentTimeMillis();
        }
        wy1 wy1Var = chatActivityEnterView.F0;
        if (wy1Var != null) {
            if (!chatActivityEnterView.k0()) {
                f = 0.0f;
            }
            wy1Var.setAlpha(f);
        }
        if (this.a) {
            gb9 gb9Var = chatActivityEnterView.i1;
            if (gb9Var != null) {
                gb9Var.setVisibility(8);
            }
            ux1 ux1Var = chatActivityEnterView.f1;
            if (ux1Var != null) {
                ux1Var.setVisibility(8);
            }
            chatActivityEnterView.X0();
        }
    }
}
