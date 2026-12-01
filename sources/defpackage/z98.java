package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class z98 implements yt5 {
    public final ya8 a;

    public z98(ya8 ya8Var) {
        this.a = ya8Var;
    }

    @Override
    public final void H(rr6 rr6Var, vjc vjcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        ya8 ya8Var = this.a;
        TL_stories.StoryItem storyItem = ya8Var.E1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = ya8Var.r1;
            if (rr6Var.b) {
                accountInstance3 = ya8Var.getAccountInstance();
                String str = rr6Var.I;
                long j2 = ya8Var.r1;
                ArrayList arrayList = rr6Var.n;
                oca.a0(rr6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, vjcVar, rr6Var.a, str, null, arrayList, null, storyItem, z, false, rr6Var.M);
            } else if (rr6Var.h != null) {
                accountInstance2 = ya8Var.getAccountInstance();
                oca.Y(accountInstance2, rr6Var.h, rr6Var.c, null, ya8Var.r1, null, null, null, rr6Var.n, rr6Var.r, null, rr6Var.x, null, vjcVar, z, i, false, rr6Var.a, null, 0L, j, 0L, null);
            } else if (rr6Var.I != null) {
                accountInstance = ya8Var.getAccountInstance();
                oca.Y(accountInstance, rr6Var.I, rr6Var.c, null, ya8Var.r1, null, null, null, rr6Var.n, rr6Var.r, null, rr6Var.x, null, vjcVar, z, i, false, rr6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ya8Var.a0(z3);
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
