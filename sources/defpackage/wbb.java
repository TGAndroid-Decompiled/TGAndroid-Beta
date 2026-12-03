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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.Stories.recorder.StoryUploadingService;
public final class wbb implements as7 {
    public long E;
    public u87 F;
    public pkc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public u87 L;
    public TL_bots.botPreviewMedia M;
    public final xbb N;
    public final boolean b;
    public final wdb c;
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

    public wbb(xbb xbbVar, wdb wdbVar) {
        this.N = xbbVar;
        this.c = wdbVar;
        this.b = wdbVar.g;
        File file = wdbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = wdbVar.w;
        this.I = z;
        this.J = z;
        long j = wdbVar.J0;
        if (j != 0) {
            this.K = j;
        } else if (wdbVar.g) {
            this.K = wdbVar.e;
        } else {
            TLRPC.InputPeer inputPeer = wdbVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.K = vh3.m(inputPeer);
            } else {
                this.K = ygc.h(xbbVar.a).n;
            }
        }
    }

    public final void a() {
        xbb xbbVar = this.N;
        int i = xbbVar.a;
        boolean z = this.J;
        wdb wdbVar = this.c;
        if (z) {
            xbbVar.w.b(wdbVar);
            ((ArrayList) xbbVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (wdbVar.D()) {
            MediaController.z().d(this.F);
        }
        qe4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        is0 is0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        is0 is0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        xbb xbbVar = this.N;
        int i = xbbVar.a;
        es7.f(i).n(this, es7.U1);
        es7.f(i).n(this, es7.V1);
        es7.f(i).n(this, es7.W1);
        es7.f(i).n(this, es7.c2);
        es7.f(i).n(this, es7.a2);
        es7.f(i).n(this, es7.b2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) xbbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) xbbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                xbbVar.d = 0;
            } else {
                xbbVar.d++;
            }
        }
        boolean z2 = this.b;
        wdb wdbVar = this.c;
        if (z2 && (hashMap = (HashMap) xbbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(wdbVar.f));
        }
        if (this.M != null) {
            qbb z3 = xbbVar.z(4, -1, this.K, false);
            if (wdbVar != null && wdbVar.g) {
                if (z3 instanceof kbb) {
                    ((kbb) z3).G(wdbVar.L0, this.M);
                }
                String str = wdbVar.K0;
                TLRPC.InputMedia inputMedia = wdbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = is0.G;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    kbb kbbVar = (kbb) longSparseArray4.get(j);
                    int i2 = kbbVar.c;
                    ArrayList arrayList3 = kbbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(kbbVar.E, str)) {
                            kbbVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            nbb nbbVar = kbbVar.q;
                            pl.r(nbbVar);
                            pl.e3(nbbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = is0.F;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (is0Var2 = (is0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = is0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        kbb kbbVar2 = (kbb) arrayList4.get(i3);
                        if (kbbVar2.c == i && TextUtils.equals(kbbVar2.E, str)) {
                            kbbVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof kbb) {
                    ((kbb) z3).I(this.M);
                }
                String str2 = wdbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = is0.G;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    kbb kbbVar3 = (kbb) longSparseArray2.get(j);
                    int i4 = kbbVar3.c;
                    ArrayList arrayList5 = kbbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(kbbVar3.E, str2)) {
                            kbbVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            nbb nbbVar2 = kbbVar3.q;
                            pl.r(nbbVar2);
                            pl.e3(nbbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = is0.F;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (is0Var = (is0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = is0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        kbb kbbVar4 = (kbb) arrayList6.get(i5);
                        if (kbbVar4.c == i && TextUtils.equals(kbbVar4.E, str2)) {
                            kbbVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        es7.f(i).k(es7.y5, new Object[0]);
        if (wdbVar != null && !wdbVar.h && !this.d) {
            wdbVar.i(false);
            this.d = true;
        }
        es7.e().k(es7.E5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wbb.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        wdb wdbVar = this.c;
        if (wdbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = ah7.u5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((wdbVar.g || (wdbVar.n && wdbVar.t != null)) && !wdbVar.j && wdbVar.o0 == null) {
            c(null);
            return;
        }
        qfb qfbVar = this.c.E0;
        if (qfbVar != null && qfbVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        es7.f(this.N.a).a(this, es7.U1);
        es7.f(this.N.a).a(this, es7.V1);
        es7.f(this.N.a).a(this, es7.W1);
        es7.f(this.N.a).a(this, es7.c2);
        es7.f(this.N.a).a(this, es7.a2);
        es7.f(this.N.a).a(this, es7.b2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = wdb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new u87(this.N.a, tL_message, null, false, false);
            this.c.s(new vbb(this, (byte) 1));
        } else {
            File w = wdb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new p2b(this, w, (byte) 16));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xbb xbbVar = this.N;
        int i3 = xbbVar.a;
        if (i == es7.a2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = es7.b2;
        int i5 = es7.D5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                es7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.E) >= 1000.0f) {
                    this.y = longValue;
                }
                qe4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == es7.c2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    wdb wdbVar = this.c;
                    wdbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    wdbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    xbbVar.w.d(wdbVar);
                }
                b();
            }
        } else if (i == es7.U1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == es7.V1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                es7.e().k(es7.S4, 1, qf6.M0(2131744089, null));
                b();
            }
        } else if (i == es7.W1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            es7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        wdb wdbVar = this.c;
        wdbVar.getClass();
        qe4 H = qe4.H(this.N.a);
        String str = this.e;
        boolean z = !wdbVar.K;
        long j = 0;
        if (this.s) {
            pkc pkcVar = this.G;
            if (pkcVar != null) {
                j = pkcVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (wdbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        H.i0(str, false, z, j, i, true);
    }
}
