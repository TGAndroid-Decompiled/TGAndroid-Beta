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
public class ImageReceiver implements tw7, ym {
    public static final PorterDuffColorFilter G1;
    public static final PorterDuffColorFilter H1;
    public static final float[] I1;
    public boolean A0;
    public boolean A1;
    public boolean B0;
    public boolean C0;
    public int C1;
    public Drawable D0;
    public xcd D1;
    public int E;
    public String E0;
    public i69 E1;
    public mu5 F;
    public BitmapShader F0;
    public boolean F1;
    public Object G;
    public boolean G0;
    public Bitmap H;
    public boolean H0;
    public BitmapShader I;
    public TLRPC.Document I0;
    public ComposeShader J;
    public boolean J0;
    public Bitmap K;
    public boolean K0;
    public BitmapShader L;
    public float L0;
    public Canvas M;
    public float M0;
    public Paint N;
    public float N0;
    public gu5 O;
    public float O0;
    public gu5 P;
    public float P0;
    public String Q;
    public String R;
    public int S;
    public boolean S0;
    public Drawable T;
    public boolean T0;
    public BitmapShader U;
    public boolean U0;
    public int V;
    public boolean V0;
    public int W;
    public gu5 X;
    public String Y;
    public String Z;
    public Integer Z0;
    public List a;
    public int a0;
    public boolean b;
    public Drawable b0;
    public ArrayList c;
    public BitmapShader c0;
    public BitmapShader d0;
    public View e;
    public int e0;
    public int f;
    public int f0;
    public int f1;
    public gu5 g0;
    public boolean g1;
    public Object h;
    public String h0;
    public ku5 h1;
    public String i0;
    public float i1;
    public int j0;
    public Drawable k0;
    public BitmapShader l0;
    public boolean l1;
    public boolean m1;
    public boolean n;
    public Drawable n0;
    public String o0;
    public ColorFilter o1;
    public boolean p0;
    public boolean p1;
    public int q0;
    public long q1;
    public boolean r;
    public long r0;
    public long r1;
    public long s;
    public int s0;
    public float t1;
    public int u1;
    public String v1;
    public boolean w0;
    public int x;
    public boolean x0;
    public boolean x1;
    public boolean y;
    public boolean y1;
    public byte w = 1;
    public boolean m0 = true;
    public boolean t0 = true;
    public boolean u0 = true;
    public boolean v0 = true;
    public byte y0 = 1;
    public int z0 = -1;
    public final RectF Q0 = new RectF();
    public boolean R0 = true;
    public boolean W0 = true;
    public final int[] X0 = new int[4];
    public boolean Y0 = true;
    public final RectF b1 = new RectF();
    public final Matrix c1 = new Matrix();
    private final Path d1 = new Path();
    public float e1 = 1.0f;
    public float j1 = 1.0f;
    public byte k1 = 1;
    public float n1 = 0.05f;
    public short s1 = 150;
    public final ArrayList w1 = new ArrayList();
    public boolean z1 = false;
    public boolean B1 = true;
    public final Paint a1 = new Paint(3);
    public int d = znc.t0;

    static {
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        G1 = new PorterDuffColorFilter(-2236963, mode);
        H1 = new PorterDuffColorFilter(-4473925, mode);
        I1 = new float[8];
    }

    public ImageReceiver(View view) {
        this.e = view;
    }

    public final boolean A() {
        if (this.T == null && this.b0 == null && this.n0 == null && this.k0 == null) {
            return false;
        }
        return true;
    }

    public final boolean B() {
        if (this.T == null && this.k0 == null) {
            return false;
        }
        return true;
    }

    public final boolean C() {
        if (this.T == null && this.k0 == null && this.b0 == null && this.n0 == null && this.R == null && this.i0 == null) {
            return false;
        }
        return true;
    }

    public final boolean D() {
        if (this.T == null && this.k0 == null && !(this.n0 instanceof vqc)) {
            return false;
        }
        return true;
    }

    public final boolean E() {
        fn l = l();
        if (l != null && l.c0) {
            return true;
        }
        return false;
    }

    public final boolean F() {
        if (this.B0 && this.D0 != null && !this.C0) {
            return true;
        }
        return false;
    }

