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
        chatActivityEnterView.a1();
        float f = 1.0f;
        chatActivityEnterView.c2.setAlpha(1.0f);
        chatActivityEnterView.c2.setTranslationX(0.0f);
        l lVar = chatActivityEnterView.G2;
        if (lVar != null && hwa.N < 3) {
            ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
            chatActivityEnterView2.V4 = true;
            chatActivityEnterView2.W4 = System.currentTimeMillis();
        }
        yz1 yz1Var = chatActivityEnterView.I0;
        if (yz1Var != null) {
            if (!chatActivityEnterView.k0()) {
                f = 0.0f;
            }
            yz1Var.setAlpha(f);
        }
        if (this.a) {
            vl9 vl9Var = chatActivityEnterView.l1;
            if (vl9Var != null) {
                vl9Var.setVisibility(8);
            }
            vy1 vy1Var = chatActivityEnterView.i1;
            if (vy1Var != null) {
                vy1Var.setVisibility(8);
            }
            chatActivityEnterView.a1();
        }
    }
}
