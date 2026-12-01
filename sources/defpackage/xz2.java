package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class xz2 {
    public final v73 a;
    public final u07 b;

    public xz2(v73 v73Var, df4 df4Var) {
        this.a = v73Var;
        this.b = new u07(df4Var);
    }

    public final String a(String str) {
        String substring;
        u07 u07Var = this.b;
        synchronized (u07Var) {
            if (Objects.equals((String) u07Var.c, str)) {
                return (String) u07Var.d;
            }
            wz2 wz2Var = u07.n;
            File file = new File((File) ((df4) u07Var.b).d, str);
            file.mkdirs();
            List g = df4.g(file.listFiles(wz2Var));
            if (g.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(g, u07.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        u07 u07Var = this.b;
        synchronized (u07Var) {
            if (!Objects.equals((String) u07Var.c, str)) {
                u07.e0((df4) u07Var.b, str, (String) u07Var.d);
                u07Var.c = str;
            }
        }
    }
}
