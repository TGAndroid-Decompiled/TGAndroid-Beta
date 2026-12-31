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
import java.util.HashMap;
import java.util.Locale;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.a;
import org.telegram.ui.Components.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class xo3 implements aq3 {
    public static final t43 M0 = new t43(0.3d, 0.0d, 0.2d, 1.0d);
    public static final HashMap N0 = new HashMap();
    public static final String[] O0;
    public LinearGradient A0;
    public boolean B0;
    public float C0;
    public ValueAnimator E0;
    public gq3 I;
    public wt1 I0;
    public bq3 J;
    public float J0;
    public sn3 K;
    public ValueAnimator K0;
    public int L;
    public String M;
    public String O;
    public boolean P;
    public int R;
    public boolean S;
    public float T;
    public float U;
    public long V;
    public float X;
    public long Y;
    public long Z;
    public pp3 a;
    public long a0;
    public long b;
    public boolean b0;
    public float c;
    public un c0;
    public boolean d;
    public un e;
    public ma2 e0;
    public final e f;
    public float f0;
    public ValueAnimator g0;
    public final Context h;
    public boolean j0;
    public float[] l0;
    public float[] m0;
    public final wue n;
    public int n0;
    public String p0;
    public int r0;
    public ap3 s;
    public boolean s0;
    public long t0;
    public long u0;
    public long v0;
    public op3 w;
    public byte r = 0;
    public final bp3 x = new bp3();
    public final RectF y = new RectF();
    public final int[] H = new int[2];
    public rn3 N = sn3.c;
    public String Q = "";
    public long W = -100000;
    public final RectF d0 = new RectF();
    public int h0 = -6440822;
    public final ta3 i0 = new ta3((byte) 26);
    public final u k0 = new u(this, (byte) 22);
    public final ro3 o0 = new ro3(this, (byte) 7);
    public final ro3 q0 = new ro3(this, (byte) 8);
    public final o1 w0 = new o1(this, (byte) 25);
    public final ro3 x0 = new ro3(this, (byte) 9);
    public final ro3 y0 = new ro3(this, (byte) 10);
    public final ro3 z0 = new ro3(this, (byte) 11);
    public final Matrix D0 = new Matrix();
    public final int[] F0 = new int[2];
    public final int[] G0 = new int[2];
    public final float[] H0 = new float[2];
    public final ys L0 = new ys(this, (byte) 5);

    static {
        int i = 0;
        String[] strArr = {"en", "US", "ru", "RU", "uk", "UA", "be", "BY", "uz", "UZ", "kk", "KZ", "ky", "KG", "tg", "TJ", "tk", "TM", "az", "AZ", "hy", "AM", "ka", "GE", "ar", "SA", "fa", "IR", "he", "IL", "iw", "IL", "tr", "TR", "de", "DE", "fr", "FR", "es", "ES", "pt", "PT", "it", "IT", "nl", "NL", "pl", "PL", "cs", "CZ", "sk", "SK", "sl", "SI", "hr", "HR", "sr", "RS", "bs", "BA", "mk", "MK", "bg", "BG", "ro", "RO", "hu", "HU", "el", "GR", "sq", "AL", "da", "DK", "sv", "SE", "no", "NO", "nb", "NO", "nn", "NO", "fi", "FI", "et", "EE", "lv", "LV", "lt", "LT", "is", "IS", "ga", "IE", "cy", "GB", "ca", "ES", "eu", "ES", "gl", "ES", "mt", "MT", "lb", "LU", "zh", "CN", "yue", "HK", "wuu", "CN", "nan", "TW", "ja", "JP", "ko", "KR", "vi", "VN", "th", "TH", "id", "ID", "ms", "MY", "tl", "PH", "fil", "PH", "km", "KH", "lo", "LA", "my", "MM", "mn", "MN", "hi", "IN", "bn", "BD", "ur", "PK", "pa", "IN", "gu", "IN", "mr", "IN", "ta", "IN", "te", "IN", "kn", "IN", "ml", "IN", "or", "IN", "as", "IN", "ne", "NP", "si", "LK", "ps", "AF", "ku", "IQ", "sw", "KE", "am", "ET", "so", "SO", "ha", "NG", "yo", "NG", "ig", "NG", "zu", "ZA", "xh", "ZA", "af", "ZA", "mg", "MG", "rw", "RW", "tt", "RU", "ba", "RU", "ce", "RU", "cv", "RU", "jv", "ID"};
        while (true) {
            int i2 = i + 1;
            if (i2 < 202) {
                N0.put(strArr[i], strArr[i2]);
                i += 2;
            } else {
                O0 = new String[]{"tinylid: no verdict yet"};
                return;
            }
        }
    }

    public xo3(Context context, e eVar) {
        this.h = context;
        this.f = eVar;
        this.n = eVar.a.N4;
    }

    public static java.lang.String D(java.lang.String r3, java.lang.String r4, java.util.Locale r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xo3.D(java.lang.String, java.lang.String, java.util.Locale):java.lang.String");
    }

    public static void L(jxb jxbVar) {
        j41 Y = j41.Y();
        if (Y == null) {
            return;
        }
        if (jxbVar != null) {
            if (!"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(jxbVar.text) && !"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(jxbVar.text)) {
                Y.f0(jxbVar, false);
                return;
            } else {
                Y.I(2131624228, rf6.M0(2131754986, null), pm.X2(rf6.M0(2131754987, null))).j();
                return;
            }
        }
        qe4.b("Dictation: style request failed (no error from the server)");
    }

    public static String M(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        io3 j0 = DictationAsr.j0(language);
        if (j0 != null && j0.d(language).length >= 2) {
            return S(DictationAsr.M0(j0, language));
        }
        return u(str);
    }

    public static String S(String str) {
        String T = T(str);
        if (T == null) {
            return u(str);
        }
        return u(str) + " (" + T + ")";
    }

    public static String T(String str) {
        String str2;
        String[] split = str.split("-");
        if (split.length < 2) {
            return null;
        }
        StringBuilder sb = new StringBuilder("Language");
        for (String str3 : split) {
            sb.append(d(str3));
        }
        String K0 = rf6.K0(sb.toString());
        if (!TextUtils.isEmpty(K0)) {
            return K0;
        }
        Locale locale = rf6.D0().y;
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        boolean z = true;
        for (int i = 1; i < split.length; i++) {
            if (split[i].matches("[A-Za-z]{4}")) {
                str2 = D(split[0], split[i], locale);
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
            sb3.append(d(split[i]));
        }
        if (z) {
            return sb2.toString();
        }
        return sb3.toString();
    }

    public static String d(String str) {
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

    public static String[] e(String[] strArr, float[] fArr, int i) {
        String format;
        if (strArr != null && fArr != null && strArr.length == fArr.length) {
            int length = fArr.length;
            Integer[] numArr = new Integer[length];
            for (int i2 = 0; i2 < length; i2++) {
                numArr[i2] = Integer.valueOf(i2);
            }
            Arrays.sort(numArr, new wn3(fArr, (byte) 1));
            int i3 = 0;
            while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
                i3++;
            }
            String[] strArr2 = new String[i3 + 1];
            StringBuilder sb = new StringBuilder("tinylid: ");
            if (i < 1000) {
                format = vp1.o(i, " ms");
            } else {
                format = String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f));
            }
            strArr2[0] = c50.k(sb, format, " of speech");
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i4 + 1;
                strArr2[i5] = String.format(Locale.US, "%-6s %5.1f%%", strArr[numArr[i4].intValue()], Float.valueOf(fArr[numArr[i4].intValue()] * 100.0f));
                i4 = i5;
            }
            return strArr2;
        }
        return O0;
    }

    public static String t(String str) {
        if (str == null) {
            return null;
        }
        String[] split = str.replace('_', '-').split("-");
        String str2 = null;
        for (int i = 1; i < split.length && str2 == null; i++) {
            String str3 = split[i];
            if (str3.length() == 2 && Character.isLetter(str3.charAt(0)) && Character.isLetter(str3.charAt(1))) {
                str2 = str3.toUpperCase(Locale.ROOT);
            } else if ("gulf".equalsIgnoreCase(str3)) {
                str2 = "AE";
            } else if ("levantine".equalsIgnoreCase(str3)) {
                str2 = "LB";
            }
        }
        if (str2 == null) {
            str2 = (String) N0.get(split[0].toLowerCase(Locale.ROOT));
        }
        if (str2 == null) {
            return null;
        }
        return rf6.E0(str2);
    }

    public static String u(String str) {
        String str2;
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        Locale locale = rf6.D0().y;
        if (locale != null) {
            str2 = new Locale(language).getDisplayLanguage(locale);
        } else {
            str2 = null;
        }
        if (str2 != null && !str2.isEmpty() && !str2.equalsIgnoreCase(language)) {
            return str2.substring(0, 1).toUpperCase(locale) + str2.substring(1);
        }
        String I0 = paf.I0(language);
        if (I0 != null) {
            return I0;
        }
        return language;
    }

    public static int y(int i, int i2, boolean z) {
        int i3;
        int i4 = i | (-16777216);
        int i5 = i2 | (-16777216);
        int i6 = i4;
        for (int i7 = 1; i7 <= 20 && en2.g(i6, i5) < 4.5d; i7++) {
            if (z) {
                i3 = -1;
            } else {
                i3 = -16777216;
            }
            i6 = en2.f(i7 * 0.04f, i4, i3);
        }
        return i6;
    }

    public final int A() {
        Editable text = this.f.a.I0.getText();
        if (text == null) {
            return 0;
        }
        return Math.max(0, text.length() - Math.min(this.L, text.length()));
    }

    public final String B(String str) {
        String str2;
        String str3 = "";
        if (str == null) {
            str = "";
        }
        this.Q = str;
        if (this.R <= 0) {
            return str;
        }
        int length = str.length();
        int i = this.R;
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
        if (this.S) {
            str3 = " ";
        }
        return str3.concat(substring);
    }

    public final String C() {
        Editable text = this.f.a.I0.getText();
        if (text == null) {
            return "";
        }
        return text.subSequence(Math.min(this.L, text.length()), text.length()).toString();
    }

    public final void E(String str) {
        bq3 bq3Var;
        DictationAsr.C0(str);
        DictationAsr.E(DictationAsr.j0(str), str);
        this.w.setLanguage(M(str));
        if (this.r == 1 && (bq3Var = this.J) != null) {
            bq3Var.m(str);
        }
    }

    public final void F() {
        qe4.b("Dictation: send from listening (" + A() + " chars)");
        bq3 bq3Var = this.J;
        if (bq3Var != null) {
            bq3Var.c();
        }
        this.J = null;
        pm.r(this.w0);
        this.I.a();
        this.s.setStopIsland(false);
        e eVar = this.f;
        eVar.d(null);
        H(false);
        this.T = 0.0f;
        this.w.setIsland(false);
        this.w.setSettings(false);
        this.w.setStopMode(false);
        I();
        G(false);
        K(0);
        this.f0 = 0.0f;
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        eVar.e(0.0f);
        this.s.e();
        eVar.b();
        eVar.a.L1();
    }

    public final void G(boolean z) {
        ux1 ux1Var = this.f.a.I0;
        if (ux1Var != null && z && ux1Var != null) {
            ux1Var.invalidate();
        }
    }

    public final void H(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.b0 = z;
        ma2 ma2Var = this.e0;
        if (ma2Var != null) {
            ma2Var.invalidate();
        }
    }

    public final void I() {
        jr1 jr1Var;
        wt1 wt1Var;
        wu1 wu1Var = this.f.a.H3;
        if (wu1Var != null) {
            jr1Var = wu1Var.E0;
        } else {
            jr1Var = null;
        }
        if (jr1Var == null || (wt1Var = this.I0) == null) {
            return;
        }
        if (wt1Var != jr1Var) {
            ys ysVar = this.L0;
            if (wt1Var != null) {
                wt1Var.v0(ysVar);
            }
            this.I0 = jr1Var;
            jr1Var.i(ysVar);
        }
        ValueAnimator valueAnimator = this.K0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J0, 0.0f);
        this.K0 = ofFloat;
        ofFloat.addUpdateListener(new po3(this, (byte) 2));
        this.K0.addListener(new qf2(this, (byte) 17));
        this.K0.setDuration(300L);
        this.K0.setInterpolator(t43.h);
        this.K0.start();
    }

    public final void J(float f, float f2) {
        ap3 ap3Var = this.s;
        if (ap3Var != null && (ap3Var.d1 != f || ap3Var.c1 != f2)) {
            ap3Var.d1 = f;
            ap3Var.c1 = f2;
            ap3Var.invalidate();
        }
        op3 op3Var = this.w;
        if (op3Var != null) {
            if (op3Var.p0 != f || op3Var.o0 != f2) {
                op3Var.p0 = f;
                op3Var.o0 = f2;
                op3Var.invalidate();
            }
        }
    }

    public final void K(int i) {
        this.r = i;
        ux1 ux1Var = this.f.a.I0;
        if (ux1Var != null) {
            ux1Var.r1 = s();
        }
    }

    public final void N(boolean z) {
        int length;
        boolean z2;
        boolean z3;
        String str;
        String str2;
        boolean z4;
        long j;
        sn3 sn3Var;
        byte b = this.r;
        if (b != 1 && b != 2) {
            this.s0 = z;
            if (b == 4 && (sn3Var = this.K) != null) {
                sn3Var.b();
            }
            l();
            ValueAnimator valueAnimator = this.E0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            String[] strArr = null;
            this.E0 = null;
            e eVar = this.f;
            ChatActivityEnterView chatActivityEnterView = eVar.a;
            chatActivityEnterView.D1 = 0.0f;
            chatActivityEnterView.F2();
            Editable text = eVar.a.I0.getText();
            byte b2 = this.r;
            if (b2 == 3 || b2 == 4) {
                this.w.a();
                this.w.setIsland(false);
                this.w.setRevert(false);
                this.w.setSettings(false);
                I();
                gq3 gq3Var = this.I;
                if (gq3Var != null) {
                    gq3Var.f(false);
                }
            }
            this.M = null;
            this.N = sn3.c;
            if (text == null) {
                length = 0;
            } else {
                length = text.length();
            }
            if (length > 0 && !Character.isWhitespace(text.charAt(length - 1))) {
                this.P = true;
                text.append(' ');
                this.P = false;
                length++;
            }
            this.L = length;
            this.Q = "";
            this.R = 0;
            this.S = false;
            K(1);
            eVar.b();
            this.Y = SystemClock.uptimeMillis();
            pm.r(this.o0);
            ro3 ro3Var = this.q0;
            DictationAsr.t0(ro3Var);
            DictationAsr.p(ro3Var);
            R(true);
            if (!z) {
                a(1.0f, 220L, t43.h);
            }
            pm.r(this.x0);
            ap3 ap3Var = this.s;
            float[] fArr = this.l0;
            int i = this.r0;
            ap3Var.getClass();
            if (fArr != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            ap3Var.U = z2;
            if (z2) {
                ap3Var.V = fArr[0] - ap3Var.getLeft();
                ap3Var.W = fArr[1] - ap3Var.getTop();
                ap3Var.a0.setColor(i);
            }
            ap3 ap3Var2 = this.s;
            float[] fArr2 = this.m0;
            int i2 = this.n0;
            int[] iArr = ap3Var2.r0;
            if (fArr2 != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            ap3Var2.D0 = z3;
            if (z3) {
                ap3Var2.getLocationInWindow(iArr);
                ap3Var2.E0 = fArr2[0] - iArr[0];
                ap3Var2.F0 = fArr2[1] - iArr[1];
                ap3Var2.G0 = fArr2[2];
                ap3Var2.H0 = i2;
                ap3Var2.I0 = 0L;
                Drawable drawable = ap3Var2.M0;
                if (drawable == null) {
                    drawable = ap3Var2.getResources().getDrawable(2131231517).mutate();
                    ap3Var2.M0 = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            if (this.m0 == null) {
                str = "null";
            } else {
                str = ((int) this.m0[0]) + "," + ((int) this.m0[1]) + " r" + ((int) this.m0[2]);
            }
            qe4.b("Dictation: commit morph from circle ".concat(str));
            this.m0 = null;
            this.l0 = null;
            if (!z) {
                this.s.setShown(true);
                this.s.setRightMode(0);
            }
            this.x.f();
            H(true);
            G(true);
            if (!z) {
                this.s.setStopIsland(true);
            }
            String G0 = DictationAsr.G0();
            op3 op3Var = this.w;
            if (G0 != null) {
                str2 = M(G0);
            } else {
                str2 = null;
            }
            op3Var.setLanguage(str2);
            op3 op3Var2 = this.w;
            if (DictationAsr.Y()) {
                strArr = O0;
            }
            op3Var2.setDetected(strArr);
            this.w.setSettings(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.v0 = uptimeMillis;
            this.u0 = uptimeMillis;
            this.Y = uptimeMillis;
            this.t0 = 0L;
            if (!z) {
                pm.i3(this.w0, 300L);
            }
            if (gg7.g1().getInt("design_dictation_mode", 1) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            ChatActivityEnterView chatActivityEnterView2 = eVar.a;
            bq3 bq3Var = new bq3(this.h, chatActivityEnterView2.U, chatActivityEnterView2.I3, z4, this);
            this.J = bq3Var;
            bq3Var.A = true;
            qe4.b("Dictation: start simulated=" + z4);
            bq3 bq3Var2 = this.J;
            bq3Var2.i();
            jf3 jf3Var = new jf3(this, bq3Var2, (byte) 19);
            if (!z4 && !z) {
                j = 420;
            } else {
                j = 120;
            }
            pm.i3(jf3Var, j);
        }
    }

    public final ArrayList O() {
        l();
        ArrayList arrayList = new ArrayList();
        arrayList.add(sn3.c);
        arrayList.addAll(this.K.c());
        return arrayList;
    }

    public final void P() {
        Editable text = this.f.a.I0.getText();
        if (text != null && text.length() > 0 && text.length() == this.L && Character.isWhitespace(text.charAt(text.length() - 1))) {
            this.P = true;
            text.delete(text.length() - 1, text.length());
            this.P = false;
        }
    }

    public final void Q() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        Drawable backgroundImage;
        if (!this.j0) {
            this.j0 = true;
            ArrayList arrayList = cp3.g;
            ta3 ta3Var = this.i0;
            if (!arrayList.contains(ta3Var)) {
                arrayList.add(ta3Var);
            }
        }
        try {
            cqa cqaVar = this.f.a.e2;
            if (cqaVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z && (backgroundImage = cqaVar.getBackgroundImage()) != null) {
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
                this.h0 = Color.rgb((int) (j / 64), (int) (j2 / 64), (int) (j3 / 64));
            }
        } catch (Throwable unused) {
        }
        int i8 = ave.X5;
        wue wueVar = this.n;
        int u0 = ave.u0(i8, wueVar);
        boolean c = bp3.c(u0);
        bp3 bp3Var = this.x;
        if (bp3Var.h != c) {
            bp3Var.h = c;
        }
        int i9 = ave.Je;
        bp3.h(ave.u0(i9, wueVar));
        bp3Var.g(this.h0, ave.u0(i9, wueVar));
        int[] iArr = bp3Var.B;
        int i10 = iArr[0];
        int i11 = iArr[1];
        if (r35.e != i10 || r35.f != i11) {
            r35.e = i10;
            r35.f = i11;
            Arrays.fill(r35.g[0], (Object) null);
        }
        if (this.s != null) {
            int u02 = ave.u0(i9, wueVar) | (-16777216);
            ap3 ap3Var = this.s;
            int f = en2.f(0.1f, u02, iArr[6]);
            int i12 = iArr[4];
            ap3Var.h1 = u02;
            ap3Var.i1 = f;
            ap3Var.j1 = i12;
            if (!ap3Var.s0) {
                ap3Var.t0 = u02;
                ap3Var.u0 = f;
                ap3Var.v0 = null;
                ap3Var.invalidate();
            }
            this.s.setDayIconBase(ave.u0(ave.Fl, wueVar));
        }
        this.A0 = null;
        ma2 ma2Var = this.e0;
        if (ma2Var != null) {
            ma2Var.invalidate();
        }
        ap3 ap3Var2 = this.s;
        if (ap3Var2 != null) {
            int i13 = ave.Fl;
            int u03 = ave.u0(i13, wueVar);
            int u04 = ave.u0(i9, wueVar);
            ap3Var2.d.setColor(u03);
            ap3Var2.e.setColor(u04);
            ap3Var2.f.setColor(u04);
            ap3Var2.invalidate();
            ap3 ap3Var3 = this.s;
            int u05 = ave.u0(i13, wueVar);
            Paint paint = ap3Var3.g0;
            Paint paint2 = ap3Var3.f0;
            ap3Var3.s0 = c;
            if (c) {
                i = bp3.e(-13665281);
            } else {
                i = ap3Var3.h1;
            }
            ap3Var3.t0 = i;
            if (c) {
                i2 = bp3.e(-7447553);
            } else {
                i2 = ap3Var3.i1;
            }
            ap3Var3.u0 = i2;
            ap3Var3.v0 = null;
            Paint paint3 = ap3Var3.e0;
            if (c) {
                i3 = 1714435648;
            } else {
                i3 = -1493172225;
            }
            paint3.setColor(i3);
            vp1.r(paint2, Paint.Style.STROKE, 0.66f);
            if (c) {
                i4 = 654311423;
            } else {
                i4 = 436207616;
            }
            paint2.setColor(i4);
            paint.setColor(16777216);
            float O = pm.O(1.0f);
            float O2 = pm.O(0.33333334f);
            if (c) {
                i5 = 1711276032;
            } else {
                i5 = 855638016;
            }
            paint.setShadowLayer(O, 0.0f, O2, i5);
            ap3Var3.h0.setColor(u05);
            ap3Var3.invalidate();
            this.s.setSendIconColor(ave.u0(ave.Nf, wueVar));
        }
        gq3 gq3Var = this.I;
        if (gq3Var != null) {
            gq3Var.c(y(ave.u0(i9, wueVar), u0, c), ave.u0(ave.Fe, wueVar), c);
        }
        op3 op3Var = this.w;
        if (op3Var != null) {
            op3Var.f();
        }
    }

    public final void R(boolean z) {
        long[] jArr;
        String concat;
        if (!DictationAsr.h0(new long[2])) {
            concat = null;
        } else {
            concat = " ".concat(rf6.a0(null, null, 2131744746, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d)))));
        }
        if (z || !TextUtils.equals(concat, this.p0)) {
            this.p0 = concat;
            e eVar = this.f;
            if (concat == null) {
                eVar.d(rf6.M0(2131744731, null));
                return;
            }
            String M02 = rf6.M0(2131744745, null);
            ChatActivityEnterView chatActivityEnterView = eVar.a;
            chatActivityEnterView.d2("", true);
            ux1 ux1Var = chatActivityEnterView.I0;
            if (ux1Var != null) {
                ux1Var.r(TextUtils.concat(M02, concat));
            }
        }
    }

    public final void a(float f, long j, t43 t43Var) {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, f);
        this.g0 = ofFloat;
        ofFloat.addUpdateListener(new po3(this, (byte) 1));
        this.g0.setDuration(j);
        this.g0.setInterpolator(t43Var);
        this.g0.start();
    }

    @Override
    public final void b(String str, String str2) {
        if (!s()) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            String B = B(str);
            if (this.R <= 0 || !B.isEmpty()) {
                this.P = true;
                this.I.e(this.L, -1, B);
                this.P = false;
            }
        }
        gq3 gq3Var = this.I;
        Editable editableText = gq3Var.a.getEditableText();
        if (editableText != null) {
            gq3Var.d(editableText, editableText.length());
        }
        e eVar = this.f;
        ux1 ux1Var = eVar.a.I0;
        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
        if (inputMethodManager != null && ux1Var != null) {
            inputMethodManager.restartInput(ux1Var);
        }
        this.J = null;
        if (str2 != null) {
            qe4.b("Dictation: stopped with error: ".concat(str2));
        }
        if (A() <= 0 && (this.R <= 0 || eVar.a.I0.getText().toString().trim().length() <= 0)) {
            k();
            P();
            this.w.setIsland(false);
            this.w.setSettings(false);
            this.w.setStopMode(false);
            I();
            K(0);
            eVar.b();
            return;
        }
        K(3);
        eVar.b();
        this.L = 0;
        this.s.setCancelShown(false);
        if (!this.s0) {
            f();
        }
        this.s.setHandOff(true);
        this.s.setRightMode(2);
        eVar.d(null);
        H(false);
        this.T = 0.0f;
        pm.i3(this.x0, 460L);
        this.w.setStopMode(false);
        this.w.e(rf6.M0(2131744743, null), false);
        ux1 ux1Var2 = eVar.a.I0;
        ux1Var2.setSelection(ux1Var2.length());
        if (!this.s0) {
            ux1Var2.requestFocus();
            pm.i3(new sy1(ux1Var2, (byte) 2), 120L);
        }
        pm.i3(new ro3(this, (byte) 0), 90L);
    }

    public final void c(rn3 rn3Var) {
        boolean z;
        String a0;
        if (this.r == 3) {
            if (this.L > this.f.a.I0.length()) {
                this.L = 0;
            }
            String str = this.M;
            if (str != null) {
                z = true;
            } else {
                str = C();
                this.M = str;
                z = false;
            }
            if (TextUtils.isEmpty(str.trim())) {
                if (!z) {
                    this.M = null;
                    return;
                }
                return;
            }
            K(4);
            this.b = 0L;
            this.Z = SystemClock.uptimeMillis();
            op3 op3Var = this.w;
            if (rn3Var.d) {
                a0 = rf6.M0(2131744742, null);
            } else {
                a0 = rf6.a0(null, null, 2131744755, rn3Var.a());
            }
            op3Var.e(a0, true);
            this.I.a();
            this.I.f(true);
            this.x.f();
            ap3 ap3Var = this.s;
            if (ap3Var != null) {
                ap3Var.U0 = SystemClock.uptimeMillis();
                ap3Var.setVisibility(0);
                ap3Var.y = true;
                ap3Var.H = false;
                ap3Var.U = false;
                ap3Var.D0 = false;
                ap3Var.O0 = false;
                ap3Var.o0 = false;
                ap3Var.o1 = false;
                ap3Var.I.f(true, 1.0f);
                ap3Var.J.f(true, 0.0f);
                ap3Var.K.f(true, 0.0f);
                ap3Var.L.f(true, 0.0f);
                ap3Var.M.f(true, 1.0f);
                ap3Var.R0.f(true, 0.0f);
                ap3Var.e1 = 0L;
                ap3Var.Q0.f(true, 1.0f);
                ap3Var.O = 3;
                ap3Var.invalidate();
            }
            ma2 ma2Var = this.e0;
            if (ma2Var != null) {
                ma2Var.invalidate();
            }
            rn3 rn3Var2 = this.N;
            this.N = rn3Var;
            this.K.a(rn3Var, str, new th(this, rn3Var2, z, rn3Var, (byte) 4));
        }
    }

    public final void f() {
        ValueAnimator valueAnimator = this.E0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.E0 = ofFloat;
        ofFloat.addUpdateListener(new po3(this, (byte) 0));
        this.E0.setDuration(220L);
        this.E0.setInterpolator(t43.g);
        this.E0.start();
    }

    @Override
    public final void g(String[] strArr, float[] fArr, int i) {
        op3 op3Var = this.w;
        if (op3Var != null) {
            op3Var.setDetected(e(strArr, fArr, i));
        }
    }

    @Override
    public final void h(float f) {
        ChatActivityEnterView chatActivityEnterView;
        ChatActivityEnterView.RecordCircle recordCircle;
        this.T = f;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (f > 0.38f) {
            long j = this.t0;
            if (j == 0) {
                this.t0 = uptimeMillis;
                j = uptimeMillis;
            }
            if (uptimeMillis - j >= 150) {
                this.Y = uptimeMillis;
            }
        } else {
            this.t0 = 0L;
        }
        ap3 ap3Var = this.s;
        if (ap3Var != null) {
            ap3Var.setLevel(f);
        }
        if (this.s0 && (recordCircle = (chatActivityEnterView = this.f.a).F2) != null && chatActivityEnterView.x3) {
            recordCircle.setAmplitude(f * 1800.0f);
        }
    }

    @Override
    public final void i(String str) {
        m(-1, str);
    }

    public final void j(long j, long j2) {
        ap3 ap3Var = this.s;
        if (ap3Var == null) {
            return;
        }
        if (ap3Var.O == 3) {
            ap3Var.e1 = SystemClock.uptimeMillis() + j;
            ap3Var.f1 = Math.max(1L, j2);
            ap3Var.invalidate();
        }
        pm.i3(new ro3(this, (byte) 6), j + j2 + 60);
    }

    public final void k() {
        pm.r(this.w0);
        ap3 ap3Var = this.s;
        if (ap3Var != null) {
            ap3Var.setStopIsland(false);
        }
        pm.r(this.x0);
        pm.r(this.o0);
        ro3 ro3Var = this.y0;
        pm.r(ro3Var);
        ro3 ro3Var2 = this.z0;
        pm.r(ro3Var2);
        ap3 ap3Var2 = this.s;
        ap3Var2.O0 = true;
        ap3Var2.U = false;
        SystemClock.uptimeMillis();
        if (ap3Var2.M0 == null) {
            Drawable mutate = ap3Var2.getResources().getDrawable(2131231517).mutate();
            ap3Var2.M0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        ap3Var2.invalidate();
        if (!this.s0) {
            f();
        }
        H(false);
        this.T = 0.0f;
        pm.i3(ro3Var, 30L);
        pm.i3(ro3Var2, 310L);
    }

    public final void l() {
        cn0 cn0Var;
        um0 um0Var;
        un unVar;
        e eVar = this.f;
        cqa cqaVar = eVar.a.e2;
        ap3 ap3Var = this.s;
        Context context = this.h;
        if (ap3Var == null) {
            ap3 ap3Var2 = new ap3(context, this);
            this.s = ap3Var2;
            ap3Var2.setBorderColorSource(new qo3(this, (byte) 0));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        ap3 ap3Var3 = this.s;
        if (parent != cqaVar) {
            pm.F2(ap3Var3);
            cqaVar.addView(this.s, g2i.e(-1, -1, 80));
        } else {
            ap3Var3.bringToFront();
        }
        ap3 ap3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        tw1 tw1Var = chatActivityEnterView.U0;
        a aVar = chatActivityEnterView.d1;
        ap3Var4.b = tw1Var;
        ap3Var4.c = aVar;
        ap3Var4.setBubbleProvider(new lh3(this, (byte) 1));
        op3 op3Var = this.w;
        if (op3Var == null) {
            op3Var = new op3(context, this.n, this);
            this.w = op3Var;
        }
        ViewParent parent2 = op3Var.getParent();
        op3 op3Var2 = this.w;
        if (parent2 != cqaVar) {
            pm.F2(op3Var2);
            cqaVar.addView(this.w, g2i.e(-1, -1, 80));
        } else {
            op3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = eVar.a;
        float f = ChatActivityEnterView.s9;
        ma2 I0 = chatActivityEnterView2.I0();
        ma2 ma2Var = this.e0;
        if (I0 != ma2Var) {
            un unVar2 = null;
            if (ma2Var != null) {
                ma2Var.f = null;
            }
            this.e0 = I0;
            if (I0 != null) {
                unVar = new un(I0, 0L, 380L, new t43(0.22d, 0.61d, 0.36d, 1.0d));
            } else {
                unVar = null;
            }
            this.c0 = unVar;
            if (I0 != null) {
                unVar2 = new un(I0, 1L, 300L, t43.g);
            }
            this.e = unVar2;
        }
        ma2 ma2Var2 = this.e0;
        if (ma2Var2 != null) {
            ma2Var2.f = new qo3(this, (byte) 1);
            en0 en0Var = eVar.a.N1;
            if (en0Var != null && (cn0Var = ma2Var2.r) != null && (um0Var = cn0Var.w) != null) {
                cn0 c = en0Var.c(this.w, um0Var, false);
                cn0 c2 = en0Var.c(this.w, this.e0.r.w, false);
                op3 op3Var3 = this.w;
                cn0 c3 = en0Var.c(op3Var3, this.e0.r.w, false);
                op3Var3.L = c;
                op3Var3.M = c2;
                op3Var3.N = c3;
                c.s(pm.M(18.0f));
                c2.s(pm.M(18.0f));
                c3.s(pm.M(18.0f));
                op3 op3Var4 = this.w;
                op3Var4.setGearGlass(en0Var.c(op3Var4, this.e0.r.w, false));
                ap3 ap3Var5 = this.s;
                if (ap3Var5 != null) {
                    ap3Var5.setStopGlass(en0Var.c(ap3Var5, new ojh((byte) 19), false));
                }
            }
        }
        ux1 ux1Var = eVar.a.I0;
        if (this.I == null) {
            gq3 gq3Var = new gq3(ux1Var);
            this.I = gq3Var;
            gq3Var.h = new qo3(this, (byte) 2);
            this.a = new pp3(ux1Var);
            ux1Var.addTextChangedListener(this.k0);
        }
        if (this.K == null) {
            this.K = new sn3(eVar.a.U);
        }
        Q();
    }

    @Override
    public final void m(int i, String str) {
        int max;
        if (!s()) {
            return;
        }
        this.u0 = SystemClock.uptimeMillis();
        if (str == null) {
            str = "";
        }
        String B = B(str);
        if (i < 0) {
            max = -1;
        } else {
            max = Math.max(0, Math.min(B.length(), i - (str.length() - B.length())));
        }
        this.P = true;
        this.I.e(this.L, max, B);
        this.P = false;
    }

    public final void n() {
        bq3 bq3Var = this.J;
        if (bq3Var != null) {
            bq3Var.c();
        }
        this.J = null;
        sn3 sn3Var = this.K;
        if (sn3Var != null) {
            sn3Var.b();
        }
        if (s()) {
            k();
        }
        op3 op3Var = this.w;
        if (op3Var != null) {
            op3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.M = null;
        K(0);
        H(false);
        pp3 pp3Var = this.a;
        if (pp3Var != null) {
            pp3Var.c();
        }
        e eVar = this.f;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        chatActivityEnterView.I1 = 0L;
        chatActivityEnterView.J1 = null;
        ap3 ap3Var = this.s;
        if (ap3Var != null && ap3Var.getRightMode() == 3) {
            this.s.e();
        }
        gq3 gq3Var = this.I;
        if (gq3Var != null) {
            gq3Var.f(false);
        }
        G(false);
        I();
        eVar.b();
    }

    @Override
    public final void o(String str) {
        String M;
        op3 op3Var = this.w;
        if (op3Var != null) {
            if (str == null) {
                M = null;
            } else {
                M = M(str);
            }
            op3Var.setLanguage(M);
        }
    }

    public final boolean p(RectF rectF) {
        cn0 cn0Var;
        ma2 ma2Var = this.e0;
        if (ma2Var == null || (cn0Var = ma2Var.r) == null) {
            return false;
        }
        Rect rect = cn0Var.V.m;
        if (rect.isEmpty()) {
            return false;
        }
        ma2 ma2Var2 = this.e0;
        int[] iArr = this.H;
        ma2Var2.getLocationInWindow(iArr);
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
        if (this.s0 && this.r != 0) {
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

    public final boolean v(float[] fArr) {
        ux1 ux1Var = this.f.a.I0;
        if (this.e0 == null || ux1Var == null || ux1Var.getLayout() == null) {
            return false;
        }
        ma2 ma2Var = this.e0;
        int[] iArr = this.F0;
        ma2Var.getLocationInWindow(iArr);
        int[] iArr2 = this.G0;
        ux1Var.getLocationInWindow(iArr2);
        fArr[0] = (ux1Var.getTotalPaddingLeft() + (iArr2[0] - iArr[0])) - ux1Var.getScrollX();
        fArr[1] = (ux1Var.getTotalPaddingTop() + (iArr2[1] - iArr[1])) - ux1Var.getScrollY();
        return true;
    }

    public final void w() {
        if (!s()) {
            return;
        }
        bq3 bq3Var = this.J;
        if (bq3Var != null) {
            bq3Var.c();
        }
        this.J = null;
        e eVar = this.f;
        Editable text = eVar.a.I0.getText();
        if (text != null && this.L <= text.length()) {
            this.P = true;
            this.I.a();
            text.delete(this.L, text.length());
            this.P = false;
        }
        P();
        k();
        G(false);
        this.w.setIsland(false);
        this.w.setSettings(false);
        this.w.setStopMode(false);
        I();
        K(0);
        eVar.b();
    }

    public final void x() {
        if (this.r == 1) {
            pm.r(this.w0);
            K(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            bq3 bq3Var = this.J;
            if (bq3Var != null) {
                bq3Var.p();
            }
        }
    }

    public final void z(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xo3.z(java.lang.String):void");
    }
}
