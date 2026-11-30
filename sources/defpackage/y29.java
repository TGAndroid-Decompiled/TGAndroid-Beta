package defpackage;

import java.io.File;
import java.nio.charset.Charset;
public final class y29 implements zc4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public x29 b;

    public y29(File file) {
        this.a = file;
    }

    @Override
    public final void a() {
        sn2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override
    public final java.lang.String b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y29.b():java.lang.String");
    }
}
