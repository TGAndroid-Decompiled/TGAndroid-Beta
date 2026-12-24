package org.telegram.messenger;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class ImageReceiver implements f38, zn {
    public static final PorterDuffColorFilter N1;
    public static final PorterDuffColorFilter O1;
    public static final float[] P1;
    public boolean A0;
    public boolean A1;
    public boolean B1;
    public boolean D0;
    public boolean D1;
    public boolean E0;
    public boolean F0;
    public int F1;
    public Drawable G0;
    public qra G1;
    public int H;
    public String H0;
    public pf2 H1;
    public d06 I;
    public BitmapShader I0;
    public float I1;
    public Object J;
    public boolean J0;
    public int J1;
    public Bitmap K;
    public boolean K0;
    public BitmapShader L;
    public TLRPC.Document L0;
    public yc9 L1;
    public ComposeShader M;
    public boolean M0;
    public boolean M1;
    public Bitmap N;
    public boolean N0;
    public BitmapShader O;
    public float O0;
    public Canvas P;
    public float P0;
    public Paint Q;
    public float Q0;
    public xz5 R;
    public float R0;
    public xz5 S;
    public float S0;
    public String T;
    public String U;
    public int V;
    public boolean V0;
    public Drawable W;
    public boolean W0;
    public BitmapShader X;
    public boolean X0;
    public int Y;
    public boolean Y0;
    public int Z;
    public List a;
    public xz5 a0;
    public boolean b;
    public String b0;
    public ArrayList c;
    public String c0;
    public Integer c1;
    public int d0;
    public View e;
    public Drawable e0;
    public int f;
    public BitmapShader f0;
    public BitmapShader g0;
    public Object h;
    public int h0;
    public int i0;
    public int i1;
    public xz5 j0;
    public boolean j1;
    public String k0;
    public b06 k1;
    public String l0;
    public float l1;
    public int m0;
    public boolean n;
    public Drawable n0;
    public BitmapShader o0;
    public boolean o1;
    public boolean p1;
    public Drawable q0;
    public boolean r;
    public String r0;
    public ColorFilter r1;
    public long s;
    public boolean s0;
    public boolean s1;
    public int t0;
    public long t1;
    public long u0;
    public long u1;
    public int v0;
    public float w1;
    public int x;
    public int x1;
    public boolean y;
    public String y1;
    public boolean z0;
    public byte w = 1;
    public boolean p0 = true;
    public boolean w0 = true;
    public boolean x0 = true;
    public boolean y0 = true;
    public byte B0 = 1;
    public int C0 = -1;
    public final RectF T0 = new RectF();
    public boolean U0 = true;
    public boolean Z0 = true;
    public final int[] a1 = new int[4];
    public boolean b1 = true;
    public final RectF e1 = new RectF();
    public final Matrix f1 = new Matrix();
    private final Path g1 = new Path();
    public float h1 = 1.0f;
    public float m1 = 1.0f;
    public byte n1 = 1;
    public float q1 = 0.05f;
    public short v1 = 150;
    public final ArrayList z1 = new ArrayList();
    public boolean C1 = false;
    public boolean E1 = true;
    public final g75 K1 = new g75(this, (byte) 15);
    public final Paint d1 = new Paint(3);
    public int d = hwc.w0;

    static {
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        N1 = new PorterDuffColorFilter(-2236963, mode);
        O1 = new PorterDuffColorFilter(-4473925, mode);
        P1 = new float[8];
    }

    public ImageReceiver(View view) {
        this.e = view;
    }

    public final boolean A() {
        if (this.W == null && this.e0 == null && this.q0 == null && this.n0 == null) {
            return false;
        }
        return true;
    }

    public final boolean B() {
        if (this.W == null && this.n0 == null) {
            return false;
        }
        return true;
    }

    public final boolean C() {
        if (this.W == null && this.n0 == null && this.e0 == null && this.q0 == null && this.U == null && this.l0 == null) {
            return false;
        }
        return true;
    }

    public final boolean D() {
        if (this.W == null && this.n0 == null && !(this.q0 instanceof dzc)) {
            return false;
        }
        return true;
    }

    public final boolean E() {
        ho l = l();
        if (l != null && l.f0) {
            return true;
        }
        return false;
    }

    public final boolean F() {
        if (this.E0 && this.G0 != null && !this.F0) {
            return true;
        }
        return false;
    }

    public final boolean G(float f, float f2) {
        float f3 = this.O0;
        if (f >= f3 && f <= f3 + this.Q0) {
            float f4 = this.P0;
            if (f2 >= f4 && f2 <= f4 + this.R0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean H() {
        if (!this.A1) {
            this.A1 = true;
            this.H = j38.e().p & (~this.x);
            boolean z = this.y;
            int i = j38.l1;
            if (!z) {
                qra qraVar = this.G1;
                if (qraVar != null) {
                    qraVar.a();
                    this.G1 = null;
                }
                qra qraVar2 = (qra) new kx0(j38.e(), this).b;
                qraVar2.b(j38.v4);
                qraVar2.b(i);
                qraVar2.b(j38.m1);
                this.G1 = qraVar2;
            }
            if (N()) {
                return true;
            }
            vj9 x = x();
            if (x != null) {
                x.K0.add(this);
                x.I = this.w0;
                if (this.y0 && (!x.v() || this.H == 0)) {
                    x.start();
                }
            }
            ho l = l();
            if (l != null) {
                l.e(this);
                if (this.x0 && this.H == 0) {
                    l.j();
                    invalidate();
                }
            }
            rn k = k();
            if (k != null) {
                k.a(this);
            }
            if (j38.e().g()) {
                didReceivedNotification(i, this.d, 512);
            }
            Drawable drawable = this.q0;
            if (drawable instanceof q00) {
                ((q00) drawable).c(this);
            }
            if (this.c != null) {
                for (int i2 = 0; i2 < this.c.size(); i2++) {
                    ((a06) this.c.get(i2)).a(this);
                }
            }
        }
        return false;
    }

    public final void I(Drawable drawable) {
        if (drawable == this.n0 && this.l0 != null) {
            wz5.z().N(this.l0);
            this.l0 = null;
        } else if (drawable == this.W && this.U != null) {
            wz5.z().N(this.U);
            this.U = null;
        } else if (drawable == this.e0 && this.c0 != null) {
            wz5.z().N(this.c0);
            this.c0 = null;
        }
        X(this.j0, this.k0, this.S, this.T, this.a0, this.b0, this.e0, this.u0, this.r0, this.h, this.v0);
    }

    public final void J() {
        qra qraVar;
        if (this.A1) {
            this.A1 = false;
            xz5 xz5Var = this.S;
            if (xz5Var != null || this.j0 != null || this.a0 != null || this.q0 != null) {
                d06 d06Var = this.I;
                d06 d06Var2 = d06Var;
                if (d06Var == null) {
                    ?? obj = new Object();
                    this.I = obj;
                    d06Var2 = obj;
                }
                d06Var2.e = this.j0;
                d06Var2.f = this.k0;
                d06Var2.a = xz5Var;
                d06Var2.b = this.T;
                d06Var2.c = this.a0;
                d06Var2.d = this.b0;
                d06Var2.g = this.q0;
                d06Var2.h = this.u0;
                d06Var2.k = this.r0;
                d06Var2.i = this.v0;
                d06Var2.j = this.h;
            }
            if (!this.y && (qraVar = this.G1) != null) {
                qraVar.a();
                this.G1 = null;
            }
            Drawable drawable = this.q0;
            if (drawable instanceof q00) {
                ((q00) drawable).b(this);
            }
            if (this.q0 != null) {
                t0(null);
                this.g0 = null;
            }
            f();
            this.d1.setShader(null);
            if (this.i1 == 0) {
                this.w1 = 0.0f;
            }
            rn k = k();
            if (k != null) {
                k.n(this);
            }
            ho l = l();
            if (l != null) {
                l.v(this);
            }
            vj9 x = x();
            if (x != null) {
                x.B(this);
            }
            if (this.c != null) {
                for (int i = 0; i < this.c.size(); i++) {
                    ArrayList arrayList = ((qwb) ((a06) this.c.get(i))).a;
                    if (arrayList != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((mwb) arrayList.get(i2)).b(false);
                        }
                    }
                }
            }
        }
    }

    public final void K(int i, String str) {
        String str2;
        Drawable drawable;
        String str3;
        if (i == 3) {
            str2 = this.l0;
            drawable = this.n0;
        } else if (i == 2) {
            str2 = this.H0;
            drawable = this.G0;
        } else if (i == 1) {
            str2 = this.c0;
            drawable = this.e0;
        } else {
            str2 = this.U;
            drawable = this.W;
        }
        if (str2 != null && ((str2.startsWith("-") || str2.startsWith("strippedmessage-")) && (str3 = (String) wz5.z().t.get(str2)) != null)) {
            str2 = str3;
        }
        if (drawable instanceof vj9) {
            ((vj9) drawable).B(this);
        }
        if (drawable instanceof ho) {
            ((ho) drawable).v(this);
        }
        if (drawable instanceof rn) {
            ((rn) drawable).n(this);
        }
        if (str2 != null && ((str == null || !str.equals(str2)) && drawable != null)) {
            if (drawable instanceof vj9) {
                vj9 vj9Var = (vj9) drawable;
                boolean l = wz5.z().l(str2);
                if (!wz5.z().F(str2, true) && l) {
                    vj9Var.y(false);
                }
            } else if (drawable instanceof ho) {
                ho hoVar = (ho) drawable;
                if (hoVar.r0) {
                    boolean l2 = wz5.z().l(str2);
                    if (!wz5.z().F(str2, true)) {
                        if (l2) {
                            hoVar.u();
                        }
                    } else if (l2) {
                        hoVar.stop();
                    }
                } else if (hoVar.v0.isEmpty()) {
                    hoVar.u();
                }
            } else if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                boolean l3 = wz5.z().l(str2);
                if (!wz5.z().F(str2, false) && l3) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bitmap);
                    cn.B2(arrayList);
                }
            }
        }
        if (i == 3) {
            this.l0 = null;
            this.n0 = null;
            this.o0 = null;
        } else if (i == 2) {
            this.H0 = null;
            this.G0 = null;
            this.I0 = null;
        } else if (i == 1) {
            this.e0 = null;
            this.c0 = null;
            this.f0 = null;
        } else {
            this.W = null;
            this.U = null;
            this.X = null;
        }
    }

    public final void L(int i) {
        this.B0 = i;
        vj9 x = x();
        if (x != null) {
            x.G(i);
        }
    }

    public final void M(int i) {
        this.C0 = i;
        if (x() != null) {
            x().P = i;
            return;
        }
        this.F1 = i;
        if (l() != null) {
            l().A0 = 0;
        }
    }

    public final boolean N() {
        d06 d06Var = this.I;
        if (d06Var != null) {
            if (d06Var.a != null || d06Var.c != null || d06Var.e != null || d06Var.g != null) {
                this.I = null;
                Drawable drawable = d06Var.g;
                if (drawable instanceof BitmapDrawable) {
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                    if (!(bitmapDrawable instanceof vj9) && !(bitmapDrawable instanceof ho) && bitmapDrawable.getBitmap() != null && bitmapDrawable.getBitmap().isRecycled()) {
                        d06Var.g = null;
                    }
                }
                X(d06Var.e, d06Var.f, d06Var.a, d06Var.b, d06Var.c, d06Var.d, d06Var.g, d06Var.h, d06Var.k, d06Var.j, d06Var.i);
                d06Var.a = null;
                d06Var.c = null;
                d06Var.e = null;
                d06Var.g = null;
                this.I = d06Var;
                vj9 x = x();
                if (x != null) {
                    x.I = this.w0;
                    if (this.y0) {
                        if (!x.v() || this.H == 0) {
                            x.start();
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void O(Object obj) {
        this.J = obj;
        invalidate();
    }

    public final void P(Drawable drawable, BitmapShader bitmapShader) {
        if (drawable == this.e0) {
            this.f0 = bitmapShader;
        } else if (drawable == this.q0) {
            this.g0 = bitmapShader;
        } else if (drawable == this.n0) {
            this.o0 = bitmapShader;
        } else if (drawable == this.W) {
            this.X = bitmapShader;
            if (this.L != null && (drawable instanceof BitmapDrawable)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.M = new ComposeShader(this.L, this.X, PorterDuff.Mode.DST_IN);
                    return;
                }
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                int width = bitmapDrawable.getBitmap().getWidth();
                int height = bitmapDrawable.getBitmap().getHeight();
                Bitmap bitmap = this.N;
                if (bitmap == null || bitmap.getWidth() != width || this.N.getHeight() != height) {
                    Bitmap bitmap2 = this.N;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    this.N = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    this.P = new Canvas(this.N);
                    Bitmap bitmap3 = this.N;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    this.O = new BitmapShader(bitmap3, tileMode, tileMode);
                    if (this.Q == null) {
                        Paint paint = new Paint();
                        this.Q = paint;
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                    }
                }
            }
        }
    }

    public final void Q(boolean z) {
        if (this.M1 != z) {
            this.M1 = z;
            this.y0 = !z;
            vj9 x = x();
            if (x != null) {
                if (z) {
                    x.stop();
                } else if (!x.m0) {
                    x.start();
                }
            }
        }
    }

    public final void R(int i) {
        if (this.w != i) {
            this.w = i;
            if (this.A1 && C()) {
                wz5 z = wz5.z();
                z.s.b(new jk4(z, this, this.w, (byte) 3));
            }
        }
    }

    public final void S(TLObject tLObject, le0 le0Var) {
        T(tLObject, le0Var, null);
    }

    public final void T(TLObject tLObject, Drawable drawable, Object obj) {
        U(tLObject, drawable, obj, false, 0, false);
    }

    public final void U(org.telegram.tgnet.TLObject r18, android.graphics.drawable.Drawable r19, java.lang.Object r20, boolean r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.ImageReceiver.U(org.telegram.tgnet.TLObject, android.graphics.drawable.Drawable, java.lang.Object, boolean, int, boolean):void");
    }

    public final void V(Bitmap bitmap) {
        if (bitmap != null) {
            if (this.L == null || this.K != bitmap) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.L = new BitmapShader(bitmap, tileMode, tileMode);
                x0(this.W);
            }
            this.b1 = true;
        } else {
            this.L = null;
            this.M = null;
            this.O = null;
            this.P = null;
            Bitmap bitmap2 = this.N;
            if (bitmap2 != null) {
                bitmap2.recycle();
                this.N = null;
            }
        }
        this.K = bitmap;
    }

    public final void W(int i, long j, xz5 xz5Var, xz5 xz5Var2, Object obj, String str, String str2, String str3) {
        Y(xz5Var, str, xz5Var2, str2, null, j, str3, obj, i);
    }

    public final void X(defpackage.xz5 r20, java.lang.String r21, defpackage.xz5 r22, java.lang.String r23, defpackage.xz5 r24, java.lang.String r25, android.graphics.drawable.Drawable r26, long r27, java.lang.String r29, java.lang.Object r30, int r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.ImageReceiver.X(xz5, java.lang.String, xz5, java.lang.String, xz5, java.lang.String, android.graphics.drawable.Drawable, long, java.lang.String, java.lang.Object, int):void");
    }

    public final void Y(xz5 xz5Var, String str, xz5 xz5Var2, String str2, Drawable drawable, long j, String str3, Object obj, int i) {
        X(null, null, xz5Var, str, xz5Var2, str2, drawable, j, str3, obj, i);
    }

    public final void Z(xz5 xz5Var, String str, xz5 xz5Var2, String str2, Drawable drawable, Object obj, int i) {
        X(null, null, xz5Var, str, xz5Var2, str2, drawable, 0L, null, obj, i);
    }

    public final void a(qwb qwbVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.c = arrayList;
        }
        arrayList.add(qwbVar);
        if (this.A1) {
            qwbVar.a(this);
        }
    }

    public final void a0(xz5 xz5Var, String str, xz5 xz5Var2, String str2, String str3, Object obj, int i) {
        Y(xz5Var, str, xz5Var2, str2, null, 0L, str3, obj, i);
    }

    public final void b() {
        wz5 z = wz5.z();
        z.s.b(new jk4(z, this, this.w, (byte) 3));
    }

    public final void b0(xz5 xz5Var, String str, Drawable drawable, long j, String str2, Object obj, int i) {
        Y(xz5Var, str, null, null, drawable, j, str2, obj, i);
    }

    public final void c() {
        this.r = false;
        wz5.z().d(this, true);
        this.n = true;
    }

    public final void c0(xz5 xz5Var, String str, Drawable drawable, String str2, Object obj, int i) {
        Y(xz5Var, str, null, null, drawable, 0L, str2, obj, i);
    }

    public final void d(boolean z) {
        if (!this.o1) {
            float f = this.l1;
            if (f != 1.0f) {
                if (!z) {
                    float f2 = (16.0f / this.v1) + f;
                    this.l1 = f2;
                    if (f2 > 1.0f) {
                        this.l1 = 1.0f;
                        this.m1 = 1.0f;
                        if (this.G0 != null) {
                            K(2, null);
                            this.I0 = null;
                        }
                    }
                }
                invalidate();
            }
        }
    }

    public final void d0(String str, String str2, Drawable drawable, String str3, long j) {
        Y(xz5.g(str), str2, null, null, drawable, j, str3, null, 1);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == j38.v4) {
            String str = (String) objArr[0];
            String str2 = this.l0;
            if (str2 != null && str2.equals(str)) {
                this.l0 = (String) objArr[1];
                xz5 xz5Var = (xz5) objArr[2];
                this.j0 = xz5Var;
                d06 d06Var = this.I;
                if (d06Var != null) {
                    d06Var.e = xz5Var;
                }
            }
            String str3 = this.U;
            if (str3 != null && str3.equals(str)) {
                this.U = (String) objArr[1];
                xz5 xz5Var2 = (xz5) objArr[2];
                this.S = xz5Var2;
                d06 d06Var2 = this.I;
                if (d06Var2 != null) {
                    d06Var2.a = xz5Var2;
                }
            }
            String str4 = this.c0;
            if (str4 != null && str4.equals(str)) {
                this.c0 = (String) objArr[1];
                xz5 xz5Var3 = (xz5) objArr[2];
                this.a0 = xz5Var3;
                d06 d06Var3 = this.I;
                if (d06Var3 != null) {
                    d06Var3.c = xz5Var3;
                }
            }
        } else if (i == j38.l1) {
            Integer num = (Integer) objArr[0];
            if (this.x < num.intValue()) {
                int intValue = this.H | num.intValue();
                this.H = intValue;
                if (intValue != 0) {
                    vj9 x = x();
                    if (x != null && x.v()) {
                        x.stop();
                    }
                    ho l = l();
                    if (l != null) {
                        l.stop();
                    }
                }
            }
        } else if (i == j38.m1) {
            Integer num2 = (Integer) objArr[0];
            if (this.x < num2.intValue() && (i3 = this.H) != 0) {
                int i4 = i3 & (~num2.intValue());
                this.H = i4;
                if (i4 == 0) {
                    vj9 x2 = x();
                    if (x2 != null) {
                        x2.I = this.w0;
                    }
                    if (this.y0 && x2 != null && x2.v()) {
                        x2.start();
                    }
                    ho l2 = l();
                    if (this.x0 && l2 != null) {
                        l2.j();
                        invalidate();
                    }
                }
            }
        }
    }

    public final void e() {
        if (this.c != null) {
            if (this.A1) {
                for (int i = 0; i < this.c.size(); i++) {
                    ArrayList arrayList = ((qwb) ((a06) this.c.get(i))).a;
                    if (arrayList != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((mwb) arrayList.get(i2)).b(false);
                        }
                    }
                }
            }
            this.c.clear();
        }
    }

    public final void e0(Bitmap bitmap) {
        BitmapDrawable bitmapDrawable = null;
        if (bitmap != null) {
            bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
        }
        f0(bitmapDrawable);
    }

    public final void f() {
        for (int i = 0; i < 4; i++) {
            K(i, null);
        }
        wz5.z().d(this, true);
    }

    public final void f0(Drawable drawable) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        wz5.z().d(this, true);
        if (this.E0) {
            if (this.W != null) {
                K(1, null);
                K(2, null);
                K(3, null);
                this.I0 = this.X;
                this.G0 = this.W;
                this.H0 = this.U;
                this.F0 = true;
            } else if (this.e0 != null) {
                K(0, null);
                K(2, null);
                K(3, null);
                this.I0 = this.f0;
                this.G0 = this.e0;
                this.H0 = this.c0;
                this.F0 = true;
            } else if (this.q0 != null) {
                K(0, null);
                K(1, null);
                K(2, null);
                K(3, null);
                this.I0 = this.g0;
                this.G0 = this.q0;
                this.F0 = true;
                this.H0 = null;
            } else {
                for (int i = 0; i < 4; i++) {
                    K(i, null);
                }
                this.I0 = null;
            }
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                K(i2, null);
            }
        }
        Drawable drawable2 = this.q0;
        if (drawable2 instanceof un9) {
            ya8 ya8Var = (ya8) ((un9) drawable2);
            ix3.q(ya8Var.r.K1).v(ya8Var);
            ya8Var.n = null;
            ya8Var.r = null;
        }
        if (drawable instanceof rn) {
            rn rnVar = (rn) drawable;
            if (this.A1) {
                rnVar.a(this);
            }
        } else if (drawable instanceof ho) {
            ho hoVar = (ho) drawable;
            View view = this.e;
            if (hoVar.t0 == null) {
                hoVar.t0 = new WeakReference(view);
            }
            if (this.A1) {
                hoVar.e(this);
            }
            if (!this.z0 && !hoVar.r0) {
                z = false;
            } else {
                z = true;
            }
            if (!hoVar.r0) {
                hoVar.x0 = z;
            }
            if (this.x0 && this.H == 0) {
                hoVar.j();
            }
            boolean z4 = this.A0;
            hoVar.H = z4;
            if (z4) {
                hoVar.x(false);
            }
        } else if (drawable instanceof vj9) {
            vj9 vj9Var = (vj9) drawable;
            if (this.A1) {
                vj9Var.K0.add(this);
            }
            vj9Var.I = this.w0;
            if (this.y0 && (!vj9Var.v() || this.H == 0)) {
                vj9Var.start();
            }
            vj9Var.F(true);
        }
        this.g0 = null;
        this.f0 = null;
        this.d1.setShader(null);
        t0(drawable);
        x0(drawable);
        this.j0 = null;
        this.k0 = null;
        Drawable drawable3 = this.n0;
        if (drawable3 instanceof ho) {
            ((ho) drawable3).v(this);
        }
        this.n0 = null;
        this.l0 = null;
        this.o0 = null;
        this.S = null;
        this.T = null;
        this.W = null;
        this.U = null;
        this.X = null;
        this.M = null;
        this.O = null;
        this.P = null;
        Bitmap bitmap = this.N;
        if (bitmap != null) {
            bitmap.recycle();
            this.N = null;
        }
        this.a0 = null;
        this.b0 = null;
        this.c0 = null;
        this.M0 = false;
        this.r0 = null;
        this.u0 = 0L;
        this.v0 = 0;
        this.l1 = 1.0f;
        this.m1 = 1.0f;
        d06 d06Var = this.I;
        if (d06Var != null) {
            d06Var.a = null;
            d06Var.c = null;
            d06Var.e = null;
            d06Var.g = null;
        }
        b06 b06Var = this.k1;
        if (b06Var != null) {
            if (this.e0 == null && this.q0 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            b06Var.s(this, z2, true, false);
        }
        invalidate();
        if (this.Y0 && this.E0 && this.G0 != null) {
            this.l1 = 0.0f;
            System.currentTimeMillis();
            if (this.e0 == null && this.q0 == null) {
                z3 = false;
            }
            this.p1 = z3;
        }
    }

    public final boolean g(android.graphics.Canvas r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.ImageReceiver.g(android.graphics.Canvas):boolean");
    }

    public boolean g0(android.graphics.drawable.Drawable r8, java.lang.String r9, int r10, boolean r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.ImageReceiver.g0(android.graphics.drawable.Drawable, java.lang.String, int, boolean, int):boolean");
    }

    public float getAlpha() {
        return this.h1;
    }

    public final void h(Canvas canvas, BitmapDrawable bitmapDrawable, int i) {
        bitmapDrawable.setAlpha(i);
        if (bitmapDrawable instanceof vj9) {
            ((vj9) bitmapDrawable).m(canvas, null, this.s);
        } else if (bitmapDrawable instanceof ho) {
            ((ho) bitmapDrawable).l(canvas, this.s);
        } else {
            bitmapDrawable.draw(canvas);
        }
    }

    public final void h0(float f, float f2, float f3, float f4) {
        this.O0 = f;
        this.P0 = f2;
        this.Q0 = f3;
        this.R0 = f4;
    }

    public final void i(Canvas canvas, Drawable drawable, int i, BitmapShader bitmapShader, int i2, int i3) {
        if (this.i1 == 0) {
            float f = this.w1;
            if (f != 0.0f) {
                float f2 = f - 0.10666667f;
                this.w1 = f2;
                if (f2 < 0.0f) {
                    this.w1 = 0.0f;
                }
                invalidate();
            }
        }
        int i4 = this.i1;
        if (i4 != 0) {
            this.w1 = 1.0f;
            this.x1 = i4;
        }
        float f3 = this.w1;
        if (f3 != 0.0f && f3 != 1.0f) {
            j(canvas, drawable, i, bitmapShader, i2, i3, i4);
            j(canvas, drawable, (int) (i * this.w1), bitmapShader, i2, i3, this.x1);
            return;
        }
        j(canvas, drawable, i, bitmapShader, i2, i3, i4);
    }

    public final void i0(Rect rect) {
        if (rect != null) {
            this.O0 = rect.left;
            this.P0 = rect.top;
            this.Q0 = rect.width();
            this.R0 = rect.height();
        }
    }

    public void invalidate() {
        View view = this.e;
        if (view == null) {
            return;
        }
        if (this.N0) {
            view.invalidate();
            return;
        }
        float f = this.O0;
        float f2 = this.P0;
        view.invalidate((int) f, (int) f2, (int) (f + this.Q0), (int) (f2 + this.R0));
    }

    public final void j(android.graphics.Canvas r38, android.graphics.drawable.Drawable r39, int r40, android.graphics.BitmapShader r41, int r42, int r43, int r44) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.ImageReceiver.j(android.graphics.Canvas, android.graphics.drawable.Drawable, int, android.graphics.BitmapShader, int, int, int):void");
    }

    public final void j0(RectF rectF) {
        if (rectF != null) {
            this.O0 = rectF.left;
            this.P0 = rectF.top;
            this.Q0 = rectF.width();
            this.R0 = rectF.height();
        }
    }

    public final rn k() {
        Drawable drawable = this.n0;
        if (drawable instanceof rn) {
            return (rn) drawable;
        }
        Drawable drawable2 = this.W;
        if (drawable2 instanceof rn) {
            return (rn) drawable2;
        }
        Drawable drawable3 = this.e0;
        if (drawable3 instanceof rn) {
            return (rn) drawable3;
        }
        Drawable drawable4 = this.q0;
        if (drawable4 instanceof rn) {
            return (rn) drawable4;
        }
        return null;
    }

    public final void k0(int i) {
        this.Q0 = i;
    }

    public final ho l() {
        Drawable drawable = this.n0;
        if (drawable instanceof ho) {
            return (ho) drawable;
        }
        Drawable drawable2 = this.W;
        if (drawable2 instanceof ho) {
            return (ho) drawable2;
        }
        Drawable drawable3 = this.e0;
        if (drawable3 instanceof ho) {
            return (ho) drawable3;
        }
        Drawable drawable4 = this.q0;
        if (drawable4 instanceof ho) {
            return (ho) drawable4;
        }
        return null;
    }

    public final void l0(int i) {
        this.x = i;
        if (this.A1) {
            this.H = j38.e().p & (~this.x);
        }
    }

    public final Bitmap m() {
        vj9 x = x();
        if (x != null && x.q()) {
            if (x.U != null) {
                return x.U;
            }
            if (x.V == null) {
                return null;
            }
            return x.V;
        }
        ho l = l();
        if (l != null && l.s()) {
            return l.m();
        }
        Drawable drawable = this.n0;
        if ((drawable instanceof BitmapDrawable) && !(drawable instanceof ho) && !(drawable instanceof vj9)) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Drawable drawable2 = this.W;
        if ((drawable2 instanceof BitmapDrawable) && !(drawable2 instanceof ho) && !(drawable instanceof vj9)) {
            return ((BitmapDrawable) drawable2).getBitmap();
        }
        Drawable drawable3 = this.e0;
        if ((drawable3 instanceof BitmapDrawable) && !(drawable3 instanceof ho) && !(drawable instanceof vj9)) {
            return ((BitmapDrawable) drawable3).getBitmap();
        }
        Drawable drawable4 = this.q0;
        if (!(drawable4 instanceof BitmapDrawable)) {
            return null;
        }
        return ((BitmapDrawable) drawable4).getBitmap();
    }

    public final void m0(long j, long j2) {
        this.t1 = j;
        this.u1 = j2;
        Drawable drawable = this.n0;
        if (drawable instanceof ho) {
            ((ho) drawable).C(j, j2);
        }
    }

    public final int n() {
        ho l = l();
        if (l != null) {
            int i = this.Y;
            if (i % 360 != 0 && i % 360 != 180) {
                return l.getIntrinsicWidth();
            }
            return l.getIntrinsicHeight();
        }
        vj9 x = x();
        if (x != null) {
            return x.c;
        }
        Bitmap m = m();
        if (m == null) {
            Drawable drawable = this.q0;
            if (drawable != null) {
                return drawable.getIntrinsicHeight();
            }
            return 1;
        }
        int i2 = this.Y;
        if (i2 % 360 != 0 && i2 % 360 != 180) {
            return m.getWidth();
        }
        return m.getHeight();
    }

    public final void n0(int i, int i2, boolean z) {
        while (i < 0) {
            i += 360;
        }
        while (i > 360) {
            i -= 360;
        }
        this.h0 = i;
        this.Y = i;
        this.i0 = i2;
        this.Z = i2;
        this.j1 = z;
    }

    public final defpackage.zz5 o() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.ImageReceiver.o():zz5");
    }

    public final void o0(View view) {
        this.e = view;
        ho l = l();
        if (l != null && this.A1) {
            View view2 = this.e;
            if (l.t0 == null) {
                l.t0 = new WeakReference(view2);
            }
        }
    }

    public final int p() {
        ho l = l();
        if (l != null) {
            int i = this.Y;
            if (i % 360 != 0 && i % 360 != 180) {
                return l.getIntrinsicHeight();
            }
            return l.getIntrinsicWidth();
        }
        vj9 x = x();
        if (x != null) {
            return x.b;
        }
        Bitmap m = m();
        if (m == null) {
            Drawable drawable = this.q0;
            if (drawable != null) {
                return drawable.getIntrinsicWidth();
            }
            return 1;
        }
        int i2 = this.Y;
        if (i2 % 360 != 0 && i2 % 360 != 180) {
            return m.getHeight();
        }
        return m.getWidth();
    }

    public final void p0(int i) {
        r0(new int[]{i, i, i, i});
    }

    public final float q() {
        return (this.Q0 / 2.0f) + this.O0;
    }

    public final void q0(int i, int i2, int i3, int i4) {
        r0(new int[]{i, i2, i3, i4});
    }

    public final float r() {
        return (this.R0 / 2.0f) + this.P0;
    }

    public void r0(int[] iArr) {
        int i = iArr[0];
        this.b1 = true;
        int i2 = 0;
        boolean z = false;
        while (true) {
            int[] iArr2 = this.a1;
            if (i2 >= iArr2.length) {
                break;
            }
            int i3 = iArr2[i2];
            int i4 = iArr[i2];
            if (i3 != i4) {
                z = true;
            }
            if (i != i4) {
                this.b1 = false;
            }
            iArr2[i2] = i4;
            i2++;
        }
        if (z) {
            Drawable drawable = this.W;
            if (drawable != null && this.X == null) {
                x0(drawable);
            }
            Drawable drawable2 = this.n0;
            if (drawable2 != null && this.o0 == null) {
                x0(drawable2);
            }
            Drawable drawable3 = this.e0;
            if (drawable3 != null) {
                x0(drawable3);
            }
            Drawable drawable4 = this.q0;
            if (drawable4 != null) {
                x0(drawable4);
            }
        }
    }

    public final Drawable s() {
        Drawable drawable = this.n0;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = this.W;
        if (drawable2 != null) {
            return drawable2;
        }
        Drawable drawable3 = this.e0;
        if (drawable3 != null) {
            return drawable3;
        }
        Drawable drawable4 = this.q0;
        if (drawable4 != null) {
            return drawable4;
        }
        return null;
    }

    public final void s0() {
        if (!this.Z0) {
            this.Z0 = true;
            Drawable drawable = this.W;
            if (drawable != null && this.X == null) {
                x0(drawable);
            }
            Drawable drawable2 = this.n0;
            if (drawable2 != null && this.o0 == null) {
                x0(drawable2);
            }
            Drawable drawable3 = this.e0;
            if (drawable3 != null) {
                x0(drawable3);
            }
            Drawable drawable4 = this.q0;
            if (drawable4 != null) {
                x0(drawable4);
            }
        }
    }

    public void setAlpha(float f) {
        this.h1 = f;
    }

    public final zz5 t() {
        String str;
        Drawable drawable = this.n0;
        if ((drawable instanceof BitmapDrawable) && !(drawable instanceof ho) && !(drawable instanceof vj9)) {
            str = this.l0;
        } else {
            Drawable drawable2 = this.W;
            if ((drawable2 instanceof BitmapDrawable) && !(drawable2 instanceof ho) && !(drawable instanceof vj9)) {
                str = this.U;
            } else {
                drawable2 = this.e0;
                if ((drawable2 instanceof BitmapDrawable) && !(drawable2 instanceof ho) && !(drawable instanceof vj9)) {
                    str = this.c0;
                } else {
                    drawable = this.q0;
                    if (drawable instanceof BitmapDrawable) {
                        str = null;
                    } else {
                        str = null;
                        drawable = null;
                    }
                }
            }
            drawable = drawable2;
        }
        if (drawable == null) {
            return null;
        }
        ?? obj = new Object();
        obj.d = drawable;
        obj.a = str;
        obj.e = 0;
        if (str != null) {
            wz5.z().D(obj.a);
        }
        return obj;
    }

    public final void t0(Drawable drawable) {
        q00 q00Var;
        Drawable drawable2 = this.q0;
        if (drawable != drawable2) {
            if (drawable2 instanceof q00) {
                if (!drawable2.equals(drawable)) {
                    q00Var = (q00) this.q0;
                } else {
                    return;
                }
            } else {
                q00Var = null;
            }
            this.q0 = drawable;
            if (this.A1 && (drawable instanceof q00)) {
                ((q00) drawable).c(this);
            }
            if (this.A1 && q00Var != null) {
                q00Var.b(this);
            }
        }
    }

    public final float u() {
        float width;
        float height;
        int i = this.Y % 180;
        RectF rectF = this.T0;
        if (i != 0) {
            width = rectF.height();
            height = rectF.width();
        } else {
            width = rectF.width();
            height = rectF.height();
        }
        return width / height;
    }

    public final void u0(boolean z, boolean z2) {
        if (this.U0 != z) {
            this.U0 = z;
            if (z2) {
                invalidate();
                yc9 yc9Var = this.L1;
                if (yc9Var != null) {
                    yc9Var.run();
                }
            }
        }
    }

    public final float v() {
        return this.O0 + this.Q0;
    }

    public final void v0(boolean z) {
        ho l = l();
        if (l != null) {
            boolean z2 = this.z0;
            if (!l.r0) {
                l.x0 = z2;
            }
            l.start();
            return;
        }
        vj9 x = x();
        if (x != null && !x.m0) {
            x.D(z);
        }
    }

    public final float w() {
        return this.P0 + this.R0;
    }

    public final void w0() {
        ho l = l();
        if (l != null) {
            l.stop();
            return;
        }
        vj9 x = x();
        if (x != null) {
            x.stop();
        }
    }

    public final vj9 x() {
        Drawable drawable = this.n0;
        if (drawable instanceof vj9) {
            return (vj9) drawable;
        }
        Drawable drawable2 = this.W;
        if (drawable2 instanceof vj9) {
            return (vj9) drawable2;
        }
        Drawable drawable3 = this.e0;
        if (drawable3 instanceof vj9) {
            return (vj9) drawable3;
        }
        Drawable drawable4 = this.q0;
        if (drawable4 instanceof vj9) {
            return (vj9) drawable4;
        }
        return null;
    }

    public final void x0(Drawable drawable) {
        if (drawable != null) {
            int[] y = y();
            boolean z = false;
            if (drawable instanceof zn2) {
                zn2 zn2Var = (zn2) drawable;
                float f = y[0];
                float f2 = y[1];
                float f3 = y[2];
                float f4 = y[3];
                float[] fArr = zn2Var.f;
                float max = Math.max(0.0f, f);
                fArr[1] = max;
                fArr[0] = max;
                float max2 = Math.max(0.0f, f2);
                fArr[3] = max2;
                fArr[2] = max2;
                float max3 = Math.max(0.0f, f3);
                fArr[5] = max3;
                fArr[4] = max3;
                float max4 = Math.max(0.0f, f4);
                fArr[7] = max4;
                fArr[6] = max4;
                if (f > 0.0f || f2 > 0.0f || f3 > 0.0f || f4 > 0.0f) {
                    z = true;
                }
                zn2Var.e = z;
                zn2Var.a();
            } else if (!(drawable instanceof BitmapDrawable) && !(drawable instanceof le0)) {
                P(drawable, null);
            } else if (drawable instanceof le0) {
                ((le0) drawable).r = y[0];
            } else {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                if (!(bitmapDrawable instanceof vj9)) {
                    if (bitmapDrawable instanceof ho) {
                        ((ho) drawable).B(y);
                    } else if (bitmapDrawable.getBitmap() != null && !bitmapDrawable.getBitmap().isRecycled()) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        P(drawable, new BitmapShader(bitmap, tileMode, tileMode));
                    }
                }
            }
        }
    }

    public final int[] y() {
        if (!this.Z0) {
            return null;
        }
        return this.a1;
    }

    public final int z(int i) {
        if (i == 1) {
            return this.d0;
        }
        if (i == 3) {
            return this.m0;
        }
        return this.V;
    }
}
