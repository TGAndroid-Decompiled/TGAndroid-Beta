package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yl8 extends xm6 {
    public final lwb l0;
    public final jn8 m0;

    public yl8(jn8 jn8Var, Context context, lwb lwbVar, awb awbVar, View view, FrameLayout frameLayout, lwb lwbVar2) {
        super(context, lwbVar, awbVar, view, frameLayout);
        this.m0 = jn8Var;
        this.l0 = lwbVar2;
    }

    @Override
    public final void g(long j) {
        sb8 sb8Var = this.m0.C1;
        if (sb8Var != null) {
            ArrayList arrayList = sb8Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((rb8) arrayList.get(i)).a == j) {
                    ((rb8) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        fn6 fn6Var = this.l0.E0;
        if (fn6Var != null) {
            return fn6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        sb8 sb8Var = this.m0.C1;
        if (sb8Var == null) {
            return;
        }
        int i3 = sb8Var.a;
        ArrayList arrayList = sb8Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new rb8(sb8Var, sb8Var, i3, j, i2, z));
        sb8Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        jn8 jn8Var = this.m0;
        jn8Var.D1.setCount((int) getStarsCount());
        tb8 tb8Var = jn8Var.D1;
        if (this.d0 != null) {
            z = true;
        } else {
            z = false;
        }
        tb8Var.setFilled(z);
    }

    @Override
    public final void p(boolean z, boolean z2) {
        float f;
        if (!z2 || this.j0 != z) {
            this.j0 = z;
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.i0 = null;
            }
            ew ewVar = this.c;
            ewVar.invalidate();
            float f2 = 1.0f;
            if (z2) {
                float alpha = ewVar.getAlpha();
                if (z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f2);
                this.i0 = ofFloat;
                ofFloat.addUpdateListener(new bm6(this, (byte) 1));
                this.i0.addListener(new yp4((byte) 10, this, z));
                this.i0.setDuration(420L);
                this.i0.setInterpolator(m93.h);
                this.i0.start();
            } else {
                if (z) {
                    f = 0.0f;
                } else {
                    f = 0.5f;
                }
                this.a.setAlpha(f);
                if (z) {
                    f2 = 0.0f;
                }
                ewVar.setAlpha(f2);
            }
            invalidate();
        }
        vr2 vr2Var = this.m0.B1;
        if (vr2Var != null) {
            vr2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.m0.q0.setVisibility(i);
    }
}
