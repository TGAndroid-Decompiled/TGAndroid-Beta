package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class w82 extends AnimatorListenerAdapter {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public w82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                i92 i92Var = chatAttachAlertPhotoLayout.h0;
                if (i92Var != null && i92Var.isFrontface()) {
                    i = 2131230933;
                } else {
                    i = 2131230934;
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
                i92 i92Var2 = chatAttachAlertPhotoLayout.h0;
                if (i92Var2 != null) {
                    i92Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.q0) {
                    chatAttachAlertPhotoLayout.d.g3.k0();
                }
                i92 i92Var3 = chatAttachAlertPhotoLayout.h0;
                if (i92Var3 != null) {
                    i92Var3.setSystemUiVisibility(1028);
                }
                x82 x82Var = chatAttachAlertPhotoLayout.T;
                if (x82Var != null) {
                    x82Var.invalidate();
                    return;
                }
                return;
            default:
                urd urdVar = chatAttachAlertPhotoLayout.A0;
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.K1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.s0 = false;
                x82 x82Var2 = chatAttachAlertPhotoLayout.T;
                if (x82Var2 != null) {
                    x82Var2.invalidate();
                }
                i92 i92Var4 = chatAttachAlertPhotoLayout.h0;
                if (i92Var4 != null) {
                    i92Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                chatAttachAlertPhotoLayout.q0 = false;
                me meVar = chatAttachAlertPhotoLayout.y0;
                if (meVar != null) {
                    meVar.setVisibility(8);
                }
                if (urdVar != null) {
                    urdVar.setVisibility(8);
                    urdVar.setTag(null);
                }
                x82 x82Var3 = chatAttachAlertPhotoLayout.N;
                if (x82Var3 != null) {
                    x82Var3.setVisibility(8);
                }
                i92 i92Var5 = chatAttachAlertPhotoLayout.h0;
                if (i92Var5 != null) {
                    i92Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.h0.setSystemUiVisibility(1024);
                    return;
                }
                return;
        }
    }
}
