package defpackage;

import android.net.Uri;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class y10 implements qic {
    public final byte a;
    public final f30 b;

    public y10(f30 f30Var, byte b) {
        this.a = b;
        this.b = f30Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Document F0;
        byte b = this.a;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                t87 t87Var = (t87) obj;
                if (t87Var != null && f30Var.l2 != null && (F0 = t87Var.F0()) != null) {
                    if (F0.id != 0) {
                        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = F0.id;
                        tL_inputDocument.access_hash = F0.access_hash;
                        tL_inputDocument.file_reference = F0.file_reference;
                        ug7 ug7Var = f30Var.l2;
                        if (ug7Var != null) {
                            ug7Var.c.add(0, ug7Var.d(F0));
                            ug7Var.e();
                        }
                        f30Var.m2.clear();
                        f30Var.m2.addAll(f30Var.l2.c);
                        f30Var.p1.f();
                        ConnectionsManager.getInstance(f30Var.a).sendRequest(tL_account_saveMusic, null);
                        return;
                    }
                    pd pdVar = new pd(3, null, f30Var.getContext());
                    pdVar.q(180L);
                    File file = new File(t87Var.k.attachPath);
                    if (file.exists()) {
                        qe4.H(f30Var.a).h0(new st(f30Var, pdVar, F0, (byte) 4), file.getAbsolutePath());
                        return;
                    }
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                stb stbVar = f30Var.H0;
                new b41((FrameLayout) f30Var.b, stbVar).o(a41.G, stbVar).j();
                return;
        }
    }
}
