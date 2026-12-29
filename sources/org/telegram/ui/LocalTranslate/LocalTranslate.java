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
    public static xd1 j;
    public static long l;
    public static final LinkedList b = new LinkedList();
    public static final LinkedHashSet h = new LinkedHashSet();
    public static final ArrayList i = new ArrayList();
    public static final xq3 k = new xq3((byte) 23);

    public static void a(LinkedHashSet linkedHashSet, String str) {
        if (str != null && !"core".equals(str)) {
            int indexOf = str.indexOf(95);
            if (indexOf > 0) {
                str = str.substring(0, indexOf);
            }
            String[] strArr = qi6.a;
            for (int i2 = 0; i2 < 82; i2++) {
                if (strArr[i2].equals(str)) {
                    linkedHashSet.add(str);
                    return;
                }
            }
        }
    }

    public static void b(nbf nbfVar, String str) {
        if (TextUtils.isEmpty(str)) {
            nbfVar.a(null, Float.valueOf(0.0f));
        } else {
            e66.c(str, new jx3(str, nbfVar, (byte) 22), new bi6(nbfVar), false);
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
            sb.append(h2f.B0(h2f.H0(str, null, null)));
        }
        if (linkedHashSet.size() > 1) {
            i2 = 2131744127;
        } else {
            i2 = 2131744128;
        }
        return fj6.a0(null, null, i2, sb.toString());
    }

    public static void d(String str, String str2, Runnable runnable, Runnable runnable2) {
        String i2 = i(str);
        String i3 = i(str2);
        if (i2 != null && i3 != null) {
            String[] o = qi6.o(i2, i3);
            if (qi6.b(o)) {
                runnable.run();
                return;
            } else if (!qi6.e()) {
                runnable2.run();
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - l >= 3000) {
                    l = currentTimeMillis;
                    e T = LaunchActivity.T();
                    if (T != null) {
                        boolean b2 = qi6.b(qi6.s(i2));
                        boolean b3 = qi6.b(qi6.u(i3));
                        if (T instanceof ske) {
                            ske skeVar = (ske) T;
                            if (b2) {
                                i2 = null;
                            }
                            skeVar.h = i2;
                            skeVar.l0();
                            if (!b3) {
                                T.presentFragment(new a4f(i3));
                                return;
                            }
                            return;
                        }
                        ske skeVar2 = new ske();
                        if (!b2) {
                            skeVar2.h = i2;
                            skeVar2.l0();
                        }
                        if (!b3) {
                            T.presentFragment(skeVar2, false, true);
                            nm.i3(new m66(skeVar2, i3, (byte) 23), 50L);
                            return;
                        }
                        T.presentFragment(skeVar2);
                        return;
                    }
                    return;
                }
                return;
            } else {
                LinkedHashSet linkedHashSet = h;
                boolean isEmpty = linkedHashSet.isEmpty();
                linkedHashSet.addAll(Arrays.asList(qi6.l(o)));
                i.add(new hi6(o, runnable, runnable2));
                if (isEmpty) {
                    qi6.a(k);
                }
                qi6.g(o, new ao0((byte) 17));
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
        if (!h() || !mk7.g1().getBoolean("translate_on_device", false)) {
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
            String[] strArr = qi6.a;
            if (str != null && !str.isEmpty()) {
                String replace = str.toLowerCase(Locale.ROOT).replace('_', '-');
                HashMap hashMap = qi6.b;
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
                String[] strArr2 = qi6.a;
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

    public static java.lang.String k(defpackage.fi6 r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LocalTranslate.LocalTranslate.k(fi6):java.lang.String");
    }

    public static yy5 l(String str, String str2, String str3, boolean z, di6 di6Var) {
        qi6.q();
        fi6 fi6Var = new fi6(i(str), i(str2), str3, di6Var);
        LinkedList linkedList = b;
        synchronized (linkedList) {
            if (z) {
                linkedList.addFirst(fi6Var);
            } else {
                linkedList.addLast(fi6Var);
            }
            if (c == null) {
                Thread thread = new Thread(new xq3((byte) 25), "LocalTranslate");
                c = thread;
                thread.setPriority(5);
                c.start();
            }
            linkedList.notifyAll();
        }
        return new yy5(fi6Var, (byte) 16);
    }

    public static m66 m(TLRPC.TL_textWithEntities tL_textWithEntities, String str, String str2, boolean z, gi6 gi6Var) {
        ArrayList arrayList = new ArrayList();
        String n = mi6.n(tL_textWithEntities.text, tL_textWithEntities.entities, arrayList);
        String i2 = i(str);
        String i3 = i(str2);
        ei6 ei6Var = new ei6(tL_textWithEntities, arrayList, i2, i3, gi6Var);
        return new m66(ei6Var, l(i2, i3, n, z, new ci6(ei6Var, gi6Var)), (byte) 24);
    }

    public static void n() {
        LinkedHashSet linkedHashSet = h;
        if (!linkedHashSet.isEmpty()) {
            String[] strArr = (String[]) linkedHashSet.toArray(new String[0]);
            if (qi6.d(strArr)) {
                xd1 xd1Var = j;
                if (xd1Var == null) {
                    e T = LaunchActivity.T();
                    if (T != null && T.getContext() != null) {
                        xq3 xq3Var = new xq3((byte) 24);
                        Dialog visibleDialog = T.getVisibleDialog();
                        if ((visibleDialog instanceof dz0) && visibleDialog.isShowing()) {
                            dz0 dz0Var = (dz0) visibleDialog;
                            if (dz0Var.H != null) {
                                xd1 xd1Var2 = new xd1(dz0Var.getContext(), dz0Var.H, T.getResourceProvider(), null, xq3Var);
                                xd1Var2.b = false;
                                j = xd1Var2;
                                xd1Var = xd1Var2;
                            }
                        }
                        xd1 xd1Var3 = new xd1(T, null, xq3Var);
                        j = xd1Var3;
                        xd1Var = xd1Var3;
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
                        for (String str2 : ((hi6) obj).a) {
                            a(linkedHashSet2, str2);
                        }
                    }
                }
                String c2 = c(linkedHashSet2);
                xd1Var.g = c2;
                i41 i41Var = (i41) xd1Var.i;
                if (i41Var != null) {
                    i41Var.setMultilineTitle(c2);
                }
                long[] p = qi6.p(strArr);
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
