package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class yvf implements vj9, OnSuccessListener {
    public static yvf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public yvf(byte b) {
        switch (b) {
            case 3:
                io ioVar = new io(true, true, true);
                this.d = ioVar;
                Paint paint = new Paint(1);
                ioVar.w(bm.M(13.0f));
                ioVar.u(-1);
                ioVar.x(bm.o());
                paint.setColor(hp2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new ii3(bm.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new ii3(bm.M(1.0f)), 0, 1, 0);
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                return;
        }
    }

    public static synchronized yvf t(Context context) {
        yvf yvfVar;
        synchronized (yvf.class) {
            yvfVar = e;
            if (yvfVar == null) {
                yvfVar = new yvf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new ry7("MessengerIpcClient"))));
                e = yvfVar;
            }
        }
        return yvfVar;
    }

    public final yvf a(oha ohaVar) {
        byte b;
        ohaVar.getClass();
        c36 c36Var = (c36) this.b;
        ked b2 = pef.b(c36Var, ohaVar);
        jcc jccVar = (jcc) this.d;
        kq kqVar = (kq) jccVar.c;
        int i = kqVar.b + 1;
        kqVar.b = i;
        Object[] objArr = (Object[]) kqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            kqVar.c = Arrays.copyOf(objArr, i2);
            kqVar.d = Arrays.copyOf((int[]) kqVar.d, i2);
        }
        ((Object[]) kqVar.c)[i] = ohaVar;
        jccVar.h(b2.a);
        String str = (String) jccVar.f;
        int i3 = jccVar.b;
        while (true) {
            int r = jccVar.r(i3);
            b = 10;
            if (r != -1) {
                char charAt = str.charAt(r);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    jccVar.b = r;
                    b = x0e.a(charAt);
                    break;
                }
                i3 = r + 1;
            } else {
                jccVar.b = r;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((ked) this.c) == b2) {
                    return this;
                }
                return new yvf(c36Var, b2, jccVar, ohaVar);
            }
            return new yvf(c36Var, b2, jccVar, ohaVar);
        }
        jcc.m(jccVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(oha ohaVar) {
        Object obj;
        boolean z;
        c36 c36Var = (c36) this.b;
        jcc jccVar = (jcc) this.d;
        ohaVar.getClass();
        ked kedVar = (ked) this.c;
        int ordinal = kedVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean u = jccVar.u();
                if (jccVar.e()) {
                    int i2 = this.a;
                    if (i2 != -1 && !u) {
                        jcc.m(jccVar, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (u) {
                    w1f.a(jccVar, "array");
                    throw null;
                }
            } else {
                int i3 = this.a;
                if (i3 % 2 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (i3 != -1) {
                        z2 = jccVar.u();
                    }
                } else {
                    jccVar.h(':');
                }
                if (jccVar.e()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = jccVar.b;
                        if (i4 == -1) {
                            if (z2) {
                                jcc.m(jccVar, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            jcc.m(jccVar, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    w1f.a(jccVar, "object");
                    throw null;
                }
            }
        } else {
            boolean u2 = jccVar.u();
            if (jccVar.e()) {
                String g = jccVar.g();
                jccVar.h(':');
                ohaVar.getClass();
                g.getClass();
                fqd.a(c36Var, ohaVar);
                int d = ohaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    akd akdVar = c36Var.c;
                    j53 j53Var = new j53(ohaVar, c36Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) akdVar.a;
                    Map map = (Map) concurrentHashMap.get(ohaVar);
                    zl5 zl5Var = fqd.a;
                    if (map != null) {
                        obj = map.get(zl5Var);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = j53Var.invoke();
                        Object obj2 = concurrentHashMap.get(ohaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(ohaVar, obj2);
                        }
                        ((Map) obj2).put(zl5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) jccVar.f).subSequence(0, jccVar.b).toString();
                    obj3.getClass();
                    jccVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u2) {
                w1f.a(jccVar, "object");
                throw null;
            }
        }
        if (kedVar != ked.e) {
            kq kqVar = (kq) jccVar.c;
            ((int[]) kqVar.d)[kqVar.b] = i;
        }
        return i;
    }

    public final int c() {
        jcc jccVar = (jcc) this.d;
        long i = jccVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        jcc.m(jccVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override
    public final void d(wj9 wj9Var) {
        q();
    }

    @Override
    public final void e() {
        q();
    }

    public final int f(oha ohaVar, int i) {
        ohaVar.getClass();
        return c();
    }

    public final long g() {
        return ((jcc) this.d).i();
    }

    public final long h(oha ohaVar, int i) {
        ohaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        jcc jccVar = (jcc) this.d;
        int r = jccVar.r(jccVar.t());
        String str = (String) jccVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || x0e.a(str.charAt(r + 4)) != 0) {
                    jccVar.b = r + 4;
                    z = true;
                }
            }
        }
        z = false;
        if (!z) {
            return true;
        }
        return false;
    }

    public final Object j(oha ohaVar, int i, t36 t36Var, Object obj) {
        ohaVar.getClass();
        t36Var.getClass();
        if (!t36Var.d().c() && !i()) {
            return null;
        }
        return l(t36Var);
    }

    public final Object k(oha ohaVar, int i, t36 t36Var, Object obj) {
        boolean z;
        kq kqVar = (kq) ((jcc) this.d).c;
        ohaVar.getClass();
        t36Var.getClass();
        if (((ked) this.c) == ked.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = kqVar.b;
            if (((int[]) kqVar.d)[i2] == -2) {
                ((Object[]) kqVar.c)[i2] = hn7.c;
            }
        }
        Object l = l(t36Var);
        if (z) {
            int[] iArr = (int[]) kqVar.d;
            int i3 = kqVar.b;
            if (iArr[i3] != -2) {
                int i4 = i3 + 1;
                kqVar.b = i4;
                Object[] objArr = (Object[]) kqVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    kqVar.c = Arrays.copyOf(objArr, i5);
                    iArr = Arrays.copyOf((int[]) kqVar.d, i5);
                    kqVar.d = iArr;
                }
            }
            int i6 = kqVar.b;
            ((Object[]) kqVar.c)[i6] = l;
            iArr[i6] = -2;
        }
        return l;
    }

    public final Object l(t36 t36Var) {
        t36Var.getClass();
        try {
            return t36Var.c(this);
        } catch (ym7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (fnb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String m = ((kq) ((jcc) this.d).c).m();
            throw new ym7(e2.a, message2 + " at path: " + m, e2);
        }
    }

    public final String m() {
        return ((jcc) this.d).j();
    }

    public final String n(oha ohaVar, int i) {
        ohaVar.getClass();
        return m();
    }

    public final void o(oha ohaVar) {
        jcc jccVar = (jcc) this.d;
        ohaVar.getClass();
        if (!jccVar.u()) {
            jccVar.h(((ked) this.c).b);
            kq kqVar = (kq) jccVar.c;
            int i = kqVar.b;
            int[] iArr = (int[]) kqVar.d;
            if (iArr[i] == -2) {
                iArr[i] = -1;
                i--;
                kqVar.b = i;
            }
            if (i != -1) {
                kqVar.b = i - 1;
                return;
            }
            return;
        }
        w1f.a(jccVar, "");
        throw null;
    }

    @Override
    public final void onSuccess(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yvf.onSuccess(java.lang.Object):void");
    }

    public final Looper p() {
        Looper looper;
        boolean z;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                if (this.a == 0 && ((HandlerThread) this.d) == null) {
                    z = true;
                } else {
                    z = false;
                }
                k7f.p(z);
                HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                this.d = handlerThread;
                handlerThread.start();
                looper = ((HandlerThread) this.d).getLooper();
                this.c = looper;
            }
            this.a++;
        }
        return looper;
    }

    public final void q() {
        float[] fArr = (float[]) this.b;
        Arrays.fill(fArr, 0.0f);
        Iterator it = ((wj9) this.d).iterator();
        while (it.hasNext()) {
            od6 od6Var = (od6) it.next();
            fArr[((Integer) od6Var.a).intValue()] = od6Var.c();
        }
        ((on1) this.c).run();
    }

    public final void r() {
        boolean z;
        HandlerThread handlerThread;
        synchronized (this.b) {
            if (this.a > 0) {
                z = true;
            } else {
                z = false;
            }
            k7f.p(z);
            int i = this.a - 1;
            this.a = i;
            if (i == 0 && (handlerThread = (HandlerThread) this.d) != null) {
                handlerThread.quit();
                this.d = null;
                this.c = null;
            }
        }
    }

    public final void s(int i, boolean z, boolean z2) {
        int numberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(this.a);
        int b = j4e.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((wj9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(uqf uqfVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(uqfVar.toString()));
        }
        if (!((bnf) this.d).a(uqfVar)) {
            bnf bnfVar = new bnf(this);
            this.d = bnfVar;
            bnfVar.a(uqfVar);
        }
        return uqfVar.b.getTask();
    }

    public yvf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new bnf(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public yvf(on1 on1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new wj9(this, vo.a, 240L);
        this.c = on1Var;
    }

    public yvf(c36 c36Var, ked kedVar, jcc jccVar, oha ohaVar) {
        ohaVar.getClass();
        this.b = c36Var;
        this.c = kedVar;
        this.d = jccVar;
        this.a = -1;
    }

    public yvf(xle xleVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = xleVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
