package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class vvb implements GestureDetector.OnGestureListener {
    public final lwb a;

    public vvb(lwb lwbVar) {
        this.a = lwbVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        lwb lwbVar = this.a;
        lwbVar.j1 = false;
        if (lwbVar.v(lwbVar.s, motionEvent.getX(), motionEvent.getY(), false)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        lwb lwbVar = this.a;
        if (lwbVar.d0 != 0.0f && lwbVar.x1 == null && f2 < -1000.0f && !lwbVar.e0) {
            lwbVar.e0 = true;
            try {
                lwbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            lwbVar.R();
        }
        if (lwbVar.i0 != 0.0f) {
            if (f2 < -1000.0f) {
                lwbVar.k(true);
            } else if (f2 > 1000.0f) {
                lwbVar.k(false);
            } else {
                if (lwbVar.x.f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                lwbVar.k(z);
            }
        }
        lwbVar.j1 = true;
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        w51 w51Var;
        lwb lwbVar = this.a;
        if (!lwbVar.n0) {
            return false;
        }
        if (lwbVar.p0) {
            lwbVar.d0 += f2;
            float M = cn.M(200.0f);
            if (lwbVar.d0 > M && !lwbVar.e0) {
                lwbVar.e0 = true;
                lwbVar.R();
                try {
                    lwbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            lwbVar.h0 = Utilities.i(lwbVar.d0 / M, 1.0f, 0.0f);
            if (lwbVar.r0.getCurrentPeerView() != null) {
                lwbVar.r0.getCurrentPeerView().invalidate();
            }
            if (lwbVar.d0 < 0.0f) {
                lwbVar.d0 = 0.0f;
                lwbVar.p0 = false;
            }
            return true;
        }
        if (lwbVar.g0) {
            float f4 = lwbVar.i0;
            if (f4 > lwbVar.x.c && f2 > 0.0f) {
                lwbVar.i0 = (0.05f * f2) + f4;
            } else {
                lwbVar.i0 = f4 + f2;
            }
            zvb zvbVar = lwbVar.s;
            w51 w51Var2 = w51.x;
            if (w51Var2 != null && w51Var2.h == zvbVar) {
                w51Var2.b();
            }
            if (lwbVar.r0.getCurrentPeerView() != null) {
                lwbVar.r0.getCurrentPeerView().invalidate();
            }
            lwbVar.w.invalidate();
            if (lwbVar.i0 < 0.0f) {
                lwbVar.i0 = 0.0f;
                lwbVar.g0 = false;
            }
            return true;
        }
        if (lwbVar.Z > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && lwbVar.a0 > 0.0f) || (f5 < 0.0f && lwbVar.a0 < 0.0f)) {
                f3 = 0.3f;
                lwbVar.a0 -= f2 * f3;
                zvb zvbVar2 = lwbVar.s;
                w51Var = w51.x;
                if (w51Var != null && w51Var.h == zvbVar2) {
                    w51Var.b();
                }
                lwbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        lwbVar.a0 -= f2 * f3;
        zvb zvbVar22 = lwbVar.s;
        w51Var = w51.x;
        if (w51Var != null) {
            w51Var.b();
        }
        lwbVar.V();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        jn8 currentPeerView;
        boolean z;
        lwb lwbVar = this.a;
        if (lwbVar.i0 == 0.0f && lwbVar.j0) {
            if (!lwbVar.y && !lwbVar.O0 && !lwbVar.p1 && !lwbVar.l1 && !lwbVar.m1) {
                jn8 w = lwbVar.w();
                if (w == null || !w.s1.f) {
                    if (motionEvent.getX() > lwbVar.w.getMeasuredWidth() * 0.33f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jn8 currentPeerView2 = lwbVar.r0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (!lwbVar.r0.E(z)) {
                            if (z) {
                                lwbVar.o(true);
                                return false;
                            }
                            kwb kwbVar = lwbVar.D0;
                            if (kwbVar != null) {
                                kwbVar.loopBack();
                                return false;
                            }
                        } else {
                            bwb bwbVar = lwbVar.r0;
                            bwbVar.P0 = true;
                            bwbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            l3b l3bVar = bwbVar.Q0;
                            cn.r(l3bVar);
                            cn.h3(l3bVar, 150L);
                            return false;
                        }
                    }
                }
            } else {
                bwb bwbVar2 = lwbVar.r0;
                if (bwbVar2 != null && (currentPeerView = bwbVar2.getCurrentPeerView()) != null) {
                    currentPeerView.c0();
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
