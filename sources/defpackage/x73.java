package defpackage;

import android.util.SparseIntArray;
public final class x73 extends y73 {
    public final byte g;

    public x73() {
        this.g = (byte) 0;
        this.b.put(yle.X5, -14537933);
        this.b.put(yle.b5, -14537933);
        this.b.put(yle.U6, -13616313);
        this.b.put(yle.Y6, -14142917);
        this.b.put(yle.Z6, -8090220);
        this.b.put(yle.Li, -14142917);
        this.b.put(yle.A8, -13616313);
        this.b.put(yle.B8, -14733761);
        this.b.put(yle.z8, -1);
        this.b.put(yle.y8, -1);
        this.b.put(yle.oj, -231982259);
        this.b.put(yle.p6, -11683585);
        this.b.put(yle.o6, -10637330);
        this.b.put(yle.Q6, -12692893);
        this.b.put(yle.c7, -15033089);
    }

    @Override
    public final void k() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(yle.X6, 352321535);
                return;
            case 2:
                sparseIntArray.append(yle.b5, -14671840);
                return;
            case 3:
                int i = yle.U6;
                int i2 = yle.b5;
                sparseIntArray.put(i, h(i2));
                sparseIntArray.put(yle.X6, -15264235);
                sparseIntArray.put(yle.Ie, yle.q1(0.45f, -1));
                sparseIntArray.put(yle.c5, 352321535);
                sparseIntArray.put(yle.tf, h(i2));
                return;
            default:
                return;
        }
    }

    public x73(byte b) {
        this.g = b;
    }
}
