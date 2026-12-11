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
public final class wv9 implements am8 {
    public final dm8 a = ne3.b().h(this);
    public em8 b;

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final boolean H(boolean z, float f, t6a t6aVar) {
        return false;
    }

    @Override
    public final boolean H0() {
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean K0() {
        return false;
    }

    @Override
    public final void L(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View M(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final View R() {
        return null;
    }

    @Override
    public final boolean S() {
        return false;
    }

    @Override
    public final int U() {
        return 1;
    }

    @Override
    public final int X() {
        return 1;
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
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null) {
            MediaController.y().Q(ca7Var, true);
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void e(long j) {
        ca7 ca7Var = MediaController.y().v0;
        long duration = getDuration();
        if (ca7Var != null && duration > 0) {
            MediaController.y().g0(ca7Var, ((float) j) / ((float) duration));
        }
    }

    @Override
    public final un8 e0() {
        return null;
    }

    @Override
    public final boolean f() {
        if (MediaController.y().v0 != null && !MediaController.y().H()) {
            return true;
        }
        return false;
    }

    @Override
    public final long getDuration() {
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null) {
            return (long) (ca7Var.M0() * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final void i() {
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null) {
            MediaController.y().R(ca7Var);
        }
    }

    @Override
    public final boolean j0() {
        return false;
    }

    @Override
    public final long k() {
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null) {
            return (long) (ca7Var.M0() * ca7Var.b0 * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final void l0() {
        this.b = null;
        MediaController y = MediaController.y();
        boolean z = this.a.f;
        if (y.I0 == this) {
            y.I0 = null;
            tnc tncVar = y.F0;
            if (tncVar != null) {
                tncVar.z0(null);
            }
            if (z) {
                y.l(true, true, false, false);
            }
        }
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final int v0() {
        return 1;
    }

    @Override
    public final float x0() {
        return 0.0f;
    }

    @Override
    public final boolean z() {
        TLRPC.Message message;
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var == null) {
            return false;
        }
        if (!ca7Var.g4() && ((message = ca7Var.k) == null || !message.noforwards)) {
            long B0 = ca7.B0(message);
            if (!fi3.B(B0) && !li7.s1(ca7Var.K1).E2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void L0(int i) {
    }

    @Override
    public final void N(View view) {
    }

    @Override
    public final void Q(View view) {
    }

    @Override
    public final void T(em8 em8Var) {
    }

    @Override
    public final void W() {
    }

    @Override
    public final void Y(float f) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void s0(View view) {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void B0(int i, ArrayList arrayList) {
    }

    @Override
    public final void E0(Canvas canvas, int i, int i2) {
    }
}
