package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextUtils;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import j$.util.Comparator$CC;
import j$.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class y1g extends View {
    public static final int M1 = 0;
    public float A0;
    public wj5 A1;
    public float B0;
    public wj5 B1;
    public float C0;
    public final ne C1;
    public float D0;
    public final gc D1;
    public float E0;
    public final q1g E1;
    public float F0;
    public final q1g F1;
    public float G0;
    public long G1;
    public final Paint H;
    public float H0;
    public boolean H1;
    public final RectF I;
    public float I0;
    public final o6a I1;
    public final Paint J;
    public float J0;
    public final RectF J1;
    public final Paint K;
    public float K0;
    public final Paint K1;
    public final RectF L;
    public float L0;
    public final Rect L1;
    private final Path M;
    public float M0;
    public final float[] N;
    public float N0;
    public final int[] O;
    public byte O0;
    public final t1g P;
    public boolean P0;
    public final t1g Q;
    public long Q0;
    public final w1g R;
    public long R0;
    public final w1g S;
    public VelocityTracker S0;
    public final w1g T;
    public String T0;
    public final w1g U;
    public String U0;
    public final w1g V;
    public long V0;
    public final ArrayList W;
    public x1g W0;
    public x1g X0;
    public float Y0;
    public float Z0;
    public final e a;
    private final Path a0;
    public float a1;
    public final boolean b;
    public final Paint b0;
    public boolean b1;
    public final i0g c;
    public final LinearGradient c0;
    public float c1;
    public final xc9 d;
    public final Matrix d0;
    public float d1;
    public final SharedPreferences e;
    public float e0;
    public boolean e1;
    public final LinkedHashMap f;
    public float f0;
    public oud f1;
    public final w1g g0;
    public String g1;
    public final ArrayList h;
    public final Paint h0;
    public boolean h1;
    public final a79 i0;
    public boolean i1;
    public boolean j0;
    public int j1;
    public x1g k0;
    public final q1g k1;
    public x1g l0;
    public boolean l1;
    public boolean m0;
    public boolean m1;
    public final ArrayList n;
    public final Paint n0;
    public boolean n1;
    public final Paint o0;
    public x1g o1;
    public final Paint p0;
    public o1g p1;
    public boolean q0;
    public float[] q1;
    public final Matrix r;
    public boolean r0;
    public float r1;
    public final Matrix s;
    public boolean s0;
    public final float[] s1;
    public boolean t0;
    public final w1g t1;
    public boolean u0;
    public final w1g u1;
    public boolean v0;
    public final Paint v1;
    public final Matrix w;
    public boolean w0;
    public final Paint w1;
    public final Matrix x;
    public boolean x0;
    public final Matrix x1;
    public final Paint y;
    public boolean y0;
    private final Path y1;
    public int z0;
    public final RectF z1;

    public y1g(e eVar, i0g i0gVar, xc9 xc9Var, oud oudVar) {
        super(eVar.getContext());
        SharedPreferences sharedPreferences;
        this.f = new LinkedHashMap();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new Matrix();
        this.s = new Matrix();
        this.w = new Matrix();
        this.x = new Matrix();
        this.y = new Paint(3);
        this.H = new Paint(3);
        this.I = new RectF();
        Paint paint = new Paint(1);
        this.J = paint;
        Paint paint2 = new Paint(1);
        this.K = paint2;
        this.L = new RectF();
        this.M = new Path();
        this.N = new float[450];
        this.O = new int[225];
        this.R = new w1g(0.0f, 260.0f, 0.78f);
        this.S = new w1g(0.0f, 420.0f, 0.72f);
        this.T = new w1g(1.0f, 420.0f, 0.38f);
        this.U = new w1g(0.0f, 170.0f, 0.42f);
        this.V = new w1g(0.0f, 170.0f, 0.42f);
        this.W = new ArrayList();
        this.a0 = new Path();
        Paint paint3 = new Paint(1);
        this.b0 = paint3;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, 16777215, 352321535, 16777215, 16777215}, new float[]{0.0f, 0.36f, 0.5f, 0.64f, 1.0f}, Shader.TileMode.CLAMP);
        this.c0 = linearGradient;
        this.d0 = new Matrix();
        this.g0 = new w1g(0.0f, 120.0f, 1.0f);
        this.h0 = new Paint(1);
        this.n0 = new Paint(1);
        this.o0 = new Paint(1);
        this.p0 = new Paint(1);
        this.Y0 = 1.0f;
        this.Z0 = 0.5f;
        this.a1 = 0.5f;
        this.k1 = new q1g(this, (byte) 1);
        this.s1 = new float[3];
        this.t1 = new w1g(0.0f, 260.0f, 1.0f);
        this.u1 = new w1g(0.0f, 220.0f, 1.0f);
        Paint paint4 = new Paint(1);
        this.v1 = paint4;
        Paint paint5 = new Paint(1);
        this.w1 = paint5;
        this.x1 = new Matrix();
        this.y1 = new Path();
        this.z1 = new RectF();
        this.C1 = new ne(this, (byte) 3);
        this.D1 = new gc(this, (byte) 15);
        this.E1 = new q1g(this, (byte) 2);
        this.F1 = new q1g(this, (byte) 3);
        this.I1 = new o6a(this, (byte) 24);
        this.J1 = new RectF();
        Paint paint6 = new Paint(1);
        this.K1 = paint6;
        paint6.setColor(-16777216);
        paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.L1 = new Rect();
        this.a = eVar;
        boolean z = oudVar != null;
        this.b = z;
        a79 a79Var = new a79(2131624373, pm.M(42.0f), pm.M(42.0f), true, null);
        this.i0 = a79Var;
        a79Var.N(this);
        this.c = i0gVar;
        this.d = xc9Var;
        paint3.setShader(linearGradient);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        if (z) {
            sharedPreferences = null;
        } else {
            sharedPreferences = getContext().getSharedPreferences("wallet_card_stickers_" + eVar.getCurrentAccount() + "_" + c.F(eVar.getCurrentAccount()).A(), 0);
        }
        this.e = sharedPreferences;
        this.T0 = z ? null : sharedPreferences.getString("style", null);
        this.l1 = (z || gg7.g1().getBoolean("walletcardstickerhint", false)) ? false : true;
        Paint.Style style = Paint.Style.STROKE;
        paint4.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint4.setStrokeCap(cap);
        paint4.setStrokeJoin(Paint.Join.ROUND);
        paint5.setColor(-1);
        setImportantForAccessibility(2);
        setTranslationZ(pm.M(24.0f));
        paint.setStyle(style);
        paint.setStrokeCap(cap);
        paint2.setTypeface(pm.o());
        t1g t1gVar = new t1g(this, getContext(), (byte) 0);
        this.Q = t1gVar;
        t1g t1gVar2 = new t1g(this, getContext(), (byte) 1);
        this.P = t1gVar2;
        t1gVar.setTag(c0g.r0);
        i0gVar.getFrontFace().addView(t1gVar, 0, g2i.c(-1.0f, -1));
        i0gVar.getFrontFace().addView(t1gVar2, i0gVar.getStickerLayerIndex(), g2i.c(-1.0f, -1));
        if (z) {
            t1gVar2.addOnLayoutChangeListener(new ml1(this, (byte) 14));
            d(oudVar);
            return;
        }
        int currentAccount = eVar.getCurrentAccount();
        gg7 w1 = gg7.w1(currentAccount);
        long e = zhf.h(currentAccount).e();
        t8d c2 = w1.c2(e);
        if (c2 != null) {
            this.G1 = SystemClock.elapsedRealtime();
            oud oudVar2 = c2.wallet_card;
            d(oudVar2 == null ? new oud() : oudVar2);
            return;
        }
        w1.i3(w1.b2(Long.valueOf(e)), 0, true, new qwf(this, (byte) 1));
    }

    public static boolean G(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int lastIndexOf = str.lastIndexOf(45);
        Set set = (Set) gg7.w1(i).r4.G0.g;
        if (set != null) {
            if (lastIndexOf > 0) {
                str = str.substring(0, lastIndexOf);
            }
            if (set.contains(str)) {
                return true;
            }
        }
        return false;
    }

    public static Path I(x1g x1gVar) {
        Bitmap bitmap;
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        if (x1gVar != null && x1gVar.F == null && (bitmap = x1gVar.u) != null) {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, 128, 128, true);
            int[] iArr = new int[16384];
            createScaledBitmap.getPixels(iArr, 0, 128, 0, 0, 128, 128);
            if (createScaledBitmap != x1gVar.u) {
                createScaledBitmap.recycle();
            }
            boolean[] zArr = new boolean[16384];
            int i4 = -1;
            for (int i5 = 0; i5 < 16384; i5++) {
                if ((iArr[i5] >>> 24) >= 110) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zArr[i5] = z2;
                if (i4 < 0 && z2) {
                    i4 = i5;
                }
            }
            if (i4 >= 0) {
                int i6 = 8;
                int[] iArr2 = {-1, -1, 0, 1, 1, 1, 0, -1};
                int[] iArr3 = {0, -1, -1, -1, 0, 1, 1, 1};
                int i7 = i4 % 128;
                int i8 = i4 / 128;
                int i9 = i7 - 1;
                float[] fArr = new float[512];
                int i10 = i8;
                int i11 = i10;
                int i12 = i7;
                int i13 = 0;
                int i14 = 0;
                while (true) {
                    if (i13 < 20000) {
                        int i15 = i14 << 1;
                        i = 0;
                        if (i15 + 2 > fArr.length) {
                            fArr = Arrays.copyOf(fArr, fArr.length << 1);
                        }
                        fArr[i15] = i12 + 0.5f;
                        fArr[i15 + 1] = i10 + 0.5f;
                        i14++;
                        int i16 = 0;
                        while (i16 < i6 && (iArr2[i16] != i9 - i12 || iArr3[i16] != i11 - i10)) {
                            i16++;
                        }
                        int i17 = 1;
                        while (true) {
                            if (i17 <= i6) {
                                int i18 = (i16 + i17) % i6;
                                i2 = i6;
                                int i19 = i12 + iArr2[i18];
                                int i20 = i16;
                                int i21 = i10 + iArr3[i18];
                                if (i19 >= 0 && i21 >= 0) {
                                    i3 = i17;
                                    if (i19 < 128 && i21 < 128 && zArr[(i21 << 7) + i19]) {
                                        int i22 = (i18 + 7) % 8;
                                        i11 = i10 + iArr3[i22];
                                        i10 = i21;
                                        i9 = i12 + iArr2[i22];
                                        i12 = i19;
                                        z = true;
                                        break;
                                    }
                                } else {
                                    i3 = i17;
                                }
                                i17 = i3 + 1;
                                i6 = i2;
                                i16 = i20;
                            } else {
                                i2 = i6;
                                z = false;
                                break;
                            }
                        }
                        if (!z || (i12 == i7 && i10 == i8)) {
                            break;
                        }
                        i13++;
                        i6 = i2;
                    } else {
                        i = 0;
                        break;
                    }
                }
                int i23 = (i14 + 1) / 2;
                if (i23 >= 3) {
                    float[] fArr2 = new float[i23 << 1];
                    for (int i24 = i; i24 < i14; i24 += 2) {
                        float f = 0.0f;
                        float f2 = 0.0f;
                        for (int i25 = -3; i25 <= 3; i25++) {
                            int i26 = ((((i24 + i25) % i14) + i14) % i14) << 1;
                            f += fArr[i26];
                            f2 += fArr[i26 + 1];
                        }
                        fArr2[i24] = ((f / 7.0f) / 128.0f) - 0.5f;
                        fArr2[i24 + 1] = ((f2 / 7.0f) / 128.0f) - 0.5f;
                    }
                    Path path = new Path();
                    path.moveTo((fArr2[i] + fArr2[2]) / 2.0f, (fArr2[1] + fArr2[3]) / 2.0f);
                    int i27 = 1;
                    while (i27 <= i23) {
                        int i28 = i27 % i23;
                        i27++;
                        int i29 = i28 << 1;
                        float f3 = fArr2[i29];
                        float f4 = fArr2[i29 + 1];
                        int i30 = (i27 % i23) << 1;
                        path.quadTo(f3, f4, (fArr2[i30] + f3) / 2.0f, (fArr2[i30 + 1] + f4) / 2.0f);
                    }
                    path.close();
                    x1gVar.F = path;
                    return path;
                }
                return null;
            }
            return null;
        } else if (x1gVar == null) {
            return null;
        } else {
            return x1gVar.F;
        }
    }

    public static void K(wj5 wj5Var, float f, float f2) {
        o(wj5Var, 3);
        wj5Var.q(0.0f, f - wj5Var.getPaddingLeft());
        wj5Var.setTranslationY(f2 - wj5Var.getLayoutParams().height);
        wj5Var.invalidate();
    }

    public static double O(float f) {
        return Math.round(f * 100.0f) / 100.0d;
    }

    public static String U(oud oudVar) {
        String str;
        StringBuilder sb = new StringBuilder();
        ArrayList<pud> arrayList = oudVar.stickers;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                pud pudVar = arrayList.get(i);
                i++;
                pud pudVar2 = pudVar;
                wud wudVar = pudVar2.nft;
                if (wudVar != null) {
                    sb.append(wudVar.address);
                    sb.append(':');
                    sb.append(z(pudVar2.coordinates));
                    sb.append(';');
                }
            }
        }
        sb.append("bg:");
        wud wudVar2 = oudVar.bg_nft_item;
        if (wudVar2 == null) {
            str = null;
        } else {
            str = wudVar2.address;
        }
        sb.append(str);
        return sb.toString();
    }

    public static boolean b(x1g x1gVar) {
        wud wudVar;
        if (x1gVar != null && (wudVar = x1gVar.b) != null && wudVar.gift != null) {
            return true;
        }
        return false;
    }

    public static float c(float f) {
        float f2 = f % 360.0f;
        if (f2 > 180.0f) {
            f2 -= 360.0f;
        }
        if (f2 < -180.0f) {
            return f2 + 360.0f;
        }
        return f2;
    }

    public static void g0(int i, oud oudVar) {
        t8d c2 = gg7.w1(i).c2(zhf.h(i).e());
        if (c2 == null) {
            return;
        }
        c2.wallet_card = oudVar;
        wi7.c0(i).r2(c2, false);
    }

    public static float n(RectF rectF, RectF rectF2) {
        float min = Math.min(rectF.right, rectF2.right) - Math.max(rectF.left, rectF2.left);
        float min2 = Math.min(rectF.bottom, rectF2.bottom) - Math.max(rectF.top, rectF2.top);
        if (min <= 0.0f || min2 <= 0.0f || rectF2.width() <= 0.0f || rectF2.height() <= 0.0f) {
            return 0.0f;
        }
        return Utilities.l(((min * min2) / (rectF2.height() * rectF2.width())) * 4.0f);
    }

    public static void o(wj5 wj5Var, int i) {
        if ((wj5Var.getTag() instanceof Integer) && ((Integer) wj5Var.getTag()).intValue() == i) {
            return;
        }
        wj5Var.setTag(Integer.valueOf(i));
        wj5Var.a = i;
        wj5Var.q(1.0f, 0.0f);
    }

    public static float v(float f, float f2, float f3) {
        float l = Utilities.l((f - f2) / (f3 - f2));
        return loa.B(l, 2.0f, 3.0f, l * l);
    }

    public static String z(s9c s9cVar) {
        if (s9cVar == null) {
            return "";
        }
        return String.format(Locale.US, "%.2f,%.2f,%.2f,%.2f", Double.valueOf(s9cVar.x), Double.valueOf(s9cVar.y), Double.valueOf(s9cVar.w), Double.valueOf(s9cVar.rotation % 360.0d));
    }

    public final boolean A(o1g o1gVar) {
        if (o1gVar.isShown()) {
            Rect rect = this.L1;
            if (o1gVar.getGlobalVisibleRect(rect) && rect.width() >= o1gVar.getWidth() - 1 && rect.height() >= o1gVar.getHeight() - 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean B() {
        i0g i0gVar = this.c;
        this.c1 = i0gVar.getFrontFace().getWidth();
        float height = i0gVar.getFrontFace().getHeight();
        this.d1 = height;
        if (this.c1 > 0.0f && height > 0.0f) {
            Matrix matrix = this.r;
            if (i0gVar.g(this, matrix) && matrix.invert(this.s)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final wj5 C(int i, boolean z) {
        float f;
        wj5 wj5Var = new wj5(getContext(), 3);
        wj5Var.r(true);
        if (z) {
            f = 15.0f;
        } else {
            f = 11.0f;
        }
        wj5Var.o(11.0f, 6.0f, f, 7.0f);
        wj5Var.j(z);
        wj5Var.O = Layout.Alignment.ALIGN_NORMAL;
        wj5Var.s(12.0f);
        wj5Var.d = -1L;
        String M0 = rf6.M0(i, null);
        wj5Var.h = wj5.a(M0, wj5Var.getTextPaint());
        wj5Var.v(M0);
        wj5Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        wj5Var.setTranslationZ(getTranslationZ() + 1.0f);
        ((ViewGroup) getParent()).addView(wj5Var, g2i.e(-1, 150, 48));
        return wj5Var;
    }

    public final boolean D() {
        Path I;
        if (this.q1 == null) {
            I = null;
        } else {
            I = I(this.o1);
        }
        if (I == null) {
            return false;
        }
        float V = V() * this.q1[2];
        Matrix matrix = this.x1;
        matrix.setScale(V, V);
        float[] fArr = this.q1;
        matrix.postTranslate(fArr[0], fArr[1]);
        I.transform(matrix, this.y1);
        return true;
    }

    public final float[] E(float f) {
        float[] fArr = this.s1;
        fArr[0] = (v(f, 0.45f, 0.82f) - v(f, 1.3f, 1.72f)) * 0.9f;
        fArr[1] = (((float) Math.sin(Utilities.l((f - 0.92f) / 0.26f) * 3.141592653589793d)) * 0.035f) + (v(f, 0.6f, 0.92f) - v(f, 1.18f, 1.46f));
        fArr[2] = v(f, 1.58f, 1.7f) - v(f, 1.7f, 1.92f);
        return fArr;
    }

    public final void F(x1g x1gVar) {
        float f;
        float f2;
        float f3;
        float f4;
        x1gVar.J = 0L;
        w1g w1gVar = x1gVar.h;
        w1g w1gVar2 = x1gVar.f;
        w1g w1gVar3 = x1gVar.e;
        if (x1gVar.a.equals(this.T0)) {
            l();
        }
        if (x1gVar.b()) {
            float[] M = M(w1gVar3.a, w1gVar2.a);
            w1gVar3.a(M[0]);
            w1gVar2.a(M[1]);
        }
        x1gVar.H = (byte) 4;
        x1gVar.W = 0.0f;
        x1gVar.X = w1gVar3.a;
        x1gVar.Y = w1gVar2.a;
        x1gVar.Z = x1gVar.g.a * w1gVar.a;
        x1gVar.a0 = x1gVar.i.a;
        if (this.A0 > pm.M(650.0f)) {
            f = 0.32f;
        } else {
            f = 0.44f;
        }
        x1gVar.b0 = f;
        this.A0 = 0.0f;
        o1g j = j(x1gVar);
        if (j != null) {
            j.animate().cancel();
            j.o();
            f2 = j.getScaleX();
        } else {
            f2 = 1.0f;
        }
        x1gVar.c0 = f2;
        RectF b0 = b0(x1gVar);
        if (b0 != null) {
            float centerX = b0.centerX() - x1gVar.X;
            float centerY = b0.centerY() - x1gVar.Y;
            float hypot = (float) Math.hypot(centerX, centerY);
            if (hypot > pm.M(6.0f)) {
                f3 = centerX / hypot;
            } else {
                f3 = 0.0f;
            }
            x1gVar.U = f3;
            if (hypot > pm.M(6.0f)) {
                f4 = centerY / hypot;
            } else {
                f4 = 1.0f;
            }
            x1gVar.V = f4;
        }
        x1gVar.l.a(0.0f);
        w1gVar.a(1.0f);
        long j2 = this.R0 + 1;
        this.R0 = j2;
        x1gVar.I = j2;
        P();
        h0();
    }

    public final ArrayList H() {
        ArrayList arrayList = new ArrayList(this.f.values());
        List.EL.sort(arrayList, Comparator$CC.comparingLong(new sf((byte) 5)));
        return arrayList;
    }

    public final void J(x1g x1gVar, float[] fArr, float[] fArr2, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        long j = x1gVar.J;
        w1g w1gVar = x1gVar.o;
        w1g w1gVar2 = x1gVar.n;
        if (j == 0) {
            long j2 = this.V0 + 1;
            this.V0 = j2;
            x1gVar.J = j2;
            ArrayList arrayList = new ArrayList();
            for (x1g x1gVar2 : this.f.values()) {
                if (x1gVar2 != x1gVar && x1gVar2.b()) {
                    arrayList.add(x1gVar2);
                }
            }
            if (arrayList.size() >= 10) {
                List.EL.sort(arrayList, Comparator$CC.comparingLong(new sf((byte) 6)));
                for (int i = 0; i <= arrayList.size() - 10; i++) {
                    x1g x1gVar3 = (x1g) arrayList.get(i);
                    if (this.d.D()) {
                        F(x1gVar3);
                    } else {
                        W(x1gVar3);
                    }
                }
                k();
            }
        }
        x1gVar.H = (byte) 1;
        x1gVar.Q = false;
        x1gVar.M = false;
        x1gVar.L = false;
        x1gVar.P = z;
        x1gVar.O = z;
        long j3 = this.R0 + 1;
        this.R0 = j3;
        x1gVar.I = j3;
        w1gVar2.a(0.0f);
        w1gVar.a(0.0f);
        w1g w1gVar3 = x1gVar.e;
        float f5 = 500.0f;
        float f6 = 0.82f;
        float f7 = 150.0f;
        float f8 = 1.0f;
        if (z) {
            f2 = 0.82f;
            f = 150.0f;
        } else {
            f = 500.0f;
            f2 = 1.0f;
        }
        w1gVar3.d = f;
        w1gVar3.e = f2;
        w1gVar3.a(fArr[0]);
        w1gVar3.b = fArr2[0];
        w1g w1gVar4 = x1gVar.f;
        if (z) {
            f5 = 150.0f;
        } else {
            f6 = 1.0f;
        }
        w1gVar4.d = f5;
        w1gVar4.e = f6;
        w1gVar4.a(fArr[1]);
        float f9 = fArr2[1];
        w1gVar4.b = f9;
        x1gVar.h.b = fArr2[2];
        w1g w1gVar5 = x1gVar.g;
        w1gVar5.d = 300.0f;
        w1gVar5.e = 0.5f;
        w1gVar5.b = 1.0f;
        w1g w1gVar6 = x1gVar.j;
        if (z) {
            f7 = 110.0f;
        }
        w1gVar6.d = f7;
        w1gVar6.e = 0.9f;
        w1gVar6.b = 0.0f;
        x1gVar.m.b = 1.0f;
        x1gVar.l.b = 0.0f;
        float f10 = fArr2[0] - fArr[0];
        float f11 = f9 - fArr[1];
        float max = Math.max(1.0f, (float) Math.hypot(f10, f11));
        if (max > pm.M(6.0f)) {
            f3 = f10 / max;
        } else {
            f3 = 0.0f;
        }
        x1gVar.U = f3;
        if (max > pm.M(6.0f)) {
            f4 = f11 / max;
        } else {
            f4 = 1.0f;
        }
        x1gVar.V = f4;
        w1g w1gVar7 = x1gVar.k;
        w1gVar7.a(0.9f);
        w1gVar7.b = 0.0f;
        if (z) {
            float min = Math.min(pm.M(110.0f), 0.32f * max);
            if (f10 >= 0.0f) {
                f8 = -1.0f;
            }
            w1gVar2.a(0.0f);
            w1gVar2.c = ((-f11) / max) * min * f8 * 20.0f;
            w1gVar.a(0.0f);
            w1gVar.c = loa.B(min, 0.5f, (f10 / max) * min * f8, 20.0f);
        }
        P();
        h0();
    }

    public final void L(x1g x1gVar, s9c s9cVar, boolean z) {
        x1gVar.h.a((float) (s9cVar.w / 23.100000381469727d));
        x1gVar.i.a(c((float) s9cVar.rotation));
        x1gVar.N = z;
        x1gVar.e.a((((float) s9cVar.x) / 100.0f) * this.c1);
        x1gVar.f.a((((float) s9cVar.y) / 100.0f) * this.d1);
        x1gVar.g.a(1.0f);
        x1gVar.j.a(0.0f);
        x1gVar.k.a(0.0f);
        x1gVar.n.a(0.0f);
        x1gVar.o.a(0.0f);
        x1gVar.l.a(0.0f);
        x1gVar.H = (byte) 2;
        long j = this.R0 + 1;
        this.R0 = j;
        x1gVar.I = j;
        x1gVar.m.a(1.0f);
        if (x1gVar.J == 0) {
            long j2 = this.V0 + 1;
            this.V0 = j2;
            x1gVar.J = j2;
        }
        if (x1gVar.a.equals(this.T0)) {
            this.X0 = x1gVar;
            this.W0 = x1gVar;
            this.Y0 = 1.0f;
            e();
        }
    }

    public final float[] M(float f, float f2) {
        float[] fArr = {f, f2};
        this.r.mapPoints(fArr);
        return fArr;
    }

    public final void N(x1g x1gVar, float f, float f2) {
        float A;
        w1g w1gVar = x1gVar.e;
        w1g w1gVar2 = x1gVar.h;
        float[] M = M(w1gVar.a, x1gVar.f.a);
        boolean z = false;
        float u = Utilities.u(f, f2, M[0], M[1]);
        if (Float.isNaN(this.I0)) {
            this.I0 = u;
            this.J0 = w1gVar2.b;
        }
        if (Math.abs(u - this.I0) > pm.M(5.0f)) {
            w1g w1gVar3 = x1gVar.q;
            w1gVar3.d = 700.0f;
            w1gVar3.e = 1.0f;
            w1gVar3.b = 1.0f;
        }
        float M2 = pm.M(32.0f) / V();
        boolean z2 = this.m0;
        float f3 = this.J0;
        float f4 = this.I0;
        if (z2) {
            A = (f3 * u) / Math.max(1.0f, f4);
        } else {
            A = of4.A(1.21f, M2, (u - f4) / pm.M(110.0f), f3);
        }
        w1gVar2.d = 900.0f;
        w1gVar2.e = 1.0f;
        w1gVar2.b = Math.max(M2, Math.min(1.21f, A));
        if (u < pm.M(14.0f)) {
            this.F0 = Float.NaN;
            return;
        }
        float degrees = (float) Math.toDegrees(Math.atan2(f2 - M[1], f - M[0]));
        if (!Float.isNaN(this.F0)) {
            this.G0 = c(degrees - this.F0) + this.G0;
        }
        this.F0 = degrees;
        float f5 = this.H0 + this.G0;
        float round = Math.round(f5 / 90.0f) * 90;
        if (Math.abs(f5 - round) < 5.0f) {
            z = true;
        }
        if (z && !this.P0) {
            performHapticFeedback(4);
        }
        this.P0 = z;
        w1g w1gVar4 = x1gVar.i;
        w1gVar4.d = 900.0f;
        w1gVar4.e = 0.95f;
        if (z) {
            f5 = round;
        }
        w1gVar4.b = f5;
    }

    public final void P() {
        if (!this.b && this.c1 > 0.0f && this.d1 > 0.0f) {
            SharedPreferences.Editor edit = this.e.edit();
            for (x1g x1gVar : this.f.values()) {
                boolean b = x1gVar.b();
                String str = x1gVar.a;
                if (b) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", x1gVar.e.b / this.c1);
                        jSONObject.put("y", x1gVar.f.b / this.d1);
                        jSONObject.put("r", x1gVar.i.b);
                        jSONObject.put("s", x1gVar.h.b);
                        jSONObject.put("q", x1gVar.N);
                        edit.putString(str, jSONObject.toString());
                    } catch (Exception unused) {
                    }
                } else {
                    edit.remove(str);
                }
            }
            String str2 = this.T0;
            if (str2 == null) {
                edit.remove("style");
            } else {
                edit.putString("style", str2);
            }
            edit.apply();
        }
    }

    public final float Q(x1g x1gVar) {
        return (((1.0f - (x1gVar.q.a * 0.9f)) * x1gVar.l.a * 0.04f) + 1.0f) * V() * x1gVar.g.a * x1gVar.h.a;
    }

    public final void R() {
        if (!this.h1 || this.j1 != 0) {
            return;
        }
        if (!this.e1 && (this.t0 || !B())) {
            pm.i3(this.k1, 1000L);
            return;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList H = H();
        int size = H.size();
        String str = null;
        int i = 0;
        while (i < size) {
            Object obj = H.get(i);
            i++;
            x1g x1gVar = (x1g) obj;
            boolean b = x1gVar.b();
            String str2 = x1gVar.a;
            if (b) {
                sb.append(str2);
                sb.append(':');
                sb.append(z(c0(x1gVar)));
                sb.append(';');
                if (str2.equals(this.T0) && m(x1gVar)) {
                    str = str2;
                }
            }
        }
        if (c50.k(sb, "bg:", str).equals(this.g1)) {
            this.h1 = false;
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.stickers = new ArrayList<>();
        ArrayList H2 = H();
        int size2 = H2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = H2.get(i2);
            i2++;
            x1g x1gVar2 = (x1g) obj2;
            boolean b2 = x1gVar2.b();
            String str3 = x1gVar2.a;
            if (b2) {
                ?? tLObject = new TLObject();
                tLObject.nft_address = str3;
                tLObject.coordinates = c0(x1gVar2);
                tLMethod.stickers.add(tLObject);
                if (str3.equals(this.T0) && m(x1gVar2)) {
                    tLMethod.bg_nft_address = str3;
                }
            }
        }
        this.h1 = false;
        int currentAccount = this.a.getCurrentAccount();
        oud oudVar = this.f1;
        oud oudVar2 = new oud();
        oud oudVar3 = this.f1;
        if (oudVar3 != null) {
            oudVar2.address = oudVar3.address;
            oudVar2.balance = oudVar3.balance;
            boolean hasFlag = TLObject.hasFlag(oudVar3.flags, 4);
            long j = this.f1.staked_balance;
            oudVar2.flags = TLObject.setFlag(oudVar2.flags, 4, hasFlag);
            long j2 = 0;
            if (!hasFlag) {
                j = 0;
            }
            oudVar2.staked_balance = j;
            boolean hasFlag2 = TLObject.hasFlag(this.f1.flags, 8);
            long j3 = this.f1.monthly_profit;
            oudVar2.flags = TLObject.setFlag(oudVar2.flags, 8, hasFlag2);
            if (hasFlag2) {
                j2 = j3;
            }
            oudVar2.monthly_profit = j2;
        }
        ArrayList<h8c> arrayList = tLMethod.stickers;
        int size3 = arrayList.size();
        int i3 = 0;
        while (i3 < size3) {
            h8c h8cVar = arrayList.get(i3);
            i3++;
            h8c h8cVar2 = h8cVar;
            x1g x1gVar3 = (x1g) this.f.get(h8cVar2.nft_address);
            if (x1gVar3 != null && x1gVar3.b != null) {
                ?? tLObject2 = new TLObject();
                tLObject2.nft = x1gVar3.b;
                tLObject2.coordinates = h8cVar2.coordinates;
                oudVar2.stickers.add(tLObject2);
                if (h8cVar2.nft_address.equals(tLMethod.bg_nft_address)) {
                    oudVar2.bg_nft_item = x1gVar3.b;
                }
            }
        }
        g0(currentAccount, oudVar2);
        this.j1 = ConnectionsManager.getInstance(currentAccount).sendRequestTyped(tLMethod, new mc((byte) 0), new jo1(this, currentAccount, oudVar, (byte) 5));
    }

    public final pud S(String str) {
        ArrayList<pud> arrayList;
        oud oudVar = this.f1;
        if (oudVar != null && (arrayList = oudVar.stickers) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                pud pudVar = arrayList.get(i);
                i++;
                pud pudVar2 = pudVar;
                wud wudVar = pudVar2.nft;
                if (wudVar != null && str.equals(wudVar.address)) {
                    return pudVar2;
                }
            }
        }
        return null;
    }

    public final void T(o1g o1gVar) {
        int i;
        int i2;
        removeCallbacks(this.E1);
        this.w0 = true;
        this.t0 = false;
        getParent().requestDisallowInterceptTouchEvent(false);
        VelocityTracker velocityTracker = this.S0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.S0 = null;
        }
        o1gVar.animate().cancel();
        o1gVar.n(o1gVar.getScaleX() * o1gVar.D0);
        o1gVar.setScaleX(1.0f);
        o1gVar.setScaleY(1.0f);
        o1gVar.m(1.0f, 150L, null);
        final x1g w = w(o1gVar.B0);
        String str = w.a;
        if (!b(w) && !w.b()) {
            this.w0 = false;
            return;
        }
        wx5 K = wx5.K(this.a, o1gVar);
        if (m(w) || str.equals(this.T0)) {
            if (str.equals(this.T0)) {
                i = 2131742508;
            } else {
                i = 2131742514;
            }
            K.b(2131232112, rf6.M0(i, null), new Runnable(this) {
                public final y1g b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    x1g x1gVar = w;
                    y1g y1gVar = this.b;
                    switch (b) {
                        case 0:
                            y1gVar.e0(x1gVar);
                            return;
                        default:
                            y1gVar.d0(x1gVar.b);
                            return;
                    }
                }
            }, false);
        }
        if (w.b()) {
            i2 = 2131742507;
        } else {
            i2 = 2131742515;
        }
        K.b(2131232397, rf6.M0(i2, null), new Runnable(this) {
            public final y1g b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                x1g x1gVar = w;
                y1g y1gVar = this.b;
                switch (b) {
                    case 0:
                        y1gVar.e0(x1gVar);
                        return;
                    default:
                        y1gVar.d0(x1gVar.b);
                        return;
                }
            }
        }, false);
        K.p = new q1g(this, (byte) 0);
        ((wzf) this.d.c).g1(K, o1gVar);
        performHapticFeedback(0);
    }

    public final float V() {
        return this.c1 * 0.231f;
    }

    public final void W(x1g x1gVar) {
        if (x1gVar.a.equals(this.T0)) {
            l();
        }
        x1gVar.N = false;
        g(x1gVar);
        o1g j = j(x1gVar);
        if (j != null) {
            j.setScaleX(0.93f);
            j.setScaleY(0.93f);
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
        }
        performHapticFeedback(3);
        P();
        h0();
    }

    public final void X(x1g x1gVar, float f, float f2) {
        boolean z;
        float[] fArr;
        boolean z2;
        this.l0 = null;
        this.q0 = true;
        if (this.O0 == 2) {
            z = true;
        } else {
            z = false;
        }
        this.s0 = z;
        if (this.l1) {
            if (x1gVar == this.o1 && !z) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.m1 = z2;
            this.n1 = false;
            this.l1 = false;
            gg7.g1().edit().putBoolean("walletcardstickerhint", true).apply();
        }
        boolean z3 = x1gVar.N;
        w1g w1gVar = x1gVar.m;
        w1g w1gVar2 = x1gVar.f;
        w1g w1gVar3 = x1gVar.e;
        float f3 = 1.0f;
        if (z3) {
            x1gVar.N = false;
            w1g w1gVar4 = x1gVar.h;
            w1gVar4.d = 420.0f;
            w1gVar4.e = 0.8f;
            w1gVar4.b = 1.0f;
        }
        o1g j = j(x1gVar);
        if (j != null) {
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(220L).start();
        }
        this.x0 = false;
        if (this.s0) {
            fArr = M(w1gVar3.a, w1gVar2.a);
        } else {
            RectF b0 = b0(x1gVar);
            if (b0 == null) {
                return;
            }
            float[] fArr2 = {b0.centerX(), b0.centerY()};
            w1g w1gVar5 = x1gVar.g;
            w1gVar5.d = 500.0f;
            w1gVar5.e = 0.75f;
            w1gVar5.a((f(x1gVar) * b0.width()) / V());
            w1gVar.a(0.0f);
            ((wzf) this.d.c).f1(0L);
            fArr = fArr2;
        }
        w1gVar3.d = 1100.0f;
        w1gVar3.e = 0.9f;
        w1gVar3.a(fArr[0]);
        w1gVar2.d = 1100.0f;
        w1gVar2.e = 0.9f;
        w1gVar2.a(fArr[1]);
        x1gVar.H = (byte) 3;
        long j2 = this.R0 + 1;
        this.R0 = j2;
        x1gVar.I = j2;
        w1gVar.b = 1.0f;
        w1g w1gVar6 = x1gVar.j;
        w1gVar6.d = 320.0f;
        w1gVar6.e = 0.75f;
        w1gVar6.b = 1.0f;
        x1gVar.l.a(0.0f);
        this.D0 = fArr[0] - f;
        this.E0 = fArr[1] - f2;
        if (!this.s0) {
            f3 = 0.0f;
        }
        this.R.b = f3;
        performHapticFeedback(3);
    }

    public final void Y(x1g x1gVar, boolean z) {
        this.W0 = this.X0;
        this.X0 = x1gVar;
        this.Y0 = 0.0f;
        this.b1 = z;
        if (x1gVar != null) {
            this.Z0 = x1gVar.e.b / this.c1;
            this.a1 = x1gVar.f.b / this.d1;
        }
        h0();
    }

    public final boolean Z(float r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y1g.Z(float):boolean");
    }

    public final void a() {
        this.u0 = false;
        removeCallbacks(this.F1);
        removeCallbacks(this.E1);
        this.k0 = null;
        VelocityTracker velocityTracker = this.S0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.S0 = null;
        }
        h0();
    }

    public final void a0(defpackage.q75 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y1g.a0(q75):void");
    }

    public final RectF b0(x1g x1gVar) {
        o1g j = j(x1gVar);
        if (j != null && j.isShown()) {
            Matrix matrix = this.w;
            i0g.l(j, matrix);
            Matrix matrix2 = this.x;
            i0g.l(this, matrix2);
            if (!matrix2.invert(matrix2)) {
                return null;
            }
            matrix.postConcat(matrix2);
            RectF rectF = new RectF(0.0f, 0.0f, j.getWidth(), j.getHeight());
            matrix.mapRect(rectF);
            if (rectF.bottom > 0.0f && rectF.top < getHeight()) {
                return rectF;
            }
        }
        return null;
    }

    public final t9c c0(x1g x1gVar) {
        ?? tLObject = new TLObject();
        float V = V() * x1gVar.h.b;
        tLObject.x = O((x1gVar.e.b / this.c1) * 100.0f);
        tLObject.y = O((x1gVar.f.b / this.d1) * 100.0f);
        tLObject.w = O((V / this.c1) * 100.0f);
        tLObject.h = O((V / this.d1) * 100.0f);
        float f = x1gVar.i.b % 360.0f;
        if (f < 0.0f) {
            f += 360.0f;
        }
        tLObject.rotation = O(f);
        return tLObject;
    }

    public final void d(oud oudVar) {
        String str;
        x1g x1gVar;
        x1g x1gVar2;
        byte b;
        this.f1 = oudVar;
        this.g1 = U(oudVar);
        if (!this.h1 && this.j1 == 0 && !this.t0) {
            wud wudVar = oudVar.bg_nft_item;
            x1g x1gVar3 = null;
            if (wudVar == null) {
                str = null;
            } else {
                str = wudVar.address;
            }
            boolean equals = TextUtils.equals(str, this.T0);
            if (!equals) {
                this.T0 = str;
                this.U0 = null;
            }
            ArrayList<pud> arrayList = oudVar.stickers;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    pud pudVar = arrayList.get(i);
                    i++;
                    wud wudVar2 = pudVar.nft;
                    if (wudVar2 != null && wudVar2.gift != null) {
                        w(wudVar2);
                    }
                }
            }
            if (this.b) {
                wud wudVar3 = oudVar.bg_nft_item;
                if (wudVar3 != null && wudVar3.gift != null) {
                    x1gVar3 = w(wudVar3);
                }
                this.W0 = x1gVar3;
                this.X0 = x1gVar3;
                this.Y0 = 1.0f;
                e();
                h0();
            } else if (!B()) {
                h0();
            } else {
                this.i1 = true;
                ArrayList H = H();
                int size2 = H.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = H.get(i2);
                    i2++;
                    x1g x1gVar4 = (x1g) obj;
                    if (x1gVar4.K && (b = x1gVar4.H) != 3 && b != 4 && b != 5) {
                        pud S = S(x1gVar4.a);
                        if (S != null) {
                            if (!x1gVar4.b() || !z(c0(x1gVar4)).equals(z(S.coordinates))) {
                                L(x1gVar4, S.coordinates, x1gVar4.N);
                            }
                        } else if (x1gVar4.b()) {
                            F(x1gVar4);
                        }
                    }
                }
                ArrayList<pud> arrayList2 = oudVar.stickers;
                LinkedHashMap linkedHashMap = this.f;
                if (arrayList2 != null) {
                    int size3 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        pud pudVar2 = arrayList2.get(i3);
                        i3++;
                        wud wudVar4 = pudVar2.nft;
                        if (wudVar4 == null) {
                            x1gVar2 = null;
                        } else {
                            x1gVar2 = (x1g) linkedHashMap.get(wudVar4.address);
                        }
                        if (x1gVar2 != null && x1gVar2.H == 2) {
                            long j = this.R0 + 1;
                            this.R0 = j;
                            x1gVar2.I = j;
                        }
                    }
                }
                if (!equals) {
                    String str2 = this.T0;
                    if (str2 == null) {
                        x1gVar = null;
                    } else {
                        x1gVar = (x1g) linkedHashMap.get(str2);
                    }
                    if (x1gVar != null && x1gVar.b()) {
                        Y(x1gVar, false);
                    } else {
                        Y(null, true);
                    }
                }
                this.i1 = false;
                P();
                h0();
            }
        }
    }

    public final void d0(wud wudVar) {
        if (!B()) {
            return;
        }
        x1g w = w(wudVar);
        if (w.b()) {
            if (this.d.D()) {
                F(w);
            } else {
                W(w);
            }
        } else if (w.H == 0 && b(w)) {
            f0(w);
        }
        k();
    }

    public final void e() {
        twc twcVar;
        twc twcVar2;
        float pow;
        twc twcVar3;
        twc twcVar4;
        x1g x1gVar = this.W0;
        if (x1gVar == null) {
            twcVar = null;
        } else {
            twcVar = x1gVar.t;
        }
        float[] j = p1g.j(twcVar);
        x1g x1gVar2 = this.X0;
        if (x1gVar2 == null) {
            twcVar2 = null;
        } else {
            twcVar2 = x1gVar2.t;
        }
        float[] j2 = p1g.j(twcVar2);
        boolean z = this.b1;
        float f = this.Y0;
        float f2 = 1.0f;
        if (z) {
            pow = loa.B(f, 2.0f, 3.0f, f * f);
        } else {
            pow = 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
        }
        float[] fArr = new float[18];
        float f3 = j[0];
        float f4 = j[1];
        float f5 = j[2];
        float f6 = j2[0];
        float f7 = j2[1];
        float f8 = j2[2];
        float f9 = this.Z0;
        float f10 = this.a1;
        if (!this.b1) {
            f2 = 0.0f;
        }
        System.arraycopy(new float[]{f3, f4, f5, f6, f7, f8, f9, f10, pow, f2}, 0, fArr, 0, 10);
        x1g x1gVar3 = this.W0;
        if (x1gVar3 == null) {
            twcVar3 = null;
        } else {
            twcVar3 = x1gVar3.t;
        }
        p1g.n(fArr, 0, twcVar3);
        x1g x1gVar4 = this.X0;
        if (x1gVar4 == null) {
            twcVar4 = null;
        } else {
            twcVar4 = x1gVar4.t;
        }
        p1g.n(fArr, 1, twcVar4);
        this.c.setStickerStyle(fArr);
    }

    public final void e0(x1g x1gVar) {
        String str = x1gVar.a;
        if (str.equals(this.T0)) {
            l();
        } else if (m(x1gVar)) {
            this.T0 = str;
            if (x1gVar.b()) {
                Y(x1gVar, false);
                k();
            } else {
                this.U0 = str;
                f0(x1gVar);
                if (x1gVar.H == 0) {
                    this.U0 = null;
                    this.T0 = null;
                } else {
                    k();
                }
            }
            P();
        }
    }

    public final float f(x1g x1gVar) {
        o1g j = j(x1gVar);
        if (j != null) {
            wf0 wf0Var = j.H;
            if (j.getWidth() > 0 && wf0Var.getWidth() > 0) {
                return ((wf0Var.getWidth() / j.getWidth()) * 288.0f) / 268.0f;
            }
            return 0.77f;
        }
        return 0.77f;
    }

    public final void f0(x1g x1gVar) {
        ((wzf) this.d.c).f1(2600L);
        if (B()) {
            float[] y = y(x1gVar, Float.NaN, Float.NaN, true);
            RectF b0 = b0(x1gVar);
            if (y != null && b0 != null) {
                x1gVar.g.a((f(x1gVar) * b0.width()) / V());
                x1gVar.m.a(0.0f);
                x1gVar.j.a(1.0f);
                float[] fArr = {b0.centerX(), b0.centerY()};
                this.s.mapPoints(fArr);
                J(x1gVar, fArr, y, true);
                performHapticFeedback(3);
                return;
            }
            o1g j = j(x1gVar);
            if (j != null) {
                j.animate().rotation(3.0f).setDuration(90L).withEndAction(new r1g(j, (byte) 0)).start();
            }
        }
    }

    public final void g(x1g x1gVar) {
        x1gVar.H = (byte) 0;
        x1gVar.J = 0L;
        x1gVar.g.a(1.0f);
        x1gVar.h.a(1.0f);
        x1gVar.i.a(0.0f);
        x1gVar.m.a(0.0f);
        x1gVar.j.a(0.0f);
        x1gVar.k.a(0.0f);
        o1g j = j(x1gVar);
        if (j != null) {
            j.animate().cancel();
            j.setScaleX(1.0f);
            j.setScaleY(1.0f);
        }
    }

    public final float h() {
        return (getHeight() - pm.M(64.0f)) - pm.n;
    }

    public final void h0() {
        if (!this.e1 && isAttachedToWindow()) {
            o6a o6aVar = this.I1;
            removeCallbacks(o6aVar);
            postOnAnimation(o6aVar);
        }
    }

    public final void i(o1g o1gVar) {
        float f;
        ArrayList arrayList = this.h;
        if (!arrayList.contains(o1gVar)) {
            arrayList.add(o1gVar);
        }
        x1g w = w(o1gVar.B0);
        if (w.H == 0) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        o1gVar.k(w.R, false, f);
        h0();
    }

    public final o1g j(x1g x1gVar) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o1g o1gVar = (o1g) obj;
            if (o1gVar.isAttachedToWindow() && o1gVar.B0.address.equals(x1gVar.a)) {
                return o1gVar;
            }
        }
        return null;
    }

    public final void k() {
        if (!this.b && !this.i1) {
            this.h1 = true;
            q1g q1gVar = this.k1;
            pm.r(q1gVar);
            pm.i3(q1gVar, 1500L);
        }
    }

    public final void l() {
        this.U0 = null;
        this.T0 = null;
        Y(null, true);
        P();
        k();
    }

    public final boolean m(x1g x1gVar) {
        if (b(x1gVar) && G(this.a.getCurrentAccount(), x1gVar.b.gift.slug)) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.C1);
        getViewTreeObserver().addOnPreDrawListener(this.D1);
        for (x1g x1gVar : this.f.values()) {
            x1gVar.c.H();
            x1gVar.d.H();
        }
        h0();
    }

    @Override
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnScrollChangedListener(this.C1);
        getViewTreeObserver().removeOnPreDrawListener(this.D1);
        removeCallbacks(this.I1);
        removeCallbacks(this.E1);
        for (x1g x1gVar : this.f.values()) {
            x1gVar.c.J();
            x1gVar.d.J();
        }
        this.Q0 = 0L;
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        float f5;
        int i2;
        Paint paint;
        ArrayList arrayList;
        RectF rectF;
        Rect rect;
        float f6;
        float f7;
        x1g x1gVar;
        y1g y1gVar = this;
        Canvas canvas2 = canvas;
        if (y1gVar.B()) {
            float f8 = y1gVar.R.a;
            int i3 = (f8 > 0.01f ? 1 : (f8 == 0.01f ? 0 : -1));
            RectF rectF2 = y1gVar.L;
            ?? r10 = 0;
            Paint paint2 = y1gVar.y;
            if (i3 < 0) {
                f2 = 0.0f;
                i = 0;
                f = 0.4f;
                f3 = 2.0f;
                f4 = 0.6f;
            } else {
                float max = Math.max(0.0f, Math.min(1.2f, y1gVar.S.a));
                float l = Utilities.l(max);
                f = 0.4f;
                Paint paint3 = y1gVar.K;
                paint3.setTextSize(pm.M(15.0f));
                f2 = 0.0f;
                f3 = 2.0f;
                float measureText = (((paint3.measureText(rf6.M0(2131745852, null)) + pm.M(72.0f)) - pm.M(56.0f)) * max) + pm.M(56.0f);
                canvas2.save();
                f4 = 0.6f;
                canvas2.translate(y1gVar.getWidth() / 2.0f, ((1.0f - f8) * pm.M(90.0f)) + y1gVar.h());
                float f9 = (f8 * 0.4f) + 0.6f;
                canvas2.scale(f9, f9);
                int i4 = ave.X5;
                e eVar = y1gVar.a;
                paint2.setColor(en2.f(l, ave.u0(i4, eVar.getResourceProvider()), -1750963));
                paint2.setAlpha((int) (Utilities.l(f8) * 255.0f));
                float f10 = (-measureText) / 2.0f;
                float f11 = measureText / 2.0f;
                rectF2.set(f10, -pm.M(28.0f), f11, pm.M(28.0f));
                canvas2.drawRoundRect(rectF2, pm.M(28.0f), pm.M(28.0f), paint2);
                float M = (f10 + pm.M(30.0f)) * l;
                float M2 = pm.M(21.0f);
                int round = Math.round(y1gVar.g0.a);
                a79 a79Var = y1gVar.i0;
                a79Var.J(round, false, false);
                float f12 = M - M2;
                i = 0;
                float f13 = -M2;
                float f14 = M + M2;
                a79Var.setBounds((int) f12, (int) f13, (int) f14, (int) M2);
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(en2.f(l, ave.u0(ave.A6, eVar.getResourceProvider()), -1), PorterDuff.Mode.SRC_IN);
                Paint paint4 = y1gVar.h0;
                paint4.setColorFilter(porterDuffColorFilter);
                paint4.setAlpha((int) (Utilities.l(f8) * 255.0f));
                canvas2 = canvas;
                int saveLayer = canvas2.saveLayer(f12, f13, f14, M2, paint4);
                a79Var.draw(canvas2);
                canvas2.restoreToCount(saveLayer);
                if (l > 0.02f) {
                    paint3.setColor(-1);
                    paint3.setAlpha((int) (Utilities.l((l - 0.4f) / 0.6f) * 255.0f));
                    Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
                    canvas2.save();
                    canvas2.clipRect(pm.M(22.0f) + M, -pm.M(28.0f), f11 - pm.M(16.0f), pm.M(28.0f));
                    canvas2.drawText(rf6.M0(2131745852, null), M + pm.M(22.0f), (-(fontMetrics.ascent + fontMetrics.descent)) / 2.0f, paint3);
                    canvas2.restore();
                }
                canvas2.restore();
                r10 = 0;
            }
            paint2.setShader(r10);
            paint2.setColorFilter(r10);
            paint2.setAlpha(255);
            ArrayList H = y1gVar.H();
            int size = H.size();
            int i5 = i;
            while (i5 < size) {
                int i6 = i5 + 1;
                x1g x1gVar2 = (x1g) H.get(i5);
                w1g w1gVar = x1gVar2.e;
                w1g w1gVar2 = x1gVar2.i;
                float f15 = w1gVar.a;
                float f16 = x1gVar2.f.a;
                float V = y1gVar.V() * x1gVar2.g.a * x1gVar2.h.a;
                float f17 = x1gVar2.j.a;
                byte b = x1gVar2.H;
                if (b == 1 && x1gVar2.O && f17 > 0.3f) {
                    float[] M3 = y1gVar.M(f15 + x1gVar2.n.a, f16 + x1gVar2.o.a);
                    float f18 = M3[i];
                    float f19 = M3[1];
                    V = loa.A(f17, 0.15f, 1.0f, V);
                    f5 = f19;
                    f15 = f18;
                } else if (b == 3 || b == 4 || b == 5) {
                    f5 = f16;
                } else {
                    i5 = i6;
                }
                float f20 = V;
                Bitmap a = x1gVar2.a();
                if (a != null) {
                    if (f20 >= 1.0f) {
                        canvas2.save();
                        canvas2.rotate(w1gVar2.a, f15, f5);
                        Paint paint5 = paint2;
                        y1gVar.u(canvas2, x1gVar2, f15, (pm.M(5.0f) * f17) + pm.M(1.5f) + f5, loa.A(f17, 0.04f, 1.0f, f20), f17, 0.0f, 1.0f);
                        canvas.restore();
                        float l2 = Utilities.l(x1gVar2.m.a);
                        if (x1gVar2.H == 4 && x1gVar2.W > f4 && y1gVar.j(x1gVar2) != null) {
                            float l3 = Utilities.l((x1gVar2.W - f4) / f);
                            float f21 = (1.0f - ((3.0f - (l3 * f3)) * (l3 * l3))) * 0.45f;
                            float l4 = (1.0f - (Utilities.l(-x1gVar2.V) * f4)) * 0.55f;
                            if (l2 < 1.0f) {
                                paint5.setAlpha((int) ((1.0f - l2) * 255.0f));
                                i2 = size;
                                paint = paint5;
                                f7 = f20;
                                arrayList = H;
                                rectF = rectF2;
                                f6 = f5;
                                x1gVar = x1gVar2;
                                y1gVar.r(canvas, x1gVar2.v, f15, f6, f7, f21, l4, w1gVar2.a, x1gVar2.U, x1gVar2.V);
                            } else {
                                f6 = f5;
                                i2 = size;
                                f7 = f20;
                                x1gVar = x1gVar2;
                                paint = paint5;
                                arrayList = H;
                                rectF = rectF2;
                            }
                            if (l2 > f2) {
                                paint.setAlpha((int) (l2 * 255.0f));
                                canvas2 = canvas;
                                r(canvas2, a, f15, f6, f7, f21, l4, w1gVar2.a, x1gVar.U, x1gVar.V);
                            } else {
                                canvas2 = canvas;
                            }
                            paint.setAlpha(255);
                        } else {
                            float f22 = f5;
                            i2 = size;
                            paint = paint5;
                            arrayList = H;
                            canvas2 = canvas;
                            rectF = rectF2;
                            canvas2.save();
                            canvas2.rotate(w1gVar2.a, f15, f22);
                            float f23 = f20 / f3;
                            rectF.set(f15 - f23, f22 - f23, f15 + f23, f23 + f22);
                            if (l2 < 1.0f) {
                                paint.setAlpha((int) ((1.0f - l2) * 255.0f));
                                rect = null;
                                canvas2.drawBitmap(x1gVar2.v, (Rect) null, rectF, paint);
                            } else {
                                rect = null;
                            }
                            if (l2 > f2) {
                                paint.setAlpha((int) (l2 * 255.0f));
                                canvas2.drawBitmap(a, rect, rectF, paint);
                            }
                            paint.setAlpha(255);
                            canvas2.restore();
                        }
                        rectF2 = rectF;
                        paint2 = paint;
                        i5 = i6;
                        H = arrayList;
                        size = i2;
                        y1gVar = this;
                    }
                } else {
                    y1gVar = this;
                }
                i5 = i6;
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        h0();
    }

    public final void p() {
        pm.F2(this.A1);
        pm.F2(this.B1);
        this.B1 = null;
        this.A1 = null;
        P();
        pm.r(this.k1);
        this.l0 = null;
        this.e1 = true;
        if (this.h1) {
            R();
        }
        this.i0.y(false);
        removeCallbacks(this.I1);
        removeCallbacks(this.E1);
        removeCallbacks(this.F1);
        VelocityTracker velocityTracker = this.S0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.S0 = null;
        }
        for (x1g x1gVar : this.f.values()) {
            x1gVar.c.J();
            x1gVar.d.J();
        }
        this.h.clear();
    }

    public final void q(defpackage.x1g r12, float r13, float r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y1g.q(x1g, float, float):void");
    }

    public final void r(Canvas canvas, Bitmap bitmap, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9;
        float f10;
        float f11 = f3;
        float f12 = (f11 * f4) + ((-f11) / 2.0f);
        float f13 = 0.3f * f11;
        float f14 = 3.2f * f11;
        float f15 = 0.72f * f5;
        float f16 = f13 * f15;
        double d = f6;
        float cos = (float) Math.cos(Math.toRadians(d));
        float sin = (float) Math.sin(Math.toRadians(d));
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i <= 14) {
                int i3 = 0;
                for (int i4 = 14; i3 <= i4; i4 = 14) {
                    float f17 = ((i3 / 14.0f) - 0.5f) * f11;
                    float f18 = ((i / 14.0f) - 0.5f) * f11;
                    float f19 = (f17 * cos) - (f18 * sin);
                    float f20 = (f18 * cos) + (f17 * sin);
                    float f21 = (f20 * f8) + (f19 * f7);
                    float f22 = (f20 * f7) + ((-f19) * f8);
                    float f23 = f12 - f21;
                    float f24 = 0.0f;
                    float f25 = 1.0f;
                    if (f23 > 0.0f) {
                        float min = Math.min(f15, f23 / f13);
                        float max = Math.max(0.0f, f23 - f16);
                        f9 = f13;
                        f10 = f12;
                        double d2 = min;
                        float sin2 = (f10 - (((float) Math.sin(d2)) * f9)) - (((float) Math.cos(d2)) * max);
                        float sin3 = (max * ((float) Math.sin(d2))) + ((1.0f - ((float) Math.cos(d2))) * f9);
                        f25 = (((float) Math.cos(d2)) * 0.38f) + 0.62f;
                        f21 = sin2;
                        f24 = sin3;
                    } else {
                        f9 = f13;
                        f10 = f12;
                    }
                    float f26 = f14 / (f14 - f24);
                    int i5 = i2 << 1;
                    float[] fArr = this.N;
                    fArr[i5] = (((f21 * f7) - (f22 * f8)) * f26) + f;
                    fArr[i5 + 1] = vp1.g(f22, f7, f21 * f8, f26, f2) - (f24 * 0.15f);
                    int i6 = (int) (255.0f * f25);
                    this.O[i2] = Color.rgb(i6, i6, i6);
                    i3++;
                    f11 = f3;
                    i2++;
                    f12 = f10;
                    f13 = f9;
                }
                i++;
                f11 = f3;
                f12 = f12;
            } else {
                canvas.drawBitmapMesh(bitmap, 14, 14, this.N, 0, this.O, 0, this.y);
                return;
            }
        }
    }

    public final void s(Canvas canvas) {
        float f;
        int i;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        RectF rectF;
        RectF rectF2;
        RectF rectF3;
        RectF rectF4;
        RectF rectF5;
        i0g i0gVar;
        Paint paint;
        RectF rectF6;
        int i2;
        y1g y1gVar;
        Canvas canvas2;
        int i3;
        int i4;
        float f7;
        y1g y1gVar2 = this;
        Canvas canvas3 = canvas;
        if (y1gVar2.c1 > 0.0f) {
            Paint paint2 = y1gVar2.y;
            paint2.setShader(null);
            paint2.setColorFilter(null);
            ArrayList arrayList = y1gVar2.W;
            int size = arrayList.size();
            int i5 = 0;
            while (true) {
                f = 0.4f;
                i = -1;
                f2 = 1.0f;
                if (i5 >= size) {
                    break;
                }
                Object obj = arrayList.get(i5);
                i5++;
                v1g v1gVar = (v1g) obj;
                float f8 = v1gVar.h / v1gVar.f;
                if (f8 < 0.1f) {
                    f7 = f8 / 0.1f;
                } else {
                    float f9 = 1.0f - ((f8 - 0.1f) / 0.9f);
                    f7 = f9 * f9;
                }
                float A = loa.A(f7, 0.4f, 0.6f, v1gVar.e);
                paint2.setColor(-1);
                paint2.setAlpha((int) (Utilities.l(f7) * 130.0f));
                canvas3.save();
                canvas3.translate(v1gVar.a, v1gVar.b);
                canvas3.rotate(v1gVar.g);
                y1gVar2.a0.rewind();
                float f10 = -A;
                float f11 = f10 * 2.0f;
                y1gVar2.a0.moveTo(0.0f, f11);
                float f12 = A * 0.35f;
                float f13 = f10 * 0.35f;
                y1gVar2.a0.lineTo(f12, f13);
                float f14 = A * 2.0f;
                y1gVar2.a0.lineTo(f14, 0.0f);
                y1gVar2.a0.lineTo(f12, f12);
                y1gVar2.a0.lineTo(0.0f, f14);
                y1gVar2.a0.lineTo(f13, f12);
                y1gVar2.a0.lineTo(f11, 0.0f);
                y1gVar2.a0.lineTo(f13, f13);
                y1gVar2.a0.close();
                canvas3.drawPath(y1gVar2.a0, paint2);
                canvas3.restore();
            }
            paint2.setAlpha(255);
            ArrayList arrayList2 = y1gVar2.n;
            int size2 = arrayList2.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList2.get(i6);
                i6++;
                u1g u1gVar = (u1g) obj2;
                float l = f2 - Utilities.l(u1gVar.c / 0.42f);
                float f15 = vp1.f(l, l, l, f2);
                Paint paint3 = y1gVar2.J;
                paint3.setColor(i);
                paint3.setAlpha((int) (l * 90.0f));
                paint3.setStrokeWidth(pm.M(2.4f) * l);
                canvas3.drawCircle(u1gVar.a, u1gVar.b, loa.A(f15, 0.43f, 0.42f, y1gVar2.V()), paint3);
                f = f;
                i = -1;
                f2 = 1.0f;
            }
            float f16 = f;
            float l2 = Utilities.l(y1gVar2.u1.a);
            if (l2 >= 0.01f && y1gVar2.D()) {
                Paint paint4 = y1gVar2.w1;
                paint4.setAlpha((int) (22.0f * l2));
                canvas3.drawPath(y1gVar2.y1, paint4);
                float M = pm.M(6.0f);
                float M2 = pm.M(4.5f);
                float f17 = M + M2;
                DashPathEffect dashPathEffect = new DashPathEffect(new float[]{M, M2}, f17 - ((y1gVar2.r1 * pm.M(18.0f)) % f17));
                Paint paint5 = y1gVar2.v1;
                paint5.setPathEffect(dashPathEffect);
                paint5.setStrokeWidth(pm.M(3.2f));
                paint5.setColor(Color.argb((int) (40.0f * l2), 0, 18, 48));
                canvas3.drawPath(y1gVar2.y1, paint5);
                paint5.setStrokeWidth(pm.M(1.8f));
                paint5.setColor(Color.argb((int) (l2 * 180.0f), 255, 255, 255));
                canvas3.drawPath(y1gVar2.y1, paint5);
            }
            float A2 = c50.A(y1gVar2.e0, 0.6f, y1gVar2.f0, 10.0f);
            Matrix matrix = y1gVar2.d0;
            matrix.setScale(y1gVar2.c1 * 1.5f, 1.0f);
            matrix.postRotate(-24.0f);
            float f18 = y1gVar2.c1;
            matrix.postTranslate(c50.y(A2, f18, 0.45f, (-f18) * 0.25f), 0.0f);
            y1gVar2.c0.setLocalMatrix(matrix);
            i0g i0gVar2 = y1gVar2.c;
            ArrayList<RectF> stickerObstacles = i0gVar2.getStickerObstacles();
            RectF rectF7 = stickerObstacles.get(0);
            RectF rectF8 = stickerObstacles.get(1);
            RectF rectF9 = stickerObstacles.get(2);
            RectF rectF10 = stickerObstacles.get(3);
            RectF rectF11 = stickerObstacles.get(4);
            RectF rectF12 = stickerObstacles.get(5);
            ArrayList H = y1gVar2.H();
            int size3 = H.size();
            int i7 = 0;
            float f19 = 0.0f;
            float f20 = 0.0f;
            float f21 = 0.0f;
            float f22 = 0.0f;
            while (i7 < size3) {
                int i8 = i7 + 1;
                x1g x1gVar = (x1g) H.get(i7);
                byte b = x1gVar.H;
                w1g w1gVar = x1gVar.f;
                ArrayList arrayList3 = H;
                w1g w1gVar2 = x1gVar.e;
                i0g i0gVar3 = i0gVar2;
                w1g w1gVar3 = x1gVar.j;
                int i9 = size3;
                w1g w1gVar4 = x1gVar.i;
                Paint paint6 = paint2;
                w1g w1gVar5 = x1gVar.k;
                w1g w1gVar6 = x1gVar.p;
                if (b != 2 && (b != 1 || (x1gVar.O && w1gVar3.a > 0.3f))) {
                    rectF2 = rectF12;
                    rectF3 = rectF8;
                    rectF = rectF9;
                    rectF4 = rectF10;
                    rectF5 = rectF11;
                    rectF6 = rectF7;
                    i0gVar = i0gVar3;
                    paint = paint6;
                    y1gVar = y1gVar2;
                    canvas2 = canvas;
                } else {
                    Bitmap a = x1gVar.a();
                    float f23 = x1gVar.l.a;
                    float l3 = Utilities.l(x1gVar.r.a);
                    rectF = rectF9;
                    rectF2 = rectF12;
                    float A3 = loa.A(l3, 0.2f, 0.8f, (((1.0f - (x1gVar.q.a * 0.9f)) * 0.04f * f23) + 1.0f) * y1gVar2.V() * x1gVar.g.a * x1gVar.h.a);
                    if (a != null && A3 >= 1.0f) {
                        float max = Math.max(w1gVar3.a, 0.7f * f23);
                        float M3 = (pm.M(9.0f) * max) + pm.M(1.5f);
                        RectF rectF13 = rectF8;
                        float sin = ((float) Math.sin(Math.toRadians(y1gVar2.f0))) * M3 * 2.2f;
                        float sin2 = ((float) Math.sin(Math.toRadians(y1gVar2.e0))) * M3 * 2.2f;
                        float f24 = w1gVar2.a + x1gVar.n.a + sin;
                        float M4 = ((w1gVar.a + x1gVar.o.a) + sin2) - (pm.M(4.0f) * max);
                        float f25 = w1gVar2.a - (sin * 0.3f);
                        float f26 = (M3 * 0.22f) + (w1gVar.a - (sin2 * 0.3f));
                        float l4 = Utilities.l((f23 * 1.5f) + (3.0f * max) + w1gVar6.a + w1gVar5.a);
                        RectF rectF14 = y1gVar2.J1;
                        rectF14.set(Math.min(f24, f25) - A3, Math.min(M4, f26) - A3, Math.max(f24, f25) + A3, Math.max(M4, f26) + A3);
                        boolean intersects = RectF.intersects(rectF14, rectF10);
                        float f27 = A3 * f16;
                        rectF4 = rectF10;
                        RectF rectF15 = y1gVar2.L;
                        rectF15.set(f24 - f27, M4 - f27, f24 + f27, M4 + f27);
                        f19 = Math.max(f19, Math.max(n(rectF15, rectF7), n(rectF15, rectF11)) * l3);
                        f20 = Math.max(f20, n(rectF15, rectF13) * l3);
                        f21 = Math.max(f21, n(rectF15, rectF2) * l3);
                        f22 = Math.max(f22, n(rectF15, rectF) * l3);
                        if (intersects) {
                            i2 = canvas.saveLayer(rectF14, null);
                        } else {
                            i2 = -1;
                        }
                        canvas.save();
                        canvas.rotate(w1gVar4.a, f25, f26);
                        rectF3 = rectF13;
                        float f28 = w1gVar6.a;
                        rectF2 = rectF2;
                        rectF5 = rectF11;
                        int i10 = i2;
                        u(canvas, x1gVar, f25, f26, loa.A(f28, 0.07f, (0.08f * max) + 0.97f, A3), Math.max(max, w1gVar5.a * 0.5f), w1gVar6.a, l4 * l3);
                        canvas.restore();
                        float f29 = f24 - A3;
                        float f30 = M4 - A3;
                        float f31 = f24 + A3;
                        float f32 = M4 + A3;
                        int saveLayer = canvas.saveLayer(f29, f30, f31, f32, null);
                        paint6.setAlpha((int) (l3 * 255.0f));
                        float f33 = w1gVar5.a;
                        if (f33 > 0.004f) {
                            paint = paint6;
                            i0gVar = i0gVar3;
                            rectF6 = rectF7;
                            r(canvas, a, f24, M4, A3, f33, 1.0f, w1gVar4.a, x1gVar.U, x1gVar.V);
                            y1gVar = this;
                            canvas2 = canvas;
                            i3 = saveLayer;
                            i4 = i10;
                        } else {
                            y1gVar = this;
                            canvas2 = canvas;
                            paint = paint6;
                            i3 = saveLayer;
                            i4 = i10;
                            i0gVar = i0gVar3;
                            rectF6 = rectF7;
                            canvas2.save();
                            canvas2.rotate(w1gVar4.a, f24, M4);
                            float f34 = A3 / 2.0f;
                            rectF15.set(f24 - f34, M4 - f34, f24 + f34, f34 + M4);
                            canvas2.drawBitmap(a, (Rect) null, rectF15, paint);
                            canvas2.restore();
                        }
                        paint.setAlpha(255);
                        canvas2.drawRect(f29, f30, f31, f32, y1gVar.b0);
                        canvas2.restoreToCount(i3);
                        if (intersects) {
                            if (intersects) {
                                i0gVar.h(y1gVar.c1, y1gVar.d1, y1gVar.M);
                                canvas2.drawPath(y1gVar.M, y1gVar.K1);
                            }
                            canvas2.restoreToCount(i4);
                        }
                    } else {
                        rectF3 = rectF8;
                        rectF4 = rectF10;
                        rectF5 = rectF11;
                        i0gVar = i0gVar3;
                        paint = paint6;
                        rectF6 = rectF7;
                        canvas3 = canvas;
                        f22 = f22;
                        y1gVar2 = y1gVar2;
                        f20 = f20;
                        i0gVar2 = i0gVar;
                        paint2 = paint;
                        rectF11 = rectF5;
                        rectF7 = rectF6;
                        i7 = i8;
                        H = arrayList3;
                        size3 = i9;
                        rectF9 = rectF;
                        rectF12 = rectF2;
                        rectF8 = rectF3;
                        rectF10 = rectF4;
                    }
                }
                canvas3 = canvas2;
                y1gVar2 = y1gVar;
                i0gVar2 = i0gVar;
                paint2 = paint;
                rectF11 = rectF5;
                rectF7 = rectF6;
                i7 = i8;
                H = arrayList3;
                size3 = i9;
                rectF9 = rectF;
                rectF12 = rectF2;
                rectF8 = rectF3;
                rectF10 = rectF4;
            }
            y1g y1gVar3 = y1gVar2;
            Canvas canvas4 = canvas3;
            i0g i0gVar4 = i0gVar2;
            float f35 = f20;
            float f36 = f22;
            x1g x1gVar2 = y1gVar3.l0;
            if (x1gVar2 != null && x1gVar2.H == 2) {
                float f37 = x1gVar2.e.a + x1gVar2.n.a;
                float f38 = x1gVar2.f.a + x1gVar2.o.a;
                float Q = (y1gVar3.Q(x1gVar2) * 0.5f) + pm.M(9.0f);
                Paint paint7 = y1gVar3.n0;
                paint7.setColor(-1);
                Paint.Style style = Paint.Style.STROKE;
                paint7.setStyle(style);
                paint7.setStrokeCap(Paint.Cap.ROUND);
                paint7.setStrokeWidth(pm.M(2.0f));
                if (paint7.getPathEffect() == null) {
                    paint7.setPathEffect(new DashPathEffect(new float[]{pm.M(10.0f), pm.M(10.0f)}, 0.5f));
                }
                paint7.setShadowLayer(pm.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint8 = y1gVar3.p0;
                f3 = f36;
                paint8.setColor(-1);
                paint8.setStyle(style);
                paint8.setStrokeWidth(pm.M(2.66f));
                paint8.setShadowLayer(pm.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint9 = y1gVar3.o0;
                paint9.setColor(-15033089);
                canvas4.save();
                canvas4.rotate(x1gVar2.i.a, f37, f38);
                float f39 = f37 - Q;
                float f40 = f38 - Q;
                float f41 = f37 + Q;
                float f42 = f38 + Q;
                f4 = f35;
                f5 = f21;
                canvas4.drawArc(f39, f40, f41, f42, 0.0f, 180.0f, false, paint7);
                canvas.drawArc(f39, f40, f41, f42, 180.0f, 180.0f, false, paint7);
                for (int i11 = -1; i11 <= 1; i11 += 2) {
                    float f43 = (i11 * Q) + f37;
                    canvas.drawCircle(f43, f38, pm.M(5.66f), paint8);
                    canvas.drawCircle(f43, f38, pm.M(4.66f), paint9);
                }
                canvas.restore();
            } else {
                f3 = f36;
                f4 = f35;
                f5 = f21;
            }
            f0g f0gVar = i0gVar4.R;
            float round = Math.round(f3 * 20.0f) / 20.0f;
            if (round != i0gVar4.N) {
                i0gVar4.N = round;
                i0gVar4.L.invalidate();
            }
            if (Math.max(f5, f19) > 0.0f) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            if (f6 != i0gVar4.h) {
                i0gVar4.h = f6;
                f0gVar.invalidate();
            }
            float round2 = Math.round(f19 * 20.0f) / 20.0f;
            float round3 = Math.round(f4 * 20.0f) / 20.0f;
            if (round2 != i0gVar4.i0) {
                i0gVar4.i0 = round2;
                f0gVar.invalidate();
                i0gVar4.S.invalidate();
            }
            if (round3 != i0gVar4.j0) {
                i0gVar4.j0 = round3;
                i0gVar4.K.invalidate();
            }
        }
    }

    public final void t(Canvas canvas, x1g x1gVar, float f, float f2, boolean z) {
        float f3;
        ImageReceiver imageReceiver = x1gVar.d;
        twc twcVar = x1gVar.t;
        Bitmap m = imageReceiver.m();
        if (m != null && twcVar != null) {
            canvas.save();
            Path path = this.M;
            float f4 = this.c1;
            float f5 = this.d1;
            path.rewind();
            float f6 = 0.15f;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(0.0f, 0.0f, f4, f5, (f4 * 0.15f) / 2.0f, (f5 * 0.15f) / 1.212122f, direction);
            canvas.clipPath(this.M);
            this.c.h(this.c1, this.d1, this.M);
            canvas.clipPath(this.M, Region.Op.DIFFERENCE);
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            if (i >= 0 && !z) {
                this.M.rewind();
                this.M.addCircle(this.Z0 * this.c1, this.a1 * this.d1, f2, direction);
                canvas.clipPath(this.M);
            }
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(twcVar.pattern_color | (-16777216), PorterDuff.Mode.SRC_IN);
            Paint paint = this.y;
            paint.setColorFilter(porterDuffColorFilter);
            float f7 = this.c1 / 336.0f;
            float f8 = this.d1 / 205.0f;
            int i2 = 16;
            int i3 = 0;
            int i4 = 16;
            while (i4 < 336) {
                int i5 = ((i3 % 2) * 18) + i2;
                while (i5 < 205) {
                    float f9 = i4 * f7;
                    float f10 = i5 * f8;
                    float f11 = f6;
                    float f12 = f7 * 12.0f;
                    float l = Utilities.l(Math.min(Math.min(i4, 336 - i4), Math.min(i5, 205 - i5)) / 48.0f);
                    int i6 = i;
                    float B = f * f11 * loa.B(l, 2.0f, 3.0f, l * l);
                    if (i6 >= 0) {
                        float l2 = Utilities.l((f2 - Utilities.u(f9, f10, this.Z0 * this.c1, this.a1 * this.d1)) / pm.M(120.0f));
                        if (z) {
                            f12 = loa.B(l2, 0.8f, 1.0f, f12);
                            B *= 1.0f - Utilities.l(l2 * 1.6f);
                        } else {
                            f3 = f9;
                            f12 *= (((((float) Math.sin(l2 * 3.141592653589793d)) * 0.28f) + l2) * 0.8f) + 0.2f;
                            B *= Utilities.l(l2 * 1.6f);
                            paint.setAlpha((int) (B * 255.0f));
                            float f13 = f12 / 2.0f;
                            RectF rectF = this.L;
                            rectF.set(f3 - f13, f10 - f13, f3 + f13, f10 + f13);
                            canvas.drawBitmap(m, (Rect) null, rectF, paint);
                            i5 += 37;
                            f6 = f11;
                            i = i6;
                        }
                    }
                    f3 = f9;
                    paint.setAlpha((int) (B * 255.0f));
                    float f132 = f12 / 2.0f;
                    RectF rectF2 = this.L;
                    rectF2.set(f3 - f132, f10 - f132, f3 + f132, f10 + f132);
                    canvas.drawBitmap(m, (Rect) null, rectF2, paint);
                    i5 += 37;
                    f6 = f11;
                    i = i6;
                }
                i4 += 33;
                i3++;
                i2 = 16;
            }
            paint.setColorFilter(null);
            paint.setAlpha(255);
            canvas.restore();
        }
    }

    public final void u(Canvas canvas, x1g x1gVar, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f6 > 0.01f && x1gVar.w != null) {
            float f7 = (((0.05f * f4) + 1.0f) * ((f3 * 176.0f) / 128.0f)) / 2.0f;
            float f8 = f - f7;
            float f9 = f2 - f7;
            float f10 = f + f7;
            float f11 = f2 + f7;
            RectF rectF = this.L;
            rectF.set(f8, f9, f10, f11);
            Paint paint = this.y;
            int alpha = paint.getAlpha();
            paint.setColor(-16044452);
            float l = Utilities.l(x1gVar.m.a);
            paint.setAlpha((int) (l * Utilities.l((f5 * 0.12f) + (f4 * (-0.049999997f)) + 0.16f) * 255.0f * f6));
            canvas.drawBitmap(x1gVar.w, (Rect) null, rectF, paint);
            paint.setColor(-1);
            paint.setAlpha(alpha);
        }
    }

    public final x1g w(wud wudVar) {
        String str = wudVar.address;
        LinkedHashMap linkedHashMap = this.f;
        x1g x1gVar = (x1g) linkedHashMap.get(str);
        if (x1gVar == null) {
            x1gVar = new x1g(this, wudVar);
            linkedHashMap.put(wudVar.address, x1gVar);
        }
        x1gVar.b = wudVar;
        return x1gVar;
    }

    public final void x(float r19, float r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y1g.x(float, float, boolean):void");
    }

    public final float[] y(x1g x1gVar, float f, float f2, boolean z) {
        float f3;
        float f4;
        float f5;
        ArrayList arrayList;
        float nextFloat;
        if (!z) {
            x1gVar.N = false;
            return new float[]{f, f2, x1gVar.h.b};
        }
        ArrayList<RectF> stickerObstacles = this.c.getStickerObstacles();
        float f6 = this.c1 * 0.012f;
        int size = stickerObstacles.size();
        int i = 0;
        while (i < size) {
            RectF rectF = stickerObstacles.get(i);
            i++;
            float f7 = -f6;
            rectF.inset(f7, f7);
        }
        stickerObstacles.get(2).left -= this.c1 * 0.035f;
        float M = pm.M(32.0f) / V();
        float f8 = x1gVar.h.b;
        x1gVar.N = false;
        ArrayList arrayList2 = new ArrayList();
        for (x1g x1gVar2 : this.f.values()) {
            if (x1gVar2 != x1gVar && x1gVar2.b()) {
                arrayList2.add(x1gVar2);
            }
        }
        boolean z2 = (Float.isNaN(f) || Float.isNaN(f2)) ? false : true;
        if (z2 || x1gVar != this.o1 || this.q1 == null || !arrayList2.isEmpty()) {
            if (z2) {
                f3 = f;
                f4 = f2;
            } else {
                f3 = this.c1 * 0.6f;
                f4 = this.d1 * 0.68f;
            }
            Random random = new Random((System.nanoTime() / 400000000) + (arrayList2.size() * 31) + (x1gVar.a.hashCode() * 7919));
            float f9 = qp8.f(random, 0.04f, 0.05f);
            float f10 = 0.5f;
            float nextFloat2 = (((random.nextFloat() - 0.5f) * 0.08f) + 0.5f) * this.c1;
            float nextFloat3 = this.d1 * (((random.nextFloat() - 0.5f) * 0.08f) + 0.55f);
            float V = V() * M * 0.5f;
            float f11 = -3.4028235E38f;
            float[] fArr = null;
            float f12 = V;
            while (f12 <= this.d1 - V) {
                float f13 = f10;
                float f14 = V;
                while (true) {
                    float f15 = this.c1;
                    if (f14 <= f15 - V) {
                        float min = Math.min(Math.min(f14, f15 - f14), Math.min(f12, this.d1 - f12));
                        float f16 = f9;
                        float min2 = Math.min(Math.max(0.74f, 1.0f - (arrayList2.size() * f9)) * f8, min / (V() * f13));
                        int size2 = stickerObstacles.size();
                        float f17 = M;
                        float f18 = f8;
                        int i2 = 0;
                        float f19 = Float.MAX_VALUE;
                        while (i2 < size2) {
                            ArrayList<RectF> arrayList3 = stickerObstacles;
                            RectF rectF2 = stickerObstacles.get(i2);
                            f19 = Math.min(f19, Utilities.u(f14, f12, Math.max(rectF2.left, Math.min(rectF2.right, f14)), Math.max(rectF2.top, Math.min(rectF2.bottom, f12))));
                            i2++;
                            stickerObstacles = arrayList3;
                            z2 = z2;
                        }
                        ArrayList<RectF> arrayList4 = stickerObstacles;
                        boolean z3 = z2;
                        float min3 = Math.min(min2, f19 / (V() * 0.44f));
                        int i3 = 0;
                        for (int size3 = arrayList2.size(); i3 < size3; size3 = size3) {
                            Object obj = arrayList2.get(i3);
                            i3++;
                            x1g x1gVar3 = (x1g) obj;
                            min3 = Math.min(min3, (Utilities.u(f14, f12, x1gVar3.e.b, x1gVar3.f.b) / (V() * 0.29f)) - x1gVar3.h.b);
                        }
                        float l = ((Utilities.l((min - ((V() * f13) * min3)) / pm.M(14.0f)) * 0.1f) + 0.9f) * min3;
                        if (l < f17) {
                            arrayList = arrayList2;
                        } else {
                            if (arrayList2.isEmpty()) {
                                float f20 = this.c1 * 0.6f;
                                float A = of4.A(f3, f20, 0.2f, f20);
                                float f21 = this.d1 * 0.68f;
                                nextFloat = (random.nextFloat() * pm.M(5.0f)) + (V() * 1.1f * l) + (Utilities.u(f14, f12, A, of4.A(f4, f21, 0.2f, f21)) * (-0.45f));
                                f5 = l;
                                arrayList = arrayList2;
                            } else {
                                float f22 = f12 * l * l;
                                float f23 = l * l;
                                int size4 = arrayList2.size();
                                float f24 = f14 * l * l;
                                int i4 = 0;
                                float f25 = Float.MAX_VALUE;
                                float f26 = 0.0f;
                                while (i4 < size4) {
                                    Object obj2 = arrayList2.get(i4);
                                    int i5 = i4 + 1;
                                    x1g x1gVar4 = (x1g) obj2;
                                    float f27 = l;
                                    w1g w1gVar = x1gVar4.e;
                                    int i6 = size4;
                                    w1g w1gVar2 = x1gVar4.h;
                                    ArrayList arrayList5 = arrayList2;
                                    w1g w1gVar3 = x1gVar4.f;
                                    f25 = Math.min(f25, Utilities.u(f14, f12, w1gVar.b, w1gVar3.b) - ((w1gVar2.b + f27) * (V() * 0.4f)));
                                    float f28 = w1gVar2.b;
                                    float f29 = f28 * f28;
                                    float f30 = x1gVar4.e.b;
                                    f24 = (f30 * f29) + f24;
                                    f22 = (w1gVar3.b * f29) + f22;
                                    f23 += f29;
                                    f26 = Math.max(0.0f, 1.0f - (Math.abs(w1gVar3.b - f12) / (V() * 0.12f))) + Math.max(0.0f, 1.0f - (Math.abs(f30 - f14) / (V() * 0.12f))) + f26;
                                    l = f27;
                                    i4 = i5;
                                    size4 = i6;
                                    arrayList2 = arrayList5;
                                }
                                f5 = l;
                                arrayList = arrayList2;
                                nextFloat = ((random.nextFloat() * pm.M(10.0f)) + (((((Math.min(Math.min(min, f19), V()) * 0.2f) + ((V() * (f5 * 0.9f)) + ((f25 < 0.0f ? f25 * 2.5f : Math.min(f25, V() * 0.3f)) * 1.2f))) - (Utilities.u(f24 / f23, f22 / f23, nextFloat2, nextFloat3) * 0.35f)) - ((V() * f26) * 0.08f)) - (Utilities.u(f14, f12, this.c1 * f13, this.d1 * 0.55f) * 0.04f))) - (z3 ? Utilities.u(f14, f12, f3, f4) * 0.04f : 0.0f);
                            }
                            if (nextFloat > f11) {
                                f11 = nextFloat;
                                fArr = new float[]{f14, f12, f5};
                            }
                        }
                        f14 += pm.M(5.0f);
                        f9 = f16;
                        M = f17;
                        f8 = f18;
                        stickerObstacles = arrayList4;
                        z2 = z3;
                        arrayList2 = arrayList;
                    }
                }
                f12 += pm.M(5.0f);
                f10 = f13;
                f9 = f9;
            }
            return fArr;
        }
        return (float[]) this.q1.clone();
    }
}
