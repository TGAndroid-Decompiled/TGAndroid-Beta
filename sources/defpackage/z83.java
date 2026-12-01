package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class z83 extends c26 implements qt4 {
    public final byte b;
    public final u93 c;

    public z83(u93 u93Var, byte b) {
        super(0);
        this.b = b;
        this.c = u93Var;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((bf4) this.c.j.getValue()).c;
            default:
                ye4 ye4Var = this.c.a;
                File canonicalFile = ((File) ye4Var.c.invoke()).getCanonicalFile();
                synchronized (ye4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = ye4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new bf4(canonicalFile, ye4Var.a, (nu5) ye4Var.b.invoke(canonicalFile), new xe4(canonicalFile, (byte) 0));
        }
    }
}
