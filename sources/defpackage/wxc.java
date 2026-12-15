package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
public final class wxc implements yq3 {
    public static boolean p0;
    public static final HashMap q0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public String H;
    public String[] J;
    public boolean K;
    public nxc L;
    public long O;
    public long P;
    public boolean U;
    public zq3 V;
    public n7 Y;
    public int Z;
    public final Context a;
    public int a0;
    public final c b;
    public float b0;
    public op3 d;
    public int d0;
    public bub e;
    public zq3 f;
    public String g0;
    public zxc h;
    public int h0;
    public String i0;
    public boolean j0;
    public boolean k0;
    public String n0;
    public long r;
    public long s;
    public volatile long w;
    public volatile long x;
    public volatile int y;
    public byte c = 0;
    public String n = "";
    public final sxc I = new sxc(this, (byte) 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public float Q = 0.0f;
    public float R = 1.0f;
    public float S = 0.0f;
    public float T = 1.0f;
    public final float[] W = new float[3];
    public final sxc X = new sxc(this, (byte) 1);
    public String c0 = "";
    public final int[] e0 = new int[2];
    public final int[] f0 = new int[2];
    public final oxc l0 = new oxc(this, (byte) 0);
    public final sxc m0 = new sxc(this, (byte) 2);
    public final oxc o0 = new oxc(this, (byte) 1);

    public wxc(Context context, c cVar) {
        this.a = context;
        this.b = cVar;
    }

    public static ArrayList x(String[] strArr, boolean z, qmc qmcVar) {
        String[] strArr2;
        qmc qmcVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            hp3 W = DictationAsr.W(str);
            if (W != null) {
                strArr2 = W.d(str);
            } else {
                strArr2 = new String[0];
            }
            String[] strArr3 = strArr2;
            if (strArr3.length < 2) {
                arrayList.add(null);
                qmcVar2 = qmcVar;
            } else {
                String x0 = DictationAsr.x0(W, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < strArr3.length; i4++) {
                    arrayList2.add(xp3.R(strArr3[i4]));
                    if (!z && DictationAsr.E(str) && strArr3[i4].equals(x0)) {
                        i3 = i4;
                    }
                }
                qmcVar2 = qmcVar;
                arrayList.add(new txc(xp3.S(x0), arrayList2, i3, new kr2(str, strArr3, qmcVar2, i2, (byte) 8)));
            }
            qmcVar = qmcVar2;
            i = i2;
        }
        return arrayList;
    }

    public static String y(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        while (i < str.length()) {
            int codePointAt = str.codePointAt(i);
            if (Character.isLetterOrDigit(codePointAt)) {
                sb.appendCodePoint(Character.toLowerCase(codePointAt));
            }
            i += Character.charCount(codePointAt);
        }
        if (sb.length() == 0) {
            return str;
        }
        return sb.toString();
    }

