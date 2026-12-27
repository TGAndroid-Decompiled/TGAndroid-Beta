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
public final class xx7 {
    public static final long t = ghe.X(500);
    public final String a;
    public final kb5 b;
    public final kb5 c;
    public final SparseArray d;
    public final cx4 e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public long j;
    public long k;
    public tx7 l;
    public final byte m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public volatile int r;
    public volatile int s;

    public xx7(String str, kb5 kb5Var, kb5 kb5Var2, int i, cx4 cx4Var) {
        boolean z;
        this.a = str;
        this.b = kb5Var;
        this.c = kb5Var2;
        boolean z2 = false;
        if (i != 0 && i != 1) {
            z = false;
        } else {
            z = true;
        }
        i4h.f(z);
        this.m = i;
        if ((i == 0 && cx4Var == null) || (i == 1 && cx4Var != null)) {
            z2 = true;
        }
        i4h.e("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z2);
        this.e = cx4Var;
        this.d = new SparseArray();
        this.h = -2;
        this.p = -9223372036854775807L;
        this.j = Long.MAX_VALUE;
    }

    public static wx7 c(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        wx7 wx7Var = (wx7) sparseArray.valueAt(0);
        for (int i = 1; i < sparseArray.size(); i++) {
            wx7 wx7Var2 = (wx7) sparseArray.valueAt(i);
            if (wx7Var2.f < wx7Var.f) {
                wx7Var = wx7Var2;
            }
        }
        return wx7Var;
    }

    public final void a(cx4 cx4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        String str = cx4Var.t;
        int h = vt7.h(str);
        int i2 = 0;
        boolean z5 = false;
        boolean z6 = false;
        if (h != 1 && h != 2) {
            z = false;
        } else {
            z = true;
        }
        i4h.h(z, "Unsupported track format: %s", str);
        if (h == 2) {
            bx4 a = cx4Var.a();
            a.F = (cx4Var.G + this.r) % 360;
            cx4Var = new cx4(a);
            if (this.m == 1) {
                cx4 cx4Var2 = this.e;
                cx4Var2.getClass();
                boolean c = cx4Var.c(cx4Var2);
                List list = cx4Var.w;
                List list2 = cx4Var2.w;
                if (!c) {
                    if (Objects.equals(cx4Var2.t, "video/avc") && Objects.equals(cx4Var.t, "video/avc") && list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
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
                                        byte[] bArr3 = rnf.a;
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
                    bx4 a2 = cx4Var.a();
                    a2.v = list;
                    cx4Var = new cx4(a2);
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
                i4h.q(z5);
                cx4 cx4Var3 = ((wx7) this.d.get(2)).a;
                if (Objects.equals(cx4Var3.t, cx4Var.t)) {
                    if (cx4Var3.A == cx4Var.A) {
                        if (cx4Var3.B == cx4Var.B) {
                            if (cx4Var3.G == cx4Var.G) {
                                cx4 cx4Var4 = this.e;
                                cx4Var4.getClass();
                                if (!cx4Var.c(cx4Var4)) {
                                    throw new Exception("The initialization data of the newly added track format doesn't match appendVideoFormat.");
                                }
                                return;
                            }
                            throw new Exception("Video format mismatch - rotationDegrees: " + cx4Var3.G + " != " + cx4Var.G);
                        }
                        throw new Exception("Video format mismatch - height: " + cx4Var3.B + " != " + cx4Var.B);
                    }
                    throw new Exception("Video format mismatch - width: " + cx4Var3.A + " != " + cx4Var.A);
                }
                throw new Exception("Video format mismatch - sampleMimeType: " + cx4Var3.t + " != " + cx4Var.t);
            } else if (h == 1) {
                if (this.d.indexOfKey(1) >= 0) {
                    z6 = true;
                }
                i4h.q(z6);
                cx4 cx4Var5 = ((wx7) this.d.get(1)).a;
                if (Objects.equals(cx4Var5.t, cx4Var.t)) {
                    if (cx4Var5.N == cx4Var.N) {
                        if (cx4Var5.P == cx4Var.P) {
                            if (!cx4Var5.c(cx4Var)) {
                                throw new Exception("Audio format mismatch - initializationData.");
                            }
                            return;
                        }
                        throw new Exception("Audio format mismatch - sampleRate: " + cx4Var5.P + " != " + cx4Var.P);
                    }
                    throw new Exception("Audio format mismatch - channelCount: " + cx4Var5.N + " != " + cx4Var.N);
                }
                throw new Exception("Audio format mismatch - sampleMimeType: " + cx4Var5.t + " != " + cx4Var.t);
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
        i4h.p("The track count should be set before the formats are added.", z2);
        if (this.d.size() < i5) {
            z3 = true;
        } else {
            z3 = false;
        }
        i4h.p("All track formats have already been added.", z3);
        if (this.d.indexOfKey(h) >= 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        i4h.o(h, "There is already a track of type %s", !z4);
        tx7 tx7Var = this.l;
        if (tx7Var == null) {
            kb5 kb5Var = this.b;
            String str2 = this.a;
            Object obj = kb5Var.a;
            try {
                wh3 wh3Var = new wh3(new l16(new pv7(new ok4(new FileOutputStream(str2)))));
                this.l = wh3Var;
                tx7Var = wh3Var;
            } catch (FileNotFoundException e) {
                throw new Exception("Error creating file output stream", e);
            }
        }
        wx7 wx7Var = new wx7(tx7Var.k(cx4Var), cx4Var);
        if (h == 1 && (i = cx4Var.R) > 0) {
            this.q = ghe.g0(i, 1000000L, cx4Var.P, RoundingMode.FLOOR);
        }
        this.d.put(h, wx7Var);
        ghe.M(h);
        LinkedHashMap linkedHashMap = je3.a;
        synchronized (je3.class) {
        }
        if (cx4Var.m != null) {
            while (true) {
                kt7[] kt7VarArr = cx4Var.m.a;
                if (i2 >= kt7VarArr.length) {
                    break;
                }
                this.l.g(kt7VarArr[i2]);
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
            tx7 tx7Var = this.l;
            if (tx7Var != null) {
                try {
                    tx7Var.close();
                } catch (ux7 e) {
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
                re4 re4Var = ((og3) this.c.a).o;
                if (length <= 0 && length != -1) {
                    z = false;
                }
                i4h.d(length, "Invalid file size = %s", z);
                re4Var.c = length;
            }
        }
    }

    public final boolean d(String str) {
        return ((k16) this.b.a).a(vt7.h(str)).contains(str);
    }

    public final boolean e(int r11, java.nio.ByteBuffer r12, boolean r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx7.e(int, java.nio.ByteBuffer, boolean, long):boolean");
    }
}
