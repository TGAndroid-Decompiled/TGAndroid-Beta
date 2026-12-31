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
public final class xda {
    public final k03 a;
    public final n03 b;
    public final c93 c;
    public final uh2 d;
    public final xf4 e;
    public final hp5 f;
    public final f17 g;

    public xda(k03 k03Var, n03 n03Var, c93 c93Var, uh2 uh2Var, xf4 xf4Var, hp5 hp5Var, f17 f17Var) {
        this.a = k03Var;
        this.b = n03Var;
        this.c = c93Var;
        this.d = uh2Var;
        this.e = xf4Var;
        this.f = hp5Var;
        this.g = f17Var;
    }

    public static qa0 a(qa0 qa0Var, uh2 uh2Var, xf4 xf4Var, Map map) {
        Map unmodifiableMap;
        pa0 a = qa0Var.a();
        String c = ((re4) uh2Var.c).c();
        if (c != null) {
            a.f = new db0(c);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        gk4 gk4Var = (gk4) xf4Var.d;
        if (isEmpty) {
            unmodifiableMap = ((h16) ((AtomicMarkableReference) gk4Var.c).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((h16) ((AtomicMarkableReference) gk4Var.c).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b = h16.b(1024, (String) entry.getKey());
                if (hashMap.size() >= 64 && !hashMap.containsKey(b)) {
                    i++;
                } else {
                    hashMap.put(b, h16.b(1024, (String) entry.getValue()));
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((h16) ((AtomicMarkableReference) ((gk4) xf4Var.e).c).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            ra0 a2 = qa0Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.d = a2.a();
        }
        return a.a();
    }

    public static f03 b(qa0 qa0Var, xf4 xf4Var) {
        List a = ((zh2) xf4Var.f).a();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < a.size(); i++) {
            sq9 sq9Var = (sq9) a.get(i);
            sq9Var.getClass();
            ?? obj = new Object();
            hc0 hc0Var = (hc0) sq9Var;
            String str = hc0Var.e;
            if (str != null) {
                String str2 = hc0Var.b;
                if (str2 != null) {
                    obj.a = new gb0(str2, str);
                    String str3 = hc0Var.c;
                    if (str3 != null) {
                        obj.b = str3;
                        obj.c = hc0Var.d;
                        obj.d = hc0Var.f;
                        obj.e = (byte) (obj.e | 1);
                        arrayList.add(obj.a());
                    } else {
                        scg.i("Null parameterKey");
                        return null;
                    }
                } else {
                    scg.i("Null rolloutId");
                    return null;
                }
            } else {
                scg.i("Null variantId");
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            return qa0Var;
        }
        pa0 a2 = qa0Var.a();
        a2.g = new hb0(arrayList);
        return a2.a();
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

    public static xda d(Context context, hp5 hp5Var, xf4 xf4Var, rs rsVar, uh2 uh2Var, xf4 xf4Var2, nw3 nw3Var, n39 n39Var, oj3 oj3Var, bz2 bz2Var, f17 f17Var) {
        k03 k03Var = new k03(context, hp5Var, rsVar, nw3Var, n39Var);
        n03 n03Var = new n03(xf4Var, n39Var, bz2Var);
        l03 l03Var = c93.b;
        ocf.b(context);
        return new xda(k03Var, n03Var, new c93(new fg9(ocf.a().c(new y61(c93.c, c93.d)).a("FIREBASE_CRASHLYTICS_REPORT", new y44("json"), c93.e), n39Var.c(), oj3Var)), uh2Var, xf4Var2, hp5Var, f17Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    arrayList.add(new ea0(str, str2));
                } else {
                    scg.i("Null value");
                    return null;
                }
            } else {
                scg.i("Null key");
                return null;
            }
        }
        Collections.sort(arrayList, new mx9((byte) 7));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        for (Object obj : list) {
            ApplicationExitInfo a = qba.a(obj);
            if (a.getTimestamp() >= lastModified && predicate.test(a)) {
                return a;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, m64 m64Var, boolean z) {
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = m64Var.b;
        k03 k03Var = this.a;
        Context context = k03Var.a;
        int i = context.getResources().getConfiguration().orientation;
        nw3 nw3Var = k03Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        Boolean bool = null;
        r7g r7gVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            r7gVar = new r7g(th3.getLocalizedMessage(), th3.getClass().getName(), nw3Var.r(th3.getStackTrace()), r7gVar, false);
        }
        r7g r7gVar2 = r7gVar;
        ?? obj = new Object();
        obj.c = str;
        obj.b = j;
        boolean z2 = true;
        obj.a = (byte) (obj.a | 1);
        yz2 b = qt8.a.b(context);
        int i2 = ((ab0) b).c;
        if (i2 > 0) {
            if (i2 == 100) {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        }
        Boolean bool2 = bool;
        ArrayList a = qt8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) r7gVar2.c;
        String name = thread.getName();
        if (name != null) {
            List d = k03.d(stackTraceElementArr, 4);
            if (d != null) {
                arrayList.add(new xa0(name, 4, d));
                if (z) {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        Thread key = next.getKey();
                        if (!key.equals(thread)) {
                            StackTraceElement[] r = nw3Var.r(next.getValue());
                            String name2 = key.getName();
                            if (name2 != null) {
                                it = it2;
                                List d2 = k03.d(r, 0);
                                if (d2 != null) {
                                    arrayList.add(new xa0(name2, 0, d2));
                                } else {
                                    scg.i("Null frames");
                                    return;
                                }
                            } else {
                                scg.i("Null name");
                                return;
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                }
                List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                va0 c = k03.c(r7gVar2, 0);
                wa0 e = k03.e();
                List a2 = k03Var.a();
                if (a2 != null) {
                    obj.d = new sa0(new ta0(unmodifiableList, c, null, null, e, a2), null, null, bool2, b, a, i);
                    obj.e = k03Var.b(i);
                    qa0 a3 = obj.a();
                    Map map = m64Var.c;
                    uh2 uh2Var = this.d;
                    xf4 xf4Var = this.e;
                    f03 b2 = b(a(a3, uh2Var, xf4Var, map), xf4Var);
                    if (!z) {
                        ((p03) this.g.c).a(new jf7(this, b2, m64Var, equals, (byte) 15));
                        return;
                    } else {
                        this.b.e(b2, m64Var.a, equals);
                        return;
                    }
                }
                scg.i("Null binaries");
                return;
            }
            scg.i("Null frames");
            return;
        }
        scg.i("Null name");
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
                l03 l03Var = n03.g;
                String f = n03.f(file);
                l03Var.getClass();
                arrayList.add(new aa0(l03.j(f), file.getName(), file));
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
            aa0 aa0Var = (aa0) obj;
            if (str == null || str.equals(aa0Var.b)) {
                c93 c93Var = this.c;
                z90 z90Var = aa0Var.a;
                if (z90Var.f == null || z90Var.g == null) {
                    wk4 b = this.f.b(true);
                    z90 z90Var2 = aa0Var.a;
                    String str2 = b.a;
                    y90 a = z90Var2.a();
                    a.e = str2;
                    z90 a2 = a.a();
                    String str3 = b.b;
                    y90 a3 = a2.a();
                    a3.f = str3;
                    aa0Var = new aa0(a3.a(), aa0Var.b, aa0Var.c);
                }
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                fg9 fg9Var = c93Var.a;
                synchronized (fg9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) fg9Var.i.b).getAndIncrement();
                        if (fg9Var.f.size() < fg9Var.e) {
                            qci qciVar = qci.d;
                            qciVar.g("Enqueueing report: " + aa0Var.b);
                            qciVar.g("Queue size: " + fg9Var.f.size());
                            fg9Var.g.execute(new ty1(fg9Var, aa0Var, taskCompletionSource, (byte) 1));
                            qciVar.g("Closing task for report: " + aa0Var.b);
                            taskCompletionSource.trySetResult(aa0Var);
                        } else {
                            fg9Var.a();
                            String str4 = "Dropping report due to queue being full: " + aa0Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) fg9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(aa0Var);
                        }
                    } else {
                        fg9Var.b(aa0Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new qba(this, (byte) 4)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
