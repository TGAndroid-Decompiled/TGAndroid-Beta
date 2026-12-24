package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class xs8 extends g3d {
    public final PhotoViewer l0;

    public xs8(PhotoViewer photoViewer, Context context, cr8 cr8Var) {
        super(context, cr8Var);
        this.l0 = photoViewer;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Drawable[] drawableArr = PhotoViewer.i9;
        this.l0.S2();
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            Drawable[] drawableArr = PhotoViewer.i9;
            this.l0.S2();
        }
    }
}
