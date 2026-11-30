package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.a;
public final class x67 implements el7 {
    public float E;
    public a77 F;
    public int G;
    public w41 H;
    public boolean I;
    public boolean J;
    public boolean K;
    public String L;
    public mob M;
    public int N;
    public boolean O;
    public int P;
    public Drawable Q;
    public mob R;
    public int S;
    public hf0 T;
    public Paint U;
    public boolean V;
    public Paint W;
    public boolean a;
    public boolean b;
    public int c;
    public StaticLayout e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public byte x;
    public final AtomicReference d = new AtomicReference();
    public final ArrayList y = new ArrayList();

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        String replaceAll = str.toLowerCase().replaceAll("\\W|lang$", "");
        replaceAll.getClass();
        char c = 65535;
        switch (replaceAll.hashCode()) {
            case -1886433663:
                if (replaceAll.equals("actionscript")) {
                    c = 0;
                    break;
                }
                break;
            case -1408289185:
                if (replaceAll.equals("aspnet")) {
                    c = 1;
                    break;
                }
                break;
            case -1395746259:
                if (replaceAll.equals("bbcode")) {
                    c = 2;
                    break;
                }
                break;
            case -1351281305:
                if (replaceAll.equals("csharp")) {
                    c = 3;
                    break;
                }
                break;
            case -1265393852:
                if (replaceAll.equals("fsharp")) {
                    c = 4;
                    break;
                }
                break;
            case -1081245651:
                if (replaceAll.equals("matlab")) {
                    c = 5;
                    break;
                }
                break;
            case -973197092:
                if (replaceAll.equals("python")) {
                    c = 6;
                    break;
                }
                break;
            case -522285947:
                if (replaceAll.equals("typescript")) {
                    c = 7;
                    break;
                }
                break;
            case 114:
                if (replaceAll.equals("r")) {
                    c = '\b';
                    break;
                }
                break;
            case 3184:
                if (replaceAll.equals("cs")) {
                    c = '\t';
                    break;
                }
                break;
            case 3401:
                if (replaceAll.equals("js")) {
                    c = '\n';
                    break;
                }
                break;
            case 3479:
                if (replaceAll.equals("md")) {
                    c = 11;
                    break;
                }
                break;
            case 3593:
                if (replaceAll.equals("py")) {
                    c = '\f';
                    break;
                }
                break;
            case 3632:
                if (replaceAll.equals("rb")) {
                    c = '\r';
                    break;
                }
                break;
            case 3704:
                if (replaceAll.equals("tl")) {
                    c = 14;
                    break;
                }
                break;
            case 3711:
                if (replaceAll.equals("ts")) {
                    c = 15;
                    break;
                }
                break;
            case 96891:
                if (replaceAll.equals("asm")) {
                    c = 16;
                    break;
                }
                break;
            case 98723:
                if (replaceAll.equals("cpp")) {
                    c = 17;
                    break;
                }
                break;
            case 98819:
                if (replaceAll.equals("css")) {
                    c = 18;
                    break;
                }
                break;
            case 98822:
                if (replaceAll.equals("csv")) {
                    c = 19;
                    break;
                }
                break;
            case 104420:
                if (replaceAll.equals("ini")) {
                    c = 20;
                    break;
                }
                break;
            case 105551:
                if (replaceAll.equals("jsx")) {
                    c = 21;
                    break;
                }
                break;
            case 110968:
                if (replaceAll.equals("php")) {
                    c = 22;
                    break;
                }
                break;
            case 112080:
                if (replaceAll.equals("qml")) {
                    c = 23;
                    break;
                }
                break;
            case 114126:
                if (replaceAll.equals("sql")) {
                    c = 24;
                    break;
                }
                break;
            case 114922:
                if (replaceAll.equals("tlb")) {
                    c = 25;
                    break;
                }
                break;
            case 115161:
                if (replaceAll.equals("tsx")) {
                    c = 26;
                    break;
                }
                break;
            case 118807:
                if (replaceAll.equals("xml")) {
                    c = 27;
                    break;
                }
                break;
            case 119768:
                if (replaceAll.equals("yml")) {
                    c = 28;
                    break;
                }
                break;
            case 3154628:
                if (replaceAll.equals("func")) {
                    c = 29;
                    break;
                }
                break;
            case 3175934:
                if (replaceAll.equals("glsl")) {
                    c = 30;
                    break;
                }
                break;
            case 3205725:
                if (replaceAll.equals("hlsl")) {
                    c = 31;
                    break;
                }
                break;
            case 3213227:
                if (replaceAll.equals("html")) {
                    c = ' ';
                    break;
                }
                break;
            case 3213448:
                if (replaceAll.equals("http")) {
                    c = '!';
                    break;
                }
                break;
            case 3271912:
                if (replaceAll.equals("json")) {
                    c = '\"';
                    break;
                }
                break;
            case 3318169:
                if (replaceAll.equals("less")) {
                    c = '#';
                    break;
                }
                break;
            case 3373901:
                if (replaceAll.equals("nasm")) {
                    c = '$';
                    break;
                }
                break;
            case 3404364:
                if (replaceAll.equals("objc")) {
                    c = '%';
                    break;
                }
                break;
            case 3511770:
                if (replaceAll.equals("ruby")) {
                    c = '&';
                    break;
                }
                break;
            case 3522862:
                if (replaceAll.equals("sass")) {
                    c = '\'';
                    break;
                }
                break;
            case 3524784:
                if (replaceAll.equals("scss")) {
                    c = '(';
                    break;
                }
                break;
            case 3561037:
                if (replaceAll.equals("tl-b")) {
                    c = ')';
                    break;
                }
                break;
            case 3642020:
                if (replaceAll.equals("wasm")) {
                    c = '*';
                    break;
                }
                break;
            case 3701415:
                if (replaceAll.equals("yaml")) {
                    c = '+';
                    break;
                }
                break;
            case 94833107:
                if (replaceAll.equals("cobol")) {
                    c = ',';
                    break;
                }
                break;
            case 101429325:
                if (replaceAll.equals("json5")) {
                    c = '-';
                    break;
                }
                break;
            case 101429384:
                if (replaceAll.equals("jsonp")) {
                    c = '.';
                    break;
                }
                break;
            case 112003953:
                if (replaceAll.equals("vbnet")) {
                    c = '/';
                    break;
                }
                break;
            case 188995949:
                if (replaceAll.equals("javascript")) {
                    c = '0';
                    break;
                }
                break;
            case 213985633:
                if (replaceAll.equals("autohotkey")) {
                    c = '1';
                    break;
                }
                break;
            case 246938863:
                if (replaceAll.equals("markdown")) {
                    c = '2';
                    break;
                }
                break;
            case 499384161:
                if (replaceAll.equals("visual-basic")) {
                    c = '3';
                    break;
                }
                break;
            case 1064174568:
                if (replaceAll.equals("gdscript")) {
                    c = '4';
                    break;
                }
                break;
            case 1067478602:
                if (replaceAll.equals("objectivec")) {
                    c = '5';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return "ActionScript";
            case 1:
                return "ASP.NET";
            case 2:
                return "BBCode";
            case 3:
            case '\t':
                return "C#";
            case 4:
                return "F#";
            case 5:
            case '\b':
            case 14:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 26:
            case 27:
            case 28:
            case 30:
            case 31:
            case ' ':
            case '!':
            case '\"':
            case '#':
            case '$':
            case '\'':
            case '(':
            case '*':
            case '+':
            case ',':
            case '-':
            case '.':
                return str.toUpperCase();
            case 6:
            case '\f':
                return "Python";
            case 7:
            case 15:
                return "TypeScript";
            case '\n':
            case '0':
                return "JavaScript";
            case 11:
            case '2':
                return "Markdown";
            case '\r':
            case '&':
                return "Ruby";
            case 17:
                return "C++";
            case 25:
            case ')':
                return "TL-B";
            case 29:
                return "FunC";
            case '%':
            case '5':
                return "Objective-C";
            case '/':
                return "VB.NET";
            case '1':
                return "AutoHotKey";
            case '3':
                return "Visual Basic";
            case '4':
                return "GDScript";
            default:
                return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
        }
    }

