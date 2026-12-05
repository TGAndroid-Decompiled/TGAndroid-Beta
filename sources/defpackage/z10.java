package defpackage;

import android.net.Uri;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class z10 implements fkc {
    public final byte a;
    public final g30 b;

    public z10(g30 g30Var, byte b) {
        this.a = b;
        this.b = g30Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Document F0;
        byte b = this.a;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                e97 e97Var = (e97) obj;
                if (e97Var != null && g30Var.l2 != null && (F0 = e97Var.F0()) != null) {
                    if (F0.id != 0) {
                        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = F0.id;
                        tL_inputDocument.access_hash = F0.access_hash;
                        tL_inputDocument.file_reference = F0.file_reference;
                        fh7 fh7Var = g30Var.l2;
                        if (fh7Var != null) {
                            fh7Var.c.add(0, fh7Var.d(F0));
                            fh7Var.e();
                        }
                        g30Var.m2.clear();
                        g30Var.m2.addAll(g30Var.l2.c);
                        g30Var.p1.f();
                        ConnectionsManager.getInstance(g30Var.a).sendRequest(tL_account_saveMusic, null);
                        return;
                    }
                    qd qdVar = new qd(3, null, g30Var.getContext());
                    qdVar.q(180L);
                    File file = new File(e97Var.k.attachPath);
                    if (file.exists()) {
                        ze4.H(g30Var.a).h0(new tt(g30Var, qdVar, F0, (byte) 4), file.getAbsolutePath());
                        return;
                    }
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                hvb hvbVar = g30Var.H0;
                new c41((FrameLayout) g30Var.b, hvbVar).o(b41.G, hvbVar).j();
                return;
        }
    }
}
