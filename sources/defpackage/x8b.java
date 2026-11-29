package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class x8b implements rfc {
    public final byte a;
    public final y8b b;

    public x8b(y8b y8bVar, byte b) {
        this.a = b;
        this.b = y8bVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        y8b y8bVar = this.b;
        switch (b) {
            case 0:
                zab zabVar = y8bVar.c;
                zabVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = zabVar.c0;
                int i = ye7.t5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                y8bVar.c(tL_inputFileStoryDocument);
                return;
            default:
                qhc qhcVar = (qhc) obj;
                y8bVar.G = qhcVar;
                y8bVar.F.r0 = qhcVar;
                y8bVar.E = qhcVar.r / 1000;
                if (qhcVar.b()) {
                    MediaController.z().j0(y8bVar.F, false, false, false);
                    return;
                } else if (new File(y8bVar.F.r0.o).renameTo(new File(y8bVar.e))) {
                    ad4.G(y8bVar.N.a).h0(false, 33554432, y8bVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