    public final boolean G(float f, float f2) {
        float f3 = this.L0;
        if (f >= f3 && f <= f3 + this.N0) {
            float f4 = this.M0;
            if (f2 >= f4 && f2 <= f4 + this.O0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean H() {
        if (!this.x1) {
            this.x1 = true;
            this.E = xw7.e().p & (~this.x);
            boolean z = this.y;
            int i = xw7.l1;
            if (!z) {
                xcd xcdVar = this.D1;
                if (xcdVar != null) {
                    xcdVar.a();
                    this.D1 = null;
                }
                xcd xcdVar2 = (xcd) new tv0(xw7.e(), this).b;
                xcdVar2.b(xw7.u4);
                xcdVar2.b(i);
                xcdVar2.b(xw7.m1);
                this.D1 = xcdVar2;
            }
            if (N()) {
                return true;
            }
            cd9 x = x();
            if (x != null) {
                x.H0.add(this);
                x.F = this.t0;
                if (this.v0 && (!x.v() || this.E == 0)) {
                    x.start();
                }
            }
            fn l = l();
            if (l != null) {
                l.e(this);
                if (this.u0 && this.E == 0) {
                    l.j();
                    invalidate();
                }
            }
            qm k = k();
            if (k != null) {
                k.a(this);
            }
            if (xw7.e().g()) {
                didReceivedNotification(i, this.d, 512);
            }
            Drawable drawable = this.n0;
            if (drawable instanceof jz) {
                ((jz) drawable).c(this);
            }
            if (this.c != null) {
                for (int i2 = 0; i2 < this.c.size(); i2++) {
                    ((ju5) this.c.get(i2)).a(this);
                }
            }
        }
        return false;
    }

    public final void I(Drawable drawable) {
        if (drawable == this.k0 && this.i0 != null) {
            fu5.z().N(this.i0);
            this.i0 = null;
        } else if (drawable == this.T && this.R != null) {
            fu5.z().N(this.R);
            this.R = null;
        } else if (drawable == this.b0 && this.Z != null) {
            fu5.z().N(this.Z);
            this.Z = null;
        }
        W(this.g0, this.h0, this.P, this.Q, this.X, this.Y, this.b0, this.r0, this.o0, this.h, this.s0);
    }

    public final void J() {
        xcd xcdVar;
        if (this.x1) {
            this.x1 = false;
            gu5 gu5Var = this.P;
            if (gu5Var != null || this.g0 != null || this.X != null || this.n0 != null) {
                mu5 mu5Var = this.F;
                mu5 mu5Var2 = mu5Var;
                if (mu5Var == null) {
                    ?? obj = new Object();
                    this.F = obj;
                    mu5Var2 = obj;
                }
                mu5Var2.e = this.g0;
                mu5Var2.f = this.h0;
                mu5Var2.a = gu5Var;
                mu5Var2.b = this.Q;
                mu5Var2.c = this.X;
                mu5Var2.d = this.Y;
                mu5Var2.g = this.n0;
                mu5Var2.h = this.r0;
                mu5Var2.k = this.o0;
                mu5Var2.i = this.s0;
                mu5Var2.j = this.h;
            }
            if (!this.y && (xcdVar = this.D1) != null) {
                xcdVar.a();
                this.D1 = null;
            }
            Drawable drawable = this.n0;
            if (drawable instanceof jz) {
                ((jz) drawable).b(this);
            }
            if (this.n0 != null) {
                s0(null);
                this.d0 = null;
            }
            f();
            this.a1.setShader(null);
            if (this.f1 == 0) {
                this.t1 = 0.0f;
            }
            qm k = k();
            if (k != null) {
                k.n(this);
            }
            fn l = l();
            if (l != null) {
                l.v(this);
            }
            cd9 x = x();
            if (x != null) {
                x.B(this);
            }
            if (this.c != null) {
                for (int i = 0; i < this.c.size(); i++) {
                    ArrayList arrayList = ((vob) ((ju5) this.c.get(i))).a;
                    if (arrayList != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((rob) arrayList.get(i2)).b(false);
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
            str2 = this.i0;
            drawable = this.k0;
        } else if (i == 2) {
            str2 = this.E0;
            drawable = this.D0;
        } else if (i == 1) {
            str2 = this.Z;
            drawable = this.b0;
        } else {
            str2 = this.R;
            drawable = this.T;
        }
        if (str2 != null && ((str2.startsWith("-") || str2.startsWith("strippedmessage-")) && (str3 = (String) fu5.z().t.get(str2)) != null)) {
            str2 = str3;
        }
        if (drawable instanceof cd9) {
            ((cd9) drawable).B(this);
        }
        if (drawable instanceof fn) {
            ((fn) drawable).v(this);
        }
        if (drawable instanceof qm) {
            ((qm) drawable).n(this);
        }
        if (str2 != null && ((str == null || !str.equals(str2)) && drawable != null)) {
            if (drawable instanceof cd9) {
                cd9 cd9Var = (cd9) drawable;
                boolean l = fu5.z().l(str2);
                if (!fu5.z().F(str2, true) && l) {
                    cd9Var.y(false);
                }
            } else if (drawable instanceof fn) {
                fn fnVar = (fn) drawable;
                if (fnVar.o0) {
                    boolean l2 = fu5.z().l(str2);
                    if (!fu5.z().F(str2, true)) {
                        if (l2) {
                            fnVar.u();
                        }
                    } else if (l2) {
                        fnVar.stop();
                    }
                } else if (fnVar.s0.isEmpty()) {
                    fnVar.u();
                }
            } else if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                boolean l3 = fu5.z().l(str2);
                if (!fu5.z().F(str2, false) && l3) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bitmap);
                    bm.B2(arrayList);
                }
            }
        }
        if (i == 3) {
            this.i0 = null;
            this.k0 = null;
            this.l0 = null;
        } else if (i == 2) {
            this.E0 = null;
            this.D0 = null;
            this.F0 = null;
        } else if (i == 1) {
            this.b0 = null;
            this.Z = null;
            this.c0 = null;
        } else {
            this.T = null;
            this.R = null;
            this.U = null;
        }
    }

    public final void L(int i) {
        this.y0 = i;
        cd9 x = x();
        if (x != null) {
            x.G(i);
        }
    }

    public final void M(int i) {
        this.z0 = i;
        if (x() != null) {
            x().M = i;
            return;
        }
        this.C1 = i;
        if (l() != null) {
            l().x0 = 0;
        }
    }

    public final boolean N() {
        mu5 mu5Var = this.F;
        if (mu5Var != null) {
            if (mu5Var.a != null || mu5Var.c != null || mu5Var.e != null || mu5Var.g != null) {
                this.F = null;
                Drawable drawable = mu5Var.g;
                if (drawable instanceof BitmapDrawable) {
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                    if (!(bitmapDrawable instanceof cd9) && !(bitmapDrawable instanceof fn) && bitmapDrawable.getBitmap() != null && bitmapDrawable.getBitmap().isRecycled()) {
                        mu5Var.g = null;
                    }
                }
                W(mu5Var.e, mu5Var.f, mu5Var.a, mu5Var.b, mu5Var.c, mu5Var.d, mu5Var.g, mu5Var.h, mu5Var.k, mu5Var.j, mu5Var.i);
                mu5Var.a = null;
                mu5Var.c = null;
                mu5Var.e = null;
                mu5Var.g = null;
                this.F = mu5Var;
                cd9 x = x();
                if (x != null) {
                    x.F = this.t0;
                    if (this.v0) {
                        if (!x.v() || this.E == 0) {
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
        this.G = obj;
        invalidate();
    }

    public final void P(Drawable drawable, BitmapShader bitmapShader) {
        if (drawable == this.b0) {
            this.c0 = bitmapShader;
        } else if (drawable == this.n0) {
            this.d0 = bitmapShader;
        } else if (drawable == this.k0) {
            this.l0 = bitmapShader;
        } else if (drawable == this.T) {
            this.U = bitmapShader;
            if (this.I != null && (drawable instanceof BitmapDrawable)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.J = new ComposeShader(this.I, this.U, PorterDuff.Mode.DST_IN);
                    return;
                }
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                int width = bitmapDrawable.getBitmap().getWidth();
                int height = bitmapDrawable.getBitmap().getHeight();
                Bitmap bitmap = this.K;
                if (bitmap == null || bitmap.getWidth() != width || this.K.getHeight() != height) {
                    Bitmap bitmap2 = this.K;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    this.K = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    this.M = new Canvas(this.K);
                    Bitmap bitmap3 = this.K;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    this.L = new BitmapShader(bitmap3, tileMode, tileMode);
                    if (this.N == null) {
                        Paint paint = new Paint();
                        this.N = paint;
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                    }
                }
            }
        }
    }

    public final void Q(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            this.v0 = !z;
            cd9 x = x();
            if (x != null) {
                if (z) {
                    x.stop();
                } else if (!x.j0) {
                    x.start();
                }
            }
        }
    }

    public final void R(int i) {
        if (this.w != i) {
            this.w = i;
            if (this.x1 && C()) {
                fu5 z = fu5.z();
                z.s.b(new pf4(z, this, this.w, (byte) 3));
            }
        }
    }

    public final void S(TLObject tLObject, Drawable drawable, Object obj) {
        T(tLObject, drawable, obj, false, 0, false);
    }

    public final void T(org.telegram.tgnet.TLObject r18, android.graphics.drawable.Drawable r19, java.lang.Object r20, boolean r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.ImageReceiver.T(org.telegram.tgnet.TLObject, android.graphics.drawable.Drawable, java.lang.Object, boolean, int, boolean):void");
    }

    public final void U(Bitmap bitmap) {
        if (bitmap != null) {
            if (this.I == null || this.H != bitmap) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.I = new BitmapShader(bitmap, tileMode, tileMode);
                w0(this.T);
            }
            this.Y0 = true;
        } else {
            this.I = null;
            this.J = null;
            this.L = null;
            this.M = null;
            Bitmap bitmap2 = this.K;
            if (bitmap2 != null) {
                bitmap2.recycle();
                this.K = null;
            }
        }
        this.H = bitmap;
    }

    public final void V(int i, long j, gu5 gu5Var, gu5 gu5Var2, Object obj, String str, String str2, String str3) {
        X(gu5Var, str, gu5Var2, str2, null, j, str3, obj, i);
    }

    public final void W(defpackage.gu5 r20, java.lang.String r21, defpackage.gu5 r22, java.lang.String r23, defpackage.gu5 r24, java.lang.String r25, android.graphics.drawable.Drawable r26, long r27, java.lang.String r29, java.lang.Object r30, int r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.ImageReceiver.W(gu5, java.lang.String, gu5, java.lang.String, gu5, java.lang.String, android.graphics.drawable.Drawable, long, java.lang.String, java.lang.Object, int):void");
    }

    public final void X(gu5 gu5Var, String str, gu5 gu5Var2, String str2, Drawable drawable, long j, String str3, Object obj, int i) {
        W(null, null, gu5Var, str, gu5Var2, str2, drawable, j, str3, obj, i);
    }

    public final void Y(gu5 gu5Var, String str, gu5 gu5Var2, String str2, Drawable drawable, Object obj, int i) {
        W(null, null, gu5Var, str, gu5Var2, str2, drawable, 0L, null, obj, i);
    }

    public final void Z(gu5 gu5Var, String str, gu5 gu5Var2, String str2, String str3, Object obj, int i) {
        X(gu5Var, str, gu5Var2, str2, null, 0L, str3, obj, i);
    }

    public final void a(vob vobVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.c = arrayList;
        }
        arrayList.add(vobVar);
        if (this.x1) {
            vobVar.a(this);
        }
    }

    public final void a0(gu5 gu5Var, String str, Drawable drawable, long j, String str2, Object obj, int i) {
        X(gu5Var, str, null, null, drawable, j, str2, obj, i);
    }

    public final void b() {
        fu5 z = fu5.z();
        z.s.b(new pf4(z, this, this.w, (byte) 3));
    }

    public final void b0(gu5 gu5Var, String str, Drawable drawable, String str2, Object obj, int i) {
        X(gu5Var, str, null, null, drawable, 0L, str2, obj, i);
    }

    public final void c() {
        this.r = false;
        fu5.z().d(this, true);
        this.n = true;
    }

    public final void c0(String str, String str2, Drawable drawable, String str3, long j) {
        X(gu5.g(str), str2, null, null, drawable, j, str3, null, 1);
    }

    public final void d(boolean z) {
        if (!this.l1) {
            float f = this.i1;
            if (f != 1.0f) {
                if (!z) {
                    float f2 = (16.0f / this.s1) + f;
                    this.i1 = f2;
                    if (f2 > 1.0f) {
                        this.i1 = 1.0f;
                        this.j1 = 1.0f;
                        if (this.D0 != null) {
                            K(2, null);
                            this.F0 = null;
                        }
                    }
                }
                invalidate();
            }
        }
    }

    public final void d0(Bitmap bitmap) {
        BitmapDrawable bitmapDrawable = null;
        if (bitmap != null) {
            bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
        }
        e0(bitmapDrawable);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == xw7.u4) {
            String str = (String) objArr[0];
            String str2 = this.i0;
            if (str2 != null && str2.equals(str)) {
                this.i0 = (String) objArr[1];
                gu5 gu5Var = (gu5) objArr[2];
                this.g0 = gu5Var;
                mu5 mu5Var = this.F;
                if (mu5Var != null) {
                    mu5Var.e = gu5Var;
                }
            }
            String str3 = this.R;
            if (str3 != null && str3.equals(str)) {
                this.R = (String) objArr[1];
                gu5 gu5Var2 = (gu5) objArr[2];
                this.P = gu5Var2;
                mu5 mu5Var2 = this.F;
                if (mu5Var2 != null) {
                    mu5Var2.a = gu5Var2;
                }
            }
            String str4 = this.Z;
            if (str4 != null && str4.equals(str)) {
                this.Z = (String) objArr[1];
                gu5 gu5Var3 = (gu5) objArr[2];
                this.X = gu5Var3;
                mu5 mu5Var3 = this.F;
                if (mu5Var3 != null) {
                    mu5Var3.c = gu5Var3;
                }
            }
        } else if (i == xw7.l1) {
            Integer num = (Integer) objArr[0];
            if (this.x < num.intValue()) {
                int intValue = this.E | num.intValue();
                this.E = intValue;
                if (intValue != 0) {
                    cd9 x = x();
                    if (x != null && x.v()) {
                        x.stop();
                    }
                    fn l = l();
                    if (l != null) {
                        l.stop();
                    }
                }
            }
        } else if (i == xw7.m1) {
            Integer num2 = (Integer) objArr[0];
            if (this.x < num2.intValue() && (i3 = this.E) != 0) {
                int i4 = i3 & (~num2.intValue());
                this.E = i4;
                if (i4 == 0) {
                    cd9 x2 = x();
                    if (x2 != null) {
                        x2.F = this.t0;
                    }
                    if (this.v0 && x2 != null && x2.v()) {
                        x2.start();
                    }
                    fn l2 = l();
                    if (this.u0 && l2 != null) {
                        l2.j();
                        invalidate();
                    }
                }
            }
        }
    }

    public final void e() {
        if (this.c != null) {
            if (this.x1) {
                for (int i = 0; i < this.c.size(); i++) {
                    ArrayList arrayList = ((vob) ((ju5) this.c.get(i))).a;
                    if (arrayList != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((rob) arrayList.get(i2)).b(false);
                        }
                    }
                }
            }
            this.c.clear();
        }
    }

    public final void e0(Drawable drawable) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        fu5.z().d(this, true);
        if (this.B0) {
            if (this.T != null) {
                K(1, null);
                K(2, null);
                K(3, null);
                this.F0 = this.U;
                this.D0 = this.T;
                this.E0 = this.R;
                this.C0 = true;
            } else if (this.b0 != null) {
                K(0, null);
                K(2, null);
                K(3, null);
                this.F0 = this.c0;
                this.D0 = this.b0;
                this.E0 = this.Z;
                this.C0 = true;
            } else if (this.n0 != null) {
                K(0, null);
                K(1, null);
                K(2, null);
                K(3, null);
                this.F0 = this.d0;
                this.D0 = this.n0;
                this.C0 = true;
                this.E0 = null;
            } else {
                for (int i = 0; i < 4; i++) {
                    K(i, null);
                }
                this.F0 = null;
            }
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                K(i2, null);
            }
        }
        Drawable drawable2 = this.n0;
        if (drawable2 instanceof ah9) {
            l48 l48Var = (l48) ((ah9) drawable2);
            ot3.q(l48Var.r.K1).v(l48Var);
            l48Var.n = null;
            l48Var.r = null;
        }
        if (drawable instanceof qm) {
            qm qmVar = (qm) drawable;
            if (this.x1) {
                qmVar.a(this);
            }
        } else if (drawable instanceof fn) {
            fn fnVar = (fn) drawable;
            View view = this.e;
            if (fnVar.q0 == null) {
                fnVar.q0 = new WeakReference(view);
            }
            if (this.x1) {
                fnVar.e(this);
            }
            if (!this.w0 && !fnVar.o0) {
                z = false;
            } else {
                z = true;
            }
            if (!fnVar.o0) {
                fnVar.u0 = z;
            }
            if (this.u0 && this.E == 0) {
                fnVar.j();
            }
            boolean z4 = this.x0;
            fnVar.E = z4;
            if (z4) {
                fnVar.x(false);
            }
        } else if (drawable instanceof cd9) {
            cd9 cd9Var = (cd9) drawable;
            if (this.x1) {
                cd9Var.H0.add(this);
            }
            cd9Var.F = this.t0;
            if (this.v0 && (!cd9Var.v() || this.E == 0)) {
                cd9Var.start();
            }
            cd9Var.F(true);
        }
        this.d0 = null;
        this.c0 = null;
        this.a1.setShader(null);
        s0(drawable);
        w0(drawable);
        this.g0 = null;
        this.h0 = null;
        Drawable drawable3 = this.k0;
        if (drawable3 instanceof fn) {
            ((fn) drawable3).v(this);
        }
        this.k0 = null;
        this.i0 = null;
        this.l0 = null;
        this.P = null;
        this.Q = null;
        this.T = null;
        this.R = null;
        this.U = null;
        this.J = null;
        this.L = null;
        this.M = null;
        Bitmap bitmap = this.K;
        if (bitmap != null) {
            bitmap.recycle();
            this.K = null;
        }
        this.X = null;
        this.Y = null;
        this.Z = null;
        this.J0 = false;
        this.o0 = null;
        this.r0 = 0L;
        this.s0 = 0;
        this.i1 = 1.0f;
        this.j1 = 1.0f;
        mu5 mu5Var = this.F;
        if (mu5Var != null) {
            mu5Var.a = null;
            mu5Var.c = null;
            mu5Var.e = null;
            mu5Var.g = null;
        }
        ku5 ku5Var = this.h1;
        if (ku5Var != null) {
            if (this.b0 == null && this.n0 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            ku5Var.w(this, z2, true, false);
        }
        invalidate();
        if (this.V0 && this.B0 && this.D0 != null) {
            this.i1 = 0.0f;
            System.currentTimeMillis();
            if (this.b0 == null && this.n0 == null) {
                z3 = false;
            }
            this.m1 = z3;
        }
    }

    public final void f() {
        for (int i = 0; i < 4; i++) {
            K(i, null);
        }
        fu5.z().d(this, true);
    }

    public boolean f0(android.graphics.drawable.Drawable r8, java.lang.String r9, int r10, boolean r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.ImageReceiver.f0(android.graphics.drawable.Drawable, java.lang.String, int, boolean, int):boolean");
    }

    public final boolean g(android.graphics.Canvas r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.ImageReceiver.g(android.graphics.Canvas):boolean");
    }

    public final void g0(float f, float f2, float f3, float f4) {
        this.L0 = f;
        this.M0 = f2;
        this.N0 = f3;
        this.O0 = f4;
    }

    public float getAlpha() {
        return this.e1;
    }

    public final void h(Canvas canvas, BitmapDrawable bitmapDrawable, int i) {
        bitmapDrawable.setAlpha(i);
        if (bitmapDrawable instanceof cd9) {
            ((cd9) bitmapDrawable).m(canvas, null, this.s);
        } else if (bitmapDrawable instanceof fn) {
            ((fn) bitmapDrawable).l(canvas, this.s);
        } else {
            bitmapDrawable.draw(canvas);
        }
    }

    public final void h0(Rect rect) {
        if (rect != null) {
            this.L0 = rect.left;
            this.M0 = rect.top;
            this.N0 = rect.width();
            this.O0 = rect.height();
        }
    }

    public final void i(Canvas canvas, Drawable drawable, int i, BitmapShader bitmapShader, int i2, int i3) {
        if (this.f1 == 0) {
            float f = this.t1;
            if (f != 0.0f) {
                float f2 = f - 0.10666667f;
                this.t1 = f2;
                if (f2 < 0.0f) {
                    this.t1 = 0.0f;
                }
                invalidate();
            }
        }
        int i4 = this.f1;
        if (i4 != 0) {
            this.t1 = 1.0f;
            this.u1 = i4;
        }
        float f3 = this.t1;
        if (f3 != 0.0f && f3 != 1.0f) {
            j(canvas, drawable, i, bitmapShader, i2, i3, i4);
            j(canvas, drawable, (int) (i * this.t1), bitmapShader, i2, i3, this.u1);
            return;
        }
        j(canvas, drawable, i, bitmapShader, i2, i3, i4);
    }

    public final void i0(RectF rectF) {
        if (rectF != null) {
            this.L0 = rectF.left;
            this.M0 = rectF.top;
            this.N0 = rectF.width();
            this.O0 = rectF.height();
        }
    }

    public void invalidate() {
        View view = this.e;
        if (view == null) {
            return;
        }
        if (this.K0) {
            view.invalidate();
            return;
        }
        float f = this.L0;
        float f2 = this.M0;
        view.invalidate((int) f, (int) f2, (int) (f + this.N0), (int) (f2 + this.O0));
    }

    public final void j(android.graphics.Canvas r38, android.graphics.drawable.Drawable r39, int r40, android.graphics.BitmapShader r41, int r42, int r43, int r44) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.ImageReceiver.j(android.graphics.Canvas, android.graphics.drawable.Drawable, int, android.graphics.BitmapShader, int, int, int):void");
    }

