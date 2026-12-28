package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class zv5 implements wva, iia {
    public static final zv5 c = new zv5((byte) 0, true);
    public static final zv5 d = new zv5((byte) 0, false);
    public final byte a;
    public boolean b;

    public zv5(sz7 sz7Var, rz7 rz7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = rz7Var.a;
        ByteBuffer byteBuffer = rz7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        evh.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        of1 of1Var = new of1(min, bArr);
        if (!sz7Var.a) {
            if (of1Var.e()) {
                this.b = false;
                return;
            }
            int f = of1Var.f(2);
            boolean e = of1Var.e();
            if (!sz7Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = of1Var.e();
                } else {
                    z2 = true;
                }
                of1Var.m();
                if (sz7Var.d) {
                    if (of1Var.e()) {
                        if (sz7Var.e) {
                            of1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!sz7Var.c) {
                        if (f != 3) {
                            of1Var.m();
                        }
                        of1Var.n(sz7Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            of1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = of1Var.f(8);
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
    public final void B(gha ghaVar) {
        cf1 cf1Var = (cf1) ghaVar;
        sp.d(false);
        sp.E();
    }

    @Override
    public final void C(gha ghaVar, boolean z) {
        cf1 cf1Var = (cf1) ghaVar;
    }

    @Override
    public final void D(gha ghaVar, int i) {
        cf1 cf1Var = (cf1) ghaVar;
    }

    @Override
    public final void S(gha ghaVar, int i) {
        cf1 cf1Var = (cf1) ghaVar;
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void g(gha ghaVar, int i) {
        cf1 cf1Var = (cf1) ghaVar;
        sp.d(false);
        sp.E();
    }

    @Override
    public final void k(gha ghaVar) {
        cf1 cf1Var = (cf1) ghaVar;
    }

    @Override
    public final void l0(gha ghaVar, String str) {
        cf1 cf1Var = (cf1) ghaVar;
    }

    @Override
    public final void o0(gha ghaVar, String str) {
        MediaController x;
        xa7 xa7Var;
        cf1 cf1Var = (cf1) ghaVar;
        if (cf1Var != null) {
            dvh.e("Must be called from the main thread.");
            ai9 ai9Var = cf1Var.j;
            if (ai9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = sp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            ai9Var.p(new Object());
            dvh.e("Must be called from the main thread.");
            if (!ai9Var.w()) {
                ai9.t();
            } else {
                ai9.x(new j8g(ai9Var, (byte) 3));
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                ccf ccfVar = PhotoViewer.s0().J2;
                if (ccfVar != null) {
                    j = ccfVar.S();
                }
            } else if (z && (xa7Var = (x = MediaController.x()).y0) != null) {
                j = x.z(xa7Var);
            }
            if (j >= 0) {
                sp.x(j);
            }
            sp.d(true);
        }
    }

    @Override
    public final void s(gha ghaVar, int i) {
        cf1 cf1Var = (cf1) ghaVar;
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

    public zv5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public zv5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public zv5(Context context, Looper looper, apb apbVar) {
        this.a = (byte) 5;
        new czf(context.getApplicationContext());
        apbVar.a(looper, null);
        apbVar.a(Looper.getMainLooper(), null);
    }

    public zv5() {
        this.a = (byte) 1;
    }
}
