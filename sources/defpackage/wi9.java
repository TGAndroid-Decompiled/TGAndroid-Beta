package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class wi9 extends ImageReceiver {
    public final yi9 Q1;

    public wi9(yi9 yi9Var) {
        super(null);
        this.Q1 = yi9Var;
    }

    @Override
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        if (drawable != null) {
            this.Q1.c();
        }
        return super.g0(drawable, str, i, z, i2);
    }
}
