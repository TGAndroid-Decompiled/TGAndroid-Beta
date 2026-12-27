package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import org.telegram.ui.SecretMediaViewer;
public final class zfa extends AnimatorListenerAdapter {
    public final byte a;
    public final SecretMediaViewer b;

    public zfa(SecretMediaViewer secretMediaViewer, byte b) {
        this.a = b;
        this.b = secretMediaViewer;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        SecretMediaViewer secretMediaViewer = this.b;
        switch (b) {
            case 0:
                Runnable runnable = secretMediaViewer.q0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.q0 = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet = secretMediaViewer.K;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    secretMediaViewer.J.setVisibility(8);
                    secretMediaViewer.K = null;
                    secretMediaViewer.c0.scrollTo(0, 0);
                    return;
                }
                return;
            case 2:
                Runnable runnable2 = secretMediaViewer.q0;
                if (runnable2 != null) {
                    runnable2.run();
                    secretMediaViewer.q0 = null;
                    return;
                }
                return;
            default:
                secretMediaViewer.M0 = null;
                secretMediaViewer.e.invalidate();
                return;
        }
    }
}
