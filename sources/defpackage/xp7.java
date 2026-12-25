package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_saveMusic;
import org.telegram.tlgen.TLMethod_users_getSavedMusic;
public final class xp7 {
    public final int a;
    public final long b;
    public final ArrayList c = new ArrayList();
    public int d;
    public boolean e;
    public boolean f;

    public xp7(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final TLRPC.Document a() {
        qh7 qh7Var;
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty() || (qh7Var = (qh7) arrayList.get(0)) == null) {
            return null;
        }
        return qh7Var.I0();
    }

    public final void b() {
        if (!this.f && !this.e) {
            this.f = true;
            TLMethod_users_getSavedMusic tLMethod_users_getSavedMusic = new TLMethod_users_getSavedMusic();
            int i = this.a;
            tLMethod_users_getSavedMusic.id = cq7.w1(i).s1(this.b);
            tLMethod_users_getSavedMusic.offset = this.c.size();
            tLMethod_users_getSavedMusic.limit = 30;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_users_getSavedMusic, new qk5(this, (byte) 13));
        }
    }

    public final void c(int i, int i2) {
        qh7 qh7Var;
        TLRPC.Document I0;
        TLRPC.Document a = a();
        ArrayList arrayList = this.c;
        qh7 qh7Var2 = (qh7) arrayList.get(i);
        arrayList.set(i, (qh7) arrayList.get(i2));
        arrayList.set(i2, qh7Var2);
        if (a() != a) {
            e();
        }
        if (i2 == 0) {
            qh7Var = null;
        } else {
            qh7Var = (qh7) arrayList.get(i2 - 1);
        }
        TLRPC.Document I02 = qh7Var2.I0();
        if (qh7Var == null) {
            I0 = null;
        } else {
            I0 = qh7Var.I0();
        }
        TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
        if (I02 == null) {
            return;
        }
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tLMethod_account_saveMusic.id = tL_inputDocument;
        tL_inputDocument.id = I02.id;
        tL_inputDocument.access_hash = I02.access_hash;
        byte[] bArr = I02.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        if (I0 != null) {
            TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
            tLMethod_account_saveMusic.after_id = tL_inputDocument2;
            tL_inputDocument2.id = I0.id;
            tL_inputDocument2.access_hash = I0.access_hash;
            byte[] bArr2 = I0.file_reference;
            tL_inputDocument2.file_reference = bArr2;
            if (bArr2 == null) {
                tL_inputDocument2.file_reference = new byte[0];
            }
        }
        tLMethod_account_saveMusic.unsave = false;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_saveMusic, null);
    }

    public final qh7 d(TLRPC.Document document) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = xwa.p();
        int i = this.a;
        cq7 w1 = cq7.w1(i);
        long j = this.b;
        tL_message.peer_id = w1.C1(j);
        tL_message.from_id = cq7.w1(i).C1(j);
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
        tL_message.media = tL_messageMediaDocument;
        tL_messageMediaDocument.document = document;
        qh7 qh7Var = new qh7(i, tL_message, false, false);
        qh7Var.L(true);
        return qh7Var;
    }

    public final void e() {
        TLRPC.Document a = a();
        int i = this.a;
        cq7 w1 = cq7.w1(i);
        long j = this.b;
        TLRPC.UserFull c2 = w1.c2(j);
        if (c2 == null) {
            return;
        }
        int i2 = c2.flags2;
        if (a == null) {
            c2.flags2 = i2 & (-2097153);
            c2.saved_music = null;
        } else {
            c2.flags2 = i2 | 2097152;
            c2.saved_music = a;
        }
        qs7.a0(i).p2(c2, false);
        yuc.h(i).u(true);
        v28.f(i).k(v28.c4, Long.valueOf(j));
    }
}
