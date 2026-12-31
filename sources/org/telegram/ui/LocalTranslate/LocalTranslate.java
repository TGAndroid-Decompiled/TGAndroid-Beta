package org.telegram.ui.LocalTranslate;

import android.app.Dialog;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class LocalTranslate {
    public static int a = -1;
    public static Thread c;
    public static long d;
    public static long e;
    public static String f;
    public static boolean g;
    public static id1 j;
    public static long l;
    public static final LinkedList b = new LinkedList();
    public static final LinkedHashSet h = new LinkedHashSet();
    public static final ArrayList i = new ArrayList();
    public static final hp3 k = new hp3((byte) 23);

    public static void a(LinkedHashSet linkedHashSet, String str) {
        if (str != null && !"core".equals(str)) {
            int indexOf = str.indexOf(95);
            if (indexOf > 0) {
                str = str.substring(0, indexOf);
            }
            String[] strArr = cf6.a;
            for (int i2 = 0; i2 < 82; i2++) {
                if (strArr[i2].equals(str)) {
                    linkedHashSet.add(str);
                    return;
                }
            }
        }
    }

    public static void b(rjf rjfVar, String str) {
        if (TextUtils.isEmpty(str)) {
            rjfVar.a(null, Float.valueOf(0.0f));
        } else {
            t26.c(str, new sv3(str, rjfVar, (byte) 22), new ne6(rjfVar), false);
        }
    }

    public static String c(LinkedHashSet linkedHashSet) {
        int i2;
        StringBuilder sb = new StringBuilder();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(paf.A0(paf.H0(str, null, null)));
        }
        if (linkedHashSet.size() > 1) {
            i2 = 2131744125;
        } else {
            i2 = 2131744126;
        }
        return rf6.a0(null, null, i2, sb.toString());
    }

    public static void d(String str, String str2, Runnable runnable, Runnable runnable2) {
        String i2 = i(str);
        String i3 = i(str2);
        if (i2 != null && i3 != null) {
            String[] o = cf6.o(i2, i3);
            if (cf6.b(o)) {
                runnable.run();
                return;
            } else if (!cf6.e()) {
                runnable2.run();
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - l >= 3000) {
                    l = currentTimeMillis;
                    e T = LaunchActivity.T();
                    if (T != null) {
                        boolean b2 = cf6.b(cf6.s(i2));
                        boolean b3 = cf6.b(cf6.u(i3));
                        if (T instanceof ute) {
                            ute uteVar = (ute) T;
                            if (b2) {
                                i2 = null;
                            }
                            uteVar.h = i2;
                            uteVar.k0();
                            if (!b3) {
                                T.presentFragment(new hcf(i3));
                                return;
                            }
                            return;
                        }
                        ute uteVar2 = new ute();
                        if (!b2) {
                            uteVar2.h = i2;
                            uteVar2.k0();
                        }
                        if (!b3) {
                            T.presentFragment(uteVar2, false, true);
                            pm.i3(new b36(uteVar2, i3, (byte) 23), 50L);
                            return;
                        }
                        T.presentFragment(uteVar2);
                        return;
                    }
                    return;
                }
                return;
            } else {
                LinkedHashSet linkedHashSet = h;
                boolean isEmpty = linkedHashSet.isEmpty();
                linkedHashSet.addAll(Arrays.asList(cf6.l(o)));
                i.add(new te6(o, runnable, runnable2));
                if (isEmpty) {
                    cf6.a(k);
                }
                cf6.g(o, new un0((byte) 17));
                n();
                return;
            }
        }
        runnable2.run();
    }

    public static void e() {
        long j2 = e;
        if (j2 != 0) {
            nativeFree(j2);
        }
        long j3 = d;
        if (j3 != 0) {
            nativeCoreFree(j3);
        }
        d = 0L;
        e = 0L;
        f = null;
    }

    public static boolean f(int r5, java.lang.String r6) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LocalTranslate.LocalTranslate.f(int, java.lang.String):boolean");
    }

    public static boolean g() {
        if (!h() || !gg7.g1().getBoolean("translate_on_device", false)) {
            return false;
        }
        return true;
    }

    public static boolean h() {
        int i2 = a;
        if (i2 < 0) {
            try {
                i2 = nativeVersion();
                a = i2;
            } catch (Throwable unused) {
                a = 0;
                i2 = 0;
            }
        }
        if (i2 <= 0) {
            return false;
        }
        return true;
    }

    public static String i(String str) {
        if (!TextUtils.isEmpty(str)) {
            String[] strArr = cf6.a;
            if (str != null && !str.isEmpty()) {
                String replace = str.toLowerCase(Locale.ROOT).replace('_', '-');
                HashMap hashMap = cf6.b;
                String str2 = (String) hashMap.get(replace);
                if (str2 != null) {
                    return str2;
                }
                int indexOf = replace.indexOf(45);
                if (indexOf > 0) {
                    replace = replace.substring(0, indexOf);
                }
                String str3 = (String) hashMap.get(replace);
                if (str3 != null) {
                    replace = str3;
                }
                String[] strArr2 = cf6.a;
                for (int i2 = 0; i2 < 82; i2++) {
                    if (strArr2[i2].equals(replace)) {
                        return replace;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static void j() {
        LinkedList linkedList = b;
        synchronized (linkedList) {
            g = true;
            if (c == null) {
                e();
                g = false;
            } else {
                linkedList.notifyAll();
            }
        }
    }

    public static java.lang.String k(defpackage.re6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LocalTranslate.LocalTranslate.k(re6):java.lang.String");
    }

    public static zv5 l(String str, String str2, String str3, boolean z, pe6 pe6Var) {
        cf6.q();
        re6 re6Var = new re6(i(str), i(str2), str3, pe6Var);
        LinkedList linkedList = b;
        synchronized (linkedList) {
            if (z) {
                linkedList.addFirst(re6Var);
            } else {
                linkedList.addLast(re6Var);
            }
            if (c == null) {
                Thread thread = new Thread(new hp3((byte) 25), "LocalTranslate");
                c = thread;
                thread.setPriority(5);
                c.start();
            }
            linkedList.notifyAll();
        }
        return new zv5(re6Var, (byte) 13);
    }

    public static b36 m(TLRPC.TL_textWithEntities tL_textWithEntities, String str, String str2, boolean z, se6 se6Var) {
        ArrayList arrayList = new ArrayList();
        String n = ye6.n(tL_textWithEntities.text, tL_textWithEntities.entities, arrayList);
        String i2 = i(str);
        String i3 = i(str2);
        qe6 qe6Var = new qe6(tL_textWithEntities, arrayList, i2, i3, se6Var);
        return new b36(qe6Var, l(i2, i3, n, z, new oe6(qe6Var, se6Var)), (byte) 24);
    }

    public static void n() {
        LinkedHashSet linkedHashSet = h;
        if (!linkedHashSet.isEmpty()) {
            String[] strArr = (String[]) linkedHashSet.toArray(new String[0]);
            if (cf6.d(strArr)) {
                id1 id1Var = j;
                if (id1Var == null) {
                    e T = LaunchActivity.T();
                    if (T != null && T.getContext() != null) {
                        hp3 hp3Var = new hp3((byte) 24);
                        Dialog visibleDialog = T.getVisibleDialog();
                        if ((visibleDialog instanceof sy0) && visibleDialog.isShowing()) {
                            sy0 sy0Var = (sy0) visibleDialog;
                            if (sy0Var.H != null) {
                                id1 id1Var2 = new id1(sy0Var.getContext(), sy0Var.H, T.getResourceProvider(), null, hp3Var);
                                id1Var2.b = false;
                                j = id1Var2;
                                id1Var = id1Var2;
                            }
                        }
                        id1 id1Var3 = new id1(T, null, hp3Var);
                        j = id1Var3;
                        id1Var = id1Var3;
                    } else {
                        return;
                    }
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                for (String str : strArr) {
                    a(linkedHashSet2, str);
                }
                if (linkedHashSet2.isEmpty()) {
                    ArrayList arrayList = i;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        for (String str2 : ((te6) obj).a) {
                            a(linkedHashSet2, str2);
                        }
                    }
                }
                String c2 = c(linkedHashSet2);
                id1Var.g = c2;
                w31 w31Var = (w31) id1Var.i;
                if (w31Var != null) {
                    w31Var.setMultilineTitle(c2);
                }
                long[] p = cf6.p(strArr);
                j.f(p[0], p[1], true);
            }
        }
    }

    private static native void nativeCoreFree(long j2);

    private static native long nativeCoreLoad(String str);

    private static native void nativeFree(long j2);

    private static native long nativeLoad(long j2, String str, String str2, String str3, String str4);

    private static native void nativeStreamFree(long j2);

    private static native long nativeStreamNew(long j2, byte[] bArr, boolean z, int i2, int i3);

    private static native byte[] nativeStreamNext(long j2);

    private static native int nativeVersion();
}
