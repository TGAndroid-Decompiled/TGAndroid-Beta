package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class z93 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public z93(q06 q06Var, boolean z, eu7 eu7Var, String str) {
        this.a = (byte) 1;
        this.d = q06Var;
        this.b = z;
        this.e = eu7Var;
        this.c = str;
    }

    @Override
    public final void onClick(android.view.View r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z93.onClick(android.view.View):void");
    }

    public z93(o98 o98Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = o98Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    public z93(ybb ybbVar, TLRPC.User user, int i, rxb rxbVar) {
        this.a = (byte) 7;
        this.d = ybbVar;
        this.c = user;
        this.b = i;
        this.e = rxbVar;
    }

    public z93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
