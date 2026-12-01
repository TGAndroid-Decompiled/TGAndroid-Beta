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
        if (lVar != null && vja.N < 3) {
            ChatActivityEnterView chatActivityEnterView2 = lVar.W0;
            chatActivityEnterView2.S4 = true;
            chatActivityEnterView2.T4 = System.currentTimeMillis();
        }
        iy1 iy1Var = chatActivityEnterView.F0;
        if (iy1Var != null) {
            if (!chatActivityEnterView.k0()) {
                f = 0.0f;
            }
            iy1Var.setAlpha(f);
        }
        if (this.a) {
            na9 na9Var = chatActivityEnterView.i1;
            if (na9Var != null) {
                na9Var.setVisibility(8);
            }
            gx1 gx1Var = chatActivityEnterView.f1;
            if (gx1Var != null) {
                gx1Var.setVisibility(8);
            }
            chatActivityEnterView.Y0();
        }
    }
}
