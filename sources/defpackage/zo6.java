package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class zo6 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public zo6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo6.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo6.b():void");
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo6.c():void");
    }

    private final void d() {
        fz8 fz8Var = (fz8) this.c;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.b;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        fz8Var.b(false);
    }

    private final void e() {
        long j;
        d5a d5aVar = (d5a) this.c;
        long j2 = this.b;
        g7a V1 = ((vh7) this.d).V1(f7a.a(j2));
        long[] jArr = (long[]) f7a.a.get(Long.valueOf(j2));
        if (jArr != null) {
            j = jArr[1];
        } else {
            j = 0;
        }
        if (V1 != null) {
            d5aVar.a = V1;
        }
        if (j > 0 && d5aVar.b > 0) {
            d5aVar.b = j;
        }
    }

    private final void f() {
        m5a m5aVar = (m5a) this.c;
        m5aVar.H1 = this.b;
        ((Runnable) this.d).run();
        m5aVar.H1 = 0L;
    }

    private final void g() {
        long j;
        Bitmap bitmap = (Bitmap) this.d;
        y6a y6aVar = (y6a) ((qs8) this.c).b;
        ArrayList arrayList = y6aVar.P;
        ArrayList arrayList2 = y6aVar.Q;
        int size = arrayList2.size() - 1;
        if (!y6aVar.K && !y6aVar.r()) {
            long j2 = this.b;
            if (size < 0 || j2 >= ((Long) arrayList2.get(size)).longValue() + y6aVar.R) {
                arrayList.add(bitmap);
                arrayList2.add(Long.valueOf(j2));
                if (arrayList.size() > 48) {
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        if (size2 % 2 == 1) {
                            ((Bitmap) arrayList.remove(size2)).recycle();
                            arrayList2.remove(size2);
                        }
                    }
                    long j3 = y6aVar.R;
                    if (j3 == 0) {
                        j = 500000;
                    } else {
                        j = j3 << 1;
                    }
                    y6aVar.R = j;
                    return;
                }
                return;
            }
        }
        bitmap.recycle();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo6.run():void");
    }

    public zo6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
