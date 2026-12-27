package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class yv0 {
    public final int a;
    public final long b;
    public int c;
    public boolean d;
    public final ArrayList e = new ArrayList();
    public long f;
    public boolean g;
    public boolean h;
    public int i;

    public yv0(int i, long j) {
        this.g = false;
        this.h = false;
        this.a = i;
        this.b = j;
        if (System.currentTimeMillis() - this.f > 900000) {
            this.c = 0;
            this.h = false;
            this.d = false;
            if (this.i != 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.i, true);
                this.i = 0;
            }
            this.g = false;
            a();
        }
    }

    public final void a() {
        if (!this.g && !this.h && !this.d) {
            this.f = System.currentTimeMillis();
            this.g = true;
            ?? tLMethod = new TLMethod();
            int i = this.a;
            tLMethod.peer = kq7.w1(i).n1(this.b);
            tLMethod.limit = 20;
            ArrayList arrayList = this.e;
            if (!arrayList.isEmpty()) {
                j2c j2cVar = (j2c) w50.g(1, arrayList);
                tLMethod.flags |= 4;
                tLMethod.offset_date = j2cVar.date;
                tLMethod.offset_link = j2cVar.url;
            }
            this.i = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sg(this, (byte) 6));
        }
    }
}
