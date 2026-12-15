package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class zfb implements xmc {
    public final byte a;
    public final agb b;

    public zfb(agb agbVar, byte b) {
        this.a = b;
        this.b = agbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        agb agbVar = this.b;
        switch (b) {
            case 0:
                dib dibVar = agbVar.c;
                dibVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = dibVar.c0;
                int i = lj7.w5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                agbVar.c(tL_inputFileStoryDocument);
                return;
            default:
                xoc xocVar = (xoc) obj;
                agbVar.G = xocVar;
                agbVar.F.r0 = xocVar;
                agbVar.E = xocVar.r / 1000;
                if (xocVar.b()) {
                    MediaController.y().e0(agbVar.F, false, false, false);
                    return;
                } else if (new File(agbVar.F.r0.o).renameTo(new File(agbVar.e))) {
                    wf4.H(agbVar.N.a).j0(false, 33554432, agbVar.e, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
