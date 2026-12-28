package defpackage;

import android.util.SparseIntArray;
public final class w73 extends x73 {
    public final byte g;

    public w73() {
        this.g = (byte) 0;
        this.b.put(aje.X5, -14537933);
        this.b.put(aje.b5, -14537933);
        this.b.put(aje.U6, -13616313);
        this.b.put(aje.Y6, -14142917);
        this.b.put(aje.Z6, -8090220);
        this.b.put(aje.Li, -14142917);
        this.b.put(aje.A8, -13616313);
        this.b.put(aje.B8, -14733761);
        this.b.put(aje.z8, -1);
        this.b.put(aje.y8, -1);
        this.b.put(aje.oj, -231982259);
        this.b.put(aje.p6, -11683585);
        this.b.put(aje.o6, -10637330);
        this.b.put(aje.Q6, -12692893);
        this.b.put(aje.c7, -15033089);
    }

    @Override
    public final void k() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(aje.X6, 352321535);
                return;
            case 2:
                sparseIntArray.append(aje.b5, -14671840);
                return;
            case 3:
                int i = aje.U6;
                int i2 = aje.b5;
                sparseIntArray.put(i, h(i2));
                sparseIntArray.put(aje.X6, -15264235);
                sparseIntArray.put(aje.Ie, aje.q1(0.45f, -1));
                sparseIntArray.put(aje.c5, 352321535);
                sparseIntArray.put(aje.tf, h(i2));
                return;
            default:
                return;
        }
    }

    public w73(byte b) {
        this.g = b;
    }
}
