package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class yb8 implements cv5 {
    public final wc8 a;

    public yb8(wc8 wc8Var) {
        this.a = wc8Var;
    }

    @Override
    public final void H(ws6 ws6Var, emc emcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        wc8 wc8Var = this.a;
        TL_stories.StoryItem storyItem = wc8Var.I1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = wc8Var.v1;
            if (ws6Var.b) {
                accountInstance3 = wc8Var.getAccountInstance();
                String str = ws6Var.I;
                long j2 = wc8Var.v1;
                ArrayList arrayList = ws6Var.n;
                kea.a0(ws6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, emcVar, ws6Var.a, str, null, arrayList, null, storyItem, z, false, ws6Var.M);
            } else if (ws6Var.h != null) {
                accountInstance2 = wc8Var.getAccountInstance();
                kea.Y(accountInstance2, ws6Var.h, ws6Var.c, null, wc8Var.v1, null, null, null, ws6Var.n, ws6Var.r, null, ws6Var.x, null, emcVar, z, i, false, ws6Var.a, null, 0L, j, 0L, null);
            } else if (ws6Var.I != null) {
                accountInstance = wc8Var.getAccountInstance();
                kea.Y(accountInstance, ws6Var.I, ws6Var.c, null, wc8Var.v1, null, null, null, ws6Var.n, ws6Var.r, null, ws6Var.x, null, emcVar, z, i, false, ws6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            wc8Var.c0(z3);
        }
    }

    @Override
    public final int getClassGuid() {
        return this.a.t2;
    }

    @Override
    public final View getFragmentView() {
        return this.a;
    }

    @Override
    public final Activity getParentActivity() {
        return pl.X(this.a.getContext());
    }

    @Override
    public final boolean y() {
        return false;
    }
}
