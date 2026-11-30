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
import android.graphics.Rect;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public class yd6 extends e implements ap7 {
    public Location A0;
    public int B0;
    public zp2 C0;
    public t15 D0;
    public boolean E;
    public boolean E0;
    public u15 F;
    public pk5 F0;
    public rk5 G;
    public gd6 G0;
    public wk5 H;
    public TLRPC.TL_channelLocation H0;
    public rk5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public y57 J0;
    public float K;
    public boolean K0;
    public vn4 L;
    public boolean L0;
    public double M;
    public ud6 M0;
    public boolean N;
    public final byte N0;
    public hz8 O;
    public int O0;
    public b6 P;
    public sd6 P0;
    public od6 Q;
    public hd6 Q0;
    public fu R;
    public rd6 R0;
    public l99 S;
    public m65 S0;
    public v42 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public a66 V;
    public boolean V0;
    public doa W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public jl0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public doa d;
    public TextureView d0;
    public LinearLayout e;
    public ol6 e0;
    public ImageView f;
    public final RectF f0;
    public final Paint g0;
    public TextView h;
    public int h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public long m0;
    public TextView n;
    public boolean n0;
    public final ArrayList o0;
    public final ej6 p0;
    public long q0;
    public doa r;
    public boolean r0;
    public jh5 s;
    public AnimatorSet s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public boolean w;
    public boolean w0;
    public final UndoView[] x;
    public boolean x0;
    public boolean y;
    public boolean y0;
    public Location z0;

    public yd6(int i) {
        super(null);
        this.x = new UndoView[2];
        this.a0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new Paint();
        this.j0 = true;
        this.k0 = false;
        this.l0 = true;
        this.n0 = true;
        this.o0 = new ArrayList();
        this.p0 = new ej6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (gl.q.x - a.getCurrentActionBarHeight()) - gl.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        gl.b0();
    }

    public static View j0(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View j0 = j0(viewGroup.getChildAt(i), cls);
                if (j0 != null) {
                    return j0;
                }
            }
            return null;
        }
        return null;
    }

    public static zk5 y0(zk5 zk5Var, double d, double d2) {
        double d3 = zk5Var.a;
        return new zk5(d3 + Math.toDegrees(d / 6366198.0d), zk5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final void A0(td6 td6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (td6Var != null && (message = td6Var.b) != null) {
            TLRPC.GeoPoint geoPoint = message.media.geo;
            d = geoPoint.lat;
            d2 = geoPoint._long;
        } else {
            y57 y57Var = this.J0;
            if (y57Var != null) {
                TLRPC.GeoPoint geoPoint2 = y57Var.k.media.geo;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            } else {
                TLRPC.GeoPoint geoPoint3 = this.H0.geo_point;
                d = geoPoint3.lat;
                d2 = geoPoint3._long;
            }
        }
        boolean z = g11.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                yc4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    public final void B0(final boolean z) {
        final TLRPC.User user;
        if (this.M0 != null && !h0() && getParentActivity() != null && this.z0 != null && e0()) {
            if (fg3.D(this.m0)) {
                user = getMessagesController().X1(Long.valueOf(this.m0));
            } else {
                user = null;
            }
            showDialog(ij.B(getParentActivity(), z, user, new lg7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    yd6.this.u0(i, user, z2);
                }
            }, null));
        }
    }

    public final void C0() {
        SurfaceView surfaceView;
        SurfaceView surfaceView2;
        if (this.e0 != null && this.H != null) {
            TextureView textureView = this.d0;
            if ((textureView == null || !textureView.isAttachedToWindow()) && ((surfaceView = this.e0.d) == null || !surfaceView.isAttachedToWindow())) {
                st stVar = (st) ((jm2) this.H).b;
                TextureView textureView2 = (TextureView) j0(stVar, TextureView.class);
                this.d0 = textureView2;
                ol6 ol6Var = this.e0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) j0(stVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (ol6Var.d != surfaceView2) {
                    ol6Var.d = surfaceView2;
                    ol6Var.a();
                }
                TextureView textureView3 = this.d0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof vd6)) {
                        this.d0.setSurfaceTextureListener(new vd6(this, surfaceTextureListener));
                    }
                }
                O0();
            }
            TextureView textureView4 = this.d0;
            if (textureView4 == null) {
                this.e0.a();
                return;
            }
            TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
            if (!(surfaceTextureListener2 instanceof vd6)) {
                this.d0.setSurfaceTextureListener(new vd6(this, surfaceTextureListener2));
            }
        }
    }

    public final void D0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        td6 td6Var = (td6) this.p0.f(getUserConfig().e());
        le6 h = getLocationController().h(this.m0);
        if (td6Var != null && h != null && td6Var.b.id == h.b) {
            zk5 zk5Var = new zk5(location.getLatitude(), location.getLongitude());
            td6Var.e.b(zk5Var);
            t15 t15Var = td6Var.f;
            if (t15Var != null) {
                t15Var.b(zk5Var);
            }
            if (this.q0 == td6Var.a) {
                this.F.b(((w6f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(td6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            zk5 zk5Var2 = new zk5(location.getLatitude(), location.getLongitude());
            od6 od6Var = this.Q;
            if (od6Var != null) {
                od6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((w6f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(zk5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((w6f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(zk5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        hz8 hz8Var = this.O;
        if (hz8Var != null) {
            hz8Var.c(true);
        }
        vn4 vn4Var = this.L;
        if (vn4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            fi2 fi2Var = (fi2) vn4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            fi2Var.getClass();
            try {
                cue cueVar = (cue) fi2Var.a;
                Parcel R = cueVar.R();
                god.b(R, latLng);
                cueVar.V(R, 3);
            } catch (RemoteException e) {
                m6d.i(e);
                return;
            }
        }
        zp2 zp2Var = this.C0;
        if (zp2Var != null) {
            zp2Var.a(this.z0);
        }
        P0(true);
        Q0();
    }

    public final void E0(View view) {
        jl0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(awd.l(getResourceProvider()));
        c.s(gl.M(23.0f));
        c.r(gl.M(6.0f));
        view.setBackground(c);
        g1f.a(view);
    }

    public final void F0(y57 y57Var) {
        this.J0 = y57Var;
        this.m0 = y57.B0(y57Var.k);
    }

    public final void G0(td6 td6Var) {
        if (td6Var.h == null) {
            TLRPC.User user = td6Var.c;
            TLRPC.Chat chat = td6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            rb0 rb0Var = new rb0((kqb) null);
            if (user != null) {
                rb0Var.q(user);
            } else {
                rb0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new d44(this, td6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, rb0Var, null);
            td6Var.h = imageReceiver;
        }
    }

    public final void H0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = gl.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = gl.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = me6.e(this.z0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.M0.b(tL_messageMediaGeoLive, this.N0, true, 0, 0L);
        if (i2 > 0) {
            this.O.M = true;
            this.c.setImageResource(2131232219);
            hz8 hz8Var = this.O;
            if (hz8Var != null) {
                hz8Var.a();
            }
            p0().k(0L, 24, Integer.valueOf(i2), user, null, null);
            return;
        }
        finishFragment();
    }

    public final void I0(boolean z, boolean z2) {
        float f;
        float f2;
        Boolean bool = this.W0;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.W0 = Boolean.valueOf(z);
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
        scaleX.scaleY(f4).setInterpolator(t43.h).setDuration(420L).withEndAction(new odc((byte) 24, this, z)).start();
    }

    public final void J0() {
        if (this.F != null && this.y0) {
            zp2 zp2Var = this.C0;
            if (zp2Var == null) {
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
                        zp2Var = new zp2(new gd6(this, (byte) 3));
                        this.C0 = zp2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            }
            zp2Var.a(this.z0);
            zp2 zp2Var2 = this.C0;
            if (!zp2Var2.f) {
                try {
                    if (zp2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        zp2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            zp2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                zp2Var2.d = zp2Var2.b.getDefaultSensor(1);
                                zp2Var2.e = zp2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = zp2Var2.c;
                    if (sensor != null) {
                        zp2Var2.b.registerListener(zp2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = zp2Var2.d;
                        if (sensor2 != null && zp2Var2.e != null) {
                            zp2Var2.b.registerListener(zp2Var2, sensor2, 1);
                            zp2Var2.b.registerListener(zp2Var2, zp2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    zp2Var2.f = true;
                    zp2Var2.I = 0L;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
            }
        }
    }

    public final void K0() {
        if (this.y0 && !this.k0) {
            if (this.G0 == null) {
                pk5 onCreateLocationRequest = ((zm3) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.F0 = onCreateLocationRequest;
                ((q15) onCreateLocationRequest).c();
                ((q15) this.F0).b();
                ((q15) this.F0).a();
                this.G0 = new gd6(this, (byte) 2);
            }
            try {
                ((zm3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    public final void L0() {
        zp2 zp2Var = this.C0;
        if (zp2Var != null && zp2Var.f) {
            zp2Var.f = false;
            zp2Var.x = false;
            try {
                zp2Var.b.unregisterListener(zp2Var);
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    public final void M0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        na9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -gl.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            wk5 wk5Var = this.H;
            int i4 = 4;
            if (i2 <= 0) {
                if (((st) ((jm2) wk5Var).b).getVisibility() == 0) {
                    ((st) ((jm2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((st) ((jm2) wk5Var).b).getVisibility() == 4) {
                ((st) ((jm2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((st) ((jm2) this.H).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.X;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((uv6.x(53.0f, i2 - this.h0, gl.M(46.0f) + eg0.f(this.mSystemInsets.b)) - gl.M(7.0f)) / gl.M(48.0f));
                FrameLayout frameLayout2 = this.X;
                frameLayout2.setAlpha(l);
                int i6 = (l > 0.0f ? 1 : (l == 0.0f ? 0 : -1));
                if (i6 > 0) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                frameLayout2.setVisibility(i3);
                FrameLayout frameLayout3 = this.Y;
                frameLayout3.setAlpha(l);
                if (i6 > 0) {
                    i4 = 0;
                }
                frameLayout3.setVisibility(i4);
                O0();
            }
            View view = this.U;
            if (view != null) {
                if (view.getTag() != null) {
                    f = 69.0f;
                }
                int M = ((i2 / 2) + (i5 - gl.M(f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((st) ((jm2) this.H).b).getLayoutParams()) != null && layoutParams.height != n0()) {
                layoutParams.height = n0();
                u15 u15Var = this.F;
                if (u15Var != null) {
                    u15Var.n(gl.M(70.0f), 0, gl.M(70.0f), m0());
                }
                ((st) ((jm2) this.H).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void N0() {
        if (this.u0) {
            boolean z = this.w0;
            l99 l99Var = this.S;
            if (z) {
                l99Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.S.setVisibility(8);
                return;
            }
            l99Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void O0() {
        wk5 wk5Var;
        boolean z;
        b6 b6Var;
        ol6 ol6Var = this.e0;
        if (ol6Var != null && (wk5Var = this.H) != null) {
            st stVar = (st) ((jm2) wk5Var).b;
            if (this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && stVar.getParent() != null && stVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (ol6Var.g != z) {
                ol6Var.g = z;
                if (z) {
                    ol6Var.a();
                } else {
                    ol6Var.d();
                }
            }
        }
    }

    public final void P0(boolean z) {
        Location location;
        boolean z2;
        float f;
        int i;
        if (this.F != null && (location = this.z0) != null) {
            zp2 zp2Var = this.C0;
            if (zp2Var != null && zp2Var.H) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                t15 t15Var = this.D0;
                int i2 = 2131231656;
                if (t15Var == null) {
                    ui4 ui4Var = (ui4) ((w6f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((jm6) ui4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                    jm6 jm6Var = (jm6) ui4Var.b;
                    jm6Var.r = true;
                    jm6Var.e = 0.5f;
                    jm6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231657;
                    } else {
                        i = 2131231656;
                    }
                    jm6Var.d = rvd.b(i);
                    this.D0 = this.F.a(ui4Var);
                    this.E0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.z0.getLongitude();
                    im6 im6Var = t15Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    im6Var.getClass();
                    try {
                        epf epfVar = (epf) im6Var.a;
                        Parcel R = epfVar.R();
                        god.b(R, latLng);
                        epfVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                t15 t15Var2 = this.D0;
                if (t15Var2 != null) {
                    if (z2 != this.E0) {
                        if (z2) {
                            i2 = 2131231657;
                        }
                        t15Var2.a.a(rvd.b(i2));
                        this.E0 = z2;
                    }
                    t15 t15Var3 = this.D0;
                    if (z2) {
                        f = this.C0.G;
                    } else {
                        f = 0.0f;
                    }
                    t15Var3.c(f);
                }
            } catch (Exception e2) {
                yc4.g(e2, true);
            }
        }
    }

    public final void Q0() {
        int i;
        boolean z;
        TLRPC.MessageMedia messageMedia;
        int i2;
        if (this.b == null) {
            return;
        }
        boolean z2 = false;
        if (this.r0) {
            I0(false, true);
            k0();
            return;
        }
        if (getConnectionsManager() != null) {
            i = getConnectionsManager().getCurrentTime();
        } else {
            i = 0;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            TLRPC.Message message = ((td6) arrayList.get(i4)).b;
            if (message != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                i3++;
            }
        }
        if (this.p0.f(getUserConfig().e()) != null) {
            z = true;
        } else {
            z = false;
        }
        if (this.z0 != null && !z) {
            i3++;
        }
        if (i3 >= 2) {
            z2 = true;
        }
        I0(z2, true);
    }

    public final td6 a0(TLRPC.Message message) {
        td6 td6Var;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long B1 = y57.B1(message.from_id);
        ej6 ej6Var = this.p0;
        td6 td6Var2 = (td6) ej6Var.f(B1);
        if (td6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                obj.c = getMessagesController().X1(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long B0 = y57.B0(message);
                if (fg3.D(B0)) {
                    obj.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    obj.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                obj.a = B0;
            }
            G0(obj);
            try {
                ui4 ui4Var = (ui4) ((w6f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                jm6 jm6Var = (jm6) ui4Var.b;
                ((jm6) ui4Var.b).a = new LatLng(d, d2);
                Bitmap g0 = g0(obj);
                td6Var = obj;
                if (g0 != null) {
                    jm6Var.d = rvd.a(g0);
                    jm6Var.e = 0.5f;
                    jm6Var.f = 0.8010882f;
                    obj.e = this.F.a(ui4Var);
                    if (!cec.D(obj.c)) {
                        ui4 ui4Var2 = (ui4) ((w6f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((jm6) ui4Var2.b).a = new LatLng(d, d2);
                        jm6 jm6Var2 = (jm6) ui4Var2.b;
                        jm6Var2.r = true;
                        jm6Var2.e = 0.5f;
                        jm6Var2.f = 0.5f;
                        t15 a = this.F.a(ui4Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(rvd.b(2131231657));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(rvd.b(2131231656));
                            obj.g = false;
                        }
                    }
                    this.o0.add(obj);
                    ej6Var.k(obj.a, obj);
                    le6 h = getLocationController().h(this.m0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    td6Var = obj;
                    td6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        td6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.z0;
                            td6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.z0.getLongitude();
                                im6 im6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                im6Var.getClass();
                                try {
                                    epf epfVar = (epf) im6Var.a;
                                    Parcel R = epfVar.R();
                                    god.b(R, latLng);
                                    epfVar.V(R, 3);
                                    td6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                yc4.g(e2, true);
                td6Var = obj;
            }
        } else {
            td6Var2.b = message;
            im6 im6Var2 = td6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            im6Var2.getClass();
            try {
                epf epfVar2 = (epf) im6Var2.a;
                Parcel R2 = epfVar2.R();
                god.b(R2, latLng2);
                epfVar2.V(R2, 3);
                int i4 = (this.q0 > td6Var2.a ? 1 : (this.q0 == td6Var2.a ? 0 : -1));
                td6Var = td6Var2;
                if (i4 == 0) {
                    this.F.b(((w6f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(td6Var2.e.a()));
                    td6Var = td6Var2;
                }
            } catch (RemoteException e3) {
                m6d.i(e3);
                return null;
            }
        }
        hz8 hz8Var = this.O;
        if (hz8Var != null) {
            hz8Var.c(true);
        }
        Q0();
        return td6Var;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.n5));
        hashSet.add(Integer.valueOf(pqb.a7));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.Ji));
        hashSet.add(Integer.valueOf(pqb.fj));
        hashSet.add(Integer.valueOf(pqb.ij));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.yj));
        hashSet.add(Integer.valueOf(pqb.wj));
        hashSet.add(Integer.valueOf(pqb.xj));
    }

    public final void b0() {
        if (this.fragmentView != null && this.R != null) {
            lr5 lr5Var = this.mSystemInsets;
            int i = lr5Var.b;
            int i2 = lr5Var.d;
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                int f = eg0.f(i) - gl.M(6.0f);
                if (layoutParams.topMargin != f) {
                    layoutParams.topMargin = f;
                    this.X.requestLayout();
                }
            }
            this.R.setClipToPadding(false);
            this.R.setPadding(0, 0, 0, i2);
            l99 l99Var = this.S;
            if (l99Var != null) {
                l99Var.setClipToPadding(false);
                eg0.g(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                l0(false);
            }
        }
    }

    public final void c0(Canvas canvas, RectF rectF) {
        st stVar;
        int i = pqb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        l99 l99Var = this.S;
        if (l99Var != null && l99Var.getVisibility() == 0) {
            l99 l99Var2 = this.S;
            uk0.a(l99Var2, canvas, rectF, l99Var2, viewGroup);
            return;
        }
        if (this.P.getVisibility() == 0) {
            canvas.save();
            canvas.translate(this.P.getX(), this.P.getY());
            canvas.clipRect(0.0f, 0.0f, this.P.getWidth(), viewGroup.getHeight() - this.P.getY());
            Drawable background = this.P.getBackground();
            if (background != null) {
                background.draw(canvas);
            }
            wk5 wk5Var = this.H;
            if (wk5Var != null) {
                stVar = (st) ((jm2) wk5Var).b;
            } else {
                stVar = null;
            }
            if (stVar != null && stVar.getParent() == this.P && stVar.getVisibility() == 0 && stVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && plc.c(this.d0, this.P, rectF2)) {
                    if (stVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (stVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(stVar.getX(), stVar.getY(), stVar.getX() + stVar.getWidth(), stVar.getY() + stVar.getHeight());
                    ol6 ol6Var = this.e0;
                    float alpha = stVar.getAlpha();
                    Paint paint2 = ol6Var.c;
                    Bitmap bitmap = ol6Var.e;
                    if (bitmap != null && !bitmap.isRecycled() && alpha > 0.0f) {
                        paint2.setAlpha((int) (Math.min(1.0f, alpha) * 255.0f));
                        canvas.drawBitmap(bitmap, (Rect) null, rectF2, paint2);
                    }
                }
            }
            View view = this.U;
            if (view != null && view.getParent() != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
                canvas.save();
                canvas.translate(view.getX(), view.getY());
                view.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        if (this.R.getVisibility() == 0) {
            int M = gl.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.b0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(205);
                canvas.drawRect(0.0f, Math.max(this.b0, rectF.top), viewGroup.getWidth(), f, paint);
            }
            fu fuVar = this.R;
            uk0.a(fuVar, canvas, rectF, fuVar, viewGroup);
            canvas.restore();
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd6.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        int i;
        jl0 jl0Var = this.Z;
        if (jl0Var != null) {
            jl0Var.updateColors();
        }
        fu fuVar = this.R;
        if (fuVar != null) {
            fuVar.invalidate();
        }
        if (this.F != null) {
            if (gl.B(getThemedColor(pqb.d6)) < 0.721f) {
                i = 2131624086;
            } else {
                i = 0;
            }
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((w6f) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    vn4 vn4Var = this.L;
                    if (vn4Var != null) {
                        vn4Var.S0(-1);
                        this.L.L0(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                vn4 vn4Var2 = this.L;
                if (vn4Var2 != null) {
                    vn4Var2.S0(-16777216);
                    this.L.L0(536870912);
                }
            }
            C0();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        od6 od6Var;
        long B0;
        od6 od6Var2;
        if (i == ep7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == ep7.y4) {
            this.k0 = false;
            od6 od6Var3 = this.Q;
            if (od6Var3 != null) {
                od6Var3.O(false, false);
            }
            K0();
        } else if (i == ep7.z4) {
            this.k0 = true;
            od6 od6Var4 = this.Q;
            if (od6Var4 != null) {
                od6Var4.O(true, false);
            }
        } else if (i == ep7.G4) {
            od6 od6Var5 = this.Q;
            if (od6Var5 != null) {
                od6Var5.f();
            }
            Q0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.m0 && this.J0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    y57 y57Var = (y57) arrayList.get(i3);
                    boolean C3 = y57Var.C3();
                    TLRPC.Message message = y57Var.k;
                    if (C3) {
                        a0(message);
                        z = true;
                    } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && fg3.D(y57.B0(message))) {
                        this.c.setImageResource(2131232218);
                        vn4 vn4Var = this.L;
                        if (vn4Var != null) {
                            vn4Var.H0();
                            this.L = null;
                        }
                    }
                }
                if (z && (od6Var2 = this.Q) != null) {
                    od6Var2.N(this.o0);
                }
            }
        } else if (i == ep7.m0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.m0 && this.J0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    y57 y57Var2 = (y57) arrayList2.get(i4);
                    if (y57Var2.C3()) {
                        TLRPC.Message message2 = y57Var2.k;
                        TLRPC.Peer peer = message2.from_id;
                        if (peer != null) {
                            B0 = y57.B1(peer);
                        } else {
                            B0 = y57.B0(message2);
                        }
                        td6 td6Var = (td6) this.p0.f(B0);
                        if (td6Var != null) {
                            le6 h = getLocationController().h(longValue);
                            if (h == null || h.b != y57Var2.e1()) {
                                TLRPC.Message message3 = y57Var2.k;
                                td6Var.b = message3;
                                TLRPC.GeoPoint geoPoint = message3.media.geo;
                                zk5 zk5Var = new zk5(geoPoint.lat, geoPoint._long);
                                td6Var.e.b(zk5Var);
                                if (this.q0 == td6Var.a) {
                                    this.F.b(((w6f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(td6Var.e.a()));
                                }
                                t15 t15Var = td6Var.f;
                                if (t15Var != null) {
                                    t15Var.a();
                                    td6Var.f.b(zk5Var);
                                    int i5 = y57Var2.k.media.heading;
                                    if (i5 != 0) {
                                        td6Var.f.c(i5);
                                        if (!td6Var.g) {
                                            td6Var.f.a.a(rvd.b(2131231657));
                                            td6Var.g = true;
                                        }
                                    } else if (td6Var.g) {
                                        td6Var.f.c(0.0f);
                                        td6Var.f.a.a(rvd.b(2131231656));
                                        td6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (od6Var = this.Q) != null) {
                    od6Var.f();
                    hz8 hz8Var = this.O;
                    if (hz8Var != null) {
                        hz8Var.c(true);
                    }
                }
                if (z2) {
                    Q0();
                }
            }
        }
    }

    public final boolean e0() {
        if (h0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = pqb.L5;
                    alertDialog$Builder.l(2131624122, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = sc6.M0(2131749293, null);
                    alertDialog$Builder.j(sc6.M0(2131751763, null), new gd6(this, (byte) 5));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                yc4.g(e, true);
                return true;
            }
        }
        return true;
    }

    public final void f0(int i) {
        w3f s6dVar;
        if (this.F == null) {
            return;
        }
        List<dl5> asList = Arrays.asList(new dl5[]{new Object(), new Object()});
        sk5 onCreateCircleOptions = ((w6f) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        hi2 hi2Var = (hi2) ((e44) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        hi2Var.getClass();
        hi2Var.a = latLng;
        double d = i;
        hi2 hi2Var2 = (hi2) ((e44) onCreateCircleOptions).b;
        hi2Var2.b = d;
        if (q0()) {
            hi2Var2.d = -1771658281;
            hi2Var2.e = 476488663;
        } else {
            hi2Var2.d = -1774024971;
            hi2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (dl5 dl5Var : asList) {
            if (dl5Var instanceof cl5) {
                arrayList.add(new h63(20.0f, (byte) 1));
            } else if (dl5Var instanceof bl5) {
                arrayList.add(new h63(20.0f, (byte) 0));
            }
        }
        hi2Var2.r = arrayList;
        hi2Var2.c = 2.0f;
        u15 u15Var = this.F;
        rn4 rn4Var = u15Var.a;
        rn4Var.getClass();
        try {
            nde ndeVar = (nde) rn4Var.b;
            Parcel R = ndeVar.R();
            god.b(R, hi2Var2);
            Parcel Q = ndeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = mze.b;
            if (readStrongBinder == null) {
                s6dVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof w3f) {
                    s6dVar = (w3f) queryLocalInterface;
                } else {
                    s6dVar = new s6d(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            fi2 fi2Var = new fi2(s6dVar);
            vn4 vn4Var = new vn4(u15Var, fi2Var, false, (byte) 2);
            u15Var.c.put(fi2Var, vn4Var);
            this.L = vn4Var;
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    @Override
    public final boolean finishFragment(boolean z) {
        if (z0()) {
            return false;
        }
        return super.finishFragment(z);
    }

    public final Bitmap g0(td6 td6Var) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(gl.M(62.0f), gl.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(2131231658);
                drawable.setBounds(0, 0, gl.M(62.0f), gl.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                rb0 rb0Var = new rb0((kqb) null);
                TLRPC.User user = td6Var.c;
                if (user != null) {
                    rb0Var.q(user);
                } else {
                    TLRPC.Chat chat = td6Var.d;
                    if (chat != null) {
                        rb0Var.p(chat);
                    }
                }
                canvas.translate(gl.M(6.0f), gl.M(6.0f));
                rb0Var.setBounds(0, 0, gl.M(50.0f), gl.M(50.0f));
                rb0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = td6Var.h;
                if (imageReceiver != null && imageReceiver.C()) {
                    bitmap = td6Var.h.n();
                } else {
                    bitmap = null;
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = gl.M(50.0f) / bitmap.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(gl.M(6.0f), gl.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(gl.M(6.0f), gl.M(6.0f), gl.M(56.0f), gl.M(56.0f));
                    canvas.drawRoundRect(rectF, gl.M(25.0f), gl.M(25.0f), paint);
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
                yc4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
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
            arrayList.add(new prb(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.wj));
            i++;
        }
        arrayList.add(new prb(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h5));
        doa doaVar = this.r;
        if (doaVar != null) {
            editTextBoldCursor = doaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new prb(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.j5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.jj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.kj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.pj));
        arrayList.add(new prb(this.R, 393216, new Class[]{m7a.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, pqb.ej));
        arrayList.add(new prb(this.R, 393216, new Class[]{m7a.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, pqb.hj));
        arrayList.add(new prb(this.R, 393248, new Class[]{m7a.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, pqb.dj));
        arrayList.add(new prb(this.R, 393248, new Class[]{m7a.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, pqb.gj));
        arrayList.add(new prb(this.R, 196608, new Class[]{ne6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (orb) null, pqb.Hi));
        return arrayList;
    }

    public boolean h0() {
        return this instanceof ju1;
    }

    public final void i0(ArrayList arrayList) {
        uk5 uk5Var;
        if (this.n0) {
            uk5Var = ((w6f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            uk5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (uk5Var != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((hk4) uk5Var).T(new zk5(geoPoint.lat, geoPoint._long));
                }
                a0(message);
                if (this.c.getVisibility() != 8 && y57.B1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new yd5(this, (byte) 12)).start();
                }
            }
        }
        if (uk5Var != null) {
            if (this.n0) {
                this.R.z0(0, gl.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.C3()) {
                try {
                    hk4 hk4Var = (hk4) uk5Var;
                    zk5 a = hk4Var.d().a();
                    zk5 y0 = y0(a, 100.0d, 100.0d);
                    hk4Var.T(y0(a, -100.0d, -100.0d));
                    hk4Var.T(y0);
                    s15 d = hk4Var.d();
                    if (arrayList.size() > 1) {
                        try {
                            rk5 newCameraUpdateLatLngBounds = ((w6f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(d, gl.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (en2.h(getThemedColor(pqb.d6)) > 0.699999988079071d) {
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

    public final boolean k0() {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        int i2;
        boolean z4 = false;
        if (this.F != null) {
            ArrayList arrayList = new ArrayList();
            if (getConnectionsManager() != null) {
                i = getConnectionsManager().getCurrentTime();
            } else {
                i = 0;
            }
            ArrayList arrayList2 = this.o0;
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                td6 td6Var = (td6) arrayList2.get(i3);
                t15 t15Var = td6Var.e;
                if (t15Var != null && (message = td6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                    arrayList.add(t15Var.a());
                }
            }
            if (this.p0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.z0;
            if (location != null && !z) {
                arrayList.add(new zk5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    uk5 onCreateLatLngBoundsBuilder = ((w6f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        zk5 zk5Var = (zk5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((hk4) onCreateLatLngBoundsBuilder).T(zk5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = zk5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = zk5Var.b;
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
                                yc4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            yc4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        hk4 hk4Var = (hk4) onCreateLatLngBoundsBuilder;
                        hk4Var.T(new zk5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        hk4Var.T(new zk5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((w6f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((hk4) onCreateLatLngBoundsBuilder).d(), gl.M(60.0f)));
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z2 = z4;
                }
            }
        }
        return false;
    }

    public final void l0(boolean z) {
        int i;
        if (this.R != null) {
            int i2 = this.mSystemInsets.d;
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            if (measuredHeight != 0) {
                byte b = this.N0;
                if (b == 6) {
                    this.O0 = uv6.x(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.O0 = uv6.x(73.0f, measuredHeight, i2);
                } else {
                    this.O0 = uv6.x(66.0f, measuredHeight, i2);
                }
                rd6 rd6Var = this.R0;
                if (rd6Var != null && rd6Var.W(8) > 0) {
                    this.O0 -= gl.M(200.0f);
                }
                this.c0 = gl.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = gl.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((st) ((jm2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = n0();
                    u15 u15Var = this.F;
                    if (u15Var != null) {
                        u15Var.n(gl.M(70.0f), 0, gl.M(70.0f), m0());
                    }
                    ((st) ((jm2) this.H).b).setLayoutParams(layoutParams2);
                }
                this.Q.f();
                if (z) {
                    if (b == 3) {
                        i = 73;
                    } else if (b != 1 && b != 2) {
                        i = 0;
                    } else {
                        i = 66;
                    }
                    this.V.g1(0, -gl.M(i));
                    M0(false);
                    this.R.post(new jw1(this, i, (byte) 3));
                    return;
                }
                M0(false);
            }
        }
    }

    public final int m0() {
        return gl.M(10.0f) + this.h0 + this.c0;
    }

    public final int n0() {
        return gl.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean o0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(y57.B0(this.J0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            i0(arrayList);
        } else {
            arrayList = null;
        }
        if (fg3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (fd2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = y57.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new hv2(this, B0, (byte) 1));
        if (arrayList != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        hz8 hz8Var = this.O;
        if (hz8Var != null) {
            if (z) {
                hz8Var.a();
                return false;
            }
        } else {
            wk5 wk5Var = this.H;
            if (wk5Var != null && ((GLSurfaceView) ((jm2) wk5Var).f) != null && !this.J) {
                if (z) {
                    z0();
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
        getNotificationCenter().b(this, ep7.s);
        ep7.e().b(this, ep7.y4);
        ep7.e().b(this, ep7.z4);
        ep7.e().b(this, ep7.G4);
        y57 y57Var = this.J0;
        if (y57Var != null && y57Var.C3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, ep7.m0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ol6 ol6Var = this.e0;
        if (ol6Var != null) {
            ol6Var.i = true;
            ol6Var.g = false;
            ol6Var.d();
            ol6Var.d = null;
            ol6Var.e = null;
            ol6Var.f = null;
        }
        ep7.e().n(this, ep7.y4);
        ep7.e().n(this, ep7.z4);
        ep7.e().n(this, ep7.G4);
        getNotificationCenter().n(this, ep7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ep7.m0);
        L0();
        if (this.G0 != null) {
            try {
                ((zm3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            wk5 wk5Var = this.H;
            if (wk5Var != null) {
                ((jm2) wk5Var).z();
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        od6 od6Var = this.Q;
        if (od6Var != null) {
            od6Var.F();
        }
        v42 v42Var = this.T;
        if (v42Var != null) {
            v42Var.F();
        }
        hd6 hd6Var = this.Q0;
        if (hd6Var != null) {
            gl.r(hd6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            td6 td6Var = (td6) arrayList.get(i);
            ImageReceiver imageReceiver = td6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                td6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        b0();
    }

    @Override
    public final void onLowMemory() {
        uq9 uq9Var;
        super.onLowMemory();
        wk5 wk5Var = this.H;
        if (wk5Var != null && this.x0 && (uq9Var = (uq9) ((gr2) ((st) ((jm2) wk5Var).b).b).a) != null) {
            try {
                y3f y3fVar = (y3f) uq9Var.c;
                y3fVar.V(y3fVar.R(), 6);
            } catch (RemoteException e) {
                m6d.i(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        wk5 wk5Var = this.H;
        if (wk5Var != null && this.x0) {
            try {
                ((jm2) wk5Var).A();
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.y0 = false;
        L0();
        if (this.G0 != null) {
            try {
                ((zm3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                yc4.g(e2, true);
            }
        }
        O0();
    }

    @Override
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        gl.W2(getParentActivity(), this.classGuid);
        gl.z2(getParentActivity(), this.classGuid);
        wk5 wk5Var = this.H;
        if (wk5Var != null && this.x0) {
            try {
                ((jm2) wk5Var).B();
            } catch (Throwable th) {
                yc4.g(th, true);
            }
        }
        this.y0 = true;
        J0();
        K0();
        C0();
        l0(true);
        if (h0()) {
            this.t0 = false;
        } else if (this.t0 && (parentActivity = getParentActivity()) != null) {
            this.t0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        hd6 hd6Var = this.Q0;
        if (hd6Var != null) {
            gl.r(hd6Var);
            gl.e3(this.Q0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            d0();
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            doa doaVar = this.r;
            if (doaVar != null && doaVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(pqb.j5));
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((st) ((jm2) this.H).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((st) ((jm2) this.H).b).getParent()).removeView((st) ((jm2) this.H).b);
                }
            } catch (Exception unused) {
            }
            b6 b6Var = this.P;
            if (b6Var != null) {
                b6Var.addView((st) ((jm2) this.H).b, 0, que.e(-1, n0(), 51));
                M0(false);
                x0();
                C0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((st) ((jm2) this.H).b, 0, que.e(-1, -1, 51));
            }
        }
    }

    public final UndoView p0() {
        UndoView[] undoViewArr = this.x;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(2, true);
            this.P.removeView(undoViewArr[0]);
            this.P.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final boolean q0() {
        if ((getResourceProvider() == null && pqb.I.o()) || gl.B(getThemedColor(pqb.d6)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void r0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.T.H(i);
        if (H != null && H.icon != null && this.F != null) {
            this.K0 = true;
            this.simpleActionBar.o(true);
            boolean equals = "pin".equals(H.icon);
            u15 u15Var = this.F;
            if (equals) {
                e = u15Var.e();
                f = 4.0f;
            } else {
                e = u15Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            u15 u15Var2 = this.F;
            IMapsProvider j = org.telegram.messenger.a.j();
            TLRPC.GeoPoint geoPoint = H.geo;
            u15Var2.b(((w6f) j).newCameraUpdateLatLngZoom(new zk5(geoPoint.lat, geoPoint._long), f2));
            Location location = this.A0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.A0.setLongitude(H.geo._long);
            }
            this.Q.L(this.A0);
        }
    }

    public final void s0() {
        hd6 hd6Var;
        getLocationController().j(this.m0);
        if (!this.isPaused && (hd6Var = this.Q0) != null) {
            gl.e3(hd6Var, 5000L);
        }
    }

    public final void t0() {
        this.glassEngine.g();
    }

    public final void u0(int i, TLRPC.User user, boolean z) {
        int i2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (z) {
            le6 h = getLocationController().h(this.m0);
            if (h != null) {
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                tL_messages_editMessage.peer = getMessagesController().j1(h.a);
                tL_messages_editMessage.id = h.b;
                tL_messages_editMessage.flags |= 16384;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                tL_messages_editMessage.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                Location location = me6.f(this.currentAccount).s;
                tL_messages_editMessage.media.geo_point.lat = gl.c0(location.getLatitude());
                tL_messages_editMessage.media.geo_point._long = gl.c0(location.getLongitude());
                tL_messages_editMessage.media.geo_point.accuracy_radius = (int) location.getAccuracy();
                TLRPC.InputMedia inputMedia = tL_messages_editMessage.media;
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
                inputMedia.heading = me6.e(location);
                TLRPC.InputMedia inputMedia2 = tL_messages_editMessage.media;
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
                y57 y57Var = h.h;
                if (y57Var != null && (message = y57Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().s1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(tL_messages_editMessage, null);
                ep7.e().k(ep7.G4, new Object[0]);
                return;
            }
            return;
        }
        H0(i, 0, user);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        this.glassEngine.g();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void x0() {
        SharedPreferences e1;
        int i;
        ImageView imageView = this.c;
        if (imageView != null && imageView.getVisibility() == 0 && !this.E && (i = (e1 = ce7.e1()).getInt("proximityhint", 0)) < 3) {
            e1.edit().putInt("proximityhint", i + 1).commit();
            if (fg3.D(this.m0)) {
                this.s.u(sc6.a0("ProximityTooltioUser", null, 2131746331, cec.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
            } else {
                this.s.u(sc6.M0(2131746332, null));
            }
            this.s.w();
        }
    }

    public final boolean z0() {
        GLSurfaceView gLSurfaceView;
        wk5 wk5Var = this.H;
        if (wk5Var != null && (gLSurfaceView = (GLSurfaceView) ((jm2) wk5Var).f) != null && !this.J) {
            gLSurfaceView.queueEvent(new c76(this, gLSurfaceView, (byte) 9));
            return true;
        }
        return false;
    }
}
