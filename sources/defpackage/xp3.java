package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.a;
import org.telegram.ui.Components.d;
import org.telegram.ui.Dictation.DictationAsr;
public final class xp3 implements yq3 {
    public static final f73 J0 = new f73(0.3d, 0.0d, 0.2d, 1.0d);
    public static final String[] K0 = {"tinylid: no verdict yet"};
    public ValueAnimator B0;
    public er3 F;
    public yu1 F0;
    public zq3 G;
    public float G0;
    public vo3 H;
    public ValueAnimator H0;
    public int I;
    public String J;
    public String L;
    public boolean M;
    public int O;
    public boolean P;
    public float Q;
    public float R;
    public long S;
    public float U;
    public long V;
    public long W;
    public long X;
    public boolean Y;
    public gn Z;
    public nq3 a;
    public long b;
    public ac2 b0;
    public float c;
    public float c0;
    public boolean d;
    public ValueAnimator d0;
    public gn e;
    public final d f;
    public boolean g0;
    public final Context h;
    public float[] i0;
    public float[] j0;
    public int k0;
    public String m0;
    public final rxb n;
    public int o0;
    public boolean p0;
    public long q0;
    public long r0;
    public aq3 s;
    public long s0;
    public mq3 w;
    public LinearGradient x0;
    public boolean y0;
    public float z0;
    public byte r = 0;
    public final bq3 x = new bq3();
    public final RectF y = new RectF();
    public final int[] E = new int[2];
    public uo3 K = vo3.c;
    public String N = "";
    public long T = -100000;
    public final RectF a0 = new RectF();
    public int e0 = -6440822;
    public final yc3 f0 = new yc3((byte) 21);
    public final d7 h0 = new d7(this, (byte) 16);
    public final rp3 l0 = new rp3(this, (byte) 7);
    public final rp3 n0 = new rp3(this, (byte) 8);
    public final p1 t0 = new p1(this, (byte) 23);
    public final rp3 u0 = new rp3(this, (byte) 9);
    public final rp3 v0 = new rp3(this, (byte) 10);
    public final rp3 w0 = new rp3(this, (byte) 11);
    public final Matrix A0 = new Matrix();
    public final int[] C0 = new int[2];
    public final int[] D0 = new int[2];
    public final float[] E0 = new float[2];
    public final ks I0 = new ks(this, (byte) 2);

    public xp3(Context context, d dVar) {
        this.h = context;
        this.f = dVar;
        this.n = dVar.a.K4;
    }

    public static java.lang.String C(java.lang.String r3, java.lang.String r4, java.util.Locale r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp3.C(java.lang.String, java.lang.String, java.util.Locale):java.lang.String");
    }

    public static void K(TLRPC.TL_error tL_error) {
        m41 Y = m41.Y();
        if (Y == null) {
            return;
        }
        if (tL_error != null) {
            if (!"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                Y.g0(tL_error, false);
                return;
            } else {
                Y.I(2131624214, fi6.M0(2131754986, null), bm.V2(fi6.M0(2131754987, null))).j();
                return;
            }
        }
        zf4.b("Dictation: style request failed (no error from the server)");
    }

    public static String L(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        hp3 W = DictationAsr.W(language);
        if (W != null && W.d(language).length >= 2) {
            return R(DictationAsr.x0(W, language));
        }
        return t(str);
    }

    public static String R(String str) {
        String S = S(str);
        if (S == null) {
            return t(str);
        }
        return t(str) + " (" + S + ")";
    }

    public static String S(String str) {
        String str2;
        String[] split = str.split("-");
        if (split.length < 2) {
            return null;
        }
        StringBuilder sb = new StringBuilder("Language");
        for (String str3 : split) {
            sb.append(g(str3));
        }
        String K02 = fi6.K0(sb.toString());
        if (!TextUtils.isEmpty(K02)) {
            return K02;
        }
        Locale locale = fi6.D0().y;
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        boolean z = true;
        for (int i = 1; i < split.length; i++) {
            if (split[i].matches("[A-Za-z]{4}")) {
                str2 = C(split[0], split[i], locale);
            } else {
                if (split[i].matches("[A-Za-z]{2}|[0-9]{3}")) {
                    str2 = new Locale.Builder().setRegion(split[i]).build().getDisplayCountry(locale);
                }
                str2 = null;
            }
            z = (TextUtils.isEmpty(str2) || str2.equalsIgnoreCase(split[i])) ? false : false;
            if (i > 1) {
                sb2.append(", ");
                sb3.append(", ");
            }
            if (str2 != null && !str2.isEmpty()) {
                sb2.append(str2.substring(0, 1).toUpperCase(locale));
                sb2.append(str2.substring(1));
            }
            sb3.append(g(split[i]));
        }
        if (z) {
            return sb2.toString();
        }
        return sb3.toString();
    }

