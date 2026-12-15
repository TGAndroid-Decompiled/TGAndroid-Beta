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

    public z93(v06 v06Var, boolean z, ku7 ku7Var, String str) {
        this.a = (byte) 1;
        this.d = v06Var;
        this.b = z;
        this.e = ku7Var;
        this.c = str;
    }

    @Override
    public final void onClick(android.view.View r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z93.onClick(android.view.View):void");
    }

    public z93(u98 u98Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = u98Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    public z93(ecb ecbVar, TLRPC.User user, int i, cyb cybVar) {
        this.a = (byte) 7;
        this.d = ecbVar;
        this.c = user;
        this.b = i;
        this.e = cybVar;
    }

    public z93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
