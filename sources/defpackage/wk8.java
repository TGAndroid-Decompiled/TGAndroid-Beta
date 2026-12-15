package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class wk8 implements fpc {
    public final PhotoViewer a;

    public wk8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, is4 is4Var, MediaFormat mediaFormat) {
        xpc xpcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (xpcVar = photoViewer.G2) == null) {
            return;
        }
        bm.f3(new k28(this, xpcVar, (byte) 28));
    }
}
