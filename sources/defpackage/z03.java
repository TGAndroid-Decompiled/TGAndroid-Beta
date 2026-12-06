package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import android.os.ProfilingTrigger;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
public final class z03 {
    public static final u03 r = new u03((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final t83 b;
    public final e27 c;
    public final ss2 d;
    public final f27 e;
    public final iq5 f;
    public final ng4 g;
    public final vr h;
    public final fj2 i;
    public final b13 j;
    public final gk k;
    public final v03 l;
    public final kha m;
    public i23 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public z03(Context context, iq5 iq5Var, t83 t83Var, ng4 ng4Var, e27 e27Var, vr vrVar, ss2 ss2Var, fj2 fj2Var, kha khaVar, b13 b13Var, gk gkVar, v03 v03Var, f27 f27Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = iq5Var;
        this.b = t83Var;
        this.g = ng4Var;
        this.c = e27Var;
        this.h = vrVar;
        this.d = ss2Var;
        this.i = fj2Var;
        this.j = b13Var;
        this.k = gkVar;
        this.l = v03Var;
        this.m = khaVar;
        this.e = f27Var;
    }

    public final void a(boolean r32, defpackage.md1 r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z03.a(boolean, md1, boolean):void");
    }

    public final void b(String str, Boolean bool) {
        int i;
        String str2;
        String str3;
        String str4;
        String str5;
        int i2;
        Integer num;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String i3 = f10.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i3, null);
        }
        Locale locale = Locale.US;
        iq5 iq5Var = this.f;
        vr vrVar = this.h;
        String str6 = iq5Var.c;
        String str7 = vrVar.f;
        String str8 = vrVar.g;
        String str9 = iq5Var.c().a;
        if (vrVar.d != null) {
            i = 4;
        } else {
            i = 1;
        }
        sb0 sb0Var = new sb0(str6, str7, str8, str9, gu2.f(i), vrVar.h);
        String str10 = Build.VERSION.RELEASE;
        String str11 = Build.VERSION.CODENAME;
        ub0 ub0Var = new ub0(dp2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        bp2 bp2Var = bp2.a;
        String str12 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str12)) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
        } else {
            bp2 bp2Var2 = (bp2) bp2.b.get(str12.toLowerCase(locale));
            if (bp2Var2 != null) {
                bp2Var = bp2Var2;
            }
        }
        int ordinal = bp2Var.ordinal();
        String str13 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = dp2.a(context);
        boolean h = dp2.h();
        int d = dp2.d();
        String str14 = Build.MANUFACTURER;
        String str15 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new rb0(sb0Var, ub0Var, new tb0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (bool.booleanValue() && str != null) {
            ss2 ss2Var = this.d;
            synchronized (((String) ss2Var.c)) {
                ss2Var.c = str;
                str4 = str15;
                str5 = str13;
                str2 = str11;
                str3 = str14;
                i2 = 4;
                ((j23) ((f27) ss2Var.b).c).a(new zza(ss2Var, str, ((g26) ((AtomicMarkableReference) ((dl4) ss2Var.d).b).getReference()).a(), ((kj2) ss2Var.f).g(), (byte) 22));
            }
        } else {
            str2 = str11;
            str3 = str14;
            str4 = str15;
            str5 = str13;
            i2 = 4;
        }
        fj2 fj2Var = this.i;
        ((jf4) fj2Var.c).a();
        fj2Var.c = fj2.f;
        if (str != null) {
            fj2Var.c = new r79(((ng4) fj2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        kha khaVar = this.m;
        e23 e23Var = khaVar.a;
        Charset charset = d23.a;
        ?? obj = new Object();
        obj.a = "20.1.1";
        vr vrVar2 = e23Var.c;
        String str16 = vrVar2.a;
        if (str16 != null) {
            obj.b = str16;
            iq5 iq5Var2 = e23Var.b;
            String str17 = iq5Var2.c().a;
            if (str17 != null) {
                obj.d = str17;
                obj.e = iq5Var2.c().b;
                obj.f = iq5Var2.c().c;
                String str18 = vrVar2.f;
                if (str18 != null) {
                    obj.h = str18;
                    String str19 = vrVar2.g;
                    if (str19 != null) {
                        obj.i = str19;
                        obj.c = i2;
                        obj.m = (byte) (obj.m | 1);
                        ?? obj2 = new Object();
                        obj2.f = false;
                        obj2.d = currentTimeMillis;
                        obj2.m = (byte) (((byte) (obj2.m | 2)) | 1);
                        if (str != null) {
                            obj2.b = str;
                            String str20 = e23.g;
                            if (str20 != null) {
                                obj2.a = str20;
                                String str21 = iq5Var2.c;
                                if (str21 != null) {
                                    fj2 fj2Var2 = vrVar2.h;
                                    String str22 = iq5Var2.c().a;
                                    j5 j5Var = (j5) fj2Var2.c;
                                    if (j5Var == null) {
                                        j5Var = new j5(fj2Var2);
                                        fj2Var2.c = j5Var;
                                    }
                                    j5 j5Var2 = j5Var;
                                    String str23 = j5Var.b;
                                    if (j5Var2 == null) {
                                        j5Var2 = new j5(fj2Var2);
                                        fj2Var2.c = j5Var2;
                                    }
                                    obj2.g = new r90(str21, str18, str19, str22, str23, j5Var2.c);
                                    ?? obj3 = new Object();
                                    obj3.a = 3;
                                    obj3.e = (byte) (obj3.e | 1);
                                    if (str10 != null) {
                                        obj3.b = str10;
                                        if (str2 != null) {
                                            obj3.c = str2;
                                            obj3.d = dp2.i();
                                            obj3.e = (byte) (obj3.e | 2);
                                            obj2.i = obj3.a();
                                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                            int i4 = 7;
                                            if (!TextUtils.isEmpty(str12) && (num = (Integer) e23.f.get(str12.toLowerCase(locale))) != null) {
                                                i4 = num.intValue();
                                            }
                                            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                            long a2 = dp2.a(e23Var.a);
                                            long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
                                            boolean h2 = dp2.h();
                                            int d2 = dp2.d();
                                            ?? obj4 = new Object();
                                            obj4.a = i4;
                                            byte b = (byte) (obj4.j | 1);
                                            obj4.j = b;
                                            if (str5 != null) {
                                                obj4.b = str5;
                                                obj4.c = availableProcessors2;
                                                obj4.d = a2;
                                                obj4.e = blockCount2;
                                                obj4.f = h2;
                                                obj4.g = d2;
                                                obj4.j = (byte) (((byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16)) | 32);
                                                String str24 = str3;
                                                if (str24 != null) {
                                                    obj4.h = str24;
                                                    String str25 = str4;
                                                    if (str25 != null) {
                                                        obj4.i = str25;
                                                        obj2.j = obj4.a();
                                                        obj2.l = 3;
                                                        obj2.m = (byte) (obj2.m | 4);
                                                        obj.j = obj2.a();
                                                        f90 a3 = obj.a();
                                                        ng4 ng4Var = khaVar.b.b;
                                                        q90 q90Var = a3.k;
                                                        if (q90Var == null) {
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        String str26 = q90Var.b;
                                                        try {
                                                            h23.g.getClass();
                                                            h23.g(ng4Var.b(str26, "report"), f23.a.z(a3));
                                                            File b2 = ng4Var.b(str26, "start-time");
                                                            long j = q90Var.d;
                                                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b2), h23.e);
                                                            outputStreamWriter.write("");
                                                            b2.setLastModified(j * 1000);
                                                            outputStreamWriter.close();
                                                            return;
                                                        } catch (IOException e) {
                                                            String i5 = f10.i("Could not persist report for session ", str26);
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", i5, e);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    i8d.i("Null modelClass");
                                                    return;
                                                }
                                                i8d.i("Null manufacturer");
                                                return;
                                            }
                                            i8d.i("Null model");
                                            return;
                                        }
                                        i8d.i("Null buildVersion");
                                        return;
                                    }
                                    i8d.i("Null version");
                                    return;
                                }
                                i8d.i("Null identifier");
                                return;
                            }
                            i8d.i("Null generator");
                            return;
                        }
                        i8d.i("Null identifier");
                        return;
                    }
                    i8d.i("Null displayVersion");
                    return;
                }
                i8d.i("Null buildVersion");
                return;
            }
            i8d.i("Null installationUuid");
            return;
        }
        i8d.i("Null gmpAppId");
    }

    public final void c(String str) {
        ExecutorService executorService = ((j23) this.e.c).a;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(DesugarCollections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new w03(this, str, (byte) 0));
    }

    public final boolean d(md1 md1Var) {
        boolean z;
        f27.u();
        i23 i23Var = this.n;
        if (i23Var != null && i23Var.e.get()) {
            z = true;
        } else {
            z = false;
        }
        fje fjeVar = fje.b;
        if (z) {
            fjeVar.l("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        fjeVar.k("Finalizing previously open sessions.");
        try {
            a(true, md1Var, true);
            fjeVar.k("Closed all previously open sessions.");
            return true;
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e);
            return false;
        }
    }

    public final String e() {
        NavigableSet d = this.m.b.d();
        if (!d.isEmpty()) {
            return (String) d.first();
        }
        return null;
    }

    public final String f() {
        String string;
        InputStream resourceAsStream;
        Context context = this.a;
        int e = dp2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        if (e == 0) {
            string = null;
        } else {
            string = context.getResources().getString(e);
        }
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(s), 0);
        }
        ClassLoader classLoader = z03.class.getClassLoader();
        if (classLoader == null) {
            Log.w("FirebaseCrashlytics", "Couldn't get Class Loader", null);
            resourceAsStream = null;
        } else {
            resourceAsStream = classLoader.getResourceAsStream("META-INF/version-control-info.textproto");
        }
        if (resourceAsStream != null) {
            try {
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Read version control info from file", null);
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = resourceAsStream.read(bArr);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        String encodeToString = Base64.encodeToString(byteArray, 0);
                        resourceAsStream.close();
                        return encodeToString;
                    }
                }
            } catch (Throwable th) {
                try {
                    resourceAsStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            Log.i("FirebaseCrashlytics", "No version control information found", null);
            return null;
        }
    }

    public final void g(String str, ProfilingResult profilingResult) {
        String str2;
        int triggerType = profilingResult.getTriggerType();
        if (triggerType == 8) {
            str2 = "trigger-type-anomaly";
        } else if (triggerType == 7) {
            str2 = "trigger-type-oom";
        } else {
            str2 = "trigger-type-unknown";
        }
        try {
            if (!this.g.b(str, str2).createNewFile()) {
                String str3 = "Trigger file " + str2 + " exists for session: " + str;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str3, null);
                }
            }
        } catch (IOException unused) {
            Log.e("FirebaseCrashlytics", "Unable to touch trigger file ".concat(str2), null);
        }
    }

    public final Task h() {
        Task call;
        ArrayList arrayList = new ArrayList();
        for (File file : ng4.g(((File) this.g.c).listFiles(r))) {
            try {
                long parseLong = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    Log.w("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, FirebaseCrash exists", null);
                    call = Tasks.forResult(null);
                } catch (ClassNotFoundException unused) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Logging app exception event to Firebase Analytics", null);
                    }
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new y03(this, parseLong));
                }
                arrayList.add(call);
            } catch (NumberFormatException unused2) {
                Log.w("FirebaseCrashlytics", "Could not parse app exception timestamp from file " + file.getName(), null);
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    public final void i() {
        boolean z;
        try {
            String f = f();
            if (f != null) {
                try {
                    ((dl4) this.d.e).H("com.crashlytics.version-control-info", f);
                } catch (IllegalArgumentException e) {
                    Context context = this.a;
                    if (context != null) {
                        if ((context.getApplicationInfo().flags & 2) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            throw e;
                        }
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                }
                Log.i("FirebaseCrashlytics", "Saved version control info", null);
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Unable to save version control info", e2);
        }
    }

    public final void j(Task task) {
        Task task2;
        Task c;
        TaskCompletionSource taskCompletionSource = this.o;
        ng4 ng4Var = this.m.b.b;
        if (ng4.g(((File) ng4Var.e).listFiles()).isEmpty() && ng4.g(((File) ng4Var.f).listFiles()).isEmpty() && ng4.g(((File) ng4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        fje fjeVar = fje.b;
        fjeVar.k("Crash reports are available to be sent.");
        t83 t83Var = this.b;
        if (t83Var.a()) {
            fjeVar.g("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            fjeVar.g("Automatic data collection is disabled.");
            fjeVar.k("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (t83Var.c) {
                task2 = t83Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new ol7((byte) 16));
            fjeVar.g("Waiting for send/deleteUnsentReports to be called.");
            c = dw5.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((j23) this.e.b, new fj2(this, task, false, (byte) 17));
    }
}
