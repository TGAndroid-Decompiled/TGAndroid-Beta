package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class zk8 extends k56 {
    public boolean T1;
    public final PhotoViewer U1;

    public zk8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, lu6 lu6Var, pi8 pi8Var, ayb aybVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, lu6Var, pi8Var, aybVar);
        this.U1 = photoViewer;
    }

    @Override
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.U1.f0;
    }

    @Override
    public final long getCaptionsTrimEnd() {
        PhotoViewer photoViewer = this.U1;
        dk8 dk8Var = photoViewer.Z7;
        if (dk8Var == null) {
            return 0L;
        }
        return dk8Var.getRightProgress() * ((float) photoViewer.z0());
    }

    @Override
    public final long getCaptionsTrimStart() {
        PhotoViewer photoViewer = this.U1;
        dk8 dk8Var = photoViewer.Z7;
        if (dk8Var == null) {
            return 0L;
        }
        return dk8Var.getLeftProgress() * ((float) photoViewer.z0());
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
        vpc vpcVar = this.U1.G2;
        if (vpcVar != null) {
            return vpcVar.S();
        }
        return 0L;
    }

    @Override
    public final int getPKeyboardHeight() {
        e46 e46Var = this.U1.L1;
        if (e46Var != null) {
            return e46Var.l;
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
