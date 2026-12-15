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
public final class yi6 implements lq5, bq5, vd, nq5, xh0 {
    public final byte a;
    public final qj6 b;

    public yi6(qj6 qj6Var, byte b) {
        this.a = b;
        this.b = qj6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, y65 y65Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        qj6 qj6Var = this.b;
        switch (b) {
            case 0:
                qj6Var.E0();
                if (qj6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-qj6Var.K) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = y65Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (qj6Var.J0 == null && qj6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = qj6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        qj6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        qj6Var.s0.playTogether(ObjectAnimator.ofFloat(qj6Var.U, View.TRANSLATION_Y, qj6Var.B0 - bm.M(10.0f)));
                        qj6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = qj6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        qj6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        qj6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        qj6Var.s0.playTogether(ObjectAnimator.ofFloat(qj6Var.U, View.TRANSLATION_Y, qj6Var.B0));
                        qj6Var.s0.start();
                        qj6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!qj6Var.K0) {
                            ImageView imageView = qj6Var.a;
                            int i = gyb.dj;
                            izb.s(imageView, i, qj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            qj6Var.a.setTag(Integer.valueOf(i));
                            qj6Var.K0 = true;
                        }
                        v65 v65Var = qj6Var.F;
                        if (v65Var != null && (location = qj6Var.A0) != null) {
                            location.setLatitude(((mq5) v65Var.d().b).a);
                            qj6Var.A0.setLongitude(((mq5) qj6Var.F.d().b).b);
                        }
                        qj6Var.Q.L(qj6Var.A0);
                    }
                }
                return y65Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        qj6 qj6Var = this.b;
        qj6Var.w0 = false;
        qj6Var.P0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        hh9 V;
        int M;
        qj6 qj6Var = this.b;
        byte b = qj6Var.N0;
        if (i == 1) {
            qj6Var.q0 = -1L;
            if (qj6Var.r0) {
                qj6Var.r0 = false;
                qj6Var.S0();
            }
            if (!qj6Var.N) {
                if ((b == 0 || b == 1) && qj6Var.R.getChildCount() > 0 && (childAt = qj6Var.R.getChildAt(0)) != null) {
                    cv cvVar = qj6Var.R;
                    View H = cvVar.H(childAt);
                    if (H == null) {
                        V = null;
                    } else {
                        V = cvVar.V(H);
                    }
                    if (V != null && V.b() == 0) {
                        if (b == 0) {
                            M = 0;
                        } else {
                            M = bm.M(66.0f);
                        }
                        int top = childAt.getTop();
                        if (top < (-M)) {
                            k15 d = qj6Var.F.d();
                            qj6Var.I = ((cff) a.j()).newCameraUpdateLatLngZoom((mq5) d.b, d.a);
                            qj6Var.R.B0(0, top + M, null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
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
                        cg4.g(e, true);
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

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        qj6 qj6Var = this.b;
        qj6Var.F0(location);
        qj6Var.getLocationController().n(location, qj6Var.l0);
        qj6Var.l0 = false;
    }
}