    public final void j0(int i) {
        this.N0 = i;
    }

    public final qm k() {
        Drawable drawable = this.k0;
        if (drawable instanceof qm) {
            return (qm) drawable;
        }
        Drawable drawable2 = this.T;
        if (drawable2 instanceof qm) {
            return (qm) drawable2;
        }
        Drawable drawable3 = this.b0;
        if (drawable3 instanceof qm) {
            return (qm) drawable3;
        }
        Drawable drawable4 = this.n0;
        if (drawable4 instanceof qm) {
            return (qm) drawable4;
        }
        return null;
    }

    public final void k0(int i) {
        this.x = i;
        if (this.x1) {
            this.E = xw7.e().p & (~this.x);
        }
    }

    public final fn l() {
        Drawable drawable = this.k0;
        if (drawable instanceof fn) {
            return (fn) drawable;
        }
        Drawable drawable2 = this.T;
        if (drawable2 instanceof fn) {
            return (fn) drawable2;
        }
        Drawable drawable3 = this.b0;
        if (drawable3 instanceof fn) {
            return (fn) drawable3;
        }
        Drawable drawable4 = this.n0;
        if (drawable4 instanceof fn) {
            return (fn) drawable4;
        }
        return null;
    }

    public final void l0(long j, long j2) {
        this.q1 = j;
        this.r1 = j2;
        Drawable drawable = this.k0;
        if (drawable instanceof fn) {
            ((fn) drawable).C(j, j2);
        }
    }

