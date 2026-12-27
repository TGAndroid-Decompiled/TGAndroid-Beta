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
        chatActivityEnterView.d1();
        float f = 1.0f;
        chatActivityEnterView.c2.setAlpha(1.0f);
        chatActivityEnterView.c2.setTranslationX(0.0f);
        l lVar = chatActivityEnterView.G2;
        if (lVar != null && pxa.M < 3) {
            ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
            chatActivityEnterView2.V4 = true;
            chatActivityEnterView2.W4 = System.currentTimeMillis();
        }
        p02 p02Var = chatActivityEnterView.I0;
        if (p02Var != null) {
            if (!chatActivityEnterView.m0()) {
                f = 0.0f;
            }
            p02Var.setAlpha(f);
        }
        if (this.a) {
            jn9 jn9Var = chatActivityEnterView.l1;
            if (jn9Var != null) {
                jn9Var.setVisibility(8);
            }
            mz1 mz1Var = chatActivityEnterView.i1;
            if (mz1Var != null) {
                mz1Var.setVisibility(8);
            }
            chatActivityEnterView.d1();
        }
    }
}
