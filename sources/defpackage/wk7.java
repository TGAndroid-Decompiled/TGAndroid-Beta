package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class wk7 extends yh0 implements Handler.Callback {
    public final lcf K;
    public final s84 L;
    public final Handler M;
    public final tk7 N;
    public q7f O;
    public boolean P;
    public boolean Q;
    public long R;
    public rk7 S;
    public long T;

    public wk7(s84 s84Var, Looper looper) {
        super(5);
        Handler handler;
        lcf lcfVar = lcf.d;
        this.L = s84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = dkc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = lcfVar;
        this.N = new tk7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk7.B(long, long):void");
    }

    @Override
    public final int G(or4 or4Var) {
        int i;
        if (this.K.l(or4Var)) {
            if (or4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return ez6.a(i, 0, 0, 0);
        }
        return ez6.a(0, 0, 0, 0);
    }

    public final void K(rk7 rk7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            pk7[] pk7VarArr = rk7Var.a;
            if (i < pk7VarArr.length) {
                or4 a = pk7VarArr[i].a();
                if (a != null) {
                    lcf lcfVar = this.K;
                    if (lcfVar.l(a)) {
                        q7f c = lcfVar.c(a);
                        byte[] c2 = pk7VarArr[i].c();
                        c2.getClass();
                        tk7 tk7Var = this.N;
                        tk7Var.clear();
                        tk7Var.c(c2.length);
                        ByteBuffer byteBuffer = tk7Var.c;
                        String str = dkc.a;
                        byteBuffer.put(c2);
                        tk7Var.e();
                        rk7 a2 = c.a(tk7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(pk7VarArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    public final long L(long j) {
        boolean z;
        boolean z2 = false;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        u4f.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        u4f.p(z2);
        return j - this.T;
    }

    public final void M(rk7 rk7Var) {
        s84 s84Var = this.L;
        x84 x84Var = s84Var.a;
        by6 by6Var = x84Var.o0;
        sc6 sc6Var = x84Var.m;
        zx6 a = by6Var.a();
        int i = 0;
        while (true) {
            pk7[] pk7VarArr = rk7Var.a;
            if (i >= pk7VarArr.length) {
                break;
            }
            pk7VarArr[i].b(a);
            i++;
        }
        x84Var.o0 = new by6(a);
        by6 S0 = x84Var.S0();
        if (!S0.equals(x84Var.Q)) {
            x84Var.Q = S0;
            sc6Var.c(14, new ow3(s84Var, (byte) 12));
        }
        sc6Var.c(28, new ow3(rk7Var, (byte) 13));
        sc6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((rk7) message.obj);
            return true;
        }
        fpb.b();
        return false;
    }

    @Override
    public final String i() {
        return "MetadataRenderer";
    }

    @Override
    public final boolean n() {
        return this.Q;
    }

    @Override
    public final boolean o() {
        return true;
    }

    @Override
    public final void q() {
        this.S = null;
        this.O = null;
        this.T = -9223372036854775807L;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.S = null;
        this.P = false;
        this.Q = false;
    }

    @Override
    public final void y(or4[] or4VarArr, long j, long j2, j47 j47Var) {
        this.O = this.K.c(or4VarArr[0]);
        rk7 rk7Var = this.S;
        if (rk7Var != null) {
            long j3 = rk7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                rk7Var = new rk7(j4, rk7Var.a);
            }
            this.S = rk7Var;
        }
        this.T = j2;
    }
}
