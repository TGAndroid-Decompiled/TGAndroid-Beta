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
public final class vwf implements aq3 {
    public static boolean v0;
    public static final HashMap w0 = new HashMap();
    public volatile char H;
    public volatile byte I;
    public volatile boolean J;
    public bq3 K;
    public af2 L;
    public String N;
    public String[] P;
    public boolean Q;
    public lwf R;
    public long U;
    public long V;
    public final Context a;
    public boolean a0;
    public final c b;
    public bq3 b0;
    public oo3 d;
    public cre e;
    public n7 e0;
    public bq3 f;
    public int f0;
    public int g0;
    public ywf h;
    public float h0;
    public int j0;
    public String m0;
    public int n0;
    public String o0;
    public boolean p0;
    public boolean q0;
    public long r;
    public long s;
    public String t0;
    public volatile long w;
    public volatile long x;
    public volatile int y;
    public byte c = 0;
    public String n = "";
    public final mwf M = new mwf(this, (byte) 0);
    public final pwf O = new pwf(this, (byte) 0);
    public final ArrayList S = new ArrayList();
    public final ArrayList T = new ArrayList();
    public float W = 0.0f;
    public float X = 1.0f;
    public float Y = 0.0f;
    public float Z = 1.0f;
    public final float[] c0 = new float[3];
    public final pwf d0 = new pwf(this, (byte) 1);
    public String i0 = "";
    public final int[] k0 = new int[2];
    public final int[] l0 = new int[2];
    public final mwf r0 = new mwf(this, (byte) 1);
    public final pwf s0 = new pwf(this, (byte) 2);
    public final mwf u0 = new mwf(this, (byte) 2);

    public vwf(Context context, c cVar) {
        this.a = context;
        this.b = cVar;
    }

    public static String A(String str) {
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

    public static ArrayList z(String[] strArr, boolean z, yjf yjfVar) {
        String[] strArr2;
        yjf yjfVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            io3 j0 = DictationAsr.j0(str);
            if (j0 != null) {
                strArr2 = j0.d(str);
            } else {
                strArr2 = new String[0];
            }
            String[] strArr3 = strArr2;
            if (strArr3.length < 2) {
                arrayList.add(null);
                yjfVar2 = yjfVar;
            } else {
                String M0 = DictationAsr.M0(j0, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < strArr3.length; i4++) {
                    arrayList2.add(xo3.S(strArr3[i4]));
                    if (!z && DictationAsr.Q(str) && strArr3[i4].equals(M0)) {
                        i3 = i4;
                    }
                }
                yjfVar2 = yjfVar;
                arrayList.add(new rwf(xo3.T(M0), arrayList2, i3, new hp2(str, strArr3, yjfVar2, i2, (byte) 13)));
            }
            yjfVar = yjfVar2;
            i = i2;
        }
        return arrayList;
    }

    public final ArrayList a() {
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        ArrayList arrayList2 = this.T;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }

