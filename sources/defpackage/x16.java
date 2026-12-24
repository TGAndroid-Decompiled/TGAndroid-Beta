package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class x16 implements f7b, ysa {
    public static final x16 c = new x16((byte) 0, true);
    public static final x16 d = new x16((byte) 0, false);
    public final byte a;
    public boolean b;

    public x16(e78 e78Var, d78 d78Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = d78Var.a;
        ByteBuffer byteBuffer = d78Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        alf.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        dh1 dh1Var = new dh1(min, bArr);
        if (!e78Var.a) {
            if (dh1Var.e()) {
                this.b = false;
                return;
            }
            int f = dh1Var.f(2);
            boolean e = dh1Var.e();
            if (!e78Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = dh1Var.e();
                } else {
                    z2 = true;
                }
                dh1Var.m();
                if (e78Var.d) {
                    if (dh1Var.e()) {
                        if (e78Var.e) {
                            dh1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!e78Var.c) {
                        if (f != 3) {
                            dh1Var.m();
                        }
                        dh1Var.n(e78Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            dh1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = dh1Var.f(8);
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
    public final void a(rra rraVar, int i) {
        rg1 rg1Var = (rg1) rraVar;
        hq.d(false);
        hq.E();
    }

    @Override
    public final void b(rra rraVar) {
        rg1 rg1Var = (rg1) rraVar;
    }

    public final void c(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void d(rra rraVar, int i) {
        rg1 rg1Var = (rg1) rraVar;
    }

    @Override
    public final void e(rra rraVar) {
        rg1 rg1Var = (rg1) rraVar;
        hq.d(false);
        hq.E();
    }

    @Override
    public final void f(rra rraVar, boolean z) {
        rg1 rg1Var = (rg1) rraVar;
    }

    @Override
    public final void j(rra rraVar, int i) {
        rg1 rg1Var = (rg1) rraVar;
    }

    @Override
    public final void k(rra rraVar, int i) {
        rg1 rg1Var = (rg1) rraVar;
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
    public final void w(rra rraVar, String str) {
        rg1 rg1Var = (rg1) rraVar;
    }

    @Override
    public final void z(rra rraVar, String str) {
        MediaController x;
        fi7 fi7Var;
        rg1 rg1Var = (rg1) rraVar;
        if (rg1Var != null) {
            zkf.e("Must be called from the main thread.");
            lr9 lr9Var = rg1Var.j;
            if (lr9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = hq.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            lr9Var.p(new Object());
            zkf.e("Must be called from the main thread.");
            if (!lr9Var.w()) {
                lr9.t();
            } else {
                lr9.x(new vyd(lr9Var, (byte) 3));
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                m2d m2dVar = PhotoViewer.r0().J2;
                if (m2dVar != null) {
                    j = m2dVar.S();
                }
            } else if (z && (fi7Var = (x = MediaController.x()).y0) != null) {
                j = x.z(fi7Var);
            }
            if (j >= 0) {
                hq.x(j);
            }
            hq.d(true);
        }
    }

    public x16(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public x16(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public x16(Context context, Looper looper, f1c f1cVar) {
        this.a = (byte) 5;
        new npd(context.getApplicationContext());
        f1cVar.a(looper, null);
        f1cVar.a(Looper.getMainLooper(), null);
    }

    public x16() {
        this.a = (byte) 1;
    }
}