    @Override
    public final Layout a() {
        return this.e;
    }

    public final int c() {
        float f;
        if (this.V) {
            f = 28.0f;
        } else {
            f = 15.0f;
        }
        return hl.M(f);
    }

    public final float d(mc2 mc2Var) {
        boolean h;
        float f;
        if (mc2Var.f3) {
            HashSet hashSet = mc2Var.e3;
            h = true;
            if (hashSet != null && hashSet.contains(Integer.valueOf(this.c))) {
                h = false;
            }
        } else {
            h = h();
        }
        float f2 = 0.0f;
        if (h) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (h()) {
            f2 = 1.0f;
        }
        return hl.S1(f, f2, mc2Var.L1);
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final View f() {
        return null;
    }

    @Override
    public final String g() {
        return null;
    }

    public final boolean h() {
        HashSet hashSet;
        a77 a77Var = this.F;
        if (a77Var != null && (hashSet = a77Var.K0) != null && hashSet.contains(Integer.valueOf(this.c))) {
            return false;
        }
        return true;
    }

    public final int i() {
        float f;
        if (this.M != null) {
            f = 32.0f;
        } else {
            f = 12.0f;
        }
        return hl.M(f);
    }

    public final int j() {
        StaticLayout staticLayout;
        if (this.M == null && (staticLayout = this.e) != null && staticLayout.getLineCount() != 0) {
            return Math.round(((this.e.getLineBottom(0) + this.e.getLineTop(0)) / 2.0f) - (hl.M(18.0f) / 2.0f));
        }
        return hl.M(8.0f) + (-i());
    }

    public final void k(Canvas canvas, float f, int i, int i2, boolean z, float f2) {
        int i3;
        Canvas canvas2;
        int i4;
        float f3;
        float f4;
        Paint paint = this.W;
        if (paint == null) {
            paint = new Paint(1);
            this.W = paint;
        }
        paint.setColor(xrb.p1(f2, i));
        RectF rectF = hl.P;
        rectF.set(0.0f, -i(), f, hl.M(12.0f) + this.w);
        canvas.drawRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), this.W);
        if (this.O) {
            i3 = hl.M(28.0f);
        } else {
            i3 = 0;
        }
        mob mobVar = this.M;
        if (mobVar != null) {
            mobVar.p = uv6.y(26.0f, (int) f, i3);
            canvas2 = canvas;
            i4 = i2;
            f3 = f2;
            mobVar.c(hl.M(14.0f), hl.M(17.0f) + (-i()), f3, i4, canvas2);
        } else {
            canvas2 = canvas;
            i4 = i2;
            f3 = f2;
        }
        if (this.O) {
            if (this.P != i4) {
                Drawable drawable = this.Q;
                this.P = i4;
                drawable.setColorFilter(new PorterDuffColorFilter(i4, PorterDuff.Mode.SRC_IN));
            }
            Drawable drawable2 = this.Q;
            float f5 = f3 * 255.0f;
            if (z) {
                f4 = 0.5f;
            } else {
                f4 = 1.0f;
            }
            drawable2.setAlpha((int) (f5 * f4));
            int M = ((int) f) - hl.M(10.0f);
            int j = j();
            this.Q.setBounds(M - hl.M(18.0f), j, M, hl.M(18.0f) + j);
            this.Q.draw(canvas2);
        }
    }

    public final int l(mc2 mc2Var) {
        boolean z = this.K;
        int i = this.w;
        if (!z) {
            return i;
        }
        return hl.V1(d(mc2Var), i, this.G);
    }

    public final boolean m(float f, float f2, float f3) {
        if (this.O && f >= f3 - hl.M(38.0f) && f <= f3 && f2 >= (-i())) {
            if (f2 <= hl.M(26.0f) + j()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean n() {
        byte b = this.x;
        if ((b & 1) != 0 && (b & 2) == 0) {
            return true;
        }
        return false;
    }

    public final void o(int i, String str, boolean z) {
        boolean z2;
        if (i >= 75 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.O = z2;
        int i2 = 5;
        if (z2) {
            this.R = new mob(xd6.M0(2131751722, null).toUpperCase(), qia.S0 - 3, hl.o());
            Drawable e = b00.e(a.b, 2131232111);
            this.Q = e;
            e.setColorFilter(new PorterDuffColorFilter(this.P, PorterDuff.Mode.SRC_IN));
            this.T = xrb.a0(this.S, 0, 0, Math.min(5, qia.U0), 0);
            this.U = new Paint(1);
        }
        if (TextUtils.isEmpty(str)) {
            this.L = null;
            this.M = null;
            return;
        }
        this.L = str;
        String b = b(str);
        int i3 = qia.S0 - 1;
        jq8 jq8Var = wk2.a;
        if (i <= 120) {
            if (i > 50) {
                i2 = 3;
            } else {
                i2 = 2;
            }
        }
        mob mobVar = new mob(b, i3 - (i2 / 2), hl.o());
        this.M = mobVar;
        this.N = hl.M(4.0f) + ((int) (mobVar.a.getTextSize() * 1.714f));
    }

    public final void p(String str, boolean z) {
        this.V = true;
        this.O = !z;
        if (!z) {
            Drawable e = b00.e(a.b, 2131232111);
            this.Q = e;
            e.setColorFilter(new PorterDuffColorFilter(this.P, PorterDuff.Mode.SRC_IN));
            this.T = xrb.a0(this.S, 0, 0, Math.min(5, qia.U0), 0);
        }
        mob mobVar = null;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.L = str;
        if (str != null) {
            mobVar = new mob(str, Math.max(8, qia.S0 - 4), null);
        }
        this.M = mobVar;
        this.N = 0;
    }

    public final float q(ArrayList arrayList) {
        x67 x67Var;
        int i;
        if (arrayList == null) {
            return 0.0f;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size() && (x67Var = (x67) arrayList.get(i3)) != this; i3++) {
            int i4 = x67Var.f;
            if (x67Var.K && x67Var.h()) {
                i = x67Var.G;
            } else {
                i = x67Var.w;
            }
            i2 += i + i4 + x67Var.h;
        }
        return i2;
    }

    public final float r(ArrayList arrayList, mc2 mc2Var) {
        x67 x67Var;
        if (arrayList == null) {
            return 0.0f;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size() && (x67Var = (x67) arrayList.get(i2)) != this; i2++) {
            i += x67Var.l(mc2Var) + x67Var.f + x67Var.h;
        }
        return i;
    }
}
