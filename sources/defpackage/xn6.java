package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class xn6 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public xn6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn6.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn6.b():void");
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn6.c():void");
    }

    private final void d() {
        xx8 xx8Var = (xx8) this.c;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.b;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        xx8Var.b(false);
    }

    private final void e() {
        long j;
        w3a w3aVar = (w3a) this.c;
        long j2 = this.b;
        z5a R1 = ((ug7) this.d).R1(y5a.a(j2));
        long[] jArr = (long[]) y5a.a.get(Long.valueOf(j2));
        if (jArr != null) {
            j = jArr[1];
        } else {
            j = 0;
        }
        if (R1 != null) {
            w3aVar.a = R1;
        }
        if (j > 0 && w3aVar.b > 0) {
            w3aVar.b = j;
        }
    }

    private final void f() {
        g4a g4aVar = (g4a) this.c;
        g4aVar.G1 = this.b;
        ((Runnable) this.d).run();
        g4aVar.G1 = 0L;
    }

    private final void g() {
        long j;
        Bitmap bitmap = (Bitmap) this.d;
        r5a r5aVar = (r5a) ((pf9) this.c).b;
        ArrayList arrayList = r5aVar.P;
        ArrayList arrayList2 = r5aVar.Q;
        int size = arrayList2.size() - 1;
        if (!r5aVar.K && !r5aVar.q()) {
            long j2 = this.b;
            if (size < 0 || j2 >= ((Long) arrayList2.get(size)).longValue() + r5aVar.R) {
                arrayList.add(bitmap);
                arrayList2.add(Long.valueOf(j2));
                if (arrayList.size() > 48) {
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        if (size2 % 2 == 1) {
                            ((Bitmap) arrayList.remove(size2)).recycle();
                            arrayList2.remove(size2);
                        }
                    }
                    long j3 = r5aVar.R;
                    if (j3 == 0) {
                        j = 500000;
                    } else {
                        j = j3 << 1;
                    }
                    r5aVar.R = j;
                    return;
                }
                return;
            }
        }
        bitmap.recycle();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn6.run():void");
    }

    public xn6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
