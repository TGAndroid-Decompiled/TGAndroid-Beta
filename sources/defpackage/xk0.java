package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class xk0 {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public xk0(Context context, vk0 vk0Var, l8b l8bVar) {
        this.a = context;
        this.c = vk0Var;
        this.d = l8bVar;
        this.e = new zmh(this, true);
        this.f = new zmh(this, false);
    }

    public final void a() {
        this.a = null;
        if (((sna) this.f) != null) {
            Utilities.e.a((sna) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(qz5 qz5Var) {
        if (qz5Var == null) {
            return null;
        }
        return c(qz5Var.c, qz5Var.a, qz5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (TextUtils.equals((String) this.a, str)) {
                Bitmap bitmap2 = (Bitmap) this.c;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                if (((sna) this.f) != null) {
                    return null;
                }
            }
            if (((sna) this.f) != null) {
                Utilities.e.a((sna) this.f);
            }
            this.a = str;
            jv3 jv3Var = Utilities.e;
            sna snaVar = new sna(this, bitmap, i, i2, str, z);
            this.f = snaVar;
            jv3Var.b(snaVar);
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

    public xk0(int i, Runnable runnable) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.b = i;
        this.e = runnable;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
