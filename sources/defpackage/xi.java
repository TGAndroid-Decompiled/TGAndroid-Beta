package defpackage;

import android.net.Uri;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xi implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xi(int i, rh0 rh0Var, e eVar, nge ngeVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = rh0Var;
        this.e = eVar;
        this.d = ngeVar;
    }

    @Override
    public final void run(org.telegram.tgnet.TLObject r21, defpackage.jxb r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi.run(org.telegram.tgnet.TLObject, jxb):void");
    }

    public xi(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public xi(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public xi(LaunchActivity launchActivity, Uri uri, int i, bf bfVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = bfVar;
    }
}
