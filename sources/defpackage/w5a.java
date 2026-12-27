package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class w5a implements ev8 {
    public final hv8 a = rh3.c().h(this);
    public iv8 b;
    public g6a c;

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final boolean H() {
        g7a g7aVar;
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null && vh7Var.s4() && vh7Var.I0() != null) {
            g7aVar = vh7Var.V1(f7a.a(vh7Var.I0().id));
        } else {
            g7aVar = null;
        }
        if (g7aVar != null && MediaController.x().A(vh7Var) <= g7aVar.e + 100) {
            return true;
        }
        return false;
    }

    @Override
    public final View J() {
        return null;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final int N() {
        return 1;
    }

    @Override
    public final int R() {
        return 1;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final boolean V() {
        return false;
    }

    @Override
    public final zw8 X() {
        return null;
    }

    public final void a() {
        this.a.b();
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void b() {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null) {
            MediaController.x().P(vh7Var, true);
        }
    }

    @Override
    public final void c(long j) {
        vh7 vh7Var = MediaController.x().y0;
        long duration = getDuration();
        if (vh7Var != null && duration > 0) {
            MediaController.x().f0(vh7Var, ((float) j) / ((float) duration));
        }
    }

    @Override
    public final void e0() {
        this.b = null;
        MediaController x = MediaController.x();
        boolean z = this.a.f;
        if (x.L0 == this) {
            x.L0 = null;
            rle rleVar = x.I0;
            if (rleVar != null) {
                rleVar.z0(null);
            }
            if (z) {
                x.l(true, true, false, false);
            }
        }
    }

    @Override
    public final boolean g() {
        if (MediaController.x().y0 != null && !MediaController.x().G()) {
            return true;
        }
        return false;
    }

    @Override
    public final long getDuration() {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null) {
            return (long) (vh7Var.P0() * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final void i() {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null) {
            MediaController.x().Q(vh7Var);
        }
    }

    @Override
    public final long j() {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null) {
            return (long) (vh7Var.P0() * vh7Var.b0 * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final int q0() {
        return 1;
    }

    @Override
    public final g6a s0() {
        g7a g7aVar;
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null && vh7Var.s4() && vh7Var.I0() != null) {
            g7aVar = vh7Var.V1(f7a.a(vh7Var.I0().id));
        } else {
            g7aVar = null;
        }
        if (g7aVar == null) {
            return null;
        }
        g6a g6aVar = this.c;
        if (g6aVar == null) {
            g6aVar = new g6a();
            this.c = g6aVar;
        }
        g6aVar.f(g7aVar, Math.max(0L, MediaController.x().A(vh7Var)));
        return this.c;
    }

    @Override
    public final boolean t() {
        TLRPC.Message message;
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var == null) {
            return false;
        }
        if (!vh7Var.r4() && ((message = vh7Var.k) == null || !message.noforwards)) {
            long E0 = vh7.E0(message);
            if (!dm3.B(E0) && !kq7.w1(vh7Var.K1).I2(E0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final float t0() {
        return 0.0f;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final boolean y0() {
        TLRPC.Document I0;
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null && (I0 = vh7Var.I0()) != null && vh7Var.V1(f7a.a(I0.id)) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean z(boolean z, float f, dha dhaVar) {
        return false;
    }

    @Override
    public final void P() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void G(View view) {
    }

    @Override
    public final void H0(int i) {
    }

    @Override
    public final void I(View view) {
    }

    @Override
    public final void M(iv8 iv8Var) {
    }

    @Override
    public final void S(float f) {
    }

    @Override
    public final void i0(View view) {
    }

    @Override
    public final void m(View view) {
    }

    @Override
    public final void w0(int i, ArrayList arrayList) {
    }

    @Override
    public final void x0(Canvas canvas, int i, int i2) {
    }
}
