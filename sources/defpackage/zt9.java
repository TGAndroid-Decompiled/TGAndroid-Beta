package defpackage;

import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class zt9 implements ut7 {
    public final int a;
    public final String b;
    public boolean c;

    public zt9(String str, int i) {
        this.a = i;
        this.b = str;
        yt7.f(i).a(this, yt7.W1);
        yt7.f(i).a(this, yt7.X1);
        df4.H(i).j0(false, 50331648, str, true);
    }

    public final void a() {
        int i = this.a;
        yt7.f(i).n(this, yt7.W1);
        yt7.f(i).n(this, yt7.X1);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.W1) {
            String str = (String) objArr[0];
            if (!this.c && str.equals(this.b)) {
                TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
                TL_account.uploadRingtone uploadringtone = new TL_account.uploadRingtone();
                uploadringtone.file = inputFile;
                uploadringtone.file_name = inputFile.name;
                String E = df4.E(new File(inputFile.name));
                uploadringtone.mime_type = E;
                if ("ogg".equals(E)) {
                    uploadringtone.mime_type = "audio/ogg";
                } else {
                    uploadringtone.mime_type = "audio/mpeg";
                }
                ConnectionsManager.getInstance(this.a).sendRequest(uploadringtone, new yt9(this, (byte) 0));
            }
        }
    }
}
