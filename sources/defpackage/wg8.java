package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class wg8 extends zja {
    public final FrameLayout Q2;
    public final boolean R2;
    public final PhotoViewer S2;

    public wg8(PhotoViewer photoViewer, Context context, cw1 cw1Var, ArrayList arrayList, String str, Integer num, FrameLayout frameLayout, boolean z) {
        super(context, cw1Var, arrayList, null, null, false, str, null, false, true, false, num, null);
        this.S2 = photoViewer;
        this.Q2 = frameLayout;
        this.R2 = z;
    }

    @Override
    public final void E() {
        super.E();
        if (this.R2) {
            pl.f3(new v58(this, (byte) 17), 50L);
        }
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.S2;
        photoViewer.e0.softInputMode = 272;
        try {
            ((WindowManager) photoViewer.E.getSystemService("window")).updateViewLayout(photoViewer.h0, photoViewer.e0);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        pl.f3(new w76(this, this.Q2, bm6Var, i, (byte) 20), 250L);
    }
}
