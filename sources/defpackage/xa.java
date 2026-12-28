package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class xa extends t4f {
    public final byte q3;
    public final Object r3;

    public xa(Context context, int i, xq8 xq8Var, k29 k29Var, k29 k29Var2, wie wieVar, loa loaVar) {
        super(context, i, 0, false, xq8Var, k29Var, k29Var2, wieVar, 3, 1);
        this.q3 = (byte) 3;
        this.r3 = loaVar;
    }

    @Override
    public final boolean L0(float f) {
        int i;
        switch (this.q3) {
            case 1:
                v22 v22Var = ((f32) this.r3).d;
                int M = nm.M(30.0f) + v22Var.i3.b[0];
                if (!v22Var.o1) {
                    i = v22Var.W.c;
                } else {
                    i = 0;
                }
                if (f < M + i) {
                    return false;
                }
                return true;
            default:
                return super.L0(f);
        }
    }

    @Override
    public final void O1() {
        switch (this.q3) {
            case 1:
                f32 f32Var = (f32) this.r3;
                f32Var.d.q1(f32Var, 0);
                return;
            default:
                return;
        }
    }

    @Override
    public final void T1() {
        switch (this.q3) {
            case 2:
                nm.e0(((tib) this.r3).b, new gb7(this, (byte) 4));
                return;
            default:
                return;
        }
    }

    @Override
    public final Integer d1(int i) {
        switch (this.q3) {
            case 2:
                return 0;
            case 3:
            default:
                return super.d1(i);
            case 4:
                return 0;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.q3;
        Object obj = this.r3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                f32 f32Var = (f32) obj;
                f32Var.d.q1(f32Var, 0);
                return;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((loa) obj).s();
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((ol9) obj).F0();
                return;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((q4f) obj).c = -1;
                return;
        }
    }

    @Override
    public final void q0(int i) {
        eb ebVar;
        switch (this.q3) {
            case 0:
                if (!canScrollVertically(1) && (ebVar = ((gb) this.r3).H) != null && ebVar.h) {
                    ebVar.d();
                    return;
                }
                return;
            default:
                return;
        }
    }

    public xa(tib tibVar, Activity activity, int i, yp7 yp7Var, vl6 vl6Var, x73 x73Var) {
        super(activity, i, 0, false, yp7Var, vl6Var, null, x73Var, -1, 0);
        this.q3 = (byte) 2;
        this.r3 = tibVar;
    }

    public xa(gb gbVar, Activity activity, int i, d dVar, va vaVar, hr5 hr5Var) {
        super(activity, i, 0, false, dVar, vaVar, null, hr5Var);
        this.q3 = (byte) 0;
        this.r3 = gbVar;
    }

    public xa(f32 f32Var, Context context, int i, d dVar, z22 z22Var, z22 z22Var2, wie wieVar) {
        super(context, i, 0, false, dVar, z22Var, z22Var2, wieVar);
        this.q3 = (byte) 1;
        this.r3 = f32Var;
    }

    public xa(e eVar, e eVar2, w7f w7fVar, b8f b8fVar, c8f c8fVar, byte b) {
        super(eVar2, w7fVar, b8fVar, c8fVar);
        this.q3 = b;
        this.r3 = eVar;
    }
}
