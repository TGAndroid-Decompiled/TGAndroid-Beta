package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class ygb implements GestureDetector.OnGestureListener {
    public final ohb a;

    public ygb(ohb ohbVar) {
        this.a = ohbVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        ohb ohbVar = this.a;
        ohbVar.g1 = false;
        if (ohbVar.v(ohbVar.s, motionEvent.getX(), motionEvent.getY(), false)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        ohb ohbVar = this.a;
        if (ohbVar.a0 != 0.0f && ohbVar.u1 == null && f2 < -1000.0f && !ohbVar.b0) {
            ohbVar.b0 = true;
            try {
                ohbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            ohbVar.R();
        }
        if (ohbVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                ohbVar.k(true);
            } else if (f2 > 1000.0f) {
                ohbVar.k(false);
            } else {
                if (ohbVar.x.f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                ohbVar.k(z);
            }
        }
        ohbVar.g1 = true;
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        h31 h31Var;
        ohb ohbVar = this.a;
        if (!ohbVar.k0) {
            return false;
        }
        if (ohbVar.m0) {
            ohbVar.a0 += f2;
            float M = gl.M(200.0f);
            if (ohbVar.a0 > M && !ohbVar.b0) {
                ohbVar.b0 = true;
                ohbVar.R();
                try {
                    ohbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            ohbVar.e0 = Utilities.i(ohbVar.a0 / M, 1.0f, 0.0f);
            if (ohbVar.o0.getCurrentPeerView() != null) {
                ohbVar.o0.getCurrentPeerView().invalidate();
            }
            if (ohbVar.a0 < 0.0f) {
                ohbVar.a0 = 0.0f;
                ohbVar.m0 = false;
            }
            return true;
        }
        if (ohbVar.d0) {
            float f4 = ohbVar.f0;
            if (f4 > ohbVar.x.c && f2 > 0.0f) {
                ohbVar.f0 = (0.05f * f2) + f4;
            } else {
                ohbVar.f0 = f4 + f2;
            }
            chb chbVar = ohbVar.s;
            h31 h31Var2 = h31.x;
            if (h31Var2 != null && h31Var2.h == chbVar) {
                h31Var2.b();
            }
            if (ohbVar.o0.getCurrentPeerView() != null) {
                ohbVar.o0.getCurrentPeerView().invalidate();
            }
            ohbVar.w.invalidate();
            if (ohbVar.f0 < 0.0f) {
                ohbVar.f0 = 0.0f;
                ohbVar.d0 = false;
            }
            return true;
        }
        if (ohbVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && ohbVar.X > 0.0f) || (f5 < 0.0f && ohbVar.X < 0.0f)) {
                f3 = 0.3f;
                ohbVar.X -= f2 * f3;
                chb chbVar2 = ohbVar.s;
                h31Var = h31.x;
                if (h31Var != null && h31Var.h == chbVar2) {
                    h31Var.b();
                }
                ohbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        ohbVar.X -= f2 * f3;
        chb chbVar22 = ohbVar.s;
        h31Var = h31.x;
        if (h31Var != null) {
            h31Var.b();
        }
        ohbVar.V();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ya8 currentPeerView;
        boolean z;
        ohb ohbVar = this.a;
        if (ohbVar.f0 == 0.0f && ohbVar.g0) {
            if (!ohbVar.y && !ohbVar.L0 && !ohbVar.m1 && !ohbVar.i1 && !ohbVar.j1) {
                ya8 w = ohbVar.w();
                if (w == null || !w.E1.f) {
                    if (motionEvent.getX() > ohbVar.w.getMeasuredWidth() * 0.33f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ya8 currentPeerView2 = ohbVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.Z0(z)) {
                        if (!ohbVar.o0.E(z)) {
                            if (z) {
                                ohbVar.o(true);
                                return false;
                            }
                            nhb nhbVar = ohbVar.A0;
                            if (nhbVar != null) {
                                nhbVar.loopBack();
                                return false;
                            }
                        } else {
                            ehb ehbVar = ohbVar.o0;
                            ehbVar.M0 = true;
                            ehbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            apa apaVar = ehbVar.N0;
                            gl.r(apaVar);
                            gl.e3(apaVar, 150L);
                            return false;
                        }
                    }
                }
            } else {
                ehb ehbVar2 = ohbVar.o0;
                if (ehbVar2 != null && (currentPeerView = ehbVar2.getCurrentPeerView()) != null) {
                    currentPeerView.i0();
                }
            }
        }
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
