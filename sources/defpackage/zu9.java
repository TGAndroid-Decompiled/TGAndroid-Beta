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
public final class zu9 implements wk8 {
    public final zk8 a = ee3.b().h(this);
    public al8 b;

    @Override
    public final boolean A(boolean z, float f, v5a v5aVar) {
        return false;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final View K() {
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
    public final int Q() {
        return 1;
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final qm8 Y() {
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
        e97 e97Var = MediaController.z().v0;
        if (e97Var != null) {
            MediaController.z().U(e97Var, true);
        }
    }

    @Override
    public final void c0() {
        this.b = null;
        MediaController z = MediaController.z();
        boolean z2 = this.a.f;
        if (z.I0 == this) {
            z.I0 = null;
            bnc bncVar = z.F0;
            if (bncVar != null) {
                bncVar.z0(null);
            }
            if (z2) {
                z.m(true, true, false, false);
            }
        }
    }

    @Override
    public final void d(long j) {
        e97 e97Var = MediaController.z().v0;
        long duration = getDuration();
        if (e97Var != null && duration > 0) {
            MediaController.z().k0(e97Var, ((float) j) / ((float) duration));
        }
    }

    @Override
    public final boolean g() {
        if (MediaController.z().v0 != null && !MediaController.z().G()) {
            return true;
        }
        return false;
    }

    @Override
    public final long getDuration() {
        e97 e97Var = MediaController.z().v0;
        if (e97Var != null) {
            return (long) (e97Var.M0() * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final void j() {
        e97 e97Var = MediaController.z().v0;
        if (e97Var != null) {
            MediaController.z().V(e97Var);
        }
    }

    @Override
    public final long k() {
        e97 e97Var = MediaController.z().v0;
        if (e97Var != null) {
            return (long) (e97Var.M0() * e97Var.b0 * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final int n0() {
        return 1;
    }

    @Override
    public final float o0() {
        return 0.0f;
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
    public final boolean s() {
        TLRPC.Message message;
        e97 e97Var = MediaController.z().v0;
        if (e97Var == null) {
            return false;
        }
        if (!e97Var.g4() && ((message = e97Var.k) == null || !message.noforwards)) {
            long B0 = e97.B0(message);
            if (!uh3.B(B0) && !kh7.s1(e97Var.K1).E2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean w0() {
        return false;
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void D0(int i) {
    }

    @Override
    public final void G(View view) {
    }

    @Override
    public final void J(View view) {
    }

    @Override
    public final void M(al8 al8Var) {
    }

    @Override
    public final void P() {
    }

    @Override
    public final void R(float f) {
    }

    @Override
    public final void j0(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void l0() {
    }

    @Override
    public final void s0(int i, ArrayList arrayList) {
    }

    @Override
    public final void u0(Canvas canvas, int i, int i2) {
    }
}
