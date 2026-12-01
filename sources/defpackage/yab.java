package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class yab implements phc {
    public final byte a;
    public final zab b;

    public yab(zab zabVar, byte b) {
        this.a = b;
        this.b = zabVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zab zabVar = this.b;
        switch (b) {
            case 0:
                zcb zcbVar = zabVar.c;
                zcbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = zcbVar.c0;
                int i = fg7.s5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                zabVar.c(tL_inputFileStoryDocument);
                return;
            default:
                pjc pjcVar = (pjc) obj;
                zabVar.G = pjcVar;
                zabVar.F.r0 = pjcVar;
                zabVar.E = pjcVar.r / 1000;
                if (pjcVar.b()) {
                    MediaController.z().j0(zabVar.F, false, false, false);
                    return;
                } else if (new File(zabVar.F.r0.o).renameTo(new File(zabVar.e))) {
                    ud4.H(zabVar.N.a).j0(false, 33554432, zabVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
