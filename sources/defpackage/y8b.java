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
public final class y8b implements kp7 {
    public long E;
    public s67 F;
    public qhc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public s67 L;
    public TL_bots.botPreviewMedia M;
    public final z8b N;
    public final boolean b;
    public final zab c;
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

    public y8b(z8b z8bVar, zab zabVar) {
        this.N = z8bVar;
        this.c = zabVar;
        this.b = zabVar.g;
        File file = zabVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = zabVar.w;
        this.I = z;
        this.J = z;
        long j = zabVar.J0;
        if (j != 0) {
            this.K = j;
        } else if (zabVar.g) {
            this.K = zabVar.e;
        } else {
            TLRPC.InputPeer inputPeer = zabVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.K = fh3.m(inputPeer);
            } else {
                this.K = aec.h(z8bVar.a).n;
            }
        }
    }

    public final void a() {
        z8b z8bVar = this.N;
        int i = z8bVar.a;
        boolean z = this.J;
        zab zabVar = this.c;
        if (z) {
            z8bVar.w.b(zabVar);
            ((ArrayList) z8bVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (zabVar.D()) {
            MediaController.z().d(this.F);
        }
        ad4.G(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        ks0 ks0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        ks0 ks0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        z8b z8bVar = this.N;
        int i = z8bVar.a;
        op7.f(i).n(this, op7.U1);
        op7.f(i).n(this, op7.V1);
        op7.f(i).n(this, op7.W1);
        op7.f(i).n(this, op7.c2);
        op7.f(i).n(this, op7.a2);
        op7.f(i).n(this, op7.b2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) z8bVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) z8bVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                z8bVar.d = 0;
            } else {
                z8bVar.d++;
            }
        }
        boolean z2 = this.b;
        zab zabVar = this.c;
        if (z2 && (hashMap = (HashMap) z8bVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(zabVar.f));
        }
        if (this.M != null) {
            s8b z3 = z8bVar.z(4, -1, this.K, false);
            if (zabVar != null && zabVar.g) {
                if (z3 instanceof m8b) {
                    ((m8b) z3).G(zabVar.L0, this.M);
                }
                String str = zabVar.K0;
                TLRPC.InputMedia inputMedia = zabVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = ks0.G;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    m8b m8bVar = (m8b) longSparseArray4.get(j);
                    int i2 = m8bVar.c;
                    ArrayList arrayList3 = m8bVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(m8bVar.E, str)) {
                            m8bVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            p8b p8bVar = m8bVar.q;
                            hm.r(p8bVar);
                            hm.c3(p8bVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ks0.F;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (ks0Var2 = (ks0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = ks0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        m8b m8bVar2 = (m8b) arrayList4.get(i3);
                        if (m8bVar2.c == i && TextUtils.equals(m8bVar2.E, str)) {
                            m8bVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof m8b) {
                    ((m8b) z3).I(this.M);
                }
                String str2 = zabVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = ks0.G;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    m8b m8bVar3 = (m8b) longSparseArray2.get(j);
                    int i4 = m8bVar3.c;
                    ArrayList arrayList5 = m8bVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(m8bVar3.E, str2)) {
                            m8bVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            p8b p8bVar2 = m8bVar3.q;
                            hm.r(p8bVar2);
                            hm.c3(p8bVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ks0.F;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (ks0Var = (ks0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = ks0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        m8b m8bVar4 = (m8b) arrayList6.get(i5);
                        if (m8bVar4.c == i && TextUtils.equals(m8bVar4.E, str2)) {
                            m8bVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        op7.f(i).k(op7.y5, new Object[0]);
        if (zabVar != null && !zabVar.h && !this.d) {
            zabVar.i(false);
            this.d = true;
        }
        op7.e().k(op7.E5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y8b.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        zab zabVar = this.c;
        if (zabVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = ye7.t5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((zabVar.g || (zabVar.n && zabVar.t != null)) && !zabVar.j && zabVar.o0 == null) {
            c(null);
            return;
        }
        ucb ucbVar = this.c.E0;
        if (ucbVar != null && ucbVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        op7.f(this.N.a).a(this, op7.U1);
        op7.f(this.N.a).a(this, op7.V1);
        op7.f(this.N.a).a(this, op7.W1);
        op7.f(this.N.a).a(this, op7.c2);
        op7.f(this.N.a).a(this, op7.a2);
        op7.f(this.N.a).a(this, op7.b2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = zab.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new s67(this.N.a, tL_message, null, false, false);
            this.c.s(new x8b(this, (byte) 1));
        } else {
            File w = zab.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.c(new e5b(this, w, (byte) 12));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            fd4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z8b z8bVar = this.N;
        int i3 = z8bVar.a;
        if (i == op7.a2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = op7.b2;
        int i5 = op7.D5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                op7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.E) >= 1000.0f) {
                    this.y = longValue;
                }
                ad4.G(i3).n(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == op7.c2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    zab zabVar = this.c;
                    zabVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    zabVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    z8bVar.w.d(zabVar);
                }
                b();
            }
        } else if (i == op7.U1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == op7.V1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                op7.e().k(op7.S4, 1, nd6.M0(2131744074, null));
                b();
            }
        } else if (i == op7.W1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            op7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        zab zabVar = this.c;
        zabVar.getClass();
        ad4 G = ad4.G(this.N.a);
        String str = this.e;
        boolean z = !zabVar.K;
        long j = 0;
        if (this.s) {
            qhc qhcVar = this.G;
            if (qhcVar != null) {
                j = qhcVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (zabVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        G.g0(str, false, z, j, i, true);
    }
}
