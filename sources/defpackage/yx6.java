package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class yx6 {
    public String a;
    public long b;
    public int c;
    public long d;
    public long e;
    public short[] f;
    public boolean g;
    public float h = 0.0f;
    public float i = 1.0f;

    public static yx6 a(MediaController mediaController, String str, boolean z) {
        TLRPC.TL_document tL_document = mediaController.g1;
        if (tL_document == null) {
            return null;
        }
        yx6 yx6Var = new yx6();
        yx6Var.a = str;
        yx6Var.b = mediaController.w1;
        yx6Var.c = mediaController.m1;
        yx6Var.d = mediaController.l1;
        yx6Var.e = tL_document.id;
        yx6Var.f = mediaController.v1;
        yx6Var.g = z;
        yx6Var.h = 0.0f;
        yx6Var.i = 1.0f;
        return yx6Var;
    }

    public final String toString() {
        char[] cArr = new char[this.f.length];
        int i = 0;
        while (true) {
            short[] sArr = this.f;
            if (i < sArr.length) {
                cArr[i] = (char) sArr[i];
                i++;
            } else {
                return "@" + this.a + "\n" + this.b + "\n" + this.c + "\n" + this.d + "\n" + (this.g ? 1 : 0) + ";" + this.h + ";" + this.i + "\n" + new String(cArr);
            }
        }
    }
}
