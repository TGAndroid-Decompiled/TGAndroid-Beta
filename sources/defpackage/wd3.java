package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
public class wd3 {
    public final Context a;
    public final vk0 b;
    public boolean c = false;

    public wd3(Context context) {
        this.a = context;
        this.b = new vk0(context, 0);
    }

    public void a(android.content.Context r14, int r15, defpackage.x40 r16, android.os.Handler r17, defpackage.q74 r18, java.util.ArrayList r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd3.a(android.content.Context, int, x40, android.os.Handler, q74, java.util.ArrayList):void");
    }

    public rb3 b(Context context) {
        return new c40(context, (byte) 2).b();
    }

    public void c(android.content.Context r18, int r19, android.os.Handler r20, defpackage.q74 r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd3.c(android.content.Context, int, android.os.Handler, q74, java.util.ArrayList):void");
    }

    public final vh0[] d(Handler handler, q74 q74Var, q74 q74Var2, q74 q74Var3, q74 q74Var4) {
        ArrayList arrayList = new ArrayList();
        c(this.a, this.c ? 1 : 0, handler, q74Var, arrayList);
        Context context = this.a;
        a(this.a, this.c ? 1 : 0, b(context), handler, q74Var2, arrayList);
        arrayList.add(new xob(q74Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new di7(q74Var4, looper));
        }
        arrayList.add(new eb1());
        arrayList.add(new op5(new vk0(context, (byte) 0)));
        return (vh0[]) arrayList.toArray(new vh0[0]);
    }
}
