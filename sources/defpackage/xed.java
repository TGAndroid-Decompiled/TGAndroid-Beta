package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class xed implements OnCompleteListener {
    public final g45 a;
    public final char b;
    public final uo c;
    public final long d;
    public final long e;

    public xed(g45 g45Var, int i, uo uoVar, long j, long j2) {
        this.a = g45Var;
        this.b = i;
        this.c = uoVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.uu2 a(defpackage.red r4, defpackage.gh0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xed.a(red, gh0, int):uu2");
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        long j2;
        g45 g45Var = this.a;
        if (g45Var.f()) {
            rt9 rt9Var = (rt9) qt9.z().b;
            if (rt9Var == null || rt9Var.b) {
                red redVar = (red) g45Var.s.get(this.c);
                if (redVar != null) {
                    w35 w35Var = redVar.b;
                    if (w35Var instanceof gh0) {
                        w35 w35Var2 = w35Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = w35Var2.v;
                        if (rt9Var != null) {
                            z &= rt9Var.c;
                            i = rt9Var.d;
                            i3 = rt9Var.e;
                            i2 = rt9Var.a;
                            if (w35Var2.B != null && !w35Var2.r()) {
                                uu2 a = a(redVar, w35Var2, this.b);
                                if (a != null) {
                                    if (!a.c || i6 <= 0) {
                                        z2 = false;
                                    }
                                    i3 = a.e;
                                    z = z2;
                                } else {
                                    return;
                                }
                            }
                        } else {
                            i = 5000;
                            i2 = 0;
                            i3 = 100;
                        }
                        int i8 = i;
                        int i9 = -1;
                        if (task.isSuccessful()) {
                            i5 = 0;
                        } else if (task.isCanceled()) {
                            i7 = -1;
                            i5 = 100;
                        } else {
                            Exception exception = task.getException();
                            if (exception instanceof oo) {
                                Status status = ((oo) exception).getStatus();
                                i4 = status.a;
                                su2 su2Var = status.d;
                                if (su2Var != null) {
                                    i5 = i4;
                                    i7 = su2Var.b;
                                }
                            } else {
                                i4 = 101;
                            }
                            i5 = i4;
                            i7 = -1;
                        }
                        if (z) {
                            long j4 = this.e;
                            long currentTimeMillis = System.currentTimeMillis();
                            i9 = (int) (SystemClock.elapsedRealtime() - j4);
                            j2 = currentTimeMillis;
                            j = j3;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        yed yedVar = new yed(new sk7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        qf9 qf9Var = g45Var.y;
                        qf9Var.sendMessage(qf9Var.obtainMessage(18, yedVar));
                    }
                }
            }
        }
    }
}
