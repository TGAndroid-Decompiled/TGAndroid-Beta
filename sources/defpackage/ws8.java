package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class ws8 implements zje {
    public final PhotoViewer a;

    public ws8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void a(long j, long j2, cx4 cx4Var, MediaFormat mediaFormat) {
        rle rleVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.L4 || (rleVar = photoViewer.J2) == null) {
            return;
        }
        an.h3(new wi8(this, rleVar, (byte) 13));
    }
}
