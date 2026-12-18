package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class z72 extends AnimatorListenerAdapter {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public z72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                ImageView imageView = chatAttachAlertPhotoLayout.G0;
                l82 l82Var = chatAttachAlertPhotoLayout.h0;
                if (l82Var != null && l82Var.isFrontface()) {
                    i = 2131230932;
                } else {
                    i = 2131230933;
                }
                imageView.setImageResource(i);
                ObjectAnimator.ofFloat(imageView, View.SCALE_X, 1.0f).setDuration(100L).start();
                return;
            case 1:
                chatAttachAlertPhotoLayout.B0 = null;
                return;
            case 2:
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.s0 = false;
                l82 l82Var2 = chatAttachAlertPhotoLayout.h0;
                if (l82Var2 != null) {
                    l82Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.q0) {
                    chatAttachAlertPhotoLayout.d.g3.s0();
                }
                l82 l82Var3 = chatAttachAlertPhotoLayout.h0;
                if (l82Var3 != null) {
                    l82Var3.setSystemUiVisibility(1028);
                }
                a82 a82Var = chatAttachAlertPhotoLayout.T;
                if (a82Var != null) {
                    a82Var.invalidate();
                    return;
                }
                return;
            default:
                fpd fpdVar = chatAttachAlertPhotoLayout.A0;
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.K1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.s0 = false;
                a82 a82Var2 = chatAttachAlertPhotoLayout.T;
                if (a82Var2 != null) {
                    a82Var2.invalidate();
                }
                l82 l82Var4 = chatAttachAlertPhotoLayout.h0;
                if (l82Var4 != null) {
                    l82Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                chatAttachAlertPhotoLayout.q0 = false;
                ld ldVar = chatAttachAlertPhotoLayout.y0;
                if (ldVar != null) {
                    ldVar.setVisibility(8);
                }
                if (fpdVar != null) {
                    fpdVar.setVisibility(8);
                    fpdVar.setTag(null);
                }
                a82 a82Var3 = chatAttachAlertPhotoLayout.N;
                if (a82Var3 != null) {
                    a82Var3.setVisibility(8);
                }
                l82 l82Var5 = chatAttachAlertPhotoLayout.h0;
                if (l82Var5 != null) {
                    l82Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.h0.setSystemUiVisibility(1024);
                    return;
                }
                return;
        }
    }
}
