package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wc8 extends kf6 {
    public final zkb i0;
    public final ie8 j0;

    public wc8(ie8 ie8Var, Context context, zkb zkbVar, okb okbVar, View view, FrameLayout frameLayout, zkb zkbVar2) {
        super(context, zkbVar, okbVar, view, frameLayout);
        this.j0 = ie8Var;
        this.i0 = zkbVar2;
    }

    @Override
    public final void g(long j) {
        t28 t28Var = this.j0.y1;
        if (t28Var != null) {
            ArrayList arrayList = t28Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((s28) arrayList.get(i)).a == j) {
                    ((s28) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override
    public final TLRPC.Peer getDefaultSendAs() {
        sf6 sf6Var = this.i0.B0;
        if (sf6Var != null) {
            return sf6Var.l();
        }
        return null;
    }

    @Override
    public final void h(int i, int i2, long j) {
        boolean z;
        t28 t28Var = this.j0.y1;
        if (t28Var == null) {
            return;
        }
        int i3 = t28Var.a;
        ArrayList arrayList = t28Var.h;
        if (arrayList.size() < 5) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new s28(t28Var, t28Var, i3, j, i2, z));
        t28Var.invalidate();
    }

    @Override
    public final void i() {
        boolean z;
        ie8 ie8Var = this.j0;
        ie8Var.z1.setCount((int) getStarsCount());
        u28 u28Var = ie8Var.z1;
        if (this.a0 != null) {
            z = true;
        } else {
            z = false;
        }
        u28Var.setFilled(z);
    }

    @Override
    public final void p(boolean z, boolean z2) {
        float f;
        if (!z2 || this.g0 != z) {
            this.g0 = z;
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f0 = null;
            }
            cv cvVar = this.c;
            cvVar.invalidate();
            float f2 = 1.0f;
            if (z2) {
                float alpha = cvVar.getAlpha();
                if (z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f2);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new oe6(this, (byte) 1));
                this.f0.addListener(new si4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(t63.h);
                this.f0.start();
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
                cvVar.setAlpha(f2);
            }
            invalidate();
        }
        cp2 cp2Var = this.j0.x1;
        if (cp2Var != null) {
            cp2Var.a(z, z2);
        }
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.m0.setVisibility(i);
    }
}
