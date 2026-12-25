package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
public final class zvc implements vwc {
    public final Activity a;
    public final String b;
    public final z6c c;
    public final boolean d;
    public final int e;

    public zvc(Activity activity, String str, z6c z6cVar, boolean z, int i) {
        this.a = activity;
        this.b = str;
        this.c = z6cVar;
        this.d = z;
        this.e = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (tL_collectibleInfo != null) {
            Activity activity = this.a;
            String str2 = this.b;
            z6c z6cVar = this.c;
            a05 b = f05.b(activity, str2, tL_collectibleInfo, z6cVar);
            if (this.d) {
                fwc.g(activity, this.e, b, str2, tL_collectibleInfo, z6cVar);
                return;
            }
            return;
        }
        b61 Y = b61.Y();
        if (tL_error == null) {
            str = null;
        } else {
            str = tL_error.text;
        }
        fwc.j(Y, str);
    }
}
