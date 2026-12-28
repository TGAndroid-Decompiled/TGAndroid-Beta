package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;
public final class x20 implements w7f {
    public final byte a;
    public final j40 b;

    public x20(j40 j40Var, byte b) {
        this.a = b;
        this.b = j40Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                j40Var.Q1 = !((Boolean) obj2).booleanValue();
                MediaController x = MediaController.x();
                v7 v7Var = j40Var.P1;
                float floatValue = ((Float) obj).floatValue();
                v7Var.getClass();
                x.k0(true, (floatValue * 2.8f) + 0.2f);
                return;
            default:
                Bitmap bitmap = (Bitmap) obj2;
                j40Var.a2.setBackground(new BitmapDrawable((Bitmap) obj));
                return;
        }
    }
}
