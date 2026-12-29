package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class wf8 implements zx5 {
    public final tg8 a;

    public wf8(tg8 tg8Var) {
        this.a = tg8Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean C() {
        return false;
    }

    @Override
    public final boolean D(int[] iArr) {
        return false;
    }

    @Override
    public final void M(bw6 bw6Var, ydf ydfVar, boolean z, int i, boolean z2, long j) {
        j5 accountInstance;
        j5 accountInstance2;
        boolean z3;
        j5 accountInstance3;
        tg8 tg8Var = this.a;
        TL_stories.StoryItem storyItem = tg8Var.s1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = tg8Var.f1;
            if (bw6Var.b) {
                accountInstance3 = tg8Var.getAccountInstance();
                String str = bw6Var.I;
                long j2 = tg8Var.f1;
                ArrayList arrayList = bw6Var.n;
                oha.a0(bw6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, ydfVar, bw6Var.a, str, null, arrayList, null, storyItem, z, false, bw6Var.M);
            } else if (bw6Var.h != null) {
                accountInstance2 = tg8Var.getAccountInstance();
                oha.Y(accountInstance2, bw6Var.h, bw6Var.c, null, tg8Var.f1, null, null, null, bw6Var.n, bw6Var.r, null, bw6Var.x, null, ydfVar, z, i, false, bw6Var.a, null, 0L, j, 0L, null);
            } else if (bw6Var.I != null) {
                accountInstance = tg8Var.getAccountInstance();
                oha.Y(accountInstance, bw6Var.I, bw6Var.c, null, tg8Var.f1, null, null, null, bw6Var.n, bw6Var.r, null, bw6Var.x, null, ydfVar, z, i, false, bw6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            tg8Var.U(z3);
        }
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean U(int[] iArr) {
        return false;
    }

    @Override
    public final void b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
    }

    @Override
    public final float g() {
        return 0.0f;
    }

    @Override
    public final int getClassGuid() {
        return this.a.d2;
    }

    @Override
    public final View getFragmentView() {
        return this.a;
    }

    @Override
    public final Activity getParentActivity() {
        return nm.X(this.a.getContext());
    }

    @Override
    public final void v(Bitmap bitmap) {
    }
}
