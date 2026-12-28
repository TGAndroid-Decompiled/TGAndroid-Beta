package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
public final class zwf {
    public int a;
    public long b;
    public long c;
    public long d;
    public String e;
    public String f;
    public int g;
    public int h;
    public long i;
    public iqb j;
    public boolean k;
    public String l;
    public qzc m;
    public byte n;
    public boolean o;
    public boolean p;
    public TLObject q;
    public long r;

    public static zwf b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, iqb iqbVar, boolean z, String str3, qzc qzcVar, int i4, boolean z2, boolean z3) {
        ?? obj = new Object();
        obj.a = i;
        obj.b = j;
        obj.c = j2;
        obj.e = str;
        obj.f = str2;
        obj.g = i2;
        obj.h = i3;
        obj.i = j3;
        obj.j = iqbVar;
        obj.k = z;
        obj.l = str3;
        obj.m = qzcVar;
        obj.n = i4;
        obj.o = z2;
        obj.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                obj.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                obj.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return obj;
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        return obj;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        long j;
        long j2;
        long j3;
        if (obj instanceof zwf) {
            zwf zwfVar = (zwf) obj;
            if (this.a == zwfVar.a && this.b == zwfVar.b && this.c == zwfVar.c && TextUtils.equals(this.f, zwfVar.f) && this.g == zwfVar.g && this.h == zwfVar.h) {
                iqb iqbVar = this.j;
                long j4 = 0;
                if (iqbVar == null) {
                    j = 0;
                } else {
                    j = iqbVar.id;
                }
                iqb iqbVar2 = zwfVar.j;
                if (iqbVar2 == null) {
                    j2 = 0;
                } else {
                    j2 = iqbVar2.id;
                }
                if (j == j2 && this.k == zwfVar.k && TextUtils.equals(this.l, zwfVar.l)) {
                    qzc qzcVar = this.m;
                    if (qzcVar == null) {
                        j3 = 0;
                    } else {
                        j3 = qzcVar.id;
                    }
                    qzc qzcVar2 = zwfVar.m;
                    if (qzcVar2 != null) {
                        j4 = qzcVar2.id;
                    }
                    if (j3 == j4 && this.n == zwfVar.n) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