    @Override
    public final void a(String str, String str2) {
        if (this.c == 2) {
            if (!str.isEmpty()) {
                this.n = str;
            }
            StringBuilder p = zs8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            zf4.b(p.toString());
            this.f = null;
            if (rdf.a == this) {
                rdf.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            zxc zxcVar = this.h;
            if (isEmpty) {
                if (zxcVar != null) {
                    zxcVar.m();
                }
            } else if (zxcVar != null) {
                zxcVar.setText(this.n);
                this.h.setListening(false);
            }
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = this.M;
        int size = arrayList.size();
        ArrayList arrayList2 = this.N;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }

    public final void c() {
        String s0 = DictationAsr.s0();
        if (s0 != null) {
            String L = xp3.L(s0);
            zxc zxcVar = this.h;
            if (zxcVar != null) {
                zxcVar.setLanguage(L);
            }
            nxc nxcVar = this.L;
            if (nxcVar != null && this.K) {
                this.n0 = L;
                nxcVar.setLanguage(L);
            }
        }
    }

    @Override
    public final void e(float f) {
        if (this.c == 2) {
            if (this.K) {
                nxc nxcVar = this.L;
                if (nxcVar != null) {
                    nxcVar.setLevel(f);
                    return;
                }
                return;
            }
            zxc zxcVar = this.h;
            if (zxcVar != null) {
                zxcVar.setLevel(f);
            }
        }
    }

    @Override
    public final void f(String str) {
        i(-1, str);
    }

    public final void g() {
        ArrayList arrayList = this.M;
        ArrayList arrayList2 = this.N;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    public final boolean[] h(ArrayList arrayList, float f, float f2) {
        long max;
        boolean z;
        boolean[] zArr = new boolean[arrayList.size()];
        if (this.c == 4) {
            long j = this.P;
            if (j > 0 && (f > 0.001f || f2 < 0.999f)) {
                float f3 = (float) j;
                long j2 = f * f3;
                long j3 = f2 * f3;
                int i = 0;
                long j4 = 0;
                while (i < arrayList.size()) {
                    long j5 = ((vxc) arrayList.get(i)).b;
                    if (((vxc) arrayList.get(i)).c >= 0) {
                        max = ((vxc) arrayList.get(i)).c;
                    } else {
                        max = Math.max(j4, j5 - 900);
                    }
                    long j6 = (max + j5) / 2;
                    if (j6 >= j2 && j6 <= j3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    zArr[i] = z;
                    i++;
                    j4 = j5;
                }
            }
        }
        return zArr;
    }

    @Override
    public final void i(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            zxc zxcVar = this.h;
            if (zxcVar != null) {
                zxcVar.t(i, str);
            }
        }
    }

    @Override
    public final void j(String str) {
        String L;
        if (str == null) {
            L = null;
        } else {
            L = xp3.L(str);
        }
        zxc zxcVar = this.h;
        if (zxcVar != null && this.c == 2) {
            zxcVar.setLanguage(L);
        }
        nxc nxcVar = this.L;
        if (nxcVar != null && this.K && this.c == 2) {
            this.n0 = L;
            nxcVar.setLanguage(L);
        }
    }

    public final void k(String str, boolean z) {
        boolean z2;
        zxc zxcVar;
        nxc nxcVar;
        nxc nxcVar2;
        String str2;
        String str3;
        byte b = this.c;
        if (b != 0 || this.h != null || this.L != null) {
            if (this.K && b == 4 && this.b.c() && ("chat paused".equals(str) || "destroy".equals(str))) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.K && this.c != 0 && !z2) {
                q0.remove(r());
            }
            if (this.c != 0) {
                StringBuilder p = zs8.p("VoiceLive: dispose (", str, ") state=");
                byte b2 = this.c;
                if (b2 == 2) {
                    str3 = "live";
                } else if (b2 == 3) {
                    str3 = "review";
                } else if (b2 == 4) {
                    str3 = "paused";
                } else {
                    str3 = "buffering";
                }
                p.append(str3);
                p.append(" chars=");
                p.append(this.n.length());
                p.append(" chunks=");
                o40.q(this.y, p);
            }
            this.c = (byte) 0;
            this.H = null;
            bm.r(this.X);
            zq3 zq3Var = this.V;
            if (zq3Var != null) {
                zq3Var.c();
                this.V = null;
            }
            l(true);
            if (z2) {
                if (this.V == null) {
                    g();
                }
                uxc uxcVar = new uxc();
                ArrayList arrayList = uxcVar.a;
                ArrayList arrayList2 = this.M;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    vxc vxcVar = (vxc) obj;
                    vxc vxcVar2 = new vxc(vxcVar.a, vxcVar.b);
                    vxcVar2.c = vxcVar.c;
                    arrayList.add(vxcVar2);
                }
                ArrayList arrayList3 = this.N;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    vxc vxcVar3 = (vxc) obj2;
                    vxc vxcVar4 = new vxc(vxcVar3.a, vxcVar3.b);
                    vxcVar4.c = vxcVar3.c;
                    arrayList.add(vxcVar4);
                }
                uxcVar.b = this.P;
                uxcVar.c = this.Q;
                uxcVar.d = this.R;
                uxcVar.e = this.g0;
                uxcVar.g = this.h0;
                uxcVar.f = this.i0;
                uxcVar.h = this.j0;
                uxcVar.i = this.n0;
                q0.put(r(), uxcVar);
                StringBuilder sb = new StringBuilder("VoiceLive: field: kept for the chat (");
                sb.append(arrayList.size());
                sb.append(" words");
                if (this.g0 != null) {
                    str2 = ", styled / edited";
                } else {
                    str2 = "";
                }
                sb.append(str2);
                sb.append(")");
                zf4.b(sb.toString());
            }
            this.g0 = null;
            this.i0 = null;
            this.k0 = false;
            if (!z || (nxcVar2 = this.L) == null || !nxcVar2.Q) {
                this.b.g(Float.NaN, 0.0f);
            }
            if (z && (nxcVar = this.L) != null && nxcVar.Q) {
                nxcVar.Q = false;
                nxcVar.e0 = -1;
                nxcVar.invalidate();
            }
            bm.r(this.I);
            DictationAsr.f0(this.o0);
            bm.r(this.m0);
            bm.r(this.l0);
            if (rdf.a == this) {
                rdf.a = null;
            }
            zq3 zq3Var2 = this.f;
            if (zq3Var2 != null) {
                zq3Var2.c();
                this.f = null;
            }
            op3 op3Var = this.d;
            if (op3Var != null) {
                op3Var.d();
                this.d = null;
            }
            this.e = null;
            if (z && (zxcVar = this.h) != null) {
                zxcVar.m();
            }
        }
    }

