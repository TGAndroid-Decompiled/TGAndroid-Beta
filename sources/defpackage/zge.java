package defpackage;

import java.nio.charset.Charset;
public final class zge {
    public static final jbe b = new jbe((byte) 1);
    public final nhe a;

    public zge() {
        fje fjeVar;
        try {
            fjeVar = (fje) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            fjeVar = b;
        }
        fje[] fjeVarArr = {jbe.b, fjeVar};
        ?? obj = new Object();
        obj.a = fjeVarArr;
        Charset charset = vbe.a;
        this.a = obj;
    }
}
