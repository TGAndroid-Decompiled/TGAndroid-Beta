package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;
public final class z10 implements fkc {
    public final byte a;
    public final l30 b;

    public z10(l30 l30Var, byte b) {
        this.a = b;
        this.b = l30Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        l30 l30Var = this.b;
        switch (b) {
            case 0:
                l30Var.N1 = !((Boolean) obj2).booleanValue();
                MediaController z = MediaController.z();
                x7 x7Var = l30Var.M1;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                z.o0(true, (floatValue * 2.8f) + 0.2f);
                return;
            default:
                Bitmap bitmap = (Bitmap) obj2;
                l30Var.X1.setBackground(new BitmapDrawable((Bitmap) obj));
                return;
        }
    }
}
