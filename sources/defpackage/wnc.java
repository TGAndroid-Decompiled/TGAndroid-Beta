package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
public final class wnc {
    public static final zq9 n;
    public final Context a;
    public String b;
    public unc c;
    public final zq9 d;
    public final boolean e;
    public final short f;
    public kl6 g;
    public final cyf h;
    public final yj3 i;
    public final tg3 j;
    public final ei3 k;
    public Looper l;
    public final zl0 m;

    static {
        bw4 bw4Var = b16.b;
        Object[] objArr = {0, 90, 180, 270};
        ljf.a(4, objArr);
        n = b16.o(4, objArr);
    }

    public wnc(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f = ync.u;
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        this.h = new cyf((byte) 17);
        this.i = new DefaultVideoFrameProcessor$Factory$Builder().build();
        this.j = new tg3(new n61(applicationContext));
        this.k = new ei3((byte) 0);
        Looper B = ayc.B();
        this.l = B;
        this.g = new kl6(B);
        if (Build.VERSION.SDK_INT >= 35) {
            this.e = true;
            this.m = new zl0(context, false);
        }
        this.d = n;
    }

    public final ync a() {
        js jsVar;
        unc uncVar = this.c;
        if (uncVar == null) {
            ?? obj = new Object();
            obj.a = -1;
            jsVar = obj;
        } else {
            jsVar = uncVar.a();
        }
        String str = this.b;
        if (str != null) {
            jsVar.t(str);
        }
        unc e = jsVar.e();
        this.c = e;
        String str2 = e.b;
        ei3 ei3Var = this.k;
        if (str2 != null) {
            alf.s(((s16) ei3Var.a).a(zt7.h(str2)).contains(str2), "Unsupported sample MIME type %s", str2);
        }
        String str3 = this.c.c;
        if (str3 != null) {
            alf.s(((s16) ei3Var.a).a(zt7.h(str3)).contains(str3), "Unsupported sample MIME type %s", str3);
        }
        return new ync(this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, ei3Var, this.l, this.m);
    }
}
