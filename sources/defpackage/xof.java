package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xof extends AnimatorListenerAdapter {
    public final pd2 a;
    public final fb7 b;
    public final yof c;

    public xof(yof yofVar, pd2 pd2Var, fb7 fb7Var) {
        this.c = yofVar;
        this.a = pd2Var;
        this.b = fb7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        fb7 fb7Var = this.b;
        yof yofVar = this.c;
        ((ArrayList) fb7Var.c).remove(yofVar);
        fb7Var.a();
        ((ViewGroup) fb7Var.d).invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = yofVar.g;
        if (recordCircle != null) {
            recordCircle.R = false;
        }
    }
}
