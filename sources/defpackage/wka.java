package defpackage;

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wka implements Runnable {
    public final byte a;
    public final toa b;
    public final TLRPC.TL_error c;
    public final int d;
    public final int e;
    public final TLObject f;

    public wka(toa toaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = toaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                toa toaVar = this.b;
                ds7.f(toaVar.y1.getCurrentAccount()).d(new wka(toaVar, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                toa toaVar2 = this.b;
                ioa[] ioaVarArr = toaVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    ioa ioaVar = ioaVarArr[i];
                    if (this.d == ioaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        ioaVar.e.clear();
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
                                obj.a = of6.e0(i4, true);
                                ioaVarArr[i].e.add(obj);
                            }
                        }
                        Collections.sort(ioaVarArr[i].e, new oq7((byte) 29));
                        ioa ioaVar2 = ioaVarArr[i];
                        ioaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        ioaVar2.h = true;
                        if (!ioaVar2.e.isEmpty()) {
                            while (true) {
                                nna[] nnaVarArr = toaVar2.n0;
                                if (i2 < nnaVarArr.length) {
                                    nna nnaVar = nnaVarArr[i2];
                                    if (nnaVar.F == i) {
                                        nnaVar.b = true;
                                        toaVar2.D1(nnaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        toaVar2.K.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
