package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
public class xc3 {
    public final Context a;
    public final vj0 b;
    public boolean c = false;

    public xc3(Context context) {
        this.a = context;
        this.b = new vj0(context, (byte) 2);
    }

    public void a(android.content.Context r14, int r15, defpackage.x30 r16, android.os.Handler r17, defpackage.w64 r18, java.util.ArrayList r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc3.a(android.content.Context, int, x30, android.os.Handler, w64, java.util.ArrayList):void");
    }

    public sa3 b(Context context) {
        return new c30(context, (byte) 2).b();
    }

    public void c(android.content.Context r18, int r19, android.os.Handler r20, defpackage.w64 r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc3.c(android.content.Context, int, android.os.Handler, w64, java.util.ArrayList):void");
    }

    public final vg0[] d(Handler handler, w64 w64Var, w64 w64Var2, w64 w64Var3, w64 w64Var4) {
        ArrayList arrayList = new ArrayList();
        c(this.a, this.c ? 1 : 0, handler, w64Var, arrayList);
        Context context = this.a;
        a(this.a, this.c ? 1 : 0, b(context), handler, w64Var2, arrayList);
        arrayList.add(new lob(w64Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new hh7(w64Var4, looper));
        }
        arrayList.add(new ea1());
        arrayList.add(new so5(new vj0(context, (byte) 0)));
        return (vg0[]) arrayList.toArray(new vg0[0]);
    }
}
