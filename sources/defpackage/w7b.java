package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class w7b extends ImageReceiver {
    public final ysb K1;
    public final x7b L1;

    public w7b(x7b x7bVar, ysb ysbVar) {
        super(null);
        this.L1 = x7bVar;
        this.K1 = ysbVar;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        x7b x7bVar = this.L1;
        ImageView imageView = x7bVar.K;
        if ((drawable instanceof BitmapDrawable) && x7bVar.L == 0) {
            int J0 = gl.J0(((BitmapDrawable) drawable).getBitmap());
            x7bVar.L = J0;
            if (J0 != -1 && J0 != 0) {
                imageView.setBackground(ctb.b0(gl.M(12.0f), x7bVar.L));
            } else {
                int i3 = ctb.q5;
                ysb ysbVar = this.K1;
                x7bVar.L = ctb.v0(i3, ysbVar);
                aub.B(imageView, ctb.b0(gl.M(12.0f), x7bVar.L), aub.M(i3), ysbVar);
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
