package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class yk8 extends j56 {
    public boolean T1;
    public final PhotoViewer U1;

    public yk8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, ku6 ku6Var, oi8 oi8Var, yxb yxbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, ku6Var, oi8Var, yxbVar);
        this.U1 = photoViewer;
    }

    @Override
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.U1.f0;
    }

    @Override
    public final long getCaptionsTrimEnd() {
        PhotoViewer photoViewer = this.U1;
        ck8 ck8Var = photoViewer.Z7;
        if (ck8Var == null) {
            return 0L;
        }
        return ck8Var.getRightProgress() * ((float) photoViewer.z0());
    }

    @Override
    public final long getCaptionsTrimStart() {
        PhotoViewer photoViewer = this.U1;
        ck8 ck8Var = photoViewer.Z7;
        if (ck8Var == null) {
            return 0L;
        }
        return ck8Var.getLeftProgress() * ((float) photoViewer.z0());
    }

    @Override
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.U1;
        if (photoViewer.s1 && photoViewer.d5 != null && (i = photoViewer.d2) != 1 && i != 11) {
            return new File(photoViewer.d5);
        }
        return null;
    }

    @Override
    public final long getCaptionsVideoPosition() {
        tpc tpcVar = this.U1.G2;
        if (tpcVar != null) {
            return tpcVar.S();
        }
        return 0L;
    }

    @Override
    public final int getPKeyboardHeight() {
        d46 d46Var = this.U1.L1;
        if (d46Var != null) {
            return d46Var.l;
        }
        return 0;
    }

    @Override
    public final void k0(boolean z) {
        PhotoViewer photoViewer = this.U1;
        if (photoViewer.G2 != null) {
            photoViewer.H2 = false;
            photoViewer.m();
            if (z) {
                photoViewer.G2.f0();
            } else if (!photoViewer.T0()) {
                photoViewer.G2.g0();
            }
        }
    }
}
