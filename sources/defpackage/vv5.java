package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class vv5 implements nxa, kja {
    public static final vv5 c = new vv5((byte) 0, true);
    public static final vv5 d = new vv5((byte) 0, false);
    public final byte a;
    public boolean b;

    public vv5(oz7 oz7Var, nz7 nz7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = nz7Var.a;
        ByteBuffer byteBuffer = nz7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        o7f.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        nf1 nf1Var = new nf1(min, bArr);
        if (!oz7Var.a) {
            if (nf1Var.e()) {
                this.b = false;
                return;
            }
            int f = nf1Var.f(2);
            boolean e = nf1Var.e();
            if (!oz7Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = nf1Var.e();
                } else {
                    z2 = true;
                }
                nf1Var.m();
                if (oz7Var.d) {
                    if (nf1Var.e()) {
                        if (oz7Var.e) {
                            nf1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!oz7Var.c) {
                        if (f != 3) {
                            nf1Var.m();
                        }
                        nf1Var.n(oz7Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            nf1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = nf1Var.f(8);
                        } else {
                            i = 255;
                        }
                        this.b = i != 0;
                        return;
                    }
                    throw new Exception();
                }
                throw new Exception();
            }
            throw new Exception();
        }
        throw new Exception();
    }

    @Override
    public final void C(dia diaVar, String str) {
        af1 af1Var = (af1) diaVar;
    }

    @Override
    public final void D(dia diaVar, String str) {
        MediaController y;
        db7 db7Var;
        af1 af1Var = (af1) diaVar;
        if (af1Var != null) {
            n7f.e("Must be called from the main thread.");
            xi9 xi9Var = af1Var.j;
            if (xi9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = gp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            xi9Var.p(new Object());
            n7f.e("Must be called from the main thread.");
            if (!xi9Var.w()) {
                xi9.t();
            } else {
                xi9.x(new uld(xi9Var, (byte) 3));
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                xpc xpcVar = PhotoViewer.r0().G2;
                if (xpcVar != null) {
                    j = xpcVar.S();
                }
            } else if (z && (db7Var = (y = MediaController.y()).v0) != null) {
                j = y.A(db7Var);
            }
            if (j >= 0) {
                gp.x(j);
            }
            gp.d(true);
        }
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void f(dia diaVar, int i) {
        af1 af1Var = (af1) diaVar;
        gp.d(false);
        gp.E();
    }

    @Override
    public final void j(dia diaVar) {
        af1 af1Var = (af1) diaVar;
    }

    @Override
    public final void l(dia diaVar, int i) {
        af1 af1Var = (af1) diaVar;
    }

    @Override
    public final void r(dia diaVar) {
        af1 af1Var = (af1) diaVar;
        gp.d(false);
        gp.E();
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("IncorrectFragmentation{expected=");
                sb.append(!this.b);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(dia diaVar, boolean z) {
        af1 af1Var = (af1) diaVar;
    }

    @Override
    public final void w(dia diaVar, int i) {
        af1 af1Var = (af1) diaVar;
    }

    @Override
    public final void y(dia diaVar, int i) {
        af1 af1Var = (af1) diaVar;
    }

    public vv5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public vv5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public vv5(Context context, Looper looper, crb crbVar) {
        this.a = (byte) 5;
        new cif(context.getApplicationContext());
        crbVar.a(looper, null);
        crbVar.a(Looper.getMainLooper(), null);
    }

    public vv5() {
        this.a = (byte) 1;
    }
}
