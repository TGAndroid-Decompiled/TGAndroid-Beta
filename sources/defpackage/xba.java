package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xba extends sb9 {
    public final yba P;

    public xba(int i, x73 x73Var, yba ybaVar, Context context) {
        super(1, i, x73Var, context, false, true);
        this.P = ybaVar;
    }

    @Override
    public final void b(long j) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        qkb createOverlayStoryViewer = R.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, leb.a(this.P.d.r));
    }
}
