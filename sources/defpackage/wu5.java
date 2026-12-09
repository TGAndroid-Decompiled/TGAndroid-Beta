package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class wu5 implements ewa, cia {
    public static final wu5 c = new wu5((byte) 0, true);
    public static final wu5 d = new wu5((byte) 0, false);
    public final byte a;
    public boolean b;

    public wu5(yy7 yy7Var, xy7 xy7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = xy7Var.a;
        ByteBuffer byteBuffer = xy7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        p5f.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        kf1 kf1Var = new kf1(min, bArr);
        if (!yy7Var.a) {
            if (kf1Var.e()) {
                this.b = false;
                return;
            }
            int f = kf1Var.f(2);
            boolean e = kf1Var.e();
            if (!yy7Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = kf1Var.e();
                } else {
                    z2 = true;
                }
                kf1Var.m();
                if (yy7Var.d) {
                    if (kf1Var.e()) {
                        if (yy7Var.e) {
                            kf1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!yy7Var.c) {
                        if (f != 3) {
                            kf1Var.m();
                        }
                        kf1Var.n(yy7Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            kf1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = kf1Var.f(8);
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
    public final void B(vga vgaVar) {
        xe1 xe1Var = (xe1) vgaVar;
        fp.d(false);
        fp.E();
    }

    @Override
    public final void C(vga vgaVar, boolean z) {
        xe1 xe1Var = (xe1) vgaVar;
    }

    @Override
    public final void D(vga vgaVar, int i) {
        xe1 xe1Var = (xe1) vgaVar;
    }

    @Override
    public final void K(vga vgaVar, int i) {
        xe1 xe1Var = (xe1) vgaVar;
    }

    @Override
    public final void O(vga vgaVar, String str) {
        xe1 xe1Var = (xe1) vgaVar;
    }

    @Override
    public final void P(vga vgaVar, String str) {
        MediaController z;
        pa7 pa7Var;
        xe1 xe1Var = (xe1) vgaVar;
        if (xe1Var != null) {
            o5f.e("Must be called from the main thread.");
            yh9 yh9Var = xe1Var.j;
            if (yh9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = fp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            yh9Var.p(new Object());
            o5f.e("Must be called from the main thread.");
            if (!yh9Var.w()) {
                yh9.t();
            } else {
                yh9.x(new vjd(yh9Var, (byte) 3));
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                doc docVar = PhotoViewer.r0().G2;
                if (docVar != null) {
                    j = docVar.S();
                }
            } else if (z2 && (pa7Var = (z = MediaController.z()).v0) != null) {
                j = z.B(pa7Var);
            }
            if (j >= 0) {
                fp.x(j);
            }
            fp.d(true);
        }
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void l(vga vgaVar, int i) {
        xe1 xe1Var = (xe1) vgaVar;
        fp.d(false);
        fp.E();
    }

    @Override
    public final void m(vga vgaVar) {
        xe1 xe1Var = (xe1) vgaVar;
    }

    @Override
    public final void p(vga vgaVar, int i) {
        xe1 xe1Var = (xe1) vgaVar;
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

    public wu5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public wu5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public wu5(Context context, Looper looper, ipb ipbVar) {
        this.a = (byte) 5;
        new egf(context.getApplicationContext());
        ipbVar.a(looper, null);
        ipbVar.a(Looper.getMainLooper(), null);
    }

    public wu5() {
        this.a = (byte) 1;
    }
}