    public final Bitmap m() {
        cd9 x = x();
        if (x != null && x.q()) {
            if (x.R != null) {
                return x.R;
            }
            if (x.S == null) {
                return null;
            }
            return x.S;
        }
        fn l = l();
        if (l != null && l.s()) {
            return l.m();
        }
        Drawable drawable = this.k0;
        if ((drawable instanceof BitmapDrawable) && !(drawable instanceof fn) && !(drawable instanceof cd9)) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Drawable drawable2 = this.T;
        if ((drawable2 instanceof BitmapDrawable) && !(drawable2 instanceof fn) && !(drawable instanceof cd9)) {
            return ((BitmapDrawable) drawable2).getBitmap();
        }
        Drawable drawable3 = this.b0;
        if ((drawable3 instanceof BitmapDrawable) && !(drawable3 instanceof fn) && !(drawable instanceof cd9)) {
            return ((BitmapDrawable) drawable3).getBitmap();
        }
        Drawable drawable4 = this.n0;
        if (!(drawable4 instanceof BitmapDrawable)) {
            return null;
        }
        return ((BitmapDrawable) drawable4).getBitmap();
    }

    public final void m0(int i, int i2, boolean z) {
        while (i < 0) {
            i += 360;
        }
        while (i > 360) {
            i -= 360;
        }
        this.e0 = i;
        this.V = i;
        this.f0 = i2;
        this.W = i2;
        this.g1 = z;
    }

