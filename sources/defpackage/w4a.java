package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Range;
import android.util.Size;
import android.view.Display;
import android.view.Surface;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
public final class w4a {
    public static volatile Boolean E1;
    public CameraCaptureSession A;
    public int A0;
    public final r4a A1;
    public CaptureRequest.Builder B;
    public HandlerThread B0;
    public final s4a B1;
    public CaptureRequest.Builder C;
    public long C0;
    public boolean C1;
    public q5a D;
    public long D0;
    public volatile r6a E;
    public long E0;
    public r6a F;
    public int F0;
    public r6a G;
    public long G0;
    public s6a H;
    public long H0;
    public t6a I;
    public long I0;
    public Range J;
    public long J0;
    public jr K;
    public long K0;
    public long L;
    public long L0;
    public volatile float M;
    public long M0;
    public long N0;
    public boolean O;
    public long O0;
    public boolean P;
    public long P0;
    public boolean Q;
    public double Q0;
    public int R;
    public long R0;
    public int S;
    public long S0;
    public int T;
    public long T0;
    public int U;
    public long U0;
    public volatile boolean V;
    public long V0;
    public boolean W;
    public long W0;
    public boolean X;
    public long X0;
    public volatile boolean Y;
    public long Y0;
    public volatile boolean Z;
    public long Z0;
    public final Context a;
    public volatile boolean a0;
    public long a1;
    public final CameraManager b;
    public boolean b0;
    public long b1;
    public final g36 c;
    public boolean c0;
    public long c1;
    public final w6a d;
    public boolean d0;
    public long d1;
    public final short e;
    public volatile boolean e0;
    public long e1;
    public final int f;
    public boolean f0;
    public double f1;
    public final s6a g;
    public boolean g0;
    public long g1;
    public final t6a h;
    public boolean h0;
    public long h1;
    public final boolean i;
    public byte i0;
    public long i1;
    public final z4a j;
    public u4a j0;
    public long j1;
    public final qs8 k;
    public u4a k0;
    public long k1;
    public boolean l0;
    public long l1;
    public HandlerThread m;
    public volatile boolean m0;
    public long m1;
    public Handler n;
    public volatile boolean n0;
    public final pn1 n1;
    public String o;
    public volatile boolean o0;
    public final k4a o1;
    public CameraCharacteristics p;
    public boolean p0;
    public final k4a p1;
    public volatile Size q;
    public boolean q0;
    public b5a q1;
    public volatile int r;
    public boolean r0;
    public c50 r1;
    public Surface s;
    public CameraDevice s0;
    public volatile int s1;
    public Surface t;
    public u4a t0;
    public volatile float[] t1;
    public Surface u;
    public r6a u0;
    public volatile boolean u1;
    public m5a v;
    public final k4a v1;
    public y4a w;
    public final l46 w1;
    public y4a x;
    public volatile boolean x0;
    public final q4a x1;
    public CameraDevice y;
    public v4a y0;
    public final q4a y1;
    public CameraCaptureSession z;
    public v4a z0;
    public final r4a z1;
    public final Rect l = new Rect();
    public float N = 1.0f;
    public final ArrayList v0 = new ArrayList();
    public final ArrayList w0 = new ArrayList();
    public int D1 = 1;

    public w4a(Context context, g36 g36Var, w6a w6aVar, int i, s6a s6aVar, t6a t6aVar, boolean z, z4a z4aVar, qs8 qs8Var) {
        pn1 pn1Var = new pn1(this, (byte) 9);
        this.n1 = pn1Var;
        this.o1 = new k4a(this, (byte) 7);
        this.p1 = new k4a(this, (byte) 8);
        this.v1 = new k4a(this, (byte) 9);
        this.w1 = new l46(this, (byte) 2);
        this.x1 = new q4a(this, (byte) 0);
        this.y1 = new q4a(this, (byte) 1);
        this.z1 = new r4a(this, (byte) 0);
        this.A1 = new r4a(this, (byte) 1);
        this.B1 = new s4a(this);
        this.a = context.getApplicationContext();
        this.b = (CameraManager) context.getSystemService("camera");
        this.c = g36Var;
        this.d = w6aVar;
        this.e = w6aVar.a;
        this.f = i;
        this.g = s6aVar;
        this.h = t6aVar;
        this.i = z;
        this.j = z4aVar;
        this.k = qs8Var;
        g36Var.addOnLayoutChangeListener(pn1Var);
    }

    public static Range B(Range[] rangeArr, int i) {
        Range range = null;
        if (rangeArr == null) {
            return null;
        }
        boolean equalsIgnoreCase = "samsung".equalsIgnoreCase(Build.MANUFACTURER);
        int i2 = i / 2;
        Range range2 = null;
        Range range3 = null;
        for (Range range4 : rangeArr) {
            if (range4.contains((Range) Integer.valueOf(i))) {
                if (((Integer) range4.getUpper()).intValue() == i && ((Integer) range4.getLower()).intValue() >= i2 && ((Integer) range4.getLower()).intValue() < i && (range3 == null || ((Integer) range4.getLower()).intValue() < ((Integer) range3.getLower()).intValue())) {
                    range3 = range4;
                }
                if (i <= 30 && ((Integer) range4.getUpper()).intValue() == i && ((Integer) range4.getLower()).intValue() < i2 && (range2 == null || ((Integer) range4.getLower()).intValue() > ((Integer) range2.getLower()).intValue())) {
                    range2 = range4;
                }
                if (range == null || ((Integer) range4.getLower()).intValue() > ((Integer) range.getLower()).intValue() || (((Integer) range4.getLower()).equals(range.getLower()) && ((Integer) range4.getUpper()).intValue() < ((Integer) range.getUpper()).intValue())) {
                    range = range4;
                }
            }
        }
        if (equalsIgnoreCase && range != null) {
            return range;
        }
        if (range3 != null) {
            return range3;
        }
        if (range2 != null) {
            return range2;
        }
        return range;
    }

