package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class z9d extends AnimatorListenerAdapter {
    public final dg2 a;
    public final sg7 b;
    public final aad c;

    public z9d(aad aadVar, dg2 dg2Var, sg7 sg7Var) {
        this.c = aadVar;
        this.a = dg2Var;
        this.b = sg7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        sg7 sg7Var = this.b;
        ArrayList arrayList = sg7Var.a;
        aad aadVar = this.c;
        arrayList.remove(aadVar);
        sg7Var.a();
        sg7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = aadVar.g;
        if (recordCircle != null) {
            recordCircle.R = false;
        }
    }
}
