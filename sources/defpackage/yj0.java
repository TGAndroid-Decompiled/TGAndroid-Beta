package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class yj0 {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public yj0(Context context, wj0 wj0Var, rpg rpgVar) {
        this.a = context;
        this.c = wj0Var;
        this.d = rpgVar;
        this.e = new moi(this, true);
        this.f = new moi(this, false);
    }

    public final void a() {
        this.a = null;
        if (((f9a) this.f) != null) {
            Utilities.e.a((f9a) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(vq5 vq5Var) {
        if (vq5Var == null) {
            return null;
        }
        return c(vq5Var.c, vq5Var.a, vq5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (TextUtils.equals((String) this.a, str)) {
                Bitmap bitmap2 = (Bitmap) this.c;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                if (((f9a) this.f) != null) {
                    return null;
                }
            }
            if (((f9a) this.f) != null) {
                Utilities.e.a((f9a) this.f);
            }
            this.a = str;
            tq3 tq3Var = Utilities.e;
            f9a f9aVar = new f9a(this, bitmap, i, i2, str, z);
            this.f = f9aVar;
            tq3Var.b(f9aVar);
            return (Bitmap) this.c;
        }
        return null;
    }

    public final Bitmap d(ImageReceiver imageReceiver) {
        if (imageReceiver == null) {
            return null;
        }
        return c(imageReceiver.m(), imageReceiver.U, imageReceiver.Y, imageReceiver.Z, false);
    }

    public yj0(int i, Runnable runnable) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.b = i;
        this.e = runnable;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
