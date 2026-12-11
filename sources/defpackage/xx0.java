package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class xx0 extends zw0 {
    public final byte U0;
    public final Object V0;

    public xx0(Object obj, Context context, ewb ewbVar, int i, byte b) {
        super(i, ewbVar, context, true);
        this.U0 = b;
        this.V0 = obj;
    }

    @Override
    public final void B(boolean z, String str) {
        String r;
        boolean z2;
        switch (this.U0) {
            case 0:
                fy0 fy0Var = (fy0) this.V0;
                Paint paint = fy0Var.R;
                if (z) {
                    fy0Var.j();
                    yw ywVar = fy0Var.Z0;
                    if (fy0Var.o()) {
                        r = fy0Var.x0.e;
                    } else {
                        r = rjc.r(li7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J)));
                    }
                    ywVar.a(r, str);
                    yw ywVar2 = fy0Var.Z0;
                    if (am.B(paint.getColor()) <= 0.721f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ywVar2.b(z2, false);
                    fy0Var.Z0.setBackgroundColor(paint.getColor());
                    fy0Var.Y0 = str;
                }
                yw ywVar3 = fy0Var.Z0;
                fy0Var.X0 = z;
                am.W3(ywVar3, z, 1.0f, true, false);
                invalidate();
                return;
            default:
                return;
        }
    }

    @Override
    public final void H(uw0 uw0Var) {
        byte b = this.U0;
        Object obj = this.V0;
        switch (b) {
            case 0:
                fy0 fy0Var = (fy0) obj;
                fy0Var.x.setWebView(uw0Var);
                ft0 ft0Var = fy0Var.D0;
                if (ft0Var != null) {
                    ft0Var.k = uw0Var;
                }
                fy0Var.o0.setWebView(uw0Var);
                fy0Var.K();
                return;
            default:
                ((w32) obj).U.setWebView(uw0Var);
                return;
        }
    }

    @Override
    public final void I(uw0 uw0Var) {
        switch (this.U0) {
            case 0:
                fy0 fy0Var = (fy0) this.V0;
                ft0 ft0Var = fy0Var.D0;
                if (ft0Var != null && ft0Var.k == uw0Var) {
                    ft0Var.k = null;
                    ft0Var.b();
                }
                fy0Var.o0.setWebView(null);
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.U0) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    w32 w32Var = (w32) this.V0;
                    if (!w32Var.c0) {
                        w32Var.c0 = true;
                        w32Var.J.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
