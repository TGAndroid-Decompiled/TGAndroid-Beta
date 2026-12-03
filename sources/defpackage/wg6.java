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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public class wg6 extends e implements as7 {
    public Location A0;
    public int B0;
    public hr2 C0;
    public h45 D0;
    public boolean E;
    public boolean E0;
    public i45 F;
    public mn5 F0;
    public on5 G;
    public eg6 G0;
    public tn5 H;
    public TLRPC.TL_channelLocation H0;
    public on5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public u87 J0;
    public float K;
    public boolean K0;
    public em4 L;
    public boolean L0;
    public double M;
    public sg6 M0;
    public boolean N;
    public final byte N0;
    public l29 O;
    public int O0;
    public b6 P;
    public qg6 P0;
    public mg6 Q;
    public fg6 Q0;
    public su R;
    public pg6 R0;
    public mc9 S;
    public i95 S0;
    public a62 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public w86 V;
    public boolean V0;
    public ira W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public hm0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public ira d;
    public TextureView d0;
    public LinearLayout e;
    public ko6 e0;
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
    public final bm6 p0;
    public long q0;
    public ira r;
    public boolean r0;
    public gk5 s;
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

    public wg6(int i) {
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
        this.p0 = new bm6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (pl.q.x - a.getCurrentActionBarHeight()) - pl.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        pl.b0();
    }

    public static View l0(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View l0 = l0(viewGroup.getChildAt(i), cls);
                if (l0 != null) {
                    return l0;
                }
            }
            return null;
        }
        return null;
    }

    public static wn5 z0(wn5 wn5Var, double d, double d2) {
        double d3 = wn5Var.a;
        return new wn5(d3 + Math.toDegrees(d / 6366198.0d), wn5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final boolean A0() {
        GLSurfaceView gLSurfaceView;
        tn5 tn5Var = this.H;
        if (tn5Var != null && (gLSurfaceView = (GLSurfaceView) ((sn2) tn5Var).f) != null && !this.J) {
            gLSurfaceView.queueEvent(new y96(this, gLSurfaceView, (byte) 9));
            return true;
        }
        return false;
    }

    public final void B0(rg6 rg6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (rg6Var != null && (message = rg6Var.b) != null) {
            TLRPC.GeoPoint geoPoint = message.media.geo;
            d = geoPoint.lat;
            d2 = geoPoint._long;
        } else {
            u87 u87Var = this.J0;
            if (u87Var != null) {
                TLRPC.GeoPoint geoPoint2 = u87Var.k.media.geo;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            } else {
                TLRPC.GeoPoint geoPoint3 = this.H0.geo_point;
                d = geoPoint3.lat;
                d2 = geoPoint3._long;
            }
        }
        boolean z = e21.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    public final void C0(final boolean z) {
        final TLRPC.User user;
        if (this.M0 != null && !j0() && getParentActivity() != null && this.z0 != null && g0()) {
            if (vh3.D(this.m0)) {
                user = getMessagesController().X1(Long.valueOf(this.m0));
            } else {
                user = null;
            }
            showDialog(rj.B(getParentActivity(), z, user, new ij7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    wg6.this.w0(i, user, z2);
                }
            }, null));
        }
    }

    public final void D0() {
        SurfaceView surfaceView;
        SurfaceView surfaceView2;
        if (this.e0 != null && this.H != null) {
            TextureView textureView = this.d0;
            if ((textureView == null || !textureView.isAttachedToWindow()) && ((surfaceView = this.e0.d) == null || !surfaceView.isAttachedToWindow())) {
                fu fuVar = (fu) ((sn2) this.H).b;
                TextureView textureView2 = (TextureView) l0(fuVar, TextureView.class);
                this.d0 = textureView2;
                ko6 ko6Var = this.e0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) l0(fuVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (ko6Var.d != surfaceView2) {
                    ko6Var.d = surfaceView2;
                    ko6Var.c();
                }
                TextureView textureView3 = this.d0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof tg6)) {
                        this.d0.setSurfaceTextureListener(new tg6(this, surfaceTextureListener));
                    }
                }
                P0();
            }
            TextureView textureView4 = this.d0;
            if (textureView4 == null) {
                this.e0.c();
                return;
            }
            TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
            if (!(surfaceTextureListener2 instanceof tg6)) {
                this.d0.setSurfaceTextureListener(new tg6(this, surfaceTextureListener2));
            }
        }
    }

    public final void E0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        rg6 rg6Var = (rg6) this.p0.f(getUserConfig().e());
        jh6 h = getLocationController().h(this.m0);
        if (rg6Var != null && h != null && rg6Var.b.id == h.b) {
            wn5 wn5Var = new wn5(location.getLatitude(), location.getLongitude());
            rg6Var.e.b(wn5Var);
            h45 h45Var = rg6Var.f;
            if (h45Var != null) {
                h45Var.b(wn5Var);
            }
            if (this.q0 == rg6Var.a) {
                this.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(rg6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            wn5 wn5Var2 = new wn5(location.getLatitude(), location.getLongitude());
            mg6 mg6Var = this.Q;
            if (mg6Var != null) {
                mg6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(wn5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(wn5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        l29 l29Var = this.O;
        if (l29Var != null) {
            l29Var.c(true);
        }
        em4 em4Var = this.L;
        if (em4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            nj2 nj2Var = (nj2) em4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            nj2Var.getClass();
            try {
                vxe vxeVar = (vxe) nj2Var.a;
                Parcel R = vxeVar.R();
                bsd.b(R, latLng);
                vxeVar.V(R, 3);
            } catch (RemoteException e) {
                h7d.k(e);
                return;
            }
        }
        hr2 hr2Var = this.C0;
        if (hr2Var != null) {
            hr2Var.a(this.z0);
        }
        Q0(true);
        R0();
    }

    public final void F0(View view) {
        hm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(h0e.l(getResourceProvider()));
        c.s(pl.M(23.0f));
        c.r(pl.M(6.0f));
        view.setBackground(c);
        d5f.a(view);
    }

    public final void G0(u87 u87Var) {
        this.J0 = u87Var;
        this.m0 = u87.B0(u87Var.k);
    }

    public final void H0(rg6 rg6Var) {
        if (rg6Var.h == null) {
            TLRPC.User user = rg6Var.c;
            TLRPC.Chat chat = rg6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            pc0 pc0Var = new pc0((stb) null);
            if (user != null) {
                pc0Var.q(user);
            } else {
                pc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new y54(this, rg6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, pc0Var, null);
            rg6Var.h = imageReceiver;
        }
    }

    public final void I0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = pl.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = pl.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = kh6.e(this.z0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.M0.b(tL_messageMediaGeoLive, this.N0, true, 0, 0L);
        if (i2 > 0) {
            this.O.M = true;
            this.c.setImageResource(2131232219);
            l29 l29Var = this.O;
            if (l29Var != null) {
                l29Var.a();
            }
            r0().k(0L, 24, Integer.valueOf(i2), user, null, null);
            return;
        }
        finishFragment();
    }

    public final void J0(boolean z, boolean z2) {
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
        scaleX.scaleY(f4).setInterpolator(k63.h).setDuration(420L).withEndAction(new xgc((byte) 24, this, z)).start();
    }

    public final void K0() {
        if (this.F != null && this.y0) {
            hr2 hr2Var = this.C0;
            if (hr2Var == null) {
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
                        hr2Var = new hr2(new eg6(this, (byte) 3));
                        this.C0 = hr2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            }
            hr2Var.a(this.z0);
            hr2 hr2Var2 = this.C0;
            if (!hr2Var2.f) {
                try {
                    if (hr2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        hr2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            hr2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                hr2Var2.d = hr2Var2.b.getDefaultSensor(1);
                                hr2Var2.e = hr2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = hr2Var2.c;
                    if (sensor != null) {
                        hr2Var2.b.registerListener(hr2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = hr2Var2.d;
                        if (sensor2 != null && hr2Var2.e != null) {
                            hr2Var2.b.registerListener(hr2Var2, sensor2, 1);
                            hr2Var2.b.registerListener(hr2Var2, hr2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    hr2Var2.f = true;
                    hr2Var2.I = 0L;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
            }
        }
    }

    public final void L0() {
        if (this.y0 && !this.k0) {
            if (this.G0 == null) {
                mn5 onCreateLocationRequest = ((oo3) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.F0 = onCreateLocationRequest;
                ((e45) onCreateLocationRequest).c();
                ((e45) this.F0).b();
                ((e45) this.F0).a();
                this.G0 = new eg6(this, (byte) 2);
            }
            try {
                ((oo3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final void M0() {
        hr2 hr2Var = this.C0;
        if (hr2Var != null && hr2Var.f) {
            hr2Var.f = false;
            hr2Var.x = false;
            try {
                hr2Var.b.unregisterListener(hr2Var);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final void N0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        pd9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -pl.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            tn5 tn5Var = this.H;
            int i4 = 4;
            if (i2 <= 0) {
                if (((fu) ((sn2) tn5Var).b).getVisibility() == 0) {
                    ((fu) ((sn2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((fu) ((sn2) tn5Var).b).getVisibility() == 4) {
                ((fu) ((sn2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((fu) ((sn2) this.H).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.X;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((x07.x(53.0f, i2 - this.h0, pl.M(46.0f) + dh0.h(this.mSystemInsets.b)) - pl.M(7.0f)) / pl.M(48.0f));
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
                P0();
            }
            View view = this.U;
            if (view != null) {
                if (view.getTag() != null) {
                    f = 69.0f;
                }
                int M = ((i2 / 2) + (i5 - pl.M(f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((fu) ((sn2) this.H).b).getLayoutParams()) != null && layoutParams.height != p0()) {
                layoutParams.height = p0();
                i45 i45Var = this.F;
                if (i45Var != null) {
                    i45Var.n(pl.M(70.0f), 0, pl.M(70.0f), o0());
                }
                ((fu) ((sn2) this.H).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void O0() {
        if (this.u0) {
            boolean z = this.w0;
            mc9 mc9Var = this.S;
            if (z) {
                mc9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.S.setVisibility(8);
                return;
            }
            mc9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void P0() {
        tn5 tn5Var;
        boolean z;
        b6 b6Var;
        ko6 ko6Var = this.e0;
        if (ko6Var != null && (tn5Var = this.H) != null) {
            fu fuVar = (fu) ((sn2) tn5Var).b;
            if (this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && fuVar.getParent() != null && fuVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (ko6Var.g != z) {
                ko6Var.g = z;
                if (z) {
                    ko6Var.c();
                } else {
                    ko6Var.f();
                }
            }
        }
    }

    public final void Q0(boolean z) {
        Location location;
        boolean z2;
        float f;
        int i;
        if (this.F != null && (location = this.z0) != null) {
            hr2 hr2Var = this.C0;
            if (hr2Var != null && hr2Var.H) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                h45 h45Var = this.D0;
                int i2 = 2131231656;
                if (h45Var == null) {
                    gj4 gj4Var = (gj4) ((qaf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((ep6) gj4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                    ep6 ep6Var = (ep6) gj4Var.b;
                    ep6Var.r = true;
                    ep6Var.e = 0.5f;
                    ep6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231657;
                    } else {
                        i = 2131231656;
                    }
                    ep6Var.d = wzd.b(i);
                    this.D0 = this.F.a(gj4Var);
                    this.E0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.z0.getLongitude();
                    dp6 dp6Var = h45Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    dp6Var.getClass();
                    try {
                        ysf ysfVar = (ysf) dp6Var.a;
                        Parcel R = ysfVar.R();
                        bsd.b(R, latLng);
                        ysfVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                h45 h45Var2 = this.D0;
                if (h45Var2 != null) {
                    if (z2 != this.E0) {
                        if (z2) {
                            i2 = 2131231657;
                        }
                        h45Var2.a.a(wzd.b(i2));
                        this.E0 = z2;
                    }
                    h45 h45Var3 = this.D0;
                    if (z2) {
                        f = this.C0.G;
                    } else {
                        f = 0.0f;
                    }
                    h45Var3.c(f);
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
    }

    public final void R0() {
        int i;
        boolean z;
        TLRPC.MessageMedia messageMedia;
        int i2;
        if (this.b == null) {
            return;
        }
        boolean z2 = false;
        if (this.r0) {
            J0(false, true);
            m0();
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
            TLRPC.Message message = ((rg6) arrayList.get(i4)).b;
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
        J0(z2, true);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.n5));
        hashSet.add(Integer.valueOf(wtb.a7));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.Ji));
        hashSet.add(Integer.valueOf(wtb.fj));
        hashSet.add(Integer.valueOf(wtb.ij));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.yj));
        hashSet.add(Integer.valueOf(wtb.wj));
        hashSet.add(Integer.valueOf(wtb.xj));
    }

    public final rg6 c0(TLRPC.Message message) {
        rg6 rg6Var;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long C1 = u87.C1(message.from_id);
        bm6 bm6Var = this.p0;
        rg6 rg6Var2 = (rg6) bm6Var.f(C1);
        if (rg6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                obj.c = getMessagesController().X1(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long B0 = u87.B0(message);
                if (vh3.D(B0)) {
                    obj.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    obj.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                obj.a = B0;
            }
            H0(obj);
            try {
                gj4 gj4Var = (gj4) ((qaf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ep6 ep6Var = (ep6) gj4Var.b;
                ((ep6) gj4Var.b).a = new LatLng(d, d2);
                Bitmap i0 = i0(obj);
                rg6Var = obj;
                if (i0 != null) {
                    ep6Var.d = wzd.a(i0);
                    ep6Var.e = 0.5f;
                    ep6Var.f = 0.8010882f;
                    obj.e = this.F.a(gj4Var);
                    if (!mhc.D(obj.c)) {
                        gj4 gj4Var2 = (gj4) ((qaf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((ep6) gj4Var2.b).a = new LatLng(d, d2);
                        ep6 ep6Var2 = (ep6) gj4Var2.b;
                        ep6Var2.r = true;
                        ep6Var2.e = 0.5f;
                        ep6Var2.f = 0.5f;
                        h45 a = this.F.a(gj4Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(wzd.b(2131231657));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(wzd.b(2131231656));
                            obj.g = false;
                        }
                    }
                    this.o0.add(obj);
                    bm6Var.k(obj.a, obj);
                    jh6 h = getLocationController().h(this.m0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    rg6Var = obj;
                    rg6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        rg6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.z0;
                            rg6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.z0.getLongitude();
                                dp6 dp6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                dp6Var.getClass();
                                try {
                                    ysf ysfVar = (ysf) dp6Var.a;
                                    Parcel R = ysfVar.R();
                                    bsd.b(R, latLng);
                                    ysfVar.V(R, 3);
                                    rg6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
                rg6Var = obj;
            }
        } else {
            rg6Var2.b = message;
            dp6 dp6Var2 = rg6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            dp6Var2.getClass();
            try {
                ysf ysfVar2 = (ysf) dp6Var2.a;
                Parcel R2 = ysfVar2.R();
                bsd.b(R2, latLng2);
                ysfVar2.V(R2, 3);
                int i4 = (this.q0 > rg6Var2.a ? 1 : (this.q0 == rg6Var2.a ? 0 : -1));
                rg6Var = rg6Var2;
                if (i4 == 0) {
                    this.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(rg6Var2.e.a()));
                    rg6Var = rg6Var2;
                }
            } catch (RemoteException e3) {
                h7d.k(e3);
                return null;
            }
        }
        l29 l29Var = this.O;
        if (l29Var != null) {
            l29Var.c(true);
        }
        R0();
        return rg6Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg6.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        if (this.fragmentView != null && this.R != null) {
            gu5 gu5Var = this.mSystemInsets;
            int i = gu5Var.b;
            int i2 = gu5Var.d;
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                int h = dh0.h(i) - pl.M(6.0f);
                if (layoutParams.topMargin != h) {
                    layoutParams.topMargin = h;
                    this.X.requestLayout();
                }
            }
            this.R.setClipToPadding(false);
            this.R.setPadding(0, 0, 0, i2);
            mc9 mc9Var = this.S;
            if (mc9Var != null) {
                mc9Var.setClipToPadding(false);
                dh0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                n0(false);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mg6 mg6Var;
        long B0;
        mg6 mg6Var2;
        if (i == es7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == es7.y4) {
            this.k0 = false;
            mg6 mg6Var3 = this.Q;
            if (mg6Var3 != null) {
                mg6Var3.O(false, false);
            }
            L0();
        } else if (i == es7.z4) {
            this.k0 = true;
            mg6 mg6Var4 = this.Q;
            if (mg6Var4 != null) {
                mg6Var4.O(true, false);
            }
        } else if (i == es7.G4) {
            mg6 mg6Var5 = this.Q;
            if (mg6Var5 != null) {
                mg6Var5.f();
            }
            R0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.m0 && this.J0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    u87 u87Var = (u87) arrayList.get(i3);
                    boolean D3 = u87Var.D3();
                    TLRPC.Message message = u87Var.k;
                    if (D3) {
                        c0(message);
                        z = true;
                    } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && vh3.D(u87.B0(message))) {
                        this.c.setImageResource(2131232218);
                        em4 em4Var = this.L;
                        if (em4Var != null) {
                            em4Var.A();
                            this.L = null;
                        }
                    }
                }
                if (z && (mg6Var2 = this.Q) != null) {
                    mg6Var2.N(this.o0);
                }
            }
        } else if (i == es7.m0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.m0 && this.J0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    u87 u87Var2 = (u87) arrayList2.get(i4);
                    if (u87Var2.D3()) {
                        TLRPC.Message message2 = u87Var2.k;
                        TLRPC.Peer peer = message2.from_id;
                        if (peer != null) {
                            B0 = u87.C1(peer);
                        } else {
                            B0 = u87.B0(message2);
                        }
                        rg6 rg6Var = (rg6) this.p0.f(B0);
                        if (rg6Var != null) {
                            jh6 h = getLocationController().h(longValue);
                            if (h == null || h.b != u87Var2.f1()) {
                                TLRPC.Message message3 = u87Var2.k;
                                rg6Var.b = message3;
                                TLRPC.GeoPoint geoPoint = message3.media.geo;
                                wn5 wn5Var = new wn5(geoPoint.lat, geoPoint._long);
                                rg6Var.e.b(wn5Var);
                                if (this.q0 == rg6Var.a) {
                                    this.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(rg6Var.e.a()));
                                }
                                h45 h45Var = rg6Var.f;
                                if (h45Var != null) {
                                    h45Var.a();
                                    rg6Var.f.b(wn5Var);
                                    int i5 = u87Var2.k.media.heading;
                                    if (i5 != 0) {
                                        rg6Var.f.c(i5);
                                        if (!rg6Var.g) {
                                            rg6Var.f.a.a(wzd.b(2131231657));
                                            rg6Var.g = true;
                                        }
                                    } else if (rg6Var.g) {
                                        rg6Var.f.c(0.0f);
                                        rg6Var.f.a.a(wzd.b(2131231656));
                                        rg6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (mg6Var = this.Q) != null) {
                    mg6Var.f();
                    l29 l29Var = this.O;
                    if (l29Var != null) {
                        l29Var.c(true);
                    }
                }
                if (z2) {
                    R0();
                }
            }
        }
    }

    public final void e0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        fu fuVar;
        int i = wtb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        mc9 mc9Var = this.S;
        if (mc9Var != null && mc9Var.getVisibility() == 0) {
            mc9 mc9Var2 = this.S;
            sl0.a(mc9Var2, canvas, rectF, mc9Var2, viewGroup);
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
            tn5 tn5Var = this.H;
            if (tn5Var != null) {
                fuVar = (fu) ((sn2) tn5Var).b;
            } else {
                fuVar = null;
            }
            if (fuVar != null && fuVar.getParent() == this.P && fuVar.getVisibility() == 0 && fuVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && zoc.c(this.d0, this.P, rectF2)) {
                    if (fuVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (fuVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(fuVar.getX(), fuVar.getY(), fuVar.getX() + fuVar.getWidth(), fuVar.getY() + fuVar.getHeight());
                    this.e0.a(canvas, rectF2, fuVar.getAlpha());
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
            int M = pl.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.b0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(205);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.b0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            su suVar = this.R;
            sl0.a(suVar, canvas2, rectF, suVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void f0() {
        int i;
        hm0 hm0Var = this.Z;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        su suVar = this.R;
        if (suVar != null) {
            suVar.invalidate();
        }
        if (this.F != null) {
            if (pl.B(getThemedColor(wtb.d6)) < 0.721f) {
                i = 2131624086;
            } else {
                i = 0;
            }
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((qaf) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    em4 em4Var = this.L;
                    if (em4Var != null) {
                        em4Var.E(-1);
                        this.L.B(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                em4 em4Var2 = this.L;
                if (em4Var2 != null) {
                    em4Var2.E(-16777216);
                    this.L.B(536870912);
                }
            }
            D0();
        }
    }

    @Override
    public final boolean finishFragment(boolean z) {
        if (A0()) {
            return false;
        }
        return super.finishFragment(z);
    }

    public final boolean g0() {
        if (j0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = wtb.L5;
                    alertDialog$Builder.l(2131624122, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = qf6.M0(2131749293, null);
                    alertDialog$Builder.j(qf6.M0(2131751763, null), new eg6(this, (byte) 5));
                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                ve4.g(e, true);
                return true;
            }
        }
        return true;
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
            arrayList.add(new wub(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.wj));
            i++;
        }
        arrayList.add(new wub(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h5));
        ira iraVar = this.r;
        if (iraVar != null) {
            editTextBoldCursor = iraVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new wub(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.j5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.jj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.kj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.pj));
        arrayList.add(new wub(this.R, 393216, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.ej));
        arrayList.add(new wub(this.R, 393216, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.hj));
        arrayList.add(new wub(this.R, 393248, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.dj));
        arrayList.add(new wub(this.R, 393248, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.gj));
        arrayList.add(new wub(this.R, 196608, new Class[]{lh6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (vub) null, wtb.Hi));
        return arrayList;
    }

    public final void h0(int i) {
        p7f madVar;
        if (this.F == null) {
            return;
        }
        List<ao5> asList = Arrays.asList(new ao5[]{new Object(), new Object()});
        pn5 onCreateCircleOptions = ((qaf) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        pj2 pj2Var = (pj2) ((ap3) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        pj2Var.getClass();
        pj2Var.a = latLng;
        double d = i;
        pj2 pj2Var2 = (pj2) ((ap3) onCreateCircleOptions).b;
        pj2Var2.b = d;
        if (s0()) {
            pj2Var2.d = -1771658281;
            pj2Var2.e = 476488663;
        } else {
            pj2Var2.d = -1774024971;
            pj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (ao5 ao5Var : asList) {
            if (ao5Var instanceof zn5) {
                arrayList.add(new y73(20.0f, (byte) 1));
            } else if (ao5Var instanceof yn5) {
                arrayList.add(new y73(20.0f, (byte) 0));
            }
        }
        pj2Var2.r = arrayList;
        pj2Var2.c = 2.0f;
        i45 i45Var = this.F;
        up4 up4Var = i45Var.a;
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            Parcel R = iheVar.R();
            bsd.b(R, pj2Var2);
            Parcel Q = iheVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = f3f.b;
            if (readStrongBinder == null) {
                madVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof p7f) {
                    madVar = (p7f) queryLocalInterface;
                } else {
                    madVar = new mad(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            nj2 nj2Var = new nj2(madVar);
            em4 em4Var = new em4(i45Var, nj2Var, false, (byte) 4);
            i45Var.c.put(nj2Var, em4Var);
            this.L = em4Var;
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final Bitmap i0(rg6 rg6Var) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(pl.M(62.0f), pl.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(2131231658);
                drawable.setBounds(0, 0, pl.M(62.0f), pl.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                pc0 pc0Var = new pc0((stb) null);
                TLRPC.User user = rg6Var.c;
                if (user != null) {
                    pc0Var.q(user);
                } else {
                    TLRPC.Chat chat = rg6Var.d;
                    if (chat != null) {
                        pc0Var.p(chat);
                    }
                }
                canvas.translate(pl.M(6.0f), pl.M(6.0f));
                pc0Var.setBounds(0, 0, pl.M(50.0f), pl.M(50.0f));
                pc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = rg6Var.h;
                if (imageReceiver != null && imageReceiver.C()) {
                    bitmap = rg6Var.h.n();
                } else {
                    bitmap = null;
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = pl.M(50.0f) / bitmap.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(pl.M(6.0f), pl.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(pl.M(6.0f), pl.M(6.0f), pl.M(56.0f), pl.M(56.0f));
                    canvas.drawRoundRect(rectF, pl.M(25.0f), pl.M(25.0f), paint);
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
                ve4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (mo2.h(getThemedColor(wtb.d6)) > 0.699999988079071d) {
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

    public boolean j0() {
        return this instanceof jv1;
    }

    public final void k0(ArrayList arrayList) {
        rn5 rn5Var;
        if (this.n0) {
            rn5Var = ((qaf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            rn5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (rn5Var != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((oz3) rn5Var).C(new wn5(geoPoint.lat, geoPoint._long));
                }
                c0(message);
                if (this.c.getVisibility() != 8 && u87.C1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new be5(this, (byte) 14)).start();
                }
            }
        }
        if (rn5Var != null) {
            if (this.n0) {
                this.R.A0(0, pl.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.D3()) {
                try {
                    oz3 oz3Var = (oz3) rn5Var;
                    wn5 a = oz3Var.z().a();
                    wn5 z0 = z0(a, 100.0d, 100.0d);
                    oz3Var.C(z0(a, -100.0d, -100.0d));
                    oz3Var.C(z0);
                    g45 z = oz3Var.z();
                    if (arrayList.size() > 1) {
                        try {
                            on5 newCameraUpdateLatLngBounds = ((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(z, pl.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean m0() {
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
                rg6 rg6Var = (rg6) arrayList2.get(i3);
                h45 h45Var = rg6Var.e;
                if (h45Var != null && (message = rg6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                    arrayList.add(h45Var.a());
                }
            }
            if (this.p0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.z0;
            if (location != null && !z) {
                arrayList.add(new wn5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    rn5 onCreateLatLngBoundsBuilder = ((qaf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        wn5 wn5Var = (wn5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((oz3) onCreateLatLngBoundsBuilder).C(wn5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = wn5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = wn5Var.b;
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
                                ve4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            ve4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        oz3 oz3Var = (oz3) onCreateLatLngBoundsBuilder;
                        oz3Var.C(new wn5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        oz3Var.C(new wn5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((oz3) onCreateLatLngBoundsBuilder).z(), pl.M(60.0f)));
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z2 = z4;
                }
            }
        }
        return false;
    }

    public final void n0(boolean z) {
        int i;
        if (this.R != null) {
            int i2 = this.mSystemInsets.d;
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            if (measuredHeight != 0) {
                byte b = this.N0;
                if (b == 6) {
                    this.O0 = x07.x(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.O0 = x07.x(73.0f, measuredHeight, i2);
                } else {
                    this.O0 = x07.x(66.0f, measuredHeight, i2);
                }
                pg6 pg6Var = this.R0;
                if (pg6Var != null && pg6Var.Y(8) > 0) {
                    this.O0 -= pl.M(200.0f);
                }
                this.c0 = pl.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = pl.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((fu) ((sn2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = p0();
                    i45 i45Var = this.F;
                    if (i45Var != null) {
                        i45Var.n(pl.M(70.0f), 0, pl.M(70.0f), o0());
                    }
                    ((fu) ((sn2) this.H).b).setLayoutParams(layoutParams2);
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
                    this.V.g1(0, -pl.M(i));
                    N0(false);
                    this.R.post(new jx1(this, i, (byte) 3));
                    return;
                }
                N0(false);
            }
        }
    }

    public final int o0() {
        return pl.M(10.0f) + this.h0 + this.c0;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        l29 l29Var = this.O;
        if (l29Var != null) {
            if (z) {
                l29Var.a();
                return false;
            }
        } else {
            tn5 tn5Var = this.H;
            if (tn5Var != null && ((GLSurfaceView) ((sn2) tn5Var).f) != null && !this.J) {
                if (z) {
                    A0();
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
        getNotificationCenter().b(this, es7.s);
        es7.e().b(this, es7.y4);
        es7.e().b(this, es7.z4);
        es7.e().b(this, es7.G4);
        u87 u87Var = this.J0;
        if (u87Var != null && u87Var.D3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, es7.m0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ko6 ko6Var = this.e0;
        if (ko6Var != null) {
            ko6Var.i = true;
            ko6Var.g = false;
            ko6Var.f();
            ko6Var.d = null;
            ko6Var.e = null;
            ko6Var.f = null;
        }
        es7.e().n(this, es7.y4);
        es7.e().n(this, es7.z4);
        es7.e().n(this, es7.G4);
        getNotificationCenter().n(this, es7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, es7.m0);
        M0();
        if (this.G0 != null) {
            try {
                ((oo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            tn5 tn5Var = this.H;
            if (tn5Var != null) {
                ((sn2) tn5Var).y();
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        mg6 mg6Var = this.Q;
        if (mg6Var != null) {
            mg6Var.F();
        }
        a62 a62Var = this.T;
        if (a62Var != null) {
            a62Var.F();
        }
        fg6 fg6Var = this.Q0;
        if (fg6Var != null) {
            pl.r(fg6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rg6 rg6Var = (rg6) arrayList.get(i);
            ImageReceiver imageReceiver = rg6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                rg6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        d0();
    }

    @Override
    public final void onLowMemory() {
        ys9 ys9Var;
        super.onLowMemory();
        tn5 tn5Var = this.H;
        if (tn5Var != null && this.x0 && (ys9Var = (ys9) ((o3c) ((fu) ((sn2) tn5Var).b).b).b) != null) {
            try {
                r7f r7fVar = (r7f) ys9Var.c;
                r7fVar.V(r7fVar.R(), 6);
            } catch (RemoteException e) {
                h7d.k(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        tn5 tn5Var = this.H;
        if (tn5Var != null && this.x0) {
            try {
                ((sn2) tn5Var).z();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.y0 = false;
        M0();
        if (this.G0 != null) {
            try {
                ((oo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
        P0();
    }

    @Override
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        pl.X2(getParentActivity(), this.classGuid);
        pl.A2(getParentActivity(), this.classGuid);
        tn5 tn5Var = this.H;
        if (tn5Var != null && this.x0) {
            try {
                ((sn2) tn5Var).A();
            } catch (Throwable th) {
                ve4.g(th, true);
            }
        }
        this.y0 = true;
        K0();
        L0();
        D0();
        n0(true);
        if (j0()) {
            this.t0 = false;
        } else if (this.t0 && (parentActivity = getParentActivity()) != null) {
            this.t0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        fg6 fg6Var = this.Q0;
        if (fg6Var != null) {
            pl.r(fg6Var);
            pl.f3(this.Q0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            ira iraVar = this.r;
            if (iraVar != null && iraVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(wtb.j5));
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((fu) ((sn2) this.H).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((fu) ((sn2) this.H).b).getParent()).removeView((fu) ((sn2) this.H).b);
                }
            } catch (Exception unused) {
            }
            b6 b6Var = this.P;
            if (b6Var != null) {
                b6Var.addView((fu) ((sn2) this.H).b, 0, sye.e(-1, p0(), 51));
                N0(false);
                y0();
                D0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((fu) ((sn2) this.H).b, 0, sye.e(-1, -1, 51));
            }
        }
    }

    public final int p0() {
        return pl.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean q0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(u87.B0(this.J0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            k0(arrayList);
        } else {
            arrayList = null;
        }
        if (vh3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (oe2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = u87.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new ww2(this, B0, (byte) 1));
        if (arrayList != null) {
            return true;
        }
        return false;
    }

    public final UndoView r0() {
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

    public final boolean s0() {
        if ((getResourceProvider() == null && wtb.I.o()) || pl.B(getThemedColor(wtb.d6)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void t0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.T.H(i);
        if (H != null && H.icon != null && this.F != null) {
            this.K0 = true;
            this.simpleActionBar.w(true);
            boolean equals = "pin".equals(H.icon);
            i45 i45Var = this.F;
            if (equals) {
                e = i45Var.e();
                f = 4.0f;
            } else {
                e = i45Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            i45 i45Var2 = this.F;
            IMapsProvider j = org.telegram.messenger.a.j();
            TLRPC.GeoPoint geoPoint = H.geo;
            i45Var2.b(((qaf) j).newCameraUpdateLatLngZoom(new wn5(geoPoint.lat, geoPoint._long), f2));
            Location location = this.A0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.A0.setLongitude(H.geo._long);
            }
            this.Q.L(this.A0);
        }
    }

    public final void u0() {
        fg6 fg6Var;
        getLocationController().j(this.m0);
        if (!this.isPaused && (fg6Var = this.Q0) != null) {
            pl.f3(fg6Var, 5000L);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        this.glassEngine.g();
    }

    public final void w0(int i, TLRPC.User user, boolean z) {
        int i2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (z) {
            jh6 h = getLocationController().h(this.m0);
            if (h != null) {
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                tL_messages_editMessage.peer = getMessagesController().j1(h.a);
                tL_messages_editMessage.id = h.b;
                tL_messages_editMessage.flags |= 16384;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                tL_messages_editMessage.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                Location location = kh6.f(this.currentAccount).s;
                tL_messages_editMessage.media.geo_point.lat = pl.c0(location.getLatitude());
                tL_messages_editMessage.media.geo_point._long = pl.c0(location.getLongitude());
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
                inputMedia.heading = kh6.e(location);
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
                u87 u87Var = h.h;
                if (u87Var != null && (message = u87Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().t1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(tL_messages_editMessage, null);
                es7.e().k(es7.G4, new Object[0]);
                return;
            }
            return;
        }
        I0(i, 0, user);
    }

    public final void x0() {
        this.glassEngine.g();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void y0() {
        SharedPreferences e1;
        int i;
        ImageView imageView = this.c;
        if (imageView != null && imageView.getVisibility() == 0 && !this.E && (i = (e1 = ah7.e1()).getInt("proximityhint", 0)) < 3) {
            e1.edit().putInt("proximityhint", i + 1).commit();
            if (vh3.D(this.m0)) {
                this.s.u(qf6.a0("ProximityTooltioUser", null, 2131746326, mhc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
            } else {
                this.s.u(qf6.M0(2131746327, null));
            }
            this.s.w();
        }
    }
}
