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
public final class xfb implements kv7 {
    public long E;
    public xa7 F;
    public qoc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public xa7 L;
    public TL_bots.botPreviewMedia M;
    public final yfb N;
    public final boolean b;
    public final whb c;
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

    public xfb(yfb yfbVar, whb whbVar) {
        this.N = yfbVar;
        this.c = whbVar;
        this.b = whbVar.g;
        File file = whbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = whbVar.w;
        this.I = z;
        this.J = z;
        long j = whbVar.J0;
        if (j != 0) {
            this.K = j;
        } else if (whbVar.g) {
            this.K = whbVar.e;
        } else {
            TLRPC.InputPeer inputPeer = whbVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.K = ri3.m(inputPeer);
            } else {
                this.K = wkc.h(yfbVar.a).n;
            }
        }
    }

    public final void a() {
        yfb yfbVar = this.N;
        int i = yfbVar.a;
        boolean z = this.J;
        whb whbVar = this.c;
        if (z) {
            yfbVar.w.b(whbVar);
            ((ArrayList) yfbVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (whbVar.D()) {
            MediaController.y().c(this.F);
        }
        uf4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        ts0 ts0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        ts0 ts0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        yfb yfbVar = this.N;
        int i = yfbVar.a;
        ov7.f(i).n(this, ov7.W1);
        ov7.f(i).n(this, ov7.X1);
        ov7.f(i).n(this, ov7.Y1);
        ov7.f(i).n(this, ov7.e2);
        ov7.f(i).n(this, ov7.c2);
        ov7.f(i).n(this, ov7.d2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) yfbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) yfbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                yfbVar.d = 0;
            } else {
                yfbVar.d++;
            }
        }
        boolean z2 = this.b;
        whb whbVar = this.c;
        if (z2 && (hashMap = (HashMap) yfbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(whbVar.f));
        }
        if (this.M != null) {
            rfb z3 = yfbVar.z(4, -1, this.K, false);
            if (whbVar != null && whbVar.g) {
                if (z3 instanceof lfb) {
                    ((lfb) z3).G(whbVar.L0, this.M);
                }
                String str = whbVar.K0;
                TLRPC.InputMedia inputMedia = whbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = ts0.G;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    lfb lfbVar = (lfb) longSparseArray4.get(j);
                    int i2 = lfbVar.c;
                    ArrayList arrayList3 = lfbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(lfbVar.E, str)) {
                            lfbVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            ofb ofbVar = lfbVar.q;
                            bm.r(ofbVar);
                            bm.f3(ofbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ts0.F;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (ts0Var2 = (ts0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = ts0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        lfb lfbVar2 = (lfb) arrayList4.get(i3);
                        if (lfbVar2.c == i && TextUtils.equals(lfbVar2.E, str)) {
                            lfbVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof lfb) {
                    ((lfb) z3).I(this.M);
                }
                String str2 = whbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = ts0.G;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    lfb lfbVar3 = (lfb) longSparseArray2.get(j);
                    int i4 = lfbVar3.c;
                    ArrayList arrayList5 = lfbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(lfbVar3.E, str2)) {
                            lfbVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            ofb ofbVar2 = lfbVar3.q;
                            bm.r(ofbVar2);
                            bm.f3(ofbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ts0.F;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (ts0Var = (ts0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = ts0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        lfb lfbVar4 = (lfb) arrayList6.get(i5);
                        if (lfbVar4.c == i && TextUtils.equals(lfbVar4.E, str2)) {
                            lfbVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        ov7.f(i).k(ov7.A5, new Object[0]);
        if (whbVar != null && !whbVar.h && !this.d) {
            whbVar.i(false);
            this.d = true;
        }
        ov7.e().k(ov7.G5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xfb.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        whb whbVar = this.c;
        if (whbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = ij7.w5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((whbVar.g || (whbVar.n && whbVar.t != null)) && !whbVar.j && whbVar.o0 == null) {
            c(null);
            return;
        }
        pjb pjbVar = this.c.E0;
        if (pjbVar != null && pjbVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        ov7.f(this.N.a).a(this, ov7.W1);
        ov7.f(this.N.a).a(this, ov7.X1);
        ov7.f(this.N.a).a(this, ov7.Y1);
        ov7.f(this.N.a).a(this, ov7.e2);
        ov7.f(this.N.a).a(this, ov7.c2);
        ov7.f(this.N.a).a(this, ov7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = whb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new xa7(this.N.a, tL_message, null, false, false);
            this.c.s(new wfb(this, (byte) 1));
        } else {
            File w = whb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new efb(this, w, (byte) 7));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yfb yfbVar = this.N;
        int i3 = yfbVar.a;
        if (i == ov7.c2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = ov7.d2;
        int i5 = ov7.F5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                ov7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.E) >= 1000.0f) {
                    this.y = longValue;
                }
                uf4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == ov7.e2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    whb whbVar = this.c;
                    whbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    whbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    yfbVar.w.d(whbVar);
                }
                b();
            }
        } else if (i == ov7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == ov7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                ov7.e().k(ov7.U4, 1, fi6.M0(2131744009, null));
                b();
            }
        } else if (i == ov7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            ov7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        whb whbVar = this.c;
        whbVar.getClass();
        uf4 H = uf4.H(this.N.a);
        String str = this.e;
        boolean z = !whbVar.K;
        long j = 0;
        if (this.s) {
            qoc qocVar = this.G;
            if (qocVar != null) {
                j = qocVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (whbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        H.i0(str, false, z, j, i, true);
    }
}
