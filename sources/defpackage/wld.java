package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class wld implements Continuation, wj6, ju2, p7f {
    public static final wld b = new wld((byte) 1);
    public final byte a;

    public wld(byte b2) {
        this.a = b2;
    }

    public static void b(hmd hmdVar, boolean z) {
        String str;
        ot0 ot0Var;
        j2a j2aVar;
        xld g = amd.g(hmdVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(hmdVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        le9.s(str, sb);
        if (z && g != null && (j2aVar = g.y) != null) {
            if (j2aVar.k0 && j2aVar.d0 != null) {
                j2aVar.t0();
                j2aVar.s0();
            }
        } else if (z && g != null && (ot0Var = g.p) != null && ot0Var.J) {
            ot0Var.g();
            ot0Var.f();
        }
    }

    @Override
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final void f(Object obj) {
        ((db5) obj).getClass();
    }

    @Override
    public final Object then(Task task) {
        if (task.isSuccessful()) {
            return (Bundle) task.getResult();
        }
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Error making request: ".concat(String.valueOf(task.getException())));
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", task.getException());
    }

    @Override
    public final Object x(pp2 pp2Var) {
        switch (this.a) {
            case 3:
                ts7 ts7Var = (ts7) pp2Var.b(ts7.class);
                synchronized (z3g.class) {
                    z3g.a(new Object());
                }
                return new Object();
            default:
                return new r0b((Context) pp2Var.b(Context.class));
        }
    }
}
