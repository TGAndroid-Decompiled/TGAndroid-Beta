package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xvc extends AnimatorListenerAdapter {
    public final qd2 a;
    public final l87 b;
    public final yvc c;

    public xvc(yvc yvcVar, qd2 qd2Var, l87 l87Var) {
        this.c = yvcVar;
        this.a = qd2Var;
        this.b = l87Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        l87 l87Var = this.b;
        ArrayList arrayList = l87Var.a;
        yvc yvcVar = this.c;
        arrayList.remove(yvcVar);
        l87Var.a();
        l87Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = yvcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