    public final int n() {
        fn l = l();
        if (l != null) {
            int i = this.V;
            if (i % 360 != 0 && i % 360 != 180) {
                return l.getIntrinsicWidth();
            }
            return l.getIntrinsicHeight();
        }
        cd9 x = x();
        if (x != null) {
            return x.c;
        }
        Bitmap m = m();
        if (m == null) {
            Drawable drawable = this.n0;
            if (drawable != null) {
                return drawable.getIntrinsicHeight();
            }
            return 1;
        }
        int i2 = this.V;
        if (i2 % 360 != 0 && i2 % 360 != 180) {
            return m.getWidth();
        }
        return m.getHeight();
    }

    public final void n0(View view) {
        this.e = view;
        fn l = l();
        if (l != null && this.x1) {
            View view2 = this.e;
            if (l.q0 == null) {
                l.q0 = new WeakReference(view2);
            }
        }
    }

    public final defpackage.iu5 o() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.ImageReceiver.o():iu5");
    }

    public final void o0(int i) {
        q0(new int[]{i, i, i, i});
    }

    public final int p() {
        fn l = l();
        if (l != null) {
            int i = this.V;
            if (i % 360 != 0 && i % 360 != 180) {
                return l.getIntrinsicHeight();
            }
            return l.getIntrinsicWidth();
        }
        cd9 x = x();
        if (x != null) {
            return x.b;
        }
        Bitmap m = m();
        if (m == null) {
            Drawable drawable = this.n0;
            if (drawable != null) {
                return drawable.getIntrinsicWidth();
            }
            return 1;
        }
        int i2 = this.V;
        if (i2 % 360 != 0 && i2 % 360 != 180) {
            return m.getHeight();
        }
        return m.getWidth();
    }

    public final void p0(int i, int i2, int i3, int i4) {
        q0(new int[]{i, i2, i3, i4});
    }

    public final float q() {
        return (this.N0 / 2.0f) + this.L0;
    }

    public void q0(int[] iArr) {
        int i = iArr[0];
        this.Y0 = true;
        int i2 = 0;
        boolean z = false;
        while (true) {
            int[] iArr2 = this.X0;
            if (i2 >= iArr2.length) {
                break;
            }
            int i3 = iArr2[i2];
            int i4 = iArr[i2];
            if (i3 != i4) {
                z = true;
            }
            if (i != i4) {
                this.Y0 = false;
            }
            iArr2[i2] = i4;
            i2++;
        }
        if (z) {
            Drawable drawable = this.T;
            if (drawable != null && this.U == null) {
                w0(drawable);
            }
            Drawable drawable2 = this.k0;
            if (drawable2 != null && this.l0 == null) {
                w0(drawable2);
            }
            Drawable drawable3 = this.b0;
            if (drawable3 != null) {
                w0(drawable3);
            }
            Drawable drawable4 = this.n0;
            if (drawable4 != null) {
                w0(drawable4);
            }
        }
    }

    public final float r() {
        return (this.O0 / 2.0f) + this.M0;
    }

    public final void r0() {
        if (!this.W0) {
            this.W0 = true;
            Drawable drawable = this.T;
            if (drawable != null && this.U == null) {
                w0(drawable);
            }
            Drawable drawable2 = this.k0;
            if (drawable2 != null && this.l0 == null) {
                w0(drawable2);
            }
            Drawable drawable3 = this.b0;
            if (drawable3 != null) {
                w0(drawable3);
            }
            Drawable drawable4 = this.n0;
            if (drawable4 != null) {
                w0(drawable4);
            }
        }
    }

    public final Drawable s() {
        Drawable drawable = this.k0;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = this.T;
        if (drawable2 != null) {
            return drawable2;
        }
        Drawable drawable3 = this.b0;
        if (drawable3 != null) {
            return drawable3;
        }
        Drawable drawable4 = this.n0;
        if (drawable4 != null) {
            return drawable4;
        }
        return null;
    }

    public final void s0(Drawable drawable) {
        jz jzVar;
        Drawable drawable2 = this.n0;
        if (drawable != drawable2) {
            if (drawable2 instanceof jz) {
                if (!drawable2.equals(drawable)) {
                    jzVar = (jz) this.n0;
                } else {
                    return;
                }
            } else {
                jzVar = null;
            }
            this.n0 = drawable;
            if (this.x1 && (drawable instanceof jz)) {
                ((jz) drawable).c(this);
            }
            if (this.x1 && jzVar != null) {
                jzVar.b(this);
            }
        }
    }

    public void setAlpha(float f) {
        this.e1 = f;
    }

    public final iu5 t() {
        String str;
        Drawable drawable = this.k0;
        if ((drawable instanceof BitmapDrawable) && !(drawable instanceof fn) && !(drawable instanceof cd9)) {
            str = this.i0;
        } else {
            Drawable drawable2 = this.T;
            if ((drawable2 instanceof BitmapDrawable) && !(drawable2 instanceof fn) && !(drawable instanceof cd9)) {
                str = this.R;
            } else {
                drawable2 = this.b0;
                if ((drawable2 instanceof BitmapDrawable) && !(drawable2 instanceof fn) && !(drawable instanceof cd9)) {
                    str = this.Z;
                } else {
                    drawable = this.n0;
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
            fu5.z().D(obj.a);
        }
        return obj;
    }

    public final void t0(boolean z, boolean z2) {
        if (this.R0 != z) {
            this.R0 = z;
            if (z2) {
                invalidate();
                i69 i69Var = this.E1;
                if (i69Var != null) {
                    i69Var.run();
                }
            }
        }
    }

    public final float u() {
        float width;
        float height;
        int i = this.V % 180;
        RectF rectF = this.Q0;
        if (i != 0) {
            width = rectF.height();
            height = rectF.width();
        } else {
            width = rectF.width();
            height = rectF.height();
        }
        return width / height;
    }

    public final void u0(boolean z) {
        fn l = l();
        if (l != null) {
            boolean z2 = this.w0;
            if (!l.o0) {
                l.u0 = z2;
            }
            l.start();
            return;
        }
        cd9 x = x();
        if (x != null && !x.j0) {
            x.D(z);
        }
    }

    public final float v() {
        return this.L0 + this.N0;
    }

    public final void v0() {
        fn l = l();
        if (l != null) {
            l.stop();
            return;
        }
        cd9 x = x();
        if (x != null) {
            x.stop();
        }
    }

    public final float w() {
        return this.M0 + this.O0;
    }

    public final void w0(Drawable drawable) {
        if (drawable != null) {
            int[] y = y();
            boolean z = false;
            if (drawable instanceof tl2) {
                tl2 tl2Var = (tl2) drawable;
                float f = y[0];
                float f2 = y[1];
                float f3 = y[2];
                float f4 = y[3];
                float[] fArr = tl2Var.f;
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
                tl2Var.e = z;
                tl2Var.a();
            } else if (!(drawable instanceof BitmapDrawable) && !(drawable instanceof ad0)) {
                P(drawable, null);
            } else if (drawable instanceof ad0) {
                ((ad0) drawable).r = y[0];
            } else {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                if (!(bitmapDrawable instanceof cd9)) {
                    if (bitmapDrawable instanceof fn) {
                        ((fn) drawable).B(y);
                    } else if (bitmapDrawable.getBitmap() != null && !bitmapDrawable.getBitmap().isRecycled()) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        P(drawable, new BitmapShader(bitmap, tileMode, tileMode));
                    }
                }
            }
        }
    }

    public final cd9 x() {
        Drawable drawable = this.k0;
        if (drawable instanceof cd9) {
            return (cd9) drawable;
        }
        Drawable drawable2 = this.T;
        if (drawable2 instanceof cd9) {
            return (cd9) drawable2;
        }
        Drawable drawable3 = this.b0;
        if (drawable3 instanceof cd9) {
            return (cd9) drawable3;
        }
        Drawable drawable4 = this.n0;
        if (drawable4 instanceof cd9) {
            return (cd9) drawable4;
        }
        return null;
    }

    public final int[] y() {
        if (!this.W0) {
            return null;
        }
        return this.X0;
    }

    public final int z(int i) {
        if (i == 1) {
            return this.a0;
        }
        if (i == 3) {
            return this.j0;
        }
        return this.S;
    }
}
