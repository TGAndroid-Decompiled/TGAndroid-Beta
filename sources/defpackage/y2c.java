package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
public final class y2c extends kn8 {
    public final xv6 a;
    public final z2c b;

    public y2c(z2c z2cVar, xv6 xv6Var) {
        this.b = z2cVar;
        this.a = xv6Var;
    }

    @Override
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        k3c k3cVar = this.b.a;
        xv6 xv6Var = this.a;
        if (xv6Var.h != null) {
            File B = uf4.B(4);
            File file = new File(B, Utilities.b.nextInt() + ".jpg");
            Point f1 = bm.f1();
            Bitmap H = fu5.H(xv6Var.h, null, (float) f1.x, (float) f1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(xv6Var.h);
            k3cVar.D1 = new lad(file2, file2, "");
            k3cVar.E1 = H;
            k3cVar.d2 = 0;
            k3cVar.z0.requestLayout();
            k3cVar.h1(false);
            k3cVar.y1 = null;
            k3cVar.o1();
        }
    }

    @Override
    public final boolean y() {
        return false;
    }
}
