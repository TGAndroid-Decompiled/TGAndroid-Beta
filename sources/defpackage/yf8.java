package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class yf8 implements vx5 {
    public final vg8 a;

    public yf8(vg8 vg8Var) {
        this.a = vg8Var;
    }

    @Override
    public final void G(xv6 xv6Var, fsc fscVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        vg8 vg8Var = this.a;
        TL_stories.StoryItem storyItem = vg8Var.p1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = vg8Var.c1;
            if (xv6Var.b) {
                accountInstance3 = vg8Var.getAccountInstance();
                String str = xv6Var.I;
                long j2 = vg8Var.c1;
                ArrayList arrayList = xv6Var.n;
                pia.a0(xv6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, fscVar, xv6Var.a, str, null, arrayList, null, storyItem, z, false, xv6Var.M);
            } else if (xv6Var.h != null) {
                accountInstance2 = vg8Var.getAccountInstance();
                pia.Y(accountInstance2, xv6Var.h, xv6Var.c, null, vg8Var.c1, null, null, null, xv6Var.n, xv6Var.r, null, xv6Var.x, null, fscVar, z, i, false, xv6Var.a, null, 0L, j, 0L, null);
            } else if (xv6Var.I != null) {
                accountInstance = vg8Var.getAccountInstance();
                pia.Y(accountInstance, xv6Var.I, xv6Var.c, null, vg8Var.c1, null, null, null, xv6Var.n, xv6Var.r, null, xv6Var.x, null, fscVar, z, i, false, xv6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            vg8Var.U(z3);
        }
    }

    @Override
    public final int getClassGuid() {
        return this.a.a2;
    }

    @Override
    public final View getFragmentView() {
        return this.a;
    }

    @Override
    public final Activity getParentActivity() {
        return bm.X(this.a.getContext());
    }

    @Override
    public final boolean z() {
        return false;
    }
}
