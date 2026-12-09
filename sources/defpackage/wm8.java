package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class wm8 {
    public static er3 a;
    public static final hx4 b = new hx4(25165824, (byte) 2);
    public static final bv4 c = new bv4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final pa7 pa7Var, Runnable runnable) {
        TLRPC.Document F0 = pa7Var.F0();
        if (F0 != null) {
            final long j = F0.id;
            if (!xi7.s1(i).n4.G0.f && b.get(Long.valueOf(j)) == null && !c.containsKey(Long.valueOf(j))) {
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
                final TLRPC.Message message = pa7Var.k;
                final String language = kh6.D0().y.getLanguage();
                final float f = bm.p;
                er3 er3Var = a;
                if (er3Var == null) {
                    er3Var = new er3("pkpass", true);
                    a = er3Var;
                }
                er3Var.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm8.run():void");
                    }
                });
            }
        }
    }
}
