package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class wfb implements qmc {
    public final byte a;
    public final xfb b;

    public wfb(xfb xfbVar, byte b) {
        this.a = b;
        this.b = xfbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xfb xfbVar = this.b;
        switch (b) {
            case 0:
                whb whbVar = xfbVar.c;
                whbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = whbVar.c0;
                int i = ij7.w5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                xfbVar.c(tL_inputFileStoryDocument);
                return;
            default:
                qoc qocVar = (qoc) obj;
                xfbVar.G = qocVar;
                xfbVar.F.r0 = qocVar;
                xfbVar.E = qocVar.r / 1000;
                if (qocVar.b()) {
                    MediaController.y().e0(xfbVar.F, false, false, false);
                    return;
                } else if (new File(xfbVar.F.r0.o).renameTo(new File(xfbVar.e))) {
                    uf4.H(xfbVar.N.a).j0(false, 33554432, xfbVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