    public final void l(boolean z) {
        String obj;
        n7 n7Var = this.Y;
        if (n7Var == null) {
            return;
        }
        this.Y = null;
        if (n7Var.getText() == null) {
            obj = this.n;
        } else {
            obj = n7Var.getText().toString();
        }
        this.n = obj;
        this.g0 = obj.trim();
        this.h0 = b().size();
        if (z && this.L != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.n);
            this.L.E(arrayList, null, false);
        }
        if (n7Var.hasFocus()) {
            bm.w1(n7Var);
        }
        bm.E2(n7Var);
    }

    public final void m(Object obj) {
        String str;
        if (obj != null && !this.k0 && this.L != null) {
            boolean z = false;
            if (this.Y != null) {
                l(false);
            }
            String str2 = this.i0;
            if (str2 == null) {
                str2 = this.n.trim();
                this.i0 = str2;
                if (this.g0 != null) {
                    z = true;
                }
                this.j0 = z;
            }
            if (!str2.isEmpty()) {
                this.k0 = true;
                this.L.setBusy(true);
                StringBuilder sb = new StringBuilder("VoiceLive: field: style ");
                c cVar = this.b;
                cVar.getClass();
                if (obj instanceof uo3) {
                    str = ((uo3) obj).a();
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(" in place on ");
                sb.append(str2.length());
                sb.append(" chars");
                zf4.b(sb.toString());
                cVar.f(obj, str2, new a24(this, SystemClock.uptimeMillis(), (byte) 3));
            }
        }
    }

    public final void n(int i, ByteBuffer byteBuffer) {
        op3 op3Var = this.d;
        bub bubVar = this.e;
        if (op3Var != null && bubVar != null) {
            this.E = (char) 48000;
            this.F = (byte) 2;
            this.y++;
            this.w += i;
            int c = bubVar.c(i, byteBuffer);
            if (bubVar.b <= 0) {
                if (!this.G) {
                    this.G = true;
                    zf4.l("VoiceLive: recorder rate 48000 Hz isn't a multiple of 16 kHz: no transcript");
                }
            } else if (c > 0) {
                this.x += c;
                byte[] bArr = (byte[]) bubVar.g;
                if (c > 0) {
                    synchronized (op3Var.a) {
                        if (op3Var.d) {
                            return;
                        }
                        op3Var.a(c, bArr);
                        int i2 = c / 2;
                        for (int i3 = 0; i3 < i2; i3++) {
                            int i4 = i3 << 1;
                            double d = (short) ((bArr[i4] & 255) | (bArr[i4 + 1] << 8));
                            op3Var.h = (d * d) + op3Var.h;
                        }
                        int i5 = op3Var.i + i2;
                        op3Var.i = i5;
                        if (i5 >= 1600) {
                            double sqrt = Math.sqrt(op3Var.h / Math.max(1, i5));
                            op3Var.h = 0.0d;
                            op3Var.i = 0;
                            uq3 uq3Var = op3Var.g;
                            if (uq3Var != null) {
                                uq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void o(zq3 zq3Var, String str, int i) {
        if (zq3Var == this.f || zq3Var == this.V) {
            if (!this.K) {
                i(i, str);
                return;
            }
            byte b = this.c;
            if (b != 2 && b != 4) {
                return;
            }
            w(zq3Var, str);
            p();
        }
    }

    public final void p() {
        int i;
        ArrayList b = b();
        n7 n7Var = this.Y;
        int i2 = 0;
        if (n7Var != null) {
            Editable text = n7Var.getText();
            if (text != null) {
                int i3 = this.a0;
                String str = "";
                if (i3 < 0 || this.c0.length() + i3 != text.length() || !text.toString().substring(this.a0).equals(this.c0)) {
                    this.Z = Math.min(this.d0, b.size());
                    this.a0 = text.length();
                    this.c0 = "";
                }
                if (this.Z > b.size()) {
                    this.Z = b.size();
                }
                this.d0 = b.size();
                StringBuilder sb = new StringBuilder();
                for (int i4 = this.Z; i4 < b.size(); i4++) {
                    if (sb.length() > 0) {
                        sb.append(' ');
                    }
                    sb.append(((vxc) b.get(i4)).a);
                }
                if (sb.length() != 0 || !this.c0.isEmpty()) {
                    if (sb.length() > 0 && (i = this.a0) > 0 && !Character.isWhitespace(text.charAt(i - 1))) {
                        i2 = 1;
                    }
                    if (sb.length() != 0) {
                        if (i2 != 0) {
                            str = " ";
                        }
                        str = str + ((Object) sb);
                    }
                    if (!str.equals(this.c0)) {
                        text.replace(this.a0, text.length(), str);
                        this.c0 = str;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = null;
        if (this.g0 != null) {
            if (this.h0 > b.size()) {
                this.h0 = b.size();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.g0);
            StringBuilder sb2 = new StringBuilder(this.g0);
            for (int i5 = this.h0; i5 < b.size(); i5++) {
                arrayList.add(((vxc) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((vxc) b.get(i5)).a);
            }
            this.n = sb2.toString();
            nxc nxcVar = this.L;
            if (nxcVar != null) {
                nxcVar.E(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] h = h(b, this.Q, this.R);
        if (this.U) {
            zArr = h(b, this.S, this.T);
        }
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(b.size());
        boolean[] zArr2 = new boolean[b.size()];
        int i6 = 0;
        while (i2 < b.size()) {
            if (zArr == null || !zArr[i2] || !h[i2]) {
                arrayList2.add(((vxc) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr2[i6] = h[i2];
                if (!h[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((vxc) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        nxc nxcVar2 = this.L;
        if (nxcVar2 != null) {
            nxcVar2.E(arrayList2, Arrays.copyOf(zArr2, i6), this.U);
        }
    }

    public final void q() {
        int i;
        c cVar = this.b;
        jwa jwaVar = cVar.a.b2;
        if (jwaVar == null) {
            return;
        }
        if (this.L == null) {
            this.L = new nxc(this.a, cVar.a.K4, new wha(this, jwaVar));
        }
        View a = cVar.a();
        if (this.L.getParent() != jwaVar) {
            bm.E2(this.L);
            if (a != null && a.getParent() == jwaVar) {
                i = jwaVar.indexOfChild(a);
            } else {
                i = -1;
            }
            nxc nxcVar = this.L;
            if (i >= 0) {
                jwaVar.addView(nxcVar, i, x2f.c(-1.0f, -1));
            } else {
                jwaVar.addView(nxcVar, x2f.c(-1.0f, -1));
            }
        }
        this.L.L();
        this.L.setPaused(false);
        this.L.setListening(true);
        p();
        this.L.G();
        zf4.b("VoiceLive: field shown");
    }

    public final String r() {
        StringBuilder sb = new StringBuilder();
        c cVar = this.b;
        sb.append(cVar.a.R);
        sb.append(":");
        sb.append(cVar.a.F3);
        return sb.toString();
    }

    public final void s() {
        String[] strArr;
        if (DictationAsr.M()) {
            strArr = xp3.K0;
        } else {
            strArr = null;
        }
        this.J = strArr;
        zxc zxcVar = this.h;
        if (zxcVar != null) {
            zxcVar.setDetected(strArr);
        }
        nxc nxcVar = this.L;
        if (nxcVar != null) {
            nxcVar.setDetected(this.J);
        }
        jgc jgcVar = new jgc(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        zq3 zq3Var = new zq3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, jgcVar);
        jgcVar.b = zq3Var;
        this.f = zq3Var;
        zq3Var.B = this.d;
        zq3Var.o();
    }

    public final void t() {
        float f;
        byte b;
        String str;
        int i;
        int i2;
        boolean z;
        int f2;
        float f3;
        boolean z2;
        int i3;
        String str2;
        long j;
        long j2;
        Object[] objArr;
        Object[] objArr2;
        float f4;
        float f5;
        float f6;
        long j3;
        byte b2 = this.c;
        if (b2 != 3) {
            boolean z3 = false;
            boolean z4 = true;
            if (b2 == 0 && ij7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                uxc uxcVar = (uxc) q0.get(r());
                if (uxcVar != null) {
                    sxc sxcVar = this.m0;
                    sxc sxcVar2 = this.X;
                    float[] fArr = this.W;
                    this.K = true;
                    ArrayList arrayList = this.M;
                    arrayList.clear();
                    ArrayList arrayList2 = uxcVar.a;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        boolean z5 = z4;
                        vxc vxcVar = (vxc) obj;
                        vxc vxcVar2 = new vxc(vxcVar.a, vxcVar.b);
                        vxcVar2.c = vxcVar.c;
                        arrayList.add(vxcVar2);
                        z4 = z5;
                    }
                    boolean z6 = z4;
                    long j4 = 0;
                    this.N.clear();
                    this.P = uxcVar.b;
                    this.g0 = uxcVar.e;
                    this.h0 = Math.min(uxcVar.g, arrayList.size());
                    this.i0 = uxcVar.f;
                    this.j0 = uxcVar.h;
                    this.n0 = uxcVar.i;
                    this.c = (byte) 4;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    if (uxcVar.c <= 0.001f && uxcVar.d >= 0.999f) {
                        objArr = null;
                    } else {
                        objArr = z6 ? 1 : 0;
                    }
                    if (this.b.b(fArr) && (fArr[0] > 0.001f || fArr[z6 ? 1 : 0] < 0.999f)) {
                        objArr2 = z6 ? 1 : 0;
                    } else {
                        objArr2 = null;
                    }
                    if (objArr != null && objArr2 == null && this.P > 0) {
                        float f7 = uxcVar.c;
                        this.Q = f7;
                        float f8 = uxcVar.d;
                        this.R = f8;
                        boolean[] h = h(arrayList, f7, f8);
                        float f9 = this.Q;
                        float f10 = (float) this.P;
                        long j5 = f9 * f10;
                        long j6 = this.R * f10;
                        ArrayList arrayList3 = new ArrayList();
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            if (h[i5]) {
                                j3 = j6;
                            } else {
                                vxc vxcVar3 = (vxc) arrayList.get(i5);
                                j3 = j6;
                                long j7 = j4;
                                vxcVar3.b = Math.max(j7, vxcVar3.b - j5);
                                long j8 = vxcVar3.c;
                                if (j8 >= j7) {
                                    vxcVar3.c = Math.max(j7, j8 - j5);
                                }
                                arrayList3.add(vxcVar3);
                            }
                            i5++;
                            j6 = j3;
                            j4 = 0;
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList3);
                        this.P = Math.max(0L, j6 - j5);
                        this.Q = 0.0f;
                        this.R = 1.0f;
                    } else if (objArr2 != null) {
                        this.Q = fArr[0];
                        this.R = fArr[z6 ? 1 : 0];
                    }
                    zf4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.P + " ms)");
                    q();
                    nxc nxcVar = this.L;
                    if (nxcVar != null) {
                        nxcVar.setListening(false);
                        this.L.setPaused(z6);
                        nxc nxcVar2 = this.L;
                        if (this.i0 != null) {
                            z3 = true;
                        }
                        nxcVar2.setRevertShown(z3);
                        nxc nxcVar3 = this.L;
                        wha whaVar = nxcVar3.a;
                        nxcVar3.G();
                        nxcVar3.V = 1.0f;
                        boolean z7 = nxcVar3.S;
                        if (z7) {
                            f4 = 1.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        nxcVar3.W = f4;
                        if (z7 && whaVar.i()) {
                            f5 = 1.0f;
                        } else {
                            f5 = 0.0f;
                        }
                        nxcVar3.T0 = f5;
                        whaVar.getClass();
                        if (ij7.e1().getBoolean("voice_field_save_text", true)) {
                            f6 = 1.0f;
                        } else {
                            f6 = 0.0f;
                        }
                        nxcVar3.U0 = f6;
                        nxcVar3.a0 = 0.0f;
                        nxcVar3.E0 = -1.0f;
                        nxcVar3.invalidate();
                        this.L.setLanguage(this.n0);
                        c();
                    }
                    p();
                    bm.r(sxcVar2);
                    bm.g3(sxcVar2, 50L);
                    bm.r(sxcVar);
                    bm.g3(sxcVar, 250L);
                    return;
                }
            } else {
                f = 0.999f;
            }
            byte b3 = this.c;
            c cVar = this.b;
            byte b4 = 2;
            if (b3 == 4) {
                if (cVar.d()) {
                    bm.r(this.X);
                    zq3 zq3Var = this.V;
                    if (zq3Var != null) {
                        this.V = null;
                        zq3Var.c();
                        g();
                    }
                    g();
                    float f11 = this.Q;
                    long j9 = this.P;
                    float f12 = (float) j9;
                    long j10 = f11 * f12;
                    float f13 = this.R;
                    long j11 = f12 * f13;
                    if (j9 > 0 && (f11 > 0.001f || f13 < f)) {
                        boolean[] h2 = h(this.M, f11, f13);
                        ArrayList arrayList4 = new ArrayList();
                        int i6 = 0;
                        while (i6 < this.M.size()) {
                            if (h2[i6]) {
                                j2 = j11;
                            } else {
                                vxc vxcVar4 = (vxc) this.M.get(i6);
                                j2 = j11;
                                vxcVar4.b = Math.max(0L, vxcVar4.b - j10);
                                long j12 = vxcVar4.c;
                                if (j12 >= 0) {
                                    vxcVar4.c = Math.max(0L, j12 - j10);
                                }
                                arrayList4.add(vxcVar4);
                            }
                            i6++;
                            j11 = j2;
                        }
                        long j13 = j11;
                        this.M.clear();
                        this.M.addAll(arrayList4);
                        this.O = Math.max(0L, j13 - j10);
                        StringBuilder o = zs8.o(j10, "VoiceLive: field: resumed after a trim ", "..");
                        o.append(j13);
                        o.append(" ms, ");
                        o.append(this.M.size());
                        o.append(" words kept");
                        zf4.b(o.toString());
                    } else {
                        this.O = j9;
                        zf4.b("VoiceLive: field: resumed at " + this.O + " ms");
                    }
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    if (this.g0 != null) {
                        this.h0 = this.M.size();
                    }
                    if (this.Y != null) {
                        int size2 = this.M.size();
                        this.d0 = size2;
                        this.Z = size2;
                        this.a0 = this.Y.length();
                        this.c0 = "";
                    }
                    this.d = new op3();
                    this.e = new bub((byte) 1);
                    rdf.a = this;
                    this.c = (byte) 2;
                    s();
                    nxc nxcVar4 = this.L;
                    if (nxcVar4 != null) {
                        nxcVar4.setPaused(false);
                        this.L.setListening(true);
                    }
                    c();
                    DictationAsr.f0(this.o0);
                    DictationAsr.j(this.o0);
                    v();
                    p();
                    bm.r(this.m0);
                    bm.g3(this.m0, 250L);
                    return;
                } else if (!this.b.c()) {
                    k("draft gone", true);
                    return;
                } else {
                    return;
                }
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!qdf.a()) {
                if (this.c != 0) {
                    k("unavailable", true);
                }
            } else if (!this.b.d()) {
                if (this.K && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.y().J() || cVar2.a.Q3 != null) && this.b.c()) {
                        sxc sxcVar3 = this.X;
                        this.c = (byte) 4;
                        bm.r(this.l0);
                        op3 op3Var = this.d;
                        if (op3Var != null) {
                            j = op3Var.c() / 32;
                        } else {
                            j = 0;
                        }
                        this.P = this.O + j;
                        if (rdf.a == this) {
                            rdf.a = null;
                        }
                        zq3 zq3Var2 = this.f;
                        if (zq3Var2 != null) {
                            this.V = zq3Var2;
                            this.f = null;
                            op3 op3Var2 = this.d;
                            if (op3Var2 != null) {
                                op3Var2.d();
                            }
                            this.V.p();
                        } else {
                            g();
                        }
                        this.d = null;
                        this.e = null;
                        this.Q = 0.0f;
                        this.R = 1.0f;
                        this.U = false;
                        zf4.b("VoiceLive: field: paused at " + this.P + " ms, " + (this.N.size() + this.M.size()) + " words");
                        nxc nxcVar5 = this.L;
                        if (nxcVar5 != null) {
                            nxcVar5.setListening(false);
                            this.L.setPaused(true);
                        }
                        p();
                        bm.r(sxcVar3);
                        bm.g3(sxcVar3, 50L);
                        return;
                    }
                }
                if (this.c != 0) {
                    k("not recording", true);
                }
            } else {
                byte b5 = 1;
                if (this.c == 0) {
                    if (!p0) {
                        p0 = true;
                        StringBuilder sb = new StringBuilder("VoiceLive: resampler self-test (expect 1000Hz≈0dB, 12000Hz<-50dB): ");
                        StringBuilder sb2 = new StringBuilder();
                        int[] iArr = {1000, 12000};
                        int i7 = 0;
                        while (i7 < b4) {
                            int i8 = iArr[i7];
                            bub bubVar = new bub((byte) 1);
                            ByteBuffer allocate = ByteBuffer.allocate(19200);
                            int i9 = 0;
                            while (i9 < 9600) {
                                byte b6 = b4;
                                short sin = (short) (Math.sin(((i8 * 6.283185307179586d) * i9) / 48000.0d) * 16000.0d);
                                int i10 = i9 << 1;
                                allocate.put(i10, (byte) sin);
                                allocate.put(i10 + 1, (byte) (sin >> 8));
                                i9++;
                                b4 = b6;
                            }
                            byte b7 = b4;
                            int c = bubVar.c(19200, allocate);
                            byte[] bArr = (byte[]) bubVar.g;
                            double d = 0.0d;
                            int i11 = 0;
                            for (int i12 = 200; i12 < c / 2; i12++) {
                                int i13 = i12 << 1;
                                double d2 = (short) ((bArr[i13] & 255) | (bArr[i13 + 1] << 8));
                                d += d2 * d2;
                                i11++;
                            }
                            sb2.append(i8);
                            sb2.append("Hz=");
                            sb2.append(String.format(Locale.US, "%.1f", Double.valueOf(Math.log10(Math.max(1.0E-9d, Math.sqrt(d / Math.max(1, i11)) / 11313.708498984759d)) * 20.0d)));
                            sb2.append("dB ");
                            i7++;
                            b4 = b7;
                        }
                        b = b4;
                        sb.append(sb2.toString().trim());
                        zf4.b(sb.toString());
                    } else {
                        b = 2;
                    }
                    this.d = new op3();
                    this.e = new bub((byte) 1);
                    this.x = 0L;
                    this.w = 0L;
                    this.y = 0;
                    this.E = (char) 0;
                    this.F = (byte) 0;
                    this.G = false;
                    this.n = "";
                    this.K = ij7.e1().getBoolean("design_voice_live_field", true);
                    this.M.clear();
                    this.N.clear();
                    this.O = 0L;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    this.r = SystemClock.elapsedRealtime();
                    b5 = 1;
                    this.c = (byte) 1;
                    rdf.a = this;
                    bm.r(this.m0);
                    bm.g3(this.m0, 250L);
                    zf4.b("VoiceLive: buffering: recorder tap on");
                } else {
                    b = 2;
                }
                if (this.c == b5 && this.b.a.V0()) {
                    this.c = b;
                    this.n0 = null;
                    this.s = SystemClock.elapsedRealtime();
                    StringBuilder sb3 = new StringBuilder("VoiceLive: locked → live: buffered ");
                    sb3.append((this.d.c() * 1000) / 32000);
                    sb3.append(" ms, chunks=");
                    sb3.append(this.y);
                    sb3.append(" rate=");
                    sb3.append((int) this.E);
                    sb3.append(" source=");
                    if (this.F == 2) {
                        str = "AudioRecorderV2";
                    } else {
                        str = "none";
                    }
                    sb3.append(str);
                    sb3.append(" (");
                    sb3.append(this.s - this.r);
                    sb3.append(" ms since start)");
                    zf4.b(sb3.toString());
                    s();
                    if (this.K) {
                        q();
                    } else {
                        c cVar3 = this.b;
                        jwa jwaVar = cVar3.a.b2;
                        if (jwaVar != null) {
                            if (this.h == null) {
                                this.h = new zxc(this.a, cVar3.a.K4, this);
                            }
                            View a = cVar3.a();
                            if (a != null && a.getParent() == jwaVar) {
                                i = jwaVar.indexOfChild(a);
                            } else {
                                i = -1;
                            }
                            if (this.h.getParent() != jwaVar || (i >= 0 && jwaVar.indexOfChild(this.h) != i - 1)) {
                                bm.E2(this.h);
                                if (a != null && a.getParent() == jwaVar) {
                                    i2 = jwaVar.indexOfChild(a);
                                } else {
                                    i2 = -1;
                                }
                                zxc zxcVar = this.h;
                                if (i2 >= 0) {
                                    jwaVar.addView(zxcVar, i2, x2f.e(-1, -1, 80));
                                } else {
                                    jwaVar.addView(zxcVar, x2f.e(-1, -1, 80));
                                    zf4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                                }
                            }
                            zxc zxcVar2 = this.h;
                            ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                            int i14 = vxb.Je;
                            int i15 = ChatActivityEnterView.U7;
                            zxcVar2.setAccent(chatActivityEnterView2.I0(i14) | (-16777216));
                            zxc zxcVar3 = this.h;
                            TextPaint textPaint = zxcVar3.d;
                            TextPaint textPaint2 = zxcVar3.c;
                            int i16 = vxb.X5;
                            rxb rxbVar = zxcVar3.b;
                            if (bm.B(vxb.u0(i16, rxbVar)) < 0.5f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            zxcVar3.j0 = z;
                            int u0 = vxb.u0(vxb.A6, rxbVar) | (-16777216);
                            zxcVar3.k0 = u0;
                            textPaint2.setColor(u0);
                            int i17 = zxcVar3.k0;
                            zxc.b2 = i17;
                            boolean z8 = zxcVar3.j0;
                            int i18 = zxcVar3.l0;
                            if (z8) {
                                f2 = hp2.f(0.12f, i18, -1);
                            } else {
                                f2 = hp2.f(0.32f, i18, i17);
                            }
                            zxc.a2 = f2;
                            zxc.c2 = bm.M(7.0f);
                            int i19 = zxcVar3.k0;
                            if (zxcVar3.j0) {
                                f3 = 0.42f;
                            } else {
                                f3 = 0.36f;
                            }
                            textPaint.setColor(vxb.p1(f3, i19));
                            if (Build.VERSION.SDK_INT >= 31 && doa.o() != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            zxcVar3.m0 = z2;
                            zxcVar3.r = 0;
                            Paint paint = zxcVar3.s;
                            if (zxcVar3.j0) {
                                i3 = 0;
                            } else {
                                i3 = 335544320;
                            }
                            paint.setColor(i3);
                            zxcVar3.n0 = "";
                            zxcVar3.B1 = -1;
                            zxcVar3.o0 = null;
                            zxcVar3.r0.clear();
                            zxcVar3.X0 = true;
                            zxcVar3.G0 = 0.0f;
                            zxcVar3.F0 = 0.0f;
                            zxcVar3.H0 = 0.0f;
                            zxcVar3.I0 = 0.0f;
                            zxcVar3.K0 = -1.0f;
                            zxcVar3.J0 = -1.0f;
                            zxcVar3.M0 = -1.0f;
                            zxcVar3.O0 = false;
                            zxcVar3.setStyleIcon(null);
                            zxcVar3.P0 = false;
                            zxcVar3.S0 = false;
                            zxcVar3.A1 = null;
                            zxcVar3.S1 = false;
                            zxcVar3.C1 = false;
                            zxcVar3.G1 = null;
                            zxcVar3.H1.clear();
                            textPaint2.setShader(null);
                            zxcVar3.V0 = 0L;
                            zxcVar3.W0 = 0.0f;
                            zxcVar3.D0 = true;
                            zxcVar3.a1 = 0.0f;
                            zxcVar3.b1 = 0.0f;
                            zxcVar3.c1 = true;
                            zxcVar3.d1 = 1.0f;
                            zxcVar3.e1 = 0.0f;
                            zxcVar3.o1 = -1;
                            Arrays.fill(zxcVar3.p1, 0.0f);
                            zxcVar3.Q = null;
                            zxcVar3.R = 0.0f;
                            zxcVar3.S = 0.0f;
                            zxcVar3.b0 = false;
                            zxcVar3.T.setEmpty();
                            zxcVar3.N = null;
                            oy oyVar = zxcVar3.O;
                            if (oyVar == null) {
                                oyVar = new oy(zxcVar3, textPaint.getTextSize());
                                zxcVar3.O = oyVar;
                            }
                            oyVar.i(zxcVar3.L, false);
                            zxcVar3.s0 = true;
                            zxcVar3.u0 = SystemClock.uptimeMillis();
                            zxcVar3.w0 = 0L;
                            zxcVar3.i0 = 0L;
                            zxcVar3.setVisibility(0);
                            zxcVar3.invalidate();
                            zf4.b("VoiceLive: overlay shown at index " + jwaVar.indexOfChild(this.h) + "/" + jwaVar.getChildCount());
                        }
                    }
                    zxc zxcVar4 = this.h;
                    if (zxcVar4 != null) {
                        zxcVar4.setDetected(this.J);
                    }
                    nxc nxcVar6 = this.L;
                    if (nxcVar6 != null) {
                        nxcVar6.setDetected(this.J);
                    }
                    nxc nxcVar7 = this.L;
                    if (nxcVar7 != null && this.K && (str2 = this.n0) != null) {
                        nxcVar7.setLanguage(str2);
                    }
                    c();
                    DictationAsr.f0(this.o0);
                    DictationAsr.j(this.o0);
                    v();
                    bm.g3(this.l0, 1500L);
                }
            }
        }
    }

    public final int[] u(long j, long j2, String str) {
        int max;
        ArrayList b = b();
        boolean[] h = h(b, this.Q, this.R);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j3 = 0;
        for (int i = 0; i < b.size(); i++) {
            vxc vxcVar = (vxc) b.get(i);
            long j4 = vxcVar.c;
            if (j4 < 0) {
                j4 = Math.max(j3, vxcVar.b - 900);
            }
            j3 = vxcVar.b;
            if (!h[i]) {
                arrayList.add(y(vxcVar.a));
                arrayList2.add(Long.valueOf(j4));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        while (i2 < str.length()) {
            while (i2 < str.length() && Character.isWhitespace(str.charAt(i2))) {
                i2++;
            }
            int i3 = i2;
            while (i3 < str.length() && !Character.isWhitespace(str.charAt(i3))) {
                i3++;
            }
            if (i3 > i2) {
                arrayList3.add(y(str.substring(i2, i3)));
                arrayList4.add(Integer.valueOf(i2));
            }
            i2 = i3;
        }
        int size = arrayList3.size();
        int size2 = arrayList.size();
        if (size != 0 && size2 != 0 && size * size2 <= 4000000) {
            int[] iArr = new int[size];
            Arrays.fill(iArr, -1);
            char c = 2;
            short[][] sArr = (short[][]) Array.newInstance(Short.TYPE, size + 1, size2 + 1);
            for (int i4 = size - 1; i4 >= 0; i4--) {
                int i5 = size2 - 1;
                while (i5 >= 0) {
                    short[] sArr2 = sArr[i4];
                    char c2 = c;
                    if (((String) arrayList3.get(i4)).equals(arrayList.get(i5))) {
                        max = sArr[i4 + 1][i5 + 1] + 1;
                    } else {
                        max = Math.max((int) sArr[i4 + 1][i5], (int) sArr[i4][i5 + 1]);
                    }
                    sArr2[i5] = (short) max;
                    i5--;
                    c = c2;
                }
            }
            int i6 = 0;
            int i7 = 0;
            while (i6 < size && i7 < size2) {
                if (((String) arrayList3.get(i6)).equals(arrayList.get(i7))) {
                    iArr[i6] = i7;
                    i6++;
                    i7++;
                } else {
                    int i8 = i6 + 1;
                    int i9 = i7 + 1;
                    if (sArr[i8][i7] >= sArr[i6][i9]) {
                        i6 = i8;
                    } else {
                        i7 = i9;
                    }
                }
            }
            ArrayList arrayList5 = new ArrayList();
            long j5 = -1;
            for (int i10 = 0; i10 < size; i10++) {
                int i11 = iArr[i10];
                if (i11 >= 0) {
                    long longValue = ((Long) arrayList2.get(i11)).longValue() - j;
                    if (j2 > j) {
                        longValue = Math.min(longValue, j2 - j);
                    }
                    long max2 = Math.max(0L, longValue);
                    if (max2 >= j5) {
                        arrayList5.add((Integer) arrayList4.get(i10));
                        arrayList5.add(Integer.valueOf((int) max2));
                        j5 = max2;
                    }
                }
            }
            if (!arrayList5.isEmpty()) {
                int size3 = arrayList5.size() / 2;
                int i12 = (size3 + 2047) / 2048;
                int[] iArr2 = new int[(((size3 + i12) - 1) / i12) << 1];
                int i13 = 0;
                for (int i14 = 0; i14 < size3; i14 += i12) {
                    int i15 = i13 + 1;
                    int i16 = i14 << 1;
                    iArr2[i13] = ((Integer) arrayList5.get(i16)).intValue();
                    i13 += 2;
                    iArr2[i15] = ((Integer) arrayList5.get(i16 + 1)).intValue();
                }
                return iArr2;
            }
            return null;
        }
        return null;
    }

    public final void v() {
        long[] jArr = new long[2];
        String str = null;
        if (DictationAsr.U(jArr)) {
            str = fi6.a0(null, null, 2131744886, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d))));
        }
        zxc zxcVar = this.h;
        if (zxcVar != null) {
            zxcVar.setPlaceholder(str);
        }
        nxc nxcVar = this.L;
        if (nxcVar != null && this.K) {
            nxcVar.setPlaceholder(str);
        }
    }

    public final void w(defpackage.zq3 r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wxc.w(zq3, java.lang.String):void");
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
