package defpackage;

import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
public final class xv7 {
    public final vk4 a;
    public final omd b;
    public final up4 f;
    public long g;
    public long h;
    public long j;
    public long k;
    public long l;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean i = true;
    public gk9 m = gk9.a(0L, 0L);
    public long n = 0;

    public xv7(vk4 vk4Var, omd omdVar) {
        this.a = vk4Var;
        this.b = omdVar;
        up4 up4Var = new up4((byte) 14, false);
        up4Var.b = ByteBuffer.allocateDirect(0);
        this.f = up4Var;
    }

    public final void a() {
        boolean z;
        if (this.i) {
            d();
            return;
        }
        ByteBuffer l = y11.l(this.c, this.b);
        int remaining = l.remaining();
        long j = remaining + 8;
        boolean z2 = false;
        if (this.k - this.l < j) {
            e(((Long) this.m.b.d()).longValue() + j, l);
            if (this.k - this.l >= j) {
                z = true;
            } else {
                z = false;
            }
            alf.q(z);
        }
        long j2 = this.l;
        vk4 vk4Var = this.a;
        vk4Var.a(j2);
        vk4Var.write(l);
        long j3 = remaining + j2;
        long longValue = ((Long) this.m.b.d()).longValue() - j3;
        if (longValue < 2147483647L) {
            z2 = true;
        }
        alf.q(z2);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt((int) longValue);
        String str = ayc.a;
        allocate.put("free".getBytes(StandardCharsets.UTF_8));
        allocate.flip();
        vk4Var.write(allocate);
        this.k = j2;
        f(j2 - this.j);
        this.m = gk9.a(Long.valueOf(j2), Long.valueOf(j2 + l.limit()));
        vk4Var.b.truncate(j3);
    }

