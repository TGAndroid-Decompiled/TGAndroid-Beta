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
public class yje implements vh9, kbc, vj0, z22, im0, iqc, nf4, l43, q40, nl2 {
    public static yje E;
    public static final yje a = new Object();
    public static final yje b = new Object();
    public static final yje c = new Object();
    public static final yje d = new Object();
    public static final yje e = new Object();
    public static final yje f = new Object();
    public static final yje h = new Object();
    public static final yje n = new Object();
    public static final yje r = new Object();
    public static final yje s = new Object();
    public static final yje w = new Object();
    public static final yje x = new Object();
    public static final yje y = new Object();

    @Override
    public final int C0() {
        return 0;
    }

    @Override
    public final int E1() {
        return 0;
    }

    @Override
    public final float G0() {
        return -1.0f;
    }

    @Override
    public final float I0() {
        return -1.0f;
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final int Z1() {
        return 0;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ib4[] ib4VarArr;
        n1e n1eVar = (n1e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        g56 g56Var = new g56(Long.MAX_VALUE, 0, false, null, null);
        t0f t0fVar = n1eVar.B;
        ib4 ib4Var = null;
        if (t0fVar == null) {
            ib4VarArr = null;
        } else {
            ib4VarArr = t0fVar.b;
        }
        if (ib4VarArr != null) {
            int length = ib4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ib4 ib4Var2 = ib4VarArr[i];
                if ("get_last_location_with_request".equals(ib4Var2.a)) {
                    ib4Var = ib4Var2;
                    break;
                }
                i++;
            }
            if (ib4Var != null && ib4Var.b() >= 1) {
                vgf vgfVar = (vgf) n1eVar.k();
                eyd eydVar = new eyd(taskCompletionSource, (byte) 0);
                Parcel R = vgfVar.R();
                int i2 = nud.a;
                R.writeInt(1);
                g56Var.writeToParcel(R, 0);
                nud.c(R, eydVar);
                vgfVar.V(R, 82);
                return;
            }
        }
        vgf vgfVar2 = (vgf) n1eVar.k();
        Parcel R2 = vgfVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                vgfVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) nud.a(obtain, Location.CREATOR));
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
    public final long d() {
        return System.currentTimeMillis();
    }

    @Override
    public final fqc e(Class cls, m43 m43Var) {
        m43Var.getClass();
        return new xt4(true);
    }

    public final boolean f(int i) {
        if (4 > i && !Log.isLoggable("FirebaseCrashlytics", i)) {
            return false;
        }
        return true;
    }

    public final void g(String str) {
        if (f(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public final java.lang.Object h(java.io.FileOutputStream r10, defpackage.gz2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yje.h(java.io.FileOutputStream, gz2):java.lang.Object");
    }

    @Override
    public final fqc i(ik2 ik2Var, m43 m43Var) {
        return kwb.a(this, ik2Var, m43Var);
    }

    public Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public final void k(String str) {
        if (f(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    @Override
    public final void l(p1 p1Var) {
        p1Var.run();
    }

    public final void m(String str, Exception exc) {
        if (f(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final float q1() {
        return 0.0f;
    }

    @Override
    public final int r1() {
        return 0;
    }

    @Override
    public final void v0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final int z1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override
    public final void H() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void K(Object obj) {
    }

    @Override
    public final long c(long j) {
        return j;
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
