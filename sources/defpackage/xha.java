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
public final class xha {
    public final h23 a;
    public final k23 b;
    public final wa3 c;
    public final jj2 d;
    public final ws2 e;
    public final lr5 f;
    public final x27 g;

    public xha(h23 h23Var, k23 k23Var, wa3 wa3Var, jj2 jj2Var, ws2 ws2Var, lr5 lr5Var, x27 x27Var) {
        this.a = h23Var;
        this.b = k23Var;
        this.c = wa3Var;
        this.d = jj2Var;
        this.e = ws2Var;
        this.f = lr5Var;
        this.g = x27Var;
    }

    public static ba0 a(ba0 ba0Var, jj2 jj2Var, ws2 ws2Var, Map map) {
        Map unmodifiableMap;
        aa0 a = ba0Var.a();
        String b = ((mf4) jj2Var.c).b();
        if (b != null) {
            a.e = new oa0(b);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        hl4 hl4Var = (hl4) ws2Var.d;
        if (isEmpty) {
            unmodifiableMap = ((j36) ((AtomicMarkableReference) hl4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((j36) ((AtomicMarkableReference) hl4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b2 = j36.b(1024, (String) entry.getKey());
                if (hashMap.size() >= 64 && !hashMap.containsKey(b2)) {
                    i++;
                } else {
                    hashMap.put(b2, j36.b(1024, (String) entry.getValue()));
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((j36) ((AtomicMarkableReference) ((hl4) ws2Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            ca0 a2 = ba0Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.c = a2.a();
        }
        return a.a();
    }

    public static c23 b(ba0 ba0Var, ws2 ws2Var) {
        List g = ((xp7) ws2Var.f).g();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < g.size(); i++) {
            nu9 nu9Var = (nu9) g.get(i);
            nu9Var.getClass();
            ?? obj = new Object();
            sb0 sb0Var = (sb0) nu9Var;
            String str = sb0Var.e;
            if (str != null) {
                String str2 = sb0Var.b;
                if (str2 != null) {
                    obj.a = new ra0(str2, str);
                    String str3 = sb0Var.c;
                    if (str3 != null) {
                        obj.b = str3;
                        obj.c = sb0Var.d;
                        obj.d = sb0Var.f;
                        obj.e = (byte) (obj.e | 1);
                        arrayList.add(obj.a());
                    } else {
                        t8d.i("Null parameterKey");
                        return null;
                    }
                } else {
                    t8d.i("Null rolloutId");
                    return null;
                }
            } else {
                t8d.i("Null variantId");
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            return ba0Var;
        }
        aa0 a = ba0Var.a();
        a.f = new sa0(arrayList);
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

    public static xha d(Context context, lr5 lr5Var, qg4 qg4Var, cs csVar, jj2 jj2Var, ws2 ws2Var, bq4 bq4Var, rd1 rd1Var, bq4 bq4Var2, x03 x03Var, x27 x27Var) {
        h23 h23Var = new h23(context, lr5Var, csVar, bq4Var, rd1Var);
        k23 k23Var = new k23(qg4Var, rd1Var, x03Var);
        i23 i23Var = wa3.b;
        pdc.b(context);
        return new xha(h23Var, k23Var, new wa3(new oj9(pdc.a().c(new z61(wa3.c, wa3.d)).a("FIREBASE_CRASHLYTICS_REPORT", new x54("json"), wa3.e), rd1Var.c(), bq4Var2)), jj2Var, ws2Var, lr5Var, x27Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    arrayList.add(new p90(str, str2));
                } else {
                    t8d.i("Null value");
                    return null;
                }
            } else {
                t8d.i("Null key");
                return null;
            }
        }
        Collections.sort(arrayList, new or7((byte) 28));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        for (Object obj : list) {
            ApplicationExitInfo d = xw9.d(obj);
            if (d.getTimestamp() >= lastModified && predicate.test(d)) {
                return d;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, o74 o74Var, boolean z) {
        Boolean bool;
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = o74Var.b;
        h23 h23Var = this.a;
        Context context = h23Var.a;
        int i = context.getResources().getConfiguration().orientation;
        bq4 bq4Var = h23Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        k7d k7dVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            k7dVar = new k7d(th3.getLocalizedMessage(), th3.getClass().getName(), bq4Var.p(th3.getStackTrace()), k7dVar);
        }
        ?? obj = new Object();
        obj.b = str;
        obj.a = j;
        boolean z2 = true;
        obj.g = (byte) (obj.g | 1);
        v13 b = fw8.a.b(context);
        int i2 = ((la0) b).c;
        if (i2 > 0) {
            if (i2 == 100) {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        } else {
            bool = null;
        }
        ArrayList a = fw8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) k7dVar.c;
        String name = thread.getName();
        if (name != null) {
            List d = h23.d(stackTraceElementArr, 4);
            if (d != null) {
                arrayList.add(new ia0(name, 4, d));
                if (z) {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        Thread key = next.getKey();
                        if (!key.equals(thread)) {
                            StackTraceElement[] p = bq4Var.p(next.getValue());
                            String name2 = key.getName();
                            if (name2 != null) {
                                it = it2;
                                List d2 = h23.d(p, 0);
                                if (d2 != null) {
                                    arrayList.add(new ia0(name2, 0, d2));
                                } else {
                                    t8d.i("Null frames");
                                    return;
                                }
                            } else {
                                t8d.i("Null name");
                                return;
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                }
                List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                ga0 c = h23.c(k7dVar, 0);
                ha0 e = h23.e();
                List a2 = h23Var.a();
                if (a2 != null) {
                    obj.c = new da0(new ea0(unmodifiableList, c, null, null, e, a2), null, null, bool, b, a, i);
                    obj.d = h23Var.b(i);
                    ba0 a3 = obj.a();
                    Map map = o74Var.c;
                    jj2 jj2Var = this.d;
                    ws2 ws2Var = this.e;
                    c23 b2 = b(a(a3, jj2Var, ws2Var, map), ws2Var);
                    if (!z) {
                        ((m23) this.g.c).a(new nh7(this, b2, o74Var, equals, (byte) 15));
                        return;
                    } else {
                        this.b.e(b2, o74Var.a, equals);
                        return;
                    }
                }
                t8d.i("Null binaries");
                return;
            }
            t8d.i("Null frames");
            return;
        }
        t8d.i("Null name");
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
                i23 i23Var = k23.g;
                String f = k23.f(file);
                i23Var.getClass();
                arrayList.add(new l90(i23.j(f), file.getName(), file));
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
            l90 l90Var = (l90) obj;
            if (str == null || str.equals(l90Var.b)) {
                wa3 wa3Var = this.c;
                k90 k90Var = l90Var.a;
                if (k90Var.f == null || k90Var.g == null) {
                    xl4 b = this.f.b(true);
                    k90 k90Var2 = l90Var.a;
                    String str2 = b.a;
                    j90 a = k90Var2.a();
                    a.e = str2;
                    k90 a2 = a.a();
                    String str3 = b.b;
                    j90 a3 = a2.a();
                    a3.f = str3;
                    l90Var = new l90(a3.a(), l90Var.b, l90Var.c);
                }
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                oj9 oj9Var = wa3Var.a;
                synchronized (oj9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) oj9Var.i.b).getAndIncrement();
                        if (oj9Var.f.size() < oj9Var.e) {
                            rje rjeVar = rje.b;
                            rjeVar.g("Enqueueing report: " + l90Var.b);
                            rjeVar.g("Queue size: " + oj9Var.f.size());
                            oj9Var.g.execute(new b02(oj9Var, l90Var, taskCompletionSource, (byte) 1));
                            rjeVar.g("Closing task for report: " + l90Var.b);
                            taskCompletionSource.trySetResult(l90Var);
                        } else {
                            oj9Var.a();
                            String str4 = "Dropping report due to queue being full: " + l90Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) oj9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(l90Var);
                        }
                    } else {
                        oj9Var.b(l90Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new xw9(this)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
