package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class wma implements Runnable {
    public final byte a;
    public final xma b;
    public final String c;

    public wma(xma xmaVar, String str, byte b) {
        this.a = b;
        this.b = xmaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                xma xmaVar = this.b;
                String str = this.c;
                xmaVar.getClass();
                gl.d3(new wma(xmaVar, str, (byte) 1));
                return;
            default:
                xma xmaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                xmaVar2.f = null;
                if (!ae2.T(xmaVar2.n) && xmaVar2.s.g1 != null) {
                    arrayList = new ArrayList(xmaVar2.s.g1.participants.participants);
                }
                xmaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.c(new os9(xmaVar2, str2, arrayList, (byte) 21));
                } else {
                    xmaVar2.r = 1;
                }
                l0a l0aVar = xmaVar2.e;
                if (ae2.T(xmaVar2.n)) {
                    j = xmaVar2.n.id;
                } else {
                    j = 0;
                }
                l0aVar.g(str2, false, false, true, false, j, false, 2, 1);
                return;
        }
    }
}
