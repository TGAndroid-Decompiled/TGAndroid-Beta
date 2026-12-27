package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zla extends tk9 {
    public final ama P;

    public zla(int i, ua3 ua3Var, ama amaVar, Context context) {
        super(1, i, ua3Var, context, false, true);
        this.P = amaVar;
    }

    @Override
    public final void b(long j) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        ewb createOverlayStoryViewer = R.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, vpb.a(this.P.d.r));
    }
}
