package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class whb implements cqc {
    public final byte a;
    public final xhb b;

    public whb(xhb xhbVar, byte b) {
        this.a = b;
        this.b = xhbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xhb xhbVar = this.b;
        switch (b) {
            case 0:
                hkb hkbVar = xhbVar.c;
                hkbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = hkbVar.c0;
                int i = pk7.w5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                xhbVar.c(tL_inputFileStoryDocument);
                return;
            default:
                fsc fscVar = (fsc) obj;
                xhbVar.G = fscVar;
                xhbVar.F.r0 = fscVar;
                xhbVar.E = fscVar.r / 1000;
                if (fscVar.b()) {
                    MediaController.y().e0(xhbVar.F, false, false, false);
                    return;
                } else if (new File(xhbVar.F.r0.o).renameTo(new File(xhbVar.e))) {
                    uf4.I(xhbVar.N.a).k0(false, 33554432, xhbVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
