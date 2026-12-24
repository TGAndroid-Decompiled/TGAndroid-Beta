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
        if (lVar != null && yxa.M < 3) {
            ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
            chatActivityEnterView2.V4 = true;
            chatActivityEnterView2.W4 = System.currentTimeMillis();
        }
        w02 w02Var = chatActivityEnterView.I0;
        if (w02Var != null) {
            if (!chatActivityEnterView.l0()) {
                f = 0.0f;
            }
            w02Var.setAlpha(f);
        }
        if (this.a) {
            pn9 pn9Var = chatActivityEnterView.l1;
            if (pn9Var != null) {
                pn9Var.setVisibility(8);
            }
            tz1 tz1Var = chatActivityEnterView.i1;
            if (tz1Var != null) {
                tz1Var.setVisibility(8);
            }
            chatActivityEnterView.d1();
        }
    }
}