    @Override
    public final void b(String str, String str2) {
        if (this.c == 2) {
            if (!str.isEmpty()) {
                this.n = str;
            }
            StringBuilder p = qp8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            qe4.b(p.toString());
            this.f = null;
            if (rei.a == this) {
                rei.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            ywf ywfVar = this.h;
            if (isEmpty) {
                if (ywfVar != null) {
                    ywfVar.m();
                }
            } else if (ywfVar != null) {
                ywfVar.setText(this.n);
                this.h.setListening(false);
            }
        }
    }

    public final void c() {
        String G0 = DictationAsr.G0();
        if (G0 != null) {
            String M = xo3.M(G0);
            ywf ywfVar = this.h;
            if (ywfVar != null) {
                ywfVar.setLanguage(M);
            }
            lwf lwfVar = this.R;
            if (lwfVar != null && this.Q) {
                this.t0 = M;
                lwfVar.setLanguage(M);
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.S;
        ArrayList arrayList2 = this.T;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    public final boolean[] e(ArrayList arrayList, float f, float f2) {
        long max;
        boolean z;
        boolean[] zArr = new boolean[arrayList.size()];
        if (this.c == 4) {
            long j = this.V;
            if (j > 0 && (f > 0.001f || f2 < 0.999f)) {
                float f3 = (float) j;
                long j2 = f * f3;
                long j3 = f2 * f3;
                int i = 0;
                long j4 = 0;
                while (i < arrayList.size()) {
                    long j5 = ((uwf) arrayList.get(i)).b;
                    if (((uwf) arrayList.get(i)).c >= 0) {
                        max = ((uwf) arrayList.get(i)).c;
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

    public final void f(boolean z) {
        pm.r(this.M);
        af2 af2Var = this.L;
        bq3 bq3Var = this.K;
        this.L = null;
        this.K = null;
        if (af2Var == null) {
            return;
        }
        if (z && bq3Var != null) {
            qe4.b("VoiceLive: field: the last words didn't come in time, sent with what was heard");
            bq3Var.c();
        }
        d();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uwf uwfVar = (uwf) obj;
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(uwfVar.a);
        }
        af2Var.a(n(0L, -1L, sb.toString()));
    }

    @Override
    public final void h(float f) {
        if (this.c == 2) {
            if (this.Q) {
                lwf lwfVar = this.R;
                if (lwfVar != null) {
                    lwfVar.setLevel(f);
                    return;
                }
                return;
            }
            ywf ywfVar = this.h;
            if (ywfVar != null) {
                ywfVar.setLevel(f);
            }
        }
    }

    @Override
    public final void i(String str) {
        m(-1, str);
    }

    public final void j(String str, boolean z) {
        boolean z2;
        ywf ywfVar;
        lwf lwfVar;
        lwf lwfVar2;
        String str2;
        String str3;
        byte b = this.c;
        if (b != 0 || this.h != null || this.R != null) {
            if (this.Q && b == 4 && this.b.c() && ("chat paused".equals(str) || "destroy".equals(str))) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.Q && this.c != 0 && !z2) {
                w0.remove(t());
            }
            if (this.c != 0) {
                StringBuilder p = qp8.p("VoiceLive: dispose (", str, ") state=");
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
                c50.q(this.y, p);
            }
            this.c = (byte) 0;
            this.N = null;
            pm.r(this.d0);
            bq3 bq3Var = this.b0;
            if (bq3Var != null) {
                bq3Var.c();
                this.b0 = null;
            }
            k(true);
            if (z2) {
                if (this.b0 == null) {
                    d();
                }
                swf swfVar = new swf();
                ArrayList arrayList = swfVar.a;
                ArrayList arrayList2 = this.S;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    uwf uwfVar = (uwf) obj;
                    uwf uwfVar2 = new uwf(uwfVar.a, uwfVar.b);
                    uwfVar2.c = uwfVar.c;
                    arrayList.add(uwfVar2);
                }
                ArrayList arrayList3 = this.T;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    uwf uwfVar3 = (uwf) obj2;
                    uwf uwfVar4 = new uwf(uwfVar3.a, uwfVar3.b);
                    uwfVar4.c = uwfVar3.c;
                    arrayList.add(uwfVar4);
                }
                swfVar.b = this.V;
                swfVar.c = this.W;
                swfVar.d = this.X;
                swfVar.e = this.m0;
                swfVar.g = this.n0;
                swfVar.f = this.o0;
                swfVar.h = this.p0;
                swfVar.i = this.t0;
                w0.put(t(), swfVar);
                StringBuilder sb = new StringBuilder("VoiceLive: field: kept for the chat (");
                sb.append(arrayList.size());
                sb.append(" words");
                if (this.m0 != null) {
                    str2 = ", styled / edited";
                } else {
                    str2 = "";
                }
                sb.append(str2);
                sb.append(")");
                qe4.b(sb.toString());
            }
            this.m0 = null;
            this.o0 = null;
            this.q0 = false;
            if (!z || (lwfVar2 = this.R) == null || !lwfVar2.T) {
                this.b.g(Float.NaN, 0.0f);
            }
            if (z && (lwfVar = this.R) != null && lwfVar.T) {
                lwfVar.T = false;
                lwfVar.h0 = -1;
                lwfVar.invalidate();
            }
            pm.r(this.O);
            DictationAsr.t0(this.u0);
            pm.r(this.s0);
            pm.r(this.r0);
            if (rei.a == this) {
                rei.a = null;
            }
            bq3 bq3Var2 = this.f;
            if (bq3Var2 != null) {
                bq3Var2.c();
                this.f = null;
            }
            oo3 oo3Var = this.d;
            if (oo3Var != null) {
                oo3Var.d();
                this.d = null;
            }
            this.e = null;
            if (z && (ywfVar = this.h) != null) {
                ywfVar.m();
            }
        }
    }

    public final void k(boolean z) {
        String obj;
        n7 n7Var = this.e0;
        if (n7Var == null) {
            return;
        }
        this.e0 = null;
        if (n7Var.getText() == null) {
            obj = this.n;
        } else {
            obj = n7Var.getText().toString();
        }
        this.n = obj;
        this.m0 = obj.trim();
        this.n0 = a().size();
        if (z && this.R != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.n);
            this.R.E(arrayList, null, false);
        }
        if (n7Var.hasFocus()) {
            pm.x1(n7Var);
        }
        pm.F2(n7Var);
    }

    public final void l(Object obj) {
        String str;
        if (obj != null && !this.q0 && this.R != null) {
            boolean z = false;
            if (this.e0 != null) {
                k(false);
            }
            String str2 = this.o0;
            if (str2 == null) {
                str2 = this.n.trim();
                this.o0 = str2;
                if (this.m0 != null) {
                    z = true;
                }
                this.p0 = z;
            }
            if (!str2.isEmpty()) {
                this.q0 = true;
                this.R.setBusy(true);
                StringBuilder sb = new StringBuilder("VoiceLive: field: style ");
                c cVar = this.b;
                cVar.getClass();
                if (obj instanceof rn3) {
                    str = ((rn3) obj).a();
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(" in place on ");
                sb.append(str2.length());
                sb.append(" chars");
                qe4.b(sb.toString());
                cVar.f(obj, str2, new c14(this, SystemClock.uptimeMillis(), (byte) 3));
            }
        }
    }

    @Override
    public final void m(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            ywf ywfVar = this.h;
            if (ywfVar != null) {
                ywfVar.t(i, str);
            }
        }
    }

    public final twf n(long j, long j2, String str) {
        String trim;
        int length;
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        String str2 = trim;
        int[] iArr = null;
        if (str2.isEmpty() || str2.length() > 8192) {
            return null;
        }
        try {
            iArr = w(Math.max(0L, j), j2, str2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("VoiceLive: field: the voice goes with its text (");
        sb.append(str2.length());
        sb.append(" chars, ");
        if (iArr == null) {
            length = 0;
        } else {
            length = iArr.length / 2;
        }
        sb.append(length);
        sb.append(" timestamps)");
        qe4.b(sb.toString());
        return new twf(str2, iArr);
    }

    @Override
    public final void o(String str) {
        String M;
        if (str == null) {
            M = null;
        } else {
            M = xo3.M(str);
        }
        ywf ywfVar = this.h;
        if (ywfVar != null && this.c == 2) {
            ywfVar.setLanguage(M);
        }
        lwf lwfVar = this.R;
        if (lwfVar != null && this.Q && this.c == 2) {
            this.t0 = M;
            lwfVar.setLanguage(M);
        }
    }

    public final void p(int i, ByteBuffer byteBuffer) {
        oo3 oo3Var = this.d;
        cre creVar = this.e;
        if (oo3Var != null && creVar != null) {
            this.H = (char) 48000;
            this.I = (byte) 2;
            this.y++;
            this.w += i;
            int c = creVar.c(i, byteBuffer);
            if (creVar.b <= 0) {
                if (!this.J) {
                    this.J = true;
                    qe4.l("VoiceLive: recorder rate 48000 Hz isn't a multiple of 16 kHz: no transcript");
                }
            } else if (c > 0) {
                this.x += c;
                byte[] bArr = (byte[]) creVar.g;
                if (c > 0) {
                    synchronized (oo3Var.a) {
                        if (oo3Var.d) {
                            return;
                        }
                        oo3Var.a(c, bArr);
                        int i2 = c / 2;
                        for (int i3 = 0; i3 < i2; i3++) {
                            int i4 = i3 << 1;
                            double d = (short) ((bArr[i4] & 255) | (bArr[i4 + 1] << 8));
                            oo3Var.h = (d * d) + oo3Var.h;
                        }
                        int i5 = oo3Var.i + i2;
                        oo3Var.i = i5;
                        if (i5 >= 1600) {
                            double sqrt = Math.sqrt(oo3Var.h / Math.max(1, i5));
                            oo3Var.h = 0.0d;
                            oo3Var.i = 0;
                            wp3 wp3Var = oo3Var.g;
                            if (wp3Var != null) {
                                wp3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void q(bq3 bq3Var, String str, int i) {
        if (bq3Var != null && bq3Var == this.K) {
            y(bq3Var, str);
        } else if (bq3Var == this.f || bq3Var == this.b0) {
            if (!this.Q) {
                m(i, str);
                return;
            }
            byte b = this.c;
            if (b != 2 && b != 4) {
                return;
            }
            y(bq3Var, str);
            r();
        }
    }

    public final void r() {
        int i;
        ArrayList a = a();
        n7 n7Var = this.e0;
        int i2 = 0;
        if (n7Var != null) {
            Editable text = n7Var.getText();
            if (text != null) {
                int i3 = this.g0;
                String str = "";
                if (i3 < 0 || this.i0.length() + i3 != text.length() || !text.toString().substring(this.g0).equals(this.i0)) {
                    this.f0 = Math.min(this.j0, a.size());
                    this.g0 = text.length();
                    this.i0 = "";
                }
                if (this.f0 > a.size()) {
                    this.f0 = a.size();
                }
                this.j0 = a.size();
                StringBuilder sb = new StringBuilder();
                for (int i4 = this.f0; i4 < a.size(); i4++) {
                    if (sb.length() > 0) {
                        sb.append(' ');
                    }
                    sb.append(((uwf) a.get(i4)).a);
                }
                if (sb.length() != 0 || !this.i0.isEmpty()) {
                    if (sb.length() > 0 && (i = this.g0) > 0 && !Character.isWhitespace(text.charAt(i - 1))) {
                        i2 = 1;
                    }
                    if (sb.length() != 0) {
                        if (i2 != 0) {
                            str = " ";
                        }
                        str = str + ((Object) sb);
                    }
                    if (!str.equals(this.i0)) {
                        text.replace(this.g0, text.length(), str);
                        this.i0 = str;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = null;
        if (this.m0 != null) {
            if (this.n0 > a.size()) {
                this.n0 = a.size();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.m0);
            StringBuilder sb2 = new StringBuilder(this.m0);
            for (int i5 = this.n0; i5 < a.size(); i5++) {
                arrayList.add(((uwf) a.get(i5)).a);
                sb2.append(' ');
                sb2.append(((uwf) a.get(i5)).a);
            }
            this.n = sb2.toString();
            lwf lwfVar = this.R;
            if (lwfVar != null) {
                lwfVar.E(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] e = e(a, this.W, this.X);
        if (this.a0) {
            zArr = e(a, this.Y, this.Z);
        }
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(a.size());
        boolean[] zArr2 = new boolean[a.size()];
        int i6 = 0;
        while (i2 < a.size()) {
            if (zArr == null || !zArr[i2] || !e[i2]) {
                arrayList2.add(((uwf) a.get(i2)).a);
                int i7 = i6 + 1;
                zArr2[i6] = e[i2];
                if (!e[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((uwf) a.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        lwf lwfVar2 = this.R;
        if (lwfVar2 != null) {
            lwfVar2.E(arrayList2, Arrays.copyOf(zArr2, i6), this.a0);
        }
    }

    public final void s() {
        int i;
        c cVar = this.b;
        cqa cqaVar = cVar.a.e2;
        if (cqaVar == null) {
            return;
        }
        if (this.R == null) {
            wue wueVar = cVar.a.N4;
            ?? obj = new Object();
            obj.d = this;
            obj.c = cqaVar;
            obj.a = new int[2];
            obj.b = new int[2];
            this.R = new lwf(this.a, wueVar, obj);
        }
        View a = cVar.a();
        if (this.R.getParent() != cqaVar) {
            pm.F2(this.R);
            if (a != null && a.getParent() == cqaVar) {
                i = cqaVar.indexOfChild(a);
            } else {
                i = -1;
            }
            lwf lwfVar = this.R;
            if (i >= 0) {
                cqaVar.addView(lwfVar, i, g2i.c(-1.0f, -1));
            } else {
                cqaVar.addView(lwfVar, g2i.c(-1.0f, -1));
            }
        }
        this.R.L();
        this.R.setPaused(false);
        this.R.setListening(true);
        r();
        this.R.G();
        qe4.b("VoiceLive: field shown");
    }

    public final String t() {
        StringBuilder sb = new StringBuilder();
        c cVar = this.b;
        sb.append(cVar.a.U);
        sb.append(":");
        sb.append(cVar.a.I3);
        return sb.toString();
    }

    public final void u() {
        String[] strArr;
        if (DictationAsr.Y()) {
            strArr = xo3.O0;
        } else {
            strArr = null;
        }
        this.P = strArr;
        ywf ywfVar = this.h;
        if (ywfVar != null) {
            ywfVar.setDetected(strArr);
        }
        lwf lwfVar = this.R;
        if (lwfVar != null) {
            lwfVar.setDetected(this.P);
        }
        xc9 xc9Var = new xc9(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        bq3 bq3Var = new bq3(this.a, chatActivityEnterView.U, chatActivityEnterView.I3, false, xc9Var);
        xc9Var.b = bq3Var;
        this.f = bq3Var;
        bq3Var.B = this.d;
        bq3Var.o();
    }

    public final void v() {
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
            if (b2 == 0 && gg7.g1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                swf swfVar = (swf) w0.get(t());
                if (swfVar != null) {
                    pwf pwfVar = this.s0;
                    pwf pwfVar2 = this.d0;
                    float[] fArr = this.c0;
                    this.Q = true;
                    ArrayList arrayList = this.S;
                    arrayList.clear();
                    ArrayList arrayList2 = swfVar.a;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        boolean z5 = z4;
                        uwf uwfVar = (uwf) obj;
                        uwf uwfVar2 = new uwf(uwfVar.a, uwfVar.b);
                        uwfVar2.c = uwfVar.c;
                        arrayList.add(uwfVar2);
                        z4 = z5;
                    }
                    boolean z6 = z4;
                    long j4 = 0;
                    this.T.clear();
                    this.V = swfVar.b;
                    this.m0 = swfVar.e;
                    this.n0 = Math.min(swfVar.g, arrayList.size());
                    this.o0 = swfVar.f;
                    this.p0 = swfVar.h;
                    this.t0 = swfVar.i;
                    this.c = (byte) 4;
                    this.W = 0.0f;
                    this.X = 1.0f;
                    this.a0 = false;
                    if (swfVar.c <= 0.001f && swfVar.d >= 0.999f) {
                        objArr = null;
                    } else {
                        objArr = z6 ? 1 : 0;
                    }
                    if (this.b.b(fArr) && (fArr[0] > 0.001f || fArr[z6 ? 1 : 0] < 0.999f)) {
                        objArr2 = z6 ? 1 : 0;
                    } else {
                        objArr2 = null;
                    }
                    if (objArr != null && objArr2 == null && this.V > 0) {
                        float f7 = swfVar.c;
                        this.W = f7;
                        float f8 = swfVar.d;
                        this.X = f8;
                        boolean[] e = e(arrayList, f7, f8);
                        float f9 = this.W;
                        float f10 = (float) this.V;
                        long j5 = f9 * f10;
                        long j6 = this.X * f10;
                        ArrayList arrayList3 = new ArrayList();
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            if (e[i5]) {
                                j3 = j6;
                            } else {
                                uwf uwfVar3 = (uwf) arrayList.get(i5);
                                j3 = j6;
                                long j7 = j4;
                                uwfVar3.b = Math.max(j7, uwfVar3.b - j5);
                                long j8 = uwfVar3.c;
                                if (j8 >= j7) {
                                    uwfVar3.c = Math.max(j7, j8 - j5);
                                }
                                arrayList3.add(uwfVar3);
                            }
                            i5++;
                            j6 = j3;
                            j4 = 0;
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList3);
                        this.V = Math.max(0L, j6 - j5);
                        this.W = 0.0f;
                        this.X = 1.0f;
                    } else if (objArr2 != null) {
                        this.W = fArr[0];
                        this.X = fArr[z6 ? 1 : 0];
                    }
                    qe4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.V + " ms)");
                    s();
                    lwf lwfVar = this.R;
                    if (lwfVar != null) {
                        lwfVar.setListening(false);
                        this.R.setPaused(z6);
                        lwf lwfVar2 = this.R;
                        if (this.o0 != null) {
                            z3 = true;
                        }
                        lwfVar2.setRevertShown(z3);
                        lwf lwfVar3 = this.R;
                        r7g r7gVar = lwfVar3.a;
                        lwfVar3.G();
                        lwfVar3.b0 = 1.0f;
                        boolean z7 = lwfVar3.V;
                        if (z7) {
                            f4 = 1.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        lwfVar3.c0 = f4;
                        if (z7 && r7gVar.h()) {
                            f5 = 1.0f;
                        } else {
                            f5 = 0.0f;
                        }
                        lwfVar3.W0 = f5;
                        r7gVar.getClass();
                        if (gg7.g1().getBoolean("voice_field_save_text", true)) {
                            f6 = 1.0f;
                        } else {
                            f6 = 0.0f;
                        }
                        lwfVar3.X0 = f6;
                        lwfVar3.d0 = 0.0f;
                        lwfVar3.H0 = -1.0f;
                        lwfVar3.invalidate();
                        this.R.setLanguage(this.t0);
                        c();
                    }
                    r();
                    pm.r(pwfVar2);
                    pm.i3(pwfVar2, 50L);
                    pm.r(pwfVar);
                    pm.i3(pwfVar, 250L);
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
                    pm.r(this.d0);
                    bq3 bq3Var = this.b0;
                    if (bq3Var != null) {
                        this.b0 = null;
                        bq3Var.c();
                        d();
                    }
                    d();
                    float f11 = this.W;
                    long j9 = this.V;
                    float f12 = (float) j9;
                    long j10 = f11 * f12;
                    float f13 = this.X;
                    long j11 = f12 * f13;
                    if (j9 > 0 && (f11 > 0.001f || f13 < f)) {
                        boolean[] e2 = e(this.S, f11, f13);
                        ArrayList arrayList4 = new ArrayList();
                        int i6 = 0;
                        while (i6 < this.S.size()) {
                            if (e2[i6]) {
                                j2 = j11;
                            } else {
                                uwf uwfVar4 = (uwf) this.S.get(i6);
                                j2 = j11;
                                uwfVar4.b = Math.max(0L, uwfVar4.b - j10);
                                long j12 = uwfVar4.c;
                                if (j12 >= 0) {
                                    uwfVar4.c = Math.max(0L, j12 - j10);
                                }
                                arrayList4.add(uwfVar4);
                            }
                            i6++;
                            j11 = j2;
                        }
                        long j13 = j11;
                        this.S.clear();
                        this.S.addAll(arrayList4);
                        this.U = Math.max(0L, j13 - j10);
                        StringBuilder o = qp8.o(j10, "VoiceLive: field: resumed after a trim ", "..");
                        o.append(j13);
                        o.append(" ms, ");
                        o.append(this.S.size());
                        o.append(" words kept");
                        qe4.b(o.toString());
                    } else {
                        this.U = j9;
                        qe4.b("VoiceLive: field: resumed at " + this.U + " ms");
                    }
                    this.W = 0.0f;
                    this.X = 1.0f;
                    this.a0 = false;
                    if (this.m0 != null) {
                        this.n0 = this.S.size();
                    }
                    if (this.e0 != null) {
                        int size2 = this.S.size();
                        this.j0 = size2;
                        this.f0 = size2;
                        this.g0 = this.e0.length();
                        this.i0 = "";
                    }
                    this.d = new oo3();
                    this.e = new cre((byte) 1);
                    rei.a = this;
                    this.c = (byte) 2;
                    u();
                    lwf lwfVar4 = this.R;
                    if (lwfVar4 != null) {
                        lwfVar4.setPaused(false);
                        this.R.setListening(true);
                    }
                    c();
                    DictationAsr.t0(this.u0);
                    DictationAsr.p(this.u0);
                    x();
                    r();
                    pm.r(this.s0);
                    pm.i3(this.s0, 250L);
                    return;
                } else if (!this.b.c()) {
                    j("draft gone", true);
                    return;
                } else {
                    return;
                }
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!qei.a()) {
                if (this.c != 0) {
                    j("unavailable", true);
                }
            } else if (!this.b.d()) {
                if (this.Q && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.x().J() || cVar2.a.T3 != null) && this.b.c()) {
                        pwf pwfVar3 = this.d0;
                        this.c = (byte) 4;
                        pm.r(this.r0);
                        oo3 oo3Var = this.d;
                        if (oo3Var != null) {
                            j = oo3Var.c() / 32;
                        } else {
                            j = 0;
                        }
                        this.V = this.U + j;
                        if (rei.a == this) {
                            rei.a = null;
                        }
                        bq3 bq3Var2 = this.f;
                        if (bq3Var2 != null) {
                            this.b0 = bq3Var2;
                            this.f = null;
                            oo3 oo3Var2 = this.d;
                            if (oo3Var2 != null) {
                                oo3Var2.d();
                            }
                            this.b0.p();
                        } else {
                            d();
                        }
                        this.d = null;
                        this.e = null;
                        this.W = 0.0f;
                        this.X = 1.0f;
                        this.a0 = false;
                        qe4.b("VoiceLive: field: paused at " + this.V + " ms, " + (this.T.size() + this.S.size()) + " words");
                        lwf lwfVar5 = this.R;
                        if (lwfVar5 != null) {
                            lwfVar5.setListening(false);
                            this.R.setPaused(true);
                        }
                        r();
                        pm.r(pwfVar3);
                        pm.i3(pwfVar3, 50L);
                        return;
                    }
                }
                if (this.c != 0) {
                    j("not recording", true);
                }
            } else {
                byte b5 = 1;
                if (this.c == 0) {
                    if (!v0) {
                        v0 = true;
                        StringBuilder sb = new StringBuilder("VoiceLive: resampler self-test (expect 1000Hz≈0dB, 12000Hz<-50dB): ");
                        StringBuilder sb2 = new StringBuilder();
                        int[] iArr = {1000, 12000};
                        int i7 = 0;
                        while (i7 < b4) {
                            int i8 = iArr[i7];
                            cre creVar = new cre((byte) 1);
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
                            int c = creVar.c(19200, allocate);
                            byte[] bArr = (byte[]) creVar.g;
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
                        qe4.b(sb.toString());
                    } else {
                        b = 2;
                    }
                    this.d = new oo3();
                    this.e = new cre((byte) 1);
                    this.x = 0L;
                    this.w = 0L;
                    this.y = 0;
                    this.H = (char) 0;
                    this.I = (byte) 0;
                    this.J = false;
                    this.n = "";
                    if (this.L != null) {
                        f(true);
                    }
                    this.Q = gg7.g1().getBoolean("design_voice_live_field", true);
                    this.S.clear();
                    this.T.clear();
                    this.U = 0L;
                    this.W = 0.0f;
                    this.X = 1.0f;
                    this.a0 = false;
                    this.r = SystemClock.elapsedRealtime();
                    b5 = 1;
                    this.c = (byte) 1;
                    rei.a = this;
                    pm.r(this.s0);
                    pm.i3(this.s0, 250L);
                    qe4.b("VoiceLive: buffering: recorder tap on");
                } else {
                    b = 2;
                }
                if (this.c == b5) {
                    ChatActivityEnterView chatActivityEnterView2 = this.b.a;
                    if (chatActivityEnterView2.c1() || (chatActivityEnterView2.x3 && chatActivityEnterView2.W0())) {
                        this.c = b;
                        this.t0 = null;
                        this.s = SystemClock.elapsedRealtime();
                        StringBuilder sb3 = new StringBuilder("VoiceLive: locked → live: buffered ");
                        sb3.append((this.d.c() * 1000) / 32000);
                        sb3.append(" ms, chunks=");
                        sb3.append(this.y);
                        sb3.append(" rate=");
                        sb3.append((int) this.H);
                        sb3.append(" source=");
                        if (this.I == 2) {
                            str = "AudioRecorderV2";
                        } else {
                            str = "none";
                        }
                        sb3.append(str);
                        sb3.append(" (");
                        sb3.append(this.s - this.r);
                        sb3.append(" ms since start)");
                        qe4.b(sb3.toString());
                        u();
                        if (this.Q) {
                            s();
                        } else {
                            c cVar3 = this.b;
                            cqa cqaVar = cVar3.a.e2;
                            if (cqaVar != null) {
                                if (this.h == null) {
                                    this.h = new ywf(this.a, cVar3.a.N4, this);
                                }
                                View a = cVar3.a();
                                if (a != null && a.getParent() == cqaVar) {
                                    i = cqaVar.indexOfChild(a);
                                } else {
                                    i = -1;
                                }
                                if (this.h.getParent() != cqaVar || (i >= 0 && cqaVar.indexOfChild(this.h) != i - 1)) {
                                    pm.F2(this.h);
                                    if (a != null && a.getParent() == cqaVar) {
                                        i2 = cqaVar.indexOfChild(a);
                                    } else {
                                        i2 = -1;
                                    }
                                    ywf ywfVar = this.h;
                                    if (i2 >= 0) {
                                        cqaVar.addView(ywfVar, i2, g2i.e(-1, -1, 80));
                                    } else {
                                        cqaVar.addView(ywfVar, g2i.e(-1, -1, 80));
                                        qe4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                                    }
                                }
                                ywf ywfVar2 = this.h;
                                ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                                int i14 = ave.Je;
                                float f14 = ChatActivityEnterView.s9;
                                ywfVar2.setAccent(chatActivityEnterView3.M0(i14) | (-16777216));
                                ywf ywfVar3 = this.h;
                                TextPaint textPaint = ywfVar3.d;
                                TextPaint textPaint2 = ywfVar3.c;
                                int i15 = ave.X5;
                                wue wueVar = ywfVar3.b;
                                if (pm.B(ave.u0(i15, wueVar)) < 0.5f) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                ywfVar3.m0 = z;
                                int u0 = ave.u0(ave.A6, wueVar) | (-16777216);
                                ywfVar3.n0 = u0;
                                textPaint2.setColor(u0);
                                int i16 = ywfVar3.n0;
                                ywf.e2 = i16;
                                boolean z8 = ywfVar3.m0;
                                int i17 = ywfVar3.o0;
                                if (z8) {
                                    f2 = en2.f(0.12f, i17, -1);
                                } else {
                                    f2 = en2.f(0.32f, i17, i16);
                                }
                                ywf.d2 = f2;
                                ywf.f2 = pm.M(7.0f);
                                int i18 = ywfVar3.n0;
                                if (ywfVar3.m0) {
                                    f3 = 0.42f;
                                } else {
                                    f3 = 0.36f;
                                }
                                textPaint.setColor(ave.q1(f3, i18));
                                if (Build.VERSION.SDK_INT >= 31 && oia.o() != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                ywfVar3.p0 = z2;
                                ywfVar3.r = 0;
                                Paint paint = ywfVar3.s;
                                if (ywfVar3.m0) {
                                    i3 = 0;
                                } else {
                                    i3 = 335544320;
                                }
                                paint.setColor(i3);
                                ywfVar3.q0 = "";
                                ywfVar3.E1 = -1;
                                ywfVar3.r0 = null;
                                ywfVar3.u0.clear();
                                ywfVar3.a1 = true;
                                ywfVar3.J0 = 0.0f;
                                ywfVar3.I0 = 0.0f;
                                ywfVar3.K0 = 0.0f;
                                ywfVar3.L0 = 0.0f;
                                ywfVar3.N0 = -1.0f;
                                ywfVar3.M0 = -1.0f;
                                ywfVar3.P0 = -1.0f;
                                ywfVar3.R0 = false;
                                ywfVar3.setStyleIcon(null);
                                ywfVar3.S0 = false;
                                ywfVar3.V0 = false;
                                ywfVar3.D1 = null;
                                ywfVar3.V1 = false;
                                ywfVar3.F1 = false;
                                ywfVar3.J1 = null;
                                ywfVar3.K1.clear();
                                textPaint2.setShader(null);
                                ywfVar3.Y0 = 0L;
                                ywfVar3.Z0 = 0.0f;
                                ywfVar3.G0 = true;
                                ywfVar3.d1 = 0.0f;
                                ywfVar3.e1 = 0.0f;
                                ywfVar3.f1 = true;
                                ywfVar3.g1 = 1.0f;
                                ywfVar3.h1 = 0.0f;
                                ywfVar3.r1 = -1;
                                Arrays.fill(ywfVar3.s1, 0.0f);
                                ywfVar3.T = null;
                                ywfVar3.U = 0.0f;
                                ywfVar3.V = 0.0f;
                                ywfVar3.e0 = false;
                                ywfVar3.W.setEmpty();
                                ywfVar3.Q = null;
                                yy yyVar = ywfVar3.R;
                                if (yyVar == null) {
                                    yyVar = new yy(ywfVar3, textPaint.getTextSize());
                                    ywfVar3.R = yyVar;
                                }
                                yyVar.i(ywfVar3.O, false);
                                ywfVar3.v0 = true;
                                ywfVar3.x0 = SystemClock.uptimeMillis();
                                ywfVar3.z0 = 0L;
                                ywfVar3.l0 = 0L;
                                ywfVar3.setVisibility(0);
                                ywfVar3.invalidate();
                                qe4.b("VoiceLive: overlay shown at index " + cqaVar.indexOfChild(this.h) + "/" + cqaVar.getChildCount());
                            }
                        }
                        ywf ywfVar4 = this.h;
                        if (ywfVar4 != null) {
                            ywfVar4.setDetected(this.P);
                        }
                        lwf lwfVar6 = this.R;
                        if (lwfVar6 != null) {
                            lwfVar6.setDetected(this.P);
                        }
                        lwf lwfVar7 = this.R;
                        if (lwfVar7 != null && this.Q && (str2 = this.t0) != null) {
                            lwfVar7.setLanguage(str2);
                        }
                        c();
                        DictationAsr.t0(this.u0);
                        DictationAsr.p(this.u0);
                        x();
                        pm.i3(this.r0, 1500L);
                    }
                }
            }
        }
    }

    public final int[] w(long j, long j2, String str) {
        int max;
        ArrayList a = a();
        boolean[] e = e(a, this.W, this.X);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j3 = 0;
        for (int i = 0; i < a.size(); i++) {
            uwf uwfVar = (uwf) a.get(i);
            long j4 = uwfVar.c;
            if (j4 < 0) {
                j4 = Math.max(j3, uwfVar.b - 900);
            }
            j3 = uwfVar.b;
            if (!e[i]) {
                arrayList.add(A(uwfVar.a));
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
                arrayList3.add(A(str.substring(i2, i3)));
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

    public final void x() {
        long[] jArr = new long[2];
        String str = null;
        if (DictationAsr.h0(jArr)) {
            str = rf6.a0(null, null, 2131744744, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d))));
        }
        ywf ywfVar = this.h;
        if (ywfVar != null) {
            ywfVar.setPlaceholder(str);
        }
        lwf lwfVar = this.R;
        if (lwfVar != null && this.Q) {
            lwfVar.setPlaceholder(str);
        }
    }

    public final void y(defpackage.bq3 r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vwf.y(bq3, java.lang.String):void");
    }

    @Override
    public final void g(String[] strArr, float[] fArr, int i) {
    }
}
