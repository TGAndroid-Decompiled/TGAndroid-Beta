package defpackage;

import java.nio.charset.Charset;
public final class y1e {
    public static final iwd b = new iwd((byte) 1);
    public final m2e a;

    public y1e() {
        e4e e4eVar;
        try {
            e4eVar = (e4e) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            e4eVar = b;
        }
        e4e[] e4eVarArr = {iwd.b, e4eVar};
        ?? obj = new Object();
        obj.a = e4eVarArr;
        Charset charset = uwd.a;
        this.a = obj;
    }
}