    public static boolean D(CameraCharacteristics cameraCharacteristics) {
        return Boolean.TRUE.equals(cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE));
    }

    public static boolean E(CameraCharacteristics cameraCharacteristics) {
        Integer num;
        if (cameraCharacteristics == null || (num = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE)) == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean G(Context context) {
        Boolean bool = E1;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = true;
        if (Build.VERSION.SDK_INT >= 30 && !H()) {
            z = false;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent")) {
                try {
                    z = ((CameraManager) context.getSystemService("camera")).getConcurrentCameraIds().isEmpty();
                } catch (Exception unused) {
                }
            }
        }
        E1 = Boolean.valueOf(z);
        return z;
    }

    public static boolean H() {
        String lowerCase;
        String str;
        if (!"samsung".equalsIgnoreCase(Build.MANUFACTURER)) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            str = Build.SOC_MANUFACTURER;
            return "Samsung".equalsIgnoreCase(str);
        }
        String str2 = Build.HARDWARE;
        if (str2 == null) {
            lowerCase = "";
        } else {
            lowerCase = str2.toLowerCase(Locale.US);
        }
        if (!lowerCase.contains("exynos") && !lowerCase.startsWith("s5e") && !lowerCase.startsWith("universal")) {
            return false;
        }
        return true;
    }

    public static float W(CameraCharacteristics cameraCharacteristics) {
        Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if (rect != null && rect.width() > 0 && rect.height() > 0) {
            return Math.max(rect.width(), rect.height()) / Math.min(rect.width(), rect.height());
        }
        return 1.3333334f;
    }

    public static float Y(double d, long j, long j2) {
        if (j2 == 0) {
            return 0.0f;
        }
        double d2 = j2;
        double d3 = j / d2;
        return (float) (Math.sqrt(Math.max(0.0d, (d / d2) - (d3 * d3))) / 1000000.0d);
    }

    public static long c(Size size) {
        return size.getWidth() * size.getHeight();
    }

    public static float d(long j, long j2) {
        if (j2 == 0) {
            return 0.0f;
        }
        return (((float) j) / ((float) j2)) / 1000000.0f;
    }

    public static String e(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return "UNKNOWN";
                        }
                        return "CAMERA_SERVICE";
                    }
                    return "CAMERA_DEVICE";
                }
                return "CAMERA_DISABLED";
            }
            return "MAX_CAMERAS_IN_USE";
        }
        return "CAMERA_IN_USE";
    }

    public static jr h(Size[] sizeArr, float f, w6a w6aVar, s6a s6aVar) {
        short s;
        jr i;
        s6a s6aVar2;
        jr i2;
        s6a s6aVar3 = s6a.c;
        if (s6aVar == s6aVar3) {
            s = w6aVar.a;
        } else {
            s = 720;
            w6a w6aVar2 = w6a.P480;
            s6a s6aVar4 = s6a.a;
            if (w6aVar == w6aVar2) {
                if (s6aVar == s6aVar4) {
                    s = 960;
                }
            } else if (s6aVar != s6aVar4) {
                s = 540;
            }
        }
        jr i3 = i(sizeArr, f, s, s6aVar);
        if (i3 != null) {
            return i3;
        }
        if (w6aVar == w6a.P360 && s6aVar == (s6aVar2 = s6a.b) && (i2 = i(sizeArr, f, 480, s6aVar2)) != null) {
            return i2;
        }
        short s2 = w6aVar.a;
        if (s6aVar != s6aVar3 && (i = i(sizeArr, f, s2, s6aVar3)) != null) {
            return i;
        }
        short s3 = w6aVar.a;
        Size size = null;
        for (Size size2 : sizeArr) {
            if (Math.min(size2.getWidth(), size2.getHeight()) <= 1088 && Math.max(size2.getWidth(), size2.getHeight()) <= 1920 && Math.min(size2.getWidth(), size2.getHeight()) >= s3 && (size == null || c(size2) < c(size))) {
                size = size2;
            }
        }
        if (size == null) {
            for (Size size3 : sizeArr) {
                if (Math.min(size3.getWidth(), size3.getHeight()) <= 1088 && Math.max(size3.getWidth(), size3.getHeight()) <= 1920 && (size == null || Math.min(size3.getWidth(), size3.getHeight()) > Math.min(size.getWidth(), size.getHeight()) || (Math.min(size3.getWidth(), size3.getHeight()) == Math.min(size.getWidth(), size.getHeight()) && c(size3) < c(size)))) {
                    size = size3;
                }
            }
            if (size == null) {
                dld.b("Camera has no output at or below the bandwidth cap");
                return null;
            }
        }
        return new jr(size, s6aVar3, Math.min(Math.min(size.getWidth(), size.getHeight()), 1088), (byte) 14);
    }

    public static jr i(Size[] sizeArr, float f, int i, s6a s6aVar) {
        int i2;
        jr jrVar = null;
        float f2 = 0.0f;
        for (Size size : sizeArr) {
            int g = de9.g(i, 15, 100, i);
            int min = Math.min(1920, i << 1);
            int min2 = Math.min(size.getWidth(), size.getHeight());
            int max = Math.max(size.getWidth(), size.getHeight());
            if (min2 >= i && min2 <= g && max <= min) {
                float min3 = (Math.min(1.0f, f / (Math.max(size.getWidth(), size.getHeight()) / Math.min(size.getWidth(), size.getHeight()))) * i) / Math.min(size.getWidth(), size.getHeight());
                if (jrVar == null || min3 > f2 || (i2 == 0 && c(size) < c((Size) jrVar.c))) {
                    jrVar = new jr(size, s6aVar, i, (byte) 14);
                    f2 = min3;
                }
            }
        }
        return jrVar;
    }

    public static boolean p(int[] iArr, int i) {
        if (iArr != null) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long y(long j) {
        if (j == 0) {
            return -1L;
        }
        return (SystemClock.elapsedRealtimeNanos() - j) / 1000000;
    }

    public final void A(String str, Exception exc) {
        Range[] rangeArr;
        String str2;
        boolean z;
        y4a y4aVar = this.w;
        if (y4aVar != null) {
            synchronized (y4aVar) {
                z = y4aVar.F;
            }
            if (z) {
                R(new IllegalStateException("Unable to apply 30 fps fallback after recording started: ".concat(str), exc));
                return;
            }
        }
        if (this.d0) {
            if (exc == null) {
                exc = new IllegalStateException("30 fps fallback session failed");
            }
            R(exc);
            return;
        }
        this.d0 = true;
        this.h0 = true;
        k();
        jr jrVar = this.K;
        if (jrVar == null) {
            R(new IllegalStateException("Regular camera fallback is unavailable", exc));
            return;
        }
        this.I = t6a.FPS_30;
        CameraCharacteristics cameraCharacteristics = this.p;
        if (cameraCharacteristics == null) {
            rangeArr = null;
        } else {
            rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        }
        this.J = B(rangeArr, 30);
        this.q = (Size) jrVar.c;
        this.r = jrVar.b;
        this.H = (s6a) jrVar.d;
        this.j0 = null;
        this.k0 = null;
        w("frame-rate fallback changed stream configuration", exc, 1);
        m5a m5aVar = this.v;
        if (m5aVar != null) {
            m5aVar.F();
            this.v = null;
        }
        y4a y4aVar2 = this.w;
        if (y4aVar2 != null) {
            y4aVar2.w();
            this.w = null;
        }
        this.t = null;
        try {
            t();
            S();
            z4a z4aVar = this.j;
            StringBuilder l = w50.l("60 fps fallback: reason=", str);
            if (exc == null) {
                str2 = "";
            } else {
                str2 = ", error=" + exc;
            }
            l.append(str2);
            l.append(", recording=");
            l.append(this.q);
            l.append(", crop=");
            l.append(this.r);
            l.append(", fpsRange=");
            l.append(this.J);
            z4aVar.b(l.toString());
            Handler handler = this.n;
            if (this.V && handler != null) {
                handler.post(new k4a(this, (byte) 2));
            }
        } catch (Exception e) {
            R(e);
        }
    }

    public final void C(CameraDevice cameraDevice, String str, IllegalStateException illegalStateException) {
        String str2;
        boolean z;
        int i = 1;
        if (cameraDevice == this.y) {
            k();
            this.y = null;
            l(cameraDevice, 1);
            if (illegalStateException == null) {
                illegalStateException = new IllegalStateException("Active camera ".concat(str));
            }
            Q(illegalStateException);
            return;
        }
        if (cameraDevice == this.s0) {
            this.s0 = null;
        }
        if (!this.n0) {
            l(cameraDevice, 1);
            return;
        }
        z4a z4aVar = this.j;
        StringBuilder l = w50.l("camera dual-active fallback: reason=standby device ", str);
        if (illegalStateException == null) {
            str2 = "";
        } else {
            str2 = ", error=" + illegalStateException;
        }
        l.append(str2);
        z4aVar.b(l.toString());
        boolean z2 = false;
        this.n0 = false;
        this.l0 = false;
        this.m0 = true;
        this.t0 = null;
        n();
        if (this.V && this.y != null && this.z == null && !this.W) {
            z = true;
        } else {
            z = false;
        }
        if (this.W && this.u0 != null) {
            z2 = true;
        }
        if (z) {
            i = 3;
        } else if (z2) {
            i = 4;
        }
        l(cameraDevice, i);
    }

    public final boolean F(String str, String str2) {
        if (Build.VERSION.SDK_INT < 30) {
            return false;
        }
        for (Set<String> set : this.b.getConcurrentCameraIds()) {
            if (set.contains(str) && set.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean I() {
        CameraCharacteristics cameraCharacteristics;
        if (this.F == r6a.b && (cameraCharacteristics = this.p) != null && D(cameraCharacteristics)) {
            return true;
        }
        return false;
    }

    public final void J(CameraDevice cameraDevice) {
        String str;
        this.v0.remove(cameraDevice);
        this.w0.remove(cameraDevice);
        if (cameraDevice == this.y) {
            this.y = null;
        }
        if (cameraDevice == this.s0) {
            this.s0 = null;
        }
        z4a z4aVar = this.j;
        StringBuilder sb = new StringBuilder("camera device closed: id=");
        sb.append(cameraDevice.getId());
        sb.append(", owned=");
        sb.append(this.v0.size());
        sb.append(", closing=");
        sb.append(this.w0.size());
        sb.append(", afterClose=");
        int i = this.D1;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            str = "null";
                        } else {
                            str = "APPLY_REQUEST";
                        }
                    } else {
                        str = "CONTINUE_SWITCH";
                    }
                } else {
                    str = "RETRY_SESSION";
                }
            } else {
                str = "REOPEN";
            }
        } else {
            str = "NONE";
        }
        sb.append(str);
        sb.append(", closeElapsedMs=");
        sb.append(y(this.D0));
        z4aVar.b(sb.toString());
        if (this.w0.isEmpty()) {
            int i2 = this.D1;
            this.D1 = 1;
            if (this.V && !this.Z && i2 != 1) {
                int F = g19.F(i2);
                if (F != 1) {
                    if (F != 2) {
                        if (F != 3) {
                            if (F == 4) {
                                a();
                                return;
                            }
                            return;
                        }
                        this.j.b("continuing pending switch after DUAL_ACTIVE fallback");
                        q();
                        return;
                    } else if (this.y != null && this.z == null) {
                        this.j.b("retrying capture session after standby camera closed");
                        r();
                        return;
                    } else {
                        return;
                    }
                }
                this.W = false;
                K();
            }
        }
    }

    public final void K() {
        if (this.V && this.y0 == null && this.y == null) {
            if (te.b(this.a, "android.permission.CAMERA") != 0) {
                R(new SecurityException("Camera permission is not granted"));
            } else if (te.b(this.a, "android.permission.RECORD_AUDIO") != 0) {
                R(new SecurityException("Audio recording permission is not granted"));
            } else {
                try {
                    this.E0 = SystemClock.elapsedRealtimeNanos();
                    V(this.E);
                    long y = y(this.E0);
                    if (this.y == null && this.w == null) {
                        N();
                    }
                    SurfaceTexture surfaceTexture = this.c.getSurfaceTexture();
                    if (surfaceTexture != null) {
                        g36 g36Var = this.c;
                        int max = Math.max(1, Math.min(1080, Math.min(g36Var.getWidth(), g36Var.getHeight())));
                        surfaceTexture.setDefaultBufferSize(max, max);
                        if (this.s == null) {
                            this.s = new Surface(surfaceTexture);
                        }
                        if (this.w == null) {
                            u();
                        } else {
                            m5a m5aVar = this.v;
                            if (m5aVar != null) {
                                m5aVar.M(this.q, this.r, E(this.p));
                                Surface surface = null;
                                if (!this.n0 && this.r0) {
                                    this.r0 = false;
                                    m5a m5aVar2 = this.v;
                                    Handler handler = m5aVar2.E;
                                    if (m5aVar2.W0 && handler != null) {
                                        handler.post(new y47((Object) m5aVar2, false, (Object) null, (byte) 21));
                                    }
                                }
                                Surface surface2 = this.v.G;
                                if (surface2 != null) {
                                    this.t = surface2;
                                    if (this.n0) {
                                        m5a m5aVar3 = this.v;
                                        if (!m5aVar3.p || (surface = m5aVar3.I) == null) {
                                            throw new IllegalStateException("Secondary GL camera surface is unavailable");
                                        }
                                    }
                                    this.u = surface;
                                } else {
                                    throw new IllegalStateException("GL processor is not started");
                                }
                            }
                        }
                        M();
                        this.H0 = SystemClock.elapsedRealtimeNanos();
                        z4a z4aVar = this.j;
                        z4aVar.b("camera open requested: id=" + this.o + ", recording=" + this.q + ", crop=" + this.r + ", selectionElapsedMs=" + y + ", dualActive=" + this.n0);
                        L(this.o, false);
                    }
                } catch (Exception e) {
                    R(e);
                }
            }
        }
    }

    public final void L(String str, boolean z) {
        q4a q4aVar;
        if (z) {
            q4aVar = this.y1;
        } else {
            q4aVar = this.x1;
        }
        v4a v4aVar = new v4a(this, q4aVar, z);
        if (z) {
            this.z0 = v4aVar;
        } else {
            this.y0 = v4aVar;
        }
        try {
            this.b.openCamera(str, v4aVar, this.n);
        } catch (CameraAccessException | RuntimeException e) {
            v4aVar.c();
            if (z) {
                if (this.z0 == v4aVar) {
                    this.z0 = null;
                }
            } else if (this.y0 == v4aVar) {
                this.y0 = null;
            }
            throw e;
        }
    }

    public final void M() {
        r6a r6aVar;
        u4a u4aVar;
        if (this.n0 && !this.m0 && this.z0 == null && this.s0 == null) {
            r6a r6aVar2 = this.G;
            r6a r6aVar3 = r6a.a;
            if (r6aVar2 == r6aVar3) {
                r6aVar = r6a.b;
            } else {
                r6aVar = r6aVar3;
            }
            if (r6aVar == r6aVar3) {
                u4aVar = this.j0;
            } else {
                u4aVar = this.k0;
            }
            if (u4aVar != null) {
                try {
                    this.t0 = u4aVar;
                    this.C0 = SystemClock.elapsedRealtimeNanos();
                    z4a z4aVar = this.j;
                    z4aVar.b("warm camera open requested: id=" + u4aVar.a + ", facing=" + u4aVar.b);
                    L(u4aVar.a, true);
                } catch (Exception e) {
                    w("standby open request failed", e, 1);
                }
            }
        }
    }

    public final void N() {
        String str;
        t6a t6aVar;
        if (this.m0) {
            return;
        }
        if (this.l0) {
            this.n0 = true;
        } else if (Build.VERSION.SDK_INT < 30) {
            this.m0 = true;
            this.j.b("camera dual-active capability: supported=false, reason=API<30");
        } else if (H()) {
            this.m0 = true;
            this.j.b("camera dual-active capability: supported=false, reason=Samsung Exynos");
        } else {
            u4a g = g();
            r6a r6aVar = g.b;
            r6a r6aVar2 = r6a.a;
            if (r6aVar == r6aVar2) {
                r6aVar2 = r6a.b;
            }
            try {
                try {
                    V(r6aVar2);
                    u4a g2 = g();
                    boolean F = F(g.a, g2.a);
                    this.l0 = F;
                    if (!F && this.a.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent")) {
                        z4a z4aVar = this.j;
                        z4aVar.b("camera dual-active pair not advertised, trying: concurrentSets=" + this.b.getConcurrentCameraIds());
                        this.l0 = true;
                    }
                    if (this.l0 && ((t6aVar = g.g) != g2.g || t6aVar == t6a.FPS_60)) {
                        this.l0 = false;
                        z4a z4aVar2 = this.j;
                        z4aVar2.b("camera dual-active capability rejected: incompatible frame rate, first=" + g.d + "/" + g.e + ", second=" + g2.d + "/" + g2.e + ", firstFps=" + ((int) g.g.a) + ", secondFps=" + ((int) g2.g.a));
                    }
                    if (!this.l0) {
                        this.m0 = true;
                    }
                    this.n0 = this.l0;
                    z4a z4aVar3 = this.j;
                    StringBuilder sb = new StringBuilder("camera dual-active capability: supported=");
                    sb.append(this.l0);
                    sb.append(", pair=");
                    sb.append(g.a);
                    sb.append("+");
                    sb.append(g2.a);
                    if (this.l0) {
                        str = "";
                    } else {
                        str = ", reason=pair not advertised";
                    }
                    sb.append(str);
                    z4aVar3.b(sb.toString());
                } catch (Exception e) {
                    this.m0 = true;
                    z4a z4aVar4 = this.j;
                    z4aVar4.b("camera dual-active capability unavailable: " + e);
                }
            } finally {
                b(g);
            }
        }
    }

    public final void O() {
        this.x0 = true;
        this.V = false;
        this.c.setSurfaceTextureListener(null);
        this.c.removeOnLayoutChangeListener(this.n1);
        Handler handler = this.n;
        HandlerThread handlerThread = this.m;
        this.n = null;
        this.m = null;
        if (handler != null && handlerThread != null) {
            handler.post(new wy9(this, handlerThread, (byte) 10));
        }
    }

    public final ArrayList P() {
        f();
        Handler handler = this.n;
        if (handler != null) {
            handler.removeCallbacks(this.p1);
        }
        this.W = false;
        this.D1 = 1;
        this.y0 = null;
        this.z0 = null;
        this.a0 = false;
        this.X = false;
        this.Y = false;
        this.B = null;
        this.Q = false;
        this.u0 = null;
        k();
        n();
        this.y = null;
        this.s0 = null;
        this.t0 = null;
        ArrayList arrayList = new ArrayList(this.v0);
        m5a m5aVar = this.v;
        if (m5aVar != null) {
            m5aVar.F();
            this.v = null;
        }
        Surface surface = this.s;
        if (surface != null) {
            surface.release();
            this.s = null;
        }
        this.t = null;
        this.u = null;
        this.n0 = false;
        this.p0 = false;
        this.q0 = false;
        this.r0 = false;
        return arrayList;
    }

    public final void Q(IllegalStateException illegalStateException) {
        boolean z;
        y4a y4aVar = this.w;
        if (y4aVar != null) {
            synchronized (y4aVar) {
                z = y4aVar.F;
            }
            if (z) {
                this.j.a("camera lost while recording", illegalStateException);
                qs8 qs8Var = this.k;
                ((y6a) qs8Var.b).i.post(new n6a(qs8Var, illegalStateException, (byte) 1));
                return;
            }
        }
        R(illegalStateException);
    }

    public final void R(Exception exc) {
        this.j.a("camera error", exc);
        qs8 qs8Var = this.k;
        ((y6a) qs8Var.b).i.post(new n6a(qs8Var, exc, (byte) 0));
    }

    public final void S() {
        this.Z0 = 0L;
        this.a1 = 0L;
        this.b1 = 0L;
        this.c1 = 0L;
        this.d1 = 0L;
        this.e1 = 0L;
        this.f1 = 0.0d;
        this.g1 = 0L;
        this.h1 = 0L;
        this.i1 = 0L;
        this.j1 = 0L;
        this.k1 = 0L;
        this.l1 = 0L;
        this.m1 = 0L;
    }

    public final void T() {
        this.C1 = false;
        this.K0 = 0L;
        this.L0 = 0L;
        this.M0 = 0L;
        this.N0 = 0L;
        this.O0 = 0L;
        this.P0 = 0L;
        this.Q0 = 0.0d;
        this.R0 = 0L;
        this.S0 = 0L;
        this.T0 = 0L;
        this.U0 = 0L;
        this.V0 = 0L;
        this.W0 = 0L;
        this.X0 = 0L;
        this.Y0 = 0L;
    }

    public final sh8 U(String str, CameraCharacteristics cameraCharacteristics, StreamConfigurationMap streamConfigurationMap, Size[] sizeArr, jr jrVar) {
        String str2;
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        z4a z4aVar = this.j;
        t6a t6aVar = this.h;
        t6a t6aVar2 = t6a.FPS_30;
        if (t6aVar != t6aVar2 && !this.h0) {
            byte b = t6aVar.a;
            Range B = B(rangeArr, b);
            if (B != null) {
                ArrayList arrayList = new ArrayList(sizeArr.length);
                int length = sizeArr.length;
                int i = 0;
                while (i < length) {
                    Size size = sizeArr[i];
                    int i2 = i;
                    long outputMinFrameDuration = streamConfigurationMap.getOutputMinFrameDuration(SurfaceTexture.class, size);
                    if (outputMinFrameDuration <= 0 || outputMinFrameDuration <= 1000000000 / b) {
                        arrayList.add(size);
                    }
                    i = i2 + 1;
                }
                Size[] sizeArr2 = (Size[]) arrayList.toArray(new Size[0]);
                try {
                    jr h = h(sizeArr2, W(cameraCharacteristics), this.d, this.g);
                    z4aVar.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", mode=REGULAR, range=" + B + ", compatibleSizes=" + Arrays.toString(sizeArr2));
                    return new sh8(t6a.FPS_60, B, h, false, (byte) 7);
                } catch (RuntimeException unused) {
                    z4aVar.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: no compatible output pair, compatibleSizes=" + Arrays.toString(sizeArr2));
                }
            } else {
                z4aVar.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: advertisedRanges=" + Arrays.toString(rangeArr));
            }
            Range B2 = B(rangeArr, 30);
            z4aVar.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", fallback=30, range=" + B2);
            return new sh8(t6aVar2, B2, jrVar, false, (byte) 7);
        }
        Range B3 = B(rangeArr, 30);
        StringBuilder p = g19.p("fps selection: id=", str, ", requested=");
        p.append((int) t6aVar.a);
        p.append(", mode=REGULAR, range=");
        p.append(B3);
        if (this.h0) {
            str2 = ", reason=session-wide fallback";
        } else {
            str2 = "";
        }
        p.append(str2);
        z4aVar.b(p.toString());
        return new sh8(t6aVar2, B3, jrVar, false, (byte) 7);
    }

    public final void V(defpackage.r6a r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w4a.V(r6a):void");
    }

    public final boolean X(float f) {
        this.M = Math.max(0.0f, Math.min(1.0f, f));
        Handler handler = this.n;
        if (this.V && handler != null) {
            handler.removeCallbacks(this.v1);
            handler.post(this.v1);
            return true;
        }
        return false;
    }

    public final void Z() {
        y4a y4aVar;
        boolean z;
        if (this.V && this.z != null && (y4aVar = this.w) != null) {
            synchronized (y4aVar) {
                z = y4aVar.F;
            }
            if (!z) {
                try {
                    y4a y4aVar2 = this.w;
                    this.x = y4aVar2;
                    Handler handler = this.n;
                    if (handler != null) {
                        handler.removeCallbacks(this.o1);
                        handler.postDelayed(this.o1, 3000L);
                    }
                    y4aVar2.v(new p4a(this, y4aVar2, (byte) 0), new p4a(this, y4aVar2, (byte) 1));
                    z4a z4aVar = this.j;
                    z4aVar.b("first camera frame received; audio startup requested: segmentElapsedMs=" + y(this.G0));
                } catch (RuntimeException e) {
                    f();
                    R(e);
                }
            }
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w4a.a():void");
    }

    public final void a0(q5a q5aVar, long j, r6a r6aVar) {
        if (this.x0) {
            this.j.b("camera segment start ignored: controller released");
            return;
        }
        if (this.m == null) {
            HandlerThread handlerThread = new HandlerThread("RoundVideoCamera2");
            this.m = handlerThread;
            handlerThread.start();
            this.n = new Handler(this.m.getLooper());
        }
        this.D = q5aVar;
        this.L = j;
        this.E = r6aVar;
        this.V = true;
        this.Z = false;
        this.d0 = false;
        this.e0 = false;
        this.f0 = false;
        this.x = null;
        this.a0 = true;
        this.G0 = SystemClock.elapsedRealtimeNanos();
        T();
        S();
        z4a z4aVar = this.j;
        z4aVar.b("camera segment start: facing=" + r6aVar + ", timelineOffsetUs=" + j + ", textureAvailable=" + this.c.isAvailable());
        this.c.setSurfaceTextureListener(this.w1);
        Handler handler = this.n;
        if (this.V && handler != null && this.c.isAvailable()) {
            handler.post(new k4a(this, (byte) 1));
        }
    }

    public final void b(u4a u4aVar) {
        this.o = u4aVar.a;
        this.G = u4aVar.b;
        this.p = u4aVar.c;
        this.q = u4aVar.d;
        this.r = u4aVar.e;
        this.H = u4aVar.f;
        this.I = u4aVar.g;
        this.J = u4aVar.h;
        this.K = u4aVar.i;
        this.N = u4aVar.j;
        this.d0 = false;
        S();
    }

    public final boolean b0() {
        Handler handler = this.n;
        if (!this.V || this.Z || handler == null) {
            return false;
        }
        this.Z = true;
        this.a0 = false;
        this.j.b("camera segment stop requested");
        handler.post(new k4a(this, (byte) 0));
        return true;
    }

    public final boolean c0(r6a r6aVar) {
        int i;
        w4a w4aVar;
        StreamConfigurationMap streamConfigurationMap;
        Size[] outputSizes;
        if (r6aVar == r6a.a) {
            i = 0;
        } else {
            i = 1;
        }
        CameraManager cameraManager = this.b;
        String[] cameraIdList = cameraManager.getCameraIdList();
        int length = cameraIdList.length;
        int i2 = 0;
        while (i2 < length) {
            String str = cameraIdList[i2];
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            if (num != null && num.intValue() == i && (streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) != null && (outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class)) != null && outputSizes.length != 0) {
                try {
                    w4aVar = this;
                    try {
                    } catch (RuntimeException unused) {
                        continue;
                    }
                } catch (RuntimeException unused2) {
                }
                if (((t6a) w4aVar.U(str, cameraCharacteristics, streamConfigurationMap, outputSizes, h(outputSizes, W(cameraCharacteristics), this.d, this.g)).b) == t6a.FPS_60) {
                    return true;
                }
                i2++;
                this = w4aVar;
            }
            w4aVar = this;
            i2++;
            this = w4aVar;
        }
        return false;
    }

    public final void d0(r6a r6aVar) {
        if (this.V && !this.W && r6aVar != this.F) {
            this.W = true;
            this.X = true;
            this.O = false;
            this.P = false;
            this.Q = false;
            this.M = 0.0f;
            qs8 qs8Var = this.k;
            ((y6a) qs8Var.b).i.post(new wy9(qs8Var, r6aVar, (byte) 14));
            this.J0 = SystemClock.elapsedRealtimeNanos();
            z4a z4aVar = this.j;
            z4aVar.b("camera device switch started: from=" + this.F + ", to=" + r6aVar);
            if (!e0(r6aVar)) {
                if (this.n0) {
                    this.u0 = r6aVar;
                    this.j.b("camera switch path: waiting for DUAL_ACTIVE standby session");
                    return;
                }
                m5a m5aVar = this.v;
                if (m5aVar != null) {
                    r6a r6aVar2 = this.F;
                    Handler handler = m5aVar.E;
                    if (m5aVar.W0 && handler != null) {
                        handler.post(new l69(m5aVar, r6aVar2, r6aVar, handler, (byte) 11));
                    }
                }
                q();
            }
        }
    }

    public final boolean e0(r6a r6aVar) {
        CameraDevice cameraDevice;
        CameraDevice cameraDevice2;
        CameraCaptureSession cameraCaptureSession;
        CameraCaptureSession cameraCaptureSession2;
        u4a u4aVar;
        u4a u4aVar2;
        w4a w4aVar;
        Exception exc;
        CaptureRequest.Builder v;
        if (!this.n0 || !this.p0 || !this.q0 || (cameraDevice = this.y) == null || (cameraDevice2 = this.s0) == null || (cameraCaptureSession = this.z) == null || (cameraCaptureSession2 = this.A) == null || (u4aVar = this.t0) == null || u4aVar.b != r6aVar || this.v == null) {
            return false;
        }
        this.y = cameraDevice2;
        this.s0 = cameraDevice;
        this.z = cameraCaptureSession2;
        this.A = cameraCaptureSession;
        CaptureRequest.Builder builder = this.B;
        this.B = this.C;
        this.C = builder;
        Surface surface = this.t;
        this.t = this.u;
        this.u = surface;
        if (this.F == r6a.a) {
            u4aVar2 = this.j0;
        } else {
            u4aVar2 = this.k0;
        }
        this.t0 = u4aVar2;
        b(u4aVar);
        this.F = r6aVar;
        try {
            try {
                v = v(this.y, this.t, u4aVar, true, false);
            } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                e = e;
                w4aVar = this;
            }
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e2) {
            e = e2;
            w4aVar = this;
        }
        try {
            this.B = v;
            this.z.setRepeatingRequest(v.build(), this.B1, this.n);
            u4a u4aVar3 = this.t0;
            if (u4aVar3 != null) {
                try {
                    CaptureRequest.Builder v2 = v(this.s0, this.u, u4aVar3, false, false);
                    this.C = v2;
                    this.A.setRepeatingRequest(v2.build(), this.B1, this.n);
                } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e3) {
                    exc = e3;
                    w4aVar = this;
                    w4aVar.z("role switch request failed", exc, false);
                    return true;
                }
            }
            boolean z = !this.r0;
            this.r0 = z;
            long j = this.J0;
            m5a m5aVar = this.v;
            m4a m4aVar = new m4a(this, r6aVar, j, (byte) 0);
            Handler handler = m5aVar.E;
            if (m5aVar.W0 && handler != null) {
                handler.post(new y47(m5aVar, z, m4aVar, (byte) 21));
            }
            this.p0 = true;
            this.q0 = true;
            this.X = false;
            this.W = false;
            this.Y = false;
            S();
            this.j.b("camera switch path: DUAL_ACTIVE, activeId=" + this.y.getId() + ", standbyId=" + this.s0.getId() + ", input=" + (this.r0 ? 1 : 0) + ", elapsedMs=" + y(this.J0));
            this.c.post(new k4a(this, (byte) 4));
            qs8 qs8Var = this.k;
            ((y6a) qs8Var.b).i.post(new y47((Object) qs8Var, (Object) new t4a(this.F, this.H, this.I, this.q, this.N, I()), true, (byte) 22));
            return true;
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e4) {
            e = e4;
            w4aVar = this;
            exc = e;
            w4aVar.z("role switch request failed", exc, false);
            return true;
        }
    }

    public final void f() {
        Handler handler = this.n;
        if (handler != null) {
            handler.removeCallbacks(this.o1);
        }
        this.x = null;
    }

    public final void f0() {
        if (this.a0) {
            this.c.setTransform(new Matrix());
            if (x() != this.F0) {
                k4a k4aVar = new k4a(this, (byte) 3);
                Handler handler = this.n;
                if (handler != null) {
                    handler.post(k4aVar);
                }
            }
        }
    }

    public final u4a g() {
        return new u4a(this.o, this.G, this.p, this.q, this.r, this.H, this.I, this.J, this.K, this.N);
    }

    public final void j(String str, Exception exc) {
        String str2;
        this.m0 = true;
        int i = 0;
        this.l0 = false;
        this.n0 = false;
        this.u0 = null;
        k();
        n();
        this.y = null;
        this.s0 = null;
        this.t0 = null;
        this.y0 = null;
        this.z0 = null;
        z4a z4aVar = this.j;
        StringBuilder p = g19.p("camera recovery: reason=", str, ", target=");
        p.append(this.E);
        p.append(", devices=");
        p.append(this.v0.size());
        p.append(", switchElapsedMs=");
        p.append(y(this.J0));
        if (exc == null) {
            str2 = "";
        } else {
            str2 = ", error=" + exc;
        }
        p.append(str2);
        z4aVar.b(p.toString());
        if (this.v0.isEmpty()) {
            this.W = false;
            if (this.V && !this.Z) {
                K();
                return;
            }
            return;
        }
        this.D0 = SystemClock.elapsedRealtimeNanos();
        ArrayList arrayList = new ArrayList(this.v0);
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l((CameraDevice) obj, 2);
        }
    }

    public final void k() {
        CameraCaptureSession cameraCaptureSession = this.z;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.z = null;
        }
        this.B = null;
    }

    public final void l(CameraDevice cameraDevice, int i) {
        ArrayList arrayList = this.w0;
        if (!arrayList.contains(cameraDevice)) {
            arrayList.add(cameraDevice);
        }
        if (i != 1) {
            this.D1 = i;
        }
        cameraDevice.close();
    }

    public final void m(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            this.D0 = SystemClock.elapsedRealtimeNanos();
            this.j.b("closing camera devices: count=" + arrayList.size());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l((CameraDevice) obj, 1);
            }
        }
    }

    public final void n() {
        CameraCaptureSession cameraCaptureSession = this.A;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.A = null;
        }
        this.C = null;
        this.q0 = false;
    }

    public final void o() {
        r6a r6aVar = this.u0;
        if (r6aVar != null && this.n0 && this.p0 && this.q0) {
            this.u0 = null;
            if (!e0(r6aVar)) {
                this.W = false;
                d0(r6aVar);
            }
        }
    }

    public final void q() {
        String str;
        this.u0 = null;
        if (this.l0) {
            str = ", reason=standby session not ready";
        } else {
            str = ", reason=concurrent pair unavailable";
        }
        this.j.b("camera switch path: sequential".concat(str));
        k();
        CameraDevice cameraDevice = this.y;
        if (cameraDevice != null) {
            this.y = null;
            this.D0 = SystemClock.elapsedRealtimeNanos();
            l(cameraDevice, 2);
        } else if (this.y0 != null) {
        } else {
            this.W = false;
            K();
        }
    }

    public final void r() {
        CameraDevice cameraDevice = this.y;
        if (cameraDevice != null && this.s != null && this.t != null) {
            try {
                this.I0 = SystemClock.elapsedRealtimeNanos();
                z4a z4aVar = this.j;
                z4aVar.b("capture session requested: recording=" + this.q + ", fpsRange=" + this.J);
                cameraDevice.createCaptureSession(Arrays.asList(this.t), this.A1, this.n);
            } catch (CameraAccessException | IllegalArgumentException e) {
                if (this.I == t6a.FPS_60) {
                    A("60 fps session creation rejected", e);
                } else {
                    R(e);
                }
            }
        }
    }

    public final void s() {
        CameraDevice cameraDevice = this.y;
        CameraDevice cameraDevice2 = this.s0;
        if (this.n0 && cameraDevice != null && cameraDevice2 != null && this.t != null && this.u != null && this.z == null && this.A == null) {
            this.p0 = false;
            this.q0 = false;
            try {
                this.I0 = SystemClock.elapsedRealtimeNanos();
                z4a z4aVar = this.j;
                z4aVar.b("dual capture sessions requested: activeId=" + cameraDevice.getId() + ", standbyId=" + cameraDevice2.getId() + ", input=" + this.q + ", fpsRange=" + this.J);
                cameraDevice.createCaptureSession(Arrays.asList(this.t), this.A1, this.n);
                cameraDevice2.createCaptureSession(Arrays.asList(this.u), this.z1, this.n);
            } catch (CameraAccessException | IllegalArgumentException e) {
                z("session request failed", e, false);
            }
        }
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w4a.t():void");
    }

    public final void u() {
        try {
            t();
        } catch (IOException | RuntimeException e) {
            if (this.n0) {
                z4a z4aVar = this.j;
                z4aVar.b("camera dual-active fallback: reason=GL pipeline initialization failed, error=" + e);
                m5a m5aVar = this.v;
                if (m5aVar != null) {
                    m5aVar.F();
                    this.v = null;
                }
                y4a y4aVar = this.w;
                if (y4aVar != null) {
                    y4aVar.w();
                    this.w = null;
                }
                this.t = null;
                this.u = null;
                this.n0 = false;
                this.l0 = false;
                this.m0 = true;
                if (this.L == 0) {
                    this.s1 = 0;
                }
                t();
                return;
            }
            throw e;
        }
    }

    public final android.hardware.camera2.CaptureRequest.Builder v(android.hardware.camera2.CameraDevice r8, android.view.Surface r9, defpackage.u4a r10, boolean r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w4a.v(android.hardware.camera2.CameraDevice, android.view.Surface, u4a, boolean, boolean):android.hardware.camera2.CaptureRequest$Builder");
    }

    public final void w(String str, Exception exc, int i) {
        String str2;
        this.m0 = true;
        this.l0 = false;
        this.n0 = false;
        z4a z4aVar = this.j;
        StringBuilder l = w50.l("camera dual-active disabled: reason=", str);
        if (exc == null) {
            str2 = "";
        } else {
            str2 = ", error=" + exc;
        }
        l.append(str2);
        z4aVar.b(l.toString());
        n();
        CameraDevice cameraDevice = this.s0;
        this.s0 = null;
        this.t0 = null;
        this.z0 = null;
        if (cameraDevice != null && cameraDevice != this.y) {
            l(cameraDevice, i);
        } else if (i == 5) {
            a();
        }
    }

    public final int x() {
        Display display = this.c.getDisplay();
        if (display != null) {
            int rotation = display.getRotation();
            if (rotation != 1) {
                if (rotation != 2) {
                    if (rotation != 3) {
                        return 0;
                    }
                    return 270;
                }
                return 180;
            }
            return 90;
        }
        return 0;
    }

    public final void z(String str, Exception exc, boolean z) {
        String str2;
        if (this.n0) {
            z4a z4aVar = this.j;
            StringBuilder sb = new StringBuilder("camera dual-active fallback: reason=");
            sb.append(str);
            sb.append(", keepActive=");
            sb.append(z);
            if (exc == null) {
                str2 = "";
            } else {
                str2 = ", error=" + exc;
            }
            sb.append(str2);
            z4aVar.b(sb.toString());
            boolean z2 = false;
            this.n0 = false;
            this.l0 = false;
            int i = 1;
            this.m0 = true;
            this.p0 = false;
            this.q0 = false;
            if (z && this.z != null) {
                n();
                CameraDevice cameraDevice = this.s0;
                this.s0 = null;
                this.t0 = null;
                if (this.W && this.u0 != null) {
                    z2 = true;
                }
                if (cameraDevice != null) {
                    if (z2) {
                        i = 4;
                    }
                    l(cameraDevice, i);
                    return;
                } else if (z2) {
                    q();
                    return;
                } else {
                    return;
                }
            }
            j("DUAL_ACTIVE ".concat(str), exc);
        }
    }
}
