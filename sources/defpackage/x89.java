package defpackage;

import java.io.File;
import java.nio.charset.Charset;
public final class x89 implements nf4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public w89 b;

    public x89(File file) {
        this.a = file;
    }

    @Override
    public final void a() {
        ip2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override
    public final java.lang.String b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x89.b():java.lang.String");
    }
}
