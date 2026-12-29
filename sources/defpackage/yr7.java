package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
public final class yr7 {
    public static final long t = lbf.X(500);
    public final String a;
    public final cf3 b;
    public final sw9 c;
    public final SparseArray d;
    public final et4 e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public long j;
    public long k;
    public ur7 l;
    public final byte m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public volatile int r;
    public volatile int s;

    public yr7(String str, cf3 cf3Var, sw9 sw9Var, int i, et4 et4Var) {
        boolean z;
        this.a = str;
        this.b = cf3Var;
        this.c = sw9Var;
        boolean z2 = false;
        if (i != 0 && i != 1) {
            z = false;
        } else {
            z = true;
        }
        wyh.f(z);
        this.m = i;
        if ((i == 0 && et4Var == null) || (i == 1 && et4Var != null)) {
            z2 = true;
        }
        wyh.e("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z2);
        this.e = et4Var;
        this.d = new SparseArray();
        this.h = -2;
        this.p = -9223372036854775807L;
        this.j = Long.MAX_VALUE;
    }

    public static xr7 c(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        xr7 xr7Var = (xr7) sparseArray.valueAt(0);
        for (int i = 1; i < sparseArray.size(); i++) {
            xr7 xr7Var2 = (xr7) sparseArray.valueAt(i);
            if (xr7Var2.f < xr7Var.f) {
                xr7Var = xr7Var2;
            }
        }
        return xr7Var;
    }

    public final void a(et4 et4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        String str = et4Var.t;
        int h = xn7.h(str);
        int i2 = 0;
        boolean z5 = false;
        boolean z6 = false;
        if (h != 1 && h != 2) {
            z = false;
        } else {
            z = true;
        }
        wyh.h(z, "Unsupported track format: %s", str);
        if (h == 2) {
            dt4 a = et4Var.a();
            a.F = (et4Var.G + this.r) % 360;
            et4Var = new et4(a);
            if (this.m == 1) {
                et4 et4Var2 = this.e;
                et4Var2.getClass();
                boolean c = et4Var.c(et4Var2);
                List list = et4Var.w;
                List list2 = et4Var2.w;
                if (!c) {
                    if (Objects.equals(et4Var2.t, "video/avc") && Objects.equals(et4Var.t, "video/avc") && list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
                        byte[] bArr = (byte[]) list2.get(0);
                        byte[] bArr2 = (byte[]) list.get(0);
                        if (7 < bArr.length && bArr.length == bArr2.length) {
                            int i3 = 0;
                            while (true) {
                                if (i3 < bArr.length) {
                                    if (i3 != 7 && bArr[i3] != bArr2[i3]) {
                                        break;
                                    }
                                    i3++;
                                } else {
                                    int i4 = 0;
                                    while (true) {
                                        byte[] bArr3 = thg.a;
                                        if (i4 < 4) {
                                            if (bArr[i4] != bArr3[i4]) {
                                                break;
                                            }
                                            i4++;
                                        } else if ((bArr[4] & 31) == 7 && bArr[5] != 0) {
                                            if (bArr2[7] < bArr[7]) {
                                                list = list2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    list = null;
                }
                if (list != null) {
                    dt4 a2 = et4Var.a();
                    a2.v = list;
                    et4Var = new et4(a2);
                } else {
                    throw new Exception("Switching to MUXER_MODE_APPEND will fail.");
                }
            }
        }
        if (this.m == 2) {
            if (h == 2) {
                if (this.d.indexOfKey(2) >= 0) {
                    z5 = true;
                }
                wyh.q(z5);
                et4 et4Var3 = ((xr7) this.d.get(2)).a;
                if (Objects.equals(et4Var3.t, et4Var.t)) {
                    if (et4Var3.A == et4Var.A) {
                        if (et4Var3.B == et4Var.B) {
                            if (et4Var3.G == et4Var.G) {
                                et4 et4Var4 = this.e;
                                et4Var4.getClass();
                                if (!et4Var.c(et4Var4)) {
                                    throw new Exception("The initialization data of the newly added track format doesn't match appendVideoFormat.");
                                }
                                return;
                            }
                            throw new Exception("Video format mismatch - rotationDegrees: " + et4Var3.G + " != " + et4Var.G);
                        }
                        throw new Exception("Video format mismatch - height: " + et4Var3.B + " != " + et4Var.B);
                    }
                    throw new Exception("Video format mismatch - width: " + et4Var3.A + " != " + et4Var.A);
                }
                throw new Exception("Video format mismatch - sampleMimeType: " + et4Var3.t + " != " + et4Var.t);
            } else if (h == 1) {
                if (this.d.indexOfKey(1) >= 0) {
                    z6 = true;
                }
                wyh.q(z6);
                et4 et4Var5 = ((xr7) this.d.get(1)).a;
                if (Objects.equals(et4Var5.t, et4Var.t)) {
                    if (et4Var5.N == et4Var.N) {
                        if (et4Var5.P == et4Var.P) {
                            if (!et4Var5.c(et4Var)) {
                                throw new Exception("Audio format mismatch - initializationData.");
                            }
                            return;
                        }
                        throw new Exception("Audio format mismatch - sampleRate: " + et4Var5.P + " != " + et4Var.P);
                    }
                    throw new Exception("Audio format mismatch - channelCount: " + et4Var5.N + " != " + et4Var.N);
                }
                throw new Exception("Audio format mismatch - sampleMimeType: " + et4Var5.t + " != " + et4Var.t);
            } else {
                return;
            }
        }
        int i5 = this.s;
        if (i5 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        wyh.p("The track count should be set before the formats are added.", z2);
        if (this.d.size() < i5) {
            z3 = true;
        } else {
            z3 = false;
        }
        wyh.p("All track formats have already been added.", z3);
        if (this.d.indexOfKey(h) >= 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        wyh.o(h, "There is already a track of type %s", !z4);
        ur7 ur7Var = this.l;
        if (ur7Var == null) {
            cf3 cf3Var = this.b;
            String str2 = this.a;
            Object obj = cf3Var.b;
            try {
                df3 df3Var = new df3(new xv5(new rp7(new wg4(new FileOutputStream(str2)))));
                this.l = df3Var;
                ur7Var = df3Var;
            } catch (FileNotFoundException e) {
                throw new Exception("Error creating file output stream", e);
            }
        }
        xr7 xr7Var = new xr7(ur7Var.k(et4Var), et4Var);
        if (h == 1 && (i = et4Var.R) > 0) {
            this.q = lbf.g0(i, 1000000L, et4Var.P, RoundingMode.FLOOR);
        }
        this.d.put(h, xr7Var);
        lbf.M(h);
        LinkedHashMap linkedHashMap = nb3.a;
        synchronized (nb3.class) {
        }
        if (et4Var.m != null) {
            while (true) {
                mn7[] mn7VarArr = et4Var.m.a;
                if (i2 >= mn7VarArr.length) {
                    break;
                }
                this.l.g(mn7VarArr[i2]);
                i2++;
            }
        }
        if (this.d.size() == i5) {
            this.f = true;
        }
    }

    public final void b(int i) {
        boolean z = true;
        if (i != 0 || this.m != 1) {
            this.f = false;
            ur7 ur7Var = this.l;
            if (ur7Var != null) {
                try {
                    ur7Var.close();
                } catch (vr7 e) {
                    if (i == 1) {
                        String message = e.getMessage();
                        message.getClass();
                        if (message.equals("Failed to stop the MediaMuxer")) {
                            return;
                        }
                    }
                    throw e;
                }
            }
            if (i == 0) {
                long length = new File(this.a).length();
                if (length <= 0) {
                    length = -1;
                }
                db4 db4Var = ((sd3) this.c.b).o;
                if (length <= 0 && length != -1) {
                    z = false;
                }
                wyh.d(length, "Invalid file size = %s", z);
                db4Var.c = length;
            }
        }
    }

    public final boolean d(String str) {
        return ((wv5) this.b.b).a(xn7.h(str)).contains(str);
    }

    public final boolean e(int r11, java.nio.ByteBuffer r12, boolean r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yr7.e(int, java.nio.ByteBuffer, boolean, long):boolean");
    }
}
