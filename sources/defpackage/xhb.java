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
public final class xhb implements tw7 {
    public long E;
    public fc7 F;
    public fsc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public fc7 L;
    public TL_bots.botPreviewMedia M;
    public final yhb N;
    public final boolean b;
    public final hkb c;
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

    public xhb(yhb yhbVar, hkb hkbVar) {
        this.N = yhbVar;
        this.c = hkbVar;
        this.b = hkbVar.g;
        File file = hkbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = hkbVar.w;
        this.I = z;
        this.J = z;
        long j = hkbVar.J0;
        if (j != 0) {
            this.K = j;
        } else if (hkbVar.g) {
            this.K = hkbVar.e;
        } else {
            TLRPC.InputPeer inputPeer = hkbVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.K = qi3.m(inputPeer);
            } else {
                this.K = znc.h(yhbVar.a).n;
            }
        }
    }

    public final void a() {
        yhb yhbVar = this.N;
        int i = yhbVar.a;
        boolean z = this.J;
        hkb hkbVar = this.c;
        if (z) {
            yhbVar.w.b(hkbVar);
            ((ArrayList) yhbVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (hkbVar.D()) {
            MediaController.y().c(this.F);
        }
        uf4.I(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        ps0 ps0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        ps0 ps0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        yhb yhbVar = this.N;
        int i = yhbVar.a;
        xw7.f(i).n(this, xw7.W1);
        xw7.f(i).n(this, xw7.X1);
        xw7.f(i).n(this, xw7.Y1);
        xw7.f(i).n(this, xw7.e2);
        xw7.f(i).n(this, xw7.c2);
        xw7.f(i).n(this, xw7.d2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) yhbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) yhbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                yhbVar.d = 0;
            } else {
                yhbVar.d++;
            }
        }
        boolean z2 = this.b;
        hkb hkbVar = this.c;
        if (z2 && (hashMap = (HashMap) yhbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(hkbVar.f));
        }
        if (this.M != null) {
            rhb z3 = yhbVar.z(4, -1, this.K, false);
            if (hkbVar != null && hkbVar.g) {
                if (z3 instanceof lhb) {
                    ((lhb) z3).G(hkbVar.L0, this.M);
                }
                String str = hkbVar.K0;
                TLRPC.InputMedia inputMedia = hkbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = ps0.G;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    lhb lhbVar = (lhb) longSparseArray4.get(j);
                    int i2 = lhbVar.c;
                    ArrayList arrayList3 = lhbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(lhbVar.E, str)) {
                            lhbVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            ohb ohbVar = lhbVar.q;
                            bm.r(ohbVar);
                            bm.g3(ohbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ps0.F;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (ps0Var2 = (ps0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = ps0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        lhb lhbVar2 = (lhb) arrayList4.get(i3);
                        if (lhbVar2.c == i && TextUtils.equals(lhbVar2.E, str)) {
                            lhbVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof lhb) {
                    ((lhb) z3).I(this.M);
                }
                String str2 = hkbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = ps0.G;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    lhb lhbVar3 = (lhb) longSparseArray2.get(j);
                    int i4 = lhbVar3.c;
                    ArrayList arrayList5 = lhbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(lhbVar3.E, str2)) {
                            lhbVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            ohb ohbVar2 = lhbVar3.q;
                            bm.r(ohbVar2);
                            bm.g3(ohbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ps0.F;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (ps0Var = (ps0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = ps0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        lhb lhbVar4 = (lhb) arrayList6.get(i5);
                        if (lhbVar4.c == i && TextUtils.equals(lhbVar4.E, str2)) {
                            lhbVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        xw7.f(i).k(xw7.D5, new Object[0]);
        if (hkbVar != null && !hkbVar.h && !this.d) {
            hkbVar.i(false);
            this.d = true;
        }
        xw7.e().k(xw7.J5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xhb.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        hkb hkbVar = this.c;
        if (hkbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = pk7.w5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((hkbVar.g || (hkbVar.n && hkbVar.t != null)) && !hkbVar.j && hkbVar.o0 == null) {
            c(null);
            return;
        }
        zlb zlbVar = this.c.E0;
        if (zlbVar != null && zlbVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        xw7.f(this.N.a).a(this, xw7.W1);
        xw7.f(this.N.a).a(this, xw7.X1);
        xw7.f(this.N.a).a(this, xw7.Y1);
        xw7.f(this.N.a).a(this, xw7.e2);
        xw7.f(this.N.a).a(this, xw7.c2);
        xw7.f(this.N.a).a(this, xw7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = hkb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new fc7(this.N.a, tL_message, null, false, false);
            this.c.s(new whb(this, (byte) 1));
        } else {
            File w = hkb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new c7b(this, w, (byte) 18));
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
        yhb yhbVar = this.N;
        int i3 = yhbVar.a;
        if (i == xw7.c2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = xw7.d2;
        int i5 = xw7.I5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                xw7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.E) >= 1000.0f) {
                    this.y = longValue;
                }
                uf4.I(i3).p(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == xw7.e2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    hkb hkbVar = this.c;
                    hkbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    hkbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    yhbVar.w.d(hkbVar);
                }
                b();
            }
        } else if (i == xw7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == xw7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                xw7.e().k(xw7.X4, 1, wi6.M0(2131743930, null));
                b();
            }
        } else if (i == xw7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            xw7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        hkb hkbVar = this.c;
        hkbVar.getClass();
        uf4 I = uf4.I(this.N.a);
        String str = this.e;
        boolean z = !hkbVar.K;
        long j = 0;
        if (this.s) {
            fsc fscVar = this.G;
            if (fscVar != null) {
                j = fscVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (hkbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        I.j0(str, false, z, j, i, true);
    }
}
