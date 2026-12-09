package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
public class ye3 {
    public final Context a;
    public final nk0 b;
    public boolean c = false;

    public ye3(Context context) {
        this.a = context;
        this.b = new nk0(context, 0);
    }

    public void a(android.content.Context r14, int r15, defpackage.f50 r16, android.os.Handler r17, defpackage.w84 r18, java.util.ArrayList r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye3.a(android.content.Context, int, f50, android.os.Handler, w84, java.util.ArrayList):void");
    }

    public sc3 b(Context context) {
        return new k40(context, (byte) 2).b();
    }

    public void c(android.content.Context r18, int r19, android.os.Handler r20, defpackage.w84 r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye3.c(android.content.Context, int, android.os.Handler, w84, java.util.ArrayList):void");
    }

    public final di0[] d(Handler handler, w84 w84Var, w84 w84Var2, w84 w84Var3, w84 w84Var4) {
        ArrayList arrayList = new ArrayList();
        c(this.a, this.c ? 1 : 0, handler, w84Var, arrayList);
        Context context = this.a;
        a(this.a, this.c ? 1 : 0, b(context), handler, w84Var2, arrayList);
        arrayList.add(new kub(w84Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new cm7(w84Var4, looper));
        }
        arrayList.add(new nb1());
        arrayList.add(new gt5(new fl0(context, (byte) 0)));
        return (di0[]) arrayList.toArray(new di0[0]);
    }
}
