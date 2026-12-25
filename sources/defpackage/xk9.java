package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class xk9 extends ImageReceiver {
    public final byte Q1;

    public xk9(View view, byte b) {
        super(view);
        this.Q1 = b;
    }

    @Override
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        switch (this.Q1) {
            case 0:
                if (drawable instanceof vi9) {
                    ((vi9) drawable).J(0, false, true);
                }
                return super.g0(drawable, str, i, z, i2);
            default:
                boolean g0 = super.g0(drawable, str, i, z, i2);
                if (g0 && (drawable instanceof vi9)) {
                    vi9 vi9Var = (vi9) drawable;
                    vi9Var.J(0, false, true);
                    vi9Var.stop();
                }
                return g0;
        }
    }
}
