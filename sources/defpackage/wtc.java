package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
public final class wtc implements cq3 {
    public static boolean p0;
    public static final HashMap q0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public String H;
    public String[] J;
    public boolean K;
    public otc L;
    public long O;
    public long P;
    public boolean U;
    public dq3 V;
    public l7 Y;
    public int Z;
    public final Context a;
    public int a0;
    public final c b;
    public float b0;
    public so3 d;
    public int d0;
    public cqb e;
    public dq3 f;
    public String g0;
    public ztc h;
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
    public final stc I = new stc(this, (byte) 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public float Q = 0.0f;
    public float R = 1.0f;
    public float S = 0.0f;
    public float T = 1.0f;
    public final float[] W = new float[3];
    public final stc X = new stc(this, (byte) 1);
    public String c0 = "";
    public final int[] e0 = new int[2];
    public final int[] f0 = new int[2];
    public final ptc l0 = new ptc(this, (byte) 0);
    public final stc m0 = new stc(this, (byte) 2);
    public final ptc o0 = new ptc(this, (byte) 1);

    public wtc(Context context, c cVar) {
        this.a = context;
        this.b = cVar;
    }

    public static ArrayList w(String[] strArr, boolean z, qic qicVar) {
        String[] strArr2;
        qic qicVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            lo3 R = DictationAsr.R(str);
            if (R != null) {
                strArr2 = R.d(str);
            } else {
                strArr2 = new String[0];
            }
            String[] strArr3 = strArr2;
            if (strArr3.length < 2) {
                arrayList.add(null);
                qicVar2 = qicVar;
            } else {
                String q02 = DictationAsr.q0(R, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < strArr3.length; i4++) {
                    arrayList2.add(cp3.R(strArr3[i4]));
                    if (!z && DictationAsr.C(str) && strArr3[i4].equals(q02)) {
                        i3 = i4;
                    }
                }
                qicVar2 = qicVar;
                arrayList.add(new ttc(cp3.S(q02), arrayList2, i3, new pq2(str, strArr3, qicVar2, i2, (byte) 8)));
            }
            qicVar = qicVar2;
            i = i2;
        }
        return arrayList;
    }

