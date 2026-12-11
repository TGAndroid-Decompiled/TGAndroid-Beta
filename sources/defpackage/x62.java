package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class x62 extends AnimatorListenerAdapter {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public x62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                ImageView imageView = chatAttachAlertPhotoLayout.D0;
                i72 i72Var = chatAttachAlertPhotoLayout.e0;
                if (i72Var != null && i72Var.isFrontface()) {
                    i = 2131230932;
                } else {
                    i = 2131230933;
                }
                imageView.setImageResource(i);
                ObjectAnimator.ofFloat(imageView, View.SCALE_X, 1.0f).setDuration(100L).start();
                return;
            case 1:
                chatAttachAlertPhotoLayout.y0 = null;
                return;
            case 2:
                chatAttachAlertPhotoLayout.u1.e();
                chatAttachAlertPhotoLayout.p0 = false;
                i72 i72Var2 = chatAttachAlertPhotoLayout.e0;
                if (i72Var2 != null) {
                    i72Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.e0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.n0) {
                    chatAttachAlertPhotoLayout.d.d3.h0();
                }
                i72 i72Var3 = chatAttachAlertPhotoLayout.e0;
                if (i72Var3 != null) {
                    i72Var3.setSystemUiVisibility(1028);
                }
                y62 y62Var = chatAttachAlertPhotoLayout.Q;
                if (y62Var != null) {
                    y62Var.invalidate();
                    return;
                }
                return;
            default:
                ocd ocdVar = chatAttachAlertPhotoLayout.x0;
                chatAttachAlertPhotoLayout.u1.e();
                chatAttachAlertPhotoLayout.B1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.p0 = false;
                y62 y62Var2 = chatAttachAlertPhotoLayout.Q;
                if (y62Var2 != null) {
                    y62Var2.invalidate();
                }
                i72 i72Var4 = chatAttachAlertPhotoLayout.e0;
                if (i72Var4 != null) {
                    i72Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.e0.invalidate();
                }
                chatAttachAlertPhotoLayout.n0 = false;
                jd jdVar = chatAttachAlertPhotoLayout.v0;
                if (jdVar != null) {
                    jdVar.setVisibility(8);
                }
                if (ocdVar != null) {
                    ocdVar.setVisibility(8);
                    ocdVar.setTag(null);
                }
                y62 y62Var3 = chatAttachAlertPhotoLayout.K;
                if (y62Var3 != null) {
                    y62Var3.setVisibility(8);
                }
                i72 i72Var5 = chatAttachAlertPhotoLayout.e0;
                if (i72Var5 != null) {
                    i72Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.e0.setSystemUiVisibility(1024);
                    return;
                }
                return;
        }
    }
}
