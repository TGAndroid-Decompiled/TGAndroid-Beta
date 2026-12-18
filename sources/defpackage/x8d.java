package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class x8d extends AnimatorListenerAdapter {
    public final bf2 a;
    public final uf7 b;
    public final y8d c;

    public x8d(y8d y8dVar, bf2 bf2Var, uf7 uf7Var) {
        this.c = y8dVar;
        this.a = bf2Var;
        this.b = uf7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        uf7 uf7Var = this.b;
        ArrayList arrayList = uf7Var.a;
        y8d y8dVar = this.c;
        arrayList.remove(y8dVar);
        uf7Var.a();
        uf7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = y8dVar.g;
        if (recordCircle != null) {
            recordCircle.R = false;
        }
    }
}
