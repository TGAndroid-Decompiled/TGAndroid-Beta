package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class yo8 {
    public static ks3 a;
    public static final yy4 b = new yy4(25165824, (byte) 3);
    public static final uw4 c = new uw4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final dc7 dc7Var, Runnable runnable) {
        TLRPC.Document I0 = dc7Var.I0();
        if (I0 != null) {
            final long j = I0.id;
            if (!mk7.w1(i).r4.M0.f && b.get(Long.valueOf(j)) == null && !c.containsKey(Long.valueOf(j))) {
                HashMap hashMap = d;
                ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j));
                if (arrayList != null) {
                    if (runnable != null) {
                        arrayList.add(runnable);
                    }
                    e.add(Long.valueOf(j));
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                if (runnable != null) {
                    arrayList2.add(runnable);
                }
                hashMap.put(Long.valueOf(j), arrayList2);
                final TLRPC.Message message = dc7Var.k;
                final String language = fj6.D0().y.getLanguage();
                final float f = nm.p;
                ks3 ks3Var = a;
                if (ks3Var == null) {
                    ks3Var = new ks3("pkpass", true);
                    a = ks3Var;
                }
                ks3Var.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.xo8.run():void");
                    }
                });
            }
        }
    }
}
