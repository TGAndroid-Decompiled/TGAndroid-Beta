package defpackage;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
public final class x71 implements Runnable {
    public final byte a;
    public final t81 b;

    public x71(t81 t81Var, byte b) {
        this.a = b;
        this.b = t81Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                t81 t81Var = this.b;
                t81Var.resumeDelayedFragmentAnimation();
                t81Var.O = false;
                t81Var.I0(true);
                t81Var.G0();
                return;
            case 1:
                t81 t81Var2 = this.b;
                t81Var2.getFileLoader().d.c();
                x81 x81Var = new x81(false);
                LongSparseArray longSparseArray = new LongSparseArray();
                t81Var2.s0(pg4.k(4), 6, longSparseArray, x81Var);
                t81Var2.s0(pg4.k(0), 0, longSparseArray, x81Var);
                t81Var2.s0(pg4.k(100), 0, longSparseArray, x81Var);
                t81Var2.s0(pg4.k(2), 1, longSparseArray, x81Var);
                t81Var2.s0(pg4.k(101), 1, longSparseArray, x81Var);
                t81Var2.s0(pg4.k(1), 4, longSparseArray, x81Var);
                t81Var2.s0(pg4.k(6), 6, longSparseArray, x81Var);
                t81Var2.s0(pg4.k(3), 2, longSparseArray, x81Var);
                t81Var2.s0(pg4.k(5), 2, longSparseArray, x81Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < longSparseArray.size(); i++) {
                    m81 m81Var = (m81) longSparseArray.valueAt(i);
                    arrayList.add(m81Var);
                    if (t81Var2.getMessagesController().f2(((m81) arrayList.get(i)).a) == null) {
                        long j = m81Var.a;
                        if (j > 0) {
                            arrayList2.add(Long.valueOf(j));
                        } else {
                            arrayList3.add(Long.valueOf(j));
                        }
                    }
                }
                Collections.sort(x81Var.d, new ua((byte) 14));
                Collections.sort(x81Var.e, new ua((byte) 14));
                Collections.sort(x81Var.f, new ua((byte) 14));
                Collections.sort(x81Var.g, new ua((byte) 14));
                Collections.sort(x81Var.h, new ua((byte) 14));
                t81Var2.getMessagesStorage().a.b(new z71(t81Var2, arrayList2, arrayList3, arrayList, x81Var, (byte) 0));
                return;
            default:
                t81 t81Var3 = this.b;
                t81Var3.f = t81.v0(pg4.k(4), 5);
                if (!t81.l0) {
                    t81Var3.n = t81.v0(pg4.k(4), 4);
                    if (!t81.l0) {
                        long v0 = t81.v0(pg4.k(0), 0);
                        t81Var3.y = v0;
                        t81Var3.y = t81.v0(pg4.k(100), 0) + v0;
                        if (!t81.l0) {
                            long v02 = t81.v0(pg4.k(2), 0);
                            t81Var3.H = v02;
                            t81Var3.H = t81.v0(pg4.k(101), 0) + v02;
                            if (!t81.l0) {
                                t81Var3.I = t81.v0(nm.R0(), 1);
                                boolean z = z21.a;
                                if (!t81.l0) {
                                    long v03 = t81.v0(pg4.k(3), 1);
                                    t81Var3.r = v03;
                                    t81Var3.r = t81.v0(pg4.k(5), 1) + v03;
                                    if (!t81.l0) {
                                        long v04 = t81.v0(pg4.k(3), 2);
                                        t81Var3.x = v04;
                                        t81Var3.x = t81.v0(pg4.k(5), 2) + v04;
                                        if (!t81.l0) {
                                            t81Var3.J = t81.v0(new File(pg4.k(4), "acache"), 0);
                                            if (!t81.l0) {
                                                t81Var3.h = t81.v0(pg4.k(4), 3);
                                                if (!t81.l0) {
                                                    t81Var3.J += t81Var3.h;
                                                    t81Var3.s = t81.v0(pg4.k(1), 0);
                                                    t81Var3.w = t81.v0(pg4.k(6), 0);
                                                    if (!t81.l0) {
                                                        long j2 = t81Var3.f + t81Var3.n + t81Var3.H + t81Var3.I + t81Var3.s + t81Var3.y + t81Var3.r + t81Var3.x + t81Var3.w + t81Var3.J;
                                                        t81.n0 = Long.valueOf(j2);
                                                        t81Var3.K = j2;
                                                        t81.m0 = System.currentTimeMillis();
                                                        ArrayList g1 = nm.g1();
                                                        File file = (File) g1.get(0);
                                                        file.getAbsolutePath();
                                                        if (!TextUtils.isEmpty(apa.c0)) {
                                                            int size = g1.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                File file2 = (File) g1.get(i2);
                                                                if (file2.getAbsolutePath().startsWith(apa.c0)) {
                                                                    file = file2;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            StatFs statFs = new StatFs(file.getPath());
                                                            long blockSizeLong = statFs.getBlockSizeLong();
                                                            long availableBlocksLong = statFs.getAvailableBlocksLong();
                                                            t81Var3.L = statFs.getBlockCountLong() * blockSizeLong;
                                                            t81Var3.M = availableBlocksLong * blockSizeLong;
                                                        } catch (Exception e) {
                                                            ug4.g(e, true);
                                                        }
                                                        nm.h3(new x71(t81Var3, (byte) 0));
                                                        ch4 ch4Var = t81Var3.getFileLoader().d;
                                                        ch4Var.d();
                                                        ch4Var.a.b(new x71(t81Var3, (byte) 1));
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
