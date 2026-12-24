package defpackage;

import android.graphics.Typeface;
import android.os.Debug;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.time.FastDateFormat;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
public final class zf4 {
    public static boolean j = false;
    public static volatile zf4 k;
    public static long l;
    public OutputStreamWriter a;
    public FastDateFormat b;
    public FastDateFormat c;
    public wr3 d;
    public File e;
    public File f;
    public boolean g;
    public OutputStreamWriter h;
    public File i;

    public static void a() {
        File[] listFiles;
        h();
        File R0 = bm.R0();
        if (R0 != null && (listFiles = R0.listFiles()) != null) {
            for (File file : listFiles) {
                if ((j().e == null || !file.getAbsolutePath().equals(j().e.getAbsolutePath())) && (j().f == null || !file.getAbsolutePath().equals(j().f.getAbsolutePath()))) {
                    j();
                    file.delete();
                }
            }
        }
    }

    public static void b(String str) {
        if (l21.a) {
            h();
            Log.d("tmessages", str);
            if (j().a != null) {
                j().d.b(new fx2(str, (byte) 4));
            }
        }
    }

    public static void c(boolean z) {
        if (!z && System.currentTimeMillis() - l < 30000) {
            return;
        }
        l = System.currentTimeMillis();
        try {
            File R0 = bm.R0();
            Debug.dumpHprofData(new File(R0, j().b.format(System.currentTimeMillis()) + "_heap.hprof").getAbsolutePath());
        } catch (Exception e) {
            g(e, true);
        }
    }

    public static void d(String str) {
        if (l21.a) {
            h();
            Log.e("tmessages", str);
            if (j().a != null) {
                j().d.b(new fx2(str, (byte) 3));
            }
        }
    }

    public static void e(String str, Throwable th) {
        if (l21.a) {
            h();
            Log.e("tmessages", str, th);
            if (j().a != null) {
                j().d.b(new z24(str, th, (byte) 21));
            }
        }
    }

    public static void f(Throwable th) {
        g(th, true);
    }

    public static void g(Throwable th, boolean z) {
        if (l21.a) {
            if (!(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof yf4) && z) {
                Typeface typeface = bm.a;
                a.a(th);
            }
            if (th.getMessage() != null && th.getMessage().contains("disk image is malformed") && !j) {
                b("copy malformed files");
                j = true;
                File file = new File(a.h(), "malformed_database/");
                file.mkdirs();
                en7 a0 = en7.a0(znc.t0);
                ArrayList arrayList = new ArrayList();
                arrayList.add(a0.c);
                arrayList.add(a0.d);
                arrayList.add(a0.e);
                for (int i = 0; i < arrayList.size(); i++) {
                    try {
                        bm.E((File) arrayList.get(i), new File(file, ((File) arrayList.get(i)).getName()));
                    } catch (IOException e) {
                        g(e, true);
                    }
                }
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.b(new xf4(th, (byte) 0));
            } else {
                th.printStackTrace();
            }
        }
    }

    public static void h() {
        j().k();
    }

    public static void i(Throwable th, boolean z) {
        if (!l21.a) {
            return;
        }
        if (th instanceof OutOfMemoryError) {
            j();
            c(false);
        }
        if (z && !(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof yf4)) {
            Typeface typeface = bm.a;
            a.a(th);
        }
        h();
        th.printStackTrace();
        if (j().a != null) {
            j().d.b(new xf4(th, (byte) 1));
        } else {
            th.printStackTrace();
        }
    }

    public static zf4 j() {
        zf4 zf4Var;
        zf4 zf4Var2 = k;
        if (zf4Var2 == null) {
            synchronized (zf4.class) {
                zf4 zf4Var3 = k;
                zf4Var = zf4Var3;
                if (zf4Var3 == null) {
                    ?? obj = new Object();
                    obj.a = null;
                    obj.b = null;
                    obj.c = null;
                    obj.d = null;
                    obj.e = null;
                    obj.f = null;
                    obj.h = null;
                    obj.i = null;
                    k = obj;
                    zf4Var = obj;
                    if (l21.a) {
                        obj.k();
                        zf4Var = obj;
                    }
                }
            }
            return zf4Var;
        }
        return zf4Var2;
    }

    public static void l(String str) {
        if (l21.a) {
            h();
            Log.w("tmessages", str);
            if (j().a != null) {
                j().d.b(new fx2(str, (byte) 2));
            }
        }
    }

    public final void k() {
        File R0;
        if (!this.g) {
            Locale locale = Locale.US;
            this.b = FastDateFormat.getInstance("dd_MM_yyyy_HH_mm_ss.SSS", locale);
            FastDateFormat fastDateFormat = FastDateFormat.getInstance("dd_MM_yyyy_HH_mm_ss", locale);
            this.c = fastDateFormat;
            String format = fastDateFormat.format(System.currentTimeMillis());
            try {
                R0 = bm.R0();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (R0 == null) {
                return;
            }
            this.e = new File(R0, format + ".txt");
            this.i = new File(R0, format + "_mtproto.txt");
            try {
                this.d = new wr3("logQueue");
                this.e.createNewFile();
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(this.e));
                this.a = outputStreamWriter;
                outputStreamWriter.write("-----start log " + format + "-----\n");
                this.a.flush();
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(this.i));
                this.h = outputStreamWriter2;
                outputStreamWriter2.write("-----start log " + format + "-----\n");
                this.h.flush();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.g = true;
        }
    }
}
