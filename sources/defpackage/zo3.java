package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;
public final class zo3 implements Runnable {
    public final byte a;
    public final boolean b;
    public final hp3 c;

    public zo3(boolean z, hp3 hp3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = hp3Var;
    }

    @Override
    public final void run() {
        int i;
        CountDownLatch e;
        int i2 = 0;
        boolean z = true;
        switch (this.a) {
            case 0:
                boolean z2 = this.b;
                hp3 hp3Var = this.c;
                hp3[] hp3VarArr = DictationAsr.a;
                if (hp3Var.f == 0) {
                    z = false;
                }
                if (z2 == z) {
                    ArrayList arrayList = new ArrayList(hp3Var.o);
                    hp3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((ip3) obj).a(z2);
                    }
                    return;
                }
                return;
            default:
                final boolean z3 = this.b;
                hp3 hp3Var2 = this.c;
                DictationAsr.t().mkdirs();
                if (lq3.d() && (e = lq3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = lq3.a();
                Future submit = DictationAsr.g.submit(new Callable() {
                    @Override
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z4 = z3;
                        hp3[] hp3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.w("silero_vad.onnx", lq3.f(arrayList2, "silero-vad"), null, z4));
                    }
                });
                int w = DictationAsr.w(hp3Var2.b(), lq3.f(a, hp3Var2.c), hp3Var2, z3);
                try {
                    i = ((Integer) submit.get()).intValue();
                } catch (Exception unused2) {
                    i = -1;
                }
                int[] iArr = {i, w};
                boolean z4 = false;
                boolean z5 = true;
                for (int i3 = 0; i3 < 2; i3++) {
                    int i4 = iArr[i3];
                    if (i4 < 0) {
                        z5 = false;
                    }
                    if (i4 > 0) {
                        z4 = true;
                    }
                }
                hp3Var2.m = false;
                if (z5) {
                    ij7.e1().edit().putLong("tinyasr_checked_" + hp3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean B = DictationAsr.B(hp3Var2);
                synchronized (hp3Var2.p) {
                    if (B) {
                        Iterator it = hp3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.S((String) it.next());
                        }
                    }
                    hp3Var2.p.clear();
                }
                if (B) {
                    if (z4 || hp3Var2.f == 0) {
                        hp3Var2.l = true;
                        DictationAsr.e.execute(new dp3(hp3Var2, (byte) 1));
                    }
                } else {
                    bm.f3(new zo3(false, hp3Var2, (byte) 0));
                }
                DictationAsr.p();
                return;
        }
    }
}