    public final void b() {
        ArrayList arrayList;
        long j;
        long j2;
        boolean z = false;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.c;
            if (i >= arrayList2.size()) {
                break;
            }
            g((mmc) arrayList2.get(i));
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            g((mmc) arrayList.get(i2));
            i2++;
        }
        if (this.e.get()) {
            a();
            if (!arrayList.isEmpty()) {
                byte[] bArr = new byte[8];
                for (int i3 = 7; i3 >= 0; i3--) {
                    bArr[i3] = 0;
                }
                zz6 zz6Var = new zz6("auxiliary.tracks.offset", bArr, 0, 78);
                omd omdVar = this.b;
                omdVar.b(zz6Var);
                ByteBuffer g = y11.g();
                omd omdVar2 = new omd((byte) 9);
                omdVar2.b((vv7) omdVar.e);
                omdVar2.b(new zz6("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
                int size = arrayList.size();
                byte[] bArr2 = new byte[size + 2];
                bArr2[0] = 1;
                bArr2[1] = (byte) size;
                int i4 = 0;
                while (true) {
                    int i5 = 2;
                    if (i4 < size) {
                        mmc mmcVar = (mmc) arrayList.get(i4);
                        int i6 = mmcVar.b.h;
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 == 3) {
                                    continue;
                                } else if (i6 == 4) {
                                    i5 = 3;
                                } else {
                                    ft7.g(mmcVar.b.h, "Unsupported auxiliary track type ");
                                    return;
                                }
                            } else {
                                i5 = 1;
                            }
                        } else {
                            i5 = 0;
                        }
                        bArr2[i4 + 2] = (byte) i5;
                        i4++;
                    } else {
                        omdVar2.b(new zz6("auxiliary.tracks.map", bArr2, 0, 0));
                        ByteBuffer l = y11.l(arrayList, omdVar2);
                        long remaining = l.remaining() + g.remaining();
                        ByteBuffer allocate = ByteBuffer.allocate(16);
                        allocate.putInt(1);
                        String str = ayc.a;
                        allocate.put("axte".getBytes(StandardCharsets.UTF_8));
                        allocate.putLong(remaining + 16);
                        allocate.flip();
                        ByteBuffer a = mie.a(allocate, g, l);
                        long remaining2 = a.remaining();
                        char c = '\b';
                        byte[] bArr3 = new byte[8];
                        int i7 = 7;
                        while (true) {
                            j = 255;
                            if (i7 < 0) {
                                break;
                            }
                            bArr3[i7] = (byte) (255 & remaining2);
                            remaining2 >>= c;
                            i7--;
                            c = '\b';
                        }
                        omdVar.b(new zz6("auxiliary.tracks.length", bArr3, 0, 78));
                        a();
                        ((HashSet) omdVar.d).remove(zz6Var);
                        vk4 vk4Var = this.a;
                        FileChannel fileChannel = vk4Var.b;
                        long size2 = fileChannel.size();
                        byte[] bArr4 = new byte[8];
                        int i8 = 7;
                        while (i8 >= 0) {
                            bArr4[i8] = (byte) (size2 & j2);
                            size2 >>= 8;
                            i8--;
                            j = j;
                        }
                        omdVar.b(new zz6("auxiliary.tracks.offset", bArr4, 0, 78));
                        long size3 = fileChannel.size();
                        a();
                        if (size3 == fileChannel.size()) {
                            z = true;
                        }
                        alf.q(z);
                        vk4Var.a(fileChannel.size());
                        vk4Var.write(a);
                        return;
                    }
                }
            }
        }
    }

    public final void c(long j) {
        if (!this.i) {
            long j2 = this.l;
            if (j2 + j >= this.k) {
                e(Math.max(this.k + Math.min(1000000000L, Math.max(500000L, ((float) j2) * 0.2f)) + j, ((Long) this.m.b.d()).longValue()), y11.l(this.c, this.b));
            }
        }
    }

    public final void d() {
        ByteBuffer l = y11.l(this.c, this.b);
        int remaining = l.remaining();
        long j = this.h;
        long j2 = this.g;
        int i = ((l.remaining() + 8) > (j - j2) ? 1 : ((l.remaining() + 8) == (j - j2) ? 0 : -1));
        vk4 vk4Var = this.a;
        if (i <= 0) {
            vk4Var.a(j2);
            vk4Var.write(l);
            vk4Var.write(mie.c("free", ByteBuffer.allocate((int) ((this.h - vk4Var.b.position()) - 8))));
        } else {
            this.i = false;
            long j3 = this.l;
            this.k = j3;
            vk4Var.a(j3);
            vk4Var.write(l);
            this.m = gk9.a(Long.valueOf(this.k), Long.valueOf(this.k + remaining));
            ByteBuffer c = mie.c("free", ByteBuffer.allocate((int) ((this.h - this.g) - 8)));
            vk4Var.a(this.g);
            vk4Var.write(c);
        }
        f(this.l - this.j);
    }

    public final void e(long j, ByteBuffer byteBuffer) {
        boolean z;
        boolean z2 = false;
        if (j >= ((Long) this.m.b.d()).longValue()) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        if (j >= this.k) {
            z2 = true;
        }
        alf.q(z2);
        vk4 vk4Var = this.a;
        vk4Var.a(j);
        vk4Var.write(mie.c("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.k = j2;
        f(j2 - this.j);
        this.m = gk9.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) {
        vk4 vk4Var = this.a;
        vk4Var.a(this.j + 8);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        allocate.flip();
        vk4Var.write(allocate);
    }

    public final void g(defpackage.mmc r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xv7.g(mmc):void");
    }

    public final void h(mmc mmcVar, ByteBuffer byteBuffer, x31 x31Var) {
        e78 e78Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ix4 ix4Var = mmcVar.b;
        String str = ix4Var.t;
        boolean z = false;
        if (ix4Var.w.isEmpty() && mmcVar.j == null) {
            if (Objects.equals(str, "video/av01")) {
                ByteBuffer duplicate = byteBuffer.duplicate();
                ArrayList arrayList = new ArrayList();
                ArrayList b = ujf.b(duplicate);
                int size = b.size();
                int i8 = 0;
                ByteBuffer byteBuffer2 = null;
                ByteBuffer byteBuffer3 = null;
                while (i8 < size) {
                    Object obj = b.get(i8);
                    i8++;
                    d78 d78Var = (d78) obj;
                    byte b2 = d78Var.a;
                    if (b2 == 5) {
                        arrayList.add(vge.a(d78Var));
                    } else if (b2 == 1 && byteBuffer2 == null) {
                        byteBuffer2 = vge.a(d78Var);
                        byteBuffer3 = ByteBuffer.allocate(4);
                        byteBuffer3.put((byte) -127);
                        try {
                            e78Var = new e78(d78Var);
                        } catch (c78 unused) {
                            e78Var = null;
                        }
                        alf.l(e78Var, "No sequence header available.");
                        byteBuffer3.put((byte) ((e78Var.g << 5) | e78Var.h));
                        if (e78Var.i > 0) {
                            i = 128;
                        } else {
                            i = 0;
                        }
                        if (e78Var.l) {
                            i2 = 64;
                        } else {
                            i2 = 0;
                        }
                        int i9 = i | i2;
                        if (e78Var.m) {
                            i3 = 32;
                        } else {
                            i3 = 0;
                        }
                        int i10 = i9 | i3;
                        int i11 = 16;
                        if (e78Var.n) {
                            i4 = 16;
                        } else {
                            i4 = 0;
                        }
                        int i12 = i10 | i4;
                        if (e78Var.o) {
                            i5 = 8;
                        } else {
                            i5 = 0;
                        }
                        int i13 = i12 | i5;
                        if (e78Var.p) {
                            i6 = 4;
                        } else {
                            i6 = 0;
                        }
                        byteBuffer3.put((byte) (i13 | i6 | e78Var.q));
                        if (e78Var.j) {
                            i7 = e78Var.k & 15;
                        } else {
                            i7 = 0;
                            i11 = 0;
                        }
                        byteBuffer3.put((byte) (i11 | i7));
                        byteBuffer3.flip();
                    }
                }
                alf.l(byteBuffer2, "No sequence header available.");
                ByteBuffer a = mie.a(byteBuffer2, mie.a((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
                alf.l(byteBuffer3, "csdHeader is null.");
                mmcVar.j = mie.a(byteBuffer3, a).array();
            } else if (Objects.equals(str, "video/x-vnd.on2.vp9")) {
                mmcVar.j = ip2.b(byteBuffer.duplicate());
            }
        }
        if (mmcVar.k == -9223372036854775807L) {
            z = true;
        }
        alf.e("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", z);
        int i14 = x31Var.b;
        long j = x31Var.a;
        int i15 = x31Var.c;
        if (i14 != 0 && byteBuffer.remaining() != 0) {
            if ((i15 & 1) > 0) {
                mmcVar.i = true;
            }
            if (mmcVar.i || !zt7.m(str)) {
                mmcVar.f.addLast(new x31(j, byteBuffer.remaining(), i15));
                mmcVar.g.addLast(byteBuffer);
            }
        } else if ((i15 & 4) != 0) {
            mmcVar.k = j;
        }
        g(mmcVar);
        if (this.c.contains(mmcVar) && this.i && j - this.n >= 1000000) {
            d();
            this.n = j;
        }
    }
}
