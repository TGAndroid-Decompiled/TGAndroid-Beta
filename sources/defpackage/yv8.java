package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
public final class yv8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final xv8 b;
    public boolean c;

    public yv8(xv8 xv8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = xv8Var;
        this.a = z;
    }

    public static int a(Context context) {
        boolean z;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) {
                z = false;
            } else {
                z = ylf.t("EGL_EXT_protected_content");
            }
            if (!z) {
                return 0;
            }
            if (ylf.t("EGL_KHR_surfaceless_context")) {
                return 1;
            }
            return 2;
        } catch (q95 e2) {
            rmf.d("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (yv8.class) {
            z = true;
            if (!e) {
                d = a(context);
                e = true;
            }
            if (d == 0) {
                z = false;
            }
        }
        return z;
    }

    @Override
    public final void release() {
        super.release();
        synchronized (this.b) {
            if (!this.c) {
                xv8 xv8Var = this.b;
                xv8Var.b.getClass();
                xv8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
