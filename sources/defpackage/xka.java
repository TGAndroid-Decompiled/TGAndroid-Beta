package defpackage;

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xka implements Runnable {
    public final byte a;
    public final uoa b;
    public final TLRPC.TL_error c;
    public final int d;
    public final int e;
    public final TLObject f;

    public xka(uoa uoaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = uoaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                uoa uoaVar = this.b;
                es7.f(uoaVar.y1.getCurrentAccount()).d(new xka(uoaVar, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                uoa uoaVar2 = this.b;
                joa[] joaVarArr = uoaVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    joa joaVar = joaVarArr[i];
                    if (this.d == joaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        joaVar.e.clear();
                        int size = tL_messages_searchResultsPositions.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            TLRPC.TL_searchResultPosition tL_searchResultPosition = tL_messages_searchResultsPositions.positions.get(i3);
                            int i4 = tL_searchResultPosition.date;
                            if (i4 != 0) {
                                ?? obj = new Object();
                                obj.c = i4;
                                obj.d = tL_searchResultPosition.msg_id;
                                obj.b = tL_searchResultPosition.offset;
                                obj.a = pf6.e0(i4, true);
                                joaVarArr[i].e.add(obj);
                            }
                        }
                        Collections.sort(joaVarArr[i].e, new pq7((byte) 29));
                        joa joaVar2 = joaVarArr[i];
                        joaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        joaVar2.h = true;
                        if (!joaVar2.e.isEmpty()) {
                            while (true) {
                                ona[] onaVarArr = uoaVar2.n0;
                                if (i2 < onaVarArr.length) {
                                    ona onaVar = onaVarArr[i2];
                                    if (onaVar.F == i) {
                                        onaVar.b = true;
                                        uoaVar2.D1(onaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        uoaVar2.K.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
