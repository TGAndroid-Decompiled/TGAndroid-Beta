package defpackage;

import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class vu9 implements uv7 {
    public final int a;
    public final String b;
    public boolean c;

    public vu9(String str, int i) {
        this.a = i;
        this.b = str;
        yv7.f(i).a(this, yv7.W1);
        yv7.f(i).a(this, yv7.X1);
        og4.I(i).k0(false, 50331648, str, true);
    }

    public final void a() {
        int i = this.a;
        yv7.f(i).n(this, yv7.W1);
        yv7.f(i).n(this, yv7.X1);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.W1) {
            String str = (String) objArr[0];
            if (!this.c && str.equals(this.b)) {
                p3c p3cVar = (p3c) objArr[1];
                ?? tLMethod = new TLMethod();
                tLMethod.file = p3cVar;
                tLMethod.file_name = p3cVar.name;
                String F = og4.F(new File(p3cVar.name));
                tLMethod.mime_type = F;
                if ("ogg".equals(F)) {
                    tLMethod.mime_type = "audio/ogg";
                } else {
                    tLMethod.mime_type = "audio/mpeg";
                }
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new wj5(this, (byte) 27));
            }
        }
    }
}
