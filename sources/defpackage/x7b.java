package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class x7b extends ImageReceiver {
    public final atb K1;
    public final y7b L1;

    public x7b(y7b y7bVar, atb atbVar) {
        super(null);
        this.L1 = y7bVar;
        this.K1 = atbVar;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        y7b y7bVar = this.L1;
        ImageView imageView = y7bVar.K;
        if ((drawable instanceof BitmapDrawable) && y7bVar.L == 0) {
            int J0 = gl.J0(((BitmapDrawable) drawable).getBitmap());
            y7bVar.L = J0;
            if (J0 != -1 && J0 != 0) {
                imageView.setBackground(etb.b0(gl.M(12.0f), y7bVar.L));
            } else {
                int i3 = etb.q5;
                atb atbVar = this.K1;
                y7bVar.L = etb.v0(i3, atbVar);
                cub.B(imageView, etb.b0(gl.M(12.0f), y7bVar.L), cub.M(i3), atbVar);
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
