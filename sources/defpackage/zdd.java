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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class zdd extends View {
    public static final int M1 = 0;
    public float A0;
    public pr5 A1;
    public float B0;
    public pr5 B1;
    public float C0;
    public final pd C1;
    public float D0;
    public final od D1;
    public float E0;
    public final odd E1;
    public float F0;
    public final odd F1;
    public float G0;
    public long G1;
    public final Paint H;
    public float H0;
    public boolean H1;
    public final RectF I;
    public float I0;
    public final udd I1;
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
    public final tdd P;
    public boolean P0;
    public final sdd Q;
    public long Q0;
    public final xdd R;
    public long R0;
    public final xdd S;
    public VelocityTracker S0;
    public final xdd T;
    public String T0;
    public final xdd U;
    public String U0;
    public final xdd V;
    public long V0;
    public final ArrayList W;
    public ydd W0;
    public ydd X0;
    public float Y0;
    public float Z0;
    public final e a;
    private final Path a0;
    public float a1;
    public final boolean b;
    public final Paint b0;
    public boolean b1;
    public final hcd c;
    public final LinearGradient c0;
    public float c1;
    public final iga d;
    public final Matrix d0;
    public float d1;
    public final SharedPreferences e;
    public float e0;
    public boolean e1;
    public final LinkedHashMap f;
    public float f0;
    public TL_wallet.card f1;
    public final xdd g0;
    public String g1;
    public final ArrayList h;
    public final Paint h0;
    public boolean h1;
    public final bi9 i0;
    public boolean i1;
    public boolean j0;
    public int j1;
    public ydd k0;
    public final odd k1;
    public ydd l0;
    public boolean l1;
    public boolean m0;
    public boolean m1;
    public final ArrayList n;
    public final Paint n0;
    public boolean n1;
    public final Paint o0;
    public ydd o1;
    public final Paint p0;
    public mdd p1;
    public boolean q0;
    public float[] q1;
    public final Matrix r;
    public boolean r0;
    public float r1;
    public final Matrix s;
    public boolean s0;
    public final float[] s1;
    public boolean t0;
    public final xdd t1;
    public boolean u0;
    public final xdd u1;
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

    public zdd(e eVar, hcd hcdVar, iga igaVar, TL_wallet.card cardVar) {
        super(eVar.getContext());
        boolean z;
        SharedPreferences sharedPreferences;
        boolean z2;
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
        this.R = new xdd(0.0f, 260.0f, 0.78f);
        this.S = new xdd(0.0f, 420.0f, 0.72f);
        this.T = new xdd(1.0f, 420.0f, 0.38f);
        this.U = new xdd(0.0f, 170.0f, 0.42f);
        this.V = new xdd(0.0f, 170.0f, 0.42f);
        this.W = new ArrayList();
        this.a0 = new Path();
        Paint paint3 = new Paint(1);
        this.b0 = paint3;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, 16777215, 352321535, 16777215, 16777215}, new float[]{0.0f, 0.36f, 0.5f, 0.64f, 1.0f}, Shader.TileMode.CLAMP);
        this.c0 = linearGradient;
        this.d0 = new Matrix();
        this.g0 = new xdd(0.0f, 120.0f, 1.0f);
        this.h0 = new Paint(1);
        this.n0 = new Paint(1);
        this.o0 = new Paint(1);
        this.p0 = new Paint(1);
        this.Y0 = 1.0f;
        this.Z0 = 0.5f;
        this.a1 = 0.5f;
        this.k1 = new odd(this, (byte) 1);
        this.s1 = new float[3];
        this.t1 = new xdd(0.0f, 260.0f, 1.0f);
        this.u1 = new xdd(0.0f, 220.0f, 1.0f);
        Paint paint4 = new Paint(1);
        this.v1 = paint4;
        Paint paint5 = new Paint(1);
        this.w1 = paint5;
        this.x1 = new Matrix();
        this.y1 = new Path();
        this.z1 = new RectF();
        this.C1 = new pd(this, (byte) 3);
        this.D1 = new od(this, (byte) 12);
        this.E1 = new odd(this, (byte) 2);
        this.F1 = new odd(this, (byte) 3);
        this.I1 = new udd(this);
        this.J1 = new RectF();
        Paint paint6 = new Paint(1);
        this.K1 = paint6;
        paint6.setColor(-16777216);
        paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.L1 = new Rect();
        this.a = eVar;
        if (cardVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        bi9 bi9Var = new bi9(2131624372, cm.M(42.0f), cm.M(42.0f), true, null);
        this.i0 = bi9Var;
        bi9Var.N(this);
        this.c = hcdVar;
        this.d = igaVar;
        paint3.setShader(linearGradient);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        if (z) {
            sharedPreferences = null;
        } else {
            sharedPreferences = getContext().getSharedPreferences("wallet_card_stickers_" + eVar.getCurrentAccount() + "_" + c.D(eVar.getCurrentAccount()).y(), 0);
        }
        this.e = sharedPreferences;
        this.T0 = z ? null : sharedPreferences.getString("style", null);
        if (!z && !ep7.e1().getBoolean("walletcardstickerhint", false)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l1 = z2;
        Paint.Style style = Paint.Style.STROKE;
        paint4.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint4.setStrokeCap(cap);
        paint4.setStrokeJoin(Paint.Join.ROUND);
        paint5.setColor(-1);
        setImportantForAccessibility(2);
        setTranslationZ(cm.M(24.0f));
        paint.setStyle(style);
        paint.setStrokeCap(cap);
        paint2.setTypeface(cm.o());
        sdd sddVar = new sdd(this, getContext());
        this.Q = sddVar;
        tdd tddVar = new tdd(this, getContext());
        this.P = tddVar;
        sddVar.setTag(bcd.r0);
        hcdVar.getFrontFace().addView(sddVar, 0, zdf.c(-1.0f, -1));
        hcdVar.getFrontFace().addView(tddVar, hcdVar.getStickerLayerIndex(), zdf.c(-1.0f, -1));
        if (z) {
            tddVar.addOnLayoutChangeListener(new xm1(this, (byte) 13));
            d(cardVar);
            return;
        }
        int currentAccount = eVar.getCurrentAccount();
        ep7 s1 = ep7.s1(currentAccount);
        long e = ztc.h(currentAccount).e();
        TLRPC.UserFull Y1 = s1.Y1(e);
        if (Y1 != null) {
            this.G1 = SystemClock.elapsedRealtime();
            TL_wallet.card cardVar2 = Y1.wallet_card;
            d(cardVar2 == null ? new TL_wallet.card() : cardVar2);
            return;
        }
        s1.f3(s1.X1(Long.valueOf(e)), 0, true, new pdd(this, (byte) 0));
    }

    public static boolean G(int i, String str) {
        if (!TextUtils.isEmpty(str)) {
            int lastIndexOf = str.lastIndexOf(45);
            Set set = ep7.s1(i).q4.A0.f;
            if (set != null) {
                if (lastIndexOf > 0) {
                    str = str.substring(0, lastIndexOf);
                }
                if (set.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Path I(ydd yddVar) {
        Bitmap bitmap;
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        if (yddVar != null && yddVar.F == null && (bitmap = yddVar.u) != null) {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, 128, 128, true);
            int[] iArr = new int[16384];
            createScaledBitmap.getPixels(iArr, 0, 128, 0, 0, 128, 128);
            if (createScaledBitmap != yddVar.u) {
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
                    yddVar.F = path;
                    return path;
                }
                return null;
            }
            return null;
        } else if (yddVar == null) {
            return null;
        } else {
            return yddVar.F;
        }
    }

    public static void K(pr5 pr5Var, float f, float f2) {
        o(pr5Var, 3);
        pr5Var.q(0.0f, f - pr5Var.getPaddingLeft());
        pr5Var.setTranslationY(f2 - pr5Var.getLayoutParams().height);
        pr5Var.invalidate();
    }

    public static double O(float f) {
        return Math.round(f * 100.0f) / 100.0d;
    }

    public static String U(TL_wallet.card cardVar) {
        String str;
        StringBuilder sb = new StringBuilder();
        ArrayList<TL_wallet.cardSticker> arrayList = cardVar.stickers;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TL_wallet.cardSticker cardsticker = arrayList.get(i);
                i++;
                TL_wallet.cardSticker cardsticker2 = cardsticker;
                TL_wallet.nftItem nftitem = cardsticker2.nft;
                if (nftitem != null) {
                    sb.append(nftitem.address);
                    sb.append(':');
                    sb.append(z(cardsticker2.coordinates));
                    sb.append(';');
                }
            }
        }
        sb.append("bg:");
        TL_wallet.nftItem nftitem2 = cardVar.bg_nft_item;
        if (nftitem2 == null) {
            str = null;
        } else {
            str = nftitem2.address;
        }
        sb.append(str);
        return sb.toString();
    }

    public static boolean b(ydd yddVar) {
        TL_wallet.nftItem nftitem;
        if (yddVar != null && (nftitem = yddVar.b) != null && nftitem.gift != null) {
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

    public static void g0(int i, TL_wallet.card cardVar) {
        TLRPC.UserFull Y1 = ep7.s1(i).Y1(ztc.h(i).e());
        if (Y1 == null) {
            return;
        }
        Y1.wallet_card = cardVar;
        sr7.a0(i).p2(Y1, false);
    }

    public static float n(RectF rectF, RectF rectF2) {
        float min = Math.min(rectF.right, rectF2.right) - Math.max(rectF.left, rectF2.left);
        float min2 = Math.min(rectF.bottom, rectF2.bottom) - Math.max(rectF.top, rectF2.top);
        if (min <= 0.0f || min2 <= 0.0f || rectF2.width() <= 0.0f || rectF2.height() <= 0.0f) {
            return 0.0f;
        }
        return Utilities.l(((min * min2) / (rectF2.height() * rectF2.width())) * 4.0f);
    }

    public static void o(pr5 pr5Var, int i) {
        if ((pr5Var.getTag() instanceof Integer) && ((Integer) pr5Var.getTag()).intValue() == i) {
            return;
        }
        pr5Var.setTag(Integer.valueOf(i));
        pr5Var.a = i;
        pr5Var.q(1.0f, 0.0f);
    }

    public static float v(float f, float f2, float f3) {
        float l = Utilities.l((f - f2) / (f3 - f2));
        return cyb.B(l, 2.0f, 3.0f, l * l);
    }

    public static String z(TL_stories.MediaAreaCoordinates mediaAreaCoordinates) {
        if (mediaAreaCoordinates == null) {
            return "";
        }
        return String.format(Locale.US, "%.2f,%.2f,%.2f,%.2f", Double.valueOf(mediaAreaCoordinates.x), Double.valueOf(mediaAreaCoordinates.y), Double.valueOf(mediaAreaCoordinates.w), Double.valueOf(mediaAreaCoordinates.rotation % 360.0d));
    }

    public final boolean A(mdd mddVar) {
        if (mddVar.isShown()) {
            Rect rect = this.L1;
            if (mddVar.getGlobalVisibleRect(rect) && rect.width() >= mddVar.getWidth() - 1 && rect.height() >= mddVar.getHeight() - 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean B() {
        hcd hcdVar = this.c;
        this.c1 = hcdVar.getFrontFace().getWidth();
        float height = hcdVar.getFrontFace().getHeight();
        this.d1 = height;
        if (this.c1 > 0.0f && height > 0.0f) {
            Matrix matrix = this.r;
            if (hcdVar.g(this, matrix) && matrix.invert(this.s)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final pr5 C(int i, boolean z) {
        float f;
        pr5 pr5Var = new pr5(getContext(), 3);
        pr5Var.r(true);
        if (z) {
            f = 15.0f;
        } else {
            f = 11.0f;
        }
        pr5Var.o(11.0f, 6.0f, f, 7.0f);
        pr5Var.j(z);
        pr5Var.O = Layout.Alignment.ALIGN_NORMAL;
        pr5Var.s(12.0f);
        pr5Var.d = -1L;
        String M0 = on6.M0(i, null);
        pr5Var.h = pr5.a(M0, pr5Var.getTextPaint());
        pr5Var.v(M0);
        pr5Var.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        pr5Var.setTranslationZ(getTranslationZ() + 1.0f);
        ((ViewGroup) getParent()).addView(pr5Var, zdf.e(-1, 150, 48));
        return pr5Var;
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

    public final void F(ydd yddVar) {
        float f;
        float f2;
        float f3;
        float f4;
        yddVar.J = 0L;
        xdd xddVar = yddVar.h;
        xdd xddVar2 = yddVar.f;
        xdd xddVar3 = yddVar.e;
        if (yddVar.a.equals(this.T0)) {
            l();
        }
        if (yddVar.b()) {
            float[] M = M(xddVar3.a, xddVar2.a);
            xddVar3.a(M[0]);
            xddVar2.a(M[1]);
        }
        yddVar.H = (byte) 4;
        yddVar.W = 0.0f;
        yddVar.X = xddVar3.a;
        yddVar.Y = xddVar2.a;
        yddVar.Z = yddVar.g.a * xddVar.a;
        yddVar.a0 = yddVar.i.a;
        if (this.A0 > cm.M(650.0f)) {
            f = 0.32f;
        } else {
            f = 0.44f;
        }
        yddVar.b0 = f;
        this.A0 = 0.0f;
        mdd j = j(yddVar);
        if (j != null) {
            j.animate().cancel();
            j.o();
            f2 = j.getScaleX();
        } else {
            f2 = 1.0f;
        }
        yddVar.c0 = f2;
        RectF b0 = b0(yddVar);
        if (b0 != null) {
            float centerX = b0.centerX() - yddVar.X;
            float centerY = b0.centerY() - yddVar.Y;
            float hypot = (float) Math.hypot(centerX, centerY);
            if (hypot > cm.M(6.0f)) {
                f3 = centerX / hypot;
            } else {
                f3 = 0.0f;
            }
            yddVar.U = f3;
            if (hypot > cm.M(6.0f)) {
                f4 = centerY / hypot;
            } else {
                f4 = 1.0f;
            }
            yddVar.V = f4;
        }
        yddVar.l.a(0.0f);
        xddVar.a(1.0f);
        long j2 = this.R0 + 1;
        this.R0 = j2;
        yddVar.I = j2;
        P();
        h0();
    }

    public final ArrayList H() {
        ArrayList arrayList = new ArrayList(this.f.values());
        List.EL.sort(arrayList, Comparator$CC.comparingLong(new ai((byte) 5)));
        return arrayList;
    }

    public final void J(ydd yddVar, float[] fArr, float[] fArr2, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        long j = yddVar.J;
        xdd xddVar = yddVar.o;
        xdd xddVar2 = yddVar.n;
        if (j == 0) {
            long j2 = this.V0 + 1;
            this.V0 = j2;
            yddVar.J = j2;
            ArrayList arrayList = new ArrayList();
            for (ydd yddVar2 : this.f.values()) {
                if (yddVar2 != yddVar && yddVar2.b()) {
                    arrayList.add(yddVar2);
                }
            }
            if (arrayList.size() >= 10) {
                List.EL.sort(arrayList, Comparator$CC.comparingLong(new ai((byte) 6)));
                for (int i = 0; i <= arrayList.size() - 10; i++) {
                    ydd yddVar3 = (ydd) arrayList.get(i);
                    if (this.d.z()) {
                        F(yddVar3);
                    } else {
                        W(yddVar3);
                    }
                }
                k();
            }
        }
        yddVar.H = (byte) 1;
        yddVar.Q = false;
        yddVar.M = false;
        yddVar.L = false;
        yddVar.P = z;
        yddVar.O = z;
        long j3 = this.R0 + 1;
        this.R0 = j3;
        yddVar.I = j3;
        xddVar2.a(0.0f);
        xddVar.a(0.0f);
        xdd xddVar3 = yddVar.e;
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
        xddVar3.d = f;
        xddVar3.e = f2;
        xddVar3.a(fArr[0]);
        xddVar3.b = fArr2[0];
        xdd xddVar4 = yddVar.f;
        if (z) {
            f5 = 150.0f;
        } else {
            f6 = 1.0f;
        }
        xddVar4.d = f5;
        xddVar4.e = f6;
        xddVar4.a(fArr[1]);
        float f9 = fArr2[1];
        xddVar4.b = f9;
        yddVar.h.b = fArr2[2];
        xdd xddVar5 = yddVar.g;
        xddVar5.d = 300.0f;
        xddVar5.e = 0.5f;
        xddVar5.b = 1.0f;
        xdd xddVar6 = yddVar.j;
        if (z) {
            f7 = 110.0f;
        }
        xddVar6.d = f7;
        xddVar6.e = 0.9f;
        xddVar6.b = 0.0f;
        yddVar.m.b = 1.0f;
        yddVar.l.b = 0.0f;
        float f10 = fArr2[0] - fArr[0];
        float f11 = f9 - fArr[1];
        float max = Math.max(1.0f, (float) Math.hypot(f10, f11));
        if (max > cm.M(6.0f)) {
            f3 = f10 / max;
        } else {
            f3 = 0.0f;
        }
        yddVar.U = f3;
        if (max > cm.M(6.0f)) {
            f4 = f11 / max;
        } else {
            f4 = 1.0f;
        }
        yddVar.V = f4;
        xdd xddVar7 = yddVar.k;
        xddVar7.a(0.9f);
        xddVar7.b = 0.0f;
        if (z) {
            float min = Math.min(cm.M(110.0f), 0.32f * max);
            if (f10 >= 0.0f) {
                f8 = -1.0f;
            }
            xddVar2.a(0.0f);
            xddVar2.c = ((-f11) / max) * min * f8 * 20.0f;
            xddVar.a(0.0f);
            xddVar.c = cyb.B(min, 0.5f, (f10 / max) * min * f8, 20.0f);
        }
        P();
        h0();
    }

    public final void L(ydd yddVar, TL_stories.MediaAreaCoordinates mediaAreaCoordinates, boolean z) {
        yddVar.h.a((float) (mediaAreaCoordinates.w / 23.100000381469727d));
        yddVar.i.a(c((float) mediaAreaCoordinates.rotation));
        yddVar.N = z;
        yddVar.e.a((((float) mediaAreaCoordinates.x) / 100.0f) * this.c1);
        yddVar.f.a((((float) mediaAreaCoordinates.y) / 100.0f) * this.d1);
        yddVar.g.a(1.0f);
        yddVar.j.a(0.0f);
        yddVar.k.a(0.0f);
        yddVar.n.a(0.0f);
        yddVar.o.a(0.0f);
        yddVar.l.a(0.0f);
        yddVar.H = (byte) 2;
        long j = this.R0 + 1;
        this.R0 = j;
        yddVar.I = j;
        yddVar.m.a(1.0f);
        if (yddVar.J == 0) {
            long j2 = this.V0 + 1;
            this.V0 = j2;
            yddVar.J = j2;
        }
        if (yddVar.a.equals(this.T0)) {
            this.X0 = yddVar;
            this.W0 = yddVar;
            this.Y0 = 1.0f;
            e();
        }
    }

    public final float[] M(float f, float f2) {
        float[] fArr = {f, f2};
        this.r.mapPoints(fArr);
        return fArr;
    }

    public final void N(ydd yddVar, float f, float f2) {
        float z;
        xdd xddVar = yddVar.e;
        xdd xddVar2 = yddVar.h;
        float[] M = M(xddVar.a, yddVar.f.a);
        boolean z2 = false;
        float t = Utilities.t(f, f2, M[0], M[1]);
        if (Float.isNaN(this.I0)) {
            this.I0 = t;
            this.J0 = xddVar2.b;
        }
        if (Math.abs(t - this.I0) > cm.M(5.0f)) {
            xdd xddVar3 = yddVar.q;
            xddVar3.d = 700.0f;
            xddVar3.e = 1.0f;
            xddVar3.b = 1.0f;
        }
        float M2 = cm.M(32.0f) / V();
        boolean z3 = this.m0;
        float f3 = this.J0;
        float f4 = this.I0;
        if (z3) {
            z = (f3 * t) / Math.max(1.0f, f4);
        } else {
            z = nk4.z(1.21f, M2, (t - f4) / cm.M(110.0f), f3);
        }
        xddVar2.d = 900.0f;
        xddVar2.e = 1.0f;
        xddVar2.b = Math.max(M2, Math.min(1.21f, z));
        if (t < cm.M(14.0f)) {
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
            z2 = true;
        }
        if (z2 && !this.P0) {
            performHapticFeedback(4);
        }
        this.P0 = z2;
        xdd xddVar4 = yddVar.i;
        xddVar4.d = 900.0f;
        xddVar4.e = 0.95f;
        if (z2) {
            f5 = round;
        }
        xddVar4.b = f5;
    }

    public final void P() {
        if (!this.b && this.c1 > 0.0f && this.d1 > 0.0f) {
            SharedPreferences.Editor edit = this.e.edit();
            for (ydd yddVar : this.f.values()) {
                boolean b = yddVar.b();
                String str = yddVar.a;
                if (b) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", yddVar.e.b / this.c1);
                        jSONObject.put("y", yddVar.f.b / this.d1);
                        jSONObject.put("r", yddVar.i.b);
                        jSONObject.put("s", yddVar.h.b);
                        jSONObject.put("q", yddVar.N);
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

    public final float Q(ydd yddVar) {
        return (((1.0f - (yddVar.q.a * 0.9f)) * yddVar.l.a * 0.04f) + 1.0f) * V() * yddVar.g.a * yddVar.h.a;
    }

    public final void R() {
        if (!this.h1 || this.j1 != 0) {
            return;
        }
        if (!this.e1 && (this.t0 || !B())) {
            cm.g3(this.k1, 1000L);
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
            ydd yddVar = (ydd) obj;
            boolean b = yddVar.b();
            String str2 = yddVar.a;
            if (b) {
                sb.append(str2);
                sb.append(':');
                sb.append(z(c0(yddVar)));
                sb.append(';');
                if (str2.equals(this.T0) && m(yddVar)) {
                    str = str2;
                }
            }
        }
        if (y40.k(sb, "bg:", str).equals(this.g1)) {
            this.h1 = false;
            return;
        }
        TL_wallet.setCardStickers setcardstickers = new TL_wallet.setCardStickers();
        ArrayList H2 = H();
        int size2 = H2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = H2.get(i2);
            i2++;
            ydd yddVar2 = (ydd) obj2;
            boolean b2 = yddVar2.b();
            String str3 = yddVar2.a;
            if (b2) {
                TL_wallet.inputWalletCardSticker inputwalletcardsticker = new TL_wallet.inputWalletCardSticker();
                inputwalletcardsticker.nft_address = str3;
                inputwalletcardsticker.coordinates = c0(yddVar2);
                setcardstickers.stickers.add(inputwalletcardsticker);
                if (str3.equals(this.T0) && m(yddVar2)) {
                    setcardstickers.bg_nft_address = str3;
                }
            }
        }
        this.h1 = false;
        int currentAccount = this.a.getCurrentAccount();
        TL_wallet.card cardVar = this.f1;
        TL_wallet.card cardVar2 = new TL_wallet.card();
        TL_wallet.card cardVar3 = this.f1;
        if (cardVar3 != null) {
            cardVar2.address = cardVar3.address;
            cardVar2.balance = cardVar3.balance;
            cardVar2.setStakedBalance(cardVar3.hasStakedBalance(), this.f1.staked_balance);
            cardVar2.setMonthlyProfit(this.f1.hasMonthlyProfit(), this.f1.monthly_profit);
        }
        ArrayList<TL_wallet.inputWalletCardSticker> arrayList = setcardstickers.stickers;
        int size3 = arrayList.size();
        int i3 = 0;
        while (i3 < size3) {
            TL_wallet.inputWalletCardSticker inputwalletcardsticker2 = arrayList.get(i3);
            i3++;
            TL_wallet.inputWalletCardSticker inputwalletcardsticker3 = inputwalletcardsticker2;
            ydd yddVar3 = (ydd) this.f.get(inputwalletcardsticker3.nft_address);
            if (yddVar3 != null && yddVar3.b != null) {
                TL_wallet.cardSticker cardsticker = new TL_wallet.cardSticker();
                cardsticker.nft = yddVar3.b;
                cardsticker.coordinates = inputwalletcardsticker3.coordinates;
                cardVar2.stickers.add(cardsticker);
                if (inputwalletcardsticker3.nft_address.equals(setcardstickers.bg_nft_address)) {
                    cardVar2.bg_nft_item = yddVar3.b;
                }
            }
        }
        g0(currentAccount, cardVar2);
        this.j1 = ConnectionsManager.getInstance(currentAccount).sendRequestTyped(setcardstickers, new tc((byte) 0), new pp1(this, currentAccount, cardVar, (byte) 5));
    }

    public final TL_wallet.cardSticker S(String str) {
        ArrayList<TL_wallet.cardSticker> arrayList;
        TL_wallet.card cardVar = this.f1;
        if (cardVar != null && (arrayList = cardVar.stickers) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TL_wallet.cardSticker cardsticker = arrayList.get(i);
                i++;
                TL_wallet.cardSticker cardsticker2 = cardsticker;
                TL_wallet.nftItem nftitem = cardsticker2.nft;
                if (nftitem != null && str.equals(nftitem.address)) {
                    return cardsticker2;
                }
            }
        }
        return null;
    }

    public final void T(mdd mddVar) {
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
        mddVar.animate().cancel();
        mddVar.n(mddVar.getScaleX() * mddVar.D0);
        mddVar.setScaleX(1.0f);
        mddVar.setScaleY(1.0f);
        mddVar.m(1.0f, 150L, null);
        final ydd w = w(mddVar.B0);
        String str = w.a;
        if (!b(w) && !w.b()) {
            this.w0 = false;
            return;
        }
        y56 L = y56.L(this.a, mddVar);
        L.s = (short) 51;
        if (m(w) || str.equals(this.T0)) {
            if (str.equals(this.T0)) {
                i = 2131742618;
            } else {
                i = 2131742624;
            }
            L.b(2131232111, on6.M0(i, null), new Runnable(this) {
                public final zdd b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    ydd yddVar = w;
                    zdd zddVar = this.b;
                    switch (b) {
                        case 0:
                            zddVar.e0(yddVar);
                            return;
                        default:
                            zddVar.d0(yddVar.b);
                            return;
                    }
                }
            }, false);
        }
        if (w.b()) {
            i2 = 2131742617;
        } else {
            i2 = 2131742625;
        }
        L.b(2131232396, on6.M0(i2, null), new Runnable(this) {
            public final zdd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                ydd yddVar = w;
                zdd zddVar = this.b;
                switch (b) {
                    case 0:
                        zddVar.e0(yddVar);
                        return;
                    default:
                        zddVar.d0(yddVar.b);
                        return;
                }
            }
        }, false);
        L.p = new odd(this, (byte) 0);
        L.c0();
        performHapticFeedback(0);
    }

    public final float V() {
        return this.c1 * 0.231f;
    }

    public final void W(ydd yddVar) {
        if (yddVar.a.equals(this.T0)) {
            l();
        }
        yddVar.N = false;
        g(yddVar);
        mdd j = j(yddVar);
        if (j != null) {
            j.setScaleX(0.93f);
            j.setScaleY(0.93f);
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
        }
        performHapticFeedback(3);
        P();
        h0();
    }

    public final void X(ydd yddVar, float f, float f2) {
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
            if (yddVar == this.o1 && !z) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.m1 = z2;
            this.n1 = false;
            this.l1 = false;
            ep7.e1().edit().putBoolean("walletcardstickerhint", true).apply();
        }
        boolean z3 = yddVar.N;
        xdd xddVar = yddVar.m;
        xdd xddVar2 = yddVar.f;
        xdd xddVar3 = yddVar.e;
        float f3 = 1.0f;
        if (z3) {
            yddVar.N = false;
            xdd xddVar4 = yddVar.h;
            xddVar4.d = 420.0f;
            xddVar4.e = 0.8f;
            xddVar4.b = 1.0f;
        }
        mdd j = j(yddVar);
        if (j != null) {
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(220L).start();
        }
        this.x0 = false;
        if (this.s0) {
            fArr = M(xddVar3.a, xddVar2.a);
        } else {
            RectF b0 = b0(yddVar);
            if (b0 == null) {
                return;
            }
            float[] fArr2 = {b0.centerX(), b0.centerY()};
            xdd xddVar5 = yddVar.g;
            xddVar5.d = 500.0f;
            xddVar5.e = 0.75f;
            xddVar5.a((f(yddVar) * b0.width()) / V());
            xddVar.a(0.0f);
            ((vbd) this.d.c).d1(0L);
            fArr = fArr2;
        }
        xddVar3.d = 1100.0f;
        xddVar3.e = 0.9f;
        xddVar3.a(fArr[0]);
        xddVar2.d = 1100.0f;
        xddVar2.e = 0.9f;
        xddVar2.a(fArr[1]);
        yddVar.H = (byte) 3;
        long j2 = this.R0 + 1;
        this.R0 = j2;
        yddVar.I = j2;
        xddVar.b = 1.0f;
        xdd xddVar6 = yddVar.j;
        xddVar6.d = 320.0f;
        xddVar6.e = 0.75f;
        xddVar6.b = 1.0f;
        yddVar.l.a(0.0f);
        this.D0 = fArr[0] - f;
        this.E0 = fArr[1] - f2;
        if (!this.s0) {
            f3 = 0.0f;
        }
        this.R.b = f3;
        performHapticFeedback(3);
    }

    public final void Y(ydd yddVar, boolean z) {
        this.W0 = this.X0;
        this.X0 = yddVar;
        this.Y0 = 0.0f;
        this.b1 = z;
        if (yddVar != null) {
            this.Z0 = yddVar.e.b / this.c1;
            this.a1 = yddVar.f.b / this.d1;
        }
        h0();
    }

    public final boolean Z(float r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zdd.Z(float):boolean");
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

    public final void a0(defpackage.kd5 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zdd.a0(kd5):void");
    }

    public final RectF b0(ydd yddVar) {
        mdd j = j(yddVar);
        if (j != null && j.isShown()) {
            Matrix matrix = this.w;
            hcd.k(j, matrix);
            Matrix matrix2 = this.x;
            hcd.k(this, matrix2);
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

    public final TL_stories.TL_mediaAreaCoordinates c0(ydd yddVar) {
        TL_stories.TL_mediaAreaCoordinates tL_mediaAreaCoordinates = new TL_stories.TL_mediaAreaCoordinates();
        float V = V() * yddVar.h.b;
        tL_mediaAreaCoordinates.x = O((yddVar.e.b / this.c1) * 100.0f);
        tL_mediaAreaCoordinates.y = O((yddVar.f.b / this.d1) * 100.0f);
        tL_mediaAreaCoordinates.w = O((V / this.c1) * 100.0f);
        tL_mediaAreaCoordinates.h = O((V / this.d1) * 100.0f);
        float f = yddVar.i.b % 360.0f;
        if (f < 0.0f) {
            f += 360.0f;
        }
        tL_mediaAreaCoordinates.rotation = O(f);
        return tL_mediaAreaCoordinates;
    }

    public final void d(TL_wallet.card cardVar) {
        String str;
        ydd yddVar;
        ydd yddVar2;
        byte b;
        this.f1 = cardVar;
        this.g1 = U(cardVar);
        if (!this.h1 && this.j1 == 0 && !this.t0) {
            TL_wallet.nftItem nftitem = cardVar.bg_nft_item;
            ydd yddVar3 = null;
            if (nftitem == null) {
                str = null;
            } else {
                str = nftitem.address;
            }
            boolean equals = TextUtils.equals(str, this.T0);
            if (!equals) {
                this.T0 = str;
                this.U0 = null;
            }
            ArrayList<TL_wallet.cardSticker> arrayList = cardVar.stickers;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    TL_wallet.cardSticker cardsticker = arrayList.get(i);
                    i++;
                    TL_wallet.nftItem nftitem2 = cardsticker.nft;
                    if (nftitem2 != null && nftitem2.gift != null) {
                        w(nftitem2);
                    }
                }
            }
            if (this.b) {
                TL_wallet.nftItem nftitem3 = cardVar.bg_nft_item;
                if (nftitem3 != null && nftitem3.gift != null) {
                    yddVar3 = w(nftitem3);
                }
                this.W0 = yddVar3;
                this.X0 = yddVar3;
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
                    ydd yddVar4 = (ydd) obj;
                    if (yddVar4.K && (b = yddVar4.H) != 3 && b != 4 && b != 5) {
                        TL_wallet.cardSticker S = S(yddVar4.a);
                        if (S != null) {
                            if (!yddVar4.b() || !z(c0(yddVar4)).equals(z(S.coordinates))) {
                                L(yddVar4, S.coordinates, yddVar4.N);
                            }
                        } else if (yddVar4.b()) {
                            F(yddVar4);
                        }
                    }
                }
                ArrayList<TL_wallet.cardSticker> arrayList2 = cardVar.stickers;
                LinkedHashMap linkedHashMap = this.f;
                if (arrayList2 != null) {
                    int size3 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        TL_wallet.cardSticker cardsticker2 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem4 = cardsticker2.nft;
                        if (nftitem4 == null) {
                            yddVar2 = null;
                        } else {
                            yddVar2 = (ydd) linkedHashMap.get(nftitem4.address);
                        }
                        if (yddVar2 != null && yddVar2.H == 2) {
                            long j = this.R0 + 1;
                            this.R0 = j;
                            yddVar2.I = j;
                        }
                    }
                }
                if (!equals) {
                    String str2 = this.T0;
                    if (str2 == null) {
                        yddVar = null;
                    } else {
                        yddVar = (ydd) linkedHashMap.get(str2);
                    }
                    if (yddVar != null && yddVar.b()) {
                        Y(yddVar, false);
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

    public final void d0(TL_wallet.nftItem nftitem) {
        if (!B()) {
            return;
        }
        ydd w = w(nftitem);
        if (w.b()) {
            if (this.d.z()) {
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
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2;
        float pow;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4;
        ydd yddVar = this.W0;
        if (yddVar == null) {
            stargiftattributebackdrop = null;
        } else {
            stargiftattributebackdrop = yddVar.t;
        }
        float[] i = ndd.i(stargiftattributebackdrop);
        ydd yddVar2 = this.X0;
        if (yddVar2 == null) {
            stargiftattributebackdrop2 = null;
        } else {
            stargiftattributebackdrop2 = yddVar2.t;
        }
        float[] i2 = ndd.i(stargiftattributebackdrop2);
        boolean z = this.b1;
        float f = this.Y0;
        float f2 = 1.0f;
        if (z) {
            pow = cyb.B(f, 2.0f, 3.0f, f * f);
        } else {
            pow = 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
        }
        float[] fArr = new float[18];
        float f3 = i[0];
        float f4 = i[1];
        float f5 = i[2];
        float f6 = i2[0];
        float f7 = i2[1];
        float f8 = i2[2];
        float f9 = this.Z0;
        float f10 = this.a1;
        if (!this.b1) {
            f2 = 0.0f;
        }
        System.arraycopy(new float[]{f3, f4, f5, f6, f7, f8, f9, f10, pow, f2}, 0, fArr, 0, 10);
        ydd yddVar3 = this.W0;
        if (yddVar3 == null) {
            stargiftattributebackdrop3 = null;
        } else {
            stargiftattributebackdrop3 = yddVar3.t;
        }
        ndd.m(fArr, 0, stargiftattributebackdrop3);
        ydd yddVar4 = this.X0;
        if (yddVar4 == null) {
            stargiftattributebackdrop4 = null;
        } else {
            stargiftattributebackdrop4 = yddVar4.t;
        }
        ndd.m(fArr, 1, stargiftattributebackdrop4);
        this.c.setStickerStyle(fArr);
    }

    public final void e0(ydd yddVar) {
        String str = yddVar.a;
        if (str.equals(this.T0)) {
            l();
        } else if (m(yddVar)) {
            this.T0 = str;
            if (yddVar.b()) {
                Y(yddVar, false);
                k();
            } else {
                this.U0 = str;
                f0(yddVar);
                if (yddVar.H == 0) {
                    this.U0 = null;
                    this.T0 = null;
                } else {
                    k();
                }
            }
            P();
        }
    }

    public final float f(ydd yddVar) {
        mdd j = j(yddVar);
        if (j != null) {
            xf0 xf0Var = j.H;
            if (j.getWidth() > 0 && xf0Var.getWidth() > 0) {
                return ((xf0Var.getWidth() / j.getWidth()) * 288.0f) / 268.0f;
            }
            return 0.77f;
        }
        return 0.77f;
    }

    public final void f0(ydd yddVar) {
        ((vbd) this.d.c).d1(2600L);
        if (B()) {
            float[] y = y(yddVar, Float.NaN, Float.NaN, true);
            RectF b0 = b0(yddVar);
            if (y != null && b0 != null) {
                yddVar.g.a((f(yddVar) * b0.width()) / V());
                yddVar.m.a(0.0f);
                yddVar.j.a(1.0f);
                float[] fArr = {b0.centerX(), b0.centerY()};
                this.s.mapPoints(fArr);
                J(yddVar, fArr, y, true);
                performHapticFeedback(3);
                return;
            }
            mdd j = j(yddVar);
            if (j != null) {
                j.animate().rotation(3.0f).setDuration(90L).withEndAction(new qdd(j, (byte) 0)).start();
            }
        }
    }

    public final void g(ydd yddVar) {
        yddVar.H = (byte) 0;
        yddVar.J = 0L;
        yddVar.g.a(1.0f);
        yddVar.h.a(1.0f);
        yddVar.i.a(0.0f);
        yddVar.m.a(0.0f);
        yddVar.j.a(0.0f);
        yddVar.k.a(0.0f);
        mdd j = j(yddVar);
        if (j != null) {
            j.animate().cancel();
            j.setScaleX(1.0f);
            j.setScaleY(1.0f);
        }
    }

    public final float h() {
        return (getHeight() - cm.M(64.0f)) - cm.n;
    }

    public final void h0() {
        if (!this.e1 && isAttachedToWindow()) {
            udd uddVar = this.I1;
            removeCallbacks(uddVar);
            postOnAnimation(uddVar);
        }
    }

    public final void i(mdd mddVar) {
        float f;
        ArrayList arrayList = this.h;
        if (!arrayList.contains(mddVar)) {
            arrayList.add(mddVar);
        }
        ydd w = w(mddVar.B0);
        if (w.H == 0) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        mddVar.k(w.R, false, f);
        h0();
    }

    public final mdd j(ydd yddVar) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mdd mddVar = (mdd) obj;
            if (mddVar.isAttachedToWindow() && mddVar.B0.address.equals(yddVar.a)) {
                return mddVar;
            }
        }
        return null;
    }

    public final void k() {
        if (!this.b && !this.i1) {
            this.h1 = true;
            odd oddVar = this.k1;
            cm.r(oddVar);
            cm.g3(oddVar, 1500L);
        }
    }

    public final void l() {
        this.U0 = null;
        this.T0 = null;
        Y(null, true);
        P();
        k();
    }

    public final boolean m(ydd yddVar) {
        if (b(yddVar) && G(this.a.getCurrentAccount(), yddVar.b.gift.slug)) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.C1);
        getViewTreeObserver().addOnPreDrawListener(this.D1);
        for (ydd yddVar : this.f.values()) {
            yddVar.c.H();
            yddVar.d.H();
        }
        h0();
    }

    @Override
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnScrollChangedListener(this.C1);
        getViewTreeObserver().removeOnPreDrawListener(this.D1);
        removeCallbacks(this.I1);
        removeCallbacks(this.E1);
        for (ydd yddVar : this.f.values()) {
            yddVar.c.J();
            yddVar.d.J();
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
        ydd yddVar;
        zdd zddVar = this;
        Canvas canvas2 = canvas;
        if (zddVar.B()) {
            float f8 = zddVar.R.a;
            int i3 = (f8 > 0.01f ? 1 : (f8 == 0.01f ? 0 : -1));
            RectF rectF2 = zddVar.L;
            ?? r10 = 0;
            Paint paint2 = zddVar.y;
            if (i3 < 0) {
                f2 = 0.0f;
                i = 0;
                f = 0.4f;
                f3 = 2.0f;
                f4 = 0.6f;
            } else {
                float max = Math.max(0.0f, Math.min(1.2f, zddVar.S.a));
                float l = Utilities.l(max);
                f = 0.4f;
                Paint paint3 = zddVar.K;
                paint3.setTextSize(cm.M(15.0f));
                f2 = 0.0f;
                f3 = 2.0f;
                float measureText = (((paint3.measureText(on6.M0(2131745927, null)) + cm.M(72.0f)) - cm.M(56.0f)) * max) + cm.M(56.0f);
                canvas2.save();
                f4 = 0.6f;
                canvas2.translate(zddVar.getWidth() / 2.0f, ((1.0f - f8) * cm.M(90.0f)) + zddVar.h());
                float f9 = (f8 * 0.4f) + 0.6f;
                canvas2.scale(f9, f9);
                int i4 = j6c.X5;
                e eVar = zddVar.a;
                paint2.setColor(lq2.f(l, j6c.u0(i4, eVar.getResourceProvider()), -1750963));
                paint2.setAlpha((int) (Utilities.l(f8) * 255.0f));
                float f10 = (-measureText) / 2.0f;
                float f11 = measureText / 2.0f;
                rectF2.set(f10, -cm.M(28.0f), f11, cm.M(28.0f));
                canvas2.drawRoundRect(rectF2, cm.M(28.0f), cm.M(28.0f), paint2);
                float M = (f10 + cm.M(30.0f)) * l;
                float M2 = cm.M(21.0f);
                int round = Math.round(zddVar.g0.a);
                bi9 bi9Var = zddVar.i0;
                bi9Var.J(round, false, false);
                float f12 = M - M2;
                i = 0;
                float f13 = -M2;
                float f14 = M + M2;
                bi9Var.setBounds((int) f12, (int) f13, (int) f14, (int) M2);
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(lq2.f(l, j6c.u0(j6c.A6, eVar.getResourceProvider()), -1), PorterDuff.Mode.SRC_IN);
                Paint paint4 = zddVar.h0;
                paint4.setColorFilter(porterDuffColorFilter);
                paint4.setAlpha((int) (Utilities.l(f8) * 255.0f));
                canvas2 = canvas;
                int saveLayer = canvas2.saveLayer(f12, f13, f14, M2, paint4);
                bi9Var.draw(canvas2);
                canvas2.restoreToCount(saveLayer);
                if (l > 0.02f) {
                    paint3.setColor(-1);
                    paint3.setAlpha((int) (Utilities.l((l - 0.4f) / 0.6f) * 255.0f));
                    Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
                    canvas2.save();
                    canvas2.clipRect(cm.M(22.0f) + M, -cm.M(28.0f), f11 - cm.M(16.0f), cm.M(28.0f));
                    canvas2.drawText(on6.M0(2131745927, null), M + cm.M(22.0f), (-(fontMetrics.ascent + fontMetrics.descent)) / 2.0f, paint3);
                    canvas2.restore();
                }
                canvas2.restore();
                r10 = 0;
            }
            paint2.setShader(r10);
            paint2.setColorFilter(r10);
            paint2.setAlpha(255);
            ArrayList H = zddVar.H();
            int size = H.size();
            int i5 = i;
            while (i5 < size) {
                int i6 = i5 + 1;
                ydd yddVar2 = (ydd) H.get(i5);
                xdd xddVar = yddVar2.e;
                xdd xddVar2 = yddVar2.i;
                float f15 = xddVar.a;
                float f16 = yddVar2.f.a;
                float V = zddVar.V() * yddVar2.g.a * yddVar2.h.a;
                float f17 = yddVar2.j.a;
                byte b = yddVar2.H;
                if (b == 1 && yddVar2.O && f17 > 0.3f) {
                    float[] M3 = zddVar.M(f15 + yddVar2.n.a, f16 + yddVar2.o.a);
                    float f18 = M3[i];
                    float f19 = M3[1];
                    V = cyb.A(f17, 0.15f, 1.0f, V);
                    f5 = f19;
                    f15 = f18;
                } else if (b == 3 || b == 4 || b == 5) {
                    f5 = f16;
                } else {
                    i5 = i6;
                }
                float f20 = V;
                Bitmap a = yddVar2.a();
                if (a != null) {
                    if (f20 >= 1.0f) {
                        canvas2.save();
                        canvas2.rotate(xddVar2.a, f15, f5);
                        Paint paint5 = paint2;
                        zddVar.u(canvas2, yddVar2, f15, (cm.M(5.0f) * f17) + cm.M(1.5f) + f5, cyb.A(f17, 0.04f, 1.0f, f20), f17, 0.0f, 1.0f);
                        canvas.restore();
                        float l2 = Utilities.l(yddVar2.m.a);
                        if (yddVar2.H == 4 && yddVar2.W > f4 && zddVar.j(yddVar2) != null) {
                            float l3 = Utilities.l((yddVar2.W - f4) / f);
                            float f21 = (1.0f - ((3.0f - (l3 * f3)) * (l3 * l3))) * 0.45f;
                            float l4 = (1.0f - (Utilities.l(-yddVar2.V) * f4)) * 0.55f;
                            if (l2 < 1.0f) {
                                paint5.setAlpha((int) ((1.0f - l2) * 255.0f));
                                i2 = size;
                                paint = paint5;
                                f7 = f20;
                                arrayList = H;
                                rectF = rectF2;
                                f6 = f5;
                                yddVar = yddVar2;
                                zddVar.r(canvas, yddVar2.v, f15, f6, f7, f21, l4, xddVar2.a, yddVar2.U, yddVar2.V);
                            } else {
                                f6 = f5;
                                i2 = size;
                                f7 = f20;
                                yddVar = yddVar2;
                                paint = paint5;
                                arrayList = H;
                                rectF = rectF2;
                            }
                            if (l2 > f2) {
                                paint.setAlpha((int) (l2 * 255.0f));
                                canvas2 = canvas;
                                r(canvas2, a, f15, f6, f7, f21, l4, xddVar2.a, yddVar.U, yddVar.V);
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
                            canvas2.rotate(xddVar2.a, f15, f22);
                            float f23 = f20 / f3;
                            rectF.set(f15 - f23, f22 - f23, f15 + f23, f23 + f22);
                            if (l2 < 1.0f) {
                                paint.setAlpha((int) ((1.0f - l2) * 255.0f));
                                rect = null;
                                canvas2.drawBitmap(yddVar2.v, (Rect) null, rectF, paint);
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
                        zddVar = this;
                    }
                } else {
                    zddVar = this;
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
        cm.E2(this.A1);
        cm.E2(this.B1);
        this.B1 = null;
        this.A1 = null;
        P();
        cm.r(this.k1);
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
        for (ydd yddVar : this.f.values()) {
            yddVar.c.J();
            yddVar.d.J();
        }
        this.h.clear();
    }

    public final void q(defpackage.ydd r12, float r13, float r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zdd.q(ydd, float, float):void");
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
                    fArr[i5 + 1] = fr1.g(f22, f7, f21 * f8, f26, f2) - (f24 * 0.15f);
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
        hcd hcdVar;
        Paint paint;
        RectF rectF6;
        int i2;
        zdd zddVar;
        Canvas canvas2;
        int i3;
        int i4;
        float f7;
        zdd zddVar2 = this;
        Canvas canvas3 = canvas;
        if (zddVar2.c1 > 0.0f) {
            Paint paint2 = zddVar2.y;
            paint2.setShader(null);
            paint2.setColorFilter(null);
            ArrayList arrayList = zddVar2.W;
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
                wdd wddVar = (wdd) obj;
                float f8 = wddVar.h / wddVar.f;
                if (f8 < 0.1f) {
                    f7 = f8 / 0.1f;
                } else {
                    float f9 = 1.0f - ((f8 - 0.1f) / 0.9f);
                    f7 = f9 * f9;
                }
                float A = cyb.A(f7, 0.4f, 0.6f, wddVar.e);
                paint2.setColor(-1);
                paint2.setAlpha((int) (Utilities.l(f7) * 130.0f));
                canvas3.save();
                canvas3.translate(wddVar.a, wddVar.b);
                canvas3.rotate(wddVar.g);
                zddVar2.a0.rewind();
                float f10 = -A;
                float f11 = f10 * 2.0f;
                zddVar2.a0.moveTo(0.0f, f11);
                float f12 = A * 0.35f;
                float f13 = f10 * 0.35f;
                zddVar2.a0.lineTo(f12, f13);
                float f14 = A * 2.0f;
                zddVar2.a0.lineTo(f14, 0.0f);
                zddVar2.a0.lineTo(f12, f12);
                zddVar2.a0.lineTo(0.0f, f14);
                zddVar2.a0.lineTo(f13, f12);
                zddVar2.a0.lineTo(f11, 0.0f);
                zddVar2.a0.lineTo(f13, f13);
                zddVar2.a0.close();
                canvas3.drawPath(zddVar2.a0, paint2);
                canvas3.restore();
            }
            paint2.setAlpha(255);
            ArrayList arrayList2 = zddVar2.n;
            int size2 = arrayList2.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList2.get(i6);
                i6++;
                vdd vddVar = (vdd) obj2;
                float l = f2 - Utilities.l(vddVar.c / 0.42f);
                float f15 = fr1.f(l, l, l, f2);
                Paint paint3 = zddVar2.J;
                paint3.setColor(i);
                paint3.setAlpha((int) (l * 90.0f));
                paint3.setStrokeWidth(cm.M(2.4f) * l);
                canvas3.drawCircle(vddVar.a, vddVar.b, cyb.A(f15, 0.43f, 0.42f, zddVar2.V()), paint3);
                f = f;
                i = -1;
                f2 = 1.0f;
            }
            float f16 = f;
            float l2 = Utilities.l(zddVar2.u1.a);
            if (l2 >= 0.01f && zddVar2.D()) {
                Paint paint4 = zddVar2.w1;
                paint4.setAlpha((int) (22.0f * l2));
                canvas3.drawPath(zddVar2.y1, paint4);
                float M = cm.M(6.0f);
                float M2 = cm.M(4.5f);
                float f17 = M + M2;
                DashPathEffect dashPathEffect = new DashPathEffect(new float[]{M, M2}, f17 - ((zddVar2.r1 * cm.M(18.0f)) % f17));
                Paint paint5 = zddVar2.v1;
                paint5.setPathEffect(dashPathEffect);
                paint5.setStrokeWidth(cm.M(3.2f));
                paint5.setColor(Color.argb((int) (40.0f * l2), 0, 18, 48));
                canvas3.drawPath(zddVar2.y1, paint5);
                paint5.setStrokeWidth(cm.M(1.8f));
                paint5.setColor(Color.argb((int) (l2 * 180.0f), 255, 255, 255));
                canvas3.drawPath(zddVar2.y1, paint5);
            }
            float A2 = y40.A(zddVar2.e0, 0.6f, zddVar2.f0, 10.0f);
            Matrix matrix = zddVar2.d0;
            matrix.setScale(zddVar2.c1 * 1.5f, 1.0f);
            matrix.postRotate(-24.0f);
            float f18 = zddVar2.c1;
            matrix.postTranslate(y40.y(A2, f18, 0.45f, (-f18) * 0.25f), 0.0f);
            zddVar2.c0.setLocalMatrix(matrix);
            hcd hcdVar2 = zddVar2.c;
            ArrayList<RectF> stickerObstacles = hcdVar2.getStickerObstacles();
            RectF rectF7 = stickerObstacles.get(0);
            RectF rectF8 = stickerObstacles.get(1);
            RectF rectF9 = stickerObstacles.get(2);
            RectF rectF10 = stickerObstacles.get(3);
            RectF rectF11 = stickerObstacles.get(4);
            RectF rectF12 = stickerObstacles.get(5);
            ArrayList H = zddVar2.H();
            int size3 = H.size();
            int i7 = 0;
            float f19 = 0.0f;
            float f20 = 0.0f;
            float f21 = 0.0f;
            float f22 = 0.0f;
            while (i7 < size3) {
                int i8 = i7 + 1;
                ydd yddVar = (ydd) H.get(i7);
                byte b = yddVar.H;
                xdd xddVar = yddVar.f;
                ArrayList arrayList3 = H;
                xdd xddVar2 = yddVar.e;
                hcd hcdVar3 = hcdVar2;
                xdd xddVar3 = yddVar.j;
                int i9 = size3;
                xdd xddVar4 = yddVar.i;
                Paint paint6 = paint2;
                xdd xddVar5 = yddVar.k;
                xdd xddVar6 = yddVar.p;
                if (b != 2 && (b != 1 || (yddVar.O && xddVar3.a > 0.3f))) {
                    rectF2 = rectF12;
                    rectF3 = rectF8;
                    rectF = rectF9;
                    rectF4 = rectF10;
                    rectF5 = rectF11;
                    rectF6 = rectF7;
                    hcdVar = hcdVar3;
                    paint = paint6;
                    zddVar = zddVar2;
                    canvas2 = canvas;
                } else {
                    Bitmap a = yddVar.a();
                    float f23 = yddVar.l.a;
                    float l3 = Utilities.l(yddVar.r.a);
                    rectF = rectF9;
                    rectF2 = rectF12;
                    float A3 = cyb.A(l3, 0.2f, 0.8f, (((1.0f - (yddVar.q.a * 0.9f)) * 0.04f * f23) + 1.0f) * zddVar2.V() * yddVar.g.a * yddVar.h.a);
                    if (a != null && A3 >= 1.0f) {
                        float max = Math.max(xddVar3.a, 0.7f * f23);
                        float M3 = (cm.M(9.0f) * max) + cm.M(1.5f);
                        RectF rectF13 = rectF8;
                        float sin = ((float) Math.sin(Math.toRadians(zddVar2.f0))) * M3 * 2.2f;
                        float sin2 = ((float) Math.sin(Math.toRadians(zddVar2.e0))) * M3 * 2.2f;
                        float f24 = xddVar2.a + yddVar.n.a + sin;
                        float M4 = ((xddVar.a + yddVar.o.a) + sin2) - (cm.M(4.0f) * max);
                        float f25 = xddVar2.a - (sin * 0.3f);
                        float f26 = (M3 * 0.22f) + (xddVar.a - (sin2 * 0.3f));
                        float l4 = Utilities.l((f23 * 1.5f) + (3.0f * max) + xddVar6.a + xddVar5.a);
                        RectF rectF14 = zddVar2.J1;
                        rectF14.set(Math.min(f24, f25) - A3, Math.min(M4, f26) - A3, Math.max(f24, f25) + A3, Math.max(M4, f26) + A3);
                        boolean intersects = RectF.intersects(rectF14, rectF10);
                        float f27 = A3 * f16;
                        rectF4 = rectF10;
                        RectF rectF15 = zddVar2.L;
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
                        canvas.rotate(xddVar4.a, f25, f26);
                        rectF3 = rectF13;
                        float f28 = xddVar6.a;
                        rectF2 = rectF2;
                        rectF5 = rectF11;
                        int i10 = i2;
                        u(canvas, yddVar, f25, f26, cyb.A(f28, 0.07f, (0.08f * max) + 0.97f, A3), Math.max(max, xddVar5.a * 0.5f), xddVar6.a, l4 * l3);
                        canvas.restore();
                        float f29 = f24 - A3;
                        float f30 = M4 - A3;
                        float f31 = f24 + A3;
                        float f32 = M4 + A3;
                        int saveLayer = canvas.saveLayer(f29, f30, f31, f32, null);
                        paint6.setAlpha((int) (l3 * 255.0f));
                        float f33 = xddVar5.a;
                        if (f33 > 0.004f) {
                            paint = paint6;
                            hcdVar = hcdVar3;
                            rectF6 = rectF7;
                            r(canvas, a, f24, M4, A3, f33, 1.0f, xddVar4.a, yddVar.U, yddVar.V);
                            zddVar = this;
                            canvas2 = canvas;
                            i3 = saveLayer;
                            i4 = i10;
                        } else {
                            zddVar = this;
                            canvas2 = canvas;
                            paint = paint6;
                            i3 = saveLayer;
                            i4 = i10;
                            hcdVar = hcdVar3;
                            rectF6 = rectF7;
                            canvas2.save();
                            canvas2.rotate(xddVar4.a, f24, M4);
                            float f34 = A3 / 2.0f;
                            rectF15.set(f24 - f34, M4 - f34, f24 + f34, f34 + M4);
                            canvas2.drawBitmap(a, (Rect) null, rectF15, paint);
                            canvas2.restore();
                        }
                        paint.setAlpha(255);
                        canvas2.drawRect(f29, f30, f31, f32, zddVar.b0);
                        canvas2.restoreToCount(i3);
                        if (intersects) {
                            if (intersects) {
                                hcdVar.h(zddVar.c1, zddVar.d1, zddVar.M);
                                canvas2.drawPath(zddVar.M, zddVar.K1);
                            }
                            canvas2.restoreToCount(i4);
                        }
                    } else {
                        rectF3 = rectF8;
                        rectF4 = rectF10;
                        rectF5 = rectF11;
                        hcdVar = hcdVar3;
                        paint = paint6;
                        rectF6 = rectF7;
                        canvas3 = canvas;
                        f22 = f22;
                        zddVar2 = zddVar2;
                        f20 = f20;
                        hcdVar2 = hcdVar;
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
                zddVar2 = zddVar;
                hcdVar2 = hcdVar;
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
            zdd zddVar3 = zddVar2;
            Canvas canvas4 = canvas3;
            hcd hcdVar4 = hcdVar2;
            float f35 = f20;
            float f36 = f22;
            ydd yddVar2 = zddVar3.l0;
            if (yddVar2 != null && yddVar2.H == 2) {
                float f37 = yddVar2.e.a + yddVar2.n.a;
                float f38 = yddVar2.f.a + yddVar2.o.a;
                float Q = (zddVar3.Q(yddVar2) * 0.5f) + cm.M(9.0f);
                Paint paint7 = zddVar3.n0;
                paint7.setColor(-1);
                Paint.Style style = Paint.Style.STROKE;
                paint7.setStyle(style);
                paint7.setStrokeCap(Paint.Cap.ROUND);
                paint7.setStrokeWidth(cm.M(2.0f));
                if (paint7.getPathEffect() == null) {
                    paint7.setPathEffect(new DashPathEffect(new float[]{cm.M(10.0f), cm.M(10.0f)}, 0.5f));
                }
                paint7.setShadowLayer(cm.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint8 = zddVar3.p0;
                f3 = f36;
                paint8.setColor(-1);
                paint8.setStyle(style);
                paint8.setStrokeWidth(cm.M(2.66f));
                paint8.setShadowLayer(cm.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint9 = zddVar3.o0;
                paint9.setColor(-15033089);
                canvas4.save();
                canvas4.rotate(yddVar2.i.a, f37, f38);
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
                    canvas.drawCircle(f43, f38, cm.M(5.66f), paint8);
                    canvas.drawCircle(f43, f38, cm.M(4.66f), paint9);
                }
                canvas.restore();
            } else {
                f3 = f36;
                f4 = f35;
                f5 = f21;
            }
            ecd ecdVar = hcdVar4.R;
            float round = Math.round(f3 * 20.0f) / 20.0f;
            if (round != hcdVar4.N) {
                hcdVar4.N = round;
                hcdVar4.L.invalidate();
            }
            if (Math.max(f5, f19) > 0.0f) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            if (f6 != hcdVar4.h) {
                hcdVar4.h = f6;
                ecdVar.invalidate();
            }
            float round2 = Math.round(f19 * 20.0f) / 20.0f;
            float round3 = Math.round(f4 * 20.0f) / 20.0f;
            if (round2 != hcdVar4.i0) {
                hcdVar4.i0 = round2;
                ecdVar.invalidate();
                hcdVar4.S.invalidate();
            }
            if (round3 != hcdVar4.j0) {
                hcdVar4.j0 = round3;
                hcdVar4.K.invalidate();
            }
        }
    }

    public final void t(Canvas canvas, ydd yddVar, float f, float f2, boolean z) {
        float f3;
        ImageReceiver imageReceiver = yddVar.d;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = yddVar.t;
        Bitmap m = imageReceiver.m();
        if (m != null && stargiftattributebackdrop != null) {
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
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(stargiftattributebackdrop.pattern_color | (-16777216), PorterDuff.Mode.SRC_IN);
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
                    float B = f * f11 * cyb.B(l, 2.0f, 3.0f, l * l);
                    if (i6 >= 0) {
                        float l2 = Utilities.l((f2 - Utilities.t(f9, f10, this.Z0 * this.c1, this.a1 * this.d1)) / cm.M(120.0f));
                        if (z) {
                            f12 = cyb.B(l2, 0.8f, 1.0f, f12);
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

    public final void u(Canvas canvas, ydd yddVar, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f6 > 0.01f && yddVar.w != null) {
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
            float l = Utilities.l(yddVar.m.a);
            paint.setAlpha((int) (l * Utilities.l((f5 * 0.12f) + (f4 * (-0.049999997f)) + 0.16f) * 255.0f * f6));
            canvas.drawBitmap(yddVar.w, (Rect) null, rectF, paint);
            paint.setColor(-1);
            paint.setAlpha(alpha);
        }
    }

    public final ydd w(TL_wallet.nftItem nftitem) {
        String str = nftitem.address;
        LinkedHashMap linkedHashMap = this.f;
        ydd yddVar = (ydd) linkedHashMap.get(str);
        if (yddVar == null) {
            yddVar = new ydd(this, nftitem);
            linkedHashMap.put(nftitem.address, yddVar);
        }
        yddVar.b = nftitem;
        return yddVar;
    }

    public final void x(float r19, float r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zdd.x(float, float, boolean):void");
    }

    public final float[] y(ydd yddVar, float f, float f2, boolean z) {
        boolean z2;
        float f3;
        float f4;
        float f5;
        ArrayList arrayList;
        float min;
        float f6;
        float f7;
        if (!z) {
            yddVar.N = false;
            return new float[]{f, f2, yddVar.h.b};
        }
        ArrayList<RectF> stickerObstacles = this.c.getStickerObstacles();
        float f8 = this.c1 * 0.012f;
        int size = stickerObstacles.size();
        int i = 0;
        while (i < size) {
            RectF rectF = stickerObstacles.get(i);
            i++;
            float f9 = -f8;
            rectF.inset(f9, f9);
        }
        stickerObstacles.get(2).left -= this.c1 * 0.035f;
        float M = cm.M(32.0f) / V();
        float f10 = yddVar.h.b;
        yddVar.N = false;
        ArrayList arrayList2 = new ArrayList();
        for (ydd yddVar2 : this.f.values()) {
            if (yddVar2 != yddVar && yddVar2.b()) {
                arrayList2.add(yddVar2);
            }
        }
        if (!Float.isNaN(f) && !Float.isNaN(f2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && yddVar == this.o1 && this.q1 != null && arrayList2.isEmpty()) {
            return (float[]) this.q1.clone();
        }
        if (!z2) {
            f3 = this.c1 * 0.6f;
            f4 = this.d1 * 0.68f;
        } else {
            f3 = f;
            f4 = f2;
        }
        Random random = new Random((System.nanoTime() / 400000000) + (arrayList2.size() * 31) + (yddVar.a.hashCode() * 7919));
        float e = wz8.e(random, 0.04f, 0.05f);
        float f11 = 0.5f;
        float nextFloat = (((random.nextFloat() - 0.5f) * 0.08f) + 0.5f) * this.c1;
        float nextFloat2 = this.d1 * (((random.nextFloat() - 0.5f) * 0.08f) + 0.55f);
        float V = V() * M * 0.5f;
        float f12 = -3.4028235E38f;
        float[] fArr = null;
        float f13 = V;
        while (f13 <= this.d1 - V) {
            float f14 = f11;
            float f15 = V;
            while (true) {
                float f16 = this.c1;
                if (f15 <= f16 - V) {
                    float min2 = Math.min(Math.min(f15, f16 - f15), Math.min(f13, this.d1 - f13));
                    float f17 = e;
                    float min3 = Math.min(Math.max(0.74f, 1.0f - (arrayList2.size() * e)) * f10, min2 / (V() * f14));
                    int size2 = stickerObstacles.size();
                    float f18 = M;
                    float f19 = f10;
                    int i2 = 0;
                    float f20 = Float.MAX_VALUE;
                    while (i2 < size2) {
                        ArrayList<RectF> arrayList3 = stickerObstacles;
                        RectF rectF2 = stickerObstacles.get(i2);
                        f20 = Math.min(f20, Utilities.t(f15, f13, Math.max(rectF2.left, Math.min(rectF2.right, f15)), Math.max(rectF2.top, Math.min(rectF2.bottom, f13))));
                        i2++;
                        stickerObstacles = arrayList3;
                        z2 = z2;
                    }
                    ArrayList<RectF> arrayList4 = stickerObstacles;
                    boolean z3 = z2;
                    float min4 = Math.min(min3, f20 / (V() * 0.44f));
                    int i3 = 0;
                    for (int size3 = arrayList2.size(); i3 < size3; size3 = size3) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        ydd yddVar3 = (ydd) obj;
                        min4 = Math.min(min4, (Utilities.t(f15, f13, yddVar3.e.b, yddVar3.f.b) / (V() * 0.29f)) - yddVar3.h.b);
                    }
                    float l = ((Utilities.l((min2 - ((V() * f14) * min4)) / cm.M(14.0f)) * 0.1f) + 0.9f) * min4;
                    if (l < f18) {
                        arrayList = arrayList2;
                    } else {
                        if (arrayList2.isEmpty()) {
                            float f21 = this.c1 * 0.6f;
                            float z4 = nk4.z(f3, f21, 0.2f, f21);
                            float f22 = this.d1 * 0.68f;
                            f7 = (random.nextFloat() * cm.M(5.0f)) + (V() * 1.1f * l) + (Utilities.t(f15, f13, z4, nk4.z(f4, f22, 0.2f, f22)) * (-0.45f));
                            f5 = l;
                            arrayList = arrayList2;
                        } else {
                            float f23 = f13 * l * l;
                            float f24 = l * l;
                            int size4 = arrayList2.size();
                            float f25 = f15 * l * l;
                            int i4 = 0;
                            float f26 = Float.MAX_VALUE;
                            float f27 = 0.0f;
                            while (i4 < size4) {
                                Object obj2 = arrayList2.get(i4);
                                int i5 = i4 + 1;
                                ydd yddVar4 = (ydd) obj2;
                                float f28 = l;
                                xdd xddVar = yddVar4.e;
                                int i6 = size4;
                                xdd xddVar2 = yddVar4.h;
                                ArrayList arrayList5 = arrayList2;
                                xdd xddVar3 = yddVar4.f;
                                f26 = Math.min(f26, Utilities.t(f15, f13, xddVar.b, xddVar3.b) - ((xddVar2.b + f28) * (V() * 0.4f)));
                                float f29 = xddVar2.b;
                                float f30 = f29 * f29;
                                float f31 = yddVar4.e.b;
                                f25 = (f31 * f30) + f25;
                                f23 = (xddVar3.b * f30) + f23;
                                f24 += f30;
                                f27 = Math.max(0.0f, 1.0f - (Math.abs(xddVar3.b - f13) / (V() * 0.12f))) + Math.max(0.0f, 1.0f - (Math.abs(f31 - f15) / (V() * 0.12f))) + f27;
                                l = f28;
                                i4 = i5;
                                size4 = i6;
                                arrayList2 = arrayList5;
                            }
                            f5 = l;
                            arrayList = arrayList2;
                            float f32 = f23;
                            if (f26 < 0.0f) {
                                min = f26 * 2.5f;
                            } else {
                                min = Math.min(f26, V() * 0.3f);
                            }
                            float nextFloat3 = (random.nextFloat() * cm.M(10.0f)) + (((((Math.min(Math.min(min2, f20), V()) * 0.2f) + ((V() * (f5 * 0.9f)) + (min * 1.2f))) - (Utilities.t(f25 / f24, f32 / f24, nextFloat, nextFloat2) * 0.35f)) - ((V() * f27) * 0.08f)) - (Utilities.t(f15, f13, this.c1 * f14, this.d1 * 0.55f) * 0.04f));
                            if (z3) {
                                f6 = Utilities.t(f15, f13, f3, f4) * 0.04f;
                            } else {
                                f6 = 0.0f;
                            }
                            f7 = nextFloat3 - f6;
                        }
                        if (f7 > f12) {
                            f12 = f7;
                            fArr = new float[]{f15, f13, f5};
                        }
                    }
                    f15 += cm.M(5.0f);
                    e = f17;
                    M = f18;
                    f10 = f19;
                    stickerObstacles = arrayList4;
                    z2 = z3;
                    arrayList2 = arrayList;
                }
            }
            f13 += cm.M(5.0f);
            f11 = f14;
            e = e;
        }
        return fArr;
    }
}
