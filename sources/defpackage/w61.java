package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class w61 {
    public final int a;
    public boolean b = false;
    public final int[] c = {-1, -1, -1, -1};

    public w61(int i) {
        this.a = i;
    }

    public static long a(int i) {
        if (i == 0) {
            return 604800L;
        }
        if (i == 1) {
            return 2592000L;
        }
        if (i == 3) {
            return 86400L;
        }
        if (i == 6) {
            return 172800L;
        }
        if (i == 5) {
            boolean z = f21.a;
            return Long.MAX_VALUE;
        }
        return Long.MAX_VALUE;
    }

    public static int b(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 0;
        }
        if (i == 3) {
            return 6;
        }
        return rha.F;
    }

    public static String f(int i) {
        if (i == 5) {
            return nd6.G(1, "Minutes", new Object[0]);
        }
        if (i == 3) {
            return nd6.G(1, "Days", new Object[0]);
        }
        if (i == 6) {
            return nd6.G(2, "Days", new Object[0]);
        }
        if (i == 0) {
            return nd6.G(1, "Weeks", new Object[0]);
        }
        if (i == 1) {
            return nd6.G(1, "Months", new Object[0]);
        }
        return nd6.M0(2131753812, null);
    }

    public final int c(int i) {
        boolean z = this.b;
        int[] iArr = this.c;
        if (!z) {
            this.b = true;
            for (int i2 = 0; i2 < 4; i2++) {
                iArr[i2] = rha.q().getInt(mk9.k(i2, "keep_media_type_"), b(i2));
            }
        }
        int i3 = iArr[i];
        if (i3 == -1) {
            return rha.F;
        }
        return i3;
    }

    public final ArrayList d(int i) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        SharedPreferences j = aec.h(this.a).j();
        String string = j.getString("keep_media_exceptions_" + i, "");
        if (TextUtils.isEmpty(string)) {
            return arrayList;
        }
        ByteBuffer wrap = ByteBuffer.wrap(Utilities.v(string));
        int i2 = wrap.getInt();
        for (int i3 = 0; i3 < i2; i3++) {
            long j2 = wrap.getLong();
            u61 u61Var = new u61(j2, wrap.getInt());
            if (!hashSet.contains(Long.valueOf(j2))) {
                hashSet.add(Long.valueOf(j2));
                arrayList.add(u61Var);
            }
        }
        wrap.clear();
        return arrayList;
    }

    public final LongSparseArray e() {
        LongSparseArray longSparseArray = new LongSparseArray();
        for (int i = 0; i < 3; i++) {
            ArrayList d = d(i);
            for (int i2 = 0; i2 < d.size(); i2++) {
                longSparseArray.put(((u61) d.get(i2)).a, (u61) d.get(i2));
            }
        }
        return longSparseArray;
    }

    public final void g(ArrayList arrayList) {
        int i;
        int i2 = this.a;
        ld4 ld4Var = ad4.G(i2).d;
        ld4Var.getClass();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        LongSparseArray longSparseArray = new LongSparseArray();
        ld4Var.h(new bp1(ld4Var, arrayList, longSparseArray, countDownLatch, (byte) 18));
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            fd4.g(e, true);
        }
        LongSparseArray e2 = e();
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            long keyAt = longSparseArray.keyAt(i3);
            ArrayList arrayList2 = (ArrayList) longSparseArray.valueAt(i3);
            if (keyAt >= 0) {
                i = 0;
            } else {
                long j = -keyAt;
                TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(j));
                if (N0 == null) {
                    N0 = nh7.a0(i2).Q(j);
                }
                if (N0 == null) {
                    i = -1;
                } else if (de2.T(N0)) {
                    i = 2;
                } else {
                    i = 1;
                }
            }
            u61 u61Var = (u61) e2.get(keyAt);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                v61 v61Var = (v61) arrayList2.get(i4);
                if (i >= 0) {
                    v61Var.c = i;
                }
                if (u61Var != null) {
                    v61Var.b = u61Var.b;
                }
            }
        }
    }

    public final void h(int i, ArrayList arrayList) {
        String k = mk9.k(i, "keep_media_exceptions_");
        boolean isEmpty = arrayList.isEmpty();
        int i2 = this.a;
        if (isEmpty) {
            aec.h(i2).j().edit().remove(k).apply();
            return;
        }
        int size = arrayList.size();
        ByteBuffer allocate = ByteBuffer.allocate((size * 12) + 4);
        allocate.putInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            allocate.putLong(((u61) arrayList.get(i3)).a);
            allocate.putInt(((u61) arrayList.get(i3)).b);
        }
        aec.h(i2).j().edit().putString(k, Utilities.f(allocate.array())).apply();
        allocate.clear();
    }
}
