package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
public class we3 {
    public final Context a;
    public final ok0 b;
    public boolean c = false;

    public we3(Context context) {
        this.a = context;
        this.b = new ok0(context, 0);
    }

    public void a(android.content.Context r14, int r15, defpackage.f50 r16, android.os.Handler r17, defpackage.v84 r18, java.util.ArrayList r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we3.a(android.content.Context, int, f50, android.os.Handler, v84, java.util.ArrayList):void");
    }

    public qc3 b(Context context) {
        return new k40(context, (byte) 2).b();
    }

    public void c(android.content.Context r18, int r19, android.os.Handler r20, defpackage.v84 r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we3.c(android.content.Context, int, android.os.Handler, v84, java.util.ArrayList):void");
    }

    public final ei0[] d(Handler handler, v84 v84Var, v84 v84Var2, v84 v84Var3, v84 v84Var4) {
        ArrayList arrayList = new ArrayList();
        c(this.a, this.c ? 1 : 0, handler, v84Var, arrayList);
        Context context = this.a;
        a(this.a, this.c ? 1 : 0, b(context), handler, v84Var2, arrayList);
        arrayList.add(new fub(v84Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new pl7(v84Var4, looper));
        }
        arrayList.add(new nb1());
        arrayList.add(new ft5(new gl0(context, (byte) 0)));
        return (ei0[]) arrayList.toArray(new ei0[0]);
    }
}
