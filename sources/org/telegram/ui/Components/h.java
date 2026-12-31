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
        if (animator.equals(chatActivityEnterView.l3)) {
            chatActivityEnterView.l3 = null;
        }
        chatActivityEnterView.e1();
        float f = 1.0f;
        chatActivityEnterView.c2.setAlpha(1.0f);
        chatActivityEnterView.c2.setTranslationX(0.0f);
        l lVar = chatActivityEnterView.G2;
        if (lVar != null && oia.M < 3) {
            ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
            chatActivityEnterView2.V4 = true;
            chatActivityEnterView2.W4 = System.currentTimeMillis();
        }
        ux1 ux1Var = chatActivityEnterView.I0;
        if (ux1Var != null) {
            if (!chatActivityEnterView.l0()) {
                f = 0.0f;
            }
            ux1Var.setAlpha(f);
        }
        if (this.a) {
            ma9 ma9Var = chatActivityEnterView.l1;
            if (ma9Var != null) {
                ma9Var.setVisibility(8);
            }
            rw1 rw1Var = chatActivityEnterView.i1;
            if (rw1Var != null) {
                rw1Var.setVisibility(8);
            }
            chatActivityEnterView.e1();
        }
    }
}
