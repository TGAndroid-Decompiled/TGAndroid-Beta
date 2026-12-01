package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class y98 implements zt5 {
    public final xa8 a;

    public y98(xa8 xa8Var) {
        this.a = xa8Var;
    }

    @Override
    public final void G(sr6 sr6Var, sjc sjcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        xa8 xa8Var = this.a;
        TL_stories.StoryItem storyItem = xa8Var.E1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = xa8Var.r1;
            if (sr6Var.b) {
                accountInstance3 = xa8Var.getAccountInstance();
                String str = sr6Var.I;
                long j2 = xa8Var.r1;
                ArrayList arrayList = sr6Var.n;
                nca.a0(sr6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, sjcVar, sr6Var.a, str, null, arrayList, null, storyItem, z, false, sr6Var.M);
            } else if (sr6Var.h != null) {
                accountInstance2 = xa8Var.getAccountInstance();
                nca.Y(accountInstance2, sr6Var.h, sr6Var.c, null, xa8Var.r1, null, null, null, sr6Var.n, sr6Var.r, null, sr6Var.x, null, sjcVar, z, i, false, sr6Var.a, null, 0L, j, 0L, null);
            } else if (sr6Var.I != null) {
                accountInstance = xa8Var.getAccountInstance();
                nca.Y(accountInstance, sr6Var.I, sr6Var.c, null, xa8Var.r1, null, null, null, sr6Var.n, sr6Var.r, null, sr6Var.x, null, sjcVar, z, i, false, sr6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            xa8Var.a0(z3);
        }
    }

    @Override
    public final int getClassGuid() {
        return this.a.p2;
    }

    @Override
    public final View getFragmentView() {
        return this.a;
    }

    @Override
    public final Activity getParentActivity() {
        return gl.X(this.a.getContext());
    }

    @Override
    public final boolean y() {
        return false;
    }
}
