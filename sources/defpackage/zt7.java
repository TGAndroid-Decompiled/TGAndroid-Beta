package defpackage;

import android.net.Uri;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.ShortBuffer;
import java.util.concurrent.Executors;
public final class zt7 implements h23, kv2, yqe, pmc, v50, n81, ce8, ut5, nd9, j3d, sk4, c73, b60 {
    public static zt7 H;
    public static final zt7 a = new Object();
    public static final zt7 b = new Object();
    public static final zt7 c = new Object();
    public static final zt7 d = new Object();
    public static final zt7 e = new Object();
    public static final zt7 f = new Object();
    public static final zt7 h = new Object();
    public static final zt7 n = new Object();
    public static final zt7 r = new Object();
    public static final zt7 s = new Object();
    public static final zt7 w = new Object();
    public static final zt7 x = new Object();
    public static final zt7 y = new Object();

    @Override
    public final Object a1(Uri uri, oc3 oc3Var) {
        return Long.valueOf(swc.a0(new BufferedReader(new InputStreamReader(oc3Var)).readLine()));
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final String c() {
        return null;
    }

    @Override
    public final ce8 d(qt5 qt5Var, mt5 mt5Var) {
        return new tt5(qt5Var, mt5Var);
    }

    @Override
    public final byte[] e(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final ce8 g() {
        return new tt5(qt5.o, null);
    }

    @Override
    public final Object mo24get() {
        return new uq5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override
    public final g3d h(Class cls, d73 d73Var) {
        d73Var.getClass();
        return new iz4(true);
    }

    public final java.lang.Object i(java.io.FileOutputStream r10, defpackage.v13 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt7.i(java.io.FileOutputStream, v13):java.lang.Object");
    }

    @Override
    public final void m(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override
    public final int n(int i, int i2, int i3) {
        return i << 1;
    }

    @Override
    public final g3d t(ym2 ym2Var, d73 d73Var) {
        return bxb.a(this, ym2Var, d73Var);
    }

    @Override
    public final Object w(pq2 pq2Var) {
        return new o8e((tke) pq2Var.a(tke.class), (qc4) pq2Var.a(qc4.class));
    }

    @Override
    public final Object zza() {
        throw new IllegalStateException();
    }

    @Override
    public final void b() {
    }

    @Override
    public final void a(String str) {
    }

    @Override
    public final void f(String str, Throwable th) {
    }
}
