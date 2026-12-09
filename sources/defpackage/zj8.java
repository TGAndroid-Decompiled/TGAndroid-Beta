package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class zj8 implements lnc {
    public final PhotoViewer a;

    public zj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, ur4 ur4Var, MediaFormat mediaFormat) {
        doc docVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (docVar = photoViewer.G2) == null) {
            return;
        }
        bm.f3(new y38(this, docVar, (byte) 27));
    }
}
