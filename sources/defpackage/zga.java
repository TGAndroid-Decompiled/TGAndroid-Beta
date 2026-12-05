package defpackage;

import android.app.ApplicationExitInfo;
import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.function.Predicate;
public final class zga {
    public final z13 a;
    public final c23 b;
    public final oa3 c;
    public final aj2 d;
    public final os2 e;
    public final bq5 f;
    public final z17 g;

    public zga(z13 z13Var, c23 c23Var, oa3 oa3Var, aj2 aj2Var, os2 os2Var, bq5 bq5Var, z17 z17Var) {
        this.a = z13Var;
        this.b = c23Var;
        this.c = oa3Var;
        this.d = aj2Var;
        this.e = os2Var;
        this.f = bq5Var;
        this.g = z17Var;
    }

    public static r90 a(r90 r90Var, aj2 aj2Var, os2 os2Var, Map map) {
        Map unmodifiableMap;
        q90 a = r90Var.a();
        String b = ((ff4) aj2Var.c).b();
        if (b != null) {
            a.e = new ea0(b);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        bl4 bl4Var = (bl4) os2Var.d;
        if (isEmpty) {
            unmodifiableMap = ((b26) ((AtomicMarkableReference) bl4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((b26) ((AtomicMarkableReference) bl4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b2 = b26.b(1024, (String) entry.getKey());
                if (hashMap.size() >= 64 && !hashMap.containsKey(b2)) {
                    i++;
                } else {
                    hashMap.put(b2, b26.b(1024, (String) entry.getValue()));
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((b26) ((AtomicMarkableReference) ((bl4) os2Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            s90 a2 = r90Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.c = a2.a();
        }
        return a.a();
    }

    public static u13 b(r90 r90Var, os2 os2Var) {
        List i = ((k07) os2Var.f).i();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i.size(); i2++) {
            pt9 pt9Var = (pt9) i.get(i2);
            pt9Var.getClass();
            ?? obj = new Object();
            ib0 ib0Var = (ib0) pt9Var;
            String str = ib0Var.e;
            if (str != null) {
                String str2 = ib0Var.b;
                if (str2 != null) {
                    obj.a = new ha0(str2, str);
                    String str3 = ib0Var.c;
                    if (str3 != null) {
                        obj.b = str3;
                        obj.c = ib0Var.d;
                        obj.d = ib0Var.f;
                        obj.e = (byte) (obj.e | 1);
                        arrayList.add(obj.a());
                    } else {
                        b8d.i("Null parameterKey");
                        return null;
                    }
                } else {
                    b8d.i("Null rolloutId");
                    return null;
                }
            } else {
                b8d.i("Null variantId");
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            return r90Var;
        }
        q90 a = r90Var.a();
        a.f = new ia0(arrayList);
        return a.a();
    }

    public static String c(InputStream inputStream) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    String byteArrayOutputStream2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                    byteArrayOutputStream.close();
                    bufferedInputStream.close();
                    return byteArrayOutputStream2;
                }
            }
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static zga d(Context context, bq5 bq5Var, jg4 jg4Var, qr qrVar, aj2 aj2Var, os2 os2Var, nm4 nm4Var, hd1 hd1Var, nm4 nm4Var2, q03 q03Var, z17 z17Var) {
        z13 z13Var = new z13(context, bq5Var, qrVar, nm4Var, hd1Var);
        c23 c23Var = new c23(jg4Var, hd1Var, q03Var);
        a23 a23Var = oa3.b;
        vcc.b(context);
        return new zga(z13Var, c23Var, new oa3(new ii9(vcc.a().c(new p61(oa3.c, oa3.d)).a("FIREBASE_CRASHLYTICS_REPORT", new r54("json"), oa3.e), hd1Var.c(), nm4Var2)), aj2Var, os2Var, bq5Var, z17Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    arrayList.add(new f90(str, str2));
                } else {
                    b8d.i("Null value");
                    return null;
                }
            } else {
                b8d.i("Null key");
                return null;
            }
        }
        Collections.sort(arrayList, new cr7((byte) 25));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        for (Object obj : list) {
            ApplicationExitInfo b = zv9.b(obj);
            if (b.getTimestamp() >= lastModified && predicate.test(b)) {
                return b;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, h74 h74Var, boolean z) {
        Boolean bool;
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = h74Var.b;
        z13 z13Var = this.a;
        Context context = z13Var.a;
        int i = context.getResources().getConfiguration().orientation;
        nm4 nm4Var = z13Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        ofa ofaVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            ofaVar = new ofa(th3.getLocalizedMessage(), th3.getClass().getName(), nm4Var.n(th3.getStackTrace()), ofaVar);
        }
        ?? obj = new Object();
        obj.b = str;
        obj.a = j;
        boolean z2 = true;
        obj.g = (byte) (obj.g | 1);
        n13 b = ev8.a.b(context);
        int i2 = ((ba0) b).c;
        if (i2 > 0) {
            if (i2 == 100) {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        } else {
            bool = null;
        }
        ArrayList a = ev8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) ofaVar.c;
        String name = thread.getName();
        if (name != null) {
            List d = z13.d(stackTraceElementArr, 4);
            if (d != null) {
                arrayList.add(new y90(name, 4, d));
                if (z) {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        Thread key = next.getKey();
                        if (!key.equals(thread)) {
                            StackTraceElement[] n = nm4Var.n(next.getValue());
                            String name2 = key.getName();
                            if (name2 != null) {
                                it = it2;
                                List d2 = z13.d(n, 0);
                                if (d2 != null) {
                                    arrayList.add(new y90(name2, 0, d2));
                                } else {
                                    b8d.i("Null frames");
                                    return;
                                }
                            } else {
                                b8d.i("Null name");
                                return;
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                }
                List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                w90 c = z13.c(ofaVar, 0);
                x90 e = z13.e();
                List a2 = z13Var.a();
                if (a2 != null) {
                    obj.c = new t90(new u90(unmodifiableList, c, null, null, e, a2), null, null, bool, b, a, i);
                    obj.d = z13Var.b(i);
                    r90 a3 = obj.a();
                    Map map = h74Var.c;
                    aj2 aj2Var = this.d;
                    os2 os2Var = this.e;
                    u13 b2 = b(a(a3, aj2Var, os2Var, map), os2Var);
                    if (!z) {
                        ((e23) this.g.c).a(new ag7(this, b2, h74Var, equals, (byte) 16));
                        return;
                    } else {
                        this.b.e(b2, h74Var.a, equals);
                        return;
                    }
                }
                b8d.i("Null binaries");
                return;
            }
            b8d.i("Null frames");
            return;
        }
        b8d.i("Null name");
    }

    public final Task h(Executor executor, String str) {
        boolean z;
        TaskCompletionSource taskCompletionSource;
        ArrayList c = this.b.c();
        ArrayList arrayList = new ArrayList();
        int size = c.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            File file = (File) c.get(i);
            try {
                a23 a23Var = c23.g;
                String f = c23.f(file);
                a23Var.getClass();
                arrayList.add(new b90(a23.j(f), file.getName(), file));
            } catch (IOException e) {
                Log.w("FirebaseCrashlytics", "Could not load report file " + file + "; deleting", e);
                file.delete();
            }
            i = i2;
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj = arrayList.get(i3);
            i3++;
            b90 b90Var = (b90) obj;
            if (str == null || str.equals(b90Var.b)) {
                oa3 oa3Var = this.c;
                a90 a90Var = b90Var.a;
                if (a90Var.f == null || a90Var.g == null) {
                    rl4 b = this.f.b(true);
                    a90 a90Var2 = b90Var.a;
                    String str2 = b.a;
                    z80 a = a90Var2.a();
                    a.e = str2;
                    a90 a2 = a.a();
                    String str3 = b.b;
                    z80 a3 = a2.a();
                    a3.f = str3;
                    b90Var = new b90(a3.a(), b90Var.b, b90Var.c);
                }
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                ii9 ii9Var = oa3Var.a;
                synchronized (ii9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) ii9Var.i.b).getAndIncrement();
                        if (ii9Var.f.size() < ii9Var.e) {
                            aje ajeVar = aje.b;
                            ajeVar.h("Enqueueing report: " + b90Var.b);
                            ajeVar.h("Queue size: " + ii9Var.f.size());
                            ii9Var.g.execute(new wz1(ii9Var, b90Var, taskCompletionSource, (byte) 1));
                            ajeVar.h("Closing task for report: " + b90Var.b);
                            taskCompletionSource.trySetResult(b90Var);
                        } else {
                            ii9Var.a();
                            String str4 = "Dropping report due to queue being full: " + b90Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) ii9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(b90Var);
                        }
                    } else {
                        ii9Var.b(b90Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new zv9(this)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
