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
public final class w23 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final u23 g = new Object();
    public static final v23 h = new v23((byte) 0);
    public static final j13 i = new j13((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final eh4 b;
    public final ud1 c;
    public final k13 d;

    public w23(eh4 eh4Var, ud1 ud1Var, k13 k13Var) {
        this.b = eh4Var;
        this.c = ud1Var;
        this.d = k13Var;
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

    public final o23 a(String str, ca0 ca0Var) {
        String str2 = ca0Var.b;
        if (Build.VERSION.SDK_INT >= 37 && (str2.equals("crash") || str2.equals("ndk-crash"))) {
            return (o23) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new yh((byte) 4)).flatMap(new h10((byte) 5)).map(new pg1(ca0Var, (byte) 1)).orElse(ca0Var);
        }
        return ca0Var;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        eh4 eh4Var = this.b;
        arrayList.addAll(eh4.g(((File) eh4Var.f).listFiles()));
        arrayList.addAll(eh4.g(((File) eh4Var.h).listFiles()));
        v23 v23Var = h;
        Collections.sort(arrayList, v23Var);
        List g2 = eh4.g(((File) eh4Var.e).listFiles());
        Collections.sort(g2, v23Var);
        arrayList.addAll(g2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(eh4.g(((File) this.b.d).list())).descendingSet();
    }

    public final void e(o23 o23Var, String str, boolean z) {
        String str2;
        eh4 eh4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        String u = u23.a.u(o23Var);
        String format = String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement()));
        if (z) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            g(eh4Var.b(str, go4.x("event", format, str2)), u);
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        j13 j13Var = new j13((byte) 4);
        File file = new File((File) eh4Var.d, str);
        file.mkdirs();
        List<File> g2 = eh4.g(file.listFiles(j13Var));
        Collections.sort(g2, new v23((byte) 1));
        int size = g2.size();
        for (File file2 : g2) {
            if (size > i2) {
                eh4.f(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
