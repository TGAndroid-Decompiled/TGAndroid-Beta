package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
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
public final class wrc implements oo3 {
    public static boolean p0;
    public static final HashMap q0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public String H;
    public String[] J;
    public boolean K;
    public orc L;
    public long O;
    public long P;
    public boolean U;
    public po3 V;
    public l7 Y;
    public int Z;
    public final Context a;
    public int a0;
    public final c b;
    public float b0;
    public fn3 d;
    public int d0;
    public bob e;
    public po3 f;
    public String g0;
    public zrc h;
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
    public final src I = new src(this, (byte) 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public float Q = 0.0f;
    public float R = 1.0f;
    public float S = 0.0f;
    public float T = 1.0f;
    public final float[] W = new float[3];
    public final src X = new src(this, (byte) 1);
    public String c0 = "";
    public final int[] e0 = new int[2];
    public final int[] f0 = new int[2];
    public final prc l0 = new prc(this, (byte) 0);
    public final src m0 = new src(this, (byte) 2);
    public final prc o0 = new prc(this, (byte) 2);

    public wrc(Context context, c cVar) {
        this.a = context;
        this.b = cVar;
    }

    public static ArrayList x(String[] strArr, boolean z, ngc ngcVar) {
        String[] strArr2;
        ngc ngcVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            an3 N = DictationAsr.N(str);
            if (N != null) {
                strArr2 = N.d(str);
            } else {
                strArr2 = new String[0];
            }
            String[] strArr3 = strArr2;
            if (strArr3.length < 2) {
                arrayList.add(null);
                ngcVar2 = ngcVar;
            } else {
                String j0 = DictationAsr.j0(N, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < strArr3.length; i4++) {
                    arrayList2.add(on3.R(strArr3[i4]));
                    if (!z && DictationAsr.A(str) && strArr3[i4].equals(j0)) {
                        i3 = i4;
                    }
                }
                ngcVar2 = ngcVar;
                arrayList.add(new trc(on3.S(j0), arrayList2, i3, new jp2(str, strArr3, ngcVar2, i2, (byte) 8)));
            }
            ngcVar = ngcVar2;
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
            StringBuilder p = tn8.p("recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            Log.d("VoiceLive", p.toString());
            this.f = null;
            if (j7f.a == this) {
                j7f.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            zrc zrcVar = this.h;
            if (isEmpty) {
                if (zrcVar != null) {
                    zrcVar.m();
                }
            } else if (zrcVar != null) {
                zrcVar.setText(this.n);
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
        String f0 = DictationAsr.f0();
        if (f0 != null) {
            String L = on3.L(f0);
            zrc zrcVar = this.h;
            if (zrcVar != null) {
                zrcVar.setLanguage(L);
            }
            orc orcVar = this.L;
            if (orcVar != null && this.K) {
                this.n0 = L;
                orcVar.setLanguage(L);
            }
        }
    }

    @Override
    public final void e(float f) {
        if (this.c == 2) {
            if (this.K) {
                orc orcVar = this.L;
                if (orcVar != null) {
                    orcVar.setLevel(f);
                    return;
                }
                return;
            }
            zrc zrcVar = this.h;
            if (zrcVar != null) {
                zrcVar.setLevel(f);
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
            zrc zrcVar = this.h;
            if (zrcVar != null) {
                zrcVar.t(i, str);
            }
        }
    }

    @Override
    public final void i(String str) {
        String L;
        if (str == null) {
            L = null;
        } else {
            L = on3.L(str);
        }
        zrc zrcVar = this.h;
        if (zrcVar != null && this.c == 2) {
            zrcVar.setLanguage(L);
        }
        orc orcVar = this.L;
        if (orcVar != null && this.K && this.c == 2) {
            this.n0 = L;
            orcVar.setLanguage(L);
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
                    long j5 = ((vrc) arrayList.get(i)).b;
                    if (((vrc) arrayList.get(i)).c >= 0) {
                        max = ((vrc) arrayList.get(i)).c;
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
        zrc zrcVar;
        orc orcVar;
        orc orcVar2;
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
                q0.remove(s());
            }
            if (this.c != 0) {
                StringBuilder p = tn8.p("dispose (", str, ") state=");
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
                p.append(this.y);
                Log.d("VoiceLive", p.toString());
            }
            this.c = (byte) 0;
            this.H = null;
            hl.r(this.X);
            po3 po3Var = this.V;
            if (po3Var != null) {
                po3Var.c();
                this.V = null;
            }
            l(true);
            if (z2) {
                if (this.V == null) {
                    g();
                }
                urc urcVar = new urc();
                ArrayList arrayList = urcVar.a;
                ArrayList arrayList2 = this.M;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    vrc vrcVar = (vrc) obj;
                    vrc vrcVar2 = new vrc(vrcVar.a, vrcVar.b);
                    vrcVar2.c = vrcVar.c;
                    arrayList.add(vrcVar2);
                }
                ArrayList arrayList3 = this.N;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    vrc vrcVar3 = (vrc) obj2;
                    vrc vrcVar4 = new vrc(vrcVar3.a, vrcVar3.b);
                    vrcVar4.c = vrcVar3.c;
                    arrayList.add(vrcVar4);
                }
                urcVar.b = this.P;
                urcVar.c = this.Q;
                urcVar.d = this.R;
                urcVar.e = this.g0;
                urcVar.g = this.h0;
                urcVar.f = this.i0;
                urcVar.h = this.j0;
                urcVar.i = this.n0;
                q0.put(s(), urcVar);
                StringBuilder sb = new StringBuilder("field: kept for the chat (");
                sb.append(arrayList.size());
                sb.append(" words");
                if (this.g0 != null) {
                    str2 = ", styled / edited";
                } else {
                    str2 = "";
                }
                sb.append(str2);
                sb.append(")");
                Log.d("VoiceLive", sb.toString());
            }
            this.g0 = null;
            this.i0 = null;
            this.k0 = false;
            if (!z || (orcVar2 = this.L) == null || !orcVar2.R) {
                this.b.g(Float.NaN, 0.0f);
            }
            if (z && (orcVar = this.L) != null && orcVar.R) {
                orcVar.R = false;
                orcVar.f0 = -1;
                orcVar.invalidate();
            }
            hl.r(this.I);
            DictationAsr.W(this.o0);
            hl.r(this.m0);
            hl.r(this.l0);
            if (j7f.a == this) {
                j7f.a = null;
            }
            po3 po3Var2 = this.f;
            if (po3Var2 != null) {
                po3Var2.c();
                this.f = null;
            }
            fn3 fn3Var = this.d;
            if (fn3Var != null) {
                fn3Var.d();
                this.d = null;
            }
            this.e = null;
            if (z && (zrcVar = this.h) != null) {
                zrcVar.m();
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
            hl.u1(l7Var);
        }
        hl.C2(l7Var);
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
                StringBuilder sb = new StringBuilder("field: style ");
                c cVar = this.b;
                cVar.getClass();
                if (obj instanceof om3) {
                    str = ((om3) obj).a();
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(" in place on ");
                sb.append(str2.length());
                sb.append(" chars");
                Log.d("VoiceLive", sb.toString());
                cVar.f(obj, str2, new oz3(this, SystemClock.uptimeMillis(), (byte) 3));
            }
        }
    }

    public final void n(String str) {
        boolean z;
        long j;
        if (this.c == 4) {
            z = true;
        } else {
            z = false;
        }
        k(str, false);
        orc orcVar = this.L;
        if (orcVar == null) {
            return;
        }
        nnc nncVar = new nnc(this, orcVar, (byte) 8);
        if (z) {
            j = 470;
        } else {
            j = 60;
        }
        hl.e3(nncVar, j);
    }

    public final void o(ByteBuffer byteBuffer, int i, int i2, int i3) {
        fn3 fn3Var = this.d;
        bob bobVar = this.e;
        if (fn3Var != null && bobVar != null) {
            this.E = i2;
            this.F = i3;
            this.y++;
            this.w += i;
            int c = bobVar.c(byteBuffer, i, i2);
            if (bobVar.b <= 0) {
                if (!this.G) {
                    this.G = true;
                    Log.w("VoiceLive", "recorder rate " + i2 + " Hz isn't a multiple of 16 kHz: no transcript");
                }
            } else if (c > 0) {
                this.x += c;
                byte[] bArr = (byte[]) bobVar.g;
                if (c > 0) {
                    synchronized (fn3Var.a) {
                        if (fn3Var.d) {
                            return;
                        }
                        fn3Var.a(c, bArr);
                        int i4 = c / 2;
                        for (int i5 = 0; i5 < i4; i5++) {
                            int i6 = i5 << 1;
                            double d = (short) ((bArr[i6] & 255) | (bArr[i6 + 1] << 8));
                            fn3Var.h = (d * d) + fn3Var.h;
                        }
                        int i7 = fn3Var.i + i4;
                        fn3Var.i = i7;
                        if (i7 >= 1600) {
                            double sqrt = Math.sqrt(fn3Var.h / Math.max(1, i7));
                            fn3Var.h = 0.0d;
                            fn3Var.i = 0;
                            ko3 ko3Var = fn3Var.g;
                            if (ko3Var != null) {
                                ko3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void p(po3 po3Var, String str, int i) {
        if (po3Var == this.f || po3Var == this.V) {
            if (!this.K) {
                h(i, str);
                return;
            }
            byte b = this.c;
            if (b != 2 && b != 4) {
                return;
            }
            w(po3Var, str);
            q();
        }
    }

    public final void q() {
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
                    sb.append(((vrc) b.get(i4)).a);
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
                arrayList.add(((vrc) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((vrc) b.get(i5)).a);
            }
            this.n = sb2.toString();
            orc orcVar = this.L;
            if (orcVar != null) {
                orcVar.D(arrayList, null, false);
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
                arrayList2.add(((vrc) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr2[i6] = j[i2];
                if (!j[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((vrc) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        orc orcVar2 = this.L;
        if (orcVar2 != null) {
            orcVar2.D(arrayList2, Arrays.copyOf(zArr2, i6), this.U);
        }
    }

    public final void r() {
        int i;
        c cVar = this.b;
        rqa rqaVar = cVar.a.b2;
        if (rqaVar == null) {
            return;
        }
        if (this.L == null) {
            this.L = new orc(this.a, cVar.a.K4, new a3d(this, rqaVar));
        }
        View a = cVar.a();
        if (this.L.getParent() != rqaVar) {
            hl.C2(this.L);
            if (a != null && a.getParent() == rqaVar) {
                i = rqaVar.indexOfChild(a);
            } else {
                i = -1;
            }
            orc orcVar = this.L;
            if (i >= 0) {
                rqaVar.addView(orcVar, i, rwe.c(-1.0f, -1));
            } else {
                rqaVar.addView(orcVar, rwe.c(-1.0f, -1));
            }
        }
        this.L.K();
        this.L.setPaused(false);
        this.L.setListening(true);
        q();
        this.L.F();
        Log.d("VoiceLive", "field shown");
    }

    public final String s() {
        StringBuilder sb = new StringBuilder();
        c cVar = this.b;
        sb.append(cVar.a.R);
        sb.append(":");
        sb.append(cVar.a.F3);
        return sb.toString();
    }

    public final void t() {
        String[] strArr;
        if (DictationAsr.E()) {
            strArr = on3.K0;
        } else {
            strArr = null;
        }
        this.J = strArr;
        zrc zrcVar = this.h;
        if (zrcVar != null) {
            zrcVar.setDetected(strArr);
        }
        orc orcVar = this.L;
        if (orcVar != null) {
            orcVar.setDetected(this.J);
        }
        gbb gbbVar = new gbb(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        po3 po3Var = new po3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, gbbVar);
        gbbVar.b = po3Var;
        this.f = po3Var;
        po3Var.w = this.d;
        po3Var.l();
    }

    public final void u() {
        byte b;
        String str;
        String str2;
        int i;
        int i2;
        boolean z;
        int f;
        float f2;
        boolean z2;
        int i3;
        String str3;
        long j;
        long j2;
        urc urcVar;
        boolean z3;
        boolean z4;
        boolean z5;
        float f3;
        float f4;
        long j3;
        byte b2 = this.c;
        if (b2 != 3) {
            String str4 = "VoiceLive";
            if (b2 == 0 && ef7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c() && (urcVar = (urc) q0.get(s())) != null) {
                src srcVar = this.m0;
                src srcVar2 = this.X;
                float[] fArr = this.W;
                this.K = true;
                ArrayList arrayList = this.M;
                arrayList.clear();
                ArrayList arrayList2 = urcVar.a;
                int size = arrayList2.size();
                for (int i4 = 0; i4 < size; i4++) {
                    vrc vrcVar = (vrc) arrayList2.get(i4);
                    vrc vrcVar2 = new vrc(vrcVar.a, vrcVar.b);
                    vrcVar2.c = vrcVar.c;
                    arrayList.add(vrcVar2);
                }
                long j4 = 0;
                this.N.clear();
                this.P = urcVar.b;
                this.g0 = urcVar.e;
                this.h0 = Math.min(urcVar.g, arrayList.size());
                this.i0 = urcVar.f;
                this.j0 = urcVar.h;
                this.n0 = urcVar.i;
                this.c = (byte) 4;
                this.Q = 0.0f;
                this.R = 1.0f;
                this.U = false;
                if (urcVar.c <= 0.001f && urcVar.d >= 0.999f) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (this.b.b(fArr) && (fArr[0] > 0.001f || fArr[1] < 0.999f)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z3 && !z4 && this.P > 0) {
                    float f5 = urcVar.c;
                    this.Q = f5;
                    float f6 = urcVar.d;
                    this.R = f6;
                    boolean[] j5 = j(arrayList, f5, f6);
                    float f7 = this.Q;
                    float f8 = (float) this.P;
                    long j6 = f7 * f8;
                    long j7 = this.R * f8;
                    ArrayList arrayList3 = new ArrayList();
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        if (j5[i5]) {
                            j3 = j7;
                        } else {
                            vrc vrcVar3 = (vrc) arrayList.get(i5);
                            j3 = j7;
                            long j8 = j4;
                            vrcVar3.b = Math.max(j8, vrcVar3.b - j6);
                            long j9 = vrcVar3.c;
                            if (j9 >= j8) {
                                vrcVar3.c = Math.max(j8, j9 - j6);
                            }
                            arrayList3.add(vrcVar3);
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
                } else if (z4) {
                    this.Q = fArr[0];
                    this.R = fArr[1];
                }
                Log.d("VoiceLive", "field: back with the chat (" + arrayList.size() + " words, " + this.P + " ms)");
                r();
                orc orcVar = this.L;
                if (orcVar != null) {
                    orcVar.setListening(false);
                    this.L.setPaused(true);
                    orc orcVar2 = this.L;
                    if (this.i0 != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    orcVar2.setRevertShown(z5);
                    orc orcVar3 = this.L;
                    orcVar3.F();
                    orcVar3.W = 1.0f;
                    boolean z6 = orcVar3.T;
                    if (z6) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    orcVar3.a0 = f3;
                    if (z6) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    orcVar3.U0 = f4;
                    orcVar3.b0 = 0.0f;
                    orcVar3.F0 = -1.0f;
                    orcVar3.invalidate();
                    this.L.setLanguage(this.n0);
                    c();
                }
                q();
                hl.r(srcVar2);
                hl.e3(srcVar2, 50L);
                hl.r(srcVar);
                hl.e3(srcVar, 250L);
                return;
            }
            byte b3 = this.c;
            c cVar = this.b;
            if (b3 == 4) {
                if (cVar.d()) {
                    hl.r(this.X);
                    po3 po3Var = this.V;
                    if (po3Var != null) {
                        this.V = null;
                        po3Var.c();
                        g();
                    }
                    g();
                    float f9 = this.Q;
                    long j10 = this.P;
                    float f10 = (float) j10;
                    long j11 = f9 * f10;
                    float f11 = this.R;
                    long j12 = f10 * f11;
                    if (j10 > 0 && (f9 > 0.001f || f11 < 0.999f)) {
                        boolean[] j13 = j(this.M, f9, f11);
                        ArrayList arrayList4 = new ArrayList();
                        int i6 = 0;
                        while (i6 < this.M.size()) {
                            if (j13[i6]) {
                                j2 = j11;
                            } else {
                                vrc vrcVar4 = (vrc) this.M.get(i6);
                                j2 = j11;
                                vrcVar4.b = Math.max(0L, vrcVar4.b - j2);
                                long j14 = vrcVar4.c;
                                if (j14 >= 0) {
                                    vrcVar4.c = Math.max(0L, j14 - j2);
                                }
                                arrayList4.add(vrcVar4);
                            }
                            i6++;
                            j11 = j2;
                        }
                        long j15 = j11;
                        this.M.clear();
                        this.M.addAll(arrayList4);
                        this.O = Math.max(0L, j12 - j15);
                        StringBuilder o = tn8.o(j15, "field: resumed after a trim ", "..");
                        o.append(j12);
                        o.append(" ms, ");
                        o.append(this.M.size());
                        o.append(" words kept");
                        Log.d("VoiceLive", o.toString());
                    } else {
                        this.O = j10;
                        Log.d("VoiceLive", "field: resumed at " + this.O + " ms");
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
                    this.d = new fn3();
                    this.e = new bob((byte) 1);
                    j7f.a = this;
                    this.c = (byte) 2;
                    t();
                    orc orcVar4 = this.L;
                    if (orcVar4 != null) {
                        orcVar4.setPaused(false);
                        this.L.setListening(true);
                    }
                    c();
                    DictationAsr.W(this.o0);
                    DictationAsr.i(this.o0);
                    v();
                    q();
                    hl.r(this.m0);
                    hl.e3(this.m0, 250L);
                    return;
                } else if (!this.b.c()) {
                    k("draft gone", true);
                    return;
                } else {
                    return;
                }
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!h7f.a()) {
                if (this.c != 0) {
                    k("unavailable", true);
                }
            } else if (!this.b.d()) {
                if (this.K && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.z().J() || cVar2.a.Q3 != null) && this.b.c()) {
                        src srcVar3 = this.X;
                        this.c = (byte) 4;
                        hl.r(this.l0);
                        fn3 fn3Var = this.d;
                        if (fn3Var != null) {
                            j = fn3Var.c() / 32;
                        } else {
                            j = 0;
                        }
                        this.P = this.O + j;
                        if (j7f.a == this) {
                            j7f.a = null;
                        }
                        po3 po3Var2 = this.f;
                        if (po3Var2 != null) {
                            this.V = po3Var2;
                            this.f = null;
                            fn3 fn3Var2 = this.d;
                            if (fn3Var2 != null) {
                                fn3Var2.d();
                            }
                            this.V.m();
                        } else {
                            g();
                        }
                        this.d = null;
                        this.e = null;
                        this.Q = 0.0f;
                        this.R = 1.0f;
                        this.U = false;
                        Log.d("VoiceLive", "field: paused at " + this.P + " ms, " + (this.N.size() + this.M.size()) + " words");
                        orc orcVar5 = this.L;
                        if (orcVar5 != null) {
                            orcVar5.setListening(false);
                            this.L.setPaused(true);
                        }
                        q();
                        hl.r(srcVar3);
                        hl.e3(srcVar3, 50L);
                        return;
                    }
                }
                if (this.c != 0) {
                    k("not recording", true);
                }
            } else {
                if (this.c == 0) {
                    if (p0) {
                        str = "VoiceLive";
                    } else {
                        p0 = true;
                        StringBuilder sb = new StringBuilder("resampler self-test (expect 1000Hz≈0dB, 12000Hz<-50dB): ");
                        StringBuilder sb2 = new StringBuilder();
                        int[] iArr = {1000, 12000};
                        int i7 = 0;
                        while (i7 < 2) {
                            int i8 = iArr[i7];
                            bob bobVar = new bob((byte) 1);
                            ByteBuffer allocate = ByteBuffer.allocate(19200);
                            int i9 = 0;
                            while (i9 < 9600) {
                                int i10 = i7;
                                short sin = (short) (Math.sin(((i8 * 6.283185307179586d) * i9) / 48000.0d) * 16000.0d);
                                int i11 = i9 << 1;
                                allocate.put(i11, (byte) sin);
                                allocate.put(i11 + 1, (byte) (sin >> 8));
                                i9++;
                                str4 = str4;
                                i7 = i10;
                            }
                            int i12 = i7;
                            String str5 = str4;
                            int c = bobVar.c(allocate, 19200, 48000);
                            byte[] bArr = (byte[]) bobVar.g;
                            double d = 0.0d;
                            int i13 = 0;
                            for (int i14 = 200; i14 < c / 2; i14++) {
                                int i15 = i14 << 1;
                                double d2 = (short) ((bArr[i15] & 255) | (bArr[i15 + 1] << 8));
                                d += d2 * d2;
                                i13++;
                            }
                            sb2.append(i8);
                            sb2.append("Hz=");
                            sb2.append(String.format(Locale.US, "%.1f", Double.valueOf(Math.log10(Math.max(1.0E-9d, Math.sqrt(d / Math.max(1, i13)) / 11313.708498984759d)) * 20.0d)));
                            sb2.append("dB ");
                            i7 = i12 + 1;
                            str4 = str5;
                        }
                        sb.append(sb2.toString().trim());
                        str = str4;
                        Log.d(str, sb.toString());
                    }
                    this.d = new fn3();
                    this.e = new bob((byte) 1);
                    this.x = 0L;
                    this.w = 0L;
                    this.y = 0;
                    this.E = (char) 0;
                    this.F = (byte) 0;
                    this.G = false;
                    this.n = "";
                    this.K = ef7.e1().getBoolean("design_voice_live_field", true);
                    this.M.clear();
                    this.N.clear();
                    this.O = 0L;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    this.r = SystemClock.elapsedRealtime();
                    b = 1;
                    this.c = (byte) 1;
                    j7f.a = this;
                    hl.r(this.m0);
                    hl.e3(this.m0, 250L);
                    Log.d(str, "buffering: recorder tap on");
                } else {
                    b = 1;
                    str = "VoiceLive";
                }
                if (this.c == b && this.b.a.W0()) {
                    this.c = (byte) 2;
                    this.n0 = null;
                    this.s = SystemClock.elapsedRealtime();
                    StringBuilder sb3 = new StringBuilder("locked → live: buffered ");
                    sb3.append((this.d.c() * 1000) / 32000);
                    sb3.append(" ms, chunks=");
                    sb3.append(this.y);
                    sb3.append(" rate=");
                    sb3.append((int) this.E);
                    sb3.append(" source=");
                    byte b4 = this.F;
                    if (b4 == 1) {
                        str2 = "MediaController";
                    } else if (b4 == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    sb3.append(str2);
                    sb3.append(" (");
                    sb3.append(this.s - this.r);
                    sb3.append(" ms since start)");
                    Log.d(str, sb3.toString());
                    t();
                    if (this.K) {
                        r();
                    } else {
                        c cVar3 = this.b;
                        rqa rqaVar = cVar3.a.b2;
                        if (rqaVar != null) {
                            if (this.h == null) {
                                this.h = new zrc(this.a, cVar3.a.K4, this);
                            }
                            View a = cVar3.a();
                            if (a != null && a.getParent() == rqaVar) {
                                i = rqaVar.indexOfChild(a);
                            } else {
                                i = -1;
                            }
                            if (this.h.getParent() != rqaVar || (i >= 0 && rqaVar.indexOfChild(this.h) != i - 1)) {
                                hl.C2(this.h);
                                if (a != null && a.getParent() == rqaVar) {
                                    i2 = rqaVar.indexOfChild(a);
                                } else {
                                    i2 = -1;
                                }
                                zrc zrcVar = this.h;
                                if (i2 >= 0) {
                                    rqaVar.addView(zrcVar, i2, rwe.e(-1, -1, 80));
                                } else {
                                    rqaVar.addView(zrcVar, rwe.e(-1, -1, 80));
                                    Log.w(str, "composer isn't a direct child of the root: overlay on top");
                                }
                            }
                            zrc zrcVar2 = this.h;
                            ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                            int i16 = xrb.Pe;
                            int i17 = ChatActivityEnterView.X7;
                            zrcVar2.setAccent(chatActivityEnterView2.J0(i16) | (-16777216));
                            zrc zrcVar3 = this.h;
                            TextPaint textPaint = zrcVar3.c;
                            int i18 = xrb.d6;
                            trb trbVar = zrcVar3.b;
                            if (hl.B(xrb.v0(i18, trbVar)) < 0.5f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            zrcVar3.h0 = z;
                            int v0 = xrb.v0(xrb.G6, trbVar) | (-16777216);
                            zrcVar3.i0 = v0;
                            textPaint.setColor(v0);
                            int i19 = zrcVar3.i0;
                            zrc.Z1 = i19;
                            boolean z7 = zrcVar3.h0;
                            int i20 = zrcVar3.j0;
                            if (z7) {
                                f = fn2.f(0.12f, i20, -1);
                            } else {
                                f = fn2.f(0.32f, i20, i19);
                            }
                            zrc.Y1 = f;
                            zrc.a2 = hl.M(7.0f);
                            TextPaint textPaint2 = zrcVar3.d;
                            int i21 = zrcVar3.i0;
                            if (zrcVar3.h0) {
                                f2 = 0.42f;
                            } else {
                                f2 = 0.36f;
                            }
                            textPaint2.setColor(xrb.p1(f2, i21));
                            if (Build.VERSION.SDK_INT >= 31 && qia.o() != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            zrcVar3.k0 = z2;
                            zrcVar3.r = 0;
                            Paint paint = zrcVar3.s;
                            if (zrcVar3.h0) {
                                i3 = 0;
                            } else {
                                i3 = 335544320;
                            }
                            paint.setColor(i3);
                            zrcVar3.l0 = "";
                            zrcVar3.z1 = -1;
                            zrcVar3.m0 = null;
                            zrcVar3.p0.clear();
                            zrcVar3.V0 = true;
                            zrcVar3.E0 = 0.0f;
                            zrcVar3.D0 = 0.0f;
                            zrcVar3.F0 = 0.0f;
                            zrcVar3.G0 = 0.0f;
                            zrcVar3.I0 = -1.0f;
                            zrcVar3.H0 = -1.0f;
                            zrcVar3.K0 = -1.0f;
                            zrcVar3.M0 = false;
                            zrcVar3.setStyleIcon(null);
                            zrcVar3.N0 = false;
                            zrcVar3.Q0 = false;
                            zrcVar3.y1 = null;
                            zrcVar3.Q1 = false;
                            zrcVar3.A1 = false;
                            zrcVar3.E1 = null;
                            zrcVar3.F1.clear();
                            textPaint.setShader(null);
                            zrcVar3.T0 = 0L;
                            zrcVar3.U0 = 0.0f;
                            zrcVar3.B0 = true;
                            zrcVar3.Y0 = 0.0f;
                            zrcVar3.Z0 = 0.0f;
                            zrcVar3.a1 = true;
                            zrcVar3.b1 = 1.0f;
                            zrcVar3.c1 = 0.0f;
                            zrcVar3.m1 = -1;
                            Arrays.fill(zrcVar3.n1, 0.0f);
                            zrcVar3.O = null;
                            zrcVar3.P = 0.0f;
                            zrcVar3.Q = 0.0f;
                            zrcVar3.W = false;
                            zrcVar3.R.setEmpty();
                            zrcVar3.setPlaceholder(null);
                            zrcVar3.q0 = true;
                            zrcVar3.s0 = SystemClock.uptimeMillis();
                            zrcVar3.u0 = 0L;
                            zrcVar3.g0 = 0L;
                            zrcVar3.setVisibility(0);
                            zrcVar3.invalidate();
                            Log.d(str, "overlay shown at index " + rqaVar.indexOfChild(this.h) + "/" + rqaVar.getChildCount());
                        }
                    }
                    zrc zrcVar4 = this.h;
                    if (zrcVar4 != null) {
                        zrcVar4.setDetected(this.J);
                    }
                    orc orcVar6 = this.L;
                    if (orcVar6 != null) {
                        orcVar6.setDetected(this.J);
                    }
                    orc orcVar7 = this.L;
                    if (orcVar7 != null && this.K && (str3 = this.n0) != null) {
                        orcVar7.setLanguage(str3);
                    }
                    c();
                    DictationAsr.W(this.o0);
                    DictationAsr.i(this.o0);
                    v();
                    hl.e3(this.l0, 1500L);
                }
            }
        }
    }

    public final void v() {
        long[] jArr = new long[2];
        String str = null;
        if (DictationAsr.L(jArr)) {
            str = xd6.a0(null, null, 2131744972, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d))));
        }
        zrc zrcVar = this.h;
        if (zrcVar != null) {
            zrcVar.setPlaceholder(str);
        }
        orc orcVar = this.L;
        if (orcVar != null && this.K) {
            orcVar.setPlaceholder(str);
        }
    }

    public final void w(defpackage.po3 r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wrc.w(po3, java.lang.String):void");
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
