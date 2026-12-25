package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class wc3 extends ac6 implements y05 {
    public final byte b;
    public final rd3 c;

    public wc3(rd3 rd3Var, byte b) {
        super(0);
        this.b = b;
        this.c = rd3Var;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((wl4) this.c.j.getValue()).c;
            default:
                tl4 tl4Var = this.c.a;
                File canonicalFile = ((File) tl4Var.c.invoke()).getCanonicalFile();
                synchronized (tl4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = tl4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new wl4(canonicalFile, tl4Var.a, (g46) tl4Var.b.invoke(canonicalFile), new sl4(canonicalFile, (byte) 0));
        }
    }
}
