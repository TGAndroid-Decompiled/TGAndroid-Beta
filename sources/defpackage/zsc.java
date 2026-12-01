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
public final class zsc implements ip3 {
    public static boolean p0;
    public static final HashMap q0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public String H;
    public String[] J;
    public boolean K;
    public rsc L;
    public long O;
    public long P;
    public boolean U;
    public jp3 V;
    public l7 Y;
    public int Z;
    public final Context a;
    public int a0;
    public final c b;
    public float b0;
    public yn3 d;
    public int d0;
    public hpb e;
    public jp3 f;
    public String g0;
    public ctc h;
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
    public final vsc I = new vsc(this, (byte) 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public float Q = 0.0f;
    public float R = 1.0f;
    public float S = 0.0f;
    public float T = 1.0f;
    public final float[] W = new float[3];
    public final vsc X = new vsc(this, (byte) 1);
    public String c0 = "";
    public final int[] e0 = new int[2];
    public final int[] f0 = new int[2];
    public final ssc l0 = new ssc(this, (byte) 0);
    public final vsc m0 = new vsc(this, (byte) 2);
    public final ssc o0 = new ssc(this, (byte) 2);

    public zsc(Context context, c cVar) {
        this.a = context;
        this.b = cVar;
    }

    public static ArrayList x(String[] strArr, boolean z, shc shcVar) {
        String[] strArr2;
        shc shcVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            tn3 N = DictationAsr.N(str);
            if (N != null) {
                strArr2 = N.d(str);
            } else {
                strArr2 = new String[0];
            }
            String[] strArr3 = strArr2;
            if (strArr3.length < 2) {
                arrayList.add(null);
                shcVar2 = shcVar;
            } else {
                String j0 = DictationAsr.j0(N, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < strArr3.length; i4++) {
                    arrayList2.add(io3.R(strArr3[i4]));
                    if (!z && DictationAsr.A(str) && strArr3[i4].equals(j0)) {
                        i3 = i4;
                    }
                }
                shcVar2 = shcVar;
                arrayList.add(new wsc(io3.S(j0), arrayList2, i3, new cq2(str, strArr3, shcVar2, i2, (byte) 8)));
            }
            shcVar = shcVar2;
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
            StringBuilder p = yo8.p("recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            Log.d("VoiceLive", p.toString());
            this.f = null;
            if (m8f.a == this) {
                m8f.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            ctc ctcVar = this.h;
            if (isEmpty) {
                if (ctcVar != null) {
                    ctcVar.m();
                }
            } else if (ctcVar != null) {
                ctcVar.setText(this.n);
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
            String L = io3.L(f0);
            ctc ctcVar = this.h;
            if (ctcVar != null) {
                ctcVar.setLanguage(L);
            }
            rsc rscVar = this.L;
            if (rscVar != null && this.K) {
                this.n0 = L;
                rscVar.setLanguage(L);
            }
        }
    }

    @Override
    public final void e(float f) {
        if (this.c == 2) {
            if (this.K) {
                rsc rscVar = this.L;
                if (rscVar != null) {
                    rscVar.setLevel(f);
                    return;
                }
                return;
            }
            ctc ctcVar = this.h;
            if (ctcVar != null) {
                ctcVar.setLevel(f);
            }
        }
    }

    @Override
    public final void f(String str) {
        g(-1, str);
    }

    @Override
    public final void g(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            ctc ctcVar = this.h;
            if (ctcVar != null) {
                ctcVar.t(i, str);
            }
        }
    }

    @Override
    public final void h(String str) {
        String L;
        if (str == null) {
            L = null;
        } else {
            L = io3.L(str);
        }
        ctc ctcVar = this.h;
        if (ctcVar != null && this.c == 2) {
            ctcVar.setLanguage(L);
        }
        rsc rscVar = this.L;
        if (rscVar != null && this.K && this.c == 2) {
            this.n0 = L;
            rscVar.setLanguage(L);
        }
    }

    public final void i() {
        ArrayList arrayList = this.M;
        ArrayList arrayList2 = this.N;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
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
                    long j5 = ((ysc) arrayList.get(i)).b;
                    if (((ysc) arrayList.get(i)).c >= 0) {
                        max = ((ysc) arrayList.get(i)).c;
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
        ctc ctcVar;
        rsc rscVar;
        rsc rscVar2;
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
                StringBuilder p = yo8.p("dispose (", str, ") state=");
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
            gl.r(this.X);
            jp3 jp3Var = this.V;
            if (jp3Var != null) {
                jp3Var.c();
                this.V = null;
            }
            l(true);
            if (z2) {
                if (this.V == null) {
                    i();
                }
                xsc xscVar = new xsc();
                ArrayList arrayList = xscVar.a;
                ArrayList arrayList2 = this.M;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    ysc yscVar = (ysc) obj;
                    ysc yscVar2 = new ysc(yscVar.a, yscVar.b);
                    yscVar2.c = yscVar.c;
                    arrayList.add(yscVar2);
                }
                ArrayList arrayList3 = this.N;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    ysc yscVar3 = (ysc) obj2;
                    ysc yscVar4 = new ysc(yscVar3.a, yscVar3.b);
                    yscVar4.c = yscVar3.c;
                    arrayList.add(yscVar4);
                }
                xscVar.b = this.P;
                xscVar.c = this.Q;
                xscVar.d = this.R;
                xscVar.e = this.g0;
                xscVar.g = this.h0;
                xscVar.f = this.i0;
                xscVar.h = this.j0;
                xscVar.i = this.n0;
                q0.put(s(), xscVar);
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
            if (!z || (rscVar2 = this.L) == null || !rscVar2.R) {
                this.b.g(Float.NaN, 0.0f);
            }
            if (z && (rscVar = this.L) != null && rscVar.R) {
                rscVar.R = false;
                rscVar.f0 = -1;
                rscVar.invalidate();
            }
            gl.r(this.I);
            DictationAsr.W(this.o0);
            gl.r(this.m0);
            gl.r(this.l0);
            if (m8f.a == this) {
                m8f.a = null;
            }
            jp3 jp3Var2 = this.f;
            if (jp3Var2 != null) {
                jp3Var2.c();
                this.f = null;
            }
            yn3 yn3Var = this.d;
            if (yn3Var != null) {
                yn3Var.d();
                this.d = null;
            }
            this.e = null;
            if (z && (ctcVar = this.h) != null) {
                ctcVar.m();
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
            gl.u1(l7Var);
        }
        gl.C2(l7Var);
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
                if (obj instanceof hn3) {
                    str = ((hn3) obj).a();
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(" in place on ");
                sb.append(str2.length());
                sb.append(" chars");
                Log.d("VoiceLive", sb.toString());
                cVar.f(obj, str2, new l04(this, SystemClock.uptimeMillis(), (byte) 3));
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
        rsc rscVar = this.L;
        if (rscVar == null) {
            return;
        }
        roc rocVar = new roc(this, rscVar, (byte) 8);
        if (z) {
            j = 470;
        } else {
            j = 60;
        }
        gl.e3(rocVar, j);
    }

    public final void o(ByteBuffer byteBuffer, int i, int i2, int i3) {
        yn3 yn3Var = this.d;
        hpb hpbVar = this.e;
        if (yn3Var != null && hpbVar != null) {
            this.E = i2;
            this.F = i3;
            this.y++;
            this.w += i;
            int c = hpbVar.c(byteBuffer, i, i2);
            if (hpbVar.b <= 0) {
                if (!this.G) {
                    this.G = true;
                    Log.w("VoiceLive", "recorder rate " + i2 + " Hz isn't a multiple of 16 kHz: no transcript");
                }
            } else if (c > 0) {
                this.x += c;
                byte[] bArr = (byte[]) hpbVar.g;
                if (c > 0) {
                    synchronized (yn3Var.a) {
                        if (yn3Var.d) {
                            return;
                        }
                        yn3Var.a(c, bArr);
                        int i4 = c / 2;
                        for (int i5 = 0; i5 < i4; i5++) {
                            int i6 = i5 << 1;
                            double d = (short) ((bArr[i6] & 255) | (bArr[i6 + 1] << 8));
                            yn3Var.h = (d * d) + yn3Var.h;
                        }
                        int i7 = yn3Var.i + i4;
                        yn3Var.i = i7;
                        if (i7 >= 1600) {
                            double sqrt = Math.sqrt(yn3Var.h / Math.max(1, i7));
                            yn3Var.h = 0.0d;
                            yn3Var.i = 0;
                            ep3 ep3Var = yn3Var.g;
                            if (ep3Var != null) {
                                ep3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void p(jp3 jp3Var, String str, int i) {
        if (jp3Var == this.f || jp3Var == this.V) {
            if (!this.K) {
                g(i, str);
                return;
            }
            byte b = this.c;
            if (b != 2 && b != 4) {
                return;
            }
            w(jp3Var, str);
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
                    sb.append(((ysc) b.get(i4)).a);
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
                arrayList.add(((ysc) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((ysc) b.get(i5)).a);
            }
            this.n = sb2.toString();
            rsc rscVar = this.L;
            if (rscVar != null) {
                rscVar.D(arrayList, null, false);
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
                arrayList2.add(((ysc) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr2[i6] = j[i2];
                if (!j[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((ysc) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        rsc rscVar2 = this.L;
        if (rscVar2 != null) {
            rscVar2.D(arrayList2, Arrays.copyOf(zArr2, i6), this.U);
        }
    }

    public final void r() {
        int i;
        c cVar = this.b;
        vra vraVar = cVar.a.b2;
        if (vraVar == null) {
            return;
        }
        if (this.L == null) {
            this.L = new rsc(this.a, cVar.a.K4, new d4d(this, vraVar));
        }
        View a = cVar.a();
        if (this.L.getParent() != vraVar) {
            gl.C2(this.L);
            if (a != null && a.getParent() == vraVar) {
                i = vraVar.indexOfChild(a);
            } else {
                i = -1;
            }
            rsc rscVar = this.L;
            if (i >= 0) {
                vraVar.addView(rscVar, i, uxe.c(-1.0f, -1));
            } else {
                vraVar.addView(rscVar, uxe.c(-1.0f, -1));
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
            strArr = io3.K0;
        } else {
            strArr = null;
        }
        this.J = strArr;
        ctc ctcVar = this.h;
        if (ctcVar != null) {
            ctcVar.setDetected(strArr);
        }
        rsc rscVar = this.L;
        if (rscVar != null) {
            rscVar.setDetected(this.J);
        }
        whb whbVar = new whb(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        jp3 jp3Var = new jp3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, whbVar);
        whbVar.b = jp3Var;
        this.f = jp3Var;
        jp3Var.w = this.d;
        jp3Var.l();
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
        xsc xscVar;
        boolean z3;
        boolean z4;
        boolean z5;
        float f3;
        float f4;
        long j3;
        byte b2 = this.c;
        if (b2 != 3) {
            String str4 = "VoiceLive";
            if (b2 == 0 && fg7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c() && (xscVar = (xsc) q0.get(s())) != null) {
                vsc vscVar = this.m0;
                vsc vscVar2 = this.X;
                float[] fArr = this.W;
                this.K = true;
                ArrayList arrayList = this.M;
                arrayList.clear();
                ArrayList arrayList2 = xscVar.a;
                int size = arrayList2.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ysc yscVar = (ysc) arrayList2.get(i4);
                    ysc yscVar2 = new ysc(yscVar.a, yscVar.b);
                    yscVar2.c = yscVar.c;
                    arrayList.add(yscVar2);
                }
                long j4 = 0;
                this.N.clear();
                this.P = xscVar.b;
                this.g0 = xscVar.e;
                this.h0 = Math.min(xscVar.g, arrayList.size());
                this.i0 = xscVar.f;
                this.j0 = xscVar.h;
                this.n0 = xscVar.i;
                this.c = (byte) 4;
                this.Q = 0.0f;
                this.R = 1.0f;
                this.U = false;
                if (xscVar.c <= 0.001f && xscVar.d >= 0.999f) {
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
                    float f5 = xscVar.c;
                    this.Q = f5;
                    float f6 = xscVar.d;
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
                            ysc yscVar3 = (ysc) arrayList.get(i5);
                            j3 = j7;
                            long j8 = j4;
                            yscVar3.b = Math.max(j8, yscVar3.b - j6);
                            long j9 = yscVar3.c;
                            if (j9 >= j8) {
                                yscVar3.c = Math.max(j8, j9 - j6);
                            }
                            arrayList3.add(yscVar3);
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
                rsc rscVar = this.L;
                if (rscVar != null) {
                    rscVar.setListening(false);
                    this.L.setPaused(true);
                    rsc rscVar2 = this.L;
                    if (this.i0 != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    rscVar2.setRevertShown(z5);
                    rsc rscVar3 = this.L;
                    rscVar3.F();
                    rscVar3.W = 1.0f;
                    boolean z6 = rscVar3.T;
                    if (z6) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    rscVar3.a0 = f3;
                    if (z6) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    rscVar3.U0 = f4;
                    rscVar3.b0 = 0.0f;
                    rscVar3.F0 = -1.0f;
                    rscVar3.invalidate();
                    this.L.setLanguage(this.n0);
                    c();
                }
                q();
                gl.r(vscVar2);
                gl.e3(vscVar2, 50L);
                gl.r(vscVar);
                gl.e3(vscVar, 250L);
                return;
            }
            byte b3 = this.c;
            c cVar = this.b;
            if (b3 == 4) {
                if (cVar.d()) {
                    gl.r(this.X);
                    jp3 jp3Var = this.V;
                    if (jp3Var != null) {
                        this.V = null;
                        jp3Var.c();
                        i();
                    }
                    i();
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
                                ysc yscVar4 = (ysc) this.M.get(i6);
                                j2 = j11;
                                yscVar4.b = Math.max(0L, yscVar4.b - j2);
                                long j14 = yscVar4.c;
                                if (j14 >= 0) {
                                    yscVar4.c = Math.max(0L, j14 - j2);
                                }
                                arrayList4.add(yscVar4);
                            }
                            i6++;
                            j11 = j2;
                        }
                        long j15 = j11;
                        this.M.clear();
                        this.M.addAll(arrayList4);
                        this.O = Math.max(0L, j12 - j15);
                        StringBuilder o = yo8.o(j15, "field: resumed after a trim ", "..");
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
                    this.d = new yn3();
                    this.e = new hpb((byte) 1);
                    m8f.a = this;
                    this.c = (byte) 2;
                    t();
                    rsc rscVar4 = this.L;
                    if (rscVar4 != null) {
                        rscVar4.setPaused(false);
                        this.L.setListening(true);
                    }
                    c();
                    DictationAsr.W(this.o0);
                    DictationAsr.i(this.o0);
                    v();
                    q();
                    gl.r(this.m0);
                    gl.e3(this.m0, 250L);
                    return;
                } else if (!this.b.c()) {
                    k("draft gone", true);
                    return;
                } else {
                    return;
                }
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!l8f.a()) {
                if (this.c != 0) {
                    k("unavailable", true);
                }
            } else if (!this.b.d()) {
                if (this.K && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.z().J() || cVar2.a.Q3 != null) && this.b.c()) {
                        vsc vscVar3 = this.X;
                        this.c = (byte) 4;
                        gl.r(this.l0);
                        yn3 yn3Var = this.d;
                        if (yn3Var != null) {
                            j = yn3Var.c() / 32;
                        } else {
                            j = 0;
                        }
                        this.P = this.O + j;
                        if (m8f.a == this) {
                            m8f.a = null;
                        }
                        jp3 jp3Var2 = this.f;
                        if (jp3Var2 != null) {
                            this.V = jp3Var2;
                            this.f = null;
                            yn3 yn3Var2 = this.d;
                            if (yn3Var2 != null) {
                                yn3Var2.d();
                            }
                            this.V.m();
                        } else {
                            i();
                        }
                        this.d = null;
                        this.e = null;
                        this.Q = 0.0f;
                        this.R = 1.0f;
                        this.U = false;
                        Log.d("VoiceLive", "field: paused at " + this.P + " ms, " + (this.N.size() + this.M.size()) + " words");
                        rsc rscVar5 = this.L;
                        if (rscVar5 != null) {
                            rscVar5.setListening(false);
                            this.L.setPaused(true);
                        }
                        q();
                        gl.r(vscVar3);
                        gl.e3(vscVar3, 50L);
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
                            hpb hpbVar = new hpb((byte) 1);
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
                            int c = hpbVar.c(allocate, 19200, 48000);
                            byte[] bArr = (byte[]) hpbVar.g;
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
                    this.d = new yn3();
                    this.e = new hpb((byte) 1);
                    this.x = 0L;
                    this.w = 0L;
                    this.y = 0;
                    this.E = (char) 0;
                    this.F = (byte) 0;
                    this.G = false;
                    this.n = "";
                    this.K = fg7.e1().getBoolean("design_voice_live_field", true);
                    this.M.clear();
                    this.N.clear();
                    this.O = 0L;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    this.r = SystemClock.elapsedRealtime();
                    b = 1;
                    this.c = (byte) 1;
                    m8f.a = this;
                    gl.r(this.m0);
                    gl.e3(this.m0, 250L);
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
                        vra vraVar = cVar3.a.b2;
                        if (vraVar != null) {
                            if (this.h == null) {
                                this.h = new ctc(this.a, cVar3.a.K4, this);
                            }
                            View a = cVar3.a();
                            if (a != null && a.getParent() == vraVar) {
                                i = vraVar.indexOfChild(a);
                            } else {
                                i = -1;
                            }
                            if (this.h.getParent() != vraVar || (i >= 0 && vraVar.indexOfChild(this.h) != i - 1)) {
                                gl.C2(this.h);
                                if (a != null && a.getParent() == vraVar) {
                                    i2 = vraVar.indexOfChild(a);
                                } else {
                                    i2 = -1;
                                }
                                ctc ctcVar = this.h;
                                if (i2 >= 0) {
                                    vraVar.addView(ctcVar, i2, uxe.e(-1, -1, 80));
                                } else {
                                    vraVar.addView(ctcVar, uxe.e(-1, -1, 80));
                                    Log.w(str, "composer isn't a direct child of the root: overlay on top");
                                }
                            }
                            ctc ctcVar2 = this.h;
                            ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                            int i16 = ctb.Pe;
                            int i17 = ChatActivityEnterView.X7;
                            ctcVar2.setAccent(chatActivityEnterView2.J0(i16) | (-16777216));
                            ctc ctcVar3 = this.h;
                            TextPaint textPaint = ctcVar3.c;
                            int i18 = ctb.d6;
                            ysb ysbVar = ctcVar3.b;
                            if (gl.B(ctb.v0(i18, ysbVar)) < 0.5f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ctcVar3.h0 = z;
                            int v0 = ctb.v0(ctb.G6, ysbVar) | (-16777216);
                            ctcVar3.i0 = v0;
                            textPaint.setColor(v0);
                            int i19 = ctcVar3.i0;
                            ctc.Z1 = i19;
                            boolean z7 = ctcVar3.h0;
                            int i20 = ctcVar3.j0;
                            if (z7) {
                                f = yn2.f(0.12f, i20, -1);
                            } else {
                                f = yn2.f(0.32f, i20, i19);
                            }
                            ctc.Y1 = f;
                            ctc.a2 = gl.M(7.0f);
                            TextPaint textPaint2 = ctcVar3.d;
                            int i21 = ctcVar3.i0;
                            if (ctcVar3.h0) {
                                f2 = 0.42f;
                            } else {
                                f2 = 0.36f;
                            }
                            textPaint2.setColor(ctb.p1(f2, i21));
                            if (Build.VERSION.SDK_INT >= 31 && vja.o() != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            ctcVar3.k0 = z2;
                            ctcVar3.r = 0;
                            Paint paint = ctcVar3.s;
                            if (ctcVar3.h0) {
                                i3 = 0;
                            } else {
                                i3 = 335544320;
                            }
                            paint.setColor(i3);
                            ctcVar3.l0 = "";
                            ctcVar3.z1 = -1;
                            ctcVar3.m0 = null;
                            ctcVar3.p0.clear();
                            ctcVar3.V0 = true;
                            ctcVar3.E0 = 0.0f;
                            ctcVar3.D0 = 0.0f;
                            ctcVar3.F0 = 0.0f;
                            ctcVar3.G0 = 0.0f;
                            ctcVar3.I0 = -1.0f;
                            ctcVar3.H0 = -1.0f;
                            ctcVar3.K0 = -1.0f;
                            ctcVar3.M0 = false;
                            ctcVar3.setStyleIcon(null);
                            ctcVar3.N0 = false;
                            ctcVar3.Q0 = false;
                            ctcVar3.y1 = null;
                            ctcVar3.Q1 = false;
                            ctcVar3.A1 = false;
                            ctcVar3.E1 = null;
                            ctcVar3.F1.clear();
                            textPaint.setShader(null);
                            ctcVar3.T0 = 0L;
                            ctcVar3.U0 = 0.0f;
                            ctcVar3.B0 = true;
                            ctcVar3.Y0 = 0.0f;
                            ctcVar3.Z0 = 0.0f;
                            ctcVar3.a1 = true;
                            ctcVar3.b1 = 1.0f;
                            ctcVar3.c1 = 0.0f;
                            ctcVar3.m1 = -1;
                            Arrays.fill(ctcVar3.n1, 0.0f);
                            ctcVar3.O = null;
                            ctcVar3.P = 0.0f;
                            ctcVar3.Q = 0.0f;
                            ctcVar3.W = false;
                            ctcVar3.R.setEmpty();
                            ctcVar3.setPlaceholder(null);
                            ctcVar3.q0 = true;
                            ctcVar3.s0 = SystemClock.uptimeMillis();
                            ctcVar3.u0 = 0L;
                            ctcVar3.g0 = 0L;
                            ctcVar3.setVisibility(0);
                            ctcVar3.invalidate();
                            Log.d(str, "overlay shown at index " + vraVar.indexOfChild(this.h) + "/" + vraVar.getChildCount());
                        }
                    }
                    ctc ctcVar4 = this.h;
                    if (ctcVar4 != null) {
                        ctcVar4.setDetected(this.J);
                    }
                    rsc rscVar6 = this.L;
                    if (rscVar6 != null) {
                        rscVar6.setDetected(this.J);
                    }
                    rsc rscVar7 = this.L;
                    if (rscVar7 != null && this.K && (str3 = this.n0) != null) {
                        rscVar7.setLanguage(str3);
                    }
                    c();
                    DictationAsr.W(this.o0);
                    DictationAsr.i(this.o0);
                    v();
                    gl.e3(this.l0, 1500L);
                }
            }
        }
    }

    public final void v() {
        long[] jArr = new long[2];
        String str = null;
        if (DictationAsr.L(jArr)) {
            str = ve6.a0(null, null, 2131744972, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d))));
        }
        ctc ctcVar = this.h;
        if (ctcVar != null) {
            ctcVar.setPlaceholder(str);
        }
        rsc rscVar = this.L;
        if (rscVar != null && this.K) {
            rscVar.setPlaceholder(str);
        }
    }

    public final void w(defpackage.jp3 r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zsc.w(jp3, java.lang.String):void");
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
