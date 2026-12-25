package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yk8 extends um6 {
    public final nvb l0;
    public final jm8 m0;

    public yk8(jm8 jm8Var, Context context, nvb nvbVar, cvb cvbVar, View view, FrameLayout frameLayout, nvb nvbVar2) {
        super(context, nvbVar, cvbVar, view, frameLayout);
        this.m0 = jm8Var;
        this.l0 = nvbVar2;
    }

    @Override
    public final void g(long j) {
        ta8 ta8Var = this.m0.C1;
        if (ta8Var != null) {
            ArrayList arrayList = ta8Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((sa8) arrayList.get(i)).a == j) {
                    ((sa8) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        cn6 cn6Var = this.l0.E0;
        if (cn6Var != null) {
            return cn6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        ta8 ta8Var = this.m0.C1;
        if (ta8Var == null) {
            return;
        }
        int i3 = ta8Var.a;
        ArrayList arrayList = ta8Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new sa8(ta8Var, ta8Var, i3, j, i2, z));
        ta8Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        jm8 jm8Var = this.m0;
        jm8Var.D1.setCount((int) getStarsCount());
        ua8 ua8Var = jm8Var.D1;
        if (this.d0 != null) {
            z = true;
        } else {
            z = false;
        }
        ua8Var.setFilled(z);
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
                ofFloat.addUpdateListener(new qg6(this, (byte) 2));
                this.i0.addListener(new wp4((byte) 10, this, z));
                this.i0.setDuration(420L);
                this.i0.setInterpolator(k93.h);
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
        tr2 tr2Var = this.m0.B1;
        if (tr2Var != null) {
            tr2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.m0.q0.setVisibility(i);
    }
}
