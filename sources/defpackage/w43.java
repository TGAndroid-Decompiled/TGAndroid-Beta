package defpackage;

import android.os.Build;
import android.util.Log;
import j$.util.Optional;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
public final class w43 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final u43 g = new Object();
    public static final v43 h = new v43((byte) 0);
    public static final i33 i = new i33((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final tl4 b;
    public final ff1 c;
    public final j33 d;

    public w43(tl4 tl4Var, ff1 ff1Var, j33 j33Var) {
        this.b = tl4Var;
        this.c = ff1Var;
        this.d = j33Var;
    }

    public static void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public static String f(File file) {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    String str = new String(byteArrayOutputStream.toByteArray(), e);
                    fileInputStream.close();
                    return str;
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public static void g(File file, String str) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final o43 a(String str, lb0 lb0Var) {
        String str2 = lb0Var.b;
        if (Build.VERSION.SDK_INT >= 37 && (str2.equals("crash") || str2.equals("ndk-crash"))) {
            return (o43) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new yi((byte) 4)).flatMap(new k20((byte) 5)).map(new bi1(lb0Var, (byte) 1)).orElse(lb0Var);
        }
        return lb0Var;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        tl4 tl4Var = this.b;
        arrayList.addAll(tl4.e(((File) tl4Var.f).listFiles()));
        arrayList.addAll(tl4.e(((File) tl4Var.h).listFiles()));
        v43 v43Var = h;
        Collections.sort(arrayList, v43Var);
        List e2 = tl4.e(((File) tl4Var.e).listFiles());
        Collections.sort(e2, v43Var);
        arrayList.addAll(e2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(tl4.e(((File) this.b.d).list())).descendingSet();
    }

    public final void e(o43 o43Var, String str, boolean z) {
        String str2;
        tl4 tl4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        String m = u43.a.m(o43Var);
        String format = String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement()));
        if (z) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            g(tl4Var.b(str, qz6.n("event", format, str2)), m);
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        i33 i33Var = new i33((byte) 4);
        File file = new File((File) tl4Var.d, str);
        file.mkdirs();
        List<File> e3 = tl4.e(file.listFiles(i33Var));
        Collections.sort(e3, new v43((byte) 1));
        int size = e3.size();
        for (File file2 : e3) {
            if (size > i2) {
                tl4.d(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
