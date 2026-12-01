package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class xgb implements GestureDetector.OnGestureListener {
    public final nhb a;

    public xgb(nhb nhbVar) {
        this.a = nhbVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        nhb nhbVar = this.a;
        nhbVar.g1 = false;
        if (nhbVar.v(nhbVar.s, motionEvent.getX(), motionEvent.getY(), false)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        nhb nhbVar = this.a;
        if (nhbVar.a0 != 0.0f && nhbVar.u1 == null && f2 < -1000.0f && !nhbVar.b0) {
            nhbVar.b0 = true;
            try {
                nhbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            nhbVar.R();
        }
        if (nhbVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                nhbVar.k(true);
            } else if (f2 > 1000.0f) {
                nhbVar.k(false);
            } else {
                if (nhbVar.x.f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                nhbVar.k(z);
            }
        }
        nhbVar.g1 = true;
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        h31 h31Var;
        nhb nhbVar = this.a;
        if (!nhbVar.k0) {
            return false;
        }
        if (nhbVar.m0) {
            nhbVar.a0 += f2;
            float M = gl.M(200.0f);
            if (nhbVar.a0 > M && !nhbVar.b0) {
                nhbVar.b0 = true;
                nhbVar.R();
                try {
                    nhbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            nhbVar.e0 = Utilities.i(nhbVar.a0 / M, 1.0f, 0.0f);
            if (nhbVar.o0.getCurrentPeerView() != null) {
                nhbVar.o0.getCurrentPeerView().invalidate();
            }
            if (nhbVar.a0 < 0.0f) {
                nhbVar.a0 = 0.0f;
                nhbVar.m0 = false;
            }
            return true;
        }
        if (nhbVar.d0) {
            float f4 = nhbVar.f0;
            if (f4 > nhbVar.x.c && f2 > 0.0f) {
                nhbVar.f0 = (0.05f * f2) + f4;
            } else {
                nhbVar.f0 = f4 + f2;
            }
            bhb bhbVar = nhbVar.s;
            h31 h31Var2 = h31.x;
            if (h31Var2 != null && h31Var2.h == bhbVar) {
                h31Var2.b();
            }
            if (nhbVar.o0.getCurrentPeerView() != null) {
                nhbVar.o0.getCurrentPeerView().invalidate();
            }
            nhbVar.w.invalidate();
            if (nhbVar.f0 < 0.0f) {
                nhbVar.f0 = 0.0f;
                nhbVar.d0 = false;
            }
            return true;
        }
        if (nhbVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && nhbVar.X > 0.0f) || (f5 < 0.0f && nhbVar.X < 0.0f)) {
                f3 = 0.3f;
                nhbVar.X -= f2 * f3;
                bhb bhbVar2 = nhbVar.s;
                h31Var = h31.x;
                if (h31Var != null && h31Var.h == bhbVar2) {
                    h31Var.b();
                }
                nhbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        nhbVar.X -= f2 * f3;
        bhb bhbVar22 = nhbVar.s;
        h31Var = h31.x;
        if (h31Var != null) {
            h31Var.b();
        }
        nhbVar.V();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        xa8 currentPeerView;
        boolean z;
        nhb nhbVar = this.a;
        if (nhbVar.f0 == 0.0f && nhbVar.g0) {
            if (!nhbVar.y && !nhbVar.L0 && !nhbVar.m1 && !nhbVar.i1 && !nhbVar.j1) {
                xa8 w = nhbVar.w();
                if (w == null || !w.E1.f) {
                    if (motionEvent.getX() > nhbVar.w.getMeasuredWidth() * 0.33f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xa8 currentPeerView2 = nhbVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.Z0(z)) {
                        if (!nhbVar.o0.E(z)) {
                            if (z) {
                                nhbVar.o(true);
                                return false;
                            }
                            mhb mhbVar = nhbVar.A0;
                            if (mhbVar != null) {
                                mhbVar.loopBack();
                                return false;
                            }
                        } else {
                            dhb dhbVar = nhbVar.o0;
                            dhbVar.M0 = true;
                            dhbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            zoa zoaVar = dhbVar.N0;
                            gl.r(zoaVar);
                            gl.e3(zoaVar, 150L);
                            return false;
                        }
                    }
                }
            } else {
                dhb dhbVar2 = nhbVar.o0;
                if (dhbVar2 != null && (currentPeerView = dhbVar2.getCurrentPeerView()) != null) {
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
