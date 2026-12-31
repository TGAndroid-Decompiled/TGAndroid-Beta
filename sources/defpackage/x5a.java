package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class x5a implements ss7 {
    public final int a;
    public final iqb b;
    public cqb c;
    public boolean f;
    public boolean h;
    public boolean r;
    public boolean s;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public int n = -1;

    public x5a(int i, long j, cqb cqbVar) {
        this.a = i;
        this.b = gg7.w1(i).O0(Long.valueOf(j));
        lqb P0 = gg7.w1(i).P0(j);
        this.c = cqbVar;
        if (P0 == null) {
            if (!this.s) {
                this.s = true;
                ws7.f(i).b(this, ws7.V);
            }
            gg7.w1(i).h3(0, j, false);
        }
    }

    public final void a() {
        if (!this.s) {
            return;
        }
        this.s = false;
        int i = this.a;
        ws7.f(i).n(this, ws7.V);
        if (this.n >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.n, true);
            this.n = -1;
        }
        this.f = false;
    }

    public final void b() {
        int size;
        if (!this.f && !this.h) {
            cqb cqbVar = this.c;
            if (!(cqbVar instanceof hqb) || !TextUtils.isEmpty(cqbVar.q)) {
                this.f = true;
                iqb iqbVar = this.b;
                if (gd2.T(iqbVar)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.channel = gg7.k1(iqbVar);
                    tLMethod.filter = this.c;
                    tLMethod.limit = 30;
                    if (this.r) {
                        size = 0;
                    } else {
                        size = this.d.size();
                    }
                    tLMethod.offset = size;
                    ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new mc((byte) 0), new un8(this, (byte) 19));
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.V) {
            long j = ((lqb) objArr[0]).id;
            iqb iqbVar = this.b;
            if (j == iqbVar.id && !gd2.T(iqbVar) && this.f) {
                this.f = false;
                b();
            }
        }
    }
}
