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
public final class yca {
    public final i13 a;
    public final l13 b;
    public final x93 c;
    public final si2 d;
    public final je4 e;
    public final sn5 f;
    public final oz6 g;

    public yca(i13 i13Var, l13 l13Var, x93 x93Var, si2 si2Var, je4 je4Var, sn5 sn5Var, oz6 oz6Var) {
        this.a = i13Var;
        this.b = l13Var;
        this.c = x93Var;
        this.d = si2Var;
        this.e = je4Var;
        this.f = sn5Var;
        this.g = oz6Var;
    }

    public static t90 a(t90 t90Var, si2 si2Var, je4 je4Var, Map map) {
        Map unmodifiableMap;
        s90 a = t90Var.a();
        String b = ((gd4) si2Var.c).b();
        if (b != null) {
            a.e = new ga0(b);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        bj4 bj4Var = (bj4) je4Var.d;
        if (isEmpty) {
            unmodifiableMap = ((rz5) ((AtomicMarkableReference) bj4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((rz5) ((AtomicMarkableReference) bj4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b2 = rz5.b(1024, (String) entry.getKey());
                if (hashMap.size() >= 64 && !hashMap.containsKey(b2)) {
                    i++;
                } else {
                    hashMap.put(b2, rz5.b(1024, (String) entry.getValue()));
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((rz5) ((AtomicMarkableReference) ((bj4) je4Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            u90 a2 = t90Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.c = a2.a();
        }
        return a.a();
    }

    public static d13 b(t90 t90Var, je4 je4Var) {
        List g = ((rd9) je4Var.f).g();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < g.size(); i++) {
            sp9 sp9Var = (sp9) g.get(i);
            sp9Var.getClass();
            ?? obj = new Object();
            kb0 kb0Var = (kb0) sp9Var;
            String str = kb0Var.e;
            if (str != null) {
                String str2 = kb0Var.b;
                if (str2 != null) {
                    obj.a = new ja0(str2, str);
                    String str3 = kb0Var.c;
                    if (str3 != null) {
                        obj.b = str3;
                        obj.c = kb0Var.d;
                        obj.d = kb0Var.f;
                        obj.e = (byte) (obj.e | 1);
                        arrayList.add(obj.a());
                    } else {
                        w3d.j("Null parameterKey");
                        return null;
                    }
                } else {
                    w3d.j("Null rolloutId");
                    return null;
                }
            } else {
                w3d.j("Null variantId");
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            return t90Var;
        }
        s90 a = t90Var.a();
        a.f = new ka0(arrayList);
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

    public static yca d(Context context, sn5 sn5Var, je4 je4Var, ds dsVar, si2 si2Var, je4 je4Var2, pk4 pk4Var, d19 d19Var, pk4 pk4Var2, zz2 zz2Var, oz6 oz6Var) {
        i13 i13Var = new i13(context, sn5Var, dsVar, pk4Var, d19Var);
        l13 l13Var = new l13(je4Var, d19Var, zz2Var);
        j13 j13Var = x93.b;
        i8c.b(context);
        return new yca(i13Var, l13Var, new x93(new le9(i8c.a().c(new q61(x93.c, x93.d)).a("FIREBASE_CRASHLYTICS_REPORT", new s44("json"), x93.e), d19Var.c(), pk4Var2)), si2Var, je4Var2, sn5Var, oz6Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    arrayList.add(new h90(str, str2));
                } else {
                    w3d.j("Null value");
                    return null;
                }
            } else {
                w3d.j("Null key");
                return null;
            }
        }
        Collections.sort(arrayList, new jo7((byte) 25));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        for (Object obj : list) {
            ApplicationExitInfo c = ou9.c(obj);
            if (c.getTimestamp() >= lastModified && predicate.test(c)) {
                return c;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, k64 k64Var, boolean z) {
        Boolean bool;
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = k64Var.b;
        i13 i13Var = this.a;
        Context context = i13Var.a;
        int i = context.getResources().getConfiguration().orientation;
        pk4 pk4Var = i13Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        nba nbaVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            nbaVar = new nba(th3.getLocalizedMessage(), th3.getClass().getName(), pk4Var.o(th3.getStackTrace()), nbaVar);
        }
        ?? obj = new Object();
        obj.b = str;
        obj.a = j;
        boolean z2 = true;
        obj.g = (byte) (obj.g | 1);
        w03 b = ar8.a.b(context);
        int i2 = ((da0) b).c;
        if (i2 > 0) {
            if (i2 == 100) {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        } else {
            bool = null;
        }
        ArrayList a = ar8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) nbaVar.c;
        String name = thread.getName();
        if (name != null) {
            List d = i13.d(stackTraceElementArr, 4);
            if (d != null) {
                arrayList.add(new aa0(name, 4, d));
                if (z) {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        Thread key = next.getKey();
                        if (!key.equals(thread)) {
                            StackTraceElement[] o = pk4Var.o(next.getValue());
                            String name2 = key.getName();
                            if (name2 != null) {
                                it = it2;
                                List d2 = i13.d(o, 0);
                                if (d2 != null) {
                                    arrayList.add(new aa0(name2, 0, d2));
                                } else {
                                    w3d.j("Null frames");
                                    return;
                                }
                            } else {
                                w3d.j("Null name");
                                return;
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                }
                List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                y90 c = i13.c(nbaVar, 0);
                z90 e = i13.e();
                List a2 = i13Var.a();
                if (a2 != null) {
                    obj.c = new v90(new w90(unmodifiableList, c, null, null, e, a2), null, null, bool, b, a, i);
                    obj.d = i13Var.b(i);
                    t90 a3 = obj.a();
                    Map map = k64Var.c;
                    si2 si2Var = this.d;
                    je4 je4Var = this.e;
                    d13 b2 = b(a(a3, si2Var, je4Var, map), je4Var);
                    if (!z) {
                        ((n13) this.g.c).a(new pd7(this, b2, k64Var, equals, (byte) 13));
                        return;
                    } else {
                        this.b.e(b2, k64Var.a, equals);
                        return;
                    }
                }
                w3d.j("Null binaries");
                return;
            }
            w3d.j("Null frames");
            return;
        }
        w3d.j("Null name");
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
                j13 j13Var = l13.g;
                String f = l13.f(file);
                j13Var.getClass();
                arrayList.add(new d90(j13.j(f), file.getName(), file));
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
            d90 d90Var = (d90) obj;
            if (str == null || str.equals(d90Var.b)) {
                x93 x93Var = this.c;
                c90 c90Var = d90Var.a;
                if (c90Var.f == null || c90Var.g == null) {
                    tj4 b = this.f.b(true);
                    c90 c90Var2 = d90Var.a;
                    String str2 = b.a;
                    b90 a = c90Var2.a();
                    a.e = str2;
                    c90 a2 = a.a();
                    String str3 = b.b;
                    b90 a3 = a2.a();
                    a3.f = str3;
                    d90Var = new d90(a3.a(), d90Var.b, d90Var.c);
                }
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                le9 le9Var = x93Var.a;
                synchronized (le9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) le9Var.i.b).getAndIncrement();
                        if (le9Var.f.size() < le9Var.e) {
                            dee deeVar = dee.b;
                            deeVar.h("Enqueueing report: " + d90Var.b);
                            deeVar.h("Queue size: " + le9Var.f.size());
                            le9Var.g.execute(new uz1(le9Var, d90Var, taskCompletionSource, (byte) 1));
                            deeVar.h("Closing task for report: " + d90Var.b);
                            taskCompletionSource.trySetResult(d90Var);
                        } else {
                            le9Var.a();
                            String str4 = "Dropping report due to queue being full: " + d90Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) le9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(d90Var);
                        }
                    } else {
                        le9Var.b(d90Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new ou9(this)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
