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
        chatActivityEnterView.Y0();
        float f = 1.0f;
        chatActivityEnterView.Z1.setAlpha(1.0f);
        chatActivityEnterView.Z1.setTranslationX(0.0f);
        l lVar = chatActivityEnterView.D2;
        if (lVar != null && hqa.M < 3) {
            ChatActivityEnterView chatActivityEnterView2 = lVar.W0;
            chatActivityEnterView2.S4 = true;
            chatActivityEnterView2.T4 = System.currentTimeMillis();
        }
        ty1 ty1Var = chatActivityEnterView.F0;
        if (ty1Var != null) {
            if (!chatActivityEnterView.k0()) {
                f = 0.0f;
            }
            ty1Var.setAlpha(f);
        }
        if (this.a) {
            vg9 vg9Var = chatActivityEnterView.i1;
            if (vg9Var != null) {
                vg9Var.setVisibility(8);
            }
            sx1 sx1Var = chatActivityEnterView.f1;
            if (sx1Var != null) {
                sx1Var.setVisibility(8);
            }
            chatActivityEnterView.Y0();
        }
    }
}
