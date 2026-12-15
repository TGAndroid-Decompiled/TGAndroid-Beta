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
public final class wi6 implements jq5, zp5, vd, lq5, xh0 {
    public final byte a;
    public final oj6 b;

    public wi6(oj6 oj6Var, byte b) {
        this.a = b;
        this.b = oj6Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, w65 w65Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        oj6 oj6Var = this.b;
        switch (b) {
            case 0:
                oj6Var.E0();
                if (oj6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-oj6Var.K) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = w65Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (oj6Var.J0 == null && oj6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = oj6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        oj6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        oj6Var.s0.playTogether(ObjectAnimator.ofFloat(oj6Var.U, View.TRANSLATION_Y, oj6Var.B0 - bm.M(10.0f)));
                        oj6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = oj6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        oj6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        oj6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        oj6Var.s0.playTogether(ObjectAnimator.ofFloat(oj6Var.U, View.TRANSLATION_Y, oj6Var.B0));
                        oj6Var.s0.start();
                        oj6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!oj6Var.K0) {
                            ImageView imageView = oj6Var.a;
                            int i = eyb.dj;
                            gzb.s(imageView, i, oj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            oj6Var.a.setTag(Integer.valueOf(i));
                            oj6Var.K0 = true;
                        }
                        t65 t65Var = oj6Var.F;
                        if (t65Var != null && (location = oj6Var.A0) != null) {
                            location.setLatitude(((kq5) t65Var.d().b).a);
                            oj6Var.A0.setLongitude(((kq5) oj6Var.F.d().b).b);
                        }
                        oj6Var.Q.L(oj6Var.A0);
                    }
                }
                return w65Var.a(motionEvent).booleanValue();
        }
    }

    @Override
    public final void b() {
        oj6 oj6Var = this.b;
        oj6Var.w0 = false;
        oj6Var.P0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        fh9 V;
        int M;
        oj6 oj6Var = this.b;
        byte b = oj6Var.N0;
        if (i == 1) {
            oj6Var.q0 = -1L;
            if (oj6Var.r0) {
                oj6Var.r0 = false;
                oj6Var.S0();
            }
            if (!oj6Var.N) {
                if ((b == 0 || b == 1) && oj6Var.R.getChildCount() > 0 && (childAt = oj6Var.R.getChildAt(0)) != null) {
                    cv cvVar = oj6Var.R;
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
                            i15 d = oj6Var.F.d();
                            oj6Var.I = ((aff) a.j()).newCameraUpdateLatLngZoom((kq5) d.b, d.a);
                            oj6Var.R.B0(0, top + M, null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        oj6 oj6Var = this.b;
        switch (b) {
            case 4:
                if (oj6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        oj6Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (oj6Var.getParentActivity() != null) {
                    try {
                        oj6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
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
        oj6 oj6Var = this.b;
        oj6Var.F0(location);
        oj6Var.getLocationController().n(location, oj6Var.l0);
        oj6Var.l0 = false;
    }
}
