package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class xlb implements GestureDetector.OnGestureListener {
    public final nmb a;

    public xlb(nmb nmbVar) {
        this.a = nmbVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        nmb nmbVar = this.a;
        nmbVar.g1 = false;
        if (nmbVar.v(nmbVar.s, motionEvent.getX(), motionEvent.getY(), false)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        nmb nmbVar = this.a;
        if (nmbVar.a0 != 0.0f && nmbVar.u1 == null && f2 < -1000.0f && !nmbVar.b0) {
            nmbVar.b0 = true;
            try {
                nmbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            nmbVar.R();
        }
        if (nmbVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                nmbVar.k(true);
            } else if (f2 > 1000.0f) {
                nmbVar.k(false);
            } else {
                if (nmbVar.x.f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                nmbVar.k(z);
            }
        }
        nmbVar.g1 = true;
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        e41 e41Var;
        nmb nmbVar = this.a;
        if (!nmbVar.k0) {
            return false;
        }
        if (nmbVar.m0) {
            nmbVar.a0 += f2;
            float M = bm.M(200.0f);
            if (nmbVar.a0 > M && !nmbVar.b0) {
                nmbVar.b0 = true;
                nmbVar.R();
                try {
                    nmbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            nmbVar.e0 = Utilities.i(nmbVar.a0 / M, 1.0f, 0.0f);
            if (nmbVar.o0.getCurrentPeerView() != null) {
                nmbVar.o0.getCurrentPeerView().invalidate();
            }
            if (nmbVar.a0 < 0.0f) {
                nmbVar.a0 = 0.0f;
                nmbVar.m0 = false;
            }
            return true;
        }
        if (nmbVar.d0) {
            float f4 = nmbVar.f0;
            if (f4 > nmbVar.x.c && f2 > 0.0f) {
                nmbVar.f0 = (0.05f * f2) + f4;
            } else {
                nmbVar.f0 = f4 + f2;
            }
            bmb bmbVar = nmbVar.s;
            e41 e41Var2 = e41.x;
            if (e41Var2 != null && e41Var2.h == bmbVar) {
                e41Var2.b();
            }
            if (nmbVar.o0.getCurrentPeerView() != null) {
                nmbVar.o0.getCurrentPeerView().invalidate();
            }
            nmbVar.w.invalidate();
            if (nmbVar.f0 < 0.0f) {
                nmbVar.f0 = 0.0f;
                nmbVar.d0 = false;
            }
            return true;
        }
        if (nmbVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && nmbVar.X > 0.0f) || (f5 < 0.0f && nmbVar.X < 0.0f)) {
                f3 = 0.3f;
                nmbVar.X -= f2 * f3;
                bmb bmbVar2 = nmbVar.s;
                e41Var = e41.x;
                if (e41Var != null && e41Var.h == bmbVar2) {
                    e41Var.b();
                }
                nmbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        nmbVar.X -= f2 * f3;
        bmb bmbVar22 = nmbVar.s;
        e41Var = e41.x;
        if (e41Var != null) {
            e41Var.b();
        }
        nmbVar.V();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ef8 currentPeerView;
        boolean z;
        nmb nmbVar = this.a;
        if (nmbVar.f0 == 0.0f && nmbVar.g0) {
            if (!nmbVar.y && !nmbVar.L0 && !nmbVar.m1 && !nmbVar.i1 && !nmbVar.j1) {
                ef8 w = nmbVar.w();
                if (w == null || !w.p1.f) {
                    if (motionEvent.getX() > nmbVar.w.getMeasuredWidth() * 0.33f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ef8 currentPeerView2 = nmbVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (!nmbVar.o0.E(z)) {
                            if (z) {
                                nmbVar.o(true);
                                return false;
                            }
                            mmb mmbVar = nmbVar.A0;
                            if (mmbVar != null) {
                                mmbVar.loopBack();
                                return false;
                            }
                        } else {
                            dmb dmbVar = nmbVar.o0;
                            dmbVar.M0 = true;
                            dmbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            aua auaVar = dmbVar.N0;
                            bm.r(auaVar);
                            bm.g3(auaVar, 150L);
                            return false;
                        }
                    }
                }
            } else {
                dmb dmbVar2 = nmbVar.o0;
                if (dmbVar2 != null && (currentPeerView = dmbVar2.getCurrentPeerView()) != null) {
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
