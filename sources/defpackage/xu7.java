package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class xu7 {
    public static final xu7[] g = new xu7[4];
    public final int a;
    public boolean c;
    public boolean d;
    public vu7 f;
    public final tw4 b = new tw4(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public xu7(int i) {
        this.a = i;
    }

    public static xu7 b(int i) {
        xu7[] xu7VarArr = g;
        if (xu7VarArr[i] == null) {
            xu7VarArr[i] = new xu7(i);
        }
        return xu7VarArr[i];
    }

    public final File a() {
        return new File(a.h(), emb.k(new StringBuilder("news_translations_"), this.a, ".dat"));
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
        Utilities.e.b(new vu7(this, (byte) 1));
    }
}
