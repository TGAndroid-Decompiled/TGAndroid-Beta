package defpackage;

import java.nio.charset.Charset;
public final class vvd {
    public static final gqd b = new gqd((byte) 1);
    public final kwd a;

    public vvd() {
        cyd cydVar;
        try {
            cydVar = (cyd) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            cydVar = b;
        }
        cyd[] cydVarArr = {gqd.b, cydVar};
        ?? obj = new Object();
        obj.a = cydVarArr;
        Charset charset = sqd.a;
        this.a = obj;
    }
}
