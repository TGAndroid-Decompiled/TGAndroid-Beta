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
public final class zea {
    public final g13 a;
    public final j13 b;
    public final v93 c;
    public final ni2 d;
    public final as2 e;
    public final yo5 f;
    public final u07 g;

    public zea(g13 g13Var, j13 j13Var, v93 v93Var, ni2 ni2Var, as2 as2Var, yo5 yo5Var, u07 u07Var) {
        this.a = g13Var;
        this.b = j13Var;
        this.c = v93Var;
        this.d = ni2Var;
        this.e = as2Var;
        this.f = yo5Var;
        this.g = u07Var;
    }

    public static d90 a(d90 d90Var, ni2 ni2Var, as2 as2Var, Map map) {
        Map unmodifiableMap;
        c90 a = d90Var.a();
        String b = ((ae4) ni2Var.c).b();
        if (b != null) {
            a.e = new q90(b);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        wj4 wj4Var = (wj4) as2Var.d;
        if (isEmpty) {
            unmodifiableMap = ((w06) ((AtomicMarkableReference) wj4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((w06) ((AtomicMarkableReference) wj4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b2 = w06.b(1024, (String) entry.getKey());
                if (hashMap.size() >= 64 && !hashMap.containsKey(b2)) {
                    i++;
                } else {
                    hashMap.put(b2, w06.b(1024, (String) entry.getValue()));
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((w06) ((AtomicMarkableReference) ((wj4) as2Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            e90 a2 = d90Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.c = a2.a();
        }
        return a.a();
    }

    public static b13 b(d90 d90Var, as2 as2Var) {
        List g = ((hm4) as2Var.f).g();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < g.size(); i++) {
            pr9 pr9Var = (pr9) g.get(i);
            pr9Var.getClass();
            ?? obj = new Object();
            ua0 ua0Var = (ua0) pr9Var;
            String str = ua0Var.e;
            if (str != null) {
                String str2 = ua0Var.b;
                if (str2 != null) {
                    obj.a = new t90(str2, str);
                    String str3 = ua0Var.c;
                    if (str3 != null) {
                        obj.b = str3;
                        obj.c = ua0Var.d;
                        obj.d = ua0Var.f;
                        obj.e = (byte) (obj.e | 1);
                        arrayList.add(obj.a());
                    } else {
                        p5d.j("Null parameterKey");
                        return null;
                    }
                } else {
                    p5d.j("Null rolloutId");
                    return null;
                }
            } else {
                p5d.j("Null variantId");
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            return d90Var;
        }
        c90 a = d90Var.a();
        a.f = new u90(arrayList);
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

    public static zea d(Context context, yo5 yo5Var, df4 df4Var, cr crVar, ni2 ni2Var, as2 as2Var, jl4 jl4Var, uc1 uc1Var, jl4 jl4Var2, xz2 xz2Var, u07 u07Var) {
        g13 g13Var = new g13(context, yo5Var, crVar, jl4Var, uc1Var);
        j13 j13Var = new j13(df4Var, uc1Var, xz2Var);
        h13 h13Var = v93.b;
        hac.b(context);
        return new zea(g13Var, j13Var, new v93(new jg9(hac.a().c(new c61(v93.c, v93.d)).a("FIREBASE_CRASHLYTICS_REPORT", new v44("json"), v93.e), uc1Var.c(), jl4Var2)), ni2Var, as2Var, yo5Var, u07Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    arrayList.add(new r80(str, str2));
                } else {
                    p5d.j("Null value");
                    return null;
                }
            } else {
                p5d.j("Null key");
                return null;
            }
        }
        Collections.sort(arrayList, new wp7((byte) 25));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        for (Object obj : list) {
            ApplicationExitInfo c = aw9.c(obj);
            if (c.getTimestamp() >= lastModified && predicate.test(c)) {
                return c;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, m64 m64Var, boolean z) {
        Boolean bool;
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = m64Var.b;
        g13 g13Var = this.a;
        Context context = g13Var.a;
        int i = context.getResources().getConfiguration().orientation;
        jl4 jl4Var = g13Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        oda odaVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            odaVar = new oda(th3.getLocalizedMessage(), th3.getClass().getName(), jl4Var.n(th3.getStackTrace()), odaVar);
        }
        ?? obj = new Object();
        obj.b = str;
        obj.a = j;
        boolean z2 = true;
        obj.g = (byte) (obj.g | 1);
        u03 b = ct8.a.b(context);
        int i2 = ((n90) b).c;
        if (i2 > 0) {
            if (i2 == 100) {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        } else {
            bool = null;
        }
        ArrayList a = ct8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) odaVar.c;
        String name = thread.getName();
        if (name != null) {
            List d = g13.d(stackTraceElementArr, 4);
            if (d != null) {
                arrayList.add(new k90(name, 4, d));
                if (z) {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        Thread key = next.getKey();
                        if (!key.equals(thread)) {
                            StackTraceElement[] n = jl4Var.n(next.getValue());
                            String name2 = key.getName();
                            if (name2 != null) {
                                it = it2;
                                List d2 = g13.d(n, 0);
                                if (d2 != null) {
                                    arrayList.add(new k90(name2, 0, d2));
                                } else {
                                    p5d.j("Null frames");
                                    return;
                                }
                            } else {
                                p5d.j("Null name");
                                return;
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                }
                List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                i90 c = g13.c(odaVar, 0);
                j90 e = g13.e();
                List a2 = g13Var.a();
                if (a2 != null) {
                    obj.c = new f90(new g90(unmodifiableList, c, null, null, e, a2), null, null, bool, b, a, i);
                    obj.d = g13Var.b(i);
                    d90 a3 = obj.a();
                    Map map = m64Var.c;
                    ni2 ni2Var = this.d;
                    as2 as2Var = this.e;
                    b13 b2 = b(a(a3, ni2Var, as2Var, map), as2Var);
                    if (!z) {
                        ((l13) this.g.c).a(new we7(this, b2, m64Var, equals, (byte) 14));
                        return;
                    } else {
                        this.b.e(b2, m64Var.a, equals);
                        return;
                    }
                }
                p5d.j("Null binaries");
                return;
            }
            p5d.j("Null frames");
            return;
        }
        p5d.j("Null name");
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
                h13 h13Var = j13.g;
                String f = j13.f(file);
                h13Var.getClass();
                arrayList.add(new n80(h13.j(f), file.getName(), file));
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
            n80 n80Var = (n80) obj;
            if (str == null || str.equals(n80Var.b)) {
                v93 v93Var = this.c;
                m80 m80Var = n80Var.a;
                if (m80Var.f == null || m80Var.g == null) {
                    nk4 b = this.f.b(true);
                    m80 m80Var2 = n80Var.a;
                    String str2 = b.a;
                    l80 a = m80Var2.a();
                    a.e = str2;
                    m80 a2 = a.a();
                    String str3 = b.b;
                    l80 a3 = a2.a();
                    a3.f = str3;
                    n80Var = new n80(a3.a(), n80Var.b, n80Var.c);
                }
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                jg9 jg9Var = v93Var.a;
                synchronized (jg9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) jg9Var.i.b).getAndIncrement();
                        if (jg9Var.f.size() < jg9Var.e) {
                            jge jgeVar = jge.b;
                            jgeVar.g("Enqueueing report: " + n80Var.b);
                            jgeVar.g("Queue size: " + jg9Var.f.size());
                            jg9Var.g.execute(new jz1(jg9Var, n80Var, taskCompletionSource, (byte) 1));
                            jgeVar.g("Closing task for report: " + n80Var.b);
                            taskCompletionSource.trySetResult(n80Var);
                        } else {
                            jg9Var.a();
                            String str4 = "Dropping report due to queue being full: " + n80Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) jg9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(n80Var);
                        }
                    } else {
                        jg9Var.b(n80Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new aw9(this)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
