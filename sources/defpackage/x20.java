package defpackage;

import android.net.Uri;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class x20 implements yjf {
    public final byte a;
    public final e40 b;

    public x20(e40 e40Var, byte b) {
        this.a = b;
        this.b = e40Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Document I0;
        byte b = this.a;
        e40 e40Var = this.b;
        switch (b) {
            case 0:
                z77 z77Var = (z77) obj;
                if (z77Var != null && e40Var.o2 != null && (I0 = z77Var.I0()) != null) {
                    if (I0.id != 0) {
                        ?? tLMethod = new TLMethod();
                        d1c d1cVar = new d1c((byte) 0);
                        tLMethod.id = d1cVar;
                        d1cVar.id = I0.id;
                        d1cVar.access_hash = I0.access_hash;
                        d1cVar.file_reference = I0.file_reference;
                        bg7 bg7Var = e40Var.o2;
                        if (bg7Var != null) {
                            bg7Var.c.add(0, bg7Var.d(I0));
                            bg7Var.e();
                        }
                        e40Var.p2.clear();
                        e40Var.p2.addAll(e40Var.o2.c);
                        e40Var.s1.f();
                        ConnectionsManager.getInstance(e40Var.a).sendRequest(tLMethod, null);
                        return;
                    }
                    bf bfVar = new bf(3, null, e40Var.getContext());
                    bfVar.r(180L);
                    File file = new File(z77Var.k.attachPath);
                    if (file.exists()) {
                        le4.I(e40Var.a).i0(new se7(e40Var, bfVar, I0, (byte) 6), file.getAbsolutePath());
                        return;
                    }
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                wue wueVar = e40Var.K0;
                new j41((FrameLayout) e40Var.b, wueVar).o(i41.J, wueVar).j();
                return;
        }
    }
}
