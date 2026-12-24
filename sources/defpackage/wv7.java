package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class wv7 {
    public static final wv7[] g = new wv7[4];
    public final int a;
    public boolean c;
    public boolean d;
    public vv7 f;
    public final xv4 b = new xv4(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public wv7(int i) {
        this.a = i;
    }

    public static wv7 b(int i) {
        wv7[] wv7VarArr = g;
        if (wv7VarArr[i] == null) {
            wv7VarArr[i] = new wv7(i);
        }
        return wv7VarArr[i];
    }

    public final File a() {
        return new File(a.h(), nu9.l(new StringBuilder("news_translations_"), this.a, ".dat"));
    }

    public final void c(Runnable runnable) {
        if (this.c) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (runnable != null) {
            this.e.add(runnable);
        }
        if (this.d) {
            return;
        }
        this.d = true;
        Utilities.e.b(new vv7(this, (byte) 1));
    }
}