    public static String g(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String substring = str.substring(0, 1);
        Locale locale = Locale.ROOT;
        sb.append(substring.toUpperCase(locale));
        sb.append(str.substring(1).toLowerCase(locale));
        return sb.toString();
    }

    public static String[] h(String[] strArr, float[] fArr, int i) {
        String format;
        if (strArr != null && fArr != null && strArr.length == fArr.length) {
            int length = fArr.length;
            Integer[] numArr = new Integer[length];
            for (int i2 = 0; i2 < length; i2++) {
                numArr[i2] = Integer.valueOf(i2);
            }
            Arrays.sort(numArr, new yo3(fArr, (byte) 1));
            int i3 = 0;
            while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
                i3++;
            }
            String[] strArr2 = new String[i3 + 1];
            StringBuilder sb = new StringBuilder("tinylid: ");
            if (i < 1000) {
                format = ds1.q(i, " ms");
            } else {
                format = String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f));
            }
            strArr2[0] = o40.l(sb, format, " of speech");
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i4 + 1;
                strArr2[i5] = String.format(Locale.US, "%-6s %5.1f%%", strArr[numArr[i4].intValue()], Float.valueOf(fArr[numArr[i4].intValue()] * 100.0f));
                i4 = i5;
            }
            return strArr2;
        }
        return K0;
    }

    public static String t(String str) {
        String str2;
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        Locale locale = fi6.D0().y;
        if (locale != null) {
            str2 = new Locale(language).getDisplayLanguage(locale);
        } else {
            str2 = null;
        }
        if (str2 != null && !str2.isEmpty() && !str2.equalsIgnoreCase(language)) {
            return str2.substring(0, 1).toUpperCase(locale) + str2.substring(1);
        }
        String G0 = qdc.G0(language);
        if (G0 != null) {
            return G0;
        }
        return language;
    }

    public static int x(int i, int i2, boolean z) {
        int i3;
        int i4 = i | (-16777216);
        int i5 = i2 | (-16777216);
        int i6 = i4;
        for (int i7 = 1; i7 <= 20 && hp2.g(i6, i5) < 4.5d; i7++) {
            if (z) {
                i3 = -1;
            } else {
                i3 = -16777216;
            }
            i6 = hp2.f(i7 * 0.04f, i4, i3);
        }
        return i6;
    }

    public final String A(String str) {
        String str2;
        String str3 = "";
        if (str == null) {
            str = "";
        }
        this.N = str;
        if (this.O <= 0) {
            return str;
        }
        int length = str.length();
        int i = this.O;
        if (length <= i) {
            str2 = "";
        } else {
            str2 = str.substring(i);
        }
        int i2 = 0;
        while (i2 < str2.length() && Character.isWhitespace(str2.charAt(i2))) {
            i2++;
        }
        String substring = str2.substring(i2);
        if (substring.isEmpty()) {
            return "";
        }
        if (this.P) {
            str3 = " ";
        }
        return str3.concat(substring);
    }

    public final String B() {
        Editable text = this.f.a.F0.getText();
        if (text == null) {
            return "";
        }
        return text.subSequence(Math.min(this.I, text.length()), text.length()).toString();
    }

    public final void D(String str) {
        zq3 zq3Var;
        DictationAsr.o0(str);
        DictationAsr.u(DictationAsr.W(str), str);
        this.w.setLanguage(L(str));
        if (this.r == 1 && (zq3Var = this.G) != null) {
            zq3Var.m(str);
        }
    }

    public final void E() {
        zf4.b("Dictation: send from listening (" + z() + " chars)");
        zq3 zq3Var = this.G;
        if (zq3Var != null) {
            zq3Var.c();
        }
        this.G = null;
        bm.r(this.t0);
        this.F.a();
        this.s.setStopIsland(false);
        d dVar = this.f;
        dVar.d(null);
        G(false);
        this.Q = 0.0f;
        this.w.setIsland(false);
        this.w.setSettings(false);
        this.w.setStopMode(false);
        H();
        F(false);
        J(0);
        this.c0 = 0.0f;
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        dVar.e(0.0f);
        this.s.e();
        dVar.b();
        dVar.a.D1();
    }

    public final void F(boolean z) {
        az1 az1Var = this.f.a.F0;
        if (az1Var != null && z && az1Var != null) {
            az1Var.invalidate();
        }
    }

    public final void G(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.Y = z;
        ac2 ac2Var = this.b0;
        if (ac2Var != null) {
            ac2Var.invalidate();
        }
    }

    public final void H() {
        es1 es1Var;
        yu1 yu1Var;
        gw1 gw1Var = this.f.a.E3;
        if (gw1Var != null) {
            es1Var = gw1Var.A0;
        } else {
            es1Var = null;
        }
        if (es1Var == null || (yu1Var = this.F0) == null) {
            return;
        }
        if (yu1Var != es1Var) {
            ks ksVar = this.I0;
            if (yu1Var != null) {
                yu1Var.u0(ksVar);
            }
            this.F0 = es1Var;
            es1Var.i(ksVar);
        }
        ValueAnimator valueAnimator = this.H0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G0, 0.0f);
        this.H0 = ofFloat;
        ofFloat.addUpdateListener(new pp3(this, (byte) 2));
        this.H0.addListener(new zi2(this, (byte) 15));
        this.H0.setDuration(300L);
        this.H0.setInterpolator(f73.h);
        this.H0.start();
    }

    public final void I(float f, float f2) {
        aq3 aq3Var = this.s;
        if (aq3Var != null && (aq3Var.a1 != f || aq3Var.Z0 != f2)) {
            aq3Var.a1 = f;
            aq3Var.Z0 = f2;
            aq3Var.invalidate();
        }
        mq3 mq3Var = this.w;
        if (mq3Var != null) {
            if (mq3Var.m0 != f || mq3Var.l0 != f2) {
                mq3Var.m0 = f;
                mq3Var.l0 = f2;
                mq3Var.invalidate();
            }
        }
    }

    public final void J(int i) {
        this.r = i;
        az1 az1Var = this.f.a.F0;
        if (az1Var != null) {
            az1Var.o1 = s();
        }
    }

    public final void M(boolean z) {
        int length;
        boolean z2;
        boolean z3;
        String str;
        String str2;
        boolean z4;
        long j;
        vo3 vo3Var;
        byte b = this.r;
        if (b != 1 && b != 2) {
            this.p0 = z;
            if (b == 4 && (vo3Var = this.H) != null) {
                vo3Var.b();
            }
            n();
            ValueAnimator valueAnimator = this.B0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            String[] strArr = null;
            this.B0 = null;
            d dVar = this.f;
            ChatActivityEnterView chatActivityEnterView = dVar.a;
            chatActivityEnterView.A1 = 0.0f;
            chatActivityEnterView.v2();
            Editable text = dVar.a.F0.getText();
            byte b2 = this.r;
            if (b2 == 3 || b2 == 4) {
                this.w.a();
                this.w.setIsland(false);
                this.w.setRevert(false);
                this.w.setSettings(false);
                H();
                er3 er3Var = this.F;
                if (er3Var != null) {
                    er3Var.f(false);
                }
            }
            this.J = null;
            this.K = vo3.c;
            if (text == null) {
                length = 0;
            } else {
                length = text.length();
            }
            if (length > 0 && !Character.isWhitespace(text.charAt(length - 1))) {
                this.M = true;
                text.append(' ');
                this.M = false;
                length++;
            }
            this.I = length;
            this.N = "";
            this.O = 0;
            this.P = false;
            J(1);
            dVar.b();
            this.V = SystemClock.uptimeMillis();
            bm.r(this.l0);
            rp3 rp3Var = this.n0;
            DictationAsr.f0(rp3Var);
            DictationAsr.j(rp3Var);
            Q(true);
            if (!z) {
                b(1.0f, 220L, f73.h);
            }
            bm.r(this.u0);
            aq3 aq3Var = this.s;
            float[] fArr = this.i0;
            int i = this.o0;
            aq3Var.getClass();
            if (fArr != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            aq3Var.R = z2;
            if (z2) {
                aq3Var.S = fArr[0] - aq3Var.getLeft();
                aq3Var.T = fArr[1] - aq3Var.getTop();
                aq3Var.U.setColor(i);
            }
            aq3 aq3Var2 = this.s;
            float[] fArr2 = this.j0;
            int i2 = this.k0;
            int[] iArr = aq3Var2.o0;
            if (fArr2 != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            aq3Var2.A0 = z3;
            if (z3) {
                aq3Var2.getLocationInWindow(iArr);
                aq3Var2.B0 = fArr2[0] - iArr[0];
                aq3Var2.C0 = fArr2[1] - iArr[1];
                aq3Var2.D0 = fArr2[2];
                aq3Var2.E0 = i2;
                aq3Var2.F0 = 0L;
                Drawable drawable = aq3Var2.J0;
                if (drawable == null) {
                    drawable = aq3Var2.getResources().getDrawable(2131231514).mutate();
                    aq3Var2.J0 = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            if (this.j0 == null) {
                str = "null";
            } else {
                str = ((int) this.j0[0]) + "," + ((int) this.j0[1]) + " r" + ((int) this.j0[2]);
            }
            zf4.b("Dictation: commit morph from circle ".concat(str));
            this.j0 = null;
            this.i0 = null;
            if (!z) {
                this.s.setShown(true);
                this.s.setRightMode(0);
            }
            this.x.f();
            G(true);
            F(true);
            if (!z) {
                this.s.setStopIsland(true);
            }
            String s0 = DictationAsr.s0();
            mq3 mq3Var = this.w;
            if (s0 != null) {
                str2 = L(s0);
            } else {
                str2 = null;
            }
            mq3Var.setLanguage(str2);
            mq3 mq3Var2 = this.w;
            if (DictationAsr.M()) {
                strArr = K0;
            }
            mq3Var2.setDetected(strArr);
            this.w.setSettings(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.s0 = uptimeMillis;
            this.r0 = uptimeMillis;
            this.V = uptimeMillis;
            this.q0 = 0L;
            if (!z) {
                bm.g3(this.t0, 300L);
            }
            if (ij7.e1().getInt("design_dictation_mode", 1) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            ChatActivityEnterView chatActivityEnterView2 = dVar.a;
            zq3 zq3Var = new zq3(this.h, chatActivityEnterView2.R, chatActivityEnterView2.F3, z4, this);
            this.G = zq3Var;
            zq3Var.A = true;
            zf4.b("Dictation: start simulated=" + z4);
            zq3 zq3Var2 = this.G;
            zq3Var2.i();
            uj3 uj3Var = new uj3(this, zq3Var2, (byte) 16);
            if (!z4 && !z) {
                j = 420;
            } else {
                j = 120;
            }
            bm.g3(uj3Var, j);
        }
    }

    public final ArrayList N() {
        n();
        ArrayList arrayList = new ArrayList();
        arrayList.add(vo3.c);
        arrayList.addAll(this.H.c());
        return arrayList;
    }

    public final void O() {
        Editable text = this.f.a.F0.getText();
        if (text != null && text.length() > 0 && text.length() == this.I && Character.isWhitespace(text.charAt(text.length() - 1))) {
            this.M = true;
            text.delete(text.length() - 1, text.length());
            this.M = false;
        }
    }

    public final void P() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        Drawable backgroundImage;
        if (!this.g0) {
            this.g0 = true;
            ArrayList arrayList = cq3.g;
            yc3 yc3Var = this.f0;
            if (!arrayList.contains(yc3Var)) {
                arrayList.add(yc3Var);
            }
        }
        try {
            jwa jwaVar = this.f.a.b2;
            if (jwaVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z && (backgroundImage = jwaVar.getBackgroundImage()) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(8, 8, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Rect rect = new Rect(backgroundImage.getBounds());
                backgroundImage.setBounds(0, 0, 8, 8);
                backgroundImage.draw(canvas);
                backgroundImage.setBounds(rect);
                long j = 0;
                long j2 = 0;
                long j3 = 0;
                for (int i6 = 0; i6 < 8; i6++) {
                    for (int i7 = 0; i7 < 8; i7++) {
                        int pixel = createBitmap.getPixel(i7, i6);
                        j += Color.red(pixel);
                        j2 += Color.green(pixel);
                        j3 += Color.blue(pixel);
                    }
                }
                createBitmap.recycle();
                this.e0 = Color.rgb((int) (j / 64), (int) (j2 / 64), (int) (j3 / 64));
            }
        } catch (Throwable unused) {
        }
        int i8 = vxb.X5;
        rxb rxbVar = this.n;
        int u0 = vxb.u0(i8, rxbVar);
        boolean c = bq3.c(u0);
        bq3 bq3Var = this.x;
        if (bq3Var.h != c) {
            bq3Var.h = c;
        }
        int i9 = vxb.Je;
        bq3.h(vxb.u0(i9, rxbVar));
        bq3Var.g(this.e0, vxb.u0(i9, rxbVar));
        int[] iArr = bq3Var.B;
        int i10 = iArr[0];
        int i11 = iArr[1];
        if (r45.e != i10 || r45.f != i11) {
            r45.e = i10;
            r45.f = i11;
            Arrays.fill(r45.g[0], (Object) null);
        }
        if (this.s != null) {
            int u02 = vxb.u0(i9, rxbVar) | (-16777216);
            aq3 aq3Var = this.s;
            int f = hp2.f(0.1f, u02, iArr[6]);
            int i12 = iArr[4];
            aq3Var.e1 = u02;
            aq3Var.f1 = f;
            aq3Var.g1 = i12;
            if (!aq3Var.p0) {
                aq3Var.q0 = u02;
                aq3Var.r0 = f;
                aq3Var.s0 = null;
                aq3Var.invalidate();
            }
            this.s.setDayIconBase(vxb.u0(vxb.Fl, rxbVar));
        }
        this.x0 = null;
        ac2 ac2Var = this.b0;
        if (ac2Var != null) {
            ac2Var.invalidate();
        }
        aq3 aq3Var2 = this.s;
        if (aq3Var2 != null) {
            int i13 = vxb.Fl;
            int u03 = vxb.u0(i13, rxbVar);
            int u04 = vxb.u0(i9, rxbVar);
            aq3Var2.d.setColor(u03);
            aq3Var2.e.setColor(u04);
            aq3Var2.f.setColor(u04);
            aq3Var2.invalidate();
            aq3 aq3Var3 = this.s;
            int u05 = vxb.u0(i13, rxbVar);
            Paint paint = aq3Var3.d0;
            Paint paint2 = aq3Var3.c0;
            aq3Var3.p0 = c;
            if (c) {
                i = bq3.e(-13665281);
            } else {
                i = aq3Var3.e1;
            }
            aq3Var3.q0 = i;
            if (c) {
                i2 = bq3.e(-7447553);
            } else {
                i2 = aq3Var3.f1;
            }
            aq3Var3.r0 = i2;
            aq3Var3.s0 = null;
            Paint paint3 = aq3Var3.b0;
            if (c) {
                i3 = 1714435648;
            } else {
                i3 = -1493172225;
            }
            paint3.setColor(i3);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(bm.O(0.66f));
            if (c) {
                i4 = 654311423;
            } else {
                i4 = 436207616;
            }
            paint2.setColor(i4);
            paint.setColor(16777216);
            float O = bm.O(1.0f);
            float O2 = bm.O(0.33333334f);
            if (c) {
                i5 = 1711276032;
            } else {
                i5 = 855638016;
            }
            paint.setShadowLayer(O, 0.0f, O2, i5);
            aq3Var3.e0.setColor(u05);
            aq3Var3.invalidate();
            this.s.setSendIconColor(vxb.u0(vxb.Nf, rxbVar));
        }
        er3 er3Var = this.F;
        if (er3Var != null) {
            er3Var.c(x(vxb.u0(i9, rxbVar), u0, c), vxb.u0(vxb.Fe, rxbVar), c);
        }
        mq3 mq3Var = this.w;
        if (mq3Var != null) {
            mq3Var.f();
        }
    }

    public final void Q(boolean z) {
        long[] jArr;
        String concat;
        if (!DictationAsr.U(new long[2])) {
            concat = null;
        } else {
            concat = " ".concat(fi6.a0(null, null, 2131744888, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d)))));
        }
        if (z || !TextUtils.equals(concat, this.m0)) {
            this.m0 = concat;
            d dVar = this.f;
            if (concat == null) {
                dVar.d(fi6.M0(2131744873, null));
                return;
            }
            String M0 = fi6.M0(2131744887, null);
            ChatActivityEnterView chatActivityEnterView = dVar.a;
            chatActivityEnterView.V1("", true);
            az1 az1Var = chatActivityEnterView.F0;
            if (az1Var != null) {
                az1Var.r(TextUtils.concat(M0, concat));
            }
        }
    }

    @Override
    public final void a(String str, String str2) {
        if (!s()) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            String A = A(str);
            if (this.O <= 0 || !A.isEmpty()) {
                this.M = true;
                this.F.e(this.I, -1, A);
                this.M = false;
            }
        }
        er3 er3Var = this.F;
        Editable editableText = er3Var.a.getEditableText();
        if (editableText != null) {
            er3Var.d(editableText, editableText.length());
        }
        d dVar = this.f;
        az1 az1Var = dVar.a.F0;
        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
        if (inputMethodManager != null && az1Var != null) {
            inputMethodManager.restartInput(az1Var);
        }
        this.G = null;
        if (str2 != null) {
            zf4.b("Dictation: stopped with error: ".concat(str2));
        }
        if (z() <= 0 && (this.O <= 0 || dVar.a.F0.getText().toString().trim().length() <= 0)) {
            m();
            O();
            this.w.setIsland(false);
            this.w.setSettings(false);
            this.w.setStopMode(false);
            H();
            J(0);
            dVar.b();
            return;
        }
        J(3);
        dVar.b();
        this.I = 0;
        this.s.setCancelShown(false);
        if (!this.p0) {
            k();
        }
        this.s.setHandOff(true);
        this.s.setRightMode(2);
        dVar.d(null);
        G(false);
        this.Q = 0.0f;
        bm.g3(this.u0, 460L);
        this.w.setStopMode(false);
        this.w.e(fi6.M0(2131744885, null), false);
        az1 az1Var2 = dVar.a.F0;
        az1Var2.setSelection(az1Var2.length());
        if (!this.p0) {
            az1Var2.requestFocus();
            bm.g3(new xf3(az1Var2, (byte) 17), 120L);
        }
        bm.g3(new rp3(this, (byte) 0), 90L);
    }

    public final void b(float f, long j, f73 f73Var) {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c0, f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new pp3(this, (byte) 1));
        this.d0.setDuration(j);
        this.d0.setInterpolator(f73Var);
        this.d0.start();
    }

    public final void c(uo3 uo3Var) {
        boolean z;
        String a0;
        if (this.r == 3) {
            if (this.I > this.f.a.F0.length()) {
                this.I = 0;
            }
            String str = this.J;
            if (str != null) {
                z = true;
            } else {
                str = B();
                this.J = str;
                z = false;
            }
            if (TextUtils.isEmpty(str.trim())) {
                if (!z) {
                    this.J = null;
                    return;
                }
                return;
            }
            J(4);
            this.b = 0L;
            this.W = SystemClock.uptimeMillis();
            mq3 mq3Var = this.w;
            if (uo3Var.d) {
                a0 = fi6.M0(2131744884, null);
            } else {
                a0 = fi6.a0(null, null, 2131744897, uo3Var.a());
            }
            mq3Var.e(a0, true);
            this.F.a();
            this.F.f(true);
            this.x.f();
            aq3 aq3Var = this.s;
            if (aq3Var != null) {
                aq3Var.R0 = SystemClock.uptimeMillis();
                aq3Var.setVisibility(0);
                aq3Var.y = true;
                aq3Var.E = false;
                aq3Var.R = false;
                aq3Var.A0 = false;
                aq3Var.L0 = false;
                aq3Var.l0 = false;
                aq3Var.l1 = false;
                aq3Var.F.e(true, 1.0f);
                aq3Var.G.e(true, 0.0f);
                aq3Var.H.e(true, 0.0f);
                aq3Var.I.e(true, 0.0f);
                aq3Var.J.e(true, 1.0f);
                aq3Var.O0.e(true, 0.0f);
                aq3Var.b1 = 0L;
                aq3Var.N0.e(true, 1.0f);
                aq3Var.L = 3;
                aq3Var.invalidate();
            }
            ac2 ac2Var = this.b0;
            if (ac2Var != null) {
                ac2Var.invalidate();
            }
            uo3 uo3Var2 = this.K;
            this.K = uo3Var;
            this.H.a(uo3Var, str, new ug(this, uo3Var2, z, uo3Var, (byte) 4));
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        mq3 mq3Var = this.w;
        if (mq3Var != null) {
            mq3Var.setDetected(h(strArr, fArr, i));
        }
    }

    @Override
    public final void e(float f) {
        ChatActivityEnterView chatActivityEnterView;
        ChatActivityEnterView.RecordCircle recordCircle;
        this.Q = f;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (f > 0.38f) {
            long j = this.q0;
            if (j == 0) {
                this.q0 = uptimeMillis;
                j = uptimeMillis;
            }
            if (uptimeMillis - j >= 150) {
                this.V = uptimeMillis;
            }
        } else {
            this.q0 = 0L;
        }
        aq3 aq3Var = this.s;
        if (aq3Var != null) {
            aq3Var.setLevel(f);
        }
        if (this.p0 && (recordCircle = (chatActivityEnterView = this.f.a).C2) != null && chatActivityEnterView.u3) {
            recordCircle.setAmplitude(f * 1800.0f);
        }
    }

    @Override
    public final void f(String str) {
        i(-1, str);
    }

    @Override
    public final void i(int i, String str) {
        int max;
        if (!s()) {
            return;
        }
        this.r0 = SystemClock.uptimeMillis();
        if (str == null) {
            str = "";
        }
        String A = A(str);
        if (i < 0) {
            max = -1;
        } else {
            max = Math.max(0, Math.min(A.length(), i - (str.length() - A.length())));
        }
        this.M = true;
        this.F.e(this.I, max, A);
        this.M = false;
    }

    @Override
    public final void j(String str) {
        String L;
        mq3 mq3Var = this.w;
        if (mq3Var != null) {
            if (str == null) {
                L = null;
            } else {
                L = L(str);
            }
            mq3Var.setLanguage(L);
        }
    }

    public final void k() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new pp3(this, (byte) 0));
        this.B0.setDuration(220L);
        this.B0.setInterpolator(f73.g);
        this.B0.start();
    }

    public final void l(long j, long j2) {
        aq3 aq3Var = this.s;
        if (aq3Var == null) {
            return;
        }
        if (aq3Var.L == 3) {
            aq3Var.b1 = SystemClock.uptimeMillis() + j;
            aq3Var.c1 = Math.max(1L, j2);
            aq3Var.invalidate();
        }
        bm.g3(new rp3(this, (byte) 6), j + j2 + 60);
    }

    public final void m() {
        bm.r(this.t0);
        aq3 aq3Var = this.s;
        if (aq3Var != null) {
            aq3Var.setStopIsland(false);
        }
        bm.r(this.u0);
        bm.r(this.l0);
        rp3 rp3Var = this.v0;
        bm.r(rp3Var);
        rp3 rp3Var2 = this.w0;
        bm.r(rp3Var2);
        aq3 aq3Var2 = this.s;
        aq3Var2.L0 = true;
        aq3Var2.R = false;
        SystemClock.uptimeMillis();
        if (aq3Var2.J0 == null) {
            Drawable mutate = aq3Var2.getResources().getDrawable(2131231514).mutate();
            aq3Var2.J0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        aq3Var2.invalidate();
        if (!this.p0) {
            k();
        }
        G(false);
        this.Q = 0.0f;
        bm.g3(rp3Var, 30L);
        bm.g3(rp3Var2, 310L);
    }

    public final void n() {
        rm0 rm0Var;
        jm0 jm0Var;
        gn gnVar;
        d dVar = this.f;
        jwa jwaVar = dVar.a.b2;
        aq3 aq3Var = this.s;
        Context context = this.h;
        if (aq3Var == null) {
            aq3 aq3Var2 = new aq3(context, this);
            this.s = aq3Var2;
            aq3Var2.setBorderColorSource(new qp3(this, (byte) 0));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        aq3 aq3Var3 = this.s;
        if (parent != jwaVar) {
            bm.E2(aq3Var3);
            jwaVar.addView(this.s, x2f.e(-1, -1, 80));
        } else {
            aq3Var3.bringToFront();
        }
        aq3 aq3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        by1 by1Var = chatActivityEnterView.R0;
        a aVar = chatActivityEnterView.a1;
        aq3Var4.b = by1Var;
        aq3Var4.c = aVar;
        aq3Var4.setBubbleProvider(new pd3(this, (byte) 2));
        mq3 mq3Var = this.w;
        if (mq3Var == null) {
            mq3Var = new mq3(context, this.n, this);
            this.w = mq3Var;
        }
        ViewParent parent2 = mq3Var.getParent();
        mq3 mq3Var2 = this.w;
        if (parent2 != jwaVar) {
            bm.E2(mq3Var2);
            jwaVar.addView(this.w, x2f.e(-1, -1, 80));
        } else {
            mq3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = dVar.a;
        int i = ChatActivityEnterView.U7;
        ac2 F0 = chatActivityEnterView2.F0();
        ac2 ac2Var = this.b0;
        if (F0 != ac2Var) {
            gn gnVar2 = null;
            if (ac2Var != null) {
                ac2Var.f = null;
            }
            this.b0 = F0;
            if (F0 != null) {
                gnVar = new gn(F0, 0L, 380L, new f73(0.22d, 0.61d, 0.36d, 1.0d));
            } else {
                gnVar = null;
            }
            this.Z = gnVar;
            if (F0 != null) {
                gnVar2 = new gn(F0, 1L, 300L, f73.g);
            }
            this.e = gnVar2;
        }
        ac2 ac2Var2 = this.b0;
        if (ac2Var2 != null) {
            ac2Var2.f = new qp3(this, (byte) 1);
            tm0 tm0Var = dVar.a.K1;
            if (tm0Var != 0 && (rm0Var = ac2Var2.r) != null && (jm0Var = rm0Var.w) != null) {
                rm0 c = tm0Var.c(this.w, jm0Var, false);
                rm0 c2 = tm0Var.c(this.w, this.b0.r.w, false);
                mq3 mq3Var3 = this.w;
                rm0 c3 = tm0Var.c(mq3Var3, this.b0.r.w, false);
                mq3Var3.I = c;
                mq3Var3.J = c2;
                mq3Var3.K = c3;
                c.s(bm.M(18.0f));
                c2.s(bm.M(18.0f));
                c3.s(bm.M(18.0f));
                mq3 mq3Var4 = this.w;
                mq3Var4.setGearGlass(tm0Var.c(mq3Var4, this.b0.r.w, false));
                aq3 aq3Var5 = this.s;
                if (aq3Var5 != null) {
                    aq3Var5.setStopGlass(tm0Var.c(aq3Var5, new Object(), false));
                }
            }
        }
        az1 az1Var = dVar.a.F0;
        if (this.F == null) {
            er3 er3Var = new er3(az1Var);
            this.F = er3Var;
            er3Var.h = new qp3(this, (byte) 2);
            this.a = new nq3(az1Var);
            az1Var.addTextChangedListener(this.h0);
        }
        if (this.H == null) {
            this.H = new vo3(dVar.a.R);
        }
        P();
    }

    public final void o() {
        zq3 zq3Var = this.G;
        if (zq3Var != null) {
            zq3Var.c();
        }
        this.G = null;
        vo3 vo3Var = this.H;
        if (vo3Var != null) {
            vo3Var.b();
        }
        if (s()) {
            m();
        }
        mq3 mq3Var = this.w;
        if (mq3Var != null) {
            mq3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.J = null;
        J(0);
        G(false);
        nq3 nq3Var = this.a;
        if (nq3Var != null) {
            nq3Var.c();
        }
        d dVar = this.f;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        chatActivityEnterView.F1 = 0L;
        chatActivityEnterView.G1 = null;
        aq3 aq3Var = this.s;
        if (aq3Var != null && aq3Var.getRightMode() == 3) {
            this.s.e();
        }
        er3 er3Var = this.F;
        if (er3Var != null) {
            er3Var.f(false);
        }
        F(false);
        H();
        dVar.b();
    }

    public final boolean p(RectF rectF) {
        rm0 rm0Var;
        ac2 ac2Var = this.b0;
        if (ac2Var == null || (rm0Var = ac2Var.r) == null) {
            return false;
        }
        Rect rect = rm0Var.T.m;
        if (rect.isEmpty()) {
            return false;
        }
        ac2 ac2Var2 = this.b0;
        int[] iArr = this.E;
        ac2Var2.getLocationInWindow(iArr);
        rectF.set(rect);
        rectF.offset(iArr[0], iArr[1]);
        return true;
    }

    public final boolean q() {
        if (this.r != 0) {
            return true;
        }
        return false;
    }

    public final boolean r() {
        if (this.p0 && this.r != 0) {
            return true;
        }
        return false;
    }

    public final boolean s() {
        byte b = this.r;
        if (b == 1 || b == 2) {
            return true;
        }
        return false;
    }

    public final boolean u(float[] fArr) {
        az1 az1Var = this.f.a.F0;
        if (this.b0 == null || az1Var == null || az1Var.getLayout() == null) {
            return false;
        }
        ac2 ac2Var = this.b0;
        int[] iArr = this.C0;
        ac2Var.getLocationInWindow(iArr);
        int[] iArr2 = this.D0;
        az1Var.getLocationInWindow(iArr2);
        fArr[0] = (az1Var.getTotalPaddingLeft() + (iArr2[0] - iArr[0])) - az1Var.getScrollX();
        fArr[1] = (az1Var.getTotalPaddingTop() + (iArr2[1] - iArr[1])) - az1Var.getScrollY();
        return true;
    }

    public final void v() {
        if (!s()) {
            return;
        }
        zq3 zq3Var = this.G;
        if (zq3Var != null) {
            zq3Var.c();
        }
        this.G = null;
        d dVar = this.f;
        Editable text = dVar.a.F0.getText();
        if (text != null && this.I <= text.length()) {
            this.M = true;
            this.F.a();
            text.delete(this.I, text.length());
            this.M = false;
        }
        O();
        m();
        F(false);
        this.w.setIsland(false);
        this.w.setSettings(false);
        this.w.setStopMode(false);
        H();
        J(0);
        dVar.b();
    }

    public final void w() {
        if (this.r == 1) {
            bm.r(this.t0);
            J(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            zq3 zq3Var = this.G;
            if (zq3Var != null) {
                zq3Var.p();
            }
        }
    }

    public final void y(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp3.y(java.lang.String):void");
    }

    public final int z() {
        Editable text = this.f.a.F0.getText();
        if (text == null) {
            return 0;
        }
        return Math.max(0, text.length() - Math.min(this.I, text.length()));
    }
}
