package defpackage;

import android.graphics.Bitmap;
import java.lang.ref.WeakReference;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RLottieNative;
public final class z4b extends ai9 {
    public int d1;
    public int e1;
    public int f1;
    public Bitmap g1;
    public final RLottieNative[] h1;
    public final int[] i1;
    public final int[] j1;
    public final RLottieNative[] k1;
    public final int[] l1;
    public final int[] m1;
    public boolean n1;

    public z4b(String str, int i, int i2) {
        super(str, i, i2);
        this.h1 = new RLottieNative[5];
        this.i1 = new int[5];
        this.j1 = new int[5];
        this.k1 = new RLottieNative[3];
        this.l1 = new int[3];
        this.m1 = new int[3];
    }

    public static int T(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return 4;
        }
        return 3;
    }

    public final void S(boolean z) {
        int i = 0;
        int i2 = 0;
        while (true) {
            RLottieNative[] rLottieNativeArr = this.h1;
            if (i2 >= rLottieNativeArr.length) {
                break;
            }
            RLottieNative rLottieNative = rLottieNativeArr[i2];
            if (rLottieNative != null) {
                if (z && rLottieNative == this.o0) {
                    this.o0 = null;
                }
                this.h1[i2].d();
                this.h1[i2] = null;
            }
            i2++;
        }
        while (true) {
            RLottieNative[] rLottieNativeArr2 = this.k1;
            if (i < rLottieNativeArr2.length) {
                RLottieNative rLottieNative2 = rLottieNativeArr2[i];
                if (rLottieNative2 != null) {
                    if (z && rLottieNative2 == this.W0) {
                        this.W0 = null;
                    }
                    this.k1[i].d();
                    this.k1[i] = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int e() {
        if (this.n0) {
            return 3;
        }
        if (this.o0 == null || (this.N == 2 && this.W0 == null)) {
            return 2;
        }
        return 1;
    }

    @Override
    public final void l() {
        if (this.Z) {
            i();
            if (this.T == null) {
                S(false);
            }
        }
        if (this.o0 == null && this.W0 == null) {
            A();
            return;
        }
        this.X = true;
        if (!r()) {
            stop();
        }
        E();
    }

    @Override
    public final int x(Bitmap bitmap, boolean z) {
        Runnable runnable;
        boolean z2;
        if (this.g1 == null) {
            try {
                this.g1 = Bitmap.createBitmap(this.b, this.c, Bitmap.Config.ARGB_8888);
            } catch (Throwable th) {
                pj4.g(th, true);
                return 2;
            }
        }
        int i = -1;
        if (this.N == 1) {
            int i2 = 0;
            while (true) {
                RLottieNative[] rLottieNativeArr = this.h1;
                if (i2 >= rLottieNativeArr.length) {
                    break;
                }
                RLottieNative rLottieNative = rLottieNativeArr[i2];
                int i3 = this.j1[i2];
                Bitmap bitmap2 = this.g1;
                if (i2 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i = rLottieNative.c(i3, bitmap2, z2);
                if (i2 != 0) {
                    int[] iArr = this.j1;
                    int i4 = iArr[i2] + 1;
                    if (i4 < this.i1[i2]) {
                        iArr[i2] = i4;
                    } else if (i2 != 4) {
                        iArr[i2] = 0;
                        this.R = false;
                        if (this.W0 != null) {
                            this.N = (byte) 2;
                        }
                    }
                }
                i2++;
            }
        } else {
            if (this.Z0) {
                int i5 = 0;
                while (true) {
                    int[] iArr2 = this.m1;
                    if (i5 >= iArr2.length) {
                        break;
                    }
                    iArr2[i5] = this.l1[i5] - 1;
                    i5++;
                }
            }
            if (this.n1) {
                int[] iArr3 = this.j1;
                int i6 = iArr3[0] + 1;
                if (i6 < this.i1[0]) {
                    iArr3[0] = i6;
                } else {
                    iArr3[0] = -1;
                }
            }
            this.h1[0].c(Math.max(this.j1[0], 0), this.g1, true);
            int i7 = 0;
            while (true) {
                RLottieNative[] rLottieNativeArr2 = this.k1;
                if (i7 >= rLottieNativeArr2.length) {
                    break;
                }
                RLottieNative rLottieNative2 = rLottieNativeArr2[i7];
                int i8 = this.m1[i7];
                if (i8 < 0) {
                    i8 = this.l1[i7] - 1;
                }
                rLottieNative2.c(i8, this.g1, false);
                if (!this.R) {
                    int[] iArr4 = this.m1;
                    int i9 = iArr4[i7] + 1;
                    if (i9 < this.l1[i7]) {
                        iArr4[i7] = i9;
                    } else {
                        iArr4[i7] = -1;
                    }
                }
                i7++;
            }
            int c = this.h1[4].c(this.j1[4], this.g1, false);
            int[] iArr5 = this.j1;
            int i10 = iArr5[4] + 1;
            if (i10 < this.i1[4]) {
                iArr5[4] = i10;
            }
            int[] iArr6 = this.m1;
            if (iArr6[0] == -1 && iArr6[1] == -1 && iArr6[2] == -1) {
                this.R = true;
                this.Q++;
            }
            int i11 = this.d1;
            int i12 = this.f1;
            if (i11 == i12 && i12 == this.e1) {
                if (this.m1[0] == this.l1[0] - 100) {
                    this.n1 = true;
                    if (i11 == 5) {
                        WeakReference weakReference = this.L;
                        if (weakReference == null) {
                            runnable = null;
                        } else {
                            runnable = (Runnable) weakReference.get();
                        }
                        if (runnable != null) {
                            cm.f3(runnable);
                        }
                    }
                }
            } else {
                this.j1[0] = -1;
            }
            i = c;
        }
        if (i < 0) {
            return 2;
        }
        Utilities.copyBitmaps(this.g1, bitmap);
        return 1;
    }

    @Override
    public final void y(boolean z) {
        this.m0 = false;
        this.n0 = true;
        i();
        g();
        if (!this.a1 && !this.X0) {
            if (this.T == null) {
                S(true);
                A();
                return;
            }
            this.Z = true;
            return;
        }
        this.Y0 = true;
    }

    @Override
    public final void d() {
    }
}
