package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.location.Location;
import android.os.Parcel;
import android.text.Editable;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class wle implements si9, gdc, wj0, v22, jm0, bsc, dg4, w43, r40, zl2 {
    public static wle E;
    public static final wle a = new Object();
    public static final wle b = new Object();
    public static final wle c = new Object();
    public static final wle d = new Object();
    public static final wle e = new Object();
    public static final wle f = new Object();
    public static final wle h = new Object();
    public static final wle n = new Object();
    public static final wle r = new Object();
    public static final wle s = new Object();
    public static final wle w = new Object();
    public static final wle x = new Object();
    public static final wle y = new Object();

    @Override
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final int A0() {
        return 0;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final int K1() {
        return 0;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final void U(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override
    public final boolean U1() {
        return false;
    }

    @Override
    public final boolean V() {
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        yb4[] yb4VarArr;
        k3e k3eVar = (k3e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        c66 c66Var = new c66(Long.MAX_VALUE, 0, false, null, null);
        p2f p2fVar = k3eVar.B;
        yb4 yb4Var = null;
        if (p2fVar == null) {
            yb4VarArr = null;
        } else {
            yb4VarArr = p2fVar.b;
        }
        if (yb4VarArr != null) {
            int length = yb4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                yb4 yb4Var2 = yb4VarArr[i];
                if ("get_last_location_with_request".equals(yb4Var2.a)) {
                    yb4Var = yb4Var2;
                    break;
                }
                i++;
            }
            if (yb4Var != null && yb4Var.b() >= 1) {
                rif rifVar = (rif) k3eVar.k();
                b0e b0eVar = new b0e(taskCompletionSource, (byte) 0);
                Parcel R = rifVar.R();
                int i2 = kwd.a;
                R.writeInt(1);
                c66Var.writeToParcel(R, 0);
                kwd.c(R, b0eVar);
                rifVar.V(R, 82);
                return;
            }
        }
        rif rifVar2 = (rif) k3eVar.k();
        Parcel R2 = rifVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                rifVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) kwd.a(obtain, Location.CREATOR));
            } catch (RuntimeException e2) {
                obtain.recycle();
                throw e2;
            }
        } catch (Throwable th) {
            R2.recycle();
            throw th;
        }
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final String b() {
        return null;
    }

    @Override
    public final long c() {
        return System.currentTimeMillis();
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final int d1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override
    public final yrc e(Class cls, x43 x43Var) {
        x43Var.getClass();
        return new lu4(true);
    }

    @Override
    public final yrc f(uk2 uk2Var, x43 x43Var) {
        return l4c.a(this, uk2Var, x43Var);
    }

    public final boolean g(int i) {
        if (4 > i && !Log.isLoggable("FirebaseCrashlytics", i)) {
            return false;
        }
        return true;
    }

    @Override
    public final int g1() {
        return 0;
    }

    public final void h(String str) {
        if (g(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override
    public final int h1() {
        return 0;
    }

    public final java.lang.Object i(java.io.FileOutputStream r10, defpackage.qz2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wle.i(java.io.FileOutputStream, qz2):java.lang.Object");
    }

    public Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override
    public final int j0() {
        return 0;
    }

    public final void k(String str) {
        if (g(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public final void l(String str, Exception exc) {
        if (g(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void T0(Object obj) {
    }

    @Override
    public final long d(long j) {
        return j;
    }

    @Override
    public final void i1(TLRPC.User user) {
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
