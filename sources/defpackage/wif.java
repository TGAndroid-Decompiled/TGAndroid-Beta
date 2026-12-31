package defpackage;

import android.app.Activity;
public final class wif implements rjf {
    public final Activity a;
    public final String b;
    public final wue c;
    public final boolean d;
    public final int e;

    public wif(Activity activity, String str, wue wueVar, boolean z, int i) {
        this.a = activity;
        this.b = str;
        this.c = wueVar;
        this.d = z;
        this.e = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        gjd gjdVar = (gjd) obj;
        jxb jxbVar = (jxb) obj2;
        if (gjdVar != null) {
            Activity activity = this.a;
            String str2 = this.b;
            wue wueVar = this.c;
            jt4 b = ong.b(activity, str2, gjdVar, wueVar);
            if (this.d) {
                bjf.g(activity, this.e, b, str2, gjdVar, wueVar);
                return;
            }
            return;
        }
        j41 Y = j41.Y();
        if (jxbVar == null) {
            str = null;
        } else {
            str = jxbVar.text;
        }
        bjf.j(Y, str);
    }
}
