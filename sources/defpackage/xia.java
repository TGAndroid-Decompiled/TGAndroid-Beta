package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class xia implements vha {
    public final hja a;

    public xia(hja hjaVar) {
        hjaVar.getClass();
        this.a = hjaVar;
    }

    @Override
    public final Object d() {
        return new wia(this.a.a(null), null, null);
    }

    @Override
    public final void h(Object obj, xic xicVar) {
        byte[] bytes = f36.d.b(wia.Companion.serializer(), (wia) obj).getBytes(wl1.a);
        bytes.getClass();
        xicVar.a.write(bytes);
    }

    @Override
    public final Object l(FileInputStream fileInputStream) {
        try {
            f36 f36Var = f36.d;
            String str = new String(g6e.b(fileInputStream), wl1.a);
            wuf wufVar = f36Var.b;
            return (wia) f36Var.a(wia.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
