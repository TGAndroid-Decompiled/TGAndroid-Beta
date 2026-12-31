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
public final class w77 implements em7 {
    public float H;
    public z77 I;
    public int J;
    public a61 K;
    public boolean L;
    public boolean M;
    public boolean N;
    public String O;
    public ore P;
    public int Q;
    public boolean R;
    public int S;
    public Drawable T;
    public ore U;
    public int V;
    public rq9 W;
    public Paint X;
    public boolean Y;
    public Paint Z;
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
        if (this.Y) {
            f = 28.0f;
        } else {
            f = 15.0f;
        }
        return pm.M(f);
    }

    public final float d(nc2 nc2Var) {
        boolean h;
        float f;
        if (nc2Var.h3) {
            HashSet hashSet = nc2Var.g3;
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
        return pm.V1(f, f2, nc2Var.N1);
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
        z77 z77Var = this.I;
        if (z77Var != null && (hashSet = z77Var.K0) != null && hashSet.contains(Integer.valueOf(this.c))) {
            return false;
        }
        return true;
    }

    public final int i() {
        float f;
        if (this.P != null) {
            f = 32.0f;
        } else {
            f = 12.0f;
        }
        return pm.M(f);
    }

    public final int j() {
        StaticLayout staticLayout;
        if (this.P == null && (staticLayout = this.e) != null && staticLayout.getLineCount() != 0) {
            return Math.round(((this.e.getLineBottom(0) + this.e.getLineTop(0)) / 2.0f) - (pm.M(18.0f) / 2.0f));
        }
        return pm.M(8.0f) + (-i());
    }

    public final int k() {
        Drawable drawable;
        if (this.U != null && (drawable = this.T) != null) {
            return (int) Math.ceil((drawable.getIntrinsicWidth() * 0.8f) + pm.M(5.0f) + this.U.c + pm.M(24.0f));
        }
        return 0;
    }

    public final void l(Canvas canvas, float f, int i, int i2, boolean z, float f2) {
        int i3;
        Canvas canvas2;
        int i4;
        float f3;
        float f4;
        Paint paint = this.Z;
        if (paint == null) {
            paint = new Paint(1);
            this.Z = paint;
        }
        paint.setColor(ave.q1(f2, i));
        RectF rectF = pm.P;
        rectF.set(0.0f, -i(), f, pm.M(12.0f) + this.w);
        canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), this.Z);
        if (this.R) {
            i3 = pm.M(28.0f);
        } else {
            i3 = 0;
        }
        ore oreVar = this.P;
        if (oreVar != null) {
            oreVar.p = zo6.A(26.0f, (int) f, i3);
            canvas2 = canvas;
            i4 = i2;
            f3 = f2;
            oreVar.c(pm.M(14.0f), pm.M(17.0f) + (-i()), f3, i4, canvas2);
        } else {
            canvas2 = canvas;
            i4 = i2;
            f3 = f2;
        }
        if (this.R) {
            if (this.S != i4) {
                Drawable drawable = this.T;
                this.S = i4;
                drawable.setColorFilter(new PorterDuffColorFilter(i4, PorterDuff.Mode.SRC_IN));
            }
            Drawable drawable2 = this.T;
            float f5 = f3 * 255.0f;
            if (z) {
                f4 = 0.5f;
            } else {
                f4 = 1.0f;
            }
            drawable2.setAlpha((int) (f5 * f4));
            int M = ((int) f) - pm.M(10.0f);
            int j = j();
            this.T.setBounds(M - pm.M(18.0f), j, M, pm.M(18.0f) + j);
            this.T.draw(canvas2);
        }
    }

    public final void m(Canvas canvas, RectF rectF, int i, int i2, float f) {
        if (!this.R) {
            return;
        }
        int q1 = ave.q1(0.1f, i);
        if (this.V != q1) {
            rq9 rq9Var = this.W;
            this.V = q1;
            ave.G1(rq9Var, q1, true);
        }
        this.W.setBounds(pm.M(3.0f) + ((int) rectF.left), (int) (rectF.bottom - pm.M(38.0f)), (int) rectF.right, (int) rectF.bottom);
        int i3 = (int) (255.0f * f);
        this.W.setAlpha(i3);
        if (this.W.getCallback() != null) {
            this.W.draw(canvas);
        }
        this.X.setColor(en2.p(i2, 38));
        canvas.drawRect(rectF.left + pm.M(10.0f), (rectF.bottom - pm.M(38.0f)) - pm.i1(), rectF.right - pm.M(6.66f), rectF.bottom - pm.M(38.0f), this.X);
        float min = Math.min(rectF.width() - pm.M(12.0f), (this.T.getIntrinsicWidth() * 0.8f) + pm.M(5.0f) + this.U.c);
        float centerX = rectF.centerX() - (min / 2.0f);
        float M = rectF.bottom - (pm.M(38.0f) / 2.0f);
        if (this.S != i) {
            Drawable drawable = this.T;
            this.S = i;
            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        this.T.setAlpha(i3);
        Drawable drawable2 = this.T;
        drawable2.setBounds((int) centerX, (int) (M - ((drawable2.getIntrinsicHeight() * 0.8f) / 2.0f)), (int) ((this.T.getIntrinsicWidth() * 0.8f) + centerX), (int) zo6.e(this.T.getIntrinsicHeight(), 0.8f, 2.0f, M));
        this.T.draw(canvas);
        float intrinsicWidth = (this.T.getIntrinsicWidth() * 0.8f) + pm.M(5.0f) + centerX;
        ore oreVar = this.U;
        oreVar.p = pm.M(12.0f) + ((int) (min - ((this.T.getIntrinsicWidth() * 0.8f) + pm.M(5.0f))));
        oreVar.c(intrinsicWidth, M, f, i, canvas);
    }

    public final int n(nc2 nc2Var) {
        boolean z = this.N;
        int i = this.w;
        if (!z) {
            return i;
        }
        return pm.Y1(d(nc2Var), i, this.J);
    }

    public final boolean o(float f, float f2, float f3) {
        if (this.R && f >= f3 - pm.M(38.0f) && f <= f3 && f2 >= (-i())) {
            if (f2 <= pm.M(26.0f) + j()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p() {
        byte b = this.x;
        if ((b & 1) != 0 && (b & 2) == 0) {
            return true;
        }
        return false;
    }

    public final void q(int i, String str, boolean z) {
        boolean z2;
        if (i >= 75 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.R = z2;
        int i2 = 5;
        if (z2) {
            this.U = new ore(rf6.M0(2131751688, null).toUpperCase(), oia.S0 - 3, pm.o());
            Drawable e = c50.e(a.b, 2131232118);
            this.T = e;
            e.setColorFilter(new PorterDuffColorFilter(this.S, PorterDuff.Mode.SRC_IN));
            this.W = ave.Y(this.V, 0, 0, Math.min(5, oia.U0), 0);
            this.X = new Paint(1);
        }
        if (TextUtils.isEmpty(str)) {
            this.O = null;
            this.P = null;
            return;
        }
        this.O = str;
        String b = b(str);
        int i3 = oia.S0 - 1;
        fs8 fs8Var = tk2.a;
        if (i <= 120) {
            if (i > 50) {
                i2 = 3;
            } else {
                i2 = 2;
            }
        }
        ore oreVar = new ore(b, i3 - (i2 / 2), pm.o());
        this.P = oreVar;
        this.Q = pm.M(4.0f) + ((int) (oreVar.a.getTextSize() * 1.714f));
    }

    public final void r(String str, boolean z) {
        this.Y = true;
        this.R = !z;
        if (!z) {
            Drawable e = c50.e(a.b, 2131232118);
            this.T = e;
            e.setColorFilter(new PorterDuffColorFilter(this.S, PorterDuff.Mode.SRC_IN));
            this.W = ave.Y(this.V, 0, 0, Math.min(5, oia.U0), 0);
        }
        ore oreVar = null;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.O = str;
        if (str != null) {
            oreVar = new ore(str, Math.max(8, oia.S0 - 4), null);
        }
        this.P = oreVar;
        this.Q = 0;
    }

    public final float s(ArrayList arrayList) {
        w77 w77Var;
        int i;
        if (arrayList == null) {
            return 0.0f;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size() && (w77Var = (w77) arrayList.get(i3)) != this; i3++) {
            int i4 = w77Var.f;
            if (w77Var.N && w77Var.h()) {
                i = w77Var.J;
            } else {
                i = w77Var.w;
            }
            i2 += i + i4 + w77Var.h;
        }
        return i2;
    }

    public final float t(ArrayList arrayList, nc2 nc2Var) {
        w77 w77Var;
        if (arrayList == null) {
            return 0.0f;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size() && (w77Var = (w77) arrayList.get(i2)) != this; i2++) {
            i += w77Var.n(nc2Var) + w77Var.f + w77Var.h;
        }
        return i;
    }
}
