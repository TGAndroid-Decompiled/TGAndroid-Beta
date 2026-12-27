package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.IMapsProvider;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public class xp6 extends e implements a38 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public bu2 F0;
    public lc5 G0;
    public boolean H;
    public boolean H0;
    public mc5 I;
    public sv5 I0;
    public uv5 J;
    public fp6 J0;
    public zv5 K;
    public b2c K0;
    public uv5 L;
    public b2c L0;
    public boolean M;
    public vh7 M0;
    public float N;
    public boolean N0;
    public ti4 O;
    public boolean O0;
    public double P;
    public tp6 P0;
    public boolean Q;
    public final byte Q0;
    public qe9 R;
    public int R0;
    public b6 S;
    public rp6 S0;
    public np6 T;
    public gp6 T0;
    public cw U;
    public qp6 U0;
    public oo9 V;
    public mh5 V0;
    public x72 W;
    public TL_stories.MediaArea W0;
    public View X;
    public boolean X0;
    public xh6 Y;
    public boolean Y0;
    public u4b Z;
    public Boolean Z0;
    public ImageView a;
    public FrameLayout a0;
    public TextView b;
    public FrameLayout b0;
    public ImageView c;
    public eo0 c0;
    public u4b d;
    public final RectF d0;
    public LinearLayout e;
    public int e0;
    public ImageView f;
    public int f0;
    public TextureView g0;
    public TextView h;
    public vx6 h0;
    public final RectF i0;
    public final Paint j0;
    public int k0;
    public boolean l0;
    public boolean m0;
    public TextView n;
    public boolean n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public u4b r;
    public final ArrayList r0;
    public ns5 s;
    public final fv6 s0;
    public long t0;
    public boolean u0;
    public AnimatorSet v0;
    public boolean w;
    public boolean w0;
    public final UndoView[] x;
    public boolean x0;
    public boolean y;
    public boolean y0;
    public boolean z0;

    public xp6(int i) {
        super(null);
        this.x = new UndoView[2];
        this.d0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new Paint();
        this.m0 = true;
        this.n0 = false;
        this.o0 = true;
        this.q0 = true;
        this.r0 = new ArrayList();
        this.s0 = new fv6();
        this.t0 = -1L;
        this.w0 = true;
        this.R0 = (an.q.x - a.getCurrentActionBarHeight()) - an.M(66.0f);
        this.Y0 = true;
        this.Q0 = i;
        an.b0();
    }

    public static cw5 H0(cw5 cw5Var, double d, double d2) {
        double d3 = cw5Var.a;
        return new cw5(d3 + Math.toDegrees(d / 6366198.0d), cw5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public static View t0(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View t0 = t0(viewGroup.getChildAt(i), cls);
                if (t0 != null) {
                    return t0;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean A0() {
        if ((getResourceProvider() == null && ord.I.o()) || an.B(getThemedColor(ord.X5)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void B0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.W.H(i);
        if (H != null && H.icon != null && this.I != null) {
            this.N0 = true;
            this.simpleActionBar.y(true);
            boolean equals = "pin".equals(H.icon);
            mc5 mc5Var = this.I;
            if (equals) {
                e = mc5Var.e();
                f = 4.0f;
            } else {
                e = mc5Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            mc5 mc5Var2 = this.I;
            IMapsProvider j = org.telegram.messenger.a.j();
            TLRPC.GeoPoint geoPoint = H.geo;
            mc5Var2.b(((yhg) j).newCameraUpdateLatLngZoom(new cw5(geoPoint.lat, geoPoint._long), f2));
            Location location = this.D0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.D0.setLongitude(H.geo._long);
            }
            this.T.L(this.D0);
        }
    }

    public final void C0() {
        gp6 gp6Var;
        getLocationController().j(this.p0);
        if (!this.isPaused && (gp6Var = this.T0) != null) {
            an.i3(gp6Var, 5000L);
        }
    }

    public final void D0() {
        this.glassEngine.g();
    }

    public final void E0(int i, TLRPC.User user, boolean z) {
        int i2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (z) {
            kq6 h = getLocationController().h(this.p0);
            if (h != null) {
                a5d a5dVar = new a5d();
                a5dVar.peer = getMessagesController().n1(h.a);
                a5dVar.id = h.b;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                a5dVar.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                Location location = lq6.f(this.currentAccount).s;
                a5dVar.media.geo_point.lat = an.c0(location.getLatitude());
                a5dVar.media.geo_point._long = an.c0(location.getLongitude());
                a5dVar.media.geo_point.accuracy_radius = (int) location.getAccuracy();
                TLRPC.InputMedia inputMedia = a5dVar.media;
                TLRPC.InputGeoPoint inputGeoPoint = inputMedia.geo_point;
                if (inputGeoPoint.accuracy_radius != 0) {
                    inputGeoPoint.flags |= 1;
                }
                int i3 = h.g;
                int i4 = h.f;
                if (i3 != i4) {
                    inputMedia.proximity_notification_radius = i4;
                    inputMedia.flags |= 8;
                }
                inputMedia.heading = lq6.e(location);
                TLRPC.InputMedia inputMedia2 = a5dVar.media;
                int i5 = inputMedia2.flags;
                inputMedia2.flags = i5 | 4;
                int i6 = Integer.MAX_VALUE;
                if (i == Integer.MAX_VALUE) {
                    i2 = Integer.MAX_VALUE;
                } else {
                    i2 = h.d + i;
                }
                h.d = i2;
                inputMedia2.period = i2;
                if (i != Integer.MAX_VALUE) {
                    i6 = h.c + i;
                }
                h.c = i6;
                inputMedia2.flags = i5 | 6;
                vh7 vh7Var = h.h;
                if (vh7Var != null && (message = vh7Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().w1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(a5dVar, null);
                e38.e().k(e38.M4, new Object[0]);
                return;
            }
            return;
        }
        Q0(i, 0, user);
    }

    public final void F0() {
        this.glassEngine.g();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void G0() {
        SharedPreferences g1;
        int i;
        ImageView imageView = this.c;
        if (imageView != null && imageView.getVisibility() == 0 && !this.H && (i = (g1 = kq7.g1()).getInt("proximityhint", 0)) < 3) {
            g1.edit().putInt("proximityhint", i + 1).commit();
            if (dm3.D(this.p0)) {
                this.s.v(qo6.a0("ProximityTooltioUser", null, 2131746176, zfe.k(getMessagesController().b2(Long.valueOf(this.p0)), true)));
            } else {
                this.s.v(qo6.M0(2131746177, null));
            }
            this.s.y();
        }
    }

    public final boolean I0() {
        GLSurfaceView gLSurfaceView;
        zv5 zv5Var = this.K;
        if (zv5Var != null && (gLSurfaceView = (GLSurfaceView) ((jq2) zv5Var).f) != null && !this.M) {
            gLSurfaceView.queueEvent(new hc6(this, gLSurfaceView, (byte) 23));
            return true;
        }
        return false;
    }

    public final void J0(sp6 sp6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (sp6Var != null && (message = sp6Var.b) != null) {
            TLRPC.GeoPoint geoPoint = message.media.geo;
            d = geoPoint.lat;
            d2 = geoPoint._long;
        } else {
            vh7 vh7Var = this.M0;
            if (vh7Var != null) {
                TLRPC.GeoPoint geoPoint2 = vh7Var.k.media.geo;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            } else {
                TLRPC.GeoPoint geoPoint3 = this.K0.geo_point;
                d = geoPoint3.lat;
                d2 = geoPoint3._long;
            }
        }
        boolean z = a41.a;
        org.telegram.messenger.a.q();
        if (this.C0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.C0.getLatitude()), Double.valueOf(this.C0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                mk4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    public final void K0(final boolean z) {
        final TLRPC.User user;
        if (this.P0 != null && !r0() && getParentActivity() != null && this.C0 != null && o0()) {
            if (dm3.D(this.p0)) {
                user = getMessagesController().b2(Long.valueOf(this.p0));
            } else {
                user = null;
            }
            showDialog(dl.B(getParentActivity(), z, user, new ts7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    xp6.this.E0(i, user, z2);
                }
            }, null));
        }
    }

    public final void L0() {
        SurfaceView surfaceView;
        SurfaceView surfaceView2;
        if (this.h0 != null && this.K != null) {
            TextureView textureView = this.g0;
            if ((textureView == null || !textureView.isAttachedToWindow()) && ((surfaceView = this.h0.d) == null || !surfaceView.isAttachedToWindow())) {
                pga pgaVar = (pga) ((jq2) this.K).b;
                TextureView textureView2 = (TextureView) t0(pgaVar, TextureView.class);
                this.g0 = textureView2;
                vx6 vx6Var = this.h0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) t0(pgaVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (vx6Var.d != surfaceView2) {
                    vx6Var.d = surfaceView2;
                    vx6Var.c();
                }
                TextureView textureView3 = this.g0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof up6)) {
                        this.g0.setSurfaceTextureListener(new up6(this, surfaceTextureListener));
                    }
                }
                X0();
            }
            TextureView textureView4 = this.g0;
            if (textureView4 == null) {
                this.h0.c();
                return;
            }
            TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
            if (!(surfaceTextureListener2 instanceof up6)) {
                this.g0.setSurfaceTextureListener(new up6(this, surfaceTextureListener2));
            }
        }
    }

    public final void M0(Location location) {
        if (location == null) {
            return;
        }
        this.C0 = new Location(location);
        sp6 sp6Var = (sp6) this.s0.f(getUserConfig().e());
        kq6 h = getLocationController().h(this.p0);
        if (sp6Var != null && h != null && sp6Var.b.id == h.b) {
            cw5 cw5Var = new cw5(location.getLatitude(), location.getLongitude());
            sp6Var.e.b(cw5Var);
            lc5 lc5Var = sp6Var.f;
            if (lc5Var != null) {
                lc5Var.b(cw5Var);
            }
            if (this.t0 == sp6Var.a) {
                this.I.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(sp6Var.e.a()));
            }
        }
        if (this.M0 == null && this.K0 == null && this.I != null) {
            cw5 cw5Var2 = new cw5(location.getLatitude(), location.getLongitude());
            np6 np6Var = this.T;
            if (np6Var != null) {
                np6Var.M(this.C0);
            }
            if (!this.N0) {
                this.D0 = new Location(location);
                if (this.O0) {
                    this.I.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(cw5Var2));
                } else {
                    this.O0 = true;
                    this.I.h(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(cw5Var2, this.I.e() - 4.0f));
                }
            }
        } else {
            this.T.M(this.C0);
        }
        qe9 qe9Var = this.R;
        if (qe9Var != null) {
            qe9Var.c(true);
        }
        ti4 ti4Var = this.O;
        if (ti4Var != null) {
            double latitude = this.C0.getLatitude();
            double longitude = this.C0.getLongitude();
            fm2 fm2Var = (fm2) ti4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            fm2Var.getClass();
            try {
                iyg iygVar = (iyg) fm2Var.a;
                Parcel R = iygVar.R();
                qsf.b(R, latLng);
                iygVar.V(R, 3);
            } catch (RemoteException e) {
                yaf.j(e);
                return;
            }
        }
        bu2 bu2Var = this.F0;
        if (bu2Var != null) {
            bu2Var.a(this.C0);
        }
        Y0(true);
        Z0();
    }

    public final void N0(View view) {
        eo0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(r1g.m(getResourceProvider()));
        c.s(an.M(23.0f));
        c.r(an.M(6.0f));
        view.setBackground(c);
        m6h.a(view);
    }

    public final void O0(vh7 vh7Var) {
        this.M0 = vh7Var;
        this.p0 = vh7.E0(vh7Var.k);
    }

    public final void P0(sp6 sp6Var) {
        if (sp6Var.h == null) {
            TLRPC.User user = sp6Var.c;
            TLRPC.Chat chat = sp6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            je0 je0Var = new je0((krd) null);
            if (user != null) {
                je0Var.q(user);
            } else {
                je0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.k1 = new j04(this, sp6Var, (byte) 23);
            imageReceiver.H();
            if (user == null) {
                user = chat;
            }
            imageReceiver.T(user, je0Var, null);
            sp6Var.h = imageReceiver;
        }
    }

    public final void Q0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = an.c0(this.C0.getLatitude());
        tL_messageMediaGeoLive.geo._long = an.c0(this.C0.getLongitude());
        tL_messageMediaGeoLive.heading = lq6.e(this.C0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.P0.b(tL_messageMediaGeoLive, this.Q0, true, 0, 0L);
        if (i2 > 0) {
            this.R.P = true;
            this.c.setImageResource(2131232226);
            qe9 qe9Var = this.R;
            if (qe9Var != null) {
                qe9Var.a();
            }
            z0().k(0L, 24, Integer.valueOf(i2), user, null, null);
            return;
        }
        finishFragment();
    }

    public final void R0(boolean z, boolean z2) {
        float f;
        float f2;
        Boolean bool = this.Z0;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.Z0 = Boolean.valueOf(z);
        TextView textView = this.b;
        float f3 = 0.0f;
        int i = 0;
        float f4 = 0.7f;
        if (!z2) {
            if (!z) {
                i = 8;
            }
            textView.setVisibility(i);
            TextView textView2 = this.b;
            if (z) {
                f3 = 1.0f;
            }
            textView2.setAlpha(f3);
            TextView textView3 = this.b;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.7f;
            }
            textView3.setScaleX(f2);
            TextView textView4 = this.b;
            if (z) {
                f4 = 1.0f;
            }
            textView4.setScaleY(f4);
            return;
        }
        textView.setVisibility(0);
        ViewPropertyAnimator animate = this.b.animate();
        if (z) {
            f3 = 1.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f3);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.7f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f);
        if (z) {
            f4 = 1.0f;
        }
        scaleX.scaleY(f4).setInterpolator(d93.h).setDuration(420L).withEndAction(new lfe((byte) 24, this, z)).start();
    }

    public final void S0() {
        if (this.I != null && this.B0) {
            bu2 bu2Var = this.F0;
            if (bu2Var == null) {
                try {
                    SensorManager sensorManager = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                    if (sensorManager != null) {
                        if (sensorManager.getDefaultSensor(11) == null) {
                            if (sensorManager.getDefaultSensor(2) != null) {
                                if (sensorManager.getDefaultSensor(1) == null) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        bu2Var = new bu2(new fp6(this, (byte) 3));
                        this.F0 = bu2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            }
            bu2Var.a(this.C0);
            bu2 bu2Var2 = this.F0;
            if (!bu2Var2.f) {
                try {
                    if (bu2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        bu2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            bu2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                bu2Var2.d = bu2Var2.b.getDefaultSensor(1);
                                bu2Var2.e = bu2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = bu2Var2.c;
                    if (sensor != null) {
                        bu2Var2.b.registerListener(bu2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = bu2Var2.d;
                        if (sensor2 != null && bu2Var2.e != null) {
                            bu2Var2.b.registerListener(bu2Var2, sensor2, 1);
                            bu2Var2.b.registerListener(bu2Var2, bu2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    bu2Var2.f = true;
                    bu2Var2.L = 0L;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
            }
        }
    }

    public final void T0() {
        if (this.B0 && !this.n0) {
            if (this.J0 == null) {
                sv5 onCreateLocationRequest = ((t63) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.I0 = onCreateLocationRequest;
                ((hc5) onCreateLocationRequest).c();
                ((hc5) this.I0).b();
                ((hc5) this.I0).a();
                this.J0 = new fp6(this, (byte) 2);
            }
            try {
                ((t63) org.telegram.messenger.a.i()).requestLocationUpdates(this.I0, this.J0);
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public final void U0() {
        bu2 bu2Var = this.F0;
        if (bu2Var != null && bu2Var.f) {
            bu2Var.f = false;
            bu2Var.x = false;
            try {
                bu2Var.b.unregisterListener(bu2Var);
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public final void V0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        pp9 N = this.U.N(0);
        if (N != null) {
            i = (int) N.a.getY();
            i2 = Math.min(i, 0) + this.R0;
            this.e0 = (this.R0 + i) - this.k0;
        } else {
            i = -this.S.getMeasuredHeight();
            this.e0 = -an.M(41.0f);
            i2 = 0;
        }
        this.U.invalidate();
        if (((FrameLayout.LayoutParams) this.S.getLayoutParams()) != null) {
            zv5 zv5Var = this.K;
            int i4 = 4;
            if (i2 <= 0) {
                if (((pga) ((jq2) zv5Var).b).getVisibility() == 0) {
                    ((pga) ((jq2) this.K).b).setVisibility(4);
                    this.S.setVisibility(4);
                }
            } else if (((pga) ((jq2) zv5Var).b).getVisibility() == 4) {
                ((pga) ((jq2) this.K).b).setVisibility(0);
                this.S.setVisibility(0);
            }
            this.S.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((pga) ((jq2) this.K).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.a0;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((qz6.z(53.0f, i2 - this.k0, an.M(46.0f) + wi0.h(this.mSystemInsets.b)) - an.M(7.0f)) / an.M(48.0f));
                FrameLayout frameLayout2 = this.a0;
                frameLayout2.setAlpha(l);
                int i6 = (l > 0.0f ? 1 : (l == 0.0f ? 0 : -1));
                if (i6 > 0) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                frameLayout2.setVisibility(i3);
                FrameLayout frameLayout3 = this.b0;
                frameLayout3.setAlpha(l);
                if (i6 > 0) {
                    i4 = 0;
                }
                frameLayout3.setVisibility(i4);
                X0();
            }
            View view = this.X;
            if (view != null) {
                if (view.getTag() != null) {
                    f = 69.0f;
                }
                int M = ((i2 / 2) + (i5 - an.M(f))) - (this.k0 / 2);
                this.E0 = M;
                view.setTranslationY(M);
            }
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((pga) ((jq2) this.K).b).getLayoutParams()) != null && layoutParams.height != x0()) {
                layoutParams.height = x0();
                mc5 mc5Var = this.I;
                if (mc5Var != null) {
                    mc5Var.n(an.M(70.0f), 0, an.M(70.0f), w0());
                }
                ((pga) ((jq2) this.K).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void W0() {
        if (this.x0) {
            boolean z = this.z0;
            oo9 oo9Var = this.V;
            if (z) {
                oo9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.V.setVisibility(8);
                return;
            }
            oo9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void X0() {
        zv5 zv5Var;
        boolean z;
        b6 b6Var;
        vx6 vx6Var = this.h0;
        if (vx6Var != null && (zv5Var = this.K) != null) {
            pga pgaVar = (pga) ((jq2) zv5Var).b;
            if (this.g0 == null && this.B0 && !isFinishing() && (b6Var = this.S) != null && b6Var.getVisibility() == 0 && pgaVar.getParent() != null && pgaVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (vx6Var.g != z) {
                vx6Var.g = z;
                if (z) {
                    vx6Var.c();
                } else {
                    vx6Var.f();
                }
            }
        }
    }

    public final void Y0(boolean z) {
        Location location;
        boolean z2;
        float f;
        int i;
        if (this.I != null && (location = this.C0) != null) {
            bu2 bu2Var = this.F0;
            if (bu2Var != null && bu2Var.K) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                lc5 lc5Var = this.G0;
                int i2 = 2131231659;
                if (lc5Var == null) {
                    hk3 hk3Var = (hk3) ((yhg) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((wy6) hk3Var.b).a = new LatLng(this.C0.getLatitude(), this.C0.getLongitude());
                    wy6 wy6Var = (wy6) hk3Var.b;
                    wy6Var.r = true;
                    wy6Var.e = 0.5f;
                    wy6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231660;
                    } else {
                        i = 2131231659;
                    }
                    wy6Var.d = z0g.b(i);
                    this.G0 = this.I.a(hk3Var);
                    this.H0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.C0.getLongitude();
                    vy6 vy6Var = lc5Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    vy6Var.getClass();
                    try {
                        kth kthVar = (kth) vy6Var.a;
                        Parcel R = kthVar.R();
                        qsf.b(R, latLng);
                        kthVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                lc5 lc5Var2 = this.G0;
                if (lc5Var2 != null) {
                    if (z2 != this.H0) {
                        if (z2) {
                            i2 = 2131231660;
                        }
                        lc5Var2.a.a(z0g.b(i2));
                        this.H0 = z2;
                    }
                    lc5 lc5Var3 = this.G0;
                    if (z2) {
                        f = this.F0.J;
                    } else {
                        f = 0.0f;
                    }
                    lc5Var3.c(f);
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
        }
    }

    public final void Z0() {
        int i;
        boolean z;
        TLRPC.MessageMedia messageMedia;
        int i2;
        if (this.b == null) {
            return;
        }
        boolean z2 = false;
        if (this.u0) {
            R0(false, true);
            u0();
            return;
        }
        if (getConnectionsManager() != null) {
            i = getConnectionsManager().getCurrentTime();
        } else {
            i = 0;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            TLRPC.Message message = ((sp6) arrayList.get(i4)).b;
            if (message != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                i3++;
            }
        }
        if (this.s0.f(getUserConfig().e()) != null) {
            z = true;
        } else {
            z = false;
        }
        if (this.C0 != null && !z) {
            i3++;
        }
        if (i3 >= 2) {
            z2 = true;
        }
        R0(z2, true);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.h5));
        hashSet.add(Integer.valueOf(ord.U6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.Bi));
        hashSet.add(Integer.valueOf(ord.Xi));
        hashSet.add(Integer.valueOf(ord.aj));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.qj));
        hashSet.add(Integer.valueOf(ord.oj));
        hashSet.add(Integer.valueOf(ord.pj));
    }

    @Override
    public final android.view.View createView(android.content.Context r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp6.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        np6 np6Var;
        long E0;
        np6 np6Var2;
        if (i == e38.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == e38.E4) {
            this.n0 = false;
            np6 np6Var3 = this.T;
            if (np6Var3 != null) {
                np6Var3.O(false, false);
            }
            T0();
        } else if (i == e38.F4) {
            this.n0 = true;
            np6 np6Var4 = this.T;
            if (np6Var4 != null) {
                np6Var4.O(true, false);
            }
        } else if (i == e38.M4) {
            np6 np6Var5 = this.T;
            if (np6Var5 != null) {
                np6Var5.f();
            }
            Z0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.p0 && this.M0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    vh7 vh7Var = (vh7) arrayList.get(i3);
                    boolean O3 = vh7Var.O3();
                    TLRPC.Message message = vh7Var.k;
                    if (O3) {
                        k0(message);
                        z = true;
                    } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && dm3.D(vh7.E0(message))) {
                        this.c.setImageResource(2131232225);
                        ti4 ti4Var = this.O;
                        if (ti4Var != null) {
                            ti4Var.z();
                            this.O = null;
                        }
                    }
                }
                if (z && (np6Var2 = this.T) != null) {
                    np6Var2.N(this.r0);
                }
            }
        } else if (i == e38.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.p0 && this.M0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    vh7 vh7Var2 = (vh7) arrayList2.get(i4);
                    if (vh7Var2.O3()) {
                        TLRPC.Message message2 = vh7Var2.k;
                        TLRPC.Peer peer = message2.from_id;
                        if (peer != null) {
                            E0 = vh7.F1(peer);
                        } else {
                            E0 = vh7.E0(message2);
                        }
                        sp6 sp6Var = (sp6) this.s0.f(E0);
                        if (sp6Var != null) {
                            kq6 h = getLocationController().h(longValue);
                            if (h == null || h.b != vh7Var2.i1()) {
                                TLRPC.Message message3 = vh7Var2.k;
                                sp6Var.b = message3;
                                TLRPC.GeoPoint geoPoint = message3.media.geo;
                                cw5 cw5Var = new cw5(geoPoint.lat, geoPoint._long);
                                sp6Var.e.b(cw5Var);
                                if (this.t0 == sp6Var.a) {
                                    this.I.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(sp6Var.e.a()));
                                }
                                lc5 lc5Var = sp6Var.f;
                                if (lc5Var != null) {
                                    lc5Var.a();
                                    sp6Var.f.b(cw5Var);
                                    int i5 = vh7Var2.k.media.heading;
                                    if (i5 != 0) {
                                        sp6Var.f.c(i5);
                                        if (!sp6Var.g) {
                                            sp6Var.f.a.a(z0g.b(2131231660));
                                            sp6Var.g = true;
                                        }
                                    } else if (sp6Var.g) {
                                        sp6Var.f.c(0.0f);
                                        sp6Var.f.a.a(z0g.b(2131231659));
                                        sp6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (np6Var = this.T) != null) {
                    np6Var.f();
                    qe9 qe9Var = this.R;
                    if (qe9Var != null) {
                        qe9Var.c(true);
                    }
                }
                if (z2) {
                    Z0();
                }
            }
        }
    }

    @Override
    public final boolean finishFragment(boolean z) {
        if (I0()) {
            return false;
        }
        return super.finishFragment(z);
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            UndoView[] undoViewArr = this.x;
            if (i >= undoViewArr.length) {
                break;
            }
            arrayList.add(new ssd(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.oj));
            i++;
        }
        arrayList.add(new ssd(this.U, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b5));
        u4b u4bVar = this.r;
        if (u4bVar != null) {
            editTextBoldCursor = u4bVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new ssd(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.d5));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.bj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.cj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.hj));
        arrayList.add(new ssd(this.U, 393216, new Class[]{gna.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.Wi));
        arrayList.add(new ssd(this.U, 393216, new Class[]{gna.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.Zi));
        arrayList.add(new ssd(this.U, 393248, new Class[]{gna.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.Vi));
        arrayList.add(new ssd(this.U, 393248, new Class[]{gna.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.Yi));
        arrayList.add(new ssd(this.U, 196608, new Class[]{mq6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rsd) null, ord.zi));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (gr2.h(getThemedColor(ord.X5)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final sp6 k0(TLRPC.Message message) {
        sp6 sp6Var;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long F1 = vh7.F1(message.from_id);
        fv6 fv6Var = this.s0;
        sp6 sp6Var2 = (sp6) fv6Var.f(F1);
        if (sp6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                obj.c = getMessagesController().b2(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long E0 = vh7.E0(message);
                if (dm3.D(E0)) {
                    obj.c = getMessagesController().b2(Long.valueOf(E0));
                } else {
                    obj.d = getMessagesController().O0(Long.valueOf(-E0));
                }
                obj.a = E0;
            }
            P0(obj);
            try {
                hk3 hk3Var = (hk3) ((yhg) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                wy6 wy6Var = (wy6) hk3Var.b;
                ((wy6) hk3Var.b).a = new LatLng(d, d2);
                Bitmap q0 = q0(obj);
                sp6Var = obj;
                if (q0 != null) {
                    wy6Var.d = z0g.a(q0);
                    wy6Var.e = 0.5f;
                    wy6Var.f = 0.8010882f;
                    obj.e = this.I.a(hk3Var);
                    if (!zfe.D(obj.c)) {
                        hk3 hk3Var2 = (hk3) ((yhg) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((wy6) hk3Var2.b).a = new LatLng(d, d2);
                        wy6 wy6Var2 = (wy6) hk3Var2.b;
                        wy6Var2.r = true;
                        wy6Var2.e = 0.5f;
                        wy6Var2.f = 0.5f;
                        lc5 a = this.I.a(hk3Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(z0g.b(2131231660));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(z0g.b(2131231659));
                            obj.g = false;
                        }
                    }
                    this.r0.add(obj);
                    fv6Var.k(obj.a, obj);
                    kq6 h = getLocationController().h(this.p0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    sp6Var = obj;
                    sp6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        sp6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.C0;
                            sp6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.C0.getLongitude();
                                vy6 vy6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                vy6Var.getClass();
                                try {
                                    kth kthVar = (kth) vy6Var.a;
                                    Parcel R = kthVar.R();
                                    qsf.b(R, latLng);
                                    kthVar.V(R, 3);
                                    sp6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
                sp6Var = obj;
            }
        } else {
            sp6Var2.b = message;
            vy6 vy6Var2 = sp6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            vy6Var2.getClass();
            try {
                kth kthVar2 = (kth) vy6Var2.a;
                Parcel R2 = kthVar2.R();
                qsf.b(R2, latLng2);
                kthVar2.V(R2, 3);
                int i4 = (this.t0 > sp6Var2.a ? 1 : (this.t0 == sp6Var2.a ? 0 : -1));
                sp6Var = sp6Var2;
                if (i4 == 0) {
                    this.I.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(sp6Var2.e.a()));
                    sp6Var = sp6Var2;
                }
            } catch (RemoteException e3) {
                yaf.j(e3);
                return null;
            }
        }
        qe9 qe9Var = this.R;
        if (qe9Var != null) {
            qe9Var.c(true);
        }
        Z0();
        return sp6Var;
    }

    public final void l0() {
        if (this.fragmentView != null && this.U != null) {
            t26 t26Var = this.mSystemInsets;
            int i = t26Var.b;
            int i2 = t26Var.d;
            FrameLayout frameLayout = this.a0;
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                int h = wi0.h(i) - an.M(6.0f);
                if (layoutParams.topMargin != h) {
                    layoutParams.topMargin = h;
                    this.a0.requestLayout();
                }
            }
            this.U.setClipToPadding(false);
            this.U.setPadding(0, 0, 0, i2);
            oo9 oo9Var = this.V;
            if (oo9Var != null) {
                oo9Var.setClipToPadding(false);
                wi0.i(this.V, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                v0(false);
            }
        }
    }

    public final void m0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        pga pgaVar;
        int i = ord.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.j0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        oo9 oo9Var = this.V;
        if (oo9Var != null && oo9Var.getVisibility() == 0) {
            oo9 oo9Var2 = this.V;
            rn0.a(oo9Var2, canvas, rectF, oo9Var2, viewGroup);
            return;
        }
        if (this.S.getVisibility() == 0) {
            canvas.save();
            canvas.translate(this.S.getX(), this.S.getY());
            canvas.clipRect(0.0f, 0.0f, this.S.getWidth(), viewGroup.getHeight() - this.S.getY());
            Drawable background = this.S.getBackground();
            if (background != null) {
                background.draw(canvas);
            }
            zv5 zv5Var = this.K;
            if (zv5Var != null) {
                pgaVar = (pga) ((jq2) zv5Var).b;
            } else {
                pgaVar = null;
            }
            if (pgaVar != null && pgaVar.getParent() == this.S && pgaVar.getVisibility() == 0 && pgaVar.getAlpha() > 0.0f) {
                TextureView textureView = this.g0;
                RectF rectF2 = this.i0;
                if (textureView != null && textureView.isAttachedToWindow() && ipe.c(this.g0, this.S, rectF2)) {
                    if (pgaVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (pgaVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.g0.draw(canvas);
                    canvas.restore();
                } else if (this.h0 != null) {
                    rectF2.set(pgaVar.getX(), pgaVar.getY(), pgaVar.getX() + pgaVar.getWidth(), pgaVar.getY() + pgaVar.getHeight());
                    this.h0.a(canvas, rectF2, pgaVar.getAlpha());
                }
            }
            View view = this.X;
            if (view != null && view.getParent() != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
                canvas.save();
                canvas.translate(view.getX(), view.getY());
                view.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        if (this.U.getVisibility() == 0) {
            int M = an.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.e0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(205);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.e0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            cw cwVar = this.U;
            rn0.a(cwVar, canvas2, rectF, cwVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void n0() {
        int i;
        eo0 eo0Var = this.c0;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        cw cwVar = this.U;
        if (cwVar != null) {
            cwVar.invalidate();
        }
        if (this.I != null) {
            if (an.B(getThemedColor(ord.X5)) < 0.721f) {
                i = 2131624104;
            } else {
                i = 0;
            }
            boolean z = this.l0;
            if (i != 0) {
                if (!z) {
                    this.l0 = true;
                    this.I.i(((yhg) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    ti4 ti4Var = this.O;
                    if (ti4Var != null) {
                        ti4Var.C(-1);
                        this.O.A(553648127);
                    }
                }
            } else if (z) {
                this.l0 = false;
                this.I.i(null);
                ti4 ti4Var2 = this.O;
                if (ti4Var2 != null) {
                    ti4Var2.C(-16777216);
                    this.O.A(536870912);
                }
            }
            L0();
        }
    }

    public final boolean o0() {
        if (r0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = ord.F5;
                    alertDialog$Builder.l(2131624140, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.X = qo6.M0(2131749189, null);
                    alertDialog$Builder.j(qo6.M0(2131751729, null), new fp6(this, (byte) 5));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                mk4.g(e, true);
                return true;
            }
        }
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        qe9 qe9Var = this.R;
        if (qe9Var != null) {
            if (z) {
                qe9Var.a();
                return false;
            }
        } else {
            zv5 zv5Var = this.K;
            if (zv5Var != null && ((GLSurfaceView) ((jq2) zv5Var).f) != null && !this.M) {
                if (z) {
                    I0();
                }
            } else {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, e38.s);
        e38.e().b(this, e38.E4);
        e38.e().b(this, e38.F4);
        e38.e().b(this, e38.M4);
        vh7 vh7Var = this.M0;
        if (vh7Var != null && vh7Var.O3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, e38.o0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        vx6 vx6Var = this.h0;
        if (vx6Var != null) {
            vx6Var.i = true;
            vx6Var.g = false;
            vx6Var.f();
            vx6Var.d = null;
            vx6Var.e = null;
            vx6Var.f = null;
        }
        e38.e().n(this, e38.E4);
        e38.e().n(this, e38.F4);
        e38.e().n(this, e38.M4);
        getNotificationCenter().n(this, e38.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, e38.o0);
        U0();
        if (this.J0 != null) {
            try {
                ((t63) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        this.F0 = null;
        this.G0 = null;
        try {
            zv5 zv5Var = this.K;
            if (zv5Var != null) {
                ((jq2) zv5Var).v();
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        np6 np6Var = this.T;
        if (np6Var != null) {
            np6Var.F();
        }
        x72 x72Var = this.W;
        if (x72Var != null) {
            x72Var.F();
        }
        gp6 gp6Var = this.T0;
        if (gp6Var != null) {
            an.r(gp6Var);
            this.T0 = null;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sp6 sp6Var = (sp6) arrayList.get(i);
            ImageReceiver imageReceiver = sp6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                sp6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        l0();
    }

    @Override
    public final void onLowMemory() {
        sh8 sh8Var;
        super.onLowMemory();
        zv5 zv5Var = this.K;
        if (zv5Var != null && this.A0 && (sh8Var = (sh8) ((iv2) ((pga) ((jq2) zv5Var).b).b).a) != null) {
            try {
                e8h e8hVar = (e8h) sh8Var.c;
                e8hVar.V(e8hVar.R(), 6);
            } catch (RemoteException e) {
                yaf.j(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        zv5 zv5Var = this.K;
        if (zv5Var != null && this.A0) {
            try {
                ((jq2) zv5Var).y();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.B0 = false;
        U0();
        if (this.J0 != null) {
            try {
                ((t63) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
        }
        X0();
    }

    @Override
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        an.a3(getParentActivity(), this.classGuid);
        an.C2(getParentActivity(), this.classGuid);
        zv5 zv5Var = this.K;
        if (zv5Var != null && this.A0) {
            try {
                ((jq2) zv5Var).z();
            } catch (Throwable th) {
                mk4.g(th, true);
            }
        }
        this.B0 = true;
        S0();
        T0();
        L0();
        v0(true);
        if (r0()) {
            this.w0 = false;
        } else if (this.w0 && (parentActivity = getParentActivity()) != null) {
            this.w0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        gp6 gp6Var = this.T0;
        if (gp6Var != null) {
            an.r(gp6Var);
            an.i3(this.T0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        try {
            u4b u4bVar = this.r;
            if (u4bVar != null && u4bVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(ord.d5));
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((pga) ((jq2) this.K).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((pga) ((jq2) this.K).b).getParent()).removeView((pga) ((jq2) this.K).b);
                }
            } catch (Exception unused) {
            }
            b6 b6Var = this.S;
            if (b6Var != null) {
                b6Var.addView((pga) ((jq2) this.K).b, 0, tzg.e(-1, x0(), 51));
                V0(false);
                G0();
                L0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((pga) ((jq2) this.K).b, 0, tzg.e(-1, -1, 51));
            }
        }
    }

    public final void p0(int i) {
        c8h ebfVar;
        if (this.I == null) {
            return;
        }
        List<gw5> asList = Arrays.asList(new gw5[]{new Object(), new Object()});
        vv5 onCreateCircleOptions = ((yhg) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.C0.getLatitude();
        double longitude = this.C0.getLongitude();
        hm2 hm2Var = (hm2) ((bl3) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        hm2Var.getClass();
        hm2Var.a = latLng;
        double d = i;
        hm2 hm2Var2 = (hm2) ((bl3) onCreateCircleOptions).b;
        hm2Var2.b = d;
        if (A0()) {
            hm2Var2.d = -1771658281;
            hm2Var2.e = 476488663;
        } else {
            hm2Var2.d = -1774024971;
            hm2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (gw5 gw5Var : asList) {
            if (gw5Var instanceof fw5) {
                arrayList.add(new va3(20.0f, (byte) 1));
            } else if (gw5Var instanceof ew5) {
                arrayList.add(new va3(20.0f, (byte) 0));
            }
        }
        hm2Var2.r = arrayList;
        hm2Var2.c = 2.0f;
        mc5 mc5Var = this.I;
        us4 us4Var = mc5Var.a;
        us4Var.getClass();
        try {
            whg whgVar = (whg) us4Var.b;
            Parcel R = whgVar.R();
            qsf.b(R, hm2Var2);
            Parcel Q = whgVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = s3h.b;
            if (readStrongBinder == null) {
                ebfVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof c8h) {
                    ebfVar = (c8h) queryLocalInterface;
                } else {
                    ebfVar = new ebf(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            fm2 fm2Var = new fm2(ebfVar);
            ti4 ti4Var = new ti4(mc5Var, fm2Var, false, (byte) 6);
            mc5Var.c.put(fm2Var, ti4Var);
            this.O = ti4Var;
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public final Bitmap q0(sp6 sp6Var) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(an.M(62.0f), an.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(2131231661);
                drawable.setBounds(0, 0, an.M(62.0f), an.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                je0 je0Var = new je0((krd) null);
                TLRPC.User user = sp6Var.c;
                if (user != null) {
                    je0Var.q(user);
                } else {
                    TLRPC.Chat chat = sp6Var.d;
                    if (chat != null) {
                        je0Var.p(chat);
                    }
                }
                canvas.translate(an.M(6.0f), an.M(6.0f));
                je0Var.setBounds(0, 0, an.M(50.0f), an.M(50.0f));
                je0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = sp6Var.h;
                if (imageReceiver != null && imageReceiver.B()) {
                    bitmap = sp6Var.h.m();
                } else {
                    bitmap = null;
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = an.M(50.0f) / bitmap.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(an.M(6.0f), an.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(an.M(6.0f), an.M(6.0f), an.M(56.0f), an.M(56.0f));
                    canvas.drawRoundRect(rectF, an.M(25.0f), an.M(25.0f), paint);
                }
                canvas.restore();
                try {
                    canvas.setBitmap(null);
                    return createBitmap;
                } catch (Exception unused) {
                    return createBitmap;
                }
            } catch (Throwable th) {
                th = th;
                bitmap2 = createBitmap;
                mk4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean r0() {
        return this instanceof yw1;
    }

    public final void s0(ArrayList arrayList) {
        xv5 xv5Var;
        if (this.q0) {
            xv5Var = ((yhg) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            xv5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (xv5Var != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((zo4) xv5Var).G(new cw5(geoPoint.lat, geoPoint._long));
                }
                k0(message);
                if (this.c.getVisibility() != 8 && vh7.F1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.H = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new jo4(this, (byte) 23)).start();
                }
            }
        }
        if (xv5Var != null) {
            if (this.q0) {
                this.U.C0(0, an.M(99.0f), null);
            }
            this.q0 = false;
            this.T.N(this.r0);
            if (this.M0.O3()) {
                try {
                    zo4 zo4Var = (zo4) xv5Var;
                    cw5 a = zo4Var.y().a();
                    cw5 H0 = H0(a, 100.0d, 100.0d);
                    zo4Var.G(H0(a, -100.0d, -100.0d));
                    zo4Var.G(H0);
                    jc5 y = zo4Var.y();
                    if (arrayList.size() > 1) {
                        try {
                            uv5 newCameraUpdateLatLngBounds = ((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(y, an.M(113.0f));
                            this.J = newCameraUpdateLatLngBounds;
                            this.I.h(newCameraUpdateLatLngBounds);
                            this.J = null;
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean u0() {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        int i2;
        boolean z4 = false;
        if (this.I != null) {
            ArrayList arrayList = new ArrayList();
            if (getConnectionsManager() != null) {
                i = getConnectionsManager().getCurrentTime();
            } else {
                i = 0;
            }
            ArrayList arrayList2 = this.r0;
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                sp6 sp6Var = (sp6) arrayList2.get(i3);
                lc5 lc5Var = sp6Var.e;
                if (lc5Var != null && (message = sp6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                    arrayList.add(lc5Var.a());
                }
            }
            if (this.s0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.C0;
            if (location != null && !z) {
                arrayList.add(new cw5(location.getLatitude(), this.C0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    xv5 onCreateLatLngBoundsBuilder = ((yhg) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        cw5 cw5Var = (cw5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((zo4) onCreateLatLngBoundsBuilder).G(cw5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = cw5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = cw5Var.b;
                                if (d6 < d3) {
                                    d3 = d6;
                                }
                                if (d6 > d4) {
                                    d4 = d6;
                                }
                                i4++;
                                z4 = z2;
                                size2 = i5;
                            } catch (Exception e) {
                                e = e;
                                mk4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            mk4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        zo4 zo4Var = (zo4) onCreateLatLngBoundsBuilder;
                        zo4Var.G(new cw5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        zo4Var.G(new cw5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.I.c(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((zo4) onCreateLatLngBoundsBuilder).y(), an.M(60.0f)));
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z2 = z4;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        int i;
        if (this.U != null) {
            int i2 = this.mSystemInsets.d;
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            if (measuredHeight != 0) {
                byte b = this.Q0;
                if (b == 6) {
                    this.R0 = qz6.z(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.R0 = qz6.z(73.0f, measuredHeight, i2);
                } else {
                    this.R0 = qz6.z(66.0f, measuredHeight, i2);
                }
                qp6 qp6Var = this.U0;
                if (qp6Var != null && qp6Var.X(8) > 0) {
                    this.R0 -= an.M(200.0f);
                }
                this.f0 = an.M(100.0f) + (measuredHeight - this.R0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                layoutParams.height = an.M(29.0f) + this.R0;
                this.S.setLayoutParams(layoutParams);
                this.T.P(this.R0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((pga) ((jq2) this.K).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = x0();
                    mc5 mc5Var = this.I;
                    if (mc5Var != null) {
                        mc5Var.n(an.M(70.0f), 0, an.M(70.0f), w0());
                    }
                    ((pga) ((jq2) this.K).b).setLayoutParams(layoutParams2);
                }
                this.T.f();
                if (z) {
                    if (b == 3) {
                        i = 73;
                    } else if (b != 1 && b != 2) {
                        i = 0;
                    } else {
                        i = 66;
                    }
                    this.Y.g1(0, -an.M(i));
                    V0(false);
                    this.U.post(new dz1(this, i, (byte) 3));
                    return;
                }
                V0(false);
            }
        }
    }

    public final int w0() {
        return an.M(10.0f) + this.k0 + this.f0;
    }

    public final int x0() {
        return an.M(10.0f) + this.R0 + this.f0;
    }

    public final boolean y0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(vh7.E0(this.M0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            s0(arrayList);
        } else {
            arrayList = null;
        }
        if (dm3.y(this.p0)) {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.p0));
            if (yg2.T(O0) && !O0.megagroup) {
                return false;
            }
        }
        ?? tLMethod = new TLMethod();
        long E0 = vh7.E0(this.M0.k);
        tLMethod.peer = getMessagesController().n1(E0);
        tLMethod.limit = 100;
        getConnectionsManager().sendRequest(tLMethod, new pz2(this, E0, (byte) 1));
        if (arrayList != null) {
            return true;
        }
        return false;
    }

    public final UndoView z0() {
        UndoView[] undoViewArr = this.x;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(2, true);
            this.S.removeView(undoViewArr[0]);
            this.S.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }
}
