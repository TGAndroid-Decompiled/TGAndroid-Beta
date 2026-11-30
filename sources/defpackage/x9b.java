package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class x9b implements ngc {
    public final byte a;
    public final y9b b;

    public x9b(y9b y9bVar, byte b) {
        this.a = b;
        this.b = y9bVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        y9b y9bVar = this.b;
        switch (b) {
            case 0:
                zbb zbbVar = y9bVar.c;
                zbbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = zbbVar.c0;
                int i = ef7.s5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                y9bVar.c(tL_inputFileStoryDocument);
                return;
            default:
                nic nicVar = (nic) obj;
                y9bVar.G = nicVar;
                y9bVar.F.r0 = nicVar;
                y9bVar.E = nicVar.r / 1000;
                if (nicVar.b()) {
                    MediaController.z().j0(y9bVar.F, false, false, false);
                    return;
                } else if (new File(y9bVar.F.r0.o).renameTo(new File(y9bVar.e))) {
                    zc4.H(y9bVar.N.a).i0(false, 33554432, y9bVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
