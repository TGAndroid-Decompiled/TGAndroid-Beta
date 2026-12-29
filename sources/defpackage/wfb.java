package defpackage;

import android.content.Intent;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Stories.recorder.StoryUploadingService;
public final class wfb implements ax7 {
    public long H;
    public dc7 I;
    public ydf J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final long N;
    public dc7 O;
    public utb P;
    public final xfb Q;
    public final boolean b;
    public final fib c;
    public boolean d;
    public String e;
    public final String f;
    public float h;
    public float n;
    public float r;
    public boolean s;
    public boolean w;
    public int x;
    public long y = -1;
    public final long a = Utilities.b.nextLong();

    public wfb(xfb xfbVar, fib fibVar) {
        this.Q = xfbVar;
        this.c = fibVar;
        this.b = fibVar.g;
        File file = fibVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = fibVar.w;
        this.L = z;
        this.M = z;
        long j = fibVar.J0;
        if (j != 0) {
            this.N = j;
        } else if (fibVar.g) {
            this.N = fibVar.e;
        } else {
            g8c g8cVar = fibVar.v0;
            if (g8cVar != null && !(g8cVar instanceof p8c)) {
                this.N = gj3.m(g8cVar);
            } else {
                this.N = t9f.h(xfbVar.a).n;
            }
        }
    }

    public final void a() {
        xfb xfbVar = this.Q;
        int i = xfbVar.a;
        boolean z = this.M;
        fib fibVar = this.c;
        if (z) {
            xfbVar.w.b(fibVar);
            ((ArrayList) xfbVar.b.f(this.N)).remove(this);
        }
        this.w = true;
        if (fibVar.D()) {
            MediaController.x().c(this.I);
        }
        pg4.I(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        ft0 ft0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        ft0 ft0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        xfb xfbVar = this.Q;
        int i = xfbVar.a;
        ex7.f(i).n(this, ex7.W1);
        ex7.f(i).n(this, ex7.X1);
        ex7.f(i).n(this, ex7.Y1);
        ex7.f(i).n(this, ex7.e2);
        ex7.f(i).n(this, ex7.c2);
        ex7.f(i).n(this, ex7.d2);
        boolean z = this.M;
        long j = this.N;
        if (!z && (arrayList = (ArrayList) xfbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) xfbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                xfbVar.d = 0;
            } else {
                xfbVar.d++;
            }
        }
        boolean z2 = this.b;
        fib fibVar = this.c;
        if (z2 && (hashMap = (HashMap) xfbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(fibVar.f));
        }
        if (this.P != null) {
            pfb z3 = xfbVar.z(4, -1, this.N, false);
            if (fibVar != null && fibVar.g) {
                if (z3 instanceof jfb) {
                    ((jfb) z3).G(fibVar.L0, this.P);
                }
                String str = fibVar.K0;
                TLRPC.InputMedia inputMedia = fibVar.L0;
                utb utbVar = this.P;
                LongSparseArray longSparseArray5 = ft0.J;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    jfb jfbVar = (jfb) longSparseArray4.get(j);
                    int i2 = jfbVar.c;
                    ArrayList arrayList3 = jfbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(jfbVar.E, str)) {
                            jfbVar.G(inputMedia, utbVar);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            mfb mfbVar = jfbVar.q;
                            nm.r(mfbVar);
                            nm.h3(mfbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ft0.I;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (ft0Var2 = (ft0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = ft0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        jfb jfbVar2 = (jfb) arrayList4.get(i3);
                        if (jfbVar2.c == i && TextUtils.equals(jfbVar2.E, str)) {
                            jfbVar2.G(inputMedia, utbVar);
                        }
                    }
                }
            } else {
                if (z3 instanceof jfb) {
                    ((jfb) z3).I(this.P);
                }
                String str2 = fibVar.K0;
                utb utbVar2 = this.P;
                LongSparseArray longSparseArray7 = ft0.J;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    jfb jfbVar3 = (jfb) longSparseArray2.get(j);
                    int i4 = jfbVar3.c;
                    ArrayList arrayList5 = jfbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(jfbVar3.E, str2)) {
                            jfbVar3.I(utbVar2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            mfb mfbVar2 = jfbVar3.q;
                            nm.r(mfbVar2);
                            nm.h3(mfbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ft0.I;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (ft0Var = (ft0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = ft0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        jfb jfbVar4 = (jfb) arrayList6.get(i5);
                        if (jfbVar4.c == i && TextUtils.equals(jfbVar4.E, str2)) {
                            jfbVar4.I(utbVar2);
                        }
                    }
                }
            }
            this.P = null;
        }
        ex7.f(i).k(ex7.E5, new Object[0]);
        if (fibVar != null && !fibVar.h && !this.d) {
            fibVar.i(false);
            this.d = true;
        }
        ex7.e().k(ex7.K5, this.e);
    }

    public final void c(defpackage.g6c r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wfb.c(g6c):void");
    }

    public final void d() {
        fib fibVar = this.c;
        boolean z = false;
        if (fibVar.b0) {
            ?? tLObject = new TLObject();
            TLRPC.Document document = this.c.c0;
            int i = mk7.A5;
            z5c z5cVar = new z5c((byte) 0);
            z5cVar.id = document.id;
            z5cVar.access_hash = document.access_hash;
            z5cVar.file_reference = document.file_reference;
            tLObject.doc = z5cVar;
            c(tLObject);
        } else if ((fibVar.g || (fibVar.n && fibVar.t != null)) && !fibVar.j && fibVar.o0 == null) {
            c(null);
            return;
        }
        vjb vjbVar = this.c.E0;
        if (vjbVar != null && vjbVar.a == 1) {
            z = true;
        }
        this.K = z;
        ex7.f(this.Q.a).a(this, ex7.W1);
        ex7.f(this.Q.a).a(this, ex7.X1);
        ex7.f(this.Q.a).a(this, ex7.Y1);
        ex7.f(this.Q.a).a(this, ex7.e2);
        ex7.f(this.Q.a).a(this, ex7.c2);
        ex7.f(this.Q.a).a(this, ex7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = fib.w(this.Q.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.I = new dc7(this.Q.a, tL_message, null, false, false);
            this.c.s(new vfb(this, (byte) 1));
        } else {
            File w = fib.w(this.Q.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new ufb(this, w, (byte) 2));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.Q.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xfb xfbVar = this.Q;
        int i3 = xfbVar.a;
        if (i == ex7.c2) {
            if (objArr[0] == this.I) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = ex7.d2;
        int i5 = ex7.J5;
        if (i == i4) {
            if (objArr[0] == this.I) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                ex7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.H) >= 1000.0f) {
                    this.y = longValue;
                }
                pg4.I(i3).p(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == ex7.e2) {
            if (objArr[0] == this.I) {
                if (!this.b) {
                    fib fibVar = this.c;
                    fibVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    fibVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.M = true;
                    this.L = true;
                    xfbVar.w.d(fibVar);
                }
                b();
            }
        } else if (i == ex7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((g6c) objArr[1]);
            }
        } else if (i == ex7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                ex7.e().k(ex7.Y4, 1, fj6.M0(2131743868, null));
                b();
            }
        } else if (i == ex7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            ex7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        fib fibVar = this.c;
        fibVar.getClass();
        pg4 I = pg4.I(this.Q.a);
        String str = this.e;
        boolean z = !fibVar.K;
        long j = 0;
        if (this.s) {
            ydf ydfVar = this.J;
            if (ydfVar != null) {
                j = ydfVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (fibVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        I.j0(str, false, z, j, i, true);
    }
}
