package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class wab extends ImageReceiver {
    public final byte Q1 = 0;
    public final Object R1;
    public final Object S1;

    public wab(xab xabVar, wie wieVar) {
        super(null);
        this.S1 = xabVar;
        this.R1 = wieVar;
    }

    @Override
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        byte b = this.Q1;
        Object obj = this.S1;
        Object obj2 = this.R1;
        switch (b) {
            case 0:
                wie wieVar = (wie) obj2;
                xab xabVar = (xab) obj;
                ImageView imageView = xabVar.N;
                if ((drawable instanceof BitmapDrawable) && xabVar.O == 0) {
                    int K0 = nm.K0(((BitmapDrawable) drawable).getBitmap());
                    xabVar.O = K0;
                    if (K0 != -1 && K0 != 0) {
                        imageView.setBackground(aje.Z(nm.M(12.0f), xabVar.O));
                    } else {
                        int i3 = aje.k5;
                        xabVar.O = aje.u0(i3, wieVar);
                        cke.B(imageView, aje.Z(nm.M(12.0f), xabVar.O), cke.M(i3), wieVar);
                    }
                    invalidate();
                }
                return super.f0(drawable, str, i, z, i2);
            default:
                boolean f0 = super.f0(drawable, str, i, z, i2);
                Runnable runnable = ((Runnable[]) obj2)[0];
                if (runnable != null) {
                    nm.r(runnable);
                    ((oeb) ((ex0) obj).d).run();
                }
                nm.h3(new zya(this, (byte) 24));
                return f0;
        }
    }

    public wab(Runnable[] runnableArr, ex0 ex0Var) {
        super(null);
        this.R1 = runnableArr;
        this.S1 = ex0Var;
    }
}
