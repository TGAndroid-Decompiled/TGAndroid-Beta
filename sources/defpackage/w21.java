package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class w21 extends GestureDetector.SimpleOnGestureListener {
    public final l21 a;
    public final x11 b;

    public w21(x11 x11Var, l21 l21Var) {
        this.b = x11Var;
        this.a = l21Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        x11 x11Var = this.b;
        if (x11Var.s) {
            return false;
        }
        tm4 tm4Var = l21.IN_OUT_OFFSET_Y;
        l21 l21Var = this.a;
        x11Var.w = l21Var.c(true);
        x11Var.x = l21Var.c(false);
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        x11 x11Var = this.b;
        if ((i < 0 && x11Var.w) || (f > 0.0f && x11Var.x)) {
            z = true;
        } else {
            z = false;
        }
        float signum = Math.signum(f);
        l21 l21Var = this.a;
        uua uuaVar = new uua(l21Var, uua.o, signum * l21Var.getWidth() * 2.0f);
        if (!z) {
            uuaVar.a(new xt3(this) {
                public final w21 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(uua uuaVar2, boolean z2, float f3, float f4) {
                    byte b = r2;
                    w21 w21Var = this.b;
                    switch (b) {
                        case 0:
                            w21Var.b.E.b();
                            return;
                        default:
                            w21Var.b.E.b();
                            return;
                    }
                }
            });
            uuaVar.b(new s10(l21Var, (byte) 2));
        }
        uuaVar.m.a(1.0f);
        uuaVar.m.b(100.0f);
        uuaVar.a = f;
        uuaVar.h();
        if (z) {
            uua uuaVar2 = new uua((Object) l21Var, (tm4) uua.v, 0.0f);
            uuaVar2.a(new xt3(this) {
                public final w21 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(uua uuaVar22, boolean z2, float f3, float f4) {
                    byte b = r2;
                    w21 w21Var = this.b;
                    switch (b) {
                        case 0:
                            w21Var.b.E.b();
                            return;
                        default:
                            w21Var.b.E.b();
                            return;
                    }
                }
            });
            uuaVar2.b(new Object());
            uuaVar.m.a(1.0f);
            uuaVar.m.b(10.0f);
            uuaVar.a = f;
            uuaVar2.h();
        }
        x11Var.s = true;
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        x11 x11Var = this.b;
        float f3 = x11Var.h + f;
        x11Var.h = f3;
        float f4 = x11Var.n + f2;
        x11Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > gl.e) {
            x11Var.r = true;
        }
        if (!x11Var.d) {
            return false;
        }
        float f5 = x11Var.f - f;
        x11Var.f = f5;
        l21 l21Var = this.a;
        l21Var.setTranslationX(f5);
        float f6 = x11Var.f;
        int i = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i != 0 && ((f6 >= 0.0f || !x11Var.w) && (i <= 0 || !x11Var.x))) {
            return true;
        }
        l21Var.setAlpha(1.0f - (Math.abs(f6) / l21Var.getWidth()));
        return true;
    }
}
