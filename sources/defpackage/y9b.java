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
public final class y9b implements hq7 {
    public long E;
    public a77 F;
    public nic G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public a77 L;
    public TL_bots.botPreviewMedia M;
    public final z9b N;
    public final boolean b;
    public final zbb c;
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

    public y9b(z9b z9bVar, zbb zbbVar) {
        this.N = z9bVar;
        this.c = zbbVar;
        this.b = zbbVar.g;
        File file = zbbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = zbbVar.w;
        this.I = z;
        this.J = z;
        long j = zbbVar.J0;
        if (j != 0) {
            this.K = j;
        } else if (zbbVar.g) {
            this.K = zbbVar.e;
        } else {
            TLRPC.InputPeer inputPeer = zbbVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.K = ig3.m(inputPeer);
            } else {
                this.K = wec.h(z9bVar.a).n;
            }
        }
    }

    public final void a() {
        z9b z9bVar = this.N;
        int i = z9bVar.a;
        boolean z = this.J;
        zbb zbbVar = this.c;
        if (z) {
            z9bVar.w.b(zbbVar);
            ((ArrayList) z9bVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (zbbVar.D()) {
            MediaController.z().d(this.F);
        }
        zc4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        kr0 kr0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        kr0 kr0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        z9b z9bVar = this.N;
        int i = z9bVar.a;
        lq7.f(i).n(this, lq7.U1);
        lq7.f(i).n(this, lq7.V1);
        lq7.f(i).n(this, lq7.W1);
        lq7.f(i).n(this, lq7.c2);
        lq7.f(i).n(this, lq7.a2);
        lq7.f(i).n(this, lq7.b2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) z9bVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) z9bVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                z9bVar.d = 0;
            } else {
                z9bVar.d++;
            }
        }
        boolean z2 = this.b;
        zbb zbbVar = this.c;
        if (z2 && (hashMap = (HashMap) z9bVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(zbbVar.f));
        }
        if (this.M != null) {
            s9b z3 = z9bVar.z(4, -1, this.K, false);
            if (zbbVar != null && zbbVar.g) {
                if (z3 instanceof m9b) {
                    ((m9b) z3).G(zbbVar.L0, this.M);
                }
                String str = zbbVar.K0;
                TLRPC.InputMedia inputMedia = zbbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = kr0.G;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    m9b m9bVar = (m9b) longSparseArray4.get(j);
                    int i2 = m9bVar.c;
                    ArrayList arrayList3 = m9bVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(m9bVar.E, str)) {
                            m9bVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            p9b p9bVar = m9bVar.q;
                            hl.r(p9bVar);
                            hl.d3(p9bVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = kr0.F;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (kr0Var2 = (kr0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = kr0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        m9b m9bVar2 = (m9b) arrayList4.get(i3);
                        if (m9bVar2.c == i && TextUtils.equals(m9bVar2.E, str)) {
                            m9bVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof m9b) {
                    ((m9b) z3).I(this.M);
                }
                String str2 = zbbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = kr0.G;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    m9b m9bVar3 = (m9b) longSparseArray2.get(j);
                    int i4 = m9bVar3.c;
                    ArrayList arrayList5 = m9bVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(m9bVar3.E, str2)) {
                            m9bVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            p9b p9bVar2 = m9bVar3.q;
                            hl.r(p9bVar2);
                            hl.d3(p9bVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = kr0.F;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (kr0Var = (kr0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = kr0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        m9b m9bVar4 = (m9b) arrayList6.get(i5);
                        if (m9bVar4.c == i && TextUtils.equals(m9bVar4.E, str2)) {
                            m9bVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        lq7.f(i).k(lq7.y5, new Object[0]);
        if (zbbVar != null && !zbbVar.h && !this.d) {
            zbbVar.i(false);
            this.d = true;
        }
        lq7.e().k(lq7.E5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y9b.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        zbb zbbVar = this.c;
        if (zbbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = ef7.s5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((zbbVar.g || (zbbVar.n && zbbVar.t != null)) && !zbbVar.j && zbbVar.o0 == null) {
            c(null);
            return;
        }
        sdb sdbVar = this.c.E0;
        if (sdbVar != null && sdbVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        lq7.f(this.N.a).a(this, lq7.U1);
        lq7.f(this.N.a).a(this, lq7.V1);
        lq7.f(this.N.a).a(this, lq7.W1);
        lq7.f(this.N.a).a(this, lq7.c2);
        lq7.f(this.N.a).a(this, lq7.a2);
        lq7.f(this.N.a).a(this, lq7.b2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = zbb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new a77(this.N.a, tL_message, null, false, false);
            this.c.s(new x9b(this, (byte) 1));
        } else {
            File w = zbb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.c(new u0b(this, w, (byte) 15));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            ed4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z9b z9bVar = this.N;
        int i3 = z9bVar.a;
        if (i == lq7.a2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = lq7.b2;
        int i5 = lq7.D5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                lq7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.E) >= 1000.0f) {
                    this.y = longValue;
                }
                zc4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == lq7.c2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    zbb zbbVar = this.c;
                    zbbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    zbbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    z9bVar.w.d(zbbVar);
                }
                b();
            }
        } else if (i == lq7.U1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == lq7.V1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                lq7.e().k(lq7.S4, 1, xd6.M0(2131744098, null));
                b();
            }
        } else if (i == lq7.W1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            lq7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        zbb zbbVar = this.c;
        zbbVar.getClass();
        zc4 H = zc4.H(this.N.a);
        String str = this.e;
        boolean z = !zbbVar.K;
        long j = 0;
        if (this.s) {
            nic nicVar = this.G;
            if (nicVar != null) {
                j = nicVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (zbbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        H.h0(str, false, z, j, i, true);
    }
}
