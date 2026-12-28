package defpackage;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
public final class w71 implements Runnable {
    public final byte a;
    public final s81 b;

    public w71(s81 s81Var, byte b) {
        this.a = b;
        this.b = s81Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                s81 s81Var = this.b;
                s81Var.resumeDelayedFragmentAnimation();
                s81Var.O = false;
                s81Var.I0(true);
                s81Var.G0();
                return;
            case 1:
                s81 s81Var2 = this.b;
                s81Var2.getFileLoader().d.c();
                w81 w81Var = new w81(false);
                LongSparseArray longSparseArray = new LongSparseArray();
                s81Var2.s0(og4.k(4), 6, longSparseArray, w81Var);
                s81Var2.s0(og4.k(0), 0, longSparseArray, w81Var);
                s81Var2.s0(og4.k(100), 0, longSparseArray, w81Var);
                s81Var2.s0(og4.k(2), 1, longSparseArray, w81Var);
                s81Var2.s0(og4.k(101), 1, longSparseArray, w81Var);
                s81Var2.s0(og4.k(1), 4, longSparseArray, w81Var);
                s81Var2.s0(og4.k(6), 6, longSparseArray, w81Var);
                s81Var2.s0(og4.k(3), 2, longSparseArray, w81Var);
                s81Var2.s0(og4.k(5), 2, longSparseArray, w81Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < longSparseArray.size(); i++) {
                    l81 l81Var = (l81) longSparseArray.valueAt(i);
                    arrayList.add(l81Var);
                    if (s81Var2.getMessagesController().f2(((l81) arrayList.get(i)).a) == null) {
                        long j = l81Var.a;
                        if (j > 0) {
                            arrayList2.add(Long.valueOf(j));
                        } else {
                            arrayList3.add(Long.valueOf(j));
                        }
                    }
                }
                Collections.sort(w81Var.d, new ua((byte) 14));
                Collections.sort(w81Var.e, new ua((byte) 14));
                Collections.sort(w81Var.f, new ua((byte) 14));
                Collections.sort(w81Var.g, new ua((byte) 14));
                Collections.sort(w81Var.h, new ua((byte) 14));
                s81Var2.getMessagesStorage().a.b(new y71(s81Var2, arrayList2, arrayList3, arrayList, w81Var, (byte) 0));
                return;
            default:
                s81 s81Var3 = this.b;
                s81Var3.f = s81.v0(og4.k(4), 5);
                if (!s81.l0) {
                    s81Var3.n = s81.v0(og4.k(4), 4);
                    if (!s81.l0) {
                        long v0 = s81.v0(og4.k(0), 0);
                        s81Var3.y = v0;
                        s81Var3.y = s81.v0(og4.k(100), 0) + v0;
                        if (!s81.l0) {
                            long v02 = s81.v0(og4.k(2), 0);
                            s81Var3.H = v02;
                            s81Var3.H = s81.v0(og4.k(101), 0) + v02;
                            if (!s81.l0) {
                                s81Var3.I = s81.v0(nm.R0(), 1);
                                boolean z = y21.a;
                                if (!s81.l0) {
                                    long v03 = s81.v0(og4.k(3), 1);
                                    s81Var3.r = v03;
                                    s81Var3.r = s81.v0(og4.k(5), 1) + v03;
                                    if (!s81.l0) {
                                        long v04 = s81.v0(og4.k(3), 2);
                                        s81Var3.x = v04;
                                        s81Var3.x = s81.v0(og4.k(5), 2) + v04;
                                        if (!s81.l0) {
                                            s81Var3.J = s81.v0(new File(og4.k(4), "acache"), 0);
                                            if (!s81.l0) {
                                                s81Var3.h = s81.v0(og4.k(4), 3);
                                                if (!s81.l0) {
                                                    s81Var3.J += s81Var3.h;
                                                    s81Var3.s = s81.v0(og4.k(1), 0);
                                                    s81Var3.w = s81.v0(og4.k(6), 0);
                                                    if (!s81.l0) {
                                                        long j2 = s81Var3.f + s81Var3.n + s81Var3.H + s81Var3.I + s81Var3.s + s81Var3.y + s81Var3.r + s81Var3.x + s81Var3.w + s81Var3.J;
                                                        s81.n0 = Long.valueOf(j2);
                                                        s81Var3.K = j2;
                                                        s81.m0 = System.currentTimeMillis();
                                                        ArrayList g1 = nm.g1();
                                                        File file = (File) g1.get(0);
                                                        file.getAbsolutePath();
                                                        if (!TextUtils.isEmpty(fna.c0)) {
                                                            int size = g1.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                File file2 = (File) g1.get(i2);
                                                                if (file2.getAbsolutePath().startsWith(fna.c0)) {
                                                                    file = file2;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            StatFs statFs = new StatFs(file.getPath());
                                                            long blockSizeLong = statFs.getBlockSizeLong();
                                                            long availableBlocksLong = statFs.getAvailableBlocksLong();
                                                            s81Var3.L = statFs.getBlockCountLong() * blockSizeLong;
                                                            s81Var3.M = availableBlocksLong * blockSizeLong;
                                                        } catch (Exception e) {
                                                            tg4.g(e, true);
                                                        }
                                                        nm.h3(new w71(s81Var3, (byte) 0));
                                                        bh4 bh4Var = s81Var3.getFileLoader().d;
                                                        bh4Var.d();
                                                        bh4Var.a.b(new w71(s81Var3, (byte) 1));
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
