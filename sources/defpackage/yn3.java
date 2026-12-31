package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;
public final class yn3 implements Runnable {
    public final byte a;
    public final boolean b;
    public final io3 c;

    public yn3(boolean z, io3 io3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = io3Var;
    }

    @Override
    public final void run() {
        int i;
        CountDownLatch e;
        boolean z = true;
        int i2 = 0;
        switch (this.a) {
            case 0:
                boolean z2 = this.b;
                io3 io3Var = this.c;
                io3[] io3VarArr = DictationAsr.a;
                if (io3Var.f == 0) {
                    z = false;
                }
                if (z2 == z) {
                    ArrayList arrayList = new ArrayList(io3Var.o);
                    io3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((jo3) obj).a(z2);
                    }
                    return;
                }
                return;
            default:
                final boolean z3 = this.b;
                io3 io3Var2 = this.c;
                DictationAsr.D().mkdirs();
                if (np3.d() && (e = np3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = np3.a();
                Future submit = DictationAsr.g.submit(new Callable() {
                    @Override
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z4 = z3;
                        io3[] io3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.G("silero_vad.onnx", np3.f(arrayList2, "silero-vad"), null, z4));
                    }
                });
                int G = DictationAsr.G(io3Var2.b(), np3.f(a, io3Var2.c), io3Var2, z3);
                try {
                    i = ((Integer) submit.get()).intValue();
                } catch (Exception unused2) {
                    i = -1;
                }
                int[] iArr = {i, G};
                boolean z4 = true;
                boolean z5 = false;
                for (int i3 = 0; i3 < 2; i3++) {
                    int i4 = iArr[i3];
                    if (i4 < 0) {
                        z4 = false;
                    }
                    if (i4 > 0) {
                        z5 = true;
                    }
                }
                io3Var2.m = false;
                if (z4) {
                    gg7.g1().edit().putLong("tinyasr_checked_" + io3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean N = DictationAsr.N(io3Var2);
                synchronized (io3Var2.p) {
                    if (N) {
                        Iterator it = io3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.f0((String) it.next());
                        }
                    }
                    io3Var2.p.clear();
                }
                if (N) {
                    if (z5 || io3Var2.f == 0) {
                        io3Var2.l = true;
                        DictationAsr.e.execute(new do3(io3Var2, (byte) 0));
                    }
                } else {
                    pm.h3(new yn3(false, io3Var2, (byte) 0));
                }
                DictationAsr.v();
                return;
        }
    }
}
