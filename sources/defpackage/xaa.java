package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xaa extends fa9 {
    public final yaa M;

    public xaa(int i, b83 b83Var, yaa yaaVar, Context context) {
        super(1, i, b83Var, context, false, true);
        this.M = yaaVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        dkb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, deb.a(this.M.d.r));
    }
}
