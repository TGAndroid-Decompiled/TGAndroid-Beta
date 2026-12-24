package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class yc3 extends dc6 implements a15 {
    public final byte b;
    public final td3 c;

    public yc3(td3 td3Var, byte b) {
        super(0);
        this.b = b;
        this.c = td3Var;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((yl4) this.c.j.getValue()).c;
            default:
                vl4 vl4Var = this.c.a;
                File canonicalFile = ((File) vl4Var.c.invoke()).getCanonicalFile();
                synchronized (vl4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = vl4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new yl4(canonicalFile, vl4Var.a, (j46) vl4Var.b.invoke(canonicalFile), new ul4(canonicalFile, (byte) 0));
        }
    }
}