    @Override
    public final void a(String str, String str2) {
        if (this.c == 2) {
            if (!str.isEmpty()) {
                this.n = str;
            }
            StringBuilder p = op8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            ve4.b(p.toString());
            this.f = null;
            if (n9f.a == this) {
                n9f.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            ztc ztcVar = this.h;
            if (isEmpty) {
                if (ztcVar != null) {
                    ztcVar.m();
                }
            } else if (ztcVar != null) {
                ztcVar.setText(this.n);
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
        String l0 = DictationAsr.l0();
        if (l0 != null) {
            String L = cp3.L(l0);
            ztc ztcVar = this.h;
            if (ztcVar != null) {
                ztcVar.setLanguage(L);
            }
            otc otcVar = this.L;
            if (otcVar != null && this.K) {
                this.n0 = L;
                otcVar.setLanguage(L);
            }
        }
    }

    @Override
    public final void e(float f) {
        if (this.c == 2) {
            if (this.K) {
                otc otcVar = this.L;
                if (otcVar != null) {
                    otcVar.setLevel(f);
                    return;
                }
                return;
            }
            ztc ztcVar = this.h;
            if (ztcVar != null) {
                ztcVar.setLevel(f);
            }
        }
    }

    @Override
    public final void f(String str) {
        h(-1, str);
    }

    public final void g() {
        ArrayList arrayList = this.M;
        ArrayList arrayList2 = this.N;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    @Override
    public final void h(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            ztc ztcVar = this.h;
            if (ztcVar != null) {
                ztcVar.t(i, str);
            }
        }
    }

    @Override
    public final void i(String str) {
        String L;
        if (str == null) {
            L = null;
        } else {
            L = cp3.L(str);
        }
        ztc ztcVar = this.h;
        if (ztcVar != null && this.c == 2) {
            ztcVar.setLanguage(L);
        }
        otc otcVar = this.L;
        if (otcVar != null && this.K && this.c == 2) {
            this.n0 = L;
            otcVar.setLanguage(L);
        }
    }

    public final boolean[] j(ArrayList arrayList, float f, float f2) {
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
                    long j5 = ((vtc) arrayList.get(i)).b;
                    if (((vtc) arrayList.get(i)).c >= 0) {
                        max = ((vtc) arrayList.get(i)).c;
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

    public final void k(String str, boolean z) {
        boolean z2;
        ztc ztcVar;
        otc otcVar;
        otc otcVar2;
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
                StringBuilder p = op8.p("VoiceLive: dispose (", str, ") state=");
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
                z00.q(this.y, p);
            }
            this.c = (byte) 0;
            this.H = null;
            ol.r(this.X);
            dq3 dq3Var = this.V;
            if (dq3Var != null) {
                dq3Var.c();
                this.V = null;
            }
            l(true);
            if (z2) {
                if (this.V == null) {
                    g();
                }
                utc utcVar = new utc();
                ArrayList arrayList = utcVar.a;
                ArrayList arrayList2 = this.M;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    vtc vtcVar = (vtc) obj;
                    vtc vtcVar2 = new vtc(vtcVar.a, vtcVar.b);
                    vtcVar2.c = vtcVar.c;
                    arrayList.add(vtcVar2);
                }
                ArrayList arrayList3 = this.N;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    vtc vtcVar3 = (vtc) obj2;
                    vtc vtcVar4 = new vtc(vtcVar3.a, vtcVar3.b);
                    vtcVar4.c = vtcVar3.c;
                    arrayList.add(vtcVar4);
                }
                utcVar.b = this.P;
                utcVar.c = this.Q;
                utcVar.d = this.R;
                utcVar.e = this.g0;
                utcVar.g = this.h0;
                utcVar.f = this.i0;
                utcVar.h = this.j0;
                utcVar.i = this.n0;
                q0.put(r(), utcVar);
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
                ve4.b(sb.toString());
            }
            this.g0 = null;
            this.i0 = null;
            this.k0 = false;
            if (!z || (otcVar2 = this.L) == null || !otcVar2.R) {
                this.b.g(Float.NaN, 0.0f);
            }
            if (z && (otcVar = this.L) != null && otcVar.R) {
                otcVar.R = false;
                otcVar.f0 = -1;
                otcVar.invalidate();
            }
            ol.r(this.I);
            DictationAsr.a0(this.o0);
            ol.r(this.m0);
            ol.r(this.l0);
            if (n9f.a == this) {
                n9f.a = null;
            }
            dq3 dq3Var2 = this.f;
            if (dq3Var2 != null) {
                dq3Var2.c();
                this.f = null;
            }
            so3 so3Var = this.d;
            if (so3Var != null) {
                so3Var.d();
                this.d = null;
            }
            this.e = null;
            if (z && (ztcVar = this.h) != null) {
                ztcVar.m();
            }
        }
    }

    public final void l(boolean z) {
        String obj;
        l7 l7Var = this.Y;
        if (l7Var == null) {
            return;
        }
        this.Y = null;
        if (l7Var.getText() == null) {
            obj = this.n;
        } else {
            obj = l7Var.getText().toString();
        }
        this.n = obj;
        this.g0 = obj.trim();
        this.h0 = b().size();
        if (z && this.L != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.n);
            this.L.D(arrayList, null, false);
        }
        if (l7Var.hasFocus()) {
            ol.u1(l7Var);
        }
        ol.C2(l7Var);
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
                if (obj instanceof zn3) {
                    str = ((zn3) obj).a();
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(" in place on ");
                sb.append(str2.length());
                sb.append(" chars");
                ve4.b(sb.toString());
                cVar.f(obj, str2, new f14(this, SystemClock.uptimeMillis(), (byte) 3));
            }
        }
    }

    public final void n(ByteBuffer byteBuffer, int i, int i2, int i3) {
        so3 so3Var = this.d;
        cqb cqbVar = this.e;
        if (so3Var != null && cqbVar != null) {
            this.E = i2;
            this.F = i3;
            this.y++;
            this.w += i;
            int c = cqbVar.c(byteBuffer, i, i2);
            if (cqbVar.b <= 0) {
                if (!this.G) {
                    this.G = true;
                    ve4.l("VoiceLive: recorder rate " + i2 + " Hz isn't a multiple of 16 kHz: no transcript");
                }
            } else if (c > 0) {
                this.x += c;
                byte[] bArr = (byte[]) cqbVar.g;
                if (c > 0) {
                    synchronized (so3Var.a) {
                        if (so3Var.d) {
                            return;
                        }
                        so3Var.a(c, bArr);
                        int i4 = c / 2;
                        for (int i5 = 0; i5 < i4; i5++) {
                            int i6 = i5 << 1;
                            double d = (short) ((bArr[i6] & 255) | (bArr[i6 + 1] << 8));
                            so3Var.h = (d * d) + so3Var.h;
                        }
                        int i7 = so3Var.i + i4;
                        so3Var.i = i7;
                        if (i7 >= 1600) {
                            double sqrt = Math.sqrt(so3Var.h / Math.max(1, i7));
                            so3Var.h = 0.0d;
                            so3Var.i = 0;
                            yp3 yp3Var = so3Var.g;
                            if (yp3Var != null) {
                                yp3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void o(dq3 dq3Var, String str, int i) {
        if (dq3Var == this.f || dq3Var == this.V) {
            if (!this.K) {
                h(i, str);
                return;
            }
            byte b = this.c;
            if (b != 2 && b != 4) {
                return;
            }
            v(dq3Var, str);
            p();
        }
    }

    public final void p() {
        int i;
        ArrayList b = b();
        l7 l7Var = this.Y;
        int i2 = 0;
        if (l7Var != null) {
            Editable text = l7Var.getText();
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
                    sb.append(((vtc) b.get(i4)).a);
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
                arrayList.add(((vtc) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((vtc) b.get(i5)).a);
            }
            this.n = sb2.toString();
            otc otcVar = this.L;
            if (otcVar != null) {
                otcVar.D(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] j = j(b, this.Q, this.R);
        if (this.U) {
            zArr = j(b, this.S, this.T);
        }
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(b.size());
        boolean[] zArr2 = new boolean[b.size()];
        int i6 = 0;
        while (i2 < b.size()) {
            if (zArr == null || !zArr[i2] || !j[i2]) {
                arrayList2.add(((vtc) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr2[i6] = j[i2];
                if (!j[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((vtc) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        otc otcVar2 = this.L;
        if (otcVar2 != null) {
            otcVar2.D(arrayList2, Arrays.copyOf(zArr2, i6), this.U);
        }
    }

    public final void q() {
        int i;
        c cVar = this.b;
        psa psaVar = cVar.a.b2;
        if (psaVar == null) {
            return;
        }
        if (this.L == null) {
            this.L = new otc(this.a, cVar.a.K4, new d5d(this, psaVar));
        }
        View a = cVar.a();
        if (this.L.getParent() != psaVar) {
            ol.C2(this.L);
            if (a != null && a.getParent() == psaVar) {
                i = psaVar.indexOfChild(a);
            } else {
                i = -1;
            }
            otc otcVar = this.L;
            if (i >= 0) {
                psaVar.addView(otcVar, i, tye.c(-1.0f, -1));
            } else {
                psaVar.addView(otcVar, tye.c(-1.0f, -1));
            }
        }
        this.L.K();
        this.L.setPaused(false);
        this.L.setListening(true);
        p();
        this.L.F();
        ve4.b("VoiceLive: field shown");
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
        if (DictationAsr.H()) {
            strArr = cp3.K0;
        } else {
            strArr = null;
        }
        this.J = strArr;
        ztc ztcVar = this.h;
        if (ztcVar != null) {
            ztcVar.setDetected(strArr);
        }
        otc otcVar = this.L;
        if (otcVar != null) {
            otcVar.setDetected(this.J);
        }
        qib qibVar = new qib(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        dq3 dq3Var = new dq3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, qibVar);
        qibVar.b = dq3Var;
        this.f = dq3Var;
        dq3Var.B = this.d;
        dq3Var.n();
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
        long j3;
        byte b2 = this.c;
        if (b2 != 3) {
            boolean z3 = false;
            boolean z4 = true;
            if (b2 == 0 && zg7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                utc utcVar = (utc) q0.get(r());
                if (utcVar != null) {
                    stc stcVar = this.m0;
                    stc stcVar2 = this.X;
                    float[] fArr = this.W;
                    this.K = true;
                    ArrayList arrayList = this.M;
                    arrayList.clear();
                    ArrayList arrayList2 = utcVar.a;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        boolean z5 = z4;
                        vtc vtcVar = (vtc) obj;
                        vtc vtcVar2 = new vtc(vtcVar.a, vtcVar.b);
                        vtcVar2.c = vtcVar.c;
                        arrayList.add(vtcVar2);
                        z4 = z5;
                    }
                    boolean z6 = z4;
                    long j4 = 0;
                    this.N.clear();
                    this.P = utcVar.b;
                    this.g0 = utcVar.e;
                    this.h0 = Math.min(utcVar.g, arrayList.size());
                    this.i0 = utcVar.f;
                    this.j0 = utcVar.h;
                    this.n0 = utcVar.i;
                    this.c = (byte) 4;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    if (utcVar.c <= 0.001f && utcVar.d >= 0.999f) {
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
                        float f6 = utcVar.c;
                        this.Q = f6;
                        float f7 = utcVar.d;
                        this.R = f7;
                        boolean[] j5 = j(arrayList, f6, f7);
                        float f8 = this.Q;
                        float f9 = (float) this.P;
                        long j6 = f8 * f9;
                        long j7 = this.R * f9;
                        ArrayList arrayList3 = new ArrayList();
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            if (j5[i5]) {
                                j3 = j7;
                            } else {
                                vtc vtcVar3 = (vtc) arrayList.get(i5);
                                j3 = j7;
                                long j8 = j4;
                                vtcVar3.b = Math.max(j8, vtcVar3.b - j6);
                                long j9 = vtcVar3.c;
                                if (j9 >= j8) {
                                    vtcVar3.c = Math.max(j8, j9 - j6);
                                }
                                arrayList3.add(vtcVar3);
                            }
                            i5++;
                            j7 = j3;
                            j4 = 0;
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList3);
                        this.P = Math.max(0L, j7 - j6);
                        this.Q = 0.0f;
                        this.R = 1.0f;
                    } else if (objArr2 != null) {
                        this.Q = fArr[0];
                        this.R = fArr[z6 ? 1 : 0];
                    }
                    ve4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.P + " ms)");
                    q();
                    otc otcVar = this.L;
                    if (otcVar != null) {
                        otcVar.setListening(false);
                        this.L.setPaused(z6);
                        otc otcVar2 = this.L;
                        if (this.i0 != null) {
                            z3 = true;
                        }
                        otcVar2.setRevertShown(z3);
                        otc otcVar3 = this.L;
                        otcVar3.F();
                        otcVar3.W = 1.0f;
                        boolean z7 = otcVar3.T;
                        if (z7) {
                            f4 = 1.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        otcVar3.a0 = f4;
                        if (z7) {
                            f5 = 1.0f;
                        } else {
                            f5 = 0.0f;
                        }
                        otcVar3.U0 = f5;
                        otcVar3.b0 = 0.0f;
                        otcVar3.F0 = -1.0f;
                        otcVar3.invalidate();
                        this.L.setLanguage(this.n0);
                        c();
                    }
                    p();
                    ol.r(stcVar2);
                    ol.e3(stcVar2, 50L);
                    ol.r(stcVar);
                    ol.e3(stcVar, 250L);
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
                    ol.r(this.X);
                    dq3 dq3Var = this.V;
                    if (dq3Var != null) {
                        this.V = null;
                        dq3Var.c();
                        g();
                    }
                    g();
                    float f10 = this.Q;
                    long j10 = this.P;
                    float f11 = (float) j10;
                    long j11 = f10 * f11;
                    float f12 = this.R;
                    long j12 = f11 * f12;
                    if (j10 > 0 && (f10 > 0.001f || f12 < f)) {
                        boolean[] j13 = j(this.M, f10, f12);
                        ArrayList arrayList4 = new ArrayList();
                        int i6 = 0;
                        while (i6 < this.M.size()) {
                            if (j13[i6]) {
                                j2 = j12;
                            } else {
                                vtc vtcVar4 = (vtc) this.M.get(i6);
                                j2 = j12;
                                vtcVar4.b = Math.max(0L, vtcVar4.b - j11);
                                long j14 = vtcVar4.c;
                                if (j14 >= 0) {
                                    vtcVar4.c = Math.max(0L, j14 - j11);
                                }
                                arrayList4.add(vtcVar4);
                            }
                            i6++;
                            j12 = j2;
                        }
                        long j15 = j12;
                        this.M.clear();
                        this.M.addAll(arrayList4);
                        this.O = Math.max(0L, j15 - j11);
                        StringBuilder o = op8.o(j11, "VoiceLive: field: resumed after a trim ", "..");
                        o.append(j15);
                        o.append(" ms, ");
                        o.append(this.M.size());
                        o.append(" words kept");
                        ve4.b(o.toString());
                    } else {
                        this.O = j10;
                        ve4.b("VoiceLive: field: resumed at " + this.O + " ms");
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
                    this.d = new so3();
                    this.e = new cqb((byte) 1);
                    n9f.a = this;
                    this.c = (byte) 2;
                    s();
                    otc otcVar4 = this.L;
                    if (otcVar4 != null) {
                        otcVar4.setPaused(false);
                        this.L.setListening(true);
                    }
                    c();
                    DictationAsr.a0(this.o0);
                    DictationAsr.i(this.o0);
                    u();
                    p();
                    ol.r(this.m0);
                    ol.e3(this.m0, 250L);
                    return;
                } else if (!this.b.c()) {
                    k("draft gone", true);
                    return;
                } else {
                    return;
                }
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!m9f.a()) {
                if (this.c != 0) {
                    k("unavailable", true);
                }
            } else if (!this.b.d()) {
                if (this.K && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.y().I() || cVar2.a.Q3 != null) && this.b.c()) {
                        stc stcVar3 = this.X;
                        this.c = (byte) 4;
                        ol.r(this.l0);
                        so3 so3Var = this.d;
                        if (so3Var != null) {
                            j = so3Var.c() / 32;
                        } else {
                            j = 0;
                        }
                        this.P = this.O + j;
                        if (n9f.a == this) {
                            n9f.a = null;
                        }
                        dq3 dq3Var2 = this.f;
                        if (dq3Var2 != null) {
                            this.V = dq3Var2;
                            this.f = null;
                            so3 so3Var2 = this.d;
                            if (so3Var2 != null) {
                                so3Var2.d();
                            }
                            this.V.o();
                        } else {
                            g();
                        }
                        this.d = null;
                        this.e = null;
                        this.Q = 0.0f;
                        this.R = 1.0f;
                        this.U = false;
                        ve4.b("VoiceLive: field: paused at " + this.P + " ms, " + (this.N.size() + this.M.size()) + " words");
                        otc otcVar5 = this.L;
                        if (otcVar5 != null) {
                            otcVar5.setListening(false);
                            this.L.setPaused(true);
                        }
                        p();
                        ol.r(stcVar3);
                        ol.e3(stcVar3, 50L);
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
                            cqb cqbVar = new cqb((byte) 1);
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
                            int c = cqbVar.c(allocate, 19200, 48000);
                            byte[] bArr = (byte[]) cqbVar.g;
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
                        ve4.b(sb.toString());
                    } else {
                        b = 2;
                    }
                    this.d = new so3();
                    this.e = new cqb((byte) 1);
                    this.x = 0L;
                    this.w = 0L;
                    this.y = 0;
                    this.E = (char) 0;
                    this.F = (byte) 0;
                    this.G = false;
                    this.n = "";
                    this.K = zg7.e1().getBoolean("design_voice_live_field", true);
                    this.M.clear();
                    this.N.clear();
                    this.O = 0L;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    this.r = SystemClock.elapsedRealtime();
                    b5 = 1;
                    this.c = (byte) 1;
                    n9f.a = this;
                    ol.r(this.m0);
                    ol.e3(this.m0, 250L);
                    ve4.b("VoiceLive: buffering: recorder tap on");
                } else {
                    b = 2;
                }
                if (this.c == b5 && this.b.a.W0()) {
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
                    byte b8 = this.F;
                    if (b8 == 1) {
                        str = "MediaController";
                    } else if (b8 == 2) {
                        str = "AudioRecorderV2";
                    } else {
                        str = "none";
                    }
                    sb3.append(str);
                    sb3.append(" (");
                    sb3.append(this.s - this.r);
                    sb3.append(" ms since start)");
                    ve4.b(sb3.toString());
                    s();
                    if (this.K) {
                        q();
                    } else {
                        c cVar3 = this.b;
                        psa psaVar = cVar3.a.b2;
                        if (psaVar != null) {
                            if (this.h == null) {
                                this.h = new ztc(this.a, cVar3.a.K4, this);
                            }
                            View a = cVar3.a();
                            if (a != null && a.getParent() == psaVar) {
                                i = psaVar.indexOfChild(a);
                            } else {
                                i = -1;
                            }
                            if (this.h.getParent() != psaVar || (i >= 0 && psaVar.indexOfChild(this.h) != i - 1)) {
                                ol.C2(this.h);
                                if (a != null && a.getParent() == psaVar) {
                                    i2 = psaVar.indexOfChild(a);
                                } else {
                                    i2 = -1;
                                }
                                ztc ztcVar = this.h;
                                if (i2 >= 0) {
                                    psaVar.addView(ztcVar, i2, tye.e(-1, -1, 80));
                                } else {
                                    psaVar.addView(ztcVar, tye.e(-1, -1, 80));
                                    ve4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                                }
                            }
                            ztc ztcVar2 = this.h;
                            ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                            int i14 = xtb.Pe;
                            int i15 = ChatActivityEnterView.Y7;
                            ztcVar2.setAccent(chatActivityEnterView2.J0(i14) | (-16777216));
                            ztc ztcVar3 = this.h;
                            TextPaint textPaint = ztcVar3.d;
                            TextPaint textPaint2 = ztcVar3.c;
                            int i16 = xtb.d6;
                            stb stbVar = ztcVar3.b;
                            if (ol.B(xtb.v0(i16, stbVar)) < 0.5f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ztcVar3.j0 = z;
                            int v0 = xtb.v0(xtb.G6, stbVar) | (-16777216);
                            ztcVar3.k0 = v0;
                            textPaint2.setColor(v0);
                            int i17 = ztcVar3.k0;
                            ztc.b2 = i17;
                            boolean z8 = ztcVar3.j0;
                            int i18 = ztcVar3.l0;
                            if (z8) {
                                f2 = lo2.f(0.12f, i18, -1);
                            } else {
                                f2 = lo2.f(0.32f, i18, i17);
                            }
                            ztc.a2 = f2;
                            ztc.c2 = ol.M(7.0f);
                            int i19 = ztcVar3.k0;
                            if (ztcVar3.j0) {
                                f3 = 0.42f;
                            } else {
                                f3 = 0.36f;
                            }
                            textPaint.setColor(xtb.p1(f3, i19));
                            if (Build.VERSION.SDK_INT >= 31 && mka.o() != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            ztcVar3.m0 = z2;
                            ztcVar3.r = 0;
                            Paint paint = ztcVar3.s;
                            if (ztcVar3.j0) {
                                i3 = 0;
                            } else {
                                i3 = 335544320;
                            }
                            paint.setColor(i3);
                            ztcVar3.n0 = "";
                            ztcVar3.B1 = -1;
                            ztcVar3.o0 = null;
                            ztcVar3.r0.clear();
                            ztcVar3.X0 = true;
                            ztcVar3.G0 = 0.0f;
                            ztcVar3.F0 = 0.0f;
                            ztcVar3.H0 = 0.0f;
                            ztcVar3.I0 = 0.0f;
                            ztcVar3.K0 = -1.0f;
                            ztcVar3.J0 = -1.0f;
                            ztcVar3.M0 = -1.0f;
                            ztcVar3.O0 = false;
                            ztcVar3.setStyleIcon(null);
                            ztcVar3.P0 = false;
                            ztcVar3.S0 = false;
                            ztcVar3.A1 = null;
                            ztcVar3.S1 = false;
                            ztcVar3.C1 = false;
                            ztcVar3.G1 = null;
                            ztcVar3.H1.clear();
                            textPaint2.setShader(null);
                            ztcVar3.V0 = 0L;
                            ztcVar3.W0 = 0.0f;
                            ztcVar3.D0 = true;
                            ztcVar3.a1 = 0.0f;
                            ztcVar3.b1 = 0.0f;
                            ztcVar3.c1 = true;
                            ztcVar3.d1 = 1.0f;
                            ztcVar3.e1 = 0.0f;
                            ztcVar3.o1 = -1;
                            Arrays.fill(ztcVar3.p1, 0.0f);
                            ztcVar3.Q = null;
                            ztcVar3.R = 0.0f;
                            ztcVar3.S = 0.0f;
                            ztcVar3.b0 = false;
                            ztcVar3.T.setEmpty();
                            ztcVar3.N = null;
                            dy dyVar = ztcVar3.O;
                            if (dyVar == null) {
                                dyVar = new dy(ztcVar3, textPaint.getTextSize());
                                ztcVar3.O = dyVar;
                            }
                            dyVar.i(ztcVar3.L, false);
                            ztcVar3.s0 = true;
                            ztcVar3.u0 = SystemClock.uptimeMillis();
                            ztcVar3.w0 = 0L;
                            ztcVar3.i0 = 0L;
                            ztcVar3.setVisibility(0);
                            ztcVar3.invalidate();
                            ve4.b("VoiceLive: overlay shown at index " + psaVar.indexOfChild(this.h) + "/" + psaVar.getChildCount());
                        }
                    }
                    ztc ztcVar4 = this.h;
                    if (ztcVar4 != null) {
                        ztcVar4.setDetected(this.J);
                    }
                    otc otcVar6 = this.L;
                    if (otcVar6 != null) {
                        otcVar6.setDetected(this.J);
                    }
                    otc otcVar7 = this.L;
                    if (otcVar7 != null && this.K && (str2 = this.n0) != null) {
                        otcVar7.setLanguage(str2);
                    }
                    c();
                    DictationAsr.a0(this.o0);
                    DictationAsr.i(this.o0);
                    u();
                    ol.e3(this.l0, 1500L);
                }
            }
        }
    }

    public final void u() {
        long[] jArr = new long[2];
        String str = null;
        if (DictationAsr.P(jArr)) {
            str = pf6.a0(null, null, 2131744967, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d))));
        }
        ztc ztcVar = this.h;
        if (ztcVar != null) {
            ztcVar.setPlaceholder(str);
        }
        otc otcVar = this.L;
        if (otcVar != null && this.K) {
            otcVar.setPlaceholder(str);
        }
    }

    public final void v(defpackage.dq3 r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wtc.v(dq3, java.lang.String):void");
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
