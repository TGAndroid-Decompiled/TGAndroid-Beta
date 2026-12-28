package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.location.Location;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.a;
public final class zi6 implements mq5, cq5, re, oq5, ni0 {
    public final byte a;
    public final qj6 b;

    public zi6(qj6 qj6Var, byte b) {
        this.a = b;
        this.b = qj6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, m85 m85Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        qj6 qj6Var = this.b;
        switch (b) {
            case 0:
                qj6Var.L0();
                if (qj6Var.N != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-qj6Var.N) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = m85Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (qj6Var.M0 == null && qj6Var.K0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = qj6Var.v0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        qj6Var.v0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        qj6Var.v0.playTogether(ObjectAnimator.ofFloat(qj6Var.X, View.TRANSLATION_Y, qj6Var.E0 - nm.M(10.0f)));
                        qj6Var.v0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = qj6Var.v0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        qj6Var.N = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        qj6Var.v0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        qj6Var.v0.playTogether(ObjectAnimator.ofFloat(qj6Var.X, View.TRANSLATION_Y, qj6Var.E0));
                        qj6Var.v0.start();
                        qj6Var.T.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!qj6Var.N0) {
                            ImageView imageView = qj6Var.a;
                            int i = aje.dj;
                            cke.s(imageView, i, qj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            qj6Var.a.setTag(Integer.valueOf(i));
                            qj6Var.N0 = true;
                        }
                        j85 j85Var = qj6Var.I;
                        if (j85Var != null && (location = qj6Var.D0) != null) {
                            location.setLatitude(((nq5) j85Var.d().b).a);
                            qj6Var.D0.setLongitude(((nq5) qj6Var.I.d().b).b);
                        }
                        qj6Var.T.L(qj6Var.D0);
                    }
                }
                return m85Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        qj6 qj6Var = this.b;
        qj6Var.z0 = false;
        qj6Var.W0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        kg9 W;
        int M;
        qj6 qj6Var = this.b;
        byte b = qj6Var.Q0;
        if (i == 1) {
            qj6Var.t0 = -1L;
            if (qj6Var.u0) {
                qj6Var.u0 = false;
                qj6Var.Z0();
            }
            if (!qj6Var.Q) {
                if ((b == 0 || b == 1) && qj6Var.U.getChildCount() > 0 && (childAt = qj6Var.U.getChildAt(0)) != null) {
                    ov ovVar = qj6Var.U;
                    View I = ovVar.I(childAt);
                    if (I == null) {
                        W = null;
                    } else {
                        W = ovVar.W(I);
                    }
                    if (W != null && W.b() == 0) {
                        if (b == 0) {
                            M = 0;
                        } else {
                            M = nm.M(66.0f);
                        }
                        int top = childAt.getTop();
                        if (top < (-M)) {
                            l25 d = qj6Var.I.d();
                            qj6Var.L = ((q7i) a.j()).newCameraUpdateLatLngZoom((nq5) d.b, d.a);
                            qj6Var.U.C0(0, top + M, null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        qj6 qj6Var = this.b;
        qj6Var.M0(location);
        qj6Var.getLocationController().n(location, qj6Var.o0);
        qj6Var.o0 = false;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        qj6 qj6Var = this.b;
        switch (b) {
            case 4:
                if (qj6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        qj6Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (qj6Var.getParentActivity() != null) {
                    try {
                        qj6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
        }
    }
}
