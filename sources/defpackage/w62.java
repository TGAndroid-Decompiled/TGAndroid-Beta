package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class w62 implements CameraView.CameraViewDelegate {
    public final ChatAttachAlertPhotoLayout a;

    public w62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void onCameraInit() {
        int i;
        float f;
        int i2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        ImageView imageView = chatAttachAlertPhotoLayout.D0;
        ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
        c72 c72Var = chatAttachAlertPhotoLayout.e0;
        if (c72Var != null && c72Var.getCameraSession() != null) {
            String currentFlashMode = chatAttachAlertPhotoLayout.e0.getCameraSession().getCurrentFlashMode();
            String nextFlashMode = chatAttachAlertPhotoLayout.e0.getCameraSession().getNextFlashMode();
            if (currentFlashMode != null && nextFlashMode != null) {
                int i3 = 4;
                if (currentFlashMode.equals(nextFlashMode)) {
                    for (int i4 = 0; i4 < 2; i4++) {
                        imageViewArr[i4].setVisibility(4);
                        imageViewArr[i4].setAlpha(0.0f);
                        imageViewArr[i4].setTranslationY(0.0f);
                    }
                } else {
                    ChatAttachAlertPhotoLayout.H0(imageViewArr[0], chatAttachAlertPhotoLayout.e0.getCameraSession().getCurrentFlashMode());
                    for (int i5 = 0; i5 < 2; i5++) {
                        ImageView imageView2 = imageViewArr[i5];
                        if (i5 == 0) {
                            i = 0;
                        } else {
                            i = 4;
                        }
                        imageView2.setVisibility(i);
                        ImageView imageView3 = imageViewArr[i5];
                        if (i5 == 0 && chatAttachAlertPhotoLayout.n0) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        imageView3.setAlpha(f);
                        imageViewArr[i5].setTranslationY(0.0f);
                    }
                }
                if (chatAttachAlertPhotoLayout.e0.isFrontface()) {
                    i2 = 2131230932;
                } else {
                    i2 = 2131230933;
                }
                imageView.setImageResource(i2);
                if (chatAttachAlertPhotoLayout.e0.hasFrontFaceCamera()) {
                    i3 = 0;
                }
                imageView.setVisibility(i3);
                if (!chatAttachAlertPhotoLayout.n0) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    chatAttachAlertPhotoLayout.d0 = animatorSet;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.e0, View.ALPHA, 0.0f, 1.0f));
                    chatAttachAlertPhotoLayout.d0.setDuration(180L);
                    chatAttachAlertPhotoLayout.d0.addListener(new z81(this, (byte) 18));
                    chatAttachAlertPhotoLayout.d0.start();
                }
            }
        }
    }
}
