package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class wfd implements OnCompleteListener {
    public final q55 a;
    public final char b;
    public final gp c;
    public final long d;
    public final long e;

    public wfd(q55 q55Var, int i, gp gpVar, long j, long j2) {
        this.a = q55Var;
        this.b = i;
        this.c = gpVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.dv2 a(defpackage.qfd r4, defpackage.qh0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wfd.a(qfd, qh0, int):dv2");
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
        q55 q55Var = this.a;
        if (q55Var.f()) {
            yu9 yu9Var = (yu9) xu9.I().b;
            if (yu9Var == null || yu9Var.b) {
                qfd qfdVar = (qfd) q55Var.s.get(this.c);
                if (qfdVar != null) {
                    h55 h55Var = qfdVar.b;
                    if (h55Var instanceof qh0) {
                        h55 h55Var2 = h55Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = h55Var2.v;
                        if (yu9Var != null) {
                            z &= yu9Var.c;
                            i = yu9Var.d;
                            i3 = yu9Var.e;
                            i2 = yu9Var.a;
                            if (h55Var2.B != null && !h55Var2.r()) {
                                dv2 a = a(qfdVar, h55Var2, this.b);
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
                            if (exception instanceof ap) {
                                Status status = ((ap) exception).getStatus();
                                i4 = status.a;
                                bv2 bv2Var = status.d;
                                if (bv2Var != null) {
                                    i5 = i4;
                                    i7 = bv2Var.b;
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
                        xfd xfdVar = new xfd(new em7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        eh9 eh9Var = q55Var.y;
                        eh9Var.sendMessage(eh9Var.obtainMessage(18, xfdVar));
                    }
                }
            }
        }
    }
}
