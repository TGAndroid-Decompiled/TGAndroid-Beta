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
        if (lVar != null && xwa.M < 3) {
            ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
            chatActivityEnterView2.V4 = true;
            chatActivityEnterView2.W4 = System.currentTimeMillis();
        }
        u02 u02Var = chatActivityEnterView.I0;
        if (u02Var != null) {
            if (!chatActivityEnterView.l0()) {
                f = 0.0f;
            }
            u02Var.setAlpha(f);
        }
        if (this.a) {
            pm9 pm9Var = chatActivityEnterView.l1;
            if (pm9Var != null) {
                pm9Var.setVisibility(8);
            }
            rz1 rz1Var = chatActivityEnterView.i1;
            if (rz1Var != null) {
                rz1Var.setVisibility(8);
            }
            chatActivityEnterView.d1();
        }
    }
}
