package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;
public final class zd extends AnimatorListenerAdapter {
    public final byte a;
    public final ce b;

    public zd(ce ceVar, byte b) {
        this.a = b;
        this.b = ceVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ce ceVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = ceVar.y1;
                if (onShowListener != null) {
                    onShowListener.onShow(ceVar);
                    return;
                }
                return;
            default:
                ceVar.w().removeView(ceVar.v1);
                DialogInterface.OnDismissListener onDismissListener = ceVar.z1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(ceVar);
                    return;
                }
                return;
        }
    }
}
