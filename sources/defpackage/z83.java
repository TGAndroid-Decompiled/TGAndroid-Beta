package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class z83 extends d26 implements rt4 {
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
                return ((cf4) this.c.j.getValue()).c;
            default:
                ze4 ze4Var = this.c.a;
                File canonicalFile = ((File) ze4Var.c.invoke()).getCanonicalFile();
                synchronized (ze4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = ze4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new cf4(canonicalFile, ze4Var.a, (ou5) ze4Var.b.invoke(canonicalFile), new ye4(canonicalFile, (byte) 0));
        }
    }
}
